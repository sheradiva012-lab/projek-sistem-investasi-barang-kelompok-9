package model;
public class KategoriModel {
 private final String id,nama,deskripsi;
 public KategoriModel(String id,String nama,String deskripsi){if(id.trim().isEmpty()||nama.trim().isEmpty())throw new IllegalArgumentException("ID dan nama wajib diisi");this.id=id.trim();this.nama=nama.trim();this.deskripsi=deskripsi;}
 public String getId(){return id;} public String getNama(){return nama;} public String getDeskripsi(){return deskripsi;}
 @Override public String toString(){return id+" - "+nama;}
}
