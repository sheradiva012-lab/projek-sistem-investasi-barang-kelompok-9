package view;

public class KategoriView extends CrudView {

    public KategoriView() {
        super(
            new String[]{
                "ID kategori",
                "Nama kategori",
                "Deskripsi"
            },
            new String[]{
                "ID",
                "Nama",
                "Deskripsi"
            },
            -1
        );
    }
}