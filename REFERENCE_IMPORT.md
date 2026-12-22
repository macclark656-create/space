# Reference JAR resource staging

The reference is the supplied roacw-1.2.4.jar. To extract its assets and data for review, run:

```sh
python3 scripts/stage-reference-jar.py /path/to/roacw-1.2.4.jar
```

This writes reference/roacw-1.2.4/ with the original assets and data namespaces and a SHA-256 manifest. The script refuses to overwrite an existing output directory. The reference JAR must be supplied locally; it is not bundled by this script.

This is a staging step, not a gameplay port. Review redistribution permissions before committing extracted assets. The original JAR's compiled classes, mixin configuration and metadata are deliberately not installed. Its old data formats and resource references may need conversion for Minecraft 1.21.1. Move only reviewed, compatible resources into src/main/resources and connect them to registered content. Check the master requirements in issue #3 before adding content outside the approved scope.

A complete port still requires implementing and testing entities, items, abilities, spells, recipes and progression. Staging files does not establish that these features work in game.
