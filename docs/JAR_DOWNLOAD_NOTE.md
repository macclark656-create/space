# JAR download note

When retrieving the built Ashen Remnants mod from GitHub, retrieve the **JAR artifact only**.

- Use the latest successful **Build mod JAR** workflow run on `main`.
- Download the artifact named `ashen-remnants-jar`.
- Use the `.jar` file inside that artifact.
- Do not create, package, or provide a separate source-code ZIP.
- The workflow already uploads `build/libs/*.jar` only; it does not upload a source ZIP.

Note: GitHub may wrap downloaded workflow artifacts in a ZIP container. If that happens, extract the JAR from the container; the requested deliverable remains the JAR, not a ZIP project package.
