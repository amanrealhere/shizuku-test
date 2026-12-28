package com.samsung.android.spen.handwriting;

import android.content.Context;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.spen.SpenLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/handwriting/Recognizer;", "", "<init>", "()V", ScpmApiContract.Method.INITIALIZE, "", "context", "Landroid/content/Context;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class Recognizer {
    public static final Recognizer INSTANCE = new Recognizer();

    private Recognizer() {
    }

    public static final void initialize(Context context) {
        AbstractC6405j.m14278f(context, "context");
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        spenLoader.ensureCoreRuntime(context);
        ICoreHandwritingRecognizer iCoreHandwritingRecognizerCreateHandwritingRecognizer = spenLoader.createHandwritingRecognizer();
        if (iCoreHandwritingRecognizerCreateHandwritingRecognizer == null) {
            throw new IllegalStateException("Handwriting recognizer core is not available");
        }
        iCoreHandwritingRecognizerCreateHandwritingRecognizer.initialize(context);
    }
}
