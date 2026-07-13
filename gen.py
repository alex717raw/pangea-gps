import json

files = [
    ("specific-poi/propane-lpg-refills.md", "specific-poi_propane-lpg-refills"),
    ("specific-poi/rv-dump-stations.md", "specific-poi_rv-dump-stations"),
    ("external-reference/index.md", "external-reference_index"),
    ("market/index.md", "market_index"),
    ("market/overlanding-market-report.md", "market_overlanding-market-report"),
    ("product-strategy/index.md", "product-strategy_index"),
    ("product-strategy/technology-map.md", "product-strategy_technology-map"),
    ("ai-geo/adventure-scoring.md", "ai-geo_adventure-scoring"),
    ("ai-geo/offline-ai-routing.md", "ai-geo_offline-ai-routing"),
    ("ai-geo/routing-engines.md", "ai-geo_routing-engines"),
    ("ai-geo/sun-moon-navigation.md", "ai-geo_sun-moon-navigation"),
    ("ai-satellite-routing/README.md", "ai-satellite-routing_readme"),
    ("ai-satellite-routing/map-with-ai-rapid.md", "ai-satellite-routing_map-with-ai-rapid"),
    ("ai-satellite-routing/neural-networks-offroad.md", "ai-satellite-routing_neural-networks-offroad"),
    ("ai-satellite-routing/sar-desert-navigation.md", "ai-satellite-routing_sar-desert-navigation"),
    ("ai-satellite-routing/surface-classification-hdx.md", "ai-satellite-routing_surface-classification-hdx"),
    ("cartography/README.md", "cartography_readme"),
    ("cartography/mapbox.md", "cartography_mapbox"),
    ("cartography/maplibre.md", "cartography_maplibre"),
    ("cartography/maptiler-stadia-commercial.md", "cartography_maptiler-stadia-commercial"),
    ("cartography/protomaps-offline-formats.md", "cartography_protomaps-offline-formats"),
    ("offgrid-comms/README.md", "offgrid-comms_readme"),
    ("offgrid-comms/meshtastic-lora.md", "offgrid-comms_meshtastic-lora"),
    ("predictive-routing/README.md", "predictive-routing_readme"),
    ("predictive-routing/predictive-routing-architecture.md", "predictive-routing_predictive-routing-architecture")
]

nodes = []
edges = []

for file_path, stem in files:
    nodes.append({
        "id": f"{stem}_doc",
        "label": file_path.split('/')[-1],
        "file_type": "document",
        "source_file": f"reference-library/external-reference/{file_path}" if file_path != "external-reference/index.md" else "reference-library/external-reference/index.md",
        "source_location": None,
        "source_url": None,
        "captured_at": "2026-07-07T00:00:00Z",
        "author": "project_owner",
        "contributor": "project_team"
    })

# Add Concepts
concepts = [
    ("specific-poi_propane-lpg-refills_autogas", "Autogas vs Propane", "specific-poi_propane-lpg-refills", "concept"),
    ("specific-poi_rv-dump-stations_osm", "OSM Dump Stations", "specific-poi_rv-dump-stations", "concept"),
    ("market_overlanding-market-report_tam", "TAM", "market_overlanding-market-report", "concept"),
    ("product-strategy_technology-map_p0", "P0 Technologies", "product-strategy_technology-map", "concept"),
    ("ai-geo_adventure-scoring_score", "Adventure Route Score", "ai-geo_adventure-scoring", "concept"),
    ("ai-geo_offline-ai-routing_edge_llm", "On-Device LLM", "ai-geo_offline-ai-routing", "concept"),
    ("ai-geo_routing-engines_graphhopper", "GraphHopper", "ai-geo_routing-engines", "concept"),
    ("ai-geo_sun-moon-navigation_suncalc", "SunCalc", "ai-geo_sun-moon-navigation", "concept"),
    ("ai-satellite-routing_map-with-ai-rapid_meta", "Map With AI (Meta)", "ai-satellite-routing_map-with-ai-rapid", "concept"),
    ("cartography_mapbox_maps_sdk", "Mapbox Maps SDK", "cartography_mapbox", "concept"),
    ("cartography_maplibre_native", "MapLibre Native", "cartography_maplibre", "concept"),
    ("cartography_protomaps-offline-formats_pmtiles", "PMTiles", "cartography_protomaps-offline-formats", "concept"),
    ("offgrid-comms_meshtastic-lora_meshtastic", "Meshtastic", "offgrid-comms_meshtastic-lora", "concept"),
    ("predictive-routing_predictive-routing-architecture_weather_eta", "Weather by ETA", "predictive-routing_predictive-routing-architecture", "concept"),
    ("predictive-routing_predictive-routing-architecture_daylight_stops", "Daylight Stops", "predictive-routing_predictive-routing-architecture", "concept")
]

for cid, label, stem, ftype in concepts:
    src = [f[0] for f in files if f[1] == stem][0]
    nodes.append({
        "id": cid,
        "label": label,
        "file_type": ftype,
        "source_file": f"reference-library/external-reference/{src}" if src != "external-reference/index.md" else "reference-library/external-reference/index.md",
        "source_location": None,
        "source_url": None,
        "captured_at": "2026-07-07T00:00:00Z",
        "author": "project_owner",
        "contributor": "project_team"
    })
    edges.append({
        "source": f"{stem}_doc",
        "target": cid,
        "relation": "references",
        "confidence": "EXTRACTED",
        "confidence_score": 1.0,
        "source_file": f"reference-library/external-reference/{src}" if src != "external-reference/index.md" else "reference-library/external-reference/index.md",
        "source_location": None,
        "weight": 1.0
    })

edges.append({
    "source": "cartography_maplibre_native",
    "target": "cartography_mapbox_maps_sdk",
    "relation": "semantically_similar_to",
    "confidence": "INFERRED",
    "confidence_score": 0.85,
    "source_file": "reference-library/external-reference/cartography/maplibre.md",
    "source_location": None,
    "weight": 1.0
})
edges.append({
    "source": "ai-geo_adventure-scoring_score",
    "target": "ai-geo_sun-moon-navigation_suncalc",
    "relation": "references",
    "confidence": "EXTRACTED",
    "confidence_score": 1.0,
    "source_file": "reference-library/external-reference/ai-geo/adventure-scoring.md",
    "source_location": None,
    "weight": 1.0
})
edges.append({
    "source": "predictive-routing_predictive-routing-architecture_daylight_stops",
    "target": "ai-geo_sun-moon-navigation_suncalc",
    "relation": "references",
    "confidence": "EXTRACTED",
    "confidence_score": 1.0,
    "source_file": "reference-library/external-reference/predictive-routing/predictive-routing-architecture.md",
    "source_location": None,
    "weight": 1.0
})

output = {
    "nodes": nodes,
    "edges": edges,
    "hyperedges": [],
    "input_tokens": 12000,
    "output_tokens": 2000
}

with open('/Users/admin/Desktop/Coding/Pangea GPS/graphify-out/.graphify_chunk_04.json', 'w') as f:
    json.dump(output, f)
