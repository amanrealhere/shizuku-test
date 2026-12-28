package com.samsung.android.app.smartcapture.aiassist.p061vi.util;

import android.content.res.Resources;
import kotlin.Metadata;
import p104dv.AbstractC4040a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m14256d2 = {"aiassist_aiRelease"}, m14257k = 2, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class DimensionUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final float m6136a(float f11) {
        return f11 * Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: b */
    public static final int m6137b(int i11) {
        return AbstractC4040a.m11465b(i11 * Resources.getSystem().getDisplayMetrics().density);
    }
}
