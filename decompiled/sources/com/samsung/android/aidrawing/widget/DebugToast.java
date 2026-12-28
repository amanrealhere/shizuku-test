package com.samsung.android.aidrawing.widget;

import android.content.Context;
import android.widget.Toast;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/widget/DebugToast;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DebugToast {

    /* JADX INFO: renamed from: a */
    public static final DebugToast f9881a = new DebugToast();

    private DebugToast() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5176a(Context context, String msg) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(msg, "msg");
        FlowFactory.f8474a.getClass();
        if (((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            Toast.makeText(context, msg, 0).show();
        }
    }
}
