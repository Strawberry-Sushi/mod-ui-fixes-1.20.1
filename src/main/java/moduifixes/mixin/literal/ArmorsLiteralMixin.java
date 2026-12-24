package moduifixes.mixin.literal;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** 대상의 하드코딩 문구는 LiteralPlugin이 바꾼다. */
@Pseudo
@Mixin(targets = {
        "cte2modpackarmors.item.BloodGlassSwordItem",
        "cte2modpackarmors.item.DesolatingLightStaffItem",
        "cte2modpackarmors.item.LightningEdgeStaffItem",
        "cte2modpackarmors.item.SinfulLightsStaffItem",
        "cte2modpackarmors.item.SoulcursedSkewerDaggerItem",
        "cte2modpackarmors.item.TwinAgonyDaggerItem",
        "cte2modpackarmors.item.UnsealingFateSwordItem",
        "cte2modpackarmors.item.VenomTearsDaggerItem",
}, remap = false)
public abstract class ArmorsLiteralMixin {
}
