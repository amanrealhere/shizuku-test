package com.samsung.android.vexfwk.sdk.imageeffect;

import android.graphics.Bitmap;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.imageeffect.ImageEffectType;
import com.samsung.android.vexfwk.imageeffect.VexFwkImageEffectCapabilities;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkImageEffectParams;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import im.C5685a;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p112e5.C4193a;
import p195hi.C5422b;
import p290lm.C6748a;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001a\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u0002H\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u0014J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\nJ,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\nJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\r¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "convertToImageEffectParams", "Lcom/samsung/android/vexfwk/param/VexFwkImageEffectParams;", "imageEffect", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;", "applyNegativeSegMask", "", "applyEffectImpl", "Ljava/util/concurrent/CompletableFuture;", "Landroid/graphics/Bitmap;", "T", "effect", "buffer", "inputMask", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$SegMask;", "isNegativeMask", "(Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;Ljava/lang/Object;Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$SegMask;Z)Ljava/util/concurrent/CompletableFuture;", "applyEffect", "image", "Landroid/media/Image;", "isApplyBG", "bitmap", "ImageEffect", "SegMask", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageEffectProcessor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_INPUT_MASK = 1;
    private static final int STREAM_ID_OUTPUT_IMAGE = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageEffectProcessor";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_EFFECT);

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\u000f¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_INPUT_MASK", "STREAM_ID_OUTPUT_IMAGE", "isAvailable", "", "isAvailable$annotations", "()Z", "getSupportedFilters", "Lcom/samsung/android/vexfwk/imageeffect/VexFwkImageEffectCapabilities;", "getEffect", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;", "effectType", "Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "getEffectImpl", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ImageEffectType.values().length];
                try {
                    iArr[ImageEffectType.EFFECT_TYPE_GRAYSCALE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ImageEffectType.EFFECT_TYPE_BLUR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ImageEffect getEffectImpl(ImageEffectType effectType) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[effectType.ordinal()];
            if (i11 == 1) {
                return new ImageEffect.GrayScale(ImageEffectType.EFFECT_TYPE_GRAYSCALE, 100, 0, 0);
            }
            if (i11 == 2) {
                return new ImageEffect.Blur(ImageEffectType.EFFECT_TYPE_BLUR, 25.0f);
            }
            throw new C0436e0(7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkImageEffectCapabilities getSupportedFilters$lambda$1$lambda$0() {
            return new VexFwkImageEffectCapabilities(new int[0]);
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final ImageEffect getEffect(ImageEffectType effectType) {
            AbstractC6405j.m14278f(effectType, "effectType");
            return getEffectImpl(effectType);
        }

        public final VexFwkImageEffectCapabilities getSupportedFilters() {
            VexFwkImageEffectCapabilities vexFwkImageEffectCapabilities = (VexFwkImageEffectCapabilities) VexFwkProvider.fetchProperties(VexFwkUsecase.IMAGE_EFFECT).getOrElse(VexFwkMetadataKey.PROPERTY_IMAGE_EFFECT_CAPABILITIES.INSTANCE, new C4193a(26));
            AbstractC0073a.m145A("capabilities : ", AbstractC7332o.m15727O(vexFwkImageEffectCapabilities, null, null, null, null, 63), VexFwkImageEffectProcessor.TAG);
            return vexFwkImageEffectCapabilities;
        }

        public final boolean isAvailable() {
            return VexFwkImageEffectProcessor.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;", "", "<init>", "()V", "Blur", "GrayScale", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect$Blur;", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect$GrayScale;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class ImageEffect {

        @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect$Blur;", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;", "effectType", "Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "radius", "", "<init>", "(Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;F)V", "getEffectType", "()Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "getRadius", "()F", "setRadius", "(F)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Blur extends ImageEffect {
            private final ImageEffectType effectType;
            private float radius;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Blur(ImageEffectType effectType, float f11) {
                super(null);
                AbstractC6405j.m14278f(effectType, "effectType");
                this.effectType = effectType;
                this.radius = f11;
            }

            public static /* synthetic */ Blur copy$default(Blur blur, ImageEffectType imageEffectType, float f11, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    imageEffectType = blur.effectType;
                }
                if ((i11 & 2) != 0) {
                    f11 = blur.radius;
                }
                return blur.copy(imageEffectType, f11);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ImageEffectType getEffectType() {
                return this.effectType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final float getRadius() {
                return this.radius;
            }

            public final Blur copy(ImageEffectType effectType, float radius) {
                AbstractC6405j.m14278f(effectType, "effectType");
                return new Blur(effectType, radius);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Blur)) {
                    return false;
                }
                Blur blur = (Blur) other;
                return this.effectType == blur.effectType && Float.compare(this.radius, blur.radius) == 0;
            }

            public final ImageEffectType getEffectType() {
                return this.effectType;
            }

            public final float getRadius() {
                return this.radius;
            }

            public int hashCode() {
                return Float.hashCode(this.radius) + (this.effectType.hashCode() * 31);
            }

            public final void setRadius(float f11) {
                this.radius = f11;
            }

            public String toString() {
                return "Blur(effectType=" + this.effectType + ", radius=" + this.radius + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect$GrayScale;", "Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$ImageEffect;", "effectType", "Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "intensity", "", "contrast", "grain", "<init>", "(Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;III)V", "getEffectType", "()Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "getIntensity", "()I", "setIntensity", "(I)V", "getContrast", "setContrast", "getGrain", "setGrain", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class GrayScale extends ImageEffect {
            private int contrast;
            private final ImageEffectType effectType;
            private int grain;
            private int intensity;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GrayScale(ImageEffectType effectType, int i11, int i12, int i13) {
                super(null);
                AbstractC6405j.m14278f(effectType, "effectType");
                this.effectType = effectType;
                this.intensity = i11;
                this.contrast = i12;
                this.grain = i13;
            }

            public static /* synthetic */ GrayScale copy$default(GrayScale grayScale, ImageEffectType imageEffectType, int i11, int i12, int i13, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    imageEffectType = grayScale.effectType;
                }
                if ((i14 & 2) != 0) {
                    i11 = grayScale.intensity;
                }
                if ((i14 & 4) != 0) {
                    i12 = grayScale.contrast;
                }
                if ((i14 & 8) != 0) {
                    i13 = grayScale.grain;
                }
                return grayScale.copy(imageEffectType, i11, i12, i13);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ImageEffectType getEffectType() {
                return this.effectType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getIntensity() {
                return this.intensity;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getContrast() {
                return this.contrast;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getGrain() {
                return this.grain;
            }

            public final GrayScale copy(ImageEffectType effectType, int intensity, int contrast, int grain) {
                AbstractC6405j.m14278f(effectType, "effectType");
                return new GrayScale(effectType, intensity, contrast, grain);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GrayScale)) {
                    return false;
                }
                GrayScale grayScale = (GrayScale) other;
                return this.effectType == grayScale.effectType && this.intensity == grayScale.intensity && this.contrast == grayScale.contrast && this.grain == grayScale.grain;
            }

            public final int getContrast() {
                return this.contrast;
            }

            public final ImageEffectType getEffectType() {
                return this.effectType;
            }

            public final int getGrain() {
                return this.grain;
            }

            public final int getIntensity() {
                return this.intensity;
            }

            public int hashCode() {
                return Integer.hashCode(this.grain) + AbstractC2834b.m8485b(this.contrast, AbstractC2834b.m8485b(this.intensity, this.effectType.hashCode() * 31, 31), 31);
            }

            public final void setContrast(int i11) {
                this.contrast = i11;
            }

            public final void setGrain(int i11) {
                this.grain = i11;
            }

            public final void setIntensity(int i11) {
                this.intensity = i11;
            }

            public String toString() {
                return "GrayScale(effectType=" + this.effectType + ", intensity=" + this.intensity + ", contrast=" + this.contrast + ", grain=" + this.grain + ")";
            }
        }

        public /* synthetic */ ImageEffect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ImageEffect() {
        }
    }

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imageeffect/VexFwkImageEffectProcessor$SegMask;", "", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", CaptureRoutineContract.Tool.PARAM_SIZE, "Landroid/util/Size;", "<init>", "([ILandroid/util/Size;)V", "getMask", "()[I", "setMask", "([I)V", "getSize", "()Landroid/util/Size;", "setSize", "(Landroid/util/Size;)V", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SegMask {
        private int[] mask;
        private Size size;

        public SegMask(int[] mask, Size size) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            this.mask = mask;
            this.size = size;
        }

        public static /* synthetic */ SegMask copy$default(SegMask segMask, int[] iArr, Size size, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iArr = segMask.mask;
            }
            if ((i11 & 2) != 0) {
                size = segMask.size;
            }
            return segMask.copy(iArr, size);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int[] getMask() {
            return this.mask;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Size getSize() {
            return this.size;
        }

        public final SegMask copy(int[] mask, Size size) {
            AbstractC6405j.m14278f(mask, "mask");
            AbstractC6405j.m14278f(size, "size");
            return new SegMask(mask, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!SegMask.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.samsung.android.vexfwk.sdk.imageeffect.VexFwkImageEffectProcessor.SegMask");
            SegMask segMask = (SegMask) other;
            return Arrays.equals(this.mask, segMask.mask) && AbstractC6405j.m14274b(this.size, segMask.size);
        }

        public final int[] getMask() {
            return this.mask;
        }

        public final Size getSize() {
            return this.size;
        }

        public int hashCode() {
            return this.size.hashCode() + (Arrays.hashCode(this.mask) * 31);
        }

        public final void setMask(int[] iArr) {
            AbstractC6405j.m14278f(iArr, "<set-?>");
            this.mask = iArr;
        }

        public final void setSize(Size size) {
            AbstractC6405j.m14278f(size, "<set-?>");
            this.size = size;
        }

        public String toString() {
            return "SegMask(mask=" + Arrays.toString(this.mask) + ", size=" + this.size + ")";
        }
    }

    private final <T> CompletableFuture<Bitmap> applyEffectImpl(ImageEffect effect, T buffer, SegMask inputMask, boolean isNegativeMask) {
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C6748a(buffer, inputMask, this, effect, isNegativeMask));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap applyEffectImpl$lambda$9(Object obj, SegMask segMask, VexFwkImageEffectProcessor this$0, ImageEffect effect, boolean z9) throws Throwable {
        Size size;
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(effect, "$effect");
        String str = TAG;
        Log.i(str, "imageEffectImpl E");
        if (obj instanceof Image) {
            Image image = (Image) obj;
            size = new Size(image.getWidth(), image.getHeight());
        } else {
            if (!(obj instanceof Bitmap)) {
                throw new IllegalArgumentException("Unsupported image type");
            }
            Bitmap bitmap = (Bitmap) obj;
            size = new Size(bitmap.getWidth(), bitmap.getHeight());
        }
        VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(size.getWidth(), size.getHeight(), 1, null);
        VexFwkBitmapHardware vexFwkBitmapHardware2 = segMask != null ? new VexFwkBitmapHardware(segMask.getSize().getWidth(), segMask.getSize().getHeight(), 1, segMask.getMask()) : new VexFwkBitmapHardware(1, 1, 1, null);
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, obj), 1, vexFwkBitmapHardware2.getBitmap()), new C5422b(9, this$0.convertToImageEffectParams(effect, z9))), 2, vexFwkBitmapHardware.getBitmap())).build();
        try {
            Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.IMAGE_EFFECT).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
            if (thM14262a != null) {
                Log.e(str, "Failed to process request : " + thM14262a);
                vexFwkBitmapHardware2.close();
                vexFwkBitmapHardware.close();
                throw thM14262a;
            }
            Log.d(str, "ImageEffectImpl success");
            ((VexFwkSessionTotalResult) objM22730processRequestIoAF18A).close();
            vexFwkBitmapHardware2.close();
            try {
                Bitmap bitmapCropped = vexFwkBitmapHardware.toBitmapCropped(0, 0, vexFwkBitmapHardware.getWidth(), vexFwkBitmapHardware.getHeight(), Bitmap.Config.ARGB_8888);
                AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
                Log.i(str, "imageEffectImpl X");
                return bitmapCropped;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkBitmapHardware, th2);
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
    public static final Unit applyEffectImpl$lambda$9$lambda$3(VexFwkImageEffectParams imageEffectParams, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(imageEffectParams, "$imageEffectParams");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.IMAGE_EFFECT_PARAMS.INSTANCE, imageEffectParams);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkImageEffectProcessor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.IMAGE_EFFECT, new C5685a(22));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 1, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 2, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    private final VexFwkImageEffectParams convertToImageEffectParams(ImageEffect imageEffect, boolean applyNegativeSegMask) {
        if (imageEffect instanceof ImageEffect.GrayScale) {
            ImageEffect.GrayScale grayScale = (ImageEffect.GrayScale) imageEffect;
            return new VexFwkImageEffectParams(ImageEffectType.EFFECT_TYPE_GRAYSCALE, grayScale.getIntensity(), 0, 0, grayScale.getContrast(), grayScale.getGrain(), 0.0f, applyNegativeSegMask);
        }
        if (imageEffect instanceof ImageEffect.Blur) {
            return new VexFwkImageEffectParams(ImageEffectType.EFFECT_TYPE_BLUR, 0, 0, 0, 0, 0, ((ImageEffect.Blur) imageEffect).getRadius(), applyNegativeSegMask);
        }
        throw new C0436e0(7);
    }

    public static final VexFwkImageEffectCapabilities getSupportedFilters() {
        return INSTANCE.getSupportedFilters();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final CompletableFuture<Bitmap> applyEffect(ImageEffect effect, Image image, SegMask inputMask, boolean isApplyBG) {
        AbstractC6405j.m14278f(effect, "effect");
        AbstractC6405j.m14278f(image, "image");
        AbstractC6405j.m14278f(inputMask, "inputMask");
        return applyEffectImpl(effect, image, inputMask, isApplyBG);
    }

    public final VexFwkImageEffectProcessor configure() {
        return (VexFwkImageEffectProcessor) configureWith(this, new C5685a(21));
    }

    public final CompletableFuture<Bitmap> applyEffect(ImageEffect effect, Bitmap bitmap, SegMask inputMask, boolean isApplyBG) {
        AbstractC6405j.m14278f(effect, "effect");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(inputMask, "inputMask");
        return applyEffectImpl(effect, bitmap, inputMask, isApplyBG);
    }

    public final CompletableFuture<Bitmap> applyEffect(ImageEffect effect, Image image) {
        AbstractC6405j.m14278f(effect, "effect");
        AbstractC6405j.m14278f(image, "image");
        return applyEffectImpl(effect, image, null, false);
    }

    public final CompletableFuture<Bitmap> applyEffect(ImageEffect effect, Bitmap bitmap) {
        AbstractC6405j.m14278f(effect, "effect");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return applyEffectImpl(effect, bitmap, null, false);
    }
}
