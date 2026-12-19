package dev.vcexpr.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.vcexpr.EMFBridge;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Why VR players lose their EMF model:
 * vanilla's PlayerRenderer gets its model from {@code context.bakeLayer(ModelLayers.PLAYER)},
 * which EMF hooks. Vivecraft's VRPlayerRenderer instead builds its own mesh (vanilla player
 * + "vrHMD" + optional split hands/feet) and calls {@code LayerDefinition.bakeRoot()} directly,
 * so EMF never sees it.
 * <p>
 * We wrap those bakeRoot() calls and pass the result through EMF as the player layer.
 * EMF keeps parts it doesn't know about (the VR ones), so Vivecraft still finds them.
 */
@Pseudo
@Mixin(targets = "org.vivecraft.client.render.VRPlayerRenderer")
public abstract class VRPlayerRendererMixin {

    @WrapOperation(
        method = "<init>",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/model/geom/builders/LayerDefinition;bakeRoot()Lnet/minecraft/client/model/geom/ModelPart;"
        ),
        require = 0
    )
    private ModelPart vcexpr$routeThroughEMF(
        LayerDefinition definition,
        Operation<ModelPart> original,
        @Local(argsOnly = true, ordinal = 0) boolean slim
    ) {
        ModelPart root = original.call(definition);
        return EMFBridge.applyToVRPlayer(root, slim);
    }
}
