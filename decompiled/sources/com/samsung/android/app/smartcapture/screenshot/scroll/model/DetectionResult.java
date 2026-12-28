package com.samsung.android.app.smartcapture.screenshot.scroll.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/model/DetectionResult;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class DetectionResult {

    /* JADX INFO: renamed from: a */
    public final Rect f15043a;

    /* JADX INFO: renamed from: b */
    public final int f15044b;

    /* JADX INFO: renamed from: c */
    public final int f15045c;

    /* JADX INFO: renamed from: d */
    public final RemoteAppViewInfo f15046d;

    /* JADX INFO: renamed from: e */
    public final ScrollInfo f15047e;

    /* JADX INFO: renamed from: f */
    public final Bitmap f15048f;

    /* JADX INFO: renamed from: g */
    public final boolean f15049g;

    /* JADX INFO: renamed from: h */
    public final boolean f15050h;

    /* JADX INFO: renamed from: i */
    public final int f15051i;

    public DetectionResult(Rect rect, int i11, int i12, RemoteAppViewInfo remoteAppViewInfo, ScrollInfo scrollInfo, Bitmap bitmap, boolean z9, int i13, int i14) {
        z9 = (i14 & 64) != 0 ? false : z9;
        boolean z11 = (i14 & 128) == 0;
        i13 = (i14 & 256) != 0 ? 0 : i13;
        this.f15043a = rect;
        this.f15044b = i11;
        this.f15045c = i12;
        this.f15046d = remoteAppViewInfo;
        this.f15047e = scrollInfo;
        this.f15048f = bitmap;
        this.f15049g = z9;
        this.f15050h = z11;
        this.f15051i = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectionResult)) {
            return false;
        }
        DetectionResult detectionResult = (DetectionResult) obj;
        return AbstractC6405j.m14274b(this.f15043a, detectionResult.f15043a) && this.f15044b == detectionResult.f15044b && this.f15045c == detectionResult.f15045c && AbstractC6405j.m14274b(this.f15046d, detectionResult.f15046d) && AbstractC6405j.m14274b(this.f15047e, detectionResult.f15047e) && AbstractC6405j.m14274b(this.f15048f, detectionResult.f15048f) && this.f15049g == detectionResult.f15049g && this.f15050h == detectionResult.f15050h && this.f15051i == detectionResult.f15051i;
    }

    public final int hashCode() {
        Rect rect = this.f15043a;
        int iM8485b = AbstractC2834b.m8485b(this.f15045c, AbstractC2834b.m8485b(this.f15044b, (rect == null ? 0 : rect.hashCode()) * 31, 31), 31);
        RemoteAppViewInfo remoteAppViewInfo = this.f15046d;
        int iHashCode = (iM8485b + (remoteAppViewInfo == null ? 0 : remoteAppViewInfo.hashCode())) * 31;
        ScrollInfo scrollInfo = this.f15047e;
        int iHashCode2 = (iHashCode + (scrollInfo == null ? 0 : scrollInfo.hashCode())) * 31;
        Bitmap bitmap = this.f15048f;
        return Integer.hashCode(this.f15051i) + AbstractC0073a.m151c(AbstractC0073a.m151c((iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0)) * 31, 31, this.f15049g), 31, this.f15050h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DetectionResult(detectedArea=");
        sb2.append(this.f15043a);
        sb2.append(", detectionType=");
        sb2.append(this.f15044b);
        sb2.append(", draggedHeight=");
        sb2.append(this.f15045c);
        sb2.append(", detectedViewInfo=");
        sb2.append(this.f15046d);
        sb2.append(", targetAppScrollInfo=");
        sb2.append(this.f15047e);
        sb2.append(", screenshotBeforeDetect=");
        sb2.append(this.f15048f);
        sb2.append(", isNoOverlapAreaDetected=");
        sb2.append(this.f15049g);
        sb2.append(", isUnsupportedViewDetected=");
        sb2.append(this.f15050h);
        sb2.append(", movedHeightByDetection=");
        return AbstractC6317a.m14169m(sb2, this.f15051i, ")");
    }
}
