# CLI-Swimming-File-Parser

Attempts to read swimming records into swimmer and event arrays.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Attempts to read swimming records into swimmer and event arrays.

## Stack and structure

Java SE; Java SE. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" swimming1.Swimming1
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `swimming1.Swimming1`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- swimming.txt: Mixed three-field hash-delimited records: digit-leading swimmer rows (numeric identifier#person name#code), and event rows (event description#hyphenated date#comma-separated identifiers). Exact third-field semantics are not implemented in source.

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. Entrypoint `swimming1.Swimming1` exited successfully in a headless local process; output correctness was not generally asserted. After parser repair, a focused fixture test classified two synthetic swimmers and one event. 

Repairs:

- Moved line classification into the reading loop to avoid reading beyond EOF.

## Known limitations

- Consumes two lines per iteration then reads after EOF; arrays not meaningfully populated.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
