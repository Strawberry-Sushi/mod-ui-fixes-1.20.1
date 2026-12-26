package moduifixes.mixin.minecraft;

import java.util.List;
import java.util.Map;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import moduifixes.BrokenLang;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.server.packs.resources.Resource;

/** 언어 파일을 합치기 전에 글자가 깨진 채 배포된 파일을 뺀다. */
@Mixin(value = ClientLanguage.class, remap = false)
public abstract class ClientLanguageMixin {
    @ModifyVariable(method = "m_235035_", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static List<Resource> moduifixes$dropBroken(List<Resource> resources, String lang, List<Resource> original,
            Map<String, String> out) {
        return BrokenLang.filter(lang, resources);
    }
}
