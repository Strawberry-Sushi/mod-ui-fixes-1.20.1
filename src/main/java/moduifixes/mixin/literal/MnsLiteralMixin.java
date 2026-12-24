package moduifixes.mixin.literal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** 대상의 하드코딩 문구는 LiteralPlugin이 바꾼다. */
@Pseudo
@Mixin(targets = {
        "com.robertx22.addons.dungeon_realm.DungeonAddonEvents$17",
        "com.robertx22.mine_and_slash.database.data.requirements.TagRequirement",
        "com.robertx22.mine_and_slash.database.data.stats.datapacks.test.DataPackStatEffect",
        "com.robertx22.mine_and_slash.database.data.stats.tooltips.NormalStatTooltip",
        "com.robertx22.mine_and_slash.event_hooks.damage_hooks.LivingHurtUtils",
        "com.robertx22.mine_and_slash.event_hooks.my_events.OnMobDeathDrops",
        "com.robertx22.mine_and_slash.event_hooks.player.OnLogin",
        "com.robertx22.mine_and_slash.gui.inv_gui.actions.GuiConfigToggle",
        "com.robertx22.mine_and_slash.gui.screens.atlas_map.AtlasMapScreen",
        "com.robertx22.mine_and_slash.gui.screens.atlas_map.AtlasNodeButton",
        "com.robertx22.mine_and_slash.gui.wiki.reworked.NewWikiScreen",
        "com.robertx22.mine_and_slash.saveclasses.gearitem.gear_parts.SocketData",
        "com.robertx22.mine_and_slash.saveclasses.spells.SpellCastingData",
        "com.robertx22.mine_and_slash.uncommon.coins.Coin$1",
        "com.robertx22.mine_and_slash.uncommon.coins.Coin",
        "com.robertx22.mine_and_slash.uncommon.effectdatas.EffectEvent",
        "com.robertx22.mine_and_slash.uncommon.effectdatas.StatOrderTest$FirstAndSecond",
        "com.robertx22.mine_and_slash.uncommon.testing.tests.DungeonNamesTest",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.ListStatSourcesCommand",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.RunTestCommand",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.auto_salvage.AutoSalvageGenericShow",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.auto_salvage.AutoSalvageHelp",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.auto_salvage.AutoSalvageRunedSockets",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.entity.GiveLoot",
        "com.robertx22.mine_and_slash.vanilla_mc.commands.stats.GiveStat",
        "com.robertx22.mine_and_slash.vanilla_mc.items.SalvageHammerItem",
        "com.robertx22.mine_and_slash.vanilla_mc.new_commands.BuilderToolCommands",
        "com.robertx22.mine_and_slash.vanilla_mc.new_commands.DevCommands",
        "com.robertx22.mine_and_slash.vanilla_mc.new_commands.MercenaryCommands",
        "com.robertx22.mine_and_slash.vanilla_mc.packets.LockTogglePacket",
}, remap = false)
public abstract class MnsLiteralMixin {
}
