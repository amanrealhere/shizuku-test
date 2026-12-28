package com.samsung.android.app.sdk.deepsky.objectcapture.base;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001f\u001a\u00020 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003JK\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u000bHÖ\u0001J\t\u0010+\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "", "isCaptured", "", "maskedObject", "Landroid/graphics/Bitmap;", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "boundingBox", "Landroid/graphics/Rect;", "errorCode", "", "solutionInfo", "", "<init>", "(ZLandroid/graphics/Bitmap;[ILandroid/graphics/Rect;ILjava/lang/String;)V", "()Z", "getMaskedObject", "()Landroid/graphics/Bitmap;", "getMask", "()[I", "setMask", "([I)V", "getBoundingBox", "()Landroid/graphics/Rect;", "setBoundingBox", "(Landroid/graphics/Rect;)V", "getErrorCode", "()I", "getSolutionInfo", "()Ljava/lang/String;", "release", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class MaskedObjectResult {
    private static final String TAG = "MaskedObjectResult";
    private Rect boundingBox;
    private final int errorCode;
    private final boolean isCaptured;
    private int[] mask;
    private final Bitmap maskedObject;
    private final String solutionInfo;

    public MaskedObjectResult(boolean z9, Bitmap bitmap, int[] iArr, Rect rect, int i11, String solutionInfo) {
        AbstractC6405j.m14278f(solutionInfo, "solutionInfo");
        this.isCaptured = z9;
        this.maskedObject = bitmap;
        this.mask = iArr;
        this.boundingBox = rect;
        this.errorCode = i11;
        this.solutionInfo = solutionInfo;
    }

    public static /* synthetic */ MaskedObjectResult copy$default(MaskedObjectResult maskedObjectResult, boolean z9, Bitmap bitmap, int[] iArr, Rect rect, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z9 = maskedObjectResult.isCaptured;
        }
        if ((i12 & 2) != 0) {
            bitmap = maskedObjectResult.maskedObject;
        }
        if ((i12 & 4) != 0) {
            iArr = maskedObjectResult.mask;
        }
        if ((i12 & 8) != 0) {
            rect = maskedObjectResult.boundingBox;
        }
        if ((i12 & 16) != 0) {
            i11 = maskedObjectResult.errorCode;
        }
        if ((i12 & 32) != 0) {
            str = maskedObjectResult.solutionInfo;
        }
        int i13 = i11;
        String str2 = str;
        return maskedObjectResult.copy(z9, bitmap, iArr, rect, i13, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCaptured() {
        return this.isCaptured;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getMaskedObject() {
        return this.maskedObject;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int[] getMask() {
        return this.mask;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Rect getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSolutionInfo() {
        return this.solutionInfo;
    }

    public final MaskedObjectResult copy(boolean isCaptured, Bitmap maskedObject, int[] mask, Rect boundingBox, int errorCode, String solutionInfo) {
        AbstractC6405j.m14278f(solutionInfo, "solutionInfo");
        return new MaskedObjectResult(isCaptured, maskedObject, mask, boundingBox, errorCode, solutionInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskedObjectResult)) {
            return false;
        }
        MaskedObjectResult maskedObjectResult = (MaskedObjectResult) other;
        return this.isCaptured == maskedObjectResult.isCaptured && AbstractC6405j.m14274b(this.maskedObject, maskedObjectResult.maskedObject) && AbstractC6405j.m14274b(this.mask, maskedObjectResult.mask) && AbstractC6405j.m14274b(this.boundingBox, maskedObjectResult.boundingBox) && this.errorCode == maskedObjectResult.errorCode && AbstractC6405j.m14274b(this.solutionInfo, maskedObjectResult.solutionInfo);
    }

    public final Rect getBoundingBox() {
        return this.boundingBox;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final int[] getMask() {
        return this.mask;
    }

    public final Bitmap getMaskedObject() {
        return this.maskedObject;
    }

    public final String getSolutionInfo() {
        return this.solutionInfo;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isCaptured) * 31;
        Bitmap bitmap = this.maskedObject;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        int[] iArr = this.mask;
        int iHashCode3 = (iHashCode2 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        Rect rect = this.boundingBox;
        return this.solutionInfo.hashCode() + AbstractC2834b.m8485b(this.errorCode, (iHashCode3 + (rect != null ? rect.hashCode() : 0)) * 31, 31);
    }

    public final boolean isCaptured() {
        return this.isCaptured;
    }

    public final void release() {
        LibLogger.m5249d(TAG, "release MaskedObjectResult");
        Bitmap bitmap = this.maskedObject;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.mask = null;
        this.boundingBox = null;
    }

    public final void setBoundingBox(Rect rect) {
        this.boundingBox = rect;
    }

    public final void setMask(int[] iArr) {
        this.mask = iArr;
    }

    public String toString() {
        return "MaskedObjectResult(isCaptured=" + this.isCaptured + ", maskedObject=" + this.maskedObject + ", mask=" + Arrays.toString(this.mask) + ", boundingBox=" + this.boundingBox + ", errorCode=" + this.errorCode + ", solutionInfo=" + this.solutionInfo + ")";
    }

    public /* synthetic */ MaskedObjectResult(boolean z9, Bitmap bitmap, int[] iArr, Rect rect, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, bitmap, iArr, rect, (i12 & 16) != 0 ? 0 : i11, (i12 & 32) != 0 ? "" : str);
    }
}
