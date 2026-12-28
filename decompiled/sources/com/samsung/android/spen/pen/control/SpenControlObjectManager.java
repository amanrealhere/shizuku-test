package com.samsung.android.spen.pen.control;

import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/control/SpenControlObjectManager;", "", "coreImpl", "Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "<init>", "(Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;)V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/control/ICoreSpenControlObjectManager;", "closeControl", "", "pastePosition", "Landroid/graphics/PointF;", "getPastePosition", "()Landroid/graphics/PointF;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenControlObjectManager {
    private final ICoreSpenControlObjectManager coreImpl;

    public SpenControlObjectManager(ICoreSpenControlObjectManager coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final void closeControl() {
        this.coreImpl.closeControl();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenControlObjectManager getCoreImpl() {
        return this.coreImpl;
    }

    public final PointF getPastePosition() {
        return this.coreImpl.getPastePosition();
    }
}
