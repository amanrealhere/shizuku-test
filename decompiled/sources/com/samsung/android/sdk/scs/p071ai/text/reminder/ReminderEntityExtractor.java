package com.samsung.android.sdk.scs.p071ai.text.reminder;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p008a7.CallableC0125d;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class ReminderEntityExtractor {
    private static final String TAG = "ScsApi@ReminderEntityExtractor";
    private final boolean isReminderEntityExtractorSupported;
    private final TextServiceExecutor mServiceExecutor;

    public ReminderEntityExtractor(Context context) {
        this.isReminderEntityExtractorSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_REMINDER_ENTITY") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupported$0(String str) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_REMINDER_ENTITY_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "ReminderEntityExtractor.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "ReminderEntityExtractor.isSupported(). result is empty!!");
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$requestExtract$1(String str, String str2) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            bundle.putString(TextConst.KEY_PARAM_STRING, str2);
            return textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_REMINDER_ENTITY, (String) null, bundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: requestExtract", e2);
            return null;
        }
    }

    private Bundle requestExtract(String str, String str2) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0125d(4, this, str, str2));
        try {
            return (Bundle) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in requestExtract : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in requestExtract : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public ReminderEntity extract(String str, String str2) {
        Log.m9289d(TAG, "ReminderEntity extract - language: " + str2);
        if (!this.isReminderEntityExtractorSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_REMINDER_ENTITY not supported!");
            return null;
        }
        Bundle bundleRequestExtract = requestExtract(str, str2);
        if (bundleRequestExtract == null) {
            Log.m9291e(TAG, "ReminderEntityExtractor.extract(). ContentResolver result is null!!");
            return null;
        }
        int i11 = bundleRequestExtract.getInt("resultCode");
        if (i11 == 1) {
            return new ReminderEntity(ReminderEntity.Place.valueOf(bundleRequestExtract.getString(TextConst.KEY_REMINDER_PLACE)), ReminderEntity.State.valueOf(bundleRequestExtract.getString(TextConst.KEY_REMINDER_STATE)), bundleRequestExtract.getInt(TextConst.KEY_START_INDEX), bundleRequestExtract.getInt(TextConst.KEY_END_INDEX));
        }
        AbstractC2834b.m8506w(i11, "unexpected resultCode! resultCode: ", TAG);
        return null;
    }

    public boolean isSupported(String str) {
        Boolean bool;
        Log.m9289d(TAG, "ReminderEntityExtractor isSupported - language : " + str);
        if (!this.isReminderEntityExtractorSupported) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(5, this, str));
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
