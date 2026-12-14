package view;

public class BarangView extends CrudView {

    public BarangView() {
        super(
            new String[]{
                "ID barang",
                "Nama barang",
                "Kategori",
                "Harga beli per unit",
                "Estimasi harga jual per unit",
                "Jumlah",
                "Tanggal beli (YYYY-MM-DD)"
            },
            new String[]{
                "ID",
                "Nama",
                "Kategori",
                "Beli",
                "Jual",
                "Jumlah",
                "Tanggal",
                "Modal",
                "Estimasi laba"
            },
            2
        );
    }
}

