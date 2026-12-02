TAP CRUSH – Android prototip 0.1.0

1. ZIP dosyasını açın. Android Studio > Open > TapCrush klasörünü seçin.
2. JDK 17, Android SDK 35 ve Gradle 8.9 gerekir. Android Studio'nun Gradle Sync işlemini tamamlayın. Wrapper dahil değildir; gerekirse Gradle 8.9 dağıtımını IDE'de seçin veya yerel Gradle 8.9 ile `gradle wrapper` çalıştırın.
3. Telefonunuzda geliştirici seçenekleri ve USB hata ayıklamayı açın; Run düğmesine basın.
4. APK: Build > Generate App Bundles or APKs > Generate APKs (menü sürüme göre değişebilir). Yerel Gradle ile `gradle :app:assembleDebug` da kullanılabilir.

Native Java, internet izni yok. Rekor ve dil ayarı yerel olarak saklanır. Mevcut bölüm/oyun skoru uygulama kapanınca saklanmaz. Reklam SDK'sı, mağaza imzası ve yayın yapılandırması dahil değildir. Paket adı geçicidir. Android SDK bu üretim ortamında bulunmadığından derleme ve cihaz testi yapılmamıştır.

v0.2.0
- Günlük 100 jeton, bölüm başına 25 jeton, 50 jetona 3 ipucu.
- Oyun ilerlemesi yerel olarak saklanır; bitmiş oyun yeniden başlar.
- Blok çıkış animasyonu ve parlak yüzey.
- Geri alma geçmişi uygulama yeniden açıldığında sıfırlanır.
- Günlük ödül cihaz tarihini kullanır; sunucu doğrulaması yoktur.
- APK derlenmedi ve cihazda test edilmedi. Gerçek reklam entegrasyonu yoktur.

v0.3.0 — TEST REKLAMLARI
Google Mobile Ads 24.9.0 ve UMP 3.2.0; minSdk 24. Google demo uygulama ve reklam kimlikleri kullanılır. Gerçek gelir oluşmaz. Ödül yalnızca SDK ödül callback'inde verilir. Her üçüncü bölüm sonrasında, reklam hazırsa ve en az 120 saniye geçmişse geçiş reklamı denenir. İnternet yoksa oyun devam eder. Bitmiş bölüm durumu da geri yüklenir.
Yayın öncesi: gerçek AdMob kimlikleri, UMP mesajları, gizlilik politikası, veri güvenliği beyanı, hedef SDK güncelliği, imzalı AAB ve cihaz testleri gereklidir. APK derlenmedi. Test reklamlarının çalıştığı cihazda doğrulanmadı.


V0.4: Main menu, resume, theme shop (Classic free, Neon 250, Pastel 400 coins), persistent theme ownership, seven-day local daily reward cycle, restart confirmation, restored terminal state detection. AdMob remains in test mode. Android compilation and device testing are still required. Daily rewards use device date.

V0.5: Date-seeded daily challenge, independent saved board, one result per device-local date, 150 coins for a win, no hints or undo in challenge. Stars awarded on advancing normal levels (3 minus mistakes, minimum 1). Four local achievements and text-based challenge sharing. Particle effects. Existing normal saves are retained. Daily date and rewards are local, not server validated; no leaderboard or image sharing card. Ads remain test only. No APK compilation/device test in this environment.

V0.6: GitHub Actions debug APK and lint workflow, AndroidX setting, home screen insets and privacy options entry. Build not executed locally. See APK_KURULUM.txt.
