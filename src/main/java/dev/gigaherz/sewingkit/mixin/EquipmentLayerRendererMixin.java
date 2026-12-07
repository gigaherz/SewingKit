package dev.gigaherz.sewingkit.mixin;

/*
@Mixin(EquipmentLayerRenderer.class)
public class EquipmentLayerRendererMixin
{
    @WrapOperation(
            method="renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V",
            at=@At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    public RenderType asdf(Identifier texture, Operation<RenderType> original)
    {
        if (texture.getNamespace().equals("sewingkit") && texture.getPath().endsWith("_overlay.png"))
            return RenderTypes.armorTranslucent(texture);
        return original.call(texture);
    }
}
*/