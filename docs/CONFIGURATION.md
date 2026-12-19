# Configuration and compatibility

## Configuration
A config file is created on first launch at `config/vivecraft_expressions.properties`:

```properties
enabled=true
applyToSplitModels=true
debugLogging=false
```

| Option | Default | What it does |
|---|---|---|
| `enabled` | `true` | Master on/off switch. |
| `applyToSplitModels` | `true` | Also apply EMF models to Vivecraft's *split arms* and *split arms and legs* body styles. Turn this off if a pack that reshapes arms or legs looks wrong on those styles. |
| `debugLogging` | `false` | Writes a line to the log for every VR model, saying whether EMF gave it a custom model. |

Changes apply after reloading resources (**F3 + T**) or restarting.

## Compatibility
- **Vivecraft body styles:** vanilla, split arms, and split arms and legs are all handled.
- **Other EMF packs:** any pack that edits `player.jem` / `player_slim.jem` should now apply to VR players as well.
  Packs that only touch the head (like Just Expressions) are the safest. Packs that rebuild the arms or legs may
  look odd with Vivecraft's split body styles; see `applyToSplitModels` above.
- **EMF versions:** supports both the newer (`EMFModelHandler`) and older (`EMFManager`) internal layouts.
- **Player animation mods** that replace the player model *without* EMF are outside this mod's scope.

## Known limitations
- The mod only affects how VR players' **models** look. It doesn't change any menus or GUIs.
- It needs Vivecraft on the viewer's client. Players without Vivecraft see VR players as normal players, where
  EMF already works.

[Back to README](../README.md)
