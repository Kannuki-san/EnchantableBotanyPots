package io.github.lapis256.enchantable_botanypots.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.lapis256.enchantable_botanypots.mixinImpl.MixinImplBlockBotanyPot;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(LootTable.class)
public class MixinLootTable {
    @ModifyReturnValue(method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;", at = @At("RETURN"))
    private ObjectArrayList<ItemStack> enchantableBotanyPots$getRandomItems(ObjectArrayList<ItemStack> items, LootParams params) {
        if (params.hasParam(LootContextParams.BLOCK_ENTITY)) {
            MixinImplBlockBotanyPot.applyEnchantmentsToItems(
                items,
                params.getParameter(LootContextParams.BLOCK_ENTITY)
            );
        }
        return items;
    }
}
