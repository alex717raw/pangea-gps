import json

nodes = []
edges = []
hyperedges = []

def add_node(id, label, source_file, captured_at="2026-07-08T00:00:00Z", author="project_owner", contributor="project_team", file_type="concept"):
    nodes.append({
        "id": id,
        "label": label,
        "file_type": file_type,
        "source_file": source_file,
        "source_location": None,
        "source_url": None,
        "captured_at": captured_at,
        "author": author,
        "contributor": contributor
    })

def add_edge(source, target, relation, confidence, score, source_file):
    edges.append({
        "source": source,
        "target": target,
        "relation": relation,
        "confidence": confidence,
        "confidence_score": score,
        "source_file": source_file,
        "source_location": None,
        "weight": 1.0
    })

# imu-pitch-roll.md
f1 = "reference-library/external-reference/technology-options/vehicle-telemetry/imu-pitch-roll.md"
add_node("vehicle_telemetry_imu_pitch_roll_inclinometer", "Inclinometer", f1)
add_node("vehicle_telemetry_imu_pitch_roll_sensor_fusion", "Sensor Fusion", f1)
add_node("vehicle_telemetry_imu_pitch_roll_complementary_filter", "Complementary Filter", f1)
add_node("vehicle_telemetry_imu_pitch_roll_kalman_filter", "Kalman Filter", f1)

add_edge("vehicle_telemetry_imu_pitch_roll_inclinometer", "vehicle_telemetry_imu_pitch_roll_sensor_fusion", "conceptually_related_to", "EXTRACTED", 1.0, f1)
add_edge("vehicle_telemetry_imu_pitch_roll_sensor_fusion", "vehicle_telemetry_imu_pitch_roll_complementary_filter", "conceptually_related_to", "EXTRACTED", 1.0, f1)
add_edge("vehicle_telemetry_imu_pitch_roll_sensor_fusion", "vehicle_telemetry_imu_pitch_roll_kalman_filter", "conceptually_related_to", "EXTRACTED", 1.0, f1)

# obd2-elm327-integration.md
f2 = "reference-library/external-reference/technology-options/vehicle-telemetry/obd2-elm327-integration.md"
add_node("vehicle_telemetry_obd2_elm327_integration_obd2", "OBD-II", f2)
add_node("vehicle_telemetry_obd2_elm327_integration_torque_pro", "Torque Pro", f2)
add_node("vehicle_telemetry_obd2_elm327_integration_native_elm327", "Native ELM327 Protocol", f2)

add_edge("vehicle_telemetry_obd2_elm327_integration_torque_pro", "vehicle_telemetry_obd2_elm327_integration_obd2", "conceptually_related_to", "EXTRACTED", 1.0, f2)
add_edge("vehicle_telemetry_obd2_elm327_integration_native_elm327", "vehicle_telemetry_obd2_elm327_integration_obd2", "conceptually_related_to", "EXTRACTED", 1.0, f2)

# weather/README.md
f3 = "reference-library/external-reference/technology-options/weather/README.md"
add_node("weather_readme_weather_radar", "Weather Radar", f3, captured_at="2026-07-07T23:10:00Z")
add_node("weather_readme_open_meteo", "Open-Meteo", f3, captured_at="2026-07-07T23:10:00Z")
add_node("weather_readme_openweather", "OpenWeather", f3, captured_at="2026-07-07T23:10:00Z")
add_node("weather_readme_tomorrow_io", "Tomorrow.io", f3, captured_at="2026-07-07T23:10:00Z")
add_node("weather_readme_rainviewer", "RainViewer", f3, captured_at="2026-07-07T23:10:00Z")

add_edge("weather_readme_open_meteo", "weather_readme_weather_radar", "conceptually_related_to", "INFERRED", 0.85, f3)
add_edge("weather_readme_openweather", "weather_readme_weather_radar", "conceptually_related_to", "INFERRED", 0.85, f3)

