class MenuItem {
    private String name;
    private String category;
    private double price;

    public MenuItem(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public double getPrice() {
        return this.price;
    }
}

class BeefMenuItem extends MenuItem {
    BeefMenuItem(String name, String category, double price) {
        super(name, category, price);
    }
}

class ChickenMenuItem extends MenuItem {
    ChickenMenuItem(String name, String category, double price) {
        super(name, category, price);
    }
}

class BeefBurger extends BeefMenuItem {
    public BeefBurger(String name, String category, double price) {
        super(name, category, price);
    }
}

class ChickenNuggets extends ChickenMenuItem {
    public ChickenNuggets(String name, String category, double price) {
        super(name, category, price);
    }
}