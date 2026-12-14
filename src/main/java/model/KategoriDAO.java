package model;
import java.sql.*;
public class KategoriDAO extends DAO<KategoriModel>{
 protected String tabel(){return "kategori";} protected KategoriModel baca(ResultSet r)throws SQLException{return new KategoriModel(r.getString("id"),r.getString("nama"),r.getString("deskripsi"));}
 public void insert(KategoriModel k)throws SQLException{eksekusi("INSERT INTO kategori VALUES(?,?,?)",k.getId(),k.getNama(),k.getDeskripsi());}
 public void update(KategoriModel k)throws SQLException{eksekusi("UPDATE kategori SET nama=?,deskripsi=? WHERE id=?",k.getNama(),k.getDeskripsi(),k.getId());}
}
