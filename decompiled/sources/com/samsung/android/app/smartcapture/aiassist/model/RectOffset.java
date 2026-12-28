package com.samsung.android.app.smartcapture.aiassist.model;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/RectOffset;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class RectOffset {

    /* JADX INFO: renamed from: a */
    public int f11989a = 0;

    /* JADX INFO: renamed from: b */
    public int f11990b = 0;

    /* JADX INFO: renamed from: c */
    public int f11991c = 0;

    /* JADX INFO: renamed from: d */
    public int f11992d = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RectOffset)) {
            return false;
        }
        RectOffset rectOffset = (RectOffset) obj;
        return this.f11989a == rectOffset.f11989a && this.f11990b == rectOffset.f11990b && this.f11991c == rectOffset.f11991c && this.f11992d == rectOffset.f11992d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11992d) + AbstractC2834b.m8485b(this.f11991c, AbstractC2834b.m8485b(this.f11990b, Integer.hashCode(this.f11989a) * 31, 31), 31);
    }

    public final String toString() {
        int i11 = this.f11989a;
        int i12 = this.f11990b;
        int i13 = this.f11991c;
        int i14 = this.f11992d;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("RectOffset(offsetLeft=", ", offsetTop=", ", offsetRight=", i11, i12);
        sbM8502s.append(i13);
        sbM8502s.append(", offsetBottom=");
        sbM8502s.append(i14);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
