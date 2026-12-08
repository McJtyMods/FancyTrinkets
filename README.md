FancyTrinkets for NeoForge 26.1.2
================================

Configurable rings, belts, charms and other magical equipment. Requires
Curios API and McJtyLib for NeoForge. The One Probe and JEI are optional.

Use Java 25. The sibling `Multi_neo` workspace includes this checkout
automatically. Standalone builds use the sibling `gradletools.gradle` when
available and fall back to the remote `26.1.2_neo` branch.

From `Multi_neo`:

```sh
./gradlew :FancyTrinkets:build
./gradlew -PportTests :FancyTrinkets:runGameTestServer
./gradlew :FancyTrinkets:runClientData
```

The opt-in game tests cover trinket data, creative tabs, XP crafter recipes and
Curios effects.
