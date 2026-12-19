package dev.vcexpr;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;

import java.lang.reflect.Method;
import java.util.NoSuchElementException;

/**
 * Hands Vivecraft's VR player model roots to Entity Model Features exactly the way
 * vanilla's EntityModelSet#bakeLayer would, so EMF swaps in the custom player model
 * (including Just Expressions' animated eyes).
 * <p>
 * EMF is called by reflection so this mod works across EMF versions:
 * newer builds keep the hook in {@code models.EMFModelHandler}, older ones in {@code EMFManager}.
 */
public final class EMFBridge {
    private static final String[] HANDLER_CLASSES = {
        "traben.entity_model_features.models.EMFModelHandler",
        "traben.entity_model_features.EMFManager"
    };

    private static boolean resolved = false;
    private static Method getInstance;
    private static Method inject;

    private EMFBridge() {}

    /**
     * @param root the root Vivecraft just baked
     * @param slim whether this is the slim (Alex) arm variant
     * @return EMF's replacement root, or {@code root} unchanged if nothing applies
     */
    public static ModelPart applyToVRPlayer(ModelPart root, boolean slim) {
        VivecraftExpressions.loadConfig();
        if (!VivecraftExpressions.enabled) return root;

        // Vivecraft also bakes its split armor meshes in the same constructor.
        // Only the player body meshes carry the "vrHMD" part.
        if (!hasChild(root, "vrHMD")) return root;

        boolean split = hasChild(root, "left_hand");
        if (split && !VivecraftExpressions.applyToSplitModels) return root;

        if (!resolve()) return root;

        ModelLayerLocation layer = slim ? ModelLayers.PLAYER_SLIM : ModelLayers.PLAYER;
        try {
            Object handler = getInstance.invoke(null);
            ModelPart result = (ModelPart) inject.invoke(handler, layer, root);
            if (VivecraftExpressions.debugLogging) {
                VivecraftExpressions.LOGGER.info("VR player model (slim={}, split={}) -> {}",
                    slim, split, result == root ? "vanilla (no custom model found)" : "EMF custom model");
            }
            return result != null ? result : root;
        } catch (Throwable t) {
            VivecraftExpressions.LOGGER.error("EMF failed to process a Vivecraft player model; using the default model", t);
            return root;
        }
    }

    private static boolean hasChild(ModelPart part, String name) {
        try {
            part.getChild(name);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private static synchronized boolean resolve() {
        if (resolved) return inject != null;
        resolved = true;

        if (!FabricLoader.getInstance().isModLoaded("entity_model_features")) {
            VivecraftExpressions.LOGGER.warn("Entity Model Features is not installed; nothing to do.");
            return false;
        }

        for (String className : HANDLER_CLASSES) {
            try {
                Class<?> c = Class.forName(className);
                Method gi = c.getMethod("getInstance");
                Method in = c.getMethod("injectIntoModelRootGetter", ModelLayerLocation.class, ModelPart.class);
                getInstance = gi;
                inject = in;
                VivecraftExpressions.LOGGER.info("Hooked EMF through {}", className);
                return true;
            } catch (ClassNotFoundException | NoSuchMethodException ignored) {
                // try the next layout
            }
        }
        VivecraftExpressions.LOGGER.error("Couldn't find EMF's model hook. This EMF version isn't supported yet.");
        return false;
    }
}
