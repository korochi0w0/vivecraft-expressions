# How it works

In vanilla Minecraft, the player renderer gets its model by asking the game for the `minecraft:player` model
layer (`EntityModelSet.bakeLayer`). **Entity Model Features hooks exactly that call**, which is how it swaps in
custom `.jem` models such as Just Expressions.

Vivecraft draws VR players with its own `VRPlayerRenderer`. It builds a custom mesh (the standard player model
plus a headset part and, depending on settings, separate hands and feet) and bakes it **directly** with
`LayerDefinition.bakeRoot()`. That call skips `bakeLayer`, so EMF never sees VR players and they stay vanilla.

This mod wraps those `bakeRoot()` calls inside `VRPlayerRenderer`'s constructor (a MixinExtras `@WrapOperation`)
and passes each VR body model through EMF as `minecraft:player`, or `player_slim` for slim skins. EMF keeps any
model parts it doesn't recognise, so Vivecraft's headset and split limbs are still found and animated normally,
while the parts from the resource pack (eyes, eyelids and so on) are added and animated by EMF.
Vivecraft's VR armor meshes, baked in the same constructor, are detected (no `vrHMD` part) and left alone.

Source: [`VRPlayerRendererMixin`](../src/main/java/dev/vcexpr/mixin/VRPlayerRendererMixin.java),
[`EMFBridge`](../src/main/java/dev/vcexpr/EMFBridge.java).

[Back to README](../README.md)
