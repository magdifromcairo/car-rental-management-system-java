package crms.part2;

public class FinalizedRecord extends ProcessedRecord {

    private boolean paymentConfirmed;

    public FinalizedRecord(ProcessedRecord pr) {
        super(pr);
        this.paymentConfirmed = true;
    }

    public boolean isPaymentConfirmed() {
        return paymentConfirmed;
    }
}