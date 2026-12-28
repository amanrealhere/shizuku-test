package com.samsung.android.aidrawing.view;

import com.samsung.android.aidrawing.view.aidl.ToolbarStatusCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/aidrawing/view/ViewComponent$toolbarStatusCallback$1", "Lcom/samsung/android/aidrawing/view/aidl/ToolbarStatusCallback;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ViewComponent$toolbarStatusCallback$1 implements ToolbarStatusCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewComponent f9550a;

    public ViewComponent$toolbarStatusCallback$1(ViewComponent viewComponent) {
        this.f9550a = viewComponent;
    }

    /* JADX INFO: renamed from: a */
    public final void m5048a(boolean z9) {
        this.f9550a.f9536h.f9843a.f8854w2.setActivated(z9);
    }

    /* JADX INFO: renamed from: b */
    public final void m5049b(boolean z9) {
        this.f9550a.f9536h.f9843a.f8837C2.setActivated(z9);
    }
}
