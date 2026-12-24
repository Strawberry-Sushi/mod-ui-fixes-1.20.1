package moduifixes.mixin.literal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** 대상의 하드코딩 문구는 LiteralPlugin이 바꾼다. */
@Pseudo
@Mixin(targets = {
        "io.github.tofodroid.mods.mimi.common.block.AColoredBlock",
        "io.github.tofodroid.mods.mimi.common.block.BlockConductor",
        "io.github.tofodroid.mods.mimi.common.block.BlockEffectEmitter",
        "io.github.tofodroid.mods.mimi.common.block.BlockLedCube",
        "io.github.tofodroid.mods.mimi.common.block.BlockListener",
        "io.github.tofodroid.mods.mimi.common.block.BlockReceiver",
        "io.github.tofodroid.mods.mimi.common.block.BlockRelay",
        "io.github.tofodroid.mods.mimi.common.block.legacycompat.BlockBroadcaster",
        "io.github.tofodroid.mods.mimi.common.item.ItemGuide",
        "io.github.tofodroid.mods.mimi.common.item.ItemSettingsSync",
        "io.github.tofodroid.mods.mimi.common.item.ItemSourceLinker",
        "io.github.tofodroid.mods.mimi.common.item.legacycompat.ItemFileCaster",
        "io.github.tofodroid.mods.mimi.util.MidiNbtDataUtils",
        "net.mcreator.seadwellers.item.DepthAxeItem",
        "net.mcreator.seadwellers.item.DepthHoeItem",
        "net.mcreator.seadwellers.item.DepthPickaxeItem",
        "net.mcreator.seadwellers.item.DepthShovelItem",
        "net.mcreator.seadwellers.item.DepthSwordItem",
        "net.mcreator.seadwellers.item.DepthItem$1",
        "net.mcreator.seadwellers.item.DepthItem$Boots",
        "net.mcreator.seadwellers.item.DepthItem$Chestplate",
        "net.mcreator.seadwellers.item.DepthItem$Helmet",
        "net.mcreator.seadwellers.item.DepthItem$Leggings",
        "com.legacy.blue_skies.items.tools.weapons.InfusedArcSwordItem",
        "com.legacy.blue_skies.items.tools.weapons.SkySwordItem",
        "dev.shadowsoffire.gateways.item.GatePearlItem",
        "net.abraxator.moresnifferflowers.items.GiantCropItem",
        "net.nikdo53.tinymultiblocklib.test.GhostBlockItem",
        "net.nikdo53.tinymultiblocklib.test.TestBlockItem",
}, remap = false)
public abstract class ItemLiteralMixin {
}
