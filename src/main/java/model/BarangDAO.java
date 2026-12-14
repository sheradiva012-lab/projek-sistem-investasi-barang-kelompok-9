package model;
import java.sql.*;
public class BarangDAO extends DAO<BarangModel>{
 protected String tabel(){return "barang";} protected BarangModel baca(ResultSet r)throws SQLException{return new BarangModel(r.getString("id"),r.getString("nama"),r.getString("kategori"),r.getBigDecimal("beli"),r.getBigDecimal("jual"),r.getInt("jumlah"),r.getDate("tanggal").toLocalDate());}
 public void insert(BarangModel b)throws SQLException{eksekusi("INSERT INTO barang VALUES(?,?,?,?,?,?,?)",b.getId(),b.getKategori(),b.getNama(),b.getBeli(),b.getJual(),b.getJumlah(),Date.valueOf(b.getTanggal()));}
 public void update(BarangModel b)throws SQLException{eksekusi("UPDATE barang SET kategori=?,nama=?,beli=?,jual=?,jumlah=?,tanggal=? WHERE id=?",b.getKategori(),b.getNama(),b.getBeli(),b.getJual(),b.getJumlah(),Date.valueOf(b.getTanggal()),b.getId());}
}
