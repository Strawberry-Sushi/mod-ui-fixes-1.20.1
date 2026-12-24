package moduifixes.mixin.literal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** 대상의 하드코딩 문구는 LiteralPlugin이 바꾼다. */
@Pseudo
@Mixin(targets = {
        "io.github.tofodroid.mods.mimi.common.item.IInstrumentItem",
}, remap = false)
public interface InterfaceLiteralMixin {
}
