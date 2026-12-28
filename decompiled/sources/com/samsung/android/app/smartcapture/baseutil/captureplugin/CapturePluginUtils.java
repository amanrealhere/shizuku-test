package com.samsung.android.app.smartcapture.baseutil.captureplugin;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import p244jq.C6183c;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class CapturePluginUtils {

    /* JADX INFO: renamed from: a */
    public static final Uri f12888a = Uri.parse("content://com.samsung.android.app.captureplugin.capturepluginprovider");

    /* JADX INFO: renamed from: a */
    public static Object m6225a(Context context, String str) {
        try {
            Bundle bundle = (Bundle) CompletableFuture.supplyAsync(new C3231b(2, context, str)).orTimeout(1L, TimeUnit.SECONDS).whenComplete((BiConsumer) new C6183c(1)).get();
            if (bundle != null) {
                return bundle.get(str);
            }
            return null;
        } catch (IllegalArgumentException | InterruptedException | NullPointerException | ExecutionException e2) {
            AbstractC6317a.m14175s(e2, "Cannot read preference from the plugin : ", "CapturePluginUtils");
            return null;
        }
    }
}
