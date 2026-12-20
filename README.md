# Chest Cavity Apothic Compatibility Mod

## What this mod does
This mod fixes a compatibility issue between the Chest Cavity and Apothic Attributes mods.

When entering a world with both mods installed, it gives an "Invalid player data" error due to a handler detecting an AttributeMap object being modified by Chest Cavity without an owner being set. This mod fixes it by bypassing Apothic Attributes' handler specifically during entity construction, allowing the handler to function normally outside of the conditions where Chest Cavity modifies entities.

This mod addresses the Apothic Attributes handler generally and may fix similar "Invalid player data" issues related to Apothic Attributes with other mods, however it was made specifically for use with Chest Cavity and has not been tested outside of one modpack. If anyone wishes to expand on this mod to make it more widely usable, feel free, but given that I don't have the time or energy to test it with other mods, Chest Cavity will remain a dependency for it.