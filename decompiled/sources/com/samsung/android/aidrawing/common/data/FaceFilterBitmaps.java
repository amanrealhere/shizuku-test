package com.samsung.android.aidrawing.common.data;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/data/FaceFilterBitmaps;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class FaceFilterBitmaps {

    /* JADX INFO: renamed from: a */
    public final Bitmap f8459a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f8460b;

    public FaceFilterBitmaps(Bitmap bitmap, Bitmap bitmap2) {
        this.f8459a = bitmap;
        this.f8460b = bitmap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceFilterBitmaps)) {
            return false;
        }
        FaceFilterBitmaps faceFilterBitmaps = (FaceFilterBitmaps) obj;
        return AbstractC6405j.m14274b(this.f8459a, faceFilterBitmaps.f8459a) && AbstractC6405j.m14274b(this.f8460b, faceFilterBitmaps.f8460b);
    }

    public final int hashCode() {
        return this.f8460b.hashCode() + (this.f8459a.hashCode() * 31);
    }

    public final String toString() {
        return "FaceFilterBitmaps(originImage=" + this.f8459a + ", originMask=" + this.f8460b + ")";
    }
}
