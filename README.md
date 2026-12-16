# TV Player (geliştirilmiş katalog taslağı)

Philips Android 5.1.1 / API 22 ve ARM cihazlar için başlangıç Android projesi.

## Bu sürümde
- Android TV/kumanda odaklı katalog ekranı
- Canlı TV filtresi ve resmî yayıncı sayfalarına bağlantılar (TRT 1, TRT Haber, TRT Belgesel)
- Yerli ve yabancı dizi kataloğu
- Under the Dome, Bodyguard, Arrow ve önceki listelerde konuşulan diğer diziler
- Reacher, Banshee, Shooter, The Terminal List, Warrior, Person of Interest ve diğer savaşçı/ajan temalı diziler
- Film ve kamu malı/açık lisanslı film arşivi bağlantısı
- GitHub Actions ile debug APK derleme

## Önemli sınırlar
Bu sürüm hâlâ gerçek bir IPTV/streaming oynatıcısı değildir. İçerikleri uygulama içinde barındırmaz veya doğrudan video akışı oynatmaz; resmî yayıncı/izleme sayfalarını açar. Bir başlığın katalogda bulunması Türkiye'de ücretsiz izlenebildiği anlamına gelmez. Ücretsiz erişim ve yayın hakları her kaynakta ayrıca doğrulanmalıdır. Ücretli üyelik, DRM veya coğrafi kısıtlamalar aşılmaz.

Canlı TV bölümündeki bağlantılar yayıncıların resmî sayfalarına gider. Yayıncının web oynatıcısı Android 5.1.1 televizyonun tarayıcısında çalışmayabilir; cihaz üzerinde ayrıca test edilmelidir.

## GitHub'da derleme
1. Bu klasörün içeriğini `tv-player` deposunun kök dizinine yükleyin.
2. GitHub > Actions > Build TV Player APK > Run workflow.
3. İşlem tamamlanınca `TV-Player-debug` artifact'ini indirin.
4. APK'yı ADB ile TV'ye kurun: `adb install -r app-debug.apk`

## Teknik
- Java
- minSdk 22 (Android 5.1)
- targetSdk 28
- Android Gradle Plugin 7.4.2
- GitHub Actions / Gradle 7.6.4 / JDK 11
