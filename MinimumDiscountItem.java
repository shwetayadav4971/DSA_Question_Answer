public class MinimumDiscountItem {
    static class Item {
        String name;
        double price;
        double discount;

        Item(String n, double p, double d) {
            name = n;
            price = p;
            discount = d;
        }

        double discountAmount() {
            return price * discount / 100;
        }
    }

    public static void main(String[] args) {
        Item[] items = {
            new Item("A", 100, 10),
            new Item("B", 200, 5),
            new Item("C", 150, 8),
            new Item("D", 50, 20)
        };
        Item minItem = items[0];
        double minDisc = minItem.discountAmount();
        for (Item item : items) {
            double disc = item.discountAmount();
            if (disc < minDisc) {
                minDisc = disc;
                minItem = item;
            }
        }
        System.out.println("Item with min discount: " + minItem.name + " amount: " + minDisc);
    }
}