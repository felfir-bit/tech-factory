class ControllerFactory {
    public Controller createController(String type) {
        if (type.equalsIgnoreCase("DualSense")) {
            return new DualSense();
        } else if (type.equalsIgnoreCase("Xbox")) {
            return new XboxController();
        } else {
            throw new IllegalArgumentException("Invalid controller type: " + type);
        }
    }
}
