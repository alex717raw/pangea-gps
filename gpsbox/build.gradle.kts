// Корневая сборка GPSBOX: групповые атрибуты и механические архитектурные проверки
// (архитектурный контракт, §13.1.1 и §13.1.2) для существующих модулей ядра.
//
// Замечание о полноте: проверка зависимостей покрывает все скоупы объявления
// (implementation/api/compileOnly/runtimeOnly и их KMP-варианты) с точным белым списком
// артефактов. Полностью квалифицированные обращения без import невозможно скомпилировать
// без зависимости на классpath, поэтому граница зависимостей закрывает и этот путь;
// скан импортов остаётся защитой в глубину для доменного `commonMain` (§13.1.2).

allprojects {
    group = "org.pangeagps"
    version = "0.1.0"
}

// Разрешённые межмодульные зависимости из таблицы модулей архитектурного контракта (§4).
// Модуль без записи здесь не проходит проверку границ, пока таблица не расширена сознательно.
val allowedProjectDependencies = mapOf(
    ":foundation" to emptySet(),
    ":coordinates" to setOf(":foundation"),
)

// Точный белый список внешних артефактов модулей ядра: стандартная библиотека Kotlin
// (включая её платформенные варианты kotlin-stdlib-*) и kotlin-test c его вариантами.
val allowedExternalDependency: (group: String, name: String) -> Boolean = { group, name ->
    group == "org.jetbrains.kotlin" &&
        (name == "kotlin-stdlib" || name.startsWith("kotlin-stdlib-") ||
            name == "kotlin-test" || name.startsWith("kotlin-test-"))
}

// Суффиксы имён конфигураций, в которых объявляются зависимости (все скоупы Gradle/KMP).
val dependencyScopeSuffixes = listOf("implementation", "api", "compileonly", "runtimeonly")

// Префиксы импортов, запрещённые в доменном `commonMain` модулей ядра (§13.1.2):
// платформенные, вендорские и инфраструктурные API не входят в домен.
val forbiddenImportPrefixes = listOf(
    "com.mapbox",
    "io.ktor",
    "androidx.",
    "android.",
    "io.github.jan",
    "com.google.firebase",
    "org.jetbrains.compose",
    "platform.",
    "kotlinx.cinterop",
    "java.",
    "javax.",
)

subprojects {
    val allowedProjects = allowedProjectDependencies[path]
        ?: error("Module $path is not declared in allowedProjectDependencies (architecture contract §4)")

    val dependencyCheck = tasks.register("checkDependencyBoundaries") {
        group = "verification"
        description = "Verifies declared dependencies in every scope against the architecture contract module table (§4, §13.1.1)"
        doLast {
            val violations = mutableListOf<String>()
            configurations
                .matching { configuration ->
                    val lower = configuration.name.lowercase()
                    dependencyScopeSuffixes.any { lower.endsWith(it) }
                }
                .forEach { configuration ->
                    configuration.dependencies.forEach { dependency ->
                        when (dependency) {
                            is ProjectDependency -> {
                                if (dependency.path !in allowedProjects) {
                                    violations += "$path -> ${dependency.path} (configuration ${configuration.name}) is not allowed by the architecture contract"
                                }
                            }
                            is ExternalModuleDependency -> {
                                val dependencyGroup = dependency.group.orEmpty()
                                if (!allowedExternalDependency(dependencyGroup, dependency.name)) {
                                    violations += "$path -> ${dependencyGroup}:${dependency.name} (configuration ${configuration.name}) is not an allowed external dependency"
                                }
                            }
                        }
                    }
                }
            check(violations.isEmpty()) {
                "Architecture dependency boundaries violated:\n" + violations.joinToString("\n")
            }
        }
    }

    val importCheck = tasks.register("checkForbiddenImports") {
        group = "verification"
        description = "Verifies that domain commonMain sources contain no platform/vendor imports (§13.1.2)"
        val sources = fileTree(projectDir.resolve("src/commonMain")) { include("**/*.kt") }
        doLast {
            val violations = mutableListOf<String>()
            sources.forEach { file ->
                file.readLines().forEachIndexed { index, line ->
                    val trimmed = line.trim()
                    if (trimmed.startsWith("import ")) {
                        val imported = trimmed.removePrefix("import ").substringBefore(" ").trim()
                        if (forbiddenImportPrefixes.any { imported.startsWith(it) }) {
                            violations += "${file.relativeTo(rootDir)}:${index + 1}: forbidden import $imported"
                        }
                    }
                }
            }
            check(violations.isEmpty()) {
                "Forbidden imports found in domain commonMain sources:\n" + violations.joinToString("\n")
            }
        }
    }

    tasks.matching { it.name == "check" }.configureEach {
        dependsOn(dependencyCheck, importCheck)
    }
}
