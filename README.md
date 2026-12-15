# Kuaför Randevu Sistemi

Java Swing ile yazılmış masaüstü kuaför randevu otomasyonu. Müşteri adı, tarih, saat, çalışan ve hizmet seçilerek randevu oluşturulur; seçili randevu iptal edilip iptal geçmişine taşınır. Aynı tarih ve saatte ikinci bir randevu engellenir.

## Sınıflar

- `kisi`: soyut temel sınıf, `musteri` ve `calisan` bundan türer
- `Hizmet`: `Ucretlendirilebilir` arayüzünü uygular
- `Randevu`: müşteri, çalışan ve hizmeti bir araya getirir
- `MainGUI`: arayüz ve programın giriş noktası

## Çalıştırma

Kaynak dosyalar Windows-1254 (Türkçe) kodlamasıyla kaydedilmiştir.

```bash
cd kuaför
javac -encoding windows-1254 -d out *.java
java -cp out kuaför.MainGUI
```

Eclipse kullanıyorsanız projeyi içe aktarıp `MainGUI` sınıfını çalıştırabilirsiniz.
