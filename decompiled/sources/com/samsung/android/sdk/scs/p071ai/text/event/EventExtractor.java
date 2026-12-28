package com.samsung.android.sdk.scs.p071ai.text.event;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class EventExtractor {
    private static final String TAG = "ScsApi@EventExtractor";
    private final boolean isEventExtractorSupported;
    private final boolean isEventHasYearMonthDaySupported;
    private final boolean isEventIndexSupported;
    private TextServiceExecutor mServiceExecutor;

    public enum SourceType {
        DEFAULT,
        TEXT_SELECTION
    }

    public EventExtractor(Context context) {
        this.isEventExtractorSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_EVENT") == 0;
        this.isEventHasYearMonthDaySupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_EVENT_HAS_YEAR_MONTH_DAY") == 0;
        this.isEventIndexSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_EVENT_INDEX") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupported$0(String str) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_EVENT_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "EventExtractor.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "EventExtractor.isSupported(). result is empty!!");
                return Boolean.FALSE;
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

    public Task<List<Event>> extract(String str, String str2, SourceType sourceType) {
        Log.m9289d(TAG, "EventExtractor extract");
        EventExtractRunnable eventExtractRunnable = new EventExtractRunnable(this.mServiceExecutor);
        eventExtractRunnable.setLanguage(str);
        eventExtractRunnable.setText(str2);
        eventExtractRunnable.setSourceType(sourceType);
        eventExtractRunnable.setEventHasYearMonthDaySupported(this.isEventHasYearMonthDaySupported);
        eventExtractRunnable.setEventIndexSupported(this.isEventIndexSupported);
        this.mServiceExecutor.execute(eventExtractRunnable);
        return eventExtractRunnable.getTask();
    }

    public boolean isSupported(String str) {
        Boolean bool;
        Log.m9289d(TAG, "EventExtractor isSupported - language : " + str);
        if (!this.isEventExtractorSupported) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(4, this, str));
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
