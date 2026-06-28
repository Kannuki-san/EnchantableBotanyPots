package io.github.lapis256.enchantable_botanypots.integration

import com.ultramega.botanypotstiers.block.TieredBlockBotanyPot
import io.github.lapis256.enchantable_botanypots.EnchantableBotanyPots
import io.github.lapis256.enchantable_botanypots.mixinImpl.MixinImplBlockEntityBotanyPot
import net.darkhax.botanypots.block.BlockBotanyPot
import snownee.jade.api.BlockAccessor
import snownee.jade.api.IBlockComponentProvider
import snownee.jade.api.ITooltip
import snownee.jade.api.IWailaClientRegistration
import snownee.jade.api.IWailaPlugin
import snownee.jade.api.WailaPlugin
import snownee.jade.api.config.IPluginConfig


@WailaPlugin
class Jade : IWailaPlugin, IBlockComponentProvider {

    override fun registerClient(registration: IWailaClientRegistration) {
        registration.registerBlockComponent(this, TieredBlockBotanyPot::class.java)
        registration.registerBlockComponent(this, BlockBotanyPot::class.java)
    }

    override fun appendTooltip(tooltip: ITooltip, accessor: BlockAccessor, config: IPluginConfig) {
        val enchantments = MixinImplBlockEntityBotanyPot.getEnchantments(accessor.blockEntity) ?: return
        enchantments.forEach { (e, l) -> tooltip.add(e.getFullname(l)) }
    }

    override fun getUid() = EnchantableBotanyPots.rl("enchantments")
}
