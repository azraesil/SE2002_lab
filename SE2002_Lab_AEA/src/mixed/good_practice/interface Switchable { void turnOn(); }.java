interface Switchable { void turnOn(); }
interface Thermostat { void setTemp(int t); }

class Light implements Switchable {
    public void turnOn() { System.out.println("Light On"); }
}

class AC implements Switchable, Thermostat {
    public void turnOn() { System.out.println("AC On"); }
    public void setTemp(int t) { System.out.println("Temp: " + t); }
}

interface Payment { void execute(double amount); }
interface Logger { void log(String msg); }

class BankAPI implements Payment {
    public void execute(double a) { System.out.println("Paid."); }
}

class FileLogger implements Logger {
    public void log(String m) { System.out.println("Logged."); }
}

class PaymentProcessor {
    private Payment payment;
    private Logger logger;

    public PaymentProcessor(Payment p, Logger l) {
        this.payment = p;
        this.logger = l;
    }

    public void process(double amount) {
        payment.execute(amount);
        logger.log("Success");
    }
}
