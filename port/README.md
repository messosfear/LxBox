# Kotlin → Java port (work in progress)

Decompiled Java sources for the Android module's Kotlin classes
(`app/android/app/src/main/kotlin`), produced with Vineflower 1.11.1 from the
compiled `.class` files, then repaired with the scripts in `tools/`.

**Status: does not compile yet.** `javac` reports 770 errors across 79 files.
The directory is kept outside the Gradle source sets so the normal build is
unaffected.

## Layout

- `java/` — 156 `.java` files mirroring the Kotlin package layout, plus
  `com/leadaxe/lxbox/support/` helpers that replace Kotlin runtime internals
  (`LxContinuationImpl`, `KotlinResult`, suspend-lambda bases).
- `tools/` — the repair scripts (`fix*.py`), the build/fix pipelines
  (`pipeline*.sh`, `rebuild*.sh`), the `SamArity` / `MethodFind` reflection
  helpers, and the captured classpath (`classpath.txt`) and source list
  (`sources.txt`).

## Reproducing a compile

```sh
javac -nowarn -Xdiags:verbose -Xmaxerrs 10000 -d /tmp/out \
      -cp "$(cat port/tools/classpath.txt)" @port/tools/sources.txt
```

`classpath.txt` was captured from the Gradle `compileDebugJavaWithJavac` task
and still contains the stale `app/build/app/tmp/kotlin-classes/debug` entry,
which must be removed (the Kotlin classes no longer exist once the sources are
ported).

## Remaining error clusters

| count | error |
|------:|-------|
| 303 | `cannot find symbol` (mostly `Object`-typed locals and lambda captures) |
| 24 | `incompatible types` around `CommandClient`/`String`/`Map` (bad casts from `fixmethodcast.py`) |
| 10 | `for-each not applicable to expression type` |
| 9 | `possible lossy conversion from long to int` |
| 8 | `reference to AppFunctionStringTypeMetadata is ambiguous` |
| … | coroutine state-machine artifacts in `BoxCommandClient`, `VpnPlugin`, `BoxService`, `Taildrop`, `BgClient` |

Files with the most errors: `vpn/BoxCommandClient.java` (91), `vpn/VpnPlugin.java`
(71), `vpn/BoxService.java` (56), `vpn/Taildrop.java` (52), `vpn/BgClient.java`
(43), `vpn/BgMethods.java` (38).

## Fixing cycle

1. `javac` with `-Xdiags:verbose` into an error log.
2. Run the matching script from `tools/` (each parses the log and patches the
   sources).
3. Recompile, keep the change if the error count drops.
