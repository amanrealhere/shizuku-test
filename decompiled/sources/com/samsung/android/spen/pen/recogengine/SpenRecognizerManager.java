package com.samsung.android.spen.pen.recogengine;

import android.content.Context;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenRecognizerManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "coreImpl", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizerManager;", "createRecognizer", "Lcom/samsung/android/spen/pen/recogengine/SpenRecognizer;", "pluginPackage", "", "destroyRecognizer", "", "recognizer", ExtensionConst.VALUE_SCS_OP_CLOSE, "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenRecognizerManager {
    private final ICoreSpenRecognizerManager coreImpl;

    public SpenRecognizerManager(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        ICoreSpenRecognizerManager iCoreSpenRecognizerManagerCreateSpenRecognizerManager = SpenLoader.INSTANCE.createSpenRecognizerManager(context);
        if (iCoreSpenRecognizerManagerCreateSpenRecognizerManager == null) {
            throw new IllegalStateException("Recognizer manager core is not available");
        }
        this.coreImpl = iCoreSpenRecognizerManagerCreateSpenRecognizerManager;
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final SpenRecognizer createRecognizer() {
        return new SpenRecognizer(this.coreImpl.createRecognizer(), (Unit) null, 2, (DefaultConstructorMarker) null);
    }

    public final void destroyRecognizer(SpenRecognizer recognizer) {
        this.coreImpl.destroyRecognizer(recognizer != null ? recognizer.getCoreImpl() : null);
    }

    public final SpenRecognizer createRecognizer(String pluginPackage) {
        AbstractC6405j.m14278f(pluginPackage, "pluginPackage");
        return new SpenRecognizer(this.coreImpl.createRecognizer(pluginPackage), (Unit) null, 2, (DefaultConstructorMarker) null);
    }
}
