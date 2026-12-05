# Cosmetics

![Cosmetics](docs/thumbnail.png)

**Report issues to:** https://github.com/LeivurGargiulo/Cosmetics/issues

Server-side cosmetics for Fabric 26.3 (Java 25): particle trails, `/hat`, and a chat typing indicator. Players need no mod, except to *trigger* the typing indicator.

| Module | What | Config toggle |
|---|---|---|
| `particles` | `/particles [list\|set <id>\|disable\|reload]` (alias `/mp`). JSON presets in `config/cosmetics/particles/` | `particles` |
| `hat` | `/hat` wears the held item, `/hat remove` takes it off (alias `/head`). Respects Curse of Binding | `hat` |
| `typing` | Shows ✎ next to a player's name in the tab list and above their head while they type in chat | `typing` |

Settings: `config/cosmetics.json`. Permissions use fabric-permissions-api (LuckPerms etc.):
`cosmetics.hat`, `cosmetics.hat.bypassbinding`, `cosmetics.hat.prevent.bypass`, `cosmetics.particles`,
`cosmetics.particles.preset.<id>`, `cosmetics.particles.reload` (op), `cosmetics.typing.show`.

**Typing indicator:** a vanilla client sends nothing while you type, so the same jar must be installed on the client of whoever types. Everyone else sees the marker without installing anything.

## Credits
The particle module is ported from [MagicParticles](https://github.com/DrexHD/MagicParticles) by DrexHD (MIT); presets and preset format are compatible. `/hat` and the typing indicator are clean-room implementations (inspired by EssentialsX and WATUT, no code used).
