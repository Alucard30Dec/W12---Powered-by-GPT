public class TrafficLightController {

    public enum LightColor {
        RED,
        YELLOW,
        GREEN
    }

    private LightColor currentColor = LightColor.RED;

    private int greenDuration = 5;
    private int yellowDuration = 2;
    private int redDuration = 5;

    private int timer = 0;
    private boolean forceRedEnabled = false;
    private boolean priorityRequested = false;

    public void tick() {
        if (forceRedEnabled) {
            currentColor = LightColor.RED;
            timer = 0;
            return;
        }

        timer++;

        switch (currentColor) {
            case GREEN:
                if (priorityRequested || timer >= greenDuration) {
                    currentColor = LightColor.YELLOW;
                    timer = 0;
                    priorityRequested = false;
                }
                break;
            case YELLOW:
                if (timer >= yellowDuration) {
                    currentColor = LightColor.RED;
                    timer = 0;
                }
                break;
            case RED:
                if (timer >= redDuration) {
                    currentColor = LightColor.GREEN;
                    timer = 0;
                }
                break;
            default:
                throw new IllegalStateException("Unsupported light color: " + currentColor);
        }
    }

    public void requestPriority() {
        if (!forceRedEnabled && currentColor == LightColor.GREEN) {
            priorityRequested = true;
        }
    }

    public void forceRed(boolean enable) {
        forceRedEnabled = enable;
        if (enable) {
            currentColor = LightColor.RED;
            timer = 0;
            priorityRequested = false;
        }
    }

    public String getState() {
        return "Color=" + currentColor + ", Timer=" + timer;
    }

    public void setDurations(int green, int yellow, int red) {
        if (green <= 0 || yellow <= 0 || red <= 0) {
            throw new IllegalArgumentException("Durations must be greater than 0");
        }

        greenDuration = green;
        yellowDuration = yellow;
        redDuration = red;
    }

    public LightColor getCurrentColor() {
        return currentColor;
    }
}
