package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleColor;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class CapsuleColor {

    /* JADX INFO: renamed from: a */
    public final int f10763a;

    /* JADX INFO: renamed from: b */
    public final int f10764b;

    /* JADX INFO: renamed from: c */
    public final int f10765c;

    /* JADX INFO: renamed from: d */
    public final int f10766d;

    /* JADX INFO: renamed from: e */
    public final int f10767e;

    public CapsuleColor(int i11, int i12, int i13, int i14, int i15) {
        this.f10763a = i11;
        this.f10764b = i12;
        this.f10765c = i13;
        this.f10766d = i14;
        this.f10767e = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapsuleColor)) {
            return false;
        }
        CapsuleColor capsuleColor = (CapsuleColor) obj;
        return this.f10763a == capsuleColor.f10763a && this.f10764b == capsuleColor.f10764b && this.f10765c == capsuleColor.f10765c && this.f10766d == capsuleColor.f10766d && this.f10767e == capsuleColor.f10767e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10767e) + AbstractC2834b.m8485b(this.f10766d, AbstractC2834b.m8485b(this.f10765c, AbstractC2834b.m8485b(this.f10764b, Integer.hashCode(this.f10763a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("CapsuleColor(backgroundColor=", ", textColor=", ", pressedBackgroundColor=", this.f10763a, this.f10764b);
        AbstractC6317a.m14178v(sbM8502s, this.f10765c, ", pressedTextColor=", this.f10766d, ", rippleColor=");
        return AbstractC6317a.m14169m(sbM8502s, this.f10767e, ")");
    }
}
