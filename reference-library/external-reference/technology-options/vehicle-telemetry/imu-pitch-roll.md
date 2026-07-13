---
type: Research Evidence
title: "Креномер и IMU (Pitch & Roll Inclinometer)"
description: "Математика вычисления углов наклона автомобиля с использованием сенсоров смартфона (Sensor Fusion)."
status: external
authority: external_data
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: "reference-library/external-reference/technology-options/vehicle-telemetry/imu-pitch-roll"
source_path: "reference-library/external-reference/technology-options/vehicle-telemetry/imu-pitch-roll.md"
owner: "project_owner"
maintainer: "project_team"
audience: "coding_agent"
created: "2026-07-08"
timestamp: "2026-07-08T00:00:00Z"
last_reviewed: "2026-07-08"
lifecycle: external_reference
risk_scope: medium
framework_levels: [2, 5]
source_ids: ["legacy-research-corpus:vehicle-telemetry"]
evidence_tier: mixed
related_concepts: ["/reference-library/external-reference/technology-options/vehicle-telemetry/README.md"]
tags: ["inclinometer", "pitch", "roll", "imu", "sensor fusion", "safety", "research-evidence", "reference-library", "vehicle-telemetry"]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Креномер (Pitch & Roll Inclinometer)

Креномер — важный инструмент на бездорожье. 
*   **Pitch (Тангаж):** Угол продольного наклона (вверх в гору / вниз с горы).
*   **Roll (Крен):** Угол поперечного наклона (набок). Превышение угла крена ведет к "ушам" (перевороту автомобиля).

Вместо покупки физического гироскопа за $200, пользователи хотят видеть эти углы прямо на экране навигатора, используя встроенный IMU (Inertial Measurement Unit) смартфона или планшета.

## Математика и Сенсоры

Смартфон имеет два нужных нам датчика:
1.  **Акселерометр:** Измеряет вектор гравитации (G-force).
2.  **Гироскоп:** Измеряет угловую скорость (Rotation rate).

### Проблема "Грязных" данных
Простая математика (например, `roll = atan2(y, z)`) работает **только если машина стоит на месте**.
Как только машина начинает разгоняться, тормозить или прыгать по камням, акселерометр улавливает эти ускорения как "изменение гравитации". В результате график крена начинает бешено скакать. Гироскоп, наоборот, плавен в динамике, но имеет "дрейф" — накапливает ошибку со временем.

### Решение: Sensor Fusion
Для стабильного отображения необходимо реализовать программный фильтр, смешивающий показания двух датчиков.

*   **Комплементарный фильтр (Complementary Filter):** Самый простой и эффективный метод.
    `Angle = (0.98 * (Angle + GyroData * dt)) + (0.02 * AccelerometerData)`
    Он берет 98% быстрых и точных изменений от гироскопа, и 2% долгосрочной правды от акселерометра (чтобы гироскоп не уплыл).
*   **Фильтр Калмана (Kalman Filter):** Более сложная матричная математика, предсказывающая шум. В Android OS (через `SensorManager.getRotationMatrix`) и iOS (через `CoreMotion`) уже встроены системные реализации Sensor Fusion (virtual sensors: `TYPE_ROTATION_VECTOR` или `DeviceMotion`), которые стоит использовать вместо "сырых" датчиков.

## Калибровка (Zeroing)
Крепление телефона в машине никогда не бывает идеально ровным по осям X/Y/Z автомобиля.
Приложению **обязательно** нужна кнопка `[ Zero / Calibrate ]`.
*   Пользователь ставит машину на визуально ровную поверхность.
*   Нажимает кнопку.
*   Приложение сохраняет текущую матрицу вращения как Offset (смещение) и в дальнейшем вычитает ее из реальных показаний.

> [!CAUTION]
> **Юридический аспект (Liability)**
> Смартфон не жестко прикручен к кузову. Кронштейн может вибрировать, а датчики могут "залипнуть" или обмануться центробежной силой в повороте. Приложение **обязано** показывать дисклеймер о том, что цифровой креномер является информационным, а не прибором безопасности, и не дает гарантии от опрокидывания (Rollover).
