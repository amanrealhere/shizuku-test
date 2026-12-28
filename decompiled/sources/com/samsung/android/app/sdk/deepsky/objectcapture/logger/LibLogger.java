package com.samsung.android.app.sdk.deepsky.objectcapture.logger;

import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/logger/LibLogger;", "", "<init>", "()V", "TAG", "", "d", "", "tag", Contract.MESSAGE, "e", "i", "w", "throwable", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LibLogger {
    public static final LibLogger INSTANCE = new LibLogger();
    private static final String TAG = "dsloc[9.5.9]@";

    private LibLogger() {
    }

    /* JADX INFO: renamed from: d */
    public static final int m5249d(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.d(TAG.concat(tag), message);
    }

    /* JADX INFO: renamed from: e */
    public static final int m5250e(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.e(TAG.concat(tag), message);
    }

    /* JADX INFO: renamed from: i */
    public static final int m5252i(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.i(TAG.concat(tag), message);
    }

    /* JADX INFO: renamed from: w */
    public static final int m5253w(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.w(TAG.concat(tag), message);
    }

    /* JADX INFO: renamed from: e */
    public static final int m5251e(String tag, String message, Throwable throwable) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(throwable, "throwable");
        return Log.e(TAG.concat(tag), message, throwable);
    }
}
