نورِ اسلام — Android Studio پروجیکٹ

اہم وضاحت:
یہ مکمل Android Studio سورس پروجیکٹ ہے، تیار شدہ APK فائل نہیں۔ اس ماحول میں Android SDK/Gradle build tools موجود نہیں، اس لیے یہاں APK compile/sign نہیں ہو سکی۔

APK بنانے کا طریقہ:
1) اس ZIP کو کمپیوٹر پر Extract کریں۔
2) Android Studio کھولیں اور Open منتخب کریں۔
3) NoorEIslam فولڈر منتخب کریں۔
4) Gradle sync مکمل ہونے دیں (انٹرنیٹ درکار ہو سکتا ہے)۔
5) Build > Build Bundle(s) / APK(s) > Build APK(s) منتخب کریں۔
6) APK عام طور پر app/build/outputs/apk/debug/app-debug.apk میں ملے گی۔
7) اسے اپنے Android موبائل میں منتقل کرکے انسٹال کریں۔

ایپ کا مواد:
- آپ کی فراہم کردہ تصویر
- نورِ اسلام کا اردو انٹرفیس
- نعت، حمد، منقبت، لائبریری اور سوشل لنکس
- بیرونی لنکس فون کے براؤزر میں کھلیں گے

یہ ابتدائی ورژن ہے؛ حقیقی آڈیو اپلوڈ/ڈاؤن لوڈ، ایڈمن پینل اور دوسرے نعت خواں کا مواد شامل کرنے کے لیے بعد میں سرور/ڈیٹا بیس اور اجازت یافتہ مواد درکار ہوگا۔
موبائل سے APK بنانے کا آسان طریقہ (GitHub Actions):
1) GitHub پر مفت اکاؤنٹ بنائیں/لاگ اِن کریں۔
2) New repository بنائیں، نام NoorEIslam رکھیں اور Public منتخب کریں۔
3) ZIP کو فون میں Extract کریں، پھر تمام اندرونی فائلیں/فولڈرز GitHub repository میں Upload files کے ذریعے اپلوڈ کرکے Commit کریں۔
4) Repository میں Actions ٹیب کھولیں۔ "Build Noor-e-Islam APK" workflow منتخب کرکے Run workflow دبائیں (یا push کے بعد خود چلے گا)۔
5) Build مکمل ہونے پر workflow run کھولیں، نیچے Artifacts میں Noor-e-Islam-debug-apk ڈاؤن لوڈ کریں۔
6) ZIP artifact کھول کر APK فون میں نکالیں اور انسٹال کریں۔ Android اگر اجازت مانگے تو صرف اسی فائل منیجر/براؤزر کے لیے Install unknown apps کی اجازت دیں جس سے APK کھول رہے ہیں۔

نوٹ: یہ debug APK ہے، Play Store پر اشاعت کے لیے الگ signed release build درکار ہوگا۔
