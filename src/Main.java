public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Computer Accessories");
        products[0].setPrice(12500.0);

        products[1] = new Product("Kettie", "Home Appliances", 16900.0);

        products[2] = new Product();
        products[2].setName("Football");
        products[2].setCategory("Sports");
        products[2].setPrice(8900.0);

        products[3] = new Product("Guitar", "Music", 65000.0);

        products[4] = new Product("Water Bottle", "Travel", 4200.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
