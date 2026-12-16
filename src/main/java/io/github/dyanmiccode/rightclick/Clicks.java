package io.github.dyanmiccode.rightclick;

/** Maps physical presses and their matching releases on the client thread. */
public final class Clicks {
    public static final int SKIP = -1;
    public static final Clicks GLFW = new Clicks(0, 1, 0x02);
    public static final Clicks SDL = new Clicks(1, 3, 0x40 | 0x80);

    private final int left;
    private final int right;
    private final int control;
    private boolean emulating;
    private boolean physicalRight;

    Clicks(int left, int right, int control) {
        this.left = left;
        this.right = right;
        this.control = control;
    }

    public int map(int button, int action, int modifiers) {
        if (action != 0 && action != 1) {
            return button;
        }

        boolean pressed = action == 1;
        if (button == right) {
            physicalRight = pressed;
            // Two devices can hold the same logical button at once.
            return emulating ? SKIP : right;
        }
        if (button != left) {
            return button;
        }

        // Sample Control only at button-down. Changing modifiers mid-drag
        // must never move the release to a different logical button.
        if (pressed) {
            emulating = (modifiers & control) != 0;
        }
        if (!emulating) {
            return left;
        }
        if (!pressed) {
            emulating = false;
        }
        return physicalRight ? SKIP : right;
    }

    public int withoutControl(int modifiers) {
        return modifiers & ~control;
    }

    public void reset() {
        emulating = false;
        physicalRight = false;
    }
}
