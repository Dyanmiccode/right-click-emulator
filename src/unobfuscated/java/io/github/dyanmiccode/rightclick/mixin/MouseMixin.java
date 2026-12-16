package io.github.dyanmiccode.rightclick.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.github.dyanmiccode.rightclick.Clicks;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;

import static io.github.dyanmiccode.rightclick.RightClickEmulator.CLICKS;
import static io.github.dyanmiccode.rightclick.RightClickEmulator.MAC;

@Mixin(MouseHandler.class)
abstract class MouseMixin {
    @WrapMethod(method = "onButton")
    private void rightClickEmulator$onButton(long window, MouseButtonInfo input, int action,
                                             Operation<Void> original) {
        if (MAC) {
            int button = CLICKS.map(input.button(), action, input.modifiers());
            if (button == Clicks.SKIP) {
                return;
            }
            if (button != input.button()) {
                input = new MouseButtonInfo(button, CLICKS.withoutControl(input.modifiers()));
            }
        }
        original.call(window, input, action);
    }
}
