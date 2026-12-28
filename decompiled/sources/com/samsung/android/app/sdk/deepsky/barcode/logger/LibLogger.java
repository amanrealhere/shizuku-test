package com.samsung.android.app.sdk.deepsky.barcode.logger;

import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/logger/LibLogger;", "", "<init>", "()V", "", "tag", Contract.MESSAGE, "", "d", "(Ljava/lang/String;Ljava/lang/String;)I", "e", "i", "w", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LibLogger {
    public static final LibLogger INSTANCE = new LibLogger();

    private LibLogger() {
    }

    /* JADX INFO: renamed from: d */
    public static final int m5205d(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.d("dslbar[9.5.3]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: e */
    public static final int m5206e(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.e("dslbar[9.5.3]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: i */
    public static final int m5207i(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.i("dslbar[9.5.3]@".concat(tag), message);
    }

    /* JADX INFO: renamed from: w */
    public static final int m5208w(String tag, String message) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(message, "message");
        return Log.w("dslbar[9.5.3]@".concat(tag), message);
    }
}
