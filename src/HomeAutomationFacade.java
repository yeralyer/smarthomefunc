public class HomeAutomationFacade {
    private Device light;
    private Device musicSystem;
    private Device thermostat;
    private Device doorbell;
    private Device siren;


    private int thermostatTemperature;
    private int lightBrightness;
    private int musicVolume;

    public HomeAutomationFacade(Device light, Device musicSystem, Device thermostat, Device doorbell, Device siren) {
        this.light = light;
        this.musicSystem = musicSystem;
        this.thermostat = thermostat;
        this.doorbell = doorbell;
        this.siren = siren;


        this.thermostatTemperature = 0;
        this.lightBrightness = 0;
        this.musicVolume = 0;
    }


    public void viewDeviceStatus() {
        System.out.println("\nCurrent Device Status:");
        System.out.println("Light status: ON/OFF");
        System.out.println("Music system status: Playing music");
        System.out.println("Thermostat is set to: " + thermostatTemperature + "°C");
        System.out.println("Light brightness: " + lightBrightness + "%");
        System.out.println("Music volume: " + musicVolume + "%");
    }


    public void watchCamera() {
        System.out.println("Security camera is now live.");
    }


    public void openBlinds() {
        System.out.println("Blinds are now open.");
    }

    public void closeBlinds() {
        System.out.println("Blinds are now closed.");
    }


    public void setThermostatTemperature(int temperature) {
        this.thermostatTemperature = temperature;
        System.out.println("Thermostat set to " + temperature + "°C.");
    }

    public void setLightingBrightness(int level) {
        this.lightBrightness = level;
        System.out.println("Lighting brightness set to " + level + "%.");
    }

    public void setMusicVolume(int volume) {
        this.musicVolume = volume;
        System.out.println("Music volume set to " + volume + "%.");
    }
}
