package com.samsung.android.aidrawing.view.rootview;

import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/LoadingViewDelegate;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LoadingViewDelegate {

    /* JADX INFO: renamed from: a */
    public static final LoadingViewDelegate f9753a = new LoadingViewDelegate();

    private LoadingViewDelegate() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5096a() {
        FlowFactory.f8474a.getClass();
        SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.SetVisibilityEvent(Views.LoadingView.f8574a, 8));
        FlowFactory.f8475b.f8631P.m4836q(false);
    }

    /* JADX INFO: renamed from: b */
    public static void m5097b() {
        FlowFactory.f8474a.getClass();
        SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.SetVisibilityEvent(Views.LoadingView.f8574a, 0));
        FlowFactory.f8475b.f8631P.m4836q(true);
    }
}
