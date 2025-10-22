import java.util.Scanner;

public class HomeAutomationController {
    private HomeAutomationFacade homeAutomation;
    private Scanner scanner;

    public HomeAutomationController(HomeAutomationFacade homeAutomation) {
        this.homeAutomation = homeAutomation;
        this.scanner = new Scanner(System.in);
    }


    public void start() {
        String command;

        System.out.println("Welcome to the Home Automation System");


        while (true) {
            System.out.println("\nSelect an action to perform (type 'exit' to quit):");
            System.out.println("1. Watch camera");
            System.out.println("2. Open blinds");
            System.out.println("3. Close blinds");
            System.out.println("4. Set thermostat temperature");
            System.out.println("5. Set lighting brightness");
            System.out.println("6. Set music volume");
            System.out.println("7. View device status");

            command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting the system...");
                break;
            }


            switch (command) {
                case "1":
                    homeAutomation.watchCamera();
                    break;
                case "2":
                    homeAutomation.openBlinds();
                    break;
                case "3":
                    homeAutomation.closeBlinds();
                    break;
                case "4":
                    setThermostatTemperature();
                    break;
                case "5":
                    setLightingBrightness();
                    break;
                case "6":
                    setMusicVolume();
                    break;
                case "7":
                    homeAutomation.viewDeviceStatus();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }

        scanner.close();
    }


    private void setThermostatTemperature() {
        System.out.println("Enter the desired thermostat temperature");
        int temp = Integer.parseInt(scanner.nextLine());
        homeAutomation.setThermostatTemperature(temp);
    }


    private void setLightingBrightness() {
        System.out.println("Enter the desired lighting brightness (0-100):");
        int brightness = Integer.parseInt(scanner.nextLine());
        homeAutomation.setLightingBrightness(brightness);
    }


    private void setMusicVolume() {
        System.out.println("Enter the desired music volume (0-100):");
        int volume = Integer.parseInt(scanner.nextLine());
        homeAutomation.setMusicVolume(volume);
    }
}
