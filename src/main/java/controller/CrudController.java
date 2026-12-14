package controller;
import model.*;import view.*;import javax.swing.*;
public abstract class CrudController<T>{protected final CrudView v;protected final DAO<T> dao;private final Runnable refresh;
 protected CrudController(CrudView v,DAO<T> dao,Runnable refresh){this.v=v;this.dao=dao;this.refresh=refresh;v.simpan.addActionListener(e->aksi(0));v.ubah.addActionListener(e->aksi(1));v.hapus.addActionListener(e->aksi(2));v.reset.addActionListener(e->v.clear());v.table.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&v.table.getSelectedRow()>=0){pilih(v.table.getSelectedRow());v.selected();}});}
 protected abstract T input(); protected abstract void pilih(int row);
 private void aksi(int jenis){try{if(jenis==0)dao.insert(input());else if(jenis==1)dao.update(input());else {if(JOptionPane.showConfirmDialog(v,"Hapus data ini?","Konfirmasi",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;dao.delete(v.fields[0].getText());}v.clear();refresh.run();}catch(Exception e){v.error(e);}}
}
