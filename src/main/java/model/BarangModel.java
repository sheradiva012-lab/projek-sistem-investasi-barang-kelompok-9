package model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class BarangModel {
 private final String id,nama,kategori; private final BigDecimal beli,jual; private final int jumlah; private final LocalDate tanggal;
 public BarangModel(String id,String nama,String kategori,BigDecimal beli,BigDecimal jual,int jumlah,LocalDate tanggal){if(id.trim().isEmpty()||nama.trim().isEmpty()||kategori.isEmpty()||beli.signum()<0||jual.signum()<0||jumlah<=0||beli.scale()>2||jual.scale()>2)throw new IllegalArgumentException("Isi data dengan benar; harga nonnegatif, maksimal 2 desimal, jumlah positif");this.id=id.trim();this.nama=nama.trim();this.kategori=kategori;this.beli=beli;this.jual=jual;this.jumlah=jumlah;this.tanggal=tanggal;}
 public String getId(){return id;} public String getNama(){return nama;} public String getKategori(){return kategori;} public BigDecimal getBeli(){return beli;} public BigDecimal getJual(){return jual;} public int getJumlah(){return jumlah;} public LocalDate getTanggal(){return tanggal;}
 public BigDecimal getModal(){return beli.multiply(BigDecimal.valueOf(jumlah));} public BigDecimal getLaba(){return jual.subtract(beli).multiply(BigDecimal.valueOf(jumlah));}
}
