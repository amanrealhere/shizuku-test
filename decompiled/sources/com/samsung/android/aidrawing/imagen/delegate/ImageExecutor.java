package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/delegate/ImageExecutor;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ImageExecutor {
    /* JADX INFO: renamed from: a */
    public static void m4956a() {
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5097b();
        Views.GenerateView targetView = Views.GenerateView.f8573a;
        AbstractC6405j.m14278f(targetView, "targetView");
        FlowFactory flowFactory = FlowFactory.f8474a;
        flowFactory.getClass();
        SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
        SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.SetVisibilityEvent(targetView, 8));
        Views.StyleSpinner targetView2 = Views.StyleSpinner.f8578a;
        AbstractC6405j.m14278f(targetView2, "targetView");
        flowFactory.getClass();
        SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.SetVisibilityEvent(targetView2, 8));
        flowFactory.getClass();
        sharedFlowDelegate.f8552d.m4809a(FlowEvent.HideToolbarButtons.f8495a, "");
    }
}
