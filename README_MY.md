MY HEALTH AI v2.1.0  (Android + Firebase AI Logic; Node server က ရွေးချယ်စရာ) - အစအဆုံး အသစ်ပြန်ရေးထားသော version

== ပါဝင်သော feature များ ==
ဒီနေ့      : Check-in (အိပ်ချိန်/လှုပ်ရှားမှု/စိတ်/မှတ်ချက်)၊ ရေသောက် tracker၊ နေ့စဉ်လုပ်ရန်စာရင်း (tick သိမ်းသည်)၊ ဆက်တိုက်ရက်
အစီရင်ခံ    : ၇ ရက် graph (အိပ်ချိန်၊ ရေ၊ စိတ်) နှင့် အနှစ်ချုပ်
Reminder   : ဖုန်း Notification အစစ် (နေ့စဉ်/ရက်ချိန်းတစ်ကြိမ်၊ ဆေး/ရေ/အိပ်ချိန်)၊ ဖုန်းပြန်ဖွင့်လျှင် ပြန်သတ်မှတ်သည်
AI         : OpenAI chat (Server မှတစ်ဆင့်)၊ မှတ်တမ်းအနှစ်ချုပ် ပို့/မပို့ ရွေးနိုင်သည်၊ အရေးပေါ်စကားလုံးတွေ့လျှင် သတိပေးချက်ပြသည်
ဆက်တင်     : PIN lock (screenshot ပိတ်သည်)၊ Server ချိတ်ဆက်မှုစမ်းခြင်း၊ Backup export/import (JSON)၊ အားလုံးဖျက်ခြင်း

== အဆင့် ၁ - Firebase AI (Server မလို၊ API key ကူးထည့်စရာမလို) ==
- app/google-services.json (Firebase project my-health-ai-50921) ပါပြီးသား
- Firebase console > AI Logic > Get started > Gemini Developer API ကို setup ပြီးအောင်လုပ်ထားရမည်
- Gemini model နာမည်ကို ဆက်တင်မှာ ပြောင်းလို့ရသည် (default: gemini-3.5-flash)။ Model နာမည်တွေ ပြောင်းတတ်လို့ Firebase/AI Studio မှာ စစ်ပါ
- "App Check" error ပေါ်လျှင် Firebase console > App Check > APIs > Firebase AI Logic ကို Unenforced ပေးပါ
  (GitHub က build၍ တိုက်ရိုက် install လုပ်သော APK သည် Play Integrity မအောင်နိုင်လို့ ဖြစ်သည်)
- Repository ကို Private အဖြစ်ထားပါ

== (ရွေးချယ်စရာ) ကိုယ်ပိုင် Server ==
server ဖိုလ်ဒါထဲမှာ OpenAI သုံးသော Node server ပါသည်။ မလိုအပ်ပါက မသုံးပါနှင့်။ ဆက်တင် > AI ချိတ်ဆက်မှု မှာ "ကိုယ်ပိုင် Server" ရွေးပါ။
npm install > .env (OPENAI_API_KEY, OPENAI_MODEL, APP_TOKEN) > npm start > HTTPS hosting ပေါ် deploy

== အဆင့် ၂ - APK build ==
1. ဒီ ZIP ထဲက my_health_ai ဖိုလ်ဒါ "အထဲက" ဖိုင်အားလုံးကို GitHub repository root ထဲ upload (.github ဖိုလ်ဒါပါရမည်)
2. Actions > Build My Health AI APK > Run workflow
3. ပြီးလျှင် My-Health-AI-APK artifact ကို download၊ ZIP ဖြည်၍ app-debug.apk ကို ဖုန်းမှာ install

== အဆင့် ၃ - ဖုန်းထဲမှာ ==
- ဆက်တင် > AI ချိတ်ဆက်မှု > "ချိတ်ဆက်မှု စမ်းမယ်" နှိပ် (Firebase နည်းမှာ ဘာမှထည့်စရာမလို)
- Reminder tab > Notification ဖွင့်မယ် > "စမ်းပို့ကြည့်မယ်"
- PIN မသတ်မှတ်ခင် Backup အရင်လုပ်ထားပါ (PIN မေ့လျှင် data ဖျက်မှ ပြန်ဖွင့်နိုင်သည်)

== လုံခြုံရေး/ကန့်သတ်ချက် ==
- OpenAI API key ကို App/GitHub ထဲ မထည့်ပါနှင့်။ Server ပေါ်တွင်သာ။
- APP_TOKEN တစ်ခုတည်းကို ကိုယ့်ဖုန်းများအတွက်သာ သုံးပါ။ User တစ်ဦးချင်း login မဟုတ်သေးပါ။
- Notification အချိန်သည် Doze/battery saver ကြောင့် မိနစ်အနည်းငယ် နောက်ကျနိုင်သည်။
- ဒေတာများသည် ဖုန်း local storage ထဲသာ။ Cloud sync မပါ။ App data ဖျက်လျှင်/ဖုန်းပျောက်လျှင် Backup မရှိလျှင် ပျောက်မည်။
- AI အဖြေများသည် ဆရာဝန်အစားထိုးမဟုတ်ပါ။
- ဒီ environment မှာ APK ကိုယ်တိုင် build မလုပ်နိုင်ပါ (Android SDK မရှိ)။ Web UI နှင့် server ကိုသာ စမ်းထားသည်။ Firebase/Gradle ပိုင်း ပထမဆုံး build မှာ error ပေါ်နိုင်သည်။
