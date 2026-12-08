FancyTrinkets for Fabric 26.1.2
===========================

Configurable rings, belts, charms and other magical equipment, using
[Trinkets Updated](https://modrinth.com/mod/trinkets-updated) 4.0.1+26.1.
Requires Fabric API, Forge Config API Port and McJtyLib for Fabric. The One Probe
and JEI integrations use their Fabric releases.

Use Java 25 and the Gradle 9.5.1 wrapper. The sibling `Multi_fabric` workspace
includes this checkout automatically. Standalone builds use the sibling
`gradletools.gradle` when available and fall back to the remote `26.1.2_fabric`
branch.

From `Multi_fabric`:

```
./gradlew :FancyTrinkets:build
./gradlew -PportTests :FancyTrinkets:runGameTestServer
./gradlew -Penable_individual_runs :FancyTrinkets:runDatagen
```

The game tests cover data persistence, all 34 XP recipes, equipment effects,
hotkeys, damage reduction, and loot drops. Add `-PportTests -PclientSmoke
-Penable_individual_runs` to `:FancyTrinkets:runClient` for the disposable client
scene. Port checks are excluded from normal release builds.
