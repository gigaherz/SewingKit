package dev.gigaherz.sewingkit.loot;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;
import java.util.Optional;

public class RandomDye extends LootItemConditionalFunction
{
    public static final MapCodec<RandomDye> CODEC = RecordCodecBuilder.mapCodec(
            instance -> commonFields(instance)
                    .apply(instance, RandomDye::new)
    );

    public static LootItemConditionalFunction.Builder<?> builder()
    {
        return LootItemConditionalFunction.simpleBuilder(RandomDye::new);
    }

    protected RandomDye(Optional<Holder<LootItemCondition>> condition)
    {
        super(condition);
    }

    @Override
    public MapCodec<? extends LootItemConditionalFunction> codec()
    {
        return CODEC;
    }

    @Override
    protected ItemStack run(ItemStack itemStack, LootContext lootContext)
    {
        return getRandomDye(itemStack, lootContext.getRandom());
    }

    @Override
    protected void validateCustom(ValidationContext context)
    {
    }

    public static ItemStack getRandomDye(ItemStack original, RandomSource rand)
    {
        List<DyeColor> list = Lists.newArrayList();
        list.add(getRandomDye(rand));
        if (rand.nextFloat() > 0.7F)
        {
            list.add(getRandomDye(rand));
        }

        if (rand.nextFloat() > 0.8F)
        {
            list.add(getRandomDye(rand));
        }

        original = DyedItemColor.applyDyes(original, list);

        return original;
    }

    public static DyeColor getRandomDye(RandomSource rand)
    {
        return DyeColor.byId(rand.nextInt(16));
    }
}
