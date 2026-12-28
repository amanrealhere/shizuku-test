package com.samsung.android.vexfwk.sdk.imgclipper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.imageclipper.VexFwkImageClipperResultCode;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.param.VexFwkImageClipperInfo;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ne.C7540a;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0003\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0003¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "objectCapture", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;", "bitmap", "Landroid/graphics/Bitmap;", "objectCaptureSuccess", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "objectCaptureClipResult", "clipperInfo", "Lcom/samsung/android/vexfwk/param/VexFwkImageClipperInfo;", "populateClipBitmap", "Companion", "ClipBitmap", "ClipResult", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageClipper extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageClipper";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_CLIPPER);

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipBitmap;", "", "bitmap", "Landroid/graphics/Bitmap;", "roi", "Landroid/graphics/Rect;", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getRoi", "()Landroid/graphics/Rect;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ClipBitmap {
        private final Bitmap bitmap;
        private final Rect roi;

        public ClipBitmap(Bitmap bitmap, Rect roi) {
            AbstractC6405j.m14278f(bitmap, "bitmap");
            AbstractC6405j.m14278f(roi, "roi");
            this.bitmap = bitmap;
            this.roi = roi;
        }

        public static /* synthetic */ ClipBitmap copy$default(ClipBitmap clipBitmap, Bitmap bitmap, Rect rect, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bitmap = clipBitmap.bitmap;
            }
            if ((i11 & 2) != 0) {
                rect = clipBitmap.roi;
            }
            return clipBitmap.copy(bitmap, rect);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getRoi() {
            return this.roi;
        }

        public final ClipBitmap copy(Bitmap bitmap, Rect roi) {
            AbstractC6405j.m14278f(bitmap, "bitmap");
            AbstractC6405j.m14278f(roi, "roi");
            return new ClipBitmap(bitmap, roi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClipBitmap)) {
                return false;
            }
            ClipBitmap clipBitmap = (ClipBitmap) other;
            return AbstractC6405j.m14274b(this.bitmap, clipBitmap.bitmap) && AbstractC6405j.m14274b(this.roi, clipBitmap.roi);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final Rect getRoi() {
            return this.roi;
        }

        public int hashCode() {
            return this.roi.hashCode() + (this.bitmap.hashCode() * 31);
        }

        public String toString() {
            return "ClipBitmap(bitmap=" + this.bitmap + ", roi=" + this.roi + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class ClipResult {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult$Error;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;", "resultCode", "Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends ClipResult {
            private final VexFwkImageClipperResultCode resultCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkImageClipperResultCode resultCode) {
                super(null);
                AbstractC6405j.m14278f(resultCode, "resultCode");
                this.resultCode = resultCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkImageClipperResultCode vexFwkImageClipperResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkImageClipperResultCode = error.resultCode;
                }
                return error.copy(vexFwkImageClipperResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkImageClipperResultCode getResultCode() {
                return this.resultCode;
            }

            public final Error copy(VexFwkImageClipperResultCode resultCode) {
                AbstractC6405j.m14278f(resultCode, "resultCode");
                return new Error(resultCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.resultCode == ((Error) other).resultCode;
            }

            public final VexFwkImageClipperResultCode getResultCode() {
                return this.resultCode;
            }

            public int hashCode() {
                return this.resultCode.hashCode();
            }

            public String toString() {
                return "Error(resultCode=" + this.resultCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult$Success;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;", "singleBitmap", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipBitmap;", "objectsBitmap", "", "<init>", "(Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipBitmap;Ljava/util/List;)V", "getSingleBitmap", "()Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipBitmap;", "getObjectsBitmap", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends ClipResult {
            private final List<ClipBitmap> objectsBitmap;
            private final ClipBitmap singleBitmap;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(ClipBitmap singleBitmap, List<ClipBitmap> objectsBitmap) {
                super(null);
                AbstractC6405j.m14278f(singleBitmap, "singleBitmap");
                AbstractC6405j.m14278f(objectsBitmap, "objectsBitmap");
                this.singleBitmap = singleBitmap;
                this.objectsBitmap = objectsBitmap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, ClipBitmap clipBitmap, List list, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    clipBitmap = success.singleBitmap;
                }
                if ((i11 & 2) != 0) {
                    list = success.objectsBitmap;
                }
                return success.copy(clipBitmap, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ClipBitmap getSingleBitmap() {
                return this.singleBitmap;
            }

            public final List<ClipBitmap> component2() {
                return this.objectsBitmap;
            }

            public final Success copy(ClipBitmap singleBitmap, List<ClipBitmap> objectsBitmap) {
                AbstractC6405j.m14278f(singleBitmap, "singleBitmap");
                AbstractC6405j.m14278f(objectsBitmap, "objectsBitmap");
                return new Success(singleBitmap, objectsBitmap);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return AbstractC6405j.m14274b(this.singleBitmap, success.singleBitmap) && AbstractC6405j.m14274b(this.objectsBitmap, success.objectsBitmap);
            }

            public final List<ClipBitmap> getObjectsBitmap() {
                return this.objectsBitmap;
            }

            public final ClipBitmap getSingleBitmap() {
                return this.singleBitmap;
            }

            public int hashCode() {
                return this.objectsBitmap.hashCode() + (this.singleBitmap.hashCode() * 31);
            }

            public String toString() {
                return "Success(singleBitmap=" + this.singleBitmap + ", objectsBitmap=" + this.objectsBitmap + ")";
            }
        }

        public /* synthetic */ ClipResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ClipResult() {
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageClipper.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkImageClipperResultCode.values().length];
            try {
                iArr[VexFwkImageClipperResultCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkImageClipper configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_CLIPPER, new C7540a(21));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClipResult objectCapture$lambda$8(Bitmap bitmap, VexFwkImageClipper this$0) throws Throwable {
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "objectCapture E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap)).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_CLIPPER).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                if (((VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE)) != VexFwkNodeResultCode.OK) {
                    throw new IllegalStateException("Failed to capture object");
                }
                ClipResult clipResultObjectCaptureSuccess = this$0.objectCaptureSuccess(vexFwkSessionTotalResult);
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.d(str, "objectCapture X");
                return clipResultObjectCaptureSuccess;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkSessionTotalResult, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12489ke.m21999a(syncBuild, th4);
                throw th5;
            }
        }
    }

    private final ClipResult objectCaptureClipResult(VexFwkImageClipperInfo clipperInfo, VexFwkSessionTotalResult totalResult) {
        Rect[] objectsRect = clipperInfo.getObjectsRect();
        return (objectsRect != null ? objectsRect.length : 0) > 0 ? populateClipBitmap(clipperInfo, totalResult) : new ClipResult.Error(VexFwkImageClipperResultCode.ERR_NO_OBJECT);
    }

    private final ClipResult objectCaptureSuccess(VexFwkSessionTotalResult totalResult) {
        VexFwkImageClipperInfo vexFwkImageClipperInfo = (VexFwkImageClipperInfo) totalResult.getResultMetadata().get(VexFwkMetadataKey.IMAGE_CLIPPER_INFO.INSTANCE);
        if (vexFwkImageClipperInfo != null) {
            return WhenMappings.$EnumSwitchMapping$0[vexFwkImageClipperInfo.getResultCode().ordinal()] == 1 ? objectCaptureClipResult(vexFwkImageClipperInfo, totalResult) : new ClipResult.Error(vexFwkImageClipperInfo.getResultCode());
        }
        return new ClipResult.Error(VexFwkImageClipperResultCode.ERR_UNKNOWN);
    }

    private final ClipResult populateClipBitmap(VexFwkImageClipperInfo clipperInfo, VexFwkSessionTotalResult totalResult) {
        LinkedList linkedList = new LinkedList();
        Iterator<T> it = totalResult.getPartialResults().iterator();
        ClipBitmap clipBitmap = null;
        boolean z9 = true;
        int i11 = 0;
        while (it.hasNext()) {
            List<VexFwkBuffer> outputBuffers = ((VexFwkSessionPartialResult) it.next()).getOutputBuffers();
            ArrayList<VexFwkBuffer> arrayList = new ArrayList();
            for (Object obj : outputBuffers) {
                if (((VexFwkBuffer) obj).getStreamId() == 1) {
                    arrayList.add(obj);
                }
            }
            for (VexFwkBuffer vexFwkBuffer : arrayList) {
                if (z9) {
                    Bitmap bitmapConvertToBitmap$default = VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, vexFwkBuffer.getHardwareBuffer(), false, null, 6, null);
                    Rect singleRect = clipperInfo.getSingleRect();
                    AbstractC6405j.m14275c(singleRect);
                    clipBitmap = new ClipBitmap(bitmapConvertToBitmap$default, singleRect);
                    z9 = false;
                } else {
                    Bitmap bitmapConvertToBitmap$default2 = VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, vexFwkBuffer.getHardwareBuffer(), false, null, 6, null);
                    Rect[] objectsRect = clipperInfo.getObjectsRect();
                    AbstractC6405j.m14275c(objectsRect);
                    linkedList.add(new ClipBitmap(bitmapConvertToBitmap$default2, objectsRect[i11]));
                    i11++;
                }
            }
        }
        AbstractC6405j.m14275c(clipBitmap);
        return new ClipResult.Success(clipBitmap, linkedList);
    }

    public final VexFwkImageClipper configure() {
        return (VexFwkImageClipper) configureWith(this, new C7540a(22));
    }

    public final CompletableFuture<ClipResult> objectCapture(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        CompletableFuture<ClipResult> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3231b(6, bitmap, this));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
