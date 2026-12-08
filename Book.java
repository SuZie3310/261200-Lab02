//680610798 Surapat Busaba
public class Book {
    String title;
    String author;
    double price;
    public Book() {
        this("Unknow title", "Unknow auther", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Auther: " + this.author + "\n" +
                "Price: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0)
            this.price = newPrice;
    }

    public void applyDiscount(double discountPercentage) {
        if (discountPercentage <= 0.00 || discountPercentage >= 100.00) {
            System.out.println("Error: Discount percentage must be greater than 0.00 and less than 100.00.");
            return;
        }

        double discountedPrice = this.price * (1.0 - (discountPercentage / 100.0));
        this.price = discountedPrice;
        System.out.printf("Applied %.2f%% discount. Updated price: %.2f%n", discountPercentage, this.price);
    }
}