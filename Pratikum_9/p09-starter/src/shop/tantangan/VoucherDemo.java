package shop.tantangan;

public class VoucherDemo {
    public static void main(String[] args) {
        // 1. Voucher sah
        Voucher v1 = new Voucher.Builder("VOUCHER10", 10)
                .minimumPurchase(100_000)
                .description("Diskon 10% untuk pembelian di atas Rp100.000")
                .build();
        System.out.println("Voucher sah: " + v1.getCode() + " (" + v1.getPercent() + "%) - " + v1.getDescription());

        // 2. Voucher tidak sah (persen > 50)
        try {
            Voucher v2 = new Voucher.Builder("DISKON70", 70)
                    .minimumPurchase(50_000)
                    .build();
            System.out.println("Diterima: " + v2.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Voucher tidak sah ditolak -> " + e.getMessage());
        }
    }
}