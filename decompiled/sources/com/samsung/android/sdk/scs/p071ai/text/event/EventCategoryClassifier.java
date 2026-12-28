package com.samsung.android.sdk.scs.p071ai.text.event;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class EventCategoryClassifier {
    private static final String TAG = "ScsApi@EventCategoryClassifier";
    private final boolean isCECSupported;
    private final TextServiceExecutor mServiceExecutor;

    public EventCategoryClassifier(Context context) {
        this.isCECSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_EVENT_CATEGORY") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$classify$0(ArrayList arrayList) throws Exception {
        ArrayList<String> arrayList2 = null;
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(TextConst.KEY_PARAM_STRING, arrayList);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_EVENT_CATEGORY, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "EventCategoryClassifier.classify(). ContentResolver result is null!!");
                return null;
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 != 1) {
                Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
                return null;
            }
            ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_EVENT_CATEGORY_LIST);
            if (stringArrayList != null) {
                return stringArrayList;
            }
            try {
                Log.m9291e(TAG, "null!!");
                return null;
            } catch (Exception e2) {
                arrayList2 = stringArrayList;
                e = e2;
                Log.m9292e(TAG, "Exception :: classify", e);
                return arrayList2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public List<String> classify(ArrayList<String> arrayList) {
        if (!this.isCECSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_EVENT_CATEGORY not supported!");
            return null;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(3, this, arrayList));
        try {
            return (List) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in classify : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in classify : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }
}
