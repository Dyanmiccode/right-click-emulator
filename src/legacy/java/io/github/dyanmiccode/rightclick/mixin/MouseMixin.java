package io.github.dyanmiccode.rightclick.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.github.dyanmiccode.rightclick.Clicks;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;

import static io.github.dyanmiccode.rightclick.RightClickEmulator.CLICKS;
import static io.github.dyanmiccode.rightclick.RightClickEmulator.MAC;

@Mixin(Mouse.class)
abstract class MouseMixin {
    @WrapMethod(method = "onMouseButton")
    private void rightClickEmulator$onButton(long window, int button, int action, int modifiers,
                                             Operation<Void> original) {
        int mapped = MAC ? CLICKS.map(button, action, modifiers) : button;
        if (mapped != Clicks.SKIP) {
            int flags = mapped == button ? modifiers : CLICKS.withoutControl(modifiers);
            original.call(window, mapped, action, flags);
        }
    }
}
