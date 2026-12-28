package com.samsung.android.aidrawing.common.data;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/data/SgeBitmaps;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SgeBitmaps {

    /* JADX INFO: renamed from: a */
    public final Bitmap f8468a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f8469b;

    /* JADX INFO: renamed from: c */
    public final Bitmap f8470c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f8471d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f8472e;

    /* JADX INFO: renamed from: f */
    public final Rect f8473f;

    public SgeBitmaps(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, Bitmap bitmap5, Rect rect) {
        this.f8468a = bitmap;
        this.f8469b = bitmap2;
        this.f8470c = bitmap3;
        this.f8471d = bitmap4;
        this.f8472e = bitmap5;
        this.f8473f = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SgeBitmaps)) {
            return false;
        }
        SgeBitmaps sgeBitmaps = (SgeBitmaps) obj;
        return AbstractC6405j.m14274b(this.f8468a, sgeBitmaps.f8468a) && AbstractC6405j.m14274b(this.f8469b, sgeBitmaps.f8469b) && AbstractC6405j.m14274b(this.f8470c, sgeBitmaps.f8470c) && AbstractC6405j.m14274b(this.f8471d, sgeBitmaps.f8471d) && AbstractC6405j.m14274b(this.f8472e, sgeBitmaps.f8472e) && AbstractC6405j.m14274b(this.f8473f, sgeBitmaps.f8473f);
    }

    public final int hashCode() {
        return this.f8473f.hashCode() + ((this.f8472e.hashCode() + ((this.f8471d.hashCode() + ((this.f8470c.hashCode() + ((this.f8469b.hashCode() + (this.f8468a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SgeBitmaps(originBitmap=" + this.f8468a + ", sketchBitmap=" + this.f8469b + ", croppedSketchBase=" + this.f8470c + ", croppedBase=" + this.f8471d + ", croppedMask=" + this.f8472e + ", cropPosition=" + this.f8473f + ")";
    }
}
