# Too Many Shortcuts (UNOFFICIAL)

Client-side backport for Minecraft 1.20.1. Open Options > Controls > Key Binds to search bindings, filter conflicts, assign modifiers and add alternative keys. Includes hotbar scrolling, auto-jump and player model layer shortcuts.

Install Fabric Loader 0.16.14 or newer, Fabric API and Fabric Language Kotlin 1.13.5+kotlin.2.2.10 or newer. Use Java 17. Test in a separate profile first. Back up options.txt and too_many_shortcuts.json before changing keybindings. Avoid combining with Amecs, NMUK or other mods replacing the same screen.

Based on [Too Many Shortcuts 0.0.14](https://github.com/wyatt-herkamp/too-many-shortcuts/tree/8403156974aa0c6685dcdffeaf26473c6a714c6b) by KingTux and Siphalor. See [original project](https://modrinth.com/mod/too-many-shortcuts), LICENSE and NOTICE. Apache-2.0.

Build using JDK 21 and Gradle 8.14.3. Run `gradle -b check.gradle clean runClient` for the isolated probe and then `gradle clean build` to produce Java 17 bytecode. The probe uses a mock client instance to exercise registration, modifiers, alternate key propagation and configuration round-trips. Live menu layout and physical inputs have not been tested.

AI assisted with the backport, tests and documentation.
