package io.github.dyanmiccode.rightclick.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.github.dyanmiccode.rightclick.Clicks;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;

import static io.github.dyanmiccode.rightclick.RightClickEmulator.CLICKS;
import static io.github.dyanmiccode.rightclick.RightClickEmulator.MAC;

@Mixin(Mouse.class)
abstract class MouseMixin {
    @WrapMethod(method = "onMouseButton")
    private void rightClickEmulator$onButton(long window, MouseInput input, int action,
                                             Operation<Void> original) {
        if (MAC) {
            int button = CLICKS.map(input.button(), action, input.modifiers());
            if (button == Clicks.SKIP) {
                return;
            }
            if (button != input.button()) {
                input = new MouseInput(button, CLICKS.withoutControl(input.modifiers()));
            }
        }
        original.call(window, input, action);
    }
}
