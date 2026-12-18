import java.util.List;

public class Main {
    private static final int PERSEN_DISKON_UTAMA = 20;
    private static final int PERSEN_DISKON_POLIMORFIK = 8;
    private static final int JUMLAH_TRANSAKSI_DIHARAPKAN = 3;

    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        Transfer transfer = new Transfer("TRX101", 275000, "BRI");
        EWallet ewallet = new EWallet("TRX102", 120000, "OVO");
        COD cod = new COD("TRX103", 85000, "Jl. Sudirman No. 45");
        Produk produk1 = new Produk("PRD11", "Monitor LED 24 inch", 1250000);
        Produk produk2 = new Produk("PRD12", "Headset Gaming", 320000);

        ujiDapatDibayar(transfer, ewallet, cod);
        ujiDapatDiskon(checkout, produk1, produk2);
        ujiCetakBukti(checkout, transfer, ewallet, cod);
        ujiStruk(ewallet, cod);
        ujiInvoice(transfer);
        ujiJumlahTransaksi(JUMLAH_TRANSAKSI_DIHARAPKAN);
        ujiStatusPesanan(transfer);
        ujiWrapper(transfer, ewallet);
    }

    private static void ujiDapatDibayar(DapatDibayar... daftar) {
        System.out.println("[1] Pengujian Antarmuka DapatDibayar");
        for (DapatDibayar item : daftar) {
            System.out.println("  " + item.getClass().getSimpleName() + " => "
                    + Pembayaran.formatRupiah(item.hitungTotalBayar()));
        }
        System.out.println();
    }

    private static void ujiDapatDiskon(Checkout checkout, Produk produk1, Produk produk2) {
        System.out.println("[2] Pengujian Antarmuka DapatDiskon");
        System.out.println("  Katalog : " + produk1);
        System.out.println("  Potongan " + PERSEN_DISKON_UTAMA + "% : "
                + Pembayaran.formatRupiah(produk1.hitungDiskon(PERSEN_DISKON_UTAMA)));
        System.out.println("  Harga Bersih " + PERSEN_DISKON_UTAMA + "% : "
                + Pembayaran.formatRupiah(produk1.hitungHargaSetelahDiskon(PERSEN_DISKON_UTAMA)));

        System.out.println("  >> Diskon polimorfik via Checkout (" + PERSEN_DISKON_POLIMORFIK + "%) <<");
        checkout.terapkanDiskon(List.of(produk2), PERSEN_DISKON_POLIMORFIK);
        System.out.println();
    }

    private static void ujiCetakBukti(Checkout checkout, CetakBukti... daftar) {
        System.out.println("[3] Pengujian CetakBukti Polimorfik");
        checkout.cetakDaftarBukti(List.of(daftar));
        System.out.println();
    }

    private static void ujiStruk(Struk... daftar) {
        System.out.println("[4] Pengujian Struk (turunan CetakBukti)");
        for (Struk struk : daftar) {
            struk.cetakStruk();
            System.out.println(Pembayaran.GARIS_PEMISAH);
        }
        System.out.println();
    }

    private static void ujiInvoice(Invoice... daftar) {
        System.out.println("[5] Pengujian Invoice (turunan CetakBukti)");
        for (Invoice invoice : daftar) {
            invoice.cetakInvoice();
            System.out.println(Pembayaran.GARIS_PEMISAH);
        }
        System.out.println();
    }

    private static void ujiJumlahTransaksi(int jumlahDiharapkan) {
        System.out.println("[6] Pengujian Static Field jumlahTransaksi");
        Integer jumlah = Pembayaran.getJumlahTransaksi(); // autoboxing int -> Integer
        System.out.println("  Banyak transaksi   : " + jumlah);
        System.out.println("  Cocok dengan target: " + jumlah.equals(jumlahDiharapkan));
        System.out.println();
    }

    private static void ujiStatusPesanan(Pembayaran pembayaran) {
        System.out.println("[7] Pengujian Enum StatusPesanan");
        StatusPesanan status = pembayaran.getStatus();
        System.out.println("  Status awal  : " + status + " - " + status.getKeterangan());
        while (status != StatusPesanan.SELESAI) {
            status = pembayaran.majukanStatus();
            System.out.println("  Status lanjut: " + status + " - " + status.getKeterangan());
        }
        System.out.println();
    }

    private static void ujiWrapper(Transfer transfer, EWallet ewallet) {
        System.out.println("[8] Pengujian Wrapper Class & Autoboxing");
        Double totalTransfer = transfer.hitungTotalBayar(); // autoboxing double -> Double
        Double totalEWallet = ewallet.hitungTotalBayar();   // autoboxing double -> Double
        double selisih = totalTransfer - totalEWallet;      // unboxing Double -> double

        System.out.println("  Total transfer (Double) : " + Pembayaran.formatRupiah(totalTransfer));
        System.out.println("  Total e-wallet (Double) : " + Pembayaran.formatRupiah(totalEWallet));
        System.out.println("  Selisih (unboxing)      : " + Pembayaran.formatRupiah(selisih));
        System.out.println("  Nilai total sama?       : " + totalTransfer.equals(totalEWallet));

        Integer kecilA = 100;
        Integer kecilB = 100;
        Integer besarA = 200;
        Integer besarB = 200;

        System.out.println("  Bilangan 100 == 100 (dalam cache)   : " + (kecilA == kecilB));
        System.out.println("  Bilangan 200 == 200 (di luar cache) : " + (besarA == besarB));
        System.out.println("  Bilangan 200.equals(200)            : " + besarA.equals(besarB));
        System.out.println();
    }
}
