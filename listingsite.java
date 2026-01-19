import java.util.ArrayList;
import java.util.Scanner;

interface List {
    public Object addEntry();

    public Object getEntry();

    public int size();
}

class ExampleArrayList implements List {

    ArrayList<String> objects = new ArrayList<>();

    public ExampleArrayList(ArrayList<Object> objects) {
        this(10);

    }

    public ExampleArrayList(int i) {
        this.objects = objects;

    }

    @Override
    public Object addEntry() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("What would you like to sell: ");
        String entry = scanner.nextLine();
        objects.add(entry);
        scanner.close();
        return entry;
    }

    @Override
    public Object getEntry() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an index: ");
        int index = scanner.nextInt();
        return objects.get(index);
    }

    @Override
    public int size() {
        return objects.size();
    }
}

abstract class Item {
    private String name;
    private String attribute;
    private double price;

    Item(String name, String attribute, double price) {
        this.name = name;
        this.attribute = attribute;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAttribute() {
        return attribute;
    }

    public void setAttribute(String attribute) {
        this.attribute = attribute;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Name: " + name + " attribute: " + attribute + " Price: " + price;
    }
}

class Phone extends Item {
    public Phone(String name, String attribute, double price) {
        super(name, attribute, price);
    }

    @Override
    public String toString() {
        return "Name: " + getName() + " attribute: " + getAttribute() + " Price: " + getPrice();
    }

}

class Computer extends Item {
    public Computer(String name, String attribute, double price) {
        super(name, attribute, price);
    }

    @Override
    public String toString() {
        return "Name: " + getName() + " attribute: " + getAttribute() + " Price: " + getPrice();
    }
}

class universitylisting {
    public static void main(String[] args) {

        Item item1 = new Phone("iPhone", "smart", 490.00);
        Item item2 = new Computer("Macbook", "Powerful", 600.50);
        Item item3 = new Phone("Android", "Customizable", 3000.00);
        Item item4 = new Phone("Windows", "User-friendly", 10000.90);
        Item item5 = new Computer("Chromebook", "Inexpensive", 4500.98);
        ArrayList<Item> objects = new ArrayList<>();

        objects.add(item1);
        objects.add(item2);
        objects.add(item3);
        objects.add(item4);
        objects.add(item5);

        while (true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Are you looking to purchase? or enter 'sell' to create listing: ");
            String search = scanner.nextLine();
            String selling = "sell";
            if (search.equalsIgnoreCase(selling)) {
                System.out.println("Great, what would you like to sell: ");
                String itemType = scanner.nextLine();
                System.out.println("What kind: ");
                String itemName = scanner.nextLine();
                System.out.println("Enter an attribute: ");
                String itemAttribute = scanner.nextLine();
                System.out.println("Enter Price: ");
                double itemPrice = scanner.nextDouble();
                scanner.nextLine();

                String typeOne = "Phone";
                String typeTwo = "Computer";

                if (itemType.equalsIgnoreCase(typeOne)) {
                    Item itemTypePhone = new Phone(itemName, itemAttribute, itemPrice);
                    objects.add(itemTypePhone);
                } else if (itemType.equalsIgnoreCase(typeTwo)) {
                    Item itemTypeComp = new Computer(itemName, itemAttribute, itemPrice);
                    objects.add(itemTypeComp);
                } else {
                    System.out.println("Invalid item type");
                }
                for (Item item : objects) {
                    System.out.println(item);
                }

                System.out.println("Great, your item has been listed!");

            } else if (search.equalsIgnoreCase("purchase")) {

                System.out.println(" Great, here are some listings: ");
                if (objects.isEmpty()) {
                    System.out.println("No listings found.");
                } else {
                    for (Item item : objects) {
                        System.out.println(item);

                    }
                }
            }

        }
    }
}