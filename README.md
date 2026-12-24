<p align="center">
  <img src="src/main/resources/assets/armortweaks/icon.png" width="128" alt="Armor Tweaks icon">
</p>

<h1 align="center">Armor Tweaks</h1>

A client-side mod that fades or hides the armor you are wearing, so your skin shows. Armor still protects you, and nobody else sees a difference.

Minecraft 1.8.9 (Ornithe), 1.21.1, 1.21.11, 26.1, 26.2, 26.3 and 26.4 (Fabric).

## Install

1. Install [OneConfig](https://modrinth.com/mod/oneconfig) 1.12.1 or newer for your Minecraft version, with the mods it asks for.
2. Put the jar for your Minecraft version in `mods`.

## Use

Click the eye next to your player in the inventory to hide or show your armor. Everything else is in OneConfig under **Armor Tweaks**.

| Setting | Default | Notes |
| --- | --- | --- |
| Hide Armor | Off | Same as the eye button |
| Armor Opacity | 100 | Percent, used while armor is shown |
| Show Toggle in Inventory | On | The eye button |
| Show When Hit | On | Hidden armor comes back for 5 seconds after damage |
| Hide Heads | On | Skulls, pumpkins and other blocks on the head hide too |
| Other Players | Off | Hides and fades armor on everyone else |

A small preview of your player on the settings page shows every change as you make it. You can drag, resize or hide it.

## Limits

- Below 100% opacity the enchantment glint is not drawn.
- Elytra always stay visible.
- Skulls and pumpkins can hide but not fade.
- Two faded players in line: the nearer one's armor can cover the farther one's.
- Some shader packs still draw the shadow of faded armor.

## Develop

`./gradlew buildAndCollect` builds every version into `build/libs/`.

## Credits

The eye button and the 5 seconds after a hit follow Bedrock Edition's armor hiding preview.

## License

MIT, see [LICENSE](LICENSE).
