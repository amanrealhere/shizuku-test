package com.samsung.android.vexfwk.sdk.depthmap;

import ai.C0261d;
import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.depthmap.DepthDataType;
import com.samsung.android.vexfwk.depthmap.DepthModeType;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkDepthMapCapabilities;
import com.samsung.android.vexfwk.param.VexFwkDepthMapParams;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkOrientation;
import com.samsung.android.vexfwk.sdk.common.C3225a;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import im.C5685a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7337t;
import mu.C7339v;
import p112e5.C4193a;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0003\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "convertToVexFwkDepthMapParams", "Lcom/samsung/android/vexfwk/param/VexFwkDepthMapParams;", "depthParam", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$DepthMapParam;", "getDepthMap", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "bitmap", "Landroid/graphics/Bitmap;", "depth", "handleProcessResult", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "getDepthInternal", "pipelineName", "", "Companion", "DepthMapParam", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDepthMapProcessor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_DEPTH_MAP = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDepthMapProcessor";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C4291c(14));

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_DEPTH_MAP", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "getSupportedFeatures", "", "Lcom/samsung/android/vexfwk/depthmap/DepthModeType;", "getDepthParam", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$DepthMapParam;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkDepthMapCapabilities getSupportedFeatures$lambda$1$lambda$0() {
            return new VexFwkDepthMapCapabilities();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final DepthMapParam getDepthParam() {
            return new DepthMapParam(DepthModeType.DEPTH_QUALITY_MODE_HIGH, DepthDataType.DEPTH_DATA_TYPE_FLOAT, -1, VexFwkOrientation.ORIENTATION_ROTATE_0);
        }

        public final List<DepthModeType> getSupportedFeatures() {
            try {
                VexFwkDepthMapCapabilities vexFwkDepthMapCapabilities = (VexFwkDepthMapCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.DEPTHMAP_PROCESSOR).getOrElse(VexFwkMetadataKey.PROPERTY_DEPTHMAP_CAPABILITIES.INSTANCE, new C4193a(15));
                Log.d(VexFwkDepthMapProcessor.TAG, "getSupportedFeatures result: " + vexFwkDepthMapCapabilities);
                return vexFwkDepthMapCapabilities;
            } catch (Exception e2) {
                Log.e(VexFwkDepthMapProcessor.TAG, "Failed to get supported features", e2);
                return C7339v.f30921a;
            }
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkDepthMapProcessor.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$DepthMapParam;", "", "depthMode", "Lcom/samsung/android/vexfwk/depthmap/DepthModeType;", "depthData", "Lcom/samsung/android/vexfwk/depthmap/DepthDataType;", "focalLength", "", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "<init>", "(Lcom/samsung/android/vexfwk/depthmap/DepthModeType;Lcom/samsung/android/vexfwk/depthmap/DepthDataType;ILcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "getDepthMode", "()Lcom/samsung/android/vexfwk/depthmap/DepthModeType;", "setDepthMode", "(Lcom/samsung/android/vexfwk/depthmap/DepthModeType;)V", "getDepthData", "()Lcom/samsung/android/vexfwk/depthmap/DepthDataType;", "setDepthData", "(Lcom/samsung/android/vexfwk/depthmap/DepthDataType;)V", "getFocalLength", "()I", "setFocalLength", "(I)V", "getImageOrientation", "()Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "setImageOrientation", "(Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DepthMapParam {
        private DepthDataType depthData;
        private DepthModeType depthMode;
        private int focalLength;
        private VexFwkOrientation imageOrientation;

        public DepthMapParam(DepthModeType depthMode, DepthDataType depthData, int i11, VexFwkOrientation imageOrientation) {
            AbstractC6405j.m14278f(depthMode, "depthMode");
            AbstractC6405j.m14278f(depthData, "depthData");
            AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
            this.depthMode = depthMode;
            this.depthData = depthData;
            this.focalLength = i11;
            this.imageOrientation = imageOrientation;
        }

        public static /* synthetic */ DepthMapParam copy$default(DepthMapParam depthMapParam, DepthModeType depthModeType, DepthDataType depthDataType, int i11, VexFwkOrientation vexFwkOrientation, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                depthModeType = depthMapParam.depthMode;
            }
            if ((i12 & 2) != 0) {
                depthDataType = depthMapParam.depthData;
            }
            if ((i12 & 4) != 0) {
                i11 = depthMapParam.focalLength;
            }
            if ((i12 & 8) != 0) {
                vexFwkOrientation = depthMapParam.imageOrientation;
            }
            return depthMapParam.copy(depthModeType, depthDataType, i11, vexFwkOrientation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DepthModeType getDepthMode() {
            return this.depthMode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DepthDataType getDepthData() {
            return this.depthData;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFocalLength() {
            return this.focalLength;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VexFwkOrientation getImageOrientation() {
            return this.imageOrientation;
        }

        public final DepthMapParam copy(DepthModeType depthMode, DepthDataType depthData, int focalLength, VexFwkOrientation imageOrientation) {
            AbstractC6405j.m14278f(depthMode, "depthMode");
            AbstractC6405j.m14278f(depthData, "depthData");
            AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
            return new DepthMapParam(depthMode, depthData, focalLength, imageOrientation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DepthMapParam)) {
                return false;
            }
            DepthMapParam depthMapParam = (DepthMapParam) other;
            return this.depthMode == depthMapParam.depthMode && this.depthData == depthMapParam.depthData && this.focalLength == depthMapParam.focalLength && this.imageOrientation == depthMapParam.imageOrientation;
        }

        public final DepthDataType getDepthData() {
            return this.depthData;
        }

        public final DepthModeType getDepthMode() {
            return this.depthMode;
        }

        public final int getFocalLength() {
            return this.focalLength;
        }

        public final VexFwkOrientation getImageOrientation() {
            return this.imageOrientation;
        }

        public int hashCode() {
            return this.imageOrientation.hashCode() + AbstractC2834b.m8485b(this.focalLength, (this.depthData.hashCode() + (this.depthMode.hashCode() * 31)) * 31, 31);
        }

        public final void setDepthData(DepthDataType depthDataType) {
            AbstractC6405j.m14278f(depthDataType, "<set-?>");
            this.depthData = depthDataType;
        }

        public final void setDepthMode(DepthModeType depthModeType) {
            AbstractC6405j.m14278f(depthModeType, "<set-?>");
            this.depthMode = depthModeType;
        }

        public final void setFocalLength(int i11) {
            this.focalLength = i11;
        }

        public final void setImageOrientation(VexFwkOrientation vexFwkOrientation) {
            AbstractC6405j.m14278f(vexFwkOrientation, "<set-?>");
            this.imageOrientation = vexFwkOrientation;
        }

        public String toString() {
            return "DepthMapParam(depthMode=" + this.depthMode + ", depthData=" + this.depthData + ", focalLength=" + this.focalLength + ", imageOrientation=" + this.imageOrientation + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "", "<init>", "()V", "IntResult", "ByteResult", "FloatResult", "Error", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$ByteResult;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$FloatResult;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$IntResult;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$ByteResult;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "depthMap", "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([BLandroid/util/Size;)V", "getDepthMap", "()[B", "getSize", "()Landroid/util/Size;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class ByteResult extends Result {
            private final byte[] depthMap;
            private final Size size;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ByteResult(byte[] depthMap, Size size) {
                super(null);
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                this.depthMap = depthMap;
                this.size = size;
            }

            public static /* synthetic */ ByteResult copy$default(ByteResult byteResult, byte[] bArr, Size size, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    bArr = byteResult.depthMap;
                }
                if ((i11 & 2) != 0) {
                    size = byteResult.size;
                }
                return byteResult.copy(bArr, size);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getDepthMap() {
                return this.depthMap;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Size getSize() {
                return this.size;
            }

            public final ByteResult copy(byte[] depthMap, Size size) {
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                return new ByteResult(depthMap, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ByteResult)) {
                    return false;
                }
                ByteResult byteResult = (ByteResult) other;
                return AbstractC6405j.m14274b(this.depthMap, byteResult.depthMap) && AbstractC6405j.m14274b(this.size, byteResult.size);
            }

            public final byte[] getDepthMap() {
                return this.depthMap;
            }

            public final Size getSize() {
                return this.size;
            }

            public int hashCode() {
                return this.size.hashCode() + (Arrays.hashCode(this.depthMap) * 31);
            }

            public String toString() {
                return "ByteResult(depthMap=" + Arrays.toString(this.depthMap) + ", size=" + this.size + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "returnCode", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;)V", "getReturnCode", "()Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends Result {
            private final VexFwkNodeResultCode returnCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkNodeResultCode returnCode) {
                super(null);
                AbstractC6405j.m14278f(returnCode, "returnCode");
                this.returnCode = returnCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkNodeResultCode vexFwkNodeResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkNodeResultCode = error.returnCode;
                }
                return error.copy(vexFwkNodeResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkNodeResultCode getReturnCode() {
                return this.returnCode;
            }

            public final Error copy(VexFwkNodeResultCode returnCode) {
                AbstractC6405j.m14278f(returnCode, "returnCode");
                return new Error(returnCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.returnCode == ((Error) other).returnCode;
            }

            public final VexFwkNodeResultCode getReturnCode() {
                return this.returnCode;
            }

            public int hashCode() {
                return this.returnCode.hashCode();
            }

            public String toString() {
                return "Error(returnCode=" + this.returnCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$FloatResult;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "depthMap", "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([FLandroid/util/Size;)V", "getDepthMap", "()[F", "getSize", "()Landroid/util/Size;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class FloatResult extends Result {
            private final float[] depthMap;
            private final Size size;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FloatResult(float[] depthMap, Size size) {
                super(null);
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                this.depthMap = depthMap;
                this.size = size;
            }

            public static /* synthetic */ FloatResult copy$default(FloatResult floatResult, float[] fArr, Size size, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    fArr = floatResult.depthMap;
                }
                if ((i11 & 2) != 0) {
                    size = floatResult.size;
                }
                return floatResult.copy(fArr, size);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float[] getDepthMap() {
                return this.depthMap;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Size getSize() {
                return this.size;
            }

            public final FloatResult copy(float[] depthMap, Size size) {
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                return new FloatResult(depthMap, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FloatResult)) {
                    return false;
                }
                FloatResult floatResult = (FloatResult) other;
                return AbstractC6405j.m14274b(this.depthMap, floatResult.depthMap) && AbstractC6405j.m14274b(this.size, floatResult.size);
            }

            public final float[] getDepthMap() {
                return this.depthMap;
            }

            public final Size getSize() {
                return this.size;
            }

            public int hashCode() {
                return this.size.hashCode() + (Arrays.hashCode(this.depthMap) * 31);
            }

            public String toString() {
                return "FloatResult(depthMap=" + Arrays.toString(this.depthMap) + ", size=" + this.size + ")";
            }
        }

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result$IntResult;", "Lcom/samsung/android/vexfwk/sdk/depthmap/VexFwkDepthMapProcessor$Result;", "depthMap", "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([ILandroid/util/Size;)V", "getDepthMap", "()[I", "getSize", "()Landroid/util/Size;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class IntResult extends Result {
            private final int[] depthMap;
            private final Size size;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IntResult(int[] depthMap, Size size) {
                super(null);
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                this.depthMap = depthMap;
                this.size = size;
            }

            public static /* synthetic */ IntResult copy$default(IntResult intResult, int[] iArr, Size size, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    iArr = intResult.depthMap;
                }
                if ((i11 & 2) != 0) {
                    size = intResult.size;
                }
                return intResult.copy(iArr, size);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int[] getDepthMap() {
                return this.depthMap;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Size getSize() {
                return this.size;
            }

            public final IntResult copy(int[] depthMap, Size size) {
                AbstractC6405j.m14278f(depthMap, "depthMap");
                AbstractC6405j.m14278f(size, "size");
                return new IntResult(depthMap, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IntResult)) {
                    return false;
                }
                IntResult intResult = (IntResult) other;
                return AbstractC6405j.m14274b(this.depthMap, intResult.depthMap) && AbstractC6405j.m14274b(this.size, intResult.size);
            }

            public final int[] getDepthMap() {
                return this.depthMap;
            }

            public final Size getSize() {
                return this.size;
            }

            public int hashCode() {
                return this.size.hashCode() + (Arrays.hashCode(this.depthMap) * 31);
            }

            public String toString() {
                return "IntResult(depthMap=" + Arrays.toString(this.depthMap) + ", size=" + this.size + ")";
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DepthDataType.values().length];
            try {
                iArr[DepthDataType.DEPTH_DATA_TYPE_BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DepthDataType.DEPTH_DATA_TYPE_FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkDepthMapProcessor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.DEPTHMAP_PROCESSOR, new C5685a(0));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    private final VexFwkDepthMapParams convertToVexFwkDepthMapParams(DepthMapParam depthParam) {
        return new VexFwkDepthMapParams(depthParam.getDepthMode(), depthParam.getDepthData(), depthParam.getFocalLength(), depthParam.getImageOrientation());
    }

    private final Result getDepthInternal(Bitmap bitmap, DepthMapParam depth, String pipelineName) {
        VexFwkDepthMapParams vexFwkDepthMapParamsConvertToVexFwkDepthMapParams = convertToVexFwkDepthMapParams(depth);
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), new C0261d(24, vexFwkDepthMapParamsConvertToVexFwkDepthMapParams, pipelineName))).build();
        try {
            Object objM22730processRequestIoAF18A = getSession(VexFwkUsecase.DEPTHMAP_PROCESSOR).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
            AutoCloseable autoCloseable = (AutoCloseable) objM22730processRequestIoAF18A;
            try {
                Result resultHandleProcessResult = handleProcessResult((VexFwkSessionTotalResult) autoCloseable, vexFwkDepthMapParamsConvertToVexFwkDepthMapParams);
                AbstractC12489ke.m21999a(autoCloseable, null);
                return resultHandleProcessResult == null ? new Result.Error(VexFwkNodeResultCode.PROCESS_FAIL) : resultHandleProcessResult;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(autoCloseable, th2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDepthInternal$lambda$5(VexFwkDepthMapParams depthParam, String pipelineName, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(depthParam, "$depthParam");
        AbstractC6405j.m14278f(pipelineName, "$pipelineName");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.DEPTHMAP_PARAMS.INSTANCE, depthParam);
        setSettingMetadata.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, pipelineName);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result getDepthMap$lambda$2(VexFwkDepthMapProcessor this$0, Bitmap bitmap, DepthMapParam depth) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(depth, "$depth");
        String str = TAG;
        Log.d(str, "E");
        try {
            Result depthInternal = this$0.getDepthInternal(bitmap, depth, "default");
            if (depthInternal == null) {
                Log.e(str, "Failed to get depth map");
                return new Result.Error(VexFwkNodeResultCode.PROCESS_FAIL);
            }
            Log.d(str, "X");
            return depthInternal;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to get depth map", e2);
            return new Result.Error(VexFwkNodeResultCode.PROCESS_FAIL);
        }
    }

    public static final DepthMapParam getDepthParam() {
        return INSTANCE.getDepthParam();
    }

    public static final List<DepthModeType> getSupportedFeatures() {
        return INSTANCE.getSupportedFeatures();
    }

    private final Result handleProcessResult(VexFwkSessionTotalResult totalResult, VexFwkDepthMapParams depthParam) {
        Object next;
        VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
        if (vexFwkNodeResultCode == null) {
            vexFwkNodeResultCode = VexFwkNodeResultCode.PROCESS_FAIL;
        }
        if (vexFwkNodeResultCode != VexFwkNodeResultCode.OK) {
            Log.e(TAG, "Failed to get depth map, result code: " + vexFwkNodeResultCode);
            return null;
        }
        List<VexFwkSessionPartialResult> partialResults = totalResult.getPartialResults();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = partialResults.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((VexFwkBuffer) next).getStreamId() != 1);
        VexFwkBuffer vexFwkBuffer = (VexFwkBuffer) next;
        if (vexFwkBuffer == null) {
            Log.e(TAG, "Output buffer for depth map not found");
            return null;
        }
        HardwareBuffer hardwareBuffer = vexFwkBuffer.getHardwareBuffer();
        try {
            Size size = new Size(hardwareBuffer.getWidth(), hardwareBuffer.getHeight());
            int i11 = WhenMappings.$EnumSwitchMapping$0[depthParam.getDepthData().ordinal()];
            if (i11 == 1) {
                return new Result.IntResult(VexFwkHardwareBufferNative.INSTANCE.convertToArgbIntArray(hardwareBuffer), new Size(hardwareBuffer.getWidth(), hardwareBuffer.getHeight()));
            }
            if (i11 == 2) {
                return new Result.FloatResult(VexFwkHardwareBufferNative.INSTANCE.convertToFloatArray(hardwareBuffer), size);
            }
            Log.w(TAG, "Unsupported depth data type: " + depthParam.getDepthData() + ", returning null.");
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Error converting hardware buffer to desired type", e2);
            return null;
        }
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$8() {
        boolean zIsAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.DEPTHMAP_PROCESSOR);
        Log.d(TAG, "isAvailable result: " + zIsAvailable);
        return zIsAvailable;
    }

    public final VexFwkDepthMapProcessor configure() {
        return (VexFwkDepthMapProcessor) configureWith(this, new C5685a(1));
    }

    public final CompletableFuture<Result> getDepthMap(Bitmap bitmap, DepthMapParam depth) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(depth, "depth");
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3225a(this, bitmap, depth, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
