package com.samsung.android.vexfwk.sdk.docscan;

import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentDetectionType;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkResultCode;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7333p;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001b\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\bH\u0002J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0017\u001a\u0002H\u0016H\u0002¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\bJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0012\u001a\u00020\tJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0012\u001a\u00020\u001aR&\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "requestMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlin/Pair;", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$Callback;", "Landroid/media/Image;", "sessionCallback", "com/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$sessionCallback$1", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$sessionCallback$1;", "opType", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "configure", "", "detectDocumentImpl", "image", "callback", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$DetectResult;", "T", "buffer", "(Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;", "detectDocument", "Landroid/graphics/Bitmap;", "Companion", "DetectResult", "Callback", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocDetector extends VexFwkSdkBase {
    private static final int STREAM_ID_IMAGE = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDocDetector";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C3230a(0));
    private static final Lazy supportedOperationTypes$delegate = AbstractC11248pe.m20529b(new C3230a(1));
    private final ConcurrentHashMap<Integer, Pair> requestMap = new ConcurrentHashMap<>();
    private final VexFwkDocDetector$sessionCallback$1 sessionCallback = new IVexFwkSessionCallback() { // from class: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocDetector$sessionCallback$1
        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestCompleted(VexFwkSessionTotalResult totalResult) {
            Object objM20541a;
            AbstractC6405j.m14278f(totalResult, "totalResult");
            IVexFwkSessionCallback.DefaultImpls.onRequestCompleted(this, totalResult);
            Pair pair = (Pair) this.this$0.requestMap.remove(Integer.valueOf(totalResult.getRequestNumber()));
            if (pair != null) {
                try {
                    objM20541a = VexFwkDocDetector.INSTANCE.createDetectResult(totalResult.getResultMetadata());
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (!(objM20541a instanceof C6864m)) {
                    ((VexFwkDocDetector.Callback) pair.f28131a).onDetected((Image) pair.f28132b, (VexFwkDocDetector.DetectResult) objM20541a);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    Log.w(VexFwkDocDetector.TAG, "onRequestCompleted : createDetectResult failed, " + thM14262a);
                }
            }
        }

        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestProgressed(VexFwkSessionPartialResult vexFwkSessionPartialResult) {
            IVexFwkSessionCallback.DefaultImpls.onRequestProgressed(this, vexFwkSessionPartialResult);
        }
    };
    private VexFwkDocumentDetectionType opType = VexFwkDocumentDetectionType.CAMERA_PREVIEW;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0002\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$Callback;", "", "onDetected", "", "image", "Landroid/media/Image;", "result", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$DetectResult;", "(Landroid/media/Image;Ljava/lang/Object;)V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface Callback {
        void onDetected(Image image, Object result);
    }

    @Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\n\u001a\u00020\u000b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\rR'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "supportedOperationTypes", "", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "getSupportedOperationTypes$annotations", "getSupportedOperationTypes", "()Ljava/util/List;", "supportedOperationTypes$delegate", "createDetectResult", "Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$DetectResult;", "metadata", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final DetectResult createDetectResult(VexFwkMetadataNative metadata) {
            if (metadata == null) {
                return new DetectResult(null, 0, 3, 0 == true ? 1 : 0);
            }
            VexFwkDocumentCorners vexFwkDocumentCorners = (VexFwkDocumentCorners) metadata.get(VexFwkMetadataKey.DOCUMENT_RECT.INSTANCE);
            Integer num = (Integer) metadata.get(VexFwkMetadataKey.DOCUMENT_SCAN_STABILITY.INSTANCE);
            return new DetectResult(vexFwkDocumentCorners, num != null ? num.intValue() : -1);
        }

        public static /* synthetic */ void getSupportedOperationTypes$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<VexFwkDocumentDetectionType> getSupportedOperationTypes() {
            return (List) VexFwkDocDetector.supportedOperationTypes$delegate.getValue();
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkDocDetector.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocDetector$DetectResult;", "", "corners", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "stability", "", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;I)V", "getCorners", "()Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "setCorners", "(Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;)V", "getStability", "()I", "setStability", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DetectResult {
        private VexFwkDocumentCorners corners;
        private int stability;

        /* JADX WARN: Multi-variable type inference failed */
        public DetectResult() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ DetectResult copy$default(DetectResult detectResult, VexFwkDocumentCorners vexFwkDocumentCorners, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                vexFwkDocumentCorners = detectResult.corners;
            }
            if ((i12 & 2) != 0) {
                i11 = detectResult.stability;
            }
            return detectResult.copy(vexFwkDocumentCorners, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VexFwkDocumentCorners getCorners() {
            return this.corners;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getStability() {
            return this.stability;
        }

        public final DetectResult copy(VexFwkDocumentCorners corners, int stability) {
            return new DetectResult(corners, stability);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetectResult)) {
                return false;
            }
            DetectResult detectResult = (DetectResult) other;
            return AbstractC6405j.m14274b(this.corners, detectResult.corners) && this.stability == detectResult.stability;
        }

        public final VexFwkDocumentCorners getCorners() {
            return this.corners;
        }

        public final int getStability() {
            return this.stability;
        }

        public int hashCode() {
            VexFwkDocumentCorners vexFwkDocumentCorners = this.corners;
            return Integer.hashCode(this.stability) + ((vexFwkDocumentCorners == null ? 0 : vexFwkDocumentCorners.hashCode()) * 31);
        }

        public final void setCorners(VexFwkDocumentCorners vexFwkDocumentCorners) {
            this.corners = vexFwkDocumentCorners;
        }

        public final void setStability(int i11) {
            this.stability = i11;
        }

        public String toString() {
            return "DetectResult(corners=" + this.corners + ", stability=" + this.stability + ")";
        }

        public DetectResult(VexFwkDocumentCorners vexFwkDocumentCorners, int i11) {
            this.corners = vexFwkDocumentCorners;
            this.stability = i11;
        }

        public /* synthetic */ DetectResult(VexFwkDocumentCorners vexFwkDocumentCorners, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? null : vexFwkDocumentCorners, (i12 & 2) != 0 ? -1 : i11);
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkResultCode.values().length];
            try {
                iArr[VexFwkResultCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3(VexFwkDocumentDetectionType opType, VexFwkDocDetector configureWith) {
        AbstractC6405j.m14278f(opType, "$opType");
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.DOCUMENT_DETECTION, new C3232c(1, opType));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3$lambda$2(VexFwkDocumentDetectionType opType, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(opType, "$opType");
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        createSession.setConfigMetadata(new C3232c(0, opType));
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3$lambda$2$lambda$1(VexFwkDocumentDetectionType opType, VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(opType, "$opType");
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.SESSION_DOCUMENT_DETECTION_TYPE.INSTANCE, opType);
        return Unit.f28134a;
    }

    private static final DetectResult createDetectResult(VexFwkMetadataNative vexFwkMetadataNative) {
        return INSTANCE.createDetectResult(vexFwkMetadataNative);
    }

    private final void detectDocumentImpl(Image image, Callback callback) {
        String str = TAG;
        Log.d(str, "detectDocumentImpl E");
        VexFwkSessionRequest.Async asyncBuild = ((VexFwkSessionRequest.Async.Builder) VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Async.Builder(), 0, image)).setCallback(this.sessionCallback).build();
        try {
            if (WhenMappings.$EnumSwitchMapping$0[getSession(VexFwkUsecase.DOCUMENT_DETECTION).processRequest(asyncBuild).ordinal()] == 1) {
                this.requestMap.put(Integer.valueOf(asyncBuild.getRequestFrameNumber()), new Pair(callback, image));
            } else {
                callback.onDetected(image, AbstractC11267qe.m20541a(new RuntimeException("Failed to process request")));
            }
            AbstractC12489ke.m21999a(asyncBuild, null);
            Log.d(str, "detectDocumentImpl X");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(asyncBuild, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetectResult detectDocumentImpl$lambda$11(Object obj, VexFwkDocDetector this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "detectDocumentImpl E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj)).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.DOCUMENT_DETECTION).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                DetectResult detectResultCreateDetectResult = INSTANCE.createDetectResult(vexFwkSessionTotalResult.getResultMetadata());
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.d(str, "detectDocumentImpl X");
                return detectResultCreateDetectResult;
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

    public static final List<VexFwkDocumentDetectionType> getSupportedOperationTypes() {
        return INSTANCE.getSupportedOperationTypes();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$12() {
        return VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.DOCUMENT_DETECTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedOperationTypes_delegate$lambda$14() {
        return (List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.DOCUMENT_DETECTION, VexFwkMetadataKey.PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES.INSTANCE, new C3236g(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedOperationTypes_delegate$lambda$14$lambda$13() {
        return INSTANCE.isAvailable() ? AbstractC7333p.m15779i(VexFwkDocumentDetectionType.CAMERA_PREVIEW) : C7339v.f30921a;
    }

    public final void configure(VexFwkDocumentDetectionType opType) {
        AbstractC6405j.m14278f(opType, "opType");
        Companion companion = INSTANCE;
        if (companion.getSupportedOperationTypes().contains(opType)) {
            this.opType = opType;
            configureWith(this, new C3232c(2, opType));
            return;
        }
        throw new IllegalStateException(("Unsupported operation type " + opType + ", supported types are " + companion.getSupportedOperationTypes()).toString());
    }

    public final void detectDocument(Image image, Callback callback) {
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(callback, "callback");
        if (this.opType != VexFwkDocumentDetectionType.CAMERA_PREVIEW) {
            callback.onDetected(image, AbstractC11267qe.m20541a(new IllegalStateException("Invalid operation type is set in configure")));
        } else {
            detectDocumentImpl(image, callback);
        }
    }

    public final void configure() {
        configure(VexFwkDocumentDetectionType.CAMERA_PREVIEW);
    }

    public final CompletableFuture<DetectResult> detectDocument(Image image) {
        AbstractC6405j.m14278f(image, "image");
        if (this.opType == VexFwkDocumentDetectionType.CAMERA_PREVIEW) {
            return detectDocumentImpl(image);
        }
        throw new IllegalStateException("Invalid operation type is set in configure");
    }

    public final CompletableFuture<DetectResult> detectDocument(Bitmap image) {
        AbstractC6405j.m14278f(image, "image");
        if (this.opType == VexFwkDocumentDetectionType.STILL_CAPTURE) {
            return detectDocumentImpl(image);
        }
        throw new IllegalStateException("Invalid operation type is set in configure");
    }

    private final <T> CompletableFuture<DetectResult> detectDocumentImpl(T buffer) {
        CompletableFuture<DetectResult> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3231b(0, buffer, this));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
