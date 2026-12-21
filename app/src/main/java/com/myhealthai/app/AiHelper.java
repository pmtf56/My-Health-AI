package com.myhealthai.app;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.ai.FirebaseAI;
import com.google.firebase.ai.GenerativeModel;
import com.google.firebase.ai.java.GenerativeModelFutures;
import com.google.firebase.ai.type.Content;
import com.google.firebase.ai.type.GenerateContentResponse;
import com.google.firebase.ai.type.GenerativeBackend;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/** Calls Gemini through Firebase AI Logic (Gemini Developer API backend). No API key lives in the app. */
final class AiHelper {
    static final String DEFAULT_MODEL = "gemini-3.5-flash";
    private static final Executor EXEC = Executors.newSingleThreadExecutor();

    interface Callback {
        void done(boolean ok, String text);
    }

    private AiHelper() {}

    static void ask(String model, String prompt, final Callback cb) {
        try {
            GenerativeModel gm = FirebaseAI.getInstance(GenerativeBackend.googleAI()).generativeModel(model);
            GenerativeModelFutures m = GenerativeModelFutures.from(gm);
            Content content = new Content.Builder().addText(prompt).build();
            ListenableFuture<GenerateContentResponse> f = m.generateContent(content);
            Futures.addCallback(f, new FutureCallback<GenerateContentResponse>() {
                @Override
                public void onSuccess(GenerateContentResponse result) {
                    String t;
                    try {
                        t = result.getText();
                    } catch (Throwable e) {
                        cb.done(false, describe(e));
                        return;
                    }
                    cb.done(true, t == null ? "" : t);
                }

                @Override
                public void onFailure(Throwable t) {
                    cb.done(false, describe(t));
                }
            }, EXEC);
        } catch (Throwable t) {
            cb.done(false, describe(t));
        }
    }

    private static String describe(Throwable t) {
        String m = t.getMessage();
        if (m == null || m.isEmpty()) m = t.getClass().getSimpleName();
        if (m.length() > 300) m = m.substring(0, 300);
        return m;
    }
}
