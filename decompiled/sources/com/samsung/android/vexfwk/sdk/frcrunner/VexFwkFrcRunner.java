package com.samsung.android.vexfwk.sdk.frcrunner;

import android.util.Size;
import android.view.Surface;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkFrcStatus;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkStream;
import com.samsung.android.vexfwk.sdk.frcrunner.VexFwkFrcRunner;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.Arrays;
import km.C6372a;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import p112e5.C4193a;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0013R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/frcrunner/VexFwkFrcRunner;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "sessionCallback", "com/samsung/android/vexfwk/sdk/frcrunner/VexFwkFrcRunner$sessionCallback$1", "Lcom/samsung/android/vexfwk/sdk/frcrunner/VexFwkFrcRunner$sessionCallback$1;", "inputSurface", "Landroid/view/Surface;", "getInputSurface", "()Landroid/view/Surface;", "configure", "format", "", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "outputSurface", "rotationDegree", "inputFrameRate", "", "run", "", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "Lcom/samsung/android/vexfwk/param/VexFwkFrcStatus;", "upsampleFactor", "outputFrameRate", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkFrcRunner extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_SURFACE = 0;
    private static final int STREAM_ID_OUTPUT_SURFACE = 1;
    private final VexFwkFrcRunner$sessionCallback$1 sessionCallback = new IVexFwkSessionCallback() { // from class: com.samsung.android.vexfwk.sdk.frcrunner.VexFwkFrcRunner$sessionCallback$1
        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestCompleted(VexFwkSessionTotalResult totalResult) {
            AbstractC6405j.m14278f(totalResult, "totalResult");
            IVexFwkSessionCallback.DefaultImpls.onRequestCompleted(this, totalResult);
        }

        @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
        public void onRequestProgressed(VexFwkSessionPartialResult partialResult) {
            AbstractC6405j.m14278f(partialResult, "partialResult");
            IVexFwkSessionCallback.DefaultImpls.onRequestProgressed(this, partialResult);
        }
    };

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkFrcRunner";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C4291c(17));
    private static final Lazy availableUpsampleFactors$delegate = AbstractC11248pe.m20529b(new C4291c(18));

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000eR!\u0010\u0011\u001a\u00020\u00128FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/frcrunner/VexFwkFrcRunner$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_SURFACE", "", "STREAM_ID_OUTPUT_SURFACE", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "availableUpsampleFactors", "", "getAvailableUpsampleFactors$annotations", "getAvailableUpsampleFactors", "()[I", "availableUpsampleFactors$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getAvailableUpsampleFactors$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final int[] getAvailableUpsampleFactors() {
            return (int[]) VexFwkFrcRunner.availableUpsampleFactors$delegate.getValue();
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkFrcRunner.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] availableUpsampleFactors_delegate$lambda$10() {
        return (int[]) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.FRAME_RATE_CONVERSION, VexFwkMetadataKey.PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS.INSTANCE, new C4193a(18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] availableUpsampleFactors_delegate$lambda$10$lambda$9() {
        return new int[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3(int i11, int i12, Surface surface, int i13, int i14, float f11, VexFwkFrcRunner configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.FRAME_RATE_CONVERSION, new C6372a(i11, i12, surface, i13, i14, f11, 1));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3$lambda$2(final int i11, final int i12, Surface surface, final int i13, final int i14, final float f11, VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.SURFACE;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, i11, i12, 35, null, 64, null);
        createSession.addOutputStream(1, vexFwkStreamType, vexFwkStreamUsage, i11, i12, 35, surface);
        createSession.setConfigMetadata(new Function1() { // from class: km.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VexFwkFrcRunner.configure$lambda$3$lambda$2$lambda$1(i13, i11, i12, i14, f11, (VexFwkMetadataNative) obj);
            }
        });
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$3$lambda$2$lambda$1(int i11, int i12, int i13, int i14, float f11, VexFwkMetadataNative setConfigMetadata) {
        AbstractC6405j.m14278f(setConfigMetadata, "$this$setConfigMetadata");
        setConfigMetadata.set(VexFwkMetadataKey.IMAGE_FORMAT.INSTANCE, Integer.valueOf(i11));
        setConfigMetadata.set(VexFwkMetadataKey.IMAGE_SIZE.INSTANCE, new Size(i12, i13));
        setConfigMetadata.set(VexFwkMetadataKey.ROTATION_DEGREE.INSTANCE, Integer.valueOf(i14));
        setConfigMetadata.set(VexFwkMetadataKey.FRAME_RATE.INSTANCE, Float.valueOf(f11));
        return Unit.f28134a;
    }

    public static final int[] getAvailableUpsampleFactors() {
        return INSTANCE.getAvailableUpsampleFactors();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$8() {
        return VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.FRAME_RATE_CONVERSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$5(VexFwkFrcStatus status, int i11, float f11, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(status, "$status");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.FRC_STATUS.INSTANCE, status);
        setSettingMetadata.set(VexFwkMetadataKey.UPSAMPLE_FACTOR.INSTANCE, Integer.valueOf(i11));
        setSettingMetadata.set(VexFwkMetadataKey.FRAME_RATE.INSTANCE, Float.valueOf(f11));
        return Unit.f28134a;
    }

    public final VexFwkFrcRunner configure(int format, int width, int height, Surface outputSurface, int rotationDegree, float inputFrameRate) {
        return (VexFwkFrcRunner) configureWith(this, new C6372a(width, height, outputSurface, format, rotationDegree, inputFrameRate, 0));
    }

    public final Surface getInputSurface() {
        for (Object obj : getSession(VexFwkUsecase.FRAME_RATE_CONVERSION).getStreams()) {
            if (((VexFwkStream) obj).getId() == 0) {
                AbstractC6405j.m14275c(obj);
                Surface surface = ((VexFwkStream) obj).getSurface();
                AbstractC6405j.m14275c(surface);
                return surface;
            }
        }
        obj = null;
        AbstractC6405j.m14275c(obj);
        Surface surface2 = ((VexFwkStream) obj).getSurface();
        AbstractC6405j.m14275c(surface2);
        return surface2;
    }

    public final void run(final VexFwkFrcStatus status, final int upsampleFactor, final float outputFrameRate) {
        AbstractC6405j.m14278f(status, "status");
        Companion companion = INSTANCE;
        if (!AbstractC7329l.m15688e(upsampleFactor, companion.getAvailableUpsampleFactors())) {
            String string = Arrays.toString(companion.getAvailableUpsampleFactors());
            AbstractC6405j.m14277e(string, "toString(...)");
            throw new IllegalStateException(("Unsupported upsample factor: " + upsampleFactor + ". Available factors are " + string).toString());
        }
        VexFwkSessionRequest.Async asyncBuild = ((VexFwkSessionRequest.Async.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Async.Builder(), 0), 1), new Function1() { // from class: km.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VexFwkFrcRunner.run$lambda$5(status, upsampleFactor, outputFrameRate, (VexFwkMetadataNative) obj);
            }
        })).setCallback(this.sessionCallback).build();
        try {
            getSession(VexFwkUsecase.FRAME_RATE_CONVERSION).processRequest(asyncBuild);
            AbstractC12489ke.m21999a(asyncBuild, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(asyncBuild, th2);
                throw th3;
            }
        }
    }
}
