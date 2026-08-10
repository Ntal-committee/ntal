package net.ntal.ntal.init.data.provider;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import net.ntal.ntal.NtalMod;

/**
 * Ntal 声音定义 Provider。
 *
 * <p>模仿 {@code AvaritiaSoundDefinitionsProvider}：生成
 * {@code assets/ntal/sounds.json}。注册声音前，先把 ogg 文件放到
 * {@code src/main/resources/assets/ntal/sounds/} 下，再在
 * {@link #registerSounds()} 里调用 add。</p>
 */
public class NtalSoundDefinitionsProvider extends SoundDefinitionsProvider {

    public NtalSoundDefinitionsProvider(PackOutput output) {
        super(output, NtalMod.MODID);
    }

    @Override
    public void registerSounds() {
        // 示例写法：
        // add(Identifier.fromNamespaceAndPath(NtalMod.MODID, "example_sound"),
        //         definition().with(sound(Identifier.fromNamespaceAndPath(NtalMod.MODID, "example_sound"))));
    }
}
