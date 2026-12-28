package com.samsung.android.aidrawing.common.state;

import com.samsung.android.aidrawing.common.data.PanelDrawingMode;
import com.samsung.android.aidrawing.common.flow.state.StateFlowWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/state/ModeStateManager;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ModeStateManager {

    /* JADX INFO: renamed from: a */
    public static final ModeStateManager f8683a = new ModeStateManager();

    /* JADX INFO: renamed from: b */
    public static final StateFlowWrapper f8684b = new StateFlowWrapper();

    private ModeStateManager() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4861a() {
        return f8684b.m4846a() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4862b() {
        StateFlowWrapper stateFlowWrapper = f8684b;
        return (stateFlowWrapper.m4846a() == 0 || ((Number) stateFlowWrapper.f8660a.f8598i.f21943a.getValue()).intValue() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4863c() {
        String str = (String) f8684b.f8660a.f8585F.f21943a.getValue();
        PanelDrawingMode.f8464a.getClass();
        return AbstractC6405j.m14274b(str, PanelDrawingMode.f8467d);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4864d() {
        return f8684b.m4846a() == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4865e() {
        String str = (String) f8684b.f8660a.f8585F.f21943a.getValue();
        PanelDrawingMode.f8464a.getClass();
        return AbstractC6405j.m14274b(str, PanelDrawingMode.f8466c);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4866f() {
        return f8684b.m4846a() == 1;
    }
}
