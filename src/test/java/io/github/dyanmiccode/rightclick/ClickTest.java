package io.github.dyanmiccode.rightclick;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClickTest {
    private static final int PRESS = 1;
    private static final int RELEASE = 0;

    @ParameterizedTest
    @CsvSource({"GLFW,0,1,2,8", "SDL,1,3,64,1024", "SDL,1,3,128,2048"})
    void controlClick(String backend, int left, int right, int ctrl, int command) {
        Clicks clicks = backend.equals("SDL") ? Clicks.SDL : Clicks.GLFW;
        clicks.reset();
        assertEquals(right, clicks.map(left, PRESS, ctrl));
        assertEquals(right, clicks.map(left, RELEASE, 0));
        assertEquals(right, clicks.map(left, PRESS, ctrl | 1));
        assertEquals(1, clicks.withoutControl(ctrl | 1));
        assertEquals(right, clicks.map(left, RELEASE, ctrl));
        assertEquals(left, clicks.map(left, PRESS, command));
        assertEquals(left, clicks.map(left, RELEASE, 0));
        assertEquals(left, clicks.map(left, PRESS, 0));
        assertEquals(left, clicks.map(left, RELEASE, ctrl));
        assertEquals(2, clicks.map(2, PRESS, ctrl));
        assertEquals(2, clicks.map(2, RELEASE, 0));
        assertEquals(right, clicks.map(right, PRESS, ctrl));
        assertEquals(right, clicks.map(right, RELEASE, 0));
    }

    @ParameterizedTest
    @CsvSource({"GLFW,0,1,2", "SDL,1,3,64", "SDL,1,3,128"})
    void overlappingHoldsAndFocusLoss(String backend, int left, int right, int ctrl) {
        Clicks clicks = backend.equals("SDL") ? Clicks.SDL : Clicks.GLFW;
        clicks.reset();
        assertEquals(right, clicks.map(right, PRESS, 0));
        assertEquals(Clicks.SKIP, clicks.map(left, PRESS, ctrl));
        assertEquals(Clicks.SKIP, clicks.map(right, RELEASE, 0));
        assertEquals(right, clicks.map(left, RELEASE, 0));

        assertEquals(right, clicks.map(left, PRESS, ctrl));
        assertEquals(Clicks.SKIP, clicks.map(right, PRESS, ctrl));
        assertEquals(Clicks.SKIP, clicks.map(left, RELEASE, 0));
        assertEquals(right, clicks.map(right, RELEASE, 0));

        clicks.map(left, PRESS, ctrl);
        clicks.reset();
        assertEquals(right, clicks.map(right, PRESS, 0));
        assertEquals(right, clicks.map(right, RELEASE, 0));
        assertEquals(left, clicks.map(left, PRESS, 0));
        assertEquals(left, clicks.map(left, RELEASE, 0));
    }
}
