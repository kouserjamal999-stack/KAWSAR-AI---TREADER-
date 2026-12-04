# Kawsar AI Trader — Android starter project

এটি একটি **প্রাথমিক Android Studio source project**, তৈরি APK নয়।

## এখন যা কাজ করে
- Forex / Crypto / Stocks / Indices নির্বাচন
- Trading symbol লেখা
- Timeframe নির্বাচন
- ফোন থেকে chart screenshot বাছাই
- Demo analysis panel

## এখনো যা যুক্ত হয়নি
- Live market data feed
- Screenshot থেকে AI chart analysis
- বাস্তব BUY/SELL signal, Entry, Stop Loss, Take Profit
- Signal history ও alert

এই ফিচারগুলো চালু করতে নির্ভরযোগ্য market-data provider এবং AI backend/API লাগবে। API key কখনো সরাসরি Android app-এর মধ্যে রাখা যাবে না; secure server-এ রাখতে হবে।

## APK বানানোর নিয়ম
1. কম্পিউটারে Android Studio ইনস্টল করুন।
2. Android Studio থেকে **Open** নির্বাচন করে এই project folder খুলুন।
3. Gradle sync শেষ হতে দিন।
4. **Build > Build Bundle(s) / APK(s) > Build APK(s)** নির্বাচন করুন।
5. APK সাধারণত `app/build/outputs/apk/debug/app-debug.apk`-এ তৈরি হবে।

## গুরুত্বপূর্ণ
এই build কোনো live signal দেয় না এবং কোনো broker-এ অর্ডার দেয় না। Demo mode-এ BUY/SELL অনুমান করে দেখানো হয়নি, যাতে ভুল সিগন্যালকে আসল বলে মনে না হয়। প্রথমে paper trading-এ পরীক্ষা করুন।
