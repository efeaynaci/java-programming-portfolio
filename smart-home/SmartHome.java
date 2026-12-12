/** Runs thermostat and speaker devices through one polymorphic interface, including invalid settings. */
public class SmartHome {
    public static void main(String[] args) {
        // SmartDevice[] can hold both subclasses because they extend SmartDevice.
        SmartDevice[] devices = {
            new SmartThermostat("Bedroom Thermostat", 72),
            new SmartSpeaker("Kitchen Speaker", 50)
        };

        // Each object runs its own version of the overridden methods.
        for (SmartDevice device : devices) {
            device.displayStatus();
            device.turnOn();

            if (device instanceof SmartThermostat) {
                device.adjustSettings(68);
            } else if (device instanceof SmartSpeaker) {
                device.adjustSettings(100);
            }

            device.turnOff();
            System.out.println();
        }

        System.out.println("Testing setting limits and invalid values:");
        for (SmartDevice device : devices) {
            device.turnOn();
            device.displayStatus();

            // The device checks the values; the driver does not validate them.
            if (device instanceof SmartThermostat) {
                device.adjustSettings(60);
                device.adjustSettings(59);
                device.adjustSettings(80);
                device.adjustSettings(81);
            } else if (device instanceof SmartSpeaker) {
                device.adjustSettings(0);
                device.adjustSettings(-1);
                device.adjustSettings(100);
                device.adjustSettings(101);
            }

            device.turnOff();
            device.displayStatus();
            System.out.println();
        }
    }
}
