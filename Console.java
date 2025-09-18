interface Console {
    String getName();
}

class PlayStation implements Console {
    public String getName() { return "PlayStation 5"; }
}

class Xbox implements Console {
    public String getName() { return "Xbox Series X"; }
}