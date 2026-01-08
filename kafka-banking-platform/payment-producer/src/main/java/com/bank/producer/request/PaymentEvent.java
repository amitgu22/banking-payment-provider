package    com.bank.producer.requests;


public class PaymentEvent {
    private String paymentId;
    private double amount;
    private String currency;
    private String accountId;

    public PaymentEvent(String paymentId, double amount, String currency, String accountId) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.accountId = accountId;
    }

    // Getters and setters
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
}