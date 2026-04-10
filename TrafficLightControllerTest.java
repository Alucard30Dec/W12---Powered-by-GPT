import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TrafficLightControllerTest {

    @Test
    void initialStateShouldBeRedWithZeroTimer() {
        TrafficLightController controller = new TrafficLightController();

        assertEquals(TrafficLightController.LightColor.RED, controller.getCurrentColor());
        assertEquals("Color=RED, Timer=0", controller.getState());
    }

    @Test
    void redShouldStayActiveBeforeConfiguredBoundary() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(4, 2, 3);

        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.RED, controller.getCurrentColor());
        assertEquals("Color=RED, Timer=2", controller.getState());
    }

    @Test
    void redShouldTransitionToGreenAtConfiguredBoundary() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(4, 2, 3);

        controller.tick();
        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());
        assertEquals("Color=GREEN, Timer=0", controller.getState());
    }

    @Test
    void greenShouldTransitionToYellowAtConfiguredBoundary() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(3, 2, 2);

        controller.tick();
        controller.tick();

        controller.tick();
        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.YELLOW, controller.getCurrentColor());
        assertEquals("Color=YELLOW, Timer=0", controller.getState());
    }

    @Test
    void yellowShouldTransitionToRedAtConfiguredBoundary() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(2, 2, 1);

        controller.tick();

        controller.tick();
        controller.tick();

        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.RED, controller.getCurrentColor());
        assertEquals("Color=RED, Timer=0", controller.getState());
    }

    @Test
    void priorityRequestDuringGreenShouldSwitchToYellowOnNextTick() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(5, 2, 2);

        controller.tick();
        controller.tick();

        controller.requestPriority();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.YELLOW, controller.getCurrentColor());
        assertEquals("Color=YELLOW, Timer=0", controller.getState());
    }

    @Test
    void priorityRequestOutsideGreenShouldNotCreateFutureSideEffects() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(4, 2, 2);

        controller.requestPriority();
        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());

        controller.tick();

        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());
        assertEquals("Color=GREEN, Timer=1", controller.getState());
    }

    @Test
    void forceRedShouldImmediatelyResetStateAndHoldRed() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(3, 2, 1);

        controller.tick();
        controller.forceRed(true);
        controller.tick();
        controller.tick();

        assertEquals(TrafficLightController.LightColor.RED, controller.getCurrentColor());
        assertEquals("Color=RED, Timer=0", controller.getState());
    }

    @Test
    void disableForceRedShouldResumeNormalCycleFromRed() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(3, 2, 2);

        controller.forceRed(true);
        controller.tick();
        controller.forceRed(false);

        controller.tick();
        assertEquals(TrafficLightController.LightColor.RED, controller.getCurrentColor());

        controller.tick();
        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());
        assertEquals("Color=GREEN, Timer=0", controller.getState());
    }

    @Test
    void enablingForceRedShouldClearAnyPendingPriorityRequest() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(4, 2, 2);

        controller.tick();
        controller.tick();
        controller.requestPriority();
        controller.forceRed(true);
        controller.forceRed(false);

        controller.tick();
        controller.tick();
        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());

        controller.tick();
        assertEquals(TrafficLightController.LightColor.GREEN, controller.getCurrentColor());
        assertEquals("Color=GREEN, Timer=1", controller.getState());
    }

    @Test
    void setDurationsShouldRejectZeroAndNegativeValues() {
        TrafficLightController controller = new TrafficLightController();

        assertThrows(IllegalArgumentException.class, () -> controller.setDurations(0, 2, 3));
        assertThrows(IllegalArgumentException.class, () -> controller.setDurations(3, -1, 2));
    }

    @Test
    void getStateShouldExposeCurrentColorAndTimer() {
        TrafficLightController controller = new TrafficLightController();
        controller.setDurations(4, 2, 3);

        controller.tick();

        assertEquals("Color=RED, Timer=1", controller.getState());
    }
}
