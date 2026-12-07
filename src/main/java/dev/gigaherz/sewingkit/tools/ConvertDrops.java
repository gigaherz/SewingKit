package dev.gigaherz.sewingkit.tools;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.Optional;

public class ConvertDrops extends LootModifier
{
    public static final MapCodec<ConvertDrops> CODEC = RecordCodecBuilder.mapCodec(instance ->
            LootModifier.codecStart(instance).and(instance.group(
                ItemPredicate.CODEC.fieldOf("accepted_inputs").forGetter(ConvertDrops::acceptedInputs),
                ItemStackTemplate.CODEC.fieldOf("result").forGetter(ConvertDrops::result)
            )).apply(instance, ConvertDrops::new));

    private final ItemPredicate acceptedInputs;
    private final ItemStackTemplate result;

    public ConvertDrops(@SuppressWarnings("OptionalUsedAsFieldOrParameterType") Optional<Holder<LootItemCondition>> condition, int priority,
                        ItemPredicate acceptedInputs, ItemStackTemplate result)
    {
        super(condition, priority);
        this.acceptedInputs = acceptedInputs;
        this.result = result;
    }

    public ItemPredicate acceptedInputs() {return this.acceptedInputs;}
    public ItemStackTemplate result() {return this.result;}

    @Override
    public ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        return generatedLoot.stream().map(stack -> {
            if (!acceptedInputs.test(stack))
                return stack;

            if (context.getOptional(LootContextParams.TOOL) instanceof ItemStack is) {
                if (context.getOptional(LootContextParams.THIS_ENTITY) instanceof ServerPlayer sp) {
                    var mh = sp.getMainHandItem();
                    if (mh.is(is.getItem())) {

                        if (mh.isDamageableItem() && mh.getDamageValue() < mh.getMaxDamage())
                        {
                            mh.setDamageValue(mh.getDamageValue() + 1);
                        }
                        else
                        {
                            mh.shrink(1);
                        }

                        return result.create();
                    }
                }
            }

            return stack;
        }).collect(ObjectArrayList.toList());
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec()
    {
        return CODEC;
    }
}
