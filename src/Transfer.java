public class Transfer {
    private double amount;
    private String txId;

    public Transfer(double amount, String txId) {
        this.amount = amount;
        this.txId = txId;
    }

    @Override
    public String toString() {
        return "Transfer{" +
                "amount=" + amount +
                ", txId='" + txId + '\'' +
                '}';
    }

}
