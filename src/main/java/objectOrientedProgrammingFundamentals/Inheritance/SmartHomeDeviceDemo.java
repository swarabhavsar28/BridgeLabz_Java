package objectOrientedProgrammingFundamentals.Inheritance;

/*
Single Inheritance - Sample Problem 2: Smart Home Devices
Model Device as the superclass (deviceId, status) and Thermostat as the subclass
(temperatureSetting).

Hint =>
Keep Device general and specialize Thermostat with temperatureSetting and displayStatus().

Explanation =>
Demonstrates single inheritance for smart-home device state extension.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class SmartHomeDeviceDemo {
    static class Device {
        private String deviceId;
        private String status;

        public Device(String deviceId, String status) {
            this.deviceId = deviceId;
            this.status = status;
        }

        public void displayStatus() {
            System.out.println("Device ID: " + deviceId + " | Status: " + status);
        }
    }

    static class Thermostat extends Device {
        private double temperatureSetting;

        public Thermostat(String deviceId, String status, double temperatureSetting) {
            super(deviceId, status);
            this.temperatureSetting = temperatureSetting;
        }

        @Override
        public void displayStatus() {
            super.displayStatus();
            System.out.printf("Temperature Setting: %.1f C%n", temperatureSetting);
        }
    }

    public static void main(String[] args) {
        Thermostat thermostat = new Thermostat("THM-01", "ON", 22.5);
        thermostat.displayStatus();
    }
}
