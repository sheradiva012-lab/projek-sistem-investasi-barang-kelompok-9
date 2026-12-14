package model;
import config.Koneksi; import java.sql.*; import java.util.*;
public abstract class DAO<T> {
 protected abstract String tabel(); protected abstract T baca(ResultSet r)throws SQLException;
 protected void eksekusi(String sql,Object... nilai)throws SQLException{try(Connection c=Koneksi.buka();PreparedStatement p=c.prepareStatement(sql)){for(int i=0;i<nilai.length;i++)p.setObject(i+1,nilai[i]);p.executeUpdate();}}
 public List<T> getAll()throws SQLException{List<T> list=new ArrayList<>();try(Connection c=Koneksi.buka();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM "+tabel()+" ORDER BY id")){while(r.next())list.add(baca(r));}return list;}
 public void delete(String id)throws SQLException{eksekusi("DELETE FROM "+tabel()+" WHERE id=?",id);}
 public abstract void insert(T t)throws SQLException; public abstract void update(T t)throws SQLException;
}
