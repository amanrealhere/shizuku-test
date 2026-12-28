package com.samsung.android.vexfwk.sdk.docscan;

import android.graphics.Bitmap;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParams;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001\u001eBS\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\t\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u000b\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocumentRefinerProcessParam;", "", "bitmap", "Landroid/graphics/Bitmap;", "docRefineParam", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "docCornerList", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "docRectBase", "isNeedIntermediateImage", "", "isClockSpeedUp", "twoPageScanBaseWidth", "", "twoPageScanBaseHeight", "<init>", "(Landroid/graphics/Bitmap;Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getDocRefineParam", "()Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "getDocCornerList", "()Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "getDocRectBase", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTwoPageScanBaseWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTwoPageScanBaseHeight", "Builder", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocumentRefinerProcessParam {
    private final Bitmap bitmap;
    private final VexFwkDocumentCorners docCornerList;
    private final VexFwkDocumentCorners docRectBase;
    private final VexFwkDocumentRefinerParams docRefineParam;
    private final Boolean isClockSpeedUp;
    private final Boolean isNeedIntermediateImage;
    private final Integer twoPageScanBaseHeight;
    private final Integer twoPageScanBaseWidth;

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u001dR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocumentRefinerProcessParam$Builder;", "", "<init>", "()V", "bitmap", "Landroid/graphics/Bitmap;", "docRefineParam", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "docCornerList", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "docRectBase", "isNeedIntermediateImage", "", "Ljava/lang/Boolean;", "isClockSpeedUp", "twoPageScanBaseWidth", "", "Ljava/lang/Integer;", "twoPageScanBaseHeight", "setBitmap", "value", "setDocumentRefinerParams", "setDocumentCorners", "setDocumentRectBase", "setNeedIntermediateImage", "setClockSpeedUp", "setTwoPageScanBaseWidth", "setTwoPageScanBaseHeight", "build", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocumentRefinerProcessParam;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        private Bitmap bitmap;
        private VexFwkDocumentCorners docCornerList;
        private VexFwkDocumentCorners docRectBase;
        private VexFwkDocumentRefinerParams docRefineParam;
        private Boolean isClockSpeedUp;
        private Boolean isNeedIntermediateImage;
        private Integer twoPageScanBaseHeight;
        private Integer twoPageScanBaseWidth;

        public final VexFwkDocumentRefinerProcessParam build() {
            Bitmap bitmap = this.bitmap;
            if (bitmap == null) {
                throw new IllegalArgumentException("bitmap is required");
            }
            VexFwkDocumentRefinerParams vexFwkDocumentRefinerParams = this.docRefineParam;
            if (vexFwkDocumentRefinerParams == null) {
                throw new IllegalArgumentException("docRefineParam is required");
            }
            VexFwkDocumentCorners vexFwkDocumentCorners = this.docCornerList;
            if (vexFwkDocumentCorners != null) {
                return new VexFwkDocumentRefinerProcessParam(bitmap, vexFwkDocumentRefinerParams, vexFwkDocumentCorners, this.docRectBase, this.isNeedIntermediateImage, this.isClockSpeedUp, this.twoPageScanBaseWidth, this.twoPageScanBaseHeight, null);
            }
            throw new IllegalArgumentException("docCornerList is required");
        }

        public final Builder setBitmap(Bitmap value) {
            AbstractC6405j.m14278f(value, "value");
            this.bitmap = value;
            return this;
        }

        public final Builder setClockSpeedUp(boolean value) {
            this.isClockSpeedUp = Boolean.valueOf(value);
            return this;
        }

        public final Builder setDocumentCorners(VexFwkDocumentCorners value) {
            AbstractC6405j.m14278f(value, "value");
            this.docCornerList = value;
            return this;
        }

        public final Builder setDocumentRectBase(VexFwkDocumentCorners value) {
            this.docRectBase = value;
            return this;
        }

        public final Builder setDocumentRefinerParams(VexFwkDocumentRefinerParams value) {
            AbstractC6405j.m14278f(value, "value");
            this.docRefineParam = value;
            return this;
        }

        public final Builder setNeedIntermediateImage(boolean value) {
            this.isNeedIntermediateImage = Boolean.valueOf(value);
            return this;
        }

        public final Builder setTwoPageScanBaseHeight(int value) {
            this.twoPageScanBaseHeight = Integer.valueOf(value);
            return this;
        }

        public final Builder setTwoPageScanBaseWidth(int value) {
            this.twoPageScanBaseWidth = Integer.valueOf(value);
            return this;
        }
    }

    public /* synthetic */ VexFwkDocumentRefinerProcessParam(Bitmap bitmap, VexFwkDocumentRefinerParams vexFwkDocumentRefinerParams, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, Boolean bool, Boolean bool2, Integer num, Integer num2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, vexFwkDocumentRefinerParams, vexFwkDocumentCorners, vexFwkDocumentCorners2, bool, bool2, num, num2);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final VexFwkDocumentCorners getDocCornerList() {
        return this.docCornerList;
    }

    public final VexFwkDocumentCorners getDocRectBase() {
        return this.docRectBase;
    }

    public final VexFwkDocumentRefinerParams getDocRefineParam() {
        return this.docRefineParam;
    }

    public final Integer getTwoPageScanBaseHeight() {
        return this.twoPageScanBaseHeight;
    }

    public final Integer getTwoPageScanBaseWidth() {
        return this.twoPageScanBaseWidth;
    }

    /* JADX INFO: renamed from: isClockSpeedUp, reason: from getter */
    public final Boolean getIsClockSpeedUp() {
        return this.isClockSpeedUp;
    }

    /* JADX INFO: renamed from: isNeedIntermediateImage, reason: from getter */
    public final Boolean getIsNeedIntermediateImage() {
        return this.isNeedIntermediateImage;
    }

    private VexFwkDocumentRefinerProcessParam(Bitmap bitmap, VexFwkDocumentRefinerParams vexFwkDocumentRefinerParams, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, Boolean bool, Boolean bool2, Integer num, Integer num2) {
        this.bitmap = bitmap;
        this.docRefineParam = vexFwkDocumentRefinerParams;
        this.docCornerList = vexFwkDocumentCorners;
        this.docRectBase = vexFwkDocumentCorners2;
        this.isNeedIntermediateImage = bool;
        this.isClockSpeedUp = bool2;
        this.twoPageScanBaseWidth = num;
        this.twoPageScanBaseHeight = num2;
    }
}
