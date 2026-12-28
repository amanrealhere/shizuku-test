package com.samsung.android.aidrawing.imagen.executor;

import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/executor/ImagenExecutor;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ImagenExecutor {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9209a;

    public ImagenExecutor() {
        Logger.f8663a.getClass();
        this.f9209a = Logger.Companion.m4849a("ImagenExecutor");
    }

    /* JADX INFO: renamed from: a */
    public static void m4957a(Views targetView, int i11) {
        AbstractC6405j.m14278f(targetView, "targetView");
        FlowFactory.f8474a.getClass();
        SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.SetVisibilityEvent(targetView, i11));
    }

    /* JADX INFO: renamed from: b */
    public static void m4958b() {
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5097b();
        m4957a(Views.GenerateView.f8573a, 8);
        m4957a(Views.StyleSpinner.f8578a, 8);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideToolbarButtons.f8495a, "");
    }
}
