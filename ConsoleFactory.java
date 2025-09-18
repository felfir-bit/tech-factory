class ConsoleFactory {
    public Console createConsole(String type) {
        if (type.equalsIgnoreCase("PlayStation")) {
            return new PlayStation();
        } else if (type.equalsIgnoreCase("Xbox")) {
            return new Xbox();
        } else {
            throw new IllegalArgumentException("Invalid console type: " + type);
        }
    }
}