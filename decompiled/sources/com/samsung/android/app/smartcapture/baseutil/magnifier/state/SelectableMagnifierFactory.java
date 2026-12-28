package com.samsung.android.app.smartcapture.baseutil.magnifier.state;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public class SelectableMagnifierFactory extends MagnifierFactory {
    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: c */
    public int mo6532c() {
        return 2;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: d */
    public final boolean mo6536d(Point point, int i11, int i12, Rect rect) {
        int i13 = point.y;
        return i13 < i12 || i13 + i11 > rect.bottom;
    }
}
