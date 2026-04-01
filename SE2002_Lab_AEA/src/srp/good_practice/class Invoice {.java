class Invoice {
    public double amount;
    public Invoice(double amount) { this.amount = amount; }
}

class InvoiceCalculator {
    public void calculate(Invoice invoice) {
        invoice.amount *= 1.20;
    }
}

class InvoiceRepository {
    public void save(Invoice invoice) {
        System.out.println("Veritabanına kaydedildi.");
    }
}

class InvoiceNotifier {
    public void send(Invoice invoice) {
        System.out.println("Bildirim gönderildi.");
    }
}