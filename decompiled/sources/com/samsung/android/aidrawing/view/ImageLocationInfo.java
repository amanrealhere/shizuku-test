package com.samsung.android.aidrawing.view;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/ImageLocationInfo;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ImageLocationInfo {

    /* JADX INFO: renamed from: a */
    public final int f9520a;

    /* JADX INFO: renamed from: b */
    public final int f9521b;

    /* JADX INFO: renamed from: c */
    public final float f9522c;

    /* JADX INFO: renamed from: d */
    public final float f9523d;

    public ImageLocationInfo(float f11, float f12, int i11, int i12) {
        this.f9520a = i11;
        this.f9521b = i12;
        this.f9522c = f11;
        this.f9523d = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageLocationInfo)) {
            return false;
        }
        ImageLocationInfo imageLocationInfo = (ImageLocationInfo) obj;
        return this.f9520a == imageLocationInfo.f9520a && this.f9521b == imageLocationInfo.f9521b && Float.compare(this.f9522c, imageLocationInfo.f9522c) == 0 && Float.compare(this.f9523d, imageLocationInfo.f9523d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9523d) + AbstractC0073a.m149a(this.f9522c, AbstractC2834b.m8485b(this.f9521b, Integer.hashCode(this.f9520a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("ImageLocationInfo(width=", ", height=", ", x=", this.f9520a, this.f9521b);
        sbM8502s.append(this.f9522c);
        sbM8502s.append(", y=");
        sbM8502s.append(this.f9523d);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
