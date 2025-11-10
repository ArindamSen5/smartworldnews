# SmartWorldNews Android App

This is an Android Studio project skeleton for the SmartWorldNews app (Android only).
It is configured to fetch AI-curated news from a backend at BASE_URL in MainActivity.kt (default: http://10.0.2.2:8080/).

AdMob test IDs are included:
- App ID (test): ca-app-pub-3940256099942544~3347511713
- Banner (test): ca-app-pub-3940256099942544/6300978111
- Interstitial (test): ca-app-pub-3940256099942544/1033173712

Steps to use:
1. Open this folder in Android Studio.
2. Update MainActivity.BASE_URL to your backend URL.
3. Replace AdMob IDs with your real IDs before publishing.
4. Implement full BillingClient flow for subscriptions (BillingManager is a placeholder).
