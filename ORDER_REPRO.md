# PROD-6685 sıralama kontrolü

Dev ortamında yalnızca aşağıdaki dört senaryoyu seçin ve All-in-One ile çalıştırın.
Dört spec müşteri yapısındaki gibi ayrı klasörlerdedir. Plan seçiminde kullanılacak dosyalar:

1. specs/sendNotification/sendNotification.spec
2. specs/pushSms/pushSms.spec
3. specs/sendSms/sendSms.spec
4. specs/sendPush/sendPush.spec

Her dosyada bir bağımsız senaryo vardır. Ortak tag: `all-in-one-order-repro`.
Executor logunda `[ALL_IN_ONE_ORDER]` satırlarını karşılaştırın.
`sequence` yalnızca aynı JVM içindeki sayacı belirtir; ayrı süreçlerde yeniden başlar.
Alfabetik beklenti: pushSms, sendNotification, sendPush, sendSms.
Aynı planı iki kez çalıştırın; tam Maven komutunu ve `gauge --version` çıktısını kaydedin.
Bu örnek hatanın tekrarlandığını önceden varsaymaz.

Sıralama bayrağı, dosya adlarına sayısal önek veya POM değişikliği eklenmedi.
Mevcut örnek senaryolar korundu; bunları bu plana eklemeyin.
Mevcut BaseTest suite hook'u Selenium hub bağlantısı açar; dev ortamının hub adresini kontrol edin.
Yeni adımlar API isteği göndermez, token üretmez ve müşteri sistemlerine erişmez.

Örnek proje Java 21, gauge-java 0.11.1 ve Gauge Maven plugin 1.3.4 kullanıyor.
Müşteride Maven plugin 1.3.0 olduğu için bu ortam birebir sürüm eşleşmesi değildir.
