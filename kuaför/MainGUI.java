package kuaför;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainGUI extends JFrame {
    // Veri saklama listeleri
    ArrayList<Randevu> randevular = new ArrayList<>();
    ArrayList<calisan> calisanlar = new ArrayList<>();
    
    // Liste modelleri (GUI'deki listelerin içeriðini yönetir)
    DefaultListModel<String> model = new DefaultListModel<>();
    DefaultListModel<String> iptalModel = new DefaultListModel<>();
    
    // Görsel bileþenler
    JList<String> lstAktif;
    JTextField txtMusteri = new JTextField();
    JTextField txtTarih = new JTextField("01-01-2026");
    JTextField txtSaat = new JTextField("10:00");
    JComboBox<String> calSec = new JComboBox<>();
    JComboBox<String> hizSec;

   
    	public MainGUI() {
    	    // 1. Baþlangýç Verileri (3 Çalýþan)
    	    calisanlar.add(new calisan("Merve", "Saç Kesim"));
    	    calisanlar.add(new calisan("Mehmet", "Boyama"));
    	    calisanlar.add(new calisan("Nur", "Genel Bakým")); // Yeni eklenen çalýþan
    	    calisanlar.add(new calisan("yahya","Makyaj"));
    	    // 6 Adet Hizmet Seçeneði
    	    String[] hizmetListesi = {
    	        "Saç Kesim - 600", 
    	        "Boyama - 15.000", 
    	        "Bakým - 700",
    	        "Fön - 300",
    	        "Makyaj - 7.000",
    	        "Keratin Bakým - 2.500"
    	    };
    	    
    	    hizSec = new JComboBox<>(hizmetListesi);
    	    for(calisan c : calisanlar) calSec.addItem(c.ad);
    	    
    	    // ... Geri kalan GUI kodlarý ayný kalacak
        // 2. Pencere Ayarlarý
        setTitle("Kuaför Randevu Otomasyonu");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Üst Panel: Giriþ Alanlarý
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        inputPanel.add(new JLabel("Müþteri Adý:")); inputPanel.add(txtMusteri);
        inputPanel.add(new JLabel("Tarih (GG-AA-YYYY):")); inputPanel.add(txtTarih);
        inputPanel.add(new JLabel("Saat (SS:DD):")); inputPanel.add(txtSaat);
        inputPanel.add(new JLabel("Çalýþan Seçin:")); inputPanel.add(calSec);
        inputPanel.add(new JLabel("Hizmet Türü:")); inputPanel.add(hizSec);

        JButton btnEkle = new JButton("Randevu Kaydet");
        JButton btnIptal = new JButton("Seçili Randevuyu Ýptal Et");
        
        // Buton renklerini biraz belirgin yapalým
        btnEkle.setBackground(new Color(180, 255, 180));
        btnIptal.setBackground(new Color(255, 180, 180));
        
        inputPanel.add(btnEkle); inputPanel.add(btnIptal);

        // Orta Panel: Listeler
        JPanel listePaneli = new JPanel(new GridLayout(1, 2, 15, 0));
        listePaneli.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        lstAktif = new JList<>(model);
        JScrollPane scrollAktif = new JScrollPane(lstAktif);
        scrollAktif.setBorder(BorderFactory.createTitledBorder("Aktif Randevular"));
        
        JList<String> lstIptal = new JList<>(iptalModel);
        JScrollPane scrollIptal = new JScrollPane(lstIptal);
        scrollIptal.setBorder(BorderFactory.createTitledBorder("Ýptal Edilen Geçmiþ"));

        listePaneli.add(scrollAktif);
        listePaneli.add(scrollIptal);

        add(inputPanel, BorderLayout.NORTH);
        add(listePaneli, BorderLayout.CENTER);

        // 3. Olay Dinleyiciler
        btnEkle.addActionListener(e -> ekleRandevu());
        btnIptal.addActionListener(e -> iptalEt());
        
        setLocationRelativeTo(null);
    }

    void ekleRandevu() {
        String mAd = txtMusteri.getText().trim();
        String tarih = txtTarih.getText().trim();
        String saat = txtSaat.getText().trim();
        
        if(mAd.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hata: Müþteri adý boþ býrakýlamaz!");
            return;
        }

        // --- ÇAKIÞMA KONTROLÜ ---
        // Ayný gün ve ayný saatte baþka randevu var mý bakýyoruz
        for (Randevu r : randevular) {
            if (r.tarih.equals(tarih) && r.saat.equals(saat)) {
                JOptionPane.showMessageDialog(this, 
                    "DÝKKAT: " + tarih + " günü saat " + saat + " için randevu zaten dolu!", 
                    "Çakýþma Hatasý", 
                    JOptionPane.WARNING_MESSAGE);
                return; // Randevu eklemeden çýk
            }
        }

        // Çalýþan ve Hizmet bilgilerini çekme
        calisan secilenCal = calisanlar.get(calSec.getSelectedIndex());
        String hizmetStr = hizSec.getSelectedItem().toString();
        
        // "Saç Kesim - 300" metnini parçalayýp fiyatý alýyoruz
        String[] parcalar = hizmetStr.split("-");
        String hizAd = parcalar[0].trim();
        double fiyat = Double.parseDouble(parcalar[1].trim().replace(".", "")); // "15.000" binlik ayraçlý yazýldýýý için noktayý kaldýrýyoruz
        
        Hizmet h = new Hizmet(hizAd, fiyat);
        
        // Yeni randevu nesnesini oluþtur ve ekle
        Randevu yeniRandevu = new Randevu(tarih, saat, new musteri(mAd), secilenCal, h);
        randevular.add(yeniRandevu);
        model.addElement(yeniRandevu.toString());
        
        // Giriþ alanýný temizle ve bilgi ver
        txtMusteri.setText("");
        JOptionPane.showMessageDialog(this, "Randevu baþarýyla eklendi.");
    }

    void iptalEt() {
        int seciliSira = lstAktif.getSelectedIndex();
        
        if (seciliSira != -1) {
            // 1. Veriyi aktif listeden al
            String silinecekVeri = model.getElementAt(seciliSira);
            
            // 2. Ýptal listesine taþý
            iptalModel.addElement(silinecekVeri + " (ÝPTAL)");
            
            // 3. Ana listelerden kaldýr
            model.remove(seciliSira);
            randevular.remove(seciliSira);
            
            JOptionPane.showMessageDialog(this, "Randevu iptal listesine taþýndý.");
        } else {
            JOptionPane.showMessageDialog(this, "Lütfen iptal etmek istediðiniz randevuyu seçin.");
        }
    }

    public static void main(String[] args) {
        // Sistem temasýný uygula (Daha modern görünüm)
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception e) {}
        
        SwingUtilities.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}