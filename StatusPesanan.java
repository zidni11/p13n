/**
 * Status perjalanan sebuah pesanan/transaksi.
 */
public enum StatusPesanan {
    BARU("Transaksi baru dibuat"),
    DIBAYAR("Pembayaran diterima"),
    DIKIRIM("Barang dalam pengiriman"),
    SELESAI("Transaksi tuntas");

    private final String keterangan;

    StatusPesanan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Mengambil keterangan status dalam bentuk teks.
     *
     * @return keterangan status
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Menentukan status berikutnya dalam alur pesanan.
     *
     * @return status berikutnya, atau SELESAI jika sudah final
     */
    public StatusPesanan berikutnya() {
        switch (this) {
            case BARU:
                return DIBAYAR;
            case DIBAYAR:
                return DIKIRIM;
            case DIKIRIM:
                return SELESAI;
            default:
                return SELESAI;
        }
    }
}
