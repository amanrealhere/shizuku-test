package com.samsung.android.aidrawing.common.flow;

import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/FlowFactory;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FlowFactory {

    /* JADX INFO: renamed from: a */
    public static final FlowFactory f8474a = new FlowFactory();

    /* JADX INFO: renamed from: b */
    public static final StateFlowDelegate f8475b;

    /* JADX INFO: renamed from: c */
    public static final SharedFlowDelegate f8476c;

    static {
        Logger.f8663a.getClass();
        Logger.Companion companion = Logger.Companion.f8664a;
        f8475b = new StateFlowDelegate();
        f8476c = new SharedFlowDelegate();
    }

    private FlowFactory() {
    }
}
