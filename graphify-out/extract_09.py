import json
import re
import os

files_list = "/Users/admin/Desktop/Coding/Pangea GPS/graphify-out/.graphify_chunk_09_files.txt"
output_json = "/Users/admin/Desktop/Coding/Pangea GPS/graphify-out/.graphify_chunk_09.json"

with open(files_list, 'r') as f:
    files = [line.strip() for line in f.readlines() if line.strip()]

nodes = []
edges = []

def get_node_id(filepath, entity):
    parent = os.path.basename(os.path.dirname(filepath))
    stem = os.path.splitext(os.path.basename(filepath))[0]
    raw_id = f"{parent}_{stem}_{entity}"
    return re.sub(r'[^a-z0-9_]', '_', raw_id.lower())

for path in files:
    with open(path, 'r') as f:
        content = f.read()

    # Find class or protocol declarations
    # e.g. open class ChartData: NSObject, ExpressibleByArrayLiteral
    matches = re.finditer(r'(?:class|protocol)\s+([A-Za-z0-9_]+)\s*(?::\s*([A-Za-z0-9_,\s]+))?', content)
    for m in matches:
        entity = m.group(1)
        node_id = get_node_id(path, entity)
        
        # We need a relative path from the root or just relative to project
        # In this project, it's relative to root. Let's just use the subpath
        rel_path = path.replace("/Users/admin/Desktop/Coding/Pangea GPS/", "")
        
        nodes.append({
            "id": node_id,
            "label": entity,
            "file_type": "code",
            "source_file": rel_path,
            "source_location": None,
            "source_url": None,
            "captured_at": None,
            "author": None,
            "contributor": None
        })
        
        # If it inherits/implements
        if m.group(2):
            parents = [p.strip() for p in m.group(2).split(',')]
            for p in parents:
                parent_id = get_node_id(path, p) # We don't know the exact parent file, so this is a heuristic. Actually, AST catches inheritance. The prompt says "AST already has those".
                # Let's not add inheritance edges to avoid duplicates/wrong files.
                pass

# Let's also look for semantically similar items across these files.
# All these are Chart Data sets, so let's add a hyperedge or something if needed.
# Let's just output the nodes and an empty edges list if we don't have strong semantic ones.
# Actually, let's extract them as Concept nodes if we want to represent the architectural pattern.
# For example, "ChartData" as a concept.
# But it's code.

# Let's write valid JSON
output_data = {
    "nodes": nodes,
    "edges": edges,
    "hyperedges": [],
    "input_tokens": 0,
    "output_tokens": 0
}

with open(output_json, 'w') as f:
    json.dump(output_data, f, indent=2)

print(f"Wrote to {output_json}")
