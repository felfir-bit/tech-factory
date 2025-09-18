public class Main {
    public static void main(String[] args) {
        GamingBundleFactory psBundle = new PlayStationFactory();
        GamingBundleFactory xboxBundle = new XboxFactory();

        Console psConsole = psBundle.createConsole();
        Controller psController = psBundle.createController();

        Console xboxConsole = xboxBundle.createConsole();
        Controller xboxController = xboxBundle.createController();

        System.out.println("PlayStation bundle: " + psConsole.getName() + " + " + psController.getName());
        System.out.println("Xbox bundle: " + xboxConsole.getName() + " + " + xboxController.getName());
    }
}