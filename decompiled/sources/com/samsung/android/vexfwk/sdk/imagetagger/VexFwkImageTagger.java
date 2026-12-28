package com.samsung.android.vexfwk.sdk.imagetagger;

import android.graphics.Bitmap;
import android.util.Log;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerResult;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetagger/VexFwkImageTagger;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "detectImageTagsImpl", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerResult;", "T", "buffer", "angularRotation", "", "(Ljava/lang/Object;I)Ljava/util/concurrent/CompletableFuture;", "detectImageTags", "image", "Landroid/graphics/Bitmap;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageTagger extends VexFwkSdkBase {
    private static final int STREAM_ID_IMAGE = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageTagger";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_TAGGER);

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetagger/VexFwkImageTagger$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageTagger.isAvailable;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkImageTagger configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_TAGGER, new C3248c(0));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, VexFwkStreamType.BUFFER, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    private final <T> CompletableFuture<VexFwkImageTaggerResult> detectImageTagsImpl(final T buffer, final int angularRotation) {
        CompletableFuture<VexFwkImageTaggerResult> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.samsung.android.vexfwk.sdk.imagetagger.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return VexFwkImageTagger.detectImageTagsImpl$lambda$10(buffer, angularRotation, this);
            }
        });
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public static /* synthetic */ CompletableFuture detectImageTagsImpl$default(VexFwkImageTagger vexFwkImageTagger, Object obj, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return vexFwkImageTagger.detectImageTagsImpl(obj, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageTaggerResult detectImageTagsImpl$lambda$10(Object obj, int i11, VexFwkImageTagger this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "detectImageTagsImpl E");
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), new C3247b(i11, 0))).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_TAGGER).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                AbstractC10177l0.m19457w("Failed to process request : ", str, thM14262a);
                throw thM14262a;
            }
            VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
            try {
                if (((VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE)) != VexFwkNodeResultCode.OK) {
                    throw new IllegalStateException("Failed to get Image Tagger result");
                }
                VexFwkImageTaggerResult vexFwkImageTaggerResult = (VexFwkImageTaggerResult) vexFwkSessionTotalResult.getResultMetadata().getOrElse(VexFwkMetadataKey.IMAGE_TAGGER_RESULT.INSTANCE, new C3250e(1));
                AbstractC12489ke.m21999a(vexFwkSessionTotalResult, null);
                Log.d(str, "detectImageTagsImpl X");
                return vexFwkImageTaggerResult;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit detectImageTagsImpl$lambda$10$lambda$2(int i11, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.ROTATION_DEGREE.INSTANCE, Integer.valueOf(i11));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: detectImageTagsImpl$lambda$10$lambda$7$lambda$6$lambda$5$lambda$4 */
    public static final VexFwkImageTaggerResult m9879xb25478a7() {
        return new VexFwkImageTaggerResult(new ArrayList());
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final VexFwkImageTagger configure() {
        return (VexFwkImageTagger) configureWith(this, new C3248c(1));
    }

    public final CompletableFuture<VexFwkImageTaggerResult> detectImageTags(Bitmap image) {
        AbstractC6405j.m14278f(image, "image");
        return detectImageTagsImpl$default(this, image, 0, 2, null);
    }
}