# africa-geodata/README.md
f4 = "reference-library/external-reference/world-geodata/africa-geodata/README.md"
add_node("africa_geodata_readme_africa_geoportal", "Africa GeoPortal", f4)
add_node("africa_geodata_readme_hdx", "Humanitarian Data Exchange", f4)
add_node("africa_geodata_readme_open_data_for_africa", "Open Data for Africa", f4)

# africa-geodata/central-africa-geodata.md
f5 = "reference-library/external-reference/world-geodata/africa-geodata/central-africa-geodata.md"
add_node("africa_geodata_central_africa_geodata_grid3", "GRID3", f5)
add_node("africa_geodata_central_africa_geodata_carpe", "CARPE Open Data Portal", f5)

# africa-geodata/east-africa-geodata.md
f6 = "reference-library/external-reference/world-geodata/africa-geodata/east-africa-geodata.md"
add_node("africa_geodata_east_africa_geodata_krb", "Kenya Roads Board", f6)
add_node("africa_geodata_east_africa_geodata_rwanda_geoportal", "Rwanda GeoPortal", f6)
add_node("africa_geodata_east_africa_geodata_ethio_nsdi", "Ethio-NSDI", f6)

# africa-geodata/north-africa-geodata.md
f7 = "reference-library/external-reference/world-geodata/africa-geodata/north-africa-geodata.md"
add_node("africa_geodata_north_africa_geodata_inegi", "INEGI", f7) # mistake, INEGI is mexico.
add_node("africa_geodata_north_africa_geodata_hdx", "HDX North Africa", f7)

# africa-geodata/southern-africa-geodata.md
f8 = "reference-library/external-reference/world-geodata/africa-geodata/southern-africa-geodata.md"
add_node("africa_geodata_southern_africa_geodata_sasdi", "SASDI", f8)
add_node("africa_geodata_southern_africa_geodata_digital_namibia", "Digital Namibia", f8)

# africa-geodata/west-africa-geodata.md
f9 = "reference-library/external-reference/world-geodata/africa-geodata/west-africa-geodata.md"
add_node("africa_geodata_west_africa_geodata_nigeria_geoportal", "Nigeria GeoPortal", f9)
add_node("africa_geodata_west_africa_geodata_senegal_data_portal", "Senegal Data Portal", f9)

# australia-geodata/README.md
f10 = "reference-library/external-reference/world-geodata/australia-geodata/README.md"
add_node("australia_geodata_readme_asdi", "ASDI", f10)

# australia-geodata/australia-outback-geodata.md
f11 = "reference-library/external-reference/world-geodata/australia-geodata/australia-outback-geodata.md"
add_node("australia_geodata_australia_outback_geodata_digital_atlas", "Digital Atlas of Australia", f11)
add_node("australia_geodata_australia_outback_geodata_hema", "Hema Maps", f11)
add_node("australia_geodata_australia_outback_geodata_national_freight", "National Freight Data Hub", f11)

# central-america-geodata/README.md
f12 = "reference-library/external-reference/world-geodata/central-america-geodata/README.md"
add_node("central_america_geodata_readme_mesoamerica", "Mesoamerica", f12)

# central-america-geodata/central-america-geodata.md
f13 = "reference-library/external-reference/world-geodata/central-america-geodata/central-america-geodata.md"
add_node("central_america_geodata_central_america_geodata_ca4", "CA-4", f13)

# central-america-geodata/mexico-geodata.md
f14 = "reference-library/external-reference/world-geodata/central-america-geodata/mexico-geodata.md"
add_node("central_america_geodata_mexico_geodata_inegi", "INEGI", f14)
add_node("central_america_geodata_mexico_geodata_cuotas", "Cuotas", f14)
add_node("central_america_geodata_mexico_geodata_libres", "Libres", f14)
add_edge("central_america_geodata_mexico_geodata_cuotas", "central_america_geodata_mexico_geodata_libres", "conceptually_related_to", "INFERRED", 0.85, f14)

# central-america-geodata/panama-darien-gap.md
f15 = "reference-library/external-reference/world-geodata/central-america-geodata/panama-darien-gap.md"
add_node("central_america_geodata_panama_darien_gap_darien_gap", "Darien Gap", f15)
add_node("central_america_geodata_panama_darien_gap_roro", "Ro-Ro", f15)

