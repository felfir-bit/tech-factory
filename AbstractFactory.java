interface GamingBundleFactory {
    Console createConsole();
    Controller createController();
}

class PlayStationFactory implements GamingBundleFactory {
    private final ConsoleFactory consoleFactory = new ConsoleFactory();
    private final ControllerFactory controllerFactory = new ControllerFactory();

    public Console createConsole() {
        return consoleFactory.createConsole("PlayStation");
    }

    public Controller createController() {
        return controllerFactory.createController("DualSense");
    }
}

class XboxFactory implements GamingBundleFactory {
    private final ConsoleFactory consoleFactory = new ConsoleFactory();
    private final ControllerFactory controllerFactory = new ControllerFactory();

    public Console createConsole() {
        return consoleFactory.createConsole("Xbox");
    }

    public Controller createController() {
        return controllerFactory.createController("Xbox");
    }
}