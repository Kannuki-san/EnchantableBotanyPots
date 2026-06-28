package io.github.lapis256.enchantable_botanypots.mixin.botanyPotsTiers;

import com.ultramega.botanypotstiers.PotTiers;
import com.ultramega.botanypotstiers.block.TieredBlockEntityBotanyPot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;


@Pseudo
@Mixin(value = TieredBlockEntityBotanyPot.class, remap = false)
public interface AccessorTieredBlockEntityBotanyPot {
    @Accessor
    PotTiers getTier();
}