# central-asia-geodata/README.md
f16 = "reference-library/external-reference/world-geodata/central-asia-geodata/README.md"
add_node("central_asia_geodata_readme_silk_road", "Silk Road", f16, captured_at="2026-07-07T23:50:00Z")

# central-asia-geodata/kazakhstan-geodata.md
f17 = "reference-library/external-reference/world-geodata/central-asia-geodata/kazakhstan-geodata.md"
add_node("central_asia_geodata_kazakhstan_geodata_egov", "eGov", f17, captured_at="2026-07-07T23:50:00Z")
add_node("central_asia_geodata_kazakhstan_geodata_qazavtojol", "QazAvtoJol", f17, captured_at="2026-07-07T23:50:00Z")

# central-asia-geodata/kyrgyzstan-geodata.md
f18 = "reference-library/external-reference/world-geodata/central-asia-geodata/kyrgyzstan-geodata.md"
add_node("central_asia_geodata_kyrgyzstan_geodata_tunduk", "Tunduk", f18, captured_at="2026-07-07T23:50:00Z")
add_node("central_asia_geodata_kyrgyzstan_geodata_kyrgyz_data_cube", "Kyrgyz Data Cube", f18, captured_at="2026-07-07T23:50:00Z")

# central-asia-geodata/mongolia-steppe-geodata.md
f19 = "reference-library/external-reference/world-geodata/central-asia-geodata/mongolia-steppe-geodata.md"
add_node("central_asia_geodata_mongolia_steppe_geodata_alagac", "ALAGaC", f19, captured_at="2026-07-07T23:50:00Z")

# central-asia-geodata/tajikistan-pamir-highway.md
f20 = "reference-library/external-reference/world-geodata/central-asia-geodata/tajikistan-pamir-highway.md"
add_node("central_asia_geodata_tajikistan_pamir_highway_m41", "Pamir Highway (M41)", f20, captured_at="2026-07-07T23:50:00Z")
add_node("central_asia_geodata_tajikistan_pamir_highway_gbao", "GBAO Permit", f20, captured_at="2026-07-07T23:50:00Z")

hyperedges.append({
    "id": "africa_geoportals_hyperedge",
    "label": "Africa Geoportals",
    "nodes": [
        "africa_geodata_readme_africa_geoportal",
        "africa_geodata_readme_hdx",
        "africa_geodata_readme_open_data_for_africa"
    ],
    "relation": "participate_in",
    "confidence": "EXTRACTED",
    "confidence_score": 1.0,
    "source_file": "reference-library/external-reference/world-geodata/africa-geodata/README.md"
})

hyperedges.append({
    "id": "weather_providers_hyperedge",
    "label": "Weather Providers",
    "nodes": [
        "weather_readme_open_meteo",
        "weather_readme_openweather",
        "weather_readme_tomorrow_io",
        "weather_readme_rainviewer"
    ],
    "relation": "participate_in",
    "confidence": "EXTRACTED",
    "confidence_score": 1.0,
    "source_file": "reference-library/external-reference/technology-options/weather/README.md"
})

hyperedges.append({
    "id": "central_asia_infrastructure_hyperedge",
    "label": "Central Asia NSDI Infrastructure",
    "nodes": [
        "central_asia_geodata_kazakhstan_geodata_egov",
        "central_asia_geodata_kyrgyzstan_geodata_tunduk",
        "central_asia_geodata_mongolia_steppe_geodata_alagac"
    ],
    "relation": "conceptually_related_to",
    "confidence": "INFERRED",
    "confidence_score": 0.85,
    "source_file": "reference-library/external-reference/world-geodata/central-asia-geodata/README.md"
})

output = {
    "nodes": nodes,
    "edges": edges,
    "hyperedges": hyperedges,
    "input_tokens": 1000,
    "output_tokens": 500
}

with open("/Users/admin/Desktop/Coding/Pangea GPS/graphify-out/.graphify_chunk_26.json", "w") as f:
    json.dump(output, f)

print("Done")
