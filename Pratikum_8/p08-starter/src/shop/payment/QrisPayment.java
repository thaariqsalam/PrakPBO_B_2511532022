package shop.payment;

import shop.exception.PaymentFailedException;
import shop.util.Rupiah;

public class QrisPayment implements PaymentMethod{
    private static final long MAX_AMOUNT = 10_000_000L;

    @Override 
    public String name(){
        return "QRIS";
    }

    @Override 
    public void pay(long amount) throws PaymentFailedException{
        if (amount > MAX_AMOUNT){
            throw new PaymentFailedException(
                "Transaksi QRIS maksimal " + Rupiah.format(MAX_AMOUNT));
        }
    }
}
