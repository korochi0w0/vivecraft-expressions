# Troubleshooting and FAQ

## Troubleshooting
**VR players still have vanilla eyes**
1. Check that the Just Expressions pack is enabled and works on non-VR players first.
2. Set `debugLogging=true`, restart, and look in `logs/latest.log` for `vivecraft_expressions`:

| Log line | Meaning |
|---|---|
| `Hooked EMF through ...` | EMF was found. Good. |
| `VR player model ... -> EMF custom model` | It's working. |
| `VR player model ... -> vanilla (no custom model found)` | EMF found no player model. Check the pack is enabled and above other packs. |
| `Entity Model Features is not installed` | Install EMF and ETF. |
| `Couldn't find EMF's model hook` | Unsupported EMF version. Please open an issue with your EMF version. |
| *(no `VR player model` lines at all)* | The mixin didn't attach to your Vivecraft version. Please open an issue with your Vivecraft version. |

**Eyes don't animate on some players, VR or not**: Just Expressions needs a few extra pixels drawn on the
player's skin for animated eyes. See the pack's Modrinth page for the skin setup.

**Arms or legs look broken on VR players**: set `applyToSplitModels=false`, or switch Vivecraft's player model
style to *vanilla* in its settings.

If you're still stuck, [open an issue](../../../issues) and attach your `latest.log` plus your mod list.

## FAQ
**Does this make Minecraft VR?** No. That's [Vivecraft](https://modrinth.com/mod/vivecraft). This only fixes how
VR players' faces look.

**Do I need it if I don't use VR?** Yes, if you want to see *other* VR players' animated faces. You also need
Vivecraft installed: it's what draws VR players on your screen.

**Forge / NeoForge / other versions?** Only Fabric 1.20.1 for now. The approach is version-independent, so ports
are possible.

**Is it compatible with OptiFine?** Use EMF/ETF instead. OptiFine CEM isn't supported.

[Back to README](../README.md)
