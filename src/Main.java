public class Main {
    public static void main(String[] args) {

        Device light = new Light();
        Device musicSystem = new MusicSystem();
        Device thermostat = new Thermostat();
        Device doorbell = new SmartDoorbell();
        Device siren = new Siren();


        light = new VoiceControlDecorator(new EnergySavingDecorator(light));
        musicSystem = new RemoteAccessDecorator(new EnergySavingDecorator(musicSystem));
        HomeAutomationFacade homeAutomation = new HomeAutomationFacade(light, musicSystem, thermostat, doorbell, siren);
        HomeAutomationController controller = new HomeAutomationController(homeAutomation);
        controller.start();
    }
}
