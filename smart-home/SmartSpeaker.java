/** A speaker whose volume is validated to stay within 0-100%. */
public class SmartSpeaker extends SmartDevice {
    private int volume;

    public SmartSpeaker(String name, int volume) {
        super(name);
        this.volume = 50;

        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        } else {
            System.out.println(name
                    + ": Invalid volume. Enter a value from 0 to 100%."
                    + " Keeping 50%.");
        }
    }

    @Override
    public void turnOn() {
        setStatus(true);
        System.out.println(getName() + " is now ON. Playing music...");
    }

    @Override
    public void turnOff() {
        setStatus(false);
        System.out.println(getName() + " is now OFF. Music paused.");
    }

    @Override
    public void adjustSettings(int value) {
        if (value >= 0 && value <= 100) {
            volume = value;
            System.out.println(getName() + " volume set to " + volume + "%.");
        } else {
            System.out.println(getName()
                    + ": Invalid volume. Enter a value from 0 to 100%."
                    + " Volume remains " + volume + "%.");
        }
    }
}
