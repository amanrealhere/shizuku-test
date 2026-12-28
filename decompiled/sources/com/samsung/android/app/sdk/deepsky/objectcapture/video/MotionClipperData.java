package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import android.net.Uri;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperData;", "", "imageUri", "Landroid/net/Uri;", "x", "", "y", "videoFrameIndex", "", "dstPath", "", "panelString", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperPanelString;", "<init>", "(Landroid/net/Uri;FFILjava/lang/String;Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperPanelString;)V", "getImageUri", "()Landroid/net/Uri;", "getX", "()F", "getY", "getVideoFrameIndex", "()I", "getDstPath", "()Ljava/lang/String;", "getPanelString", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/MotionClipperPanelString;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class MotionClipperData {
    private final String dstPath;
    private final Uri imageUri;
    private final MotionClipperPanelString panelString;
    private final int videoFrameIndex;
    private final float x;
    private final float y;

    public MotionClipperData(Uri imageUri, float f11, float f12, int i11, String dstPath, MotionClipperPanelString panelString) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(dstPath, "dstPath");
        AbstractC6405j.m14278f(panelString, "panelString");
        this.imageUri = imageUri;
        this.x = f11;
        this.y = f12;
        this.videoFrameIndex = i11;
        this.dstPath = dstPath;
        this.panelString = panelString;
    }

    public static /* synthetic */ MotionClipperData copy$default(MotionClipperData motionClipperData, Uri uri, float f11, float f12, int i11, String str, MotionClipperPanelString motionClipperPanelString, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            uri = motionClipperData.imageUri;
        }
        if ((i12 & 2) != 0) {
            f11 = motionClipperData.x;
        }
        if ((i12 & 4) != 0) {
            f12 = motionClipperData.y;
        }
        if ((i12 & 8) != 0) {
            i11 = motionClipperData.videoFrameIndex;
        }
        if ((i12 & 16) != 0) {
            str = motionClipperData.dstPath;
        }
        if ((i12 & 32) != 0) {
            motionClipperPanelString = motionClipperData.panelString;
        }
        String str2 = str;
        MotionClipperPanelString motionClipperPanelString2 = motionClipperPanelString;
        return motionClipperData.copy(uri, f11, f12, i11, str2, motionClipperPanelString2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getImageUri() {
        return this.imageUri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVideoFrameIndex() {
        return this.videoFrameIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDstPath() {
        return this.dstPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MotionClipperPanelString getPanelString() {
        return this.panelString;
    }

    public final MotionClipperData copy(Uri imageUri, float x2, float y6, int videoFrameIndex, String dstPath, MotionClipperPanelString panelString) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(dstPath, "dstPath");
        AbstractC6405j.m14278f(panelString, "panelString");
        return new MotionClipperData(imageUri, x2, y6, videoFrameIndex, dstPath, panelString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionClipperData)) {
            return false;
        }
        MotionClipperData motionClipperData = (MotionClipperData) other;
        return AbstractC6405j.m14274b(this.imageUri, motionClipperData.imageUri) && Float.compare(this.x, motionClipperData.x) == 0 && Float.compare(this.y, motionClipperData.y) == 0 && this.videoFrameIndex == motionClipperData.videoFrameIndex && AbstractC6405j.m14274b(this.dstPath, motionClipperData.dstPath) && AbstractC6405j.m14274b(this.panelString, motionClipperData.panelString);
    }

    public final String getDstPath() {
        return this.dstPath;
    }

    public final Uri getImageUri() {
        return this.imageUri;
    }

    public final MotionClipperPanelString getPanelString() {
        return this.panelString;
    }

    public final int getVideoFrameIndex() {
        return this.videoFrameIndex;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public int hashCode() {
        return this.panelString.hashCode() + AbstractC6317a.m14159c(AbstractC2834b.m8485b(this.videoFrameIndex, AbstractC0073a.m149a(this.y, AbstractC0073a.m149a(this.x, this.imageUri.hashCode() * 31, 31), 31), 31), 31, this.dstPath);
    }

    public String toString() {
        return "MotionClipperData(imageUri=" + this.imageUri + ", x=" + this.x + ", y=" + this.y + ", videoFrameIndex=" + this.videoFrameIndex + ", dstPath=" + this.dstPath + ", panelString=" + this.panelString + ")";
    }

    public /* synthetic */ MotionClipperData(Uri uri, float f11, float f12, int i11, String str, MotionClipperPanelString motionClipperPanelString, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, f11, f12, i11, (i12 & 16) != 0 ? "" : str, motionClipperPanelString);
    }
}
