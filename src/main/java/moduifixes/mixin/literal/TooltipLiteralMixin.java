package moduifixes.mixin.literal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** 대상의 하드코딩 문구는 LiteralPlugin이 바꾼다. */
@Pseudo
@Mixin(targets = {
        "com.baketsu.mine_and_meals.events.TooltipHandler",
        "net.mcreator.stalwartdungeons.item.AwfulDaggerItem",
        "net.mcreator.stalwartdungeons.item.AwfulGunItem",
        "net.mcreator.stalwartdungeons.item.NetherHammerItem",
        "net.mcreator.stalwartdungeons.item.ShulkerCannonItemItem",
        "net.mcreator.stalwartdungeons.item.ChorundumArmorItem$Helmet",
        "net.mcreator.stalwartdungeons.item.ChorundumArmorItem$Chestplate",
        "net.mcreator.stalwartdungeons.item.ChorundumArmorItem$Leggings",
        "net.mcreator.stalwartdungeons.item.ChorundumArmorItem$Boots",
        "net.mcreator.stalwartdungeons.item.TungstenItem$Helmet",
        "net.mcreator.stalwartdungeons.item.TungstenItem$Chestplate",
        "net.mcreator.stalwartdungeons.item.TungstenItem$Leggings",
        "net.mcreator.stalwartdungeons.item.TungstenItem$Boots",
        "net.mcreator.stalwartdungeons.item.WartedTungstenItem$Helmet",
        "net.mcreator.stalwartdungeons.item.WartedTungstenItem$Chestplate",
        "net.mcreator.stalwartdungeons.item.WartedTungstenItem$Leggings",
        "net.mcreator.stalwartdungeons.item.WartedTungstenItem$Boots",
        "com.nitespring.monsterplus.common.item.CrystalArmour",
        "com.nitespring.monsterplus.common.item.CrystalArrowItem",
        "com.nitespring.monsterplus.common.item.CrystalClumpItem",
        "com.nitespring.monsterplus.common.item.CrystalSword",
}, remap = false)
public abstract class TooltipLiteralMixin {
}
