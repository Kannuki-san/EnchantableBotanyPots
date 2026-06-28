package io.github.lapis256.enchantable_botanypots

import io.github.lapis256.enchantable_botanypots.item.EnchantableBotanyPotsBlockItem
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.Item.Properties
import net.minecraftforge.eventbus.api.EventPriority
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegisterEvent
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import thedarkcolour.kotlinforforge.forge.MOD_BUS


@Mod(EnchantableBotanyPots.MOD_ID)
object EnchantableBotanyPots {
    const val MOD_ID = "enchantable_botanypots"
    const val MOD_NAME = "Enchantable BotanyPots"

    @JvmField
    val LOG: Logger = LoggerFactory.getLogger(MOD_NAME)

    init {
        MOD_BUS.addListener(EventPriority.LOWEST, ::registerItems)
    }

    fun rl(path: String) = ResourceLocation(MOD_ID, path)

    private fun registerItems(event: RegisterEvent) {
        event.register(ForgeRegistries.Keys.ITEMS) { helper ->
            val potItems = ForgeRegistries.ITEMS.entries
                .filter { (key, item) ->
                    Utils.supportedNamespace(key.location()) && item is BlockItem
                }

            LOG.info("Registering ${potItems.size} BotanyPots items")
            potItems.forEach { (key, item) ->
                helper.register(
                    key.location(),
                    EnchantableBotanyPotsBlockItem((item as BlockItem).block, Properties())
                )
            }
        }
    }
}
