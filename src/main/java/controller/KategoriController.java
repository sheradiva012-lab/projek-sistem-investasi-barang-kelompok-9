package controller;
import model.*;import view.*;
public class KategoriController extends CrudController<KategoriModel>{public KategoriController(KategoriView v,KategoriDAO d,Runnable r){super(v,d,r);}protected KategoriModel input(){return new KategoriModel(v.fields[0].getText(),v.fields[1].getText(),v.fields[2].getText());}protected void pilih(int row){for(int i=0;i<3;i++)v.fields[i].setText(v.data.getValueAt(row,i).toString());}}
