package com.samsung.android.app.sdk.deepsky.textextraction.logger;

import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\tJ'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/logger/LibLogger;", "", "<init>", "()V", "", "tag", Contract.MESSAGE, "", "d", "(Ljava/lang/String;Ljava/lang/String;)I", "e", "i", "w", "", "throwable", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LibLogger {
    public static final LibLogger INSTANCE = new LibLogger();

    private LibLogger() {
    }

    /* JADX INFO: renamed from: d */
    public static final int m5341d(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.d("dslte[9.5.40]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: e */
    public static final int m5342e(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.e("dslte[9.5.40]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: i */
    public static final int m5344i(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.i("dslte[9.5.40]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: w */
    public static final int m5345w(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.w("dslte[9.5.40]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: e */
    public static final int m5343e(String tag, String message, Throwable throwable) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(throwable, "throwable");
        return Log.e("dslte[9.5.40]@".concat(tag), message, throwable);
    }
}
