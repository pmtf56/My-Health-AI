MY HEALTH AI – ANDROID APK PROJECT (v1.0.0)

ဒီ ZIP ထဲမှာ Android Studio project source ပါဝင်ပါတယ်။ APK အစစ်ကို Cloud build နဲ့ထုတ်နိုင်အောင် GitHub Actions workflow ထည့်ထားပါတယ်။

ဖုန်းတစ်လုံးတည်းနဲ့ APK ထုတ်ရန်
1) ZIP ကို download လုပ်ပြီး Extract လုပ်ပါ။
2) Chrome မှ github.com ကိုဖွင့်ပြီး GitHub account ဝင်ပါ (မရှိသေးလျှင် account ဖွင့်ပါ)။
3) New repository တစ်ခုဖန်တီးပါ။ ဥပမာ my-health-ai (Public/Private မိမိရွေးနိုင်သည်)။
4) Repository ထဲ Add file > Upload files ကိုနှိပ်ပါ။ Extract လုပ်ထားသော MyHealthAI project ထဲက ဖိုင်/ဖိုလ်ဒါများကို upload လုပ်ပြီး Commit changes လုပ်ပါ။ .github ဖိုလ်ဒါပါဝင်ကြောင်း သေချာပါစေ။
5) Repository ရဲ့ Actions tab ကိုဖွင့်ပါ။ “Build My Health AI APK” workflow ကိုရွေးပြီး Run workflow နှိပ်ပါ။
6) Build ပြီးလျှင် workflow run ထဲက Artifacts အောက်ရှိ “My-Health-AI-APK” ကို download လုပ်ပါ။
7) ZIP ကို Extract လုပ်ပြီး app-debug.apk ကိုနှိပ်ပါ။ Android က ခွင့်ပြုလျှင် “Install unknown apps” ကို Allow လုပ်ပြီး Install လုပ်ပါ။

ပါဝင်သောအရာများ
- Native Android APK project (WebView wrapper around offline-first health tracker)
- Custom launcher icon: teal heart + pulse + leaf + medical plus
- Burmese UI / local browser storage
- ပိုင်ရှင်အမည် default: ဖြိုးမင်းသူ (App ထဲမှာ ပြင်ဆင်နိုင်သည်)
- Assistant greeting မှာ ဖြိုးမင်းသူဟု ခေါ်ဆိုပြီး အမည်ကို စက်တွင်းသိမ်းဆည်းသည်
- Basic offline usage after app installed

လက်ရှိမပါသေးသောအရာများ
- အမှန်တကယ် AI online chat/API integration (လက်ရှိ greeting သည် demo သာဖြစ်သည်)
- Android scheduled notifications / alarm permissions
- Encrypted health database, backup and cloud sync

အရေးကြီး: ဒီ source project ကိုယ်တိုင် APK ဖိုင်မဟုတ်သေးပါ။ GitHub Actions က build လုပ်ပြီးမှ APK artifact ရပါမယ်။ Debug APK ကို စမ်းသပ်အသုံးပြုနိုင်သော်လည်း အများပြည်သူသို့ ဖြန့်ချိမည့် release အတွက် ကိုယ်ပိုင် signing key ဖြင့် signed release build လုပ်ရန်လိုသည်။ API key များကို app source ထဲ တိုက်ရိုက်မထည့်ပါနှင့်။ ကျန်းမာရေးအကြံပြုချက်များသည် ဆရာဝန်အစားထိုးမဟုတ်ပါ။
