<p align="center">
  <img src="src/main/resources/assets/armortweaks/icon.png" width="128" alt="Armor Tweaks icon">
</p>

<h1 align="center">Armor Tweaks</h1>

<p align="center">
  <img src="https://img.shields.io/badge/release-coming%20soon-lightgrey" alt="Release: coming soon">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-blue.svg" alt="MIT license"></a>
</p>

## Install

Download the latest release for your Minecraft version and drop it into your `mods` folder, along with [OneConfig](https://modrinth.com/mod/oneconfig) 1.12.1 or newer and the mods it asks for:

| Minecraft | Loader | Java |
| :--- | :---: | :---: |
| 1.8.9 | Ornithe | 25 |
| 1.21.1, 1.21.11 | Fabric | 21 |
| 26.1, 26.2, 26.3, 26.4 | Fabric | 25 |

## Features

- Eye button in the inventory that hides or shows your armor
- Opacity slider, from solid to fully see-through
- Hidden armor comes back for 5 seconds after you take damage
- Skulls, pumpkins and other blocks on the head hide too
- Works on other players' armor, if you turn it on
- Live preview of your player in the settings
- Rules for who shows which armor, where and when: per piece, player, team, server, world, item and more
- Elytra fading, through rules

Only you see the difference, and armor still protects you.

## Rules

The **Rules** tab decides who shows which armor, and when. Rules are read from the top, and the first one that fits a player and a piece sets its opacity. Anything no rule covers uses the normal settings.

| Tab | What you can pick |
| --- | --- |
| Rule | Opacity, pieces (elytra too), and whether it ignores Hide Armor |
| Who | Me, everyone, named players, my team, other teams |
| Where | Singleplayer, multiplayer, named servers or worlds, dimensions, scoreboard titles |
| Armor | Enchanted, durability left, certain items |
| When | Hit, sneaking, sprinting, on the ground, in water, on fire, riding, gliding, using an item, rain, night, health, distance, held item |

A new rule covers only you, everywhere, at 0% opacity.

## Limits

- Below 100% opacity the enchantment glint is not drawn.
- Elytra stay visible unless a rule covers them.
- Skulls and pumpkins can hide but not fade.
- Two faded players in line: the nearer one's armor can cover the farther one's.
- Some shader packs still draw the shadow of faded armor.

What are you doing here without [OneClient](https://polyfrost.org/projects/oneclient)?

Having a problem? [Make an issue.](https://github.com/simply-sunny/armor-tweaks/issues/new/choose)
