package com.samsung.android.sdk.scs.p071ai.text.phrase;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import p008a7.CallableC0125d;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPhraseExtractor {
    public static final int EXTRA_HANDWRITING = 1;
    public static final int EXTRA_LOCATION = 2;
    public static final int EXTRA_TITLE = 0;
    private static final Set<String> SUPPORTED_LANGUAGE = (Set) Stream.of((Object[]) new String[]{"KO", "ZH", "EN", "DE", "FR", "ES", "IT"}).collect(Collectors.collectingAndThen(Collectors.toSet(), new C2824b(6)));
    private static final String TAG = "ScsApi@KeyPhraseExtractor";
    private final boolean isEventTitleGeneratorSupported;
    private TextServiceExecutor mServiceExecutor;

    public enum ActionType {
        MANUAL,
        AUTO
    }

    public static class ExtractOptions {
        String actionType;
        Map<Integer, String> extraInfo;
        String language;
        String requestType;
        int topK;
        Map<String, Integer> userTags;

        public ExtractOptions(RequestType requestType, ActionType actionType) {
            this.requestType = requestType.name();
            this.actionType = actionType.name();
        }

        public String getActionType() {
            return this.actionType;
        }

        public Map<Integer, String> getExtraInfo() {
            return this.extraInfo;
        }

        public String getLanguage() {
            return this.language;
        }

        public String getRequestType() {
            return this.requestType;
        }

        public int getTopK() {
            return this.topK;
        }

        public Map<String, Integer> getUserTags() {
            return this.userTags;
        }

        public ExtractOptions setExtraInfo(Map<Integer, String> map) {
            this.extraInfo = map;
            return this;
        }

        public ExtractOptions setLanguage(String str) {
            this.language = str;
            return this;
        }

        public ExtractOptions setTopK(int i11) {
            this.topK = i11;
            return this;
        }

        public ExtractOptions setUserTags(Map<String, Integer> map) {
            this.userTags = map;
            return this;
        }
    }

    public enum RequestType {
        IMAGE_TAG,
        NOTE_TAG,
        NOTE_TITLE,
        EVENT_TITLE
    }

    public KeyPhraseExtractor(Context context) {
        this.isEventTitleGeneratorSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_KEY_PHRASE_EVENT_TITLE") == 0;
        initConnection(context);
    }

    private void initConnection(Context context) {
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupported$0(RequestType requestType, String str) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, requestType.name());
            bundle.putString("language", str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_KEY_PHRASE_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "KeyPhraseExtractor.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "KeyPhraseExtractor.isSupported(). result is empty!! App version is lower than Sdk so just check in static Array");
                return Boolean.valueOf(SUPPORTED_LANGUAGE.contains(str.toUpperCase()));
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 == 1) {
                return Boolean.valueOf(bundleCall.getBoolean(TextConst.KEY_TEXT_SUPPORTED_BOOLEAN));
            }
            Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
            return Boolean.FALSE;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: isSupported", e2);
            return Boolean.FALSE;
        }
    }

    public Task<List<KeyPhrase>> extract(String str, ExtractOptions extractOptions) {
        Log.m9289d(TAG, "KeyPhraseExtractor extract");
        KeyPhraseExtractRunnable keyPhraseExtractRunnable = new KeyPhraseExtractRunnable(this.mServiceExecutor, extractOptions.requestType);
        int length = str.length();
        Integer numValueOf = Integer.valueOf(TextConstants.MAX_INPUT_LENGTH);
        if (length > 100000) {
            Log.m9293i(TAG, String.format("KeyPhraseExtractor input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), numValueOf, numValueOf));
            str = str.substring(0, TextConstants.MAX_INPUT_LENGTH);
        }
        keyPhraseExtractRunnable.setText(str);
        keyPhraseExtractRunnable.setOptions(extractOptions);
        this.mServiceExecutor.execute(keyPhraseExtractRunnable);
        return keyPhraseExtractRunnable.getTask();
    }

    public boolean isSupported(String str) {
        Log.m9289d(TAG, "KeyPhraseExtractor isSupported - language : " + str);
        return SUPPORTED_LANGUAGE.contains(str.toUpperCase());
    }

    public boolean isSupported(RequestType requestType, String str) {
        Boolean bool;
        Log.m9289d(TAG, "KeyPhraseExtractor isSupported - requestType : " + requestType.name() + ", language : " + str);
        if (!this.isEventTitleGeneratorSupported && requestType == RequestType.EVENT_TITLE) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0125d(this, requestType, str, 3));
        try {
            try {
                bool = (Boolean) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e2) {
                futureSubmit.cancel(true);
                Log.m9291e(TAG, "Timeout in isSupported : " + e2.getMessage());
                bool = Boolean.FALSE;
            } catch (Exception e11) {
                Log.m9291e(TAG, "Exception occurred in isSupported : " + e11.getMessage());
                bool = Boolean.FALSE;
            }
            return bool.booleanValue();
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }
}
