package com.samsung.android.sdk.scs.p071ai.text.language;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class LanguageDetector {
    private static final String TAG = "ScsApi@LanguageDetector";
    private final boolean isLDSupported;
    private TextServiceExecutor mServiceExecutor;

    public LanguageDetector(Context context) {
        this.isLDSupported = Feature.checkFeature(context, "FEATURE_TEXT_DETECT_LANGUAGE") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$detect$0(String str) throws Exception {
        String str2 = "";
        int length = str.length();
        Integer numValueOf = Integer.valueOf(TextConstants.MAX_INPUT_LENGTH);
        if (length > 100000) {
            Log.m9293i(TAG, String.format("Language detect input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), numValueOf, numValueOf));
            str = str.substring(0, TextConstants.MAX_INPUT_LENGTH);
        }
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString(TextConst.KEY_PARAM_STRING, str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_DETECT_LANGUAGE, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "LanguageDetector.detect(). ContentResolver result is null!!");
                return "";
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 != 1) {
                Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
                return "";
            }
            String string = bundleCall.getString(TextConst.KEY_DETECTED_LANGUAGE_TEXT);
            if (string != null) {
                try {
                    if (string.length() != 0) {
                        return string;
                    }
                } catch (Exception e2) {
                    str2 = string;
                    e = e2;
                    Log.m9292e(TAG, "Exception :: detect", e);
                    return str2;
                }
            }
            Log.m9291e(TAG, "null!! detectedLanguage: " + string);
            return "";
        } catch (Exception e11) {
            e = e11;
        }
    }

    public String detect(String str) {
        if (!this.isLDSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_DETECT_LANGUAGE not supported!");
            return "";
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(7, this, str));
        try {
            return (String) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in detect : " + e2.getMessage());
            return "";
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in detect : " + e11.getMessage());
            return "";
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }
}
