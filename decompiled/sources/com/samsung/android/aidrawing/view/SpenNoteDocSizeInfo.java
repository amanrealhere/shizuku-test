package com.samsung.android.aidrawing.view;

import kotlin.Metadata;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/SpenNoteDocSizeInfo;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SpenNoteDocSizeInfo {

    /* JADX INFO: renamed from: a */
    public final int f9530a;

    /* JADX INFO: renamed from: b */
    public final int f9531b;

    public SpenNoteDocSizeInfo(int i11, int i12) {
        this.f9530a = i11;
        this.f9531b = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpenNoteDocSizeInfo)) {
            return false;
        }
        SpenNoteDocSizeInfo spenNoteDocSizeInfo = (SpenNoteDocSizeInfo) obj;
        return this.f9530a == spenNoteDocSizeInfo.f9530a && this.f9531b == spenNoteDocSizeInfo.f9531b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9531b) + (Integer.hashCode(this.f9530a) * 31);
    }

    public final String toString() {
        return AbstractC6317a.m14167k("SpenNoteDocSizeInfo(width=", ", height=", ")", this.f9530a, this.f9531b);
    }
}
