/** A thermostat whose temperature is validated to stay within 60-80 °F. */
public class SmartThermostat extends SmartDevice {
    private int temperature;

    public SmartThermostat(String name, int temperature) {
        super(name);
        this.temperature = 72;

        if (temperature >= 60 && temperature <= 80) {
            this.temperature = temperature;
        } else {
            System.out.println(name
                    + ": Invalid temperature. Enter a value from 60 to 80\u00B0F."
                    + " Keeping 72\u00B0F.");
        }
    }

    @Override
    public void turnOn() {
        setStatus(true);
        System.out.println(getName() + " is now ON. Temperature set to "
                + temperature + "\u00B0F.");
    }

    @Override
    public void turnOff() {
        setStatus(false);
        System.out.println(getName() + " is now OFF.");
    }

    @Override
    public void adjustSettings(int value) {
        if (value >= 60 && value <= 80) {
            temperature = value;
            System.out.println(getName() + " adjusted to " + temperature + "\u00B0F.");
        } else {
            System.out.println(getName()
                    + ": Invalid temperature. Enter a value from 60 to 80\u00B0F."
                    + " Temperature remains " + temperature + "\u00B0F.");
        }
    }
}
