package moduifixes;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** literal.* 믹스인의 대상 클래스에서 Component.literal 호출을 Lit.of로 바꾼다. */
public class LiteralPlugin implements IMixinConfigPlugin {
    @Override
    public void postApply(String targetClassName, ClassNode target, String mixinClassName, IMixinInfo info) {
        if (!mixinClassName.contains(".literal.")) {
            return;
        }
        int count = 0;
        for (MethodNode method : target.methods) {
            for (AbstractInsnNode insn : method.instructions.toArray()) {
                if (insn instanceof MethodInsnNode call && call.owner.equals("net/minecraft/network/chat/Component")
                        && call.name.equals("m_237113_")) {
                    call.owner = "moduifixes/Lit";
                    call.name = "of";
                    call.itf = false;
                    count++;
                }
            }
        }
        if (Boolean.getBoolean("moduifixes.debug")) {
            System.out.println("[moduifixes] literal " + targetClassName + " " + count);
        }
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode target, String mixinClassName, IMixinInfo info) {
    }
}
