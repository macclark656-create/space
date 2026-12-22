#!/usr/bin/env python3
"""Stage reference JAR resources for review; does not install old compiled code."""
import argparse
import hashlib
import json
from pathlib import Path, PurePosixPath
import zipfile

def main():
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument("jar", type=Path)
    p.add_argument("--output", type=Path, default=Path("reference/roacw-1.2.4"))
    args = p.parse_args()
    if args.output.exists():
        p.error("output already exists; choose a new directory")
    entries = []
    with zipfile.ZipFile(args.jar) as jar:
        for item in jar.infolist():
            name = item.filename
            parts = PurePosixPath(name).parts
            if item.is_dir() or not parts or parts[0] not in ("assets", "data"):
                continue
            if name.startswith("/") or ".." in parts or "\\" in name:
                raise ValueError("Unsafe archive path: " + name)
            entries.append((name, jar.read(item)))
    args.output.mkdir(parents=True)
    manifest = []
    for name, data in entries:
        dest = args.output.joinpath(*PurePosixPath(name).parts)
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(data)
        manifest.append({"path": name, "sha256": hashlib.sha256(data).hexdigest(), "bytes": len(data)})
    (args.output / "manifest.json").write_text(json.dumps(manifest, indent=2) + "\n", encoding="utf-8")
    print(f"Staged {len(entries)} resources in {args.output}")

if __name__ == "__main__":
    main()
