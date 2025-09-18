interface Controller {
    String getName();
}

class DualSense implements Controller {
    public String getName() { return "DualSense Controller"; }
}

class XboxController implements Controller {
    public String getName() { return "Xbox Controller"; }
}