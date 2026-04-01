
interface Discount {
    double apply(double price);
}

class StudentDiscount implements Discount {
    public double apply(double price) { return price * 0.8; }
}

class VipDiscount implements Discount {
    public double apply(double price) { return price * 0.7; }
}

class DiscountManager {
    public double process(double price, Discount discount) {
        return discount.apply(price);
    }
}