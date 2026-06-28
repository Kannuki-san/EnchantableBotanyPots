package io.github.lapis256.enchantable_botanypots.mixin.botanyPots;

import net.darkhax.botanypots.block.BlockEntityBotanyPot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;


@Pseudo
@Mixin(value = BlockEntityBotanyPot.class, remap = false)
public interface AccessorBlockEntityBotanyPot {
    @Accessor
    void setGrowthTime(int growthTime);

    @Accessor
    void setHarvestDelay(int harvestDelay);

    @Accessor
    void setExportDelay(int exportDelay);
}
