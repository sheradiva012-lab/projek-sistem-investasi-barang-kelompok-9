package view;
import javax.swing.*;import java.awt.*;
public class DashboardView extends JPanel{public final JLabel ringkasan=new JLabel();public final JTable laporan=new JTable();public DashboardView(){super(new BorderLayout(10,10));setBorder(BorderFactory.createEmptyBorder(20,20,20,20));add(ringkasan,BorderLayout.NORTH);add(new JScrollPane(laporan));}}
