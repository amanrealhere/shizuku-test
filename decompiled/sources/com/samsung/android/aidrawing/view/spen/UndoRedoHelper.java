package com.samsung.android.aidrawing.view.spen;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.view.ViewComponent$toolbarStatusCallback$1;
import com.samsung.android.aidrawing.view.aidl.ToolbarStatusCallback;
import java.util.ArrayDeque;
import kotlin.Metadata;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/spen/UndoRedoHelper;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class UndoRedoHelper {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9828a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f9829b;

    /* JADX INFO: renamed from: c */
    public ArrayDeque f9830c;

    /* JADX INFO: renamed from: d */
    public ToolbarStatusCallback f9831d;

    public UndoRedoHelper() {
        Logger.f8663a.getClass();
        this.f9828a = Logger.Companion.m4849a("UndoRedoHelper");
        this.f9829b = new ArrayDeque();
        this.f9830c = new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    public final void m5148a(int i11, int i12) {
        if (i11 == 1 || i11 == 3) {
            this.f9829b.push(Integer.valueOf(i11));
        } else {
            this.f9830c.push(Integer.valueOf(i11));
        }
        if (i12 == 5) {
            this.f9830c.clear();
        }
        ToolbarStatusCallback toolbarStatusCallback = this.f9831d;
        if (toolbarStatusCallback != null) {
            ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback).m5049b(!this.f9829b.isEmpty());
        }
        ToolbarStatusCallback toolbarStatusCallback2 = this.f9831d;
        if (toolbarStatusCallback2 != null) {
            ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback2).m5048a(!this.f9830c.isEmpty());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5149b() {
        LoggerBase loggerBase = this.f9828a;
        loggerBase.m4853d(AbstractC8471a.m17545f(this.f9829b.size(), "getCurrentOperation undoStackOperation.size="), new Object[0]);
        loggerBase.m4853d(AbstractC8471a.m17545f(this.f9830c.size(), "getCurrentOperation redoStackOperation.size="), new Object[0]);
    }
}
