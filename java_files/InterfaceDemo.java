interface Payment {
    void pay(double amount) throws Exception;
}

class UpiPayment implements Payment {
    public void pay(double amount) throws Exception {
        if (amount <= 0)
            throw new Exception("Invalid amount");
        System.out.println("UPI Payment of " + amount);
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {

        try {
            Payment p = new UpiPayment();
            p.pay(-500);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
