package com.samsung.android.vexfwk.sdk.bokeheffect;

import ai.C0261d;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.Log;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.vexfwk.Bokeheffect.BokehEffectType;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectFeature;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParamsV1;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkOrientation;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkBuffer;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import hm.C5428a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7337t;
import p099dq.C4010a;
import p112e5.C4193a;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J.\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "convertToBokehEffectParams", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParamsV1;", "bokehEffect", "Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect;", "applyEffect", "Ljava/util/concurrent/CompletableFuture;", "Landroid/graphics/Bitmap;", "bitmap", "effect", "applyEffectWithSegMapOutput", "Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$Result;", "handleProcessResult", "Lkotlin/Pair;", "", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "applyBokehEffectInternal", "pipelineName", "", "Companion", "BokehEffect", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkPortraitBokehEffect extends VexFwkSdkBase {
    private static final String MIN_AVAILABLE_VERSION = "1";
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_IMAGE = 1;
    private static final int STREAM_ID_OUTPUT_SEGMENTATION_MAP = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkPortraitBokehEffect";
    private static final Lazy bokehEffectVersion$delegate = AbstractC11248pe.m20529b(new C4291c(10));
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C4291c(11));
    private static final Lazy isSegmentationMapSupported$delegate = AbstractC11248pe.m20529b(new C4291c(12));

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect;", "", "<init>", "()V", "BokehLens", "Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect$BokehLens;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class BokehEffect {

        @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect$BokehLens;", "Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect;", "effectTypeId", "Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "effectLevel", "", "reLightLevel", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "saveAsFlip", "", "<init>", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;IILcom/samsung/android/vexfwk/param/VexFwkOrientation;Z)V", "getEffectTypeId", "()Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "setEffectTypeId", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;)V", "getEffectLevel", "()I", "setEffectLevel", "(I)V", "getReLightLevel", "setReLightLevel", "getImageOrientation", "()Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "setImageOrientation", "(Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "getSaveAsFlip", "()Z", "setSaveAsFlip", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class BokehLens extends BokehEffect {
            private int effectLevel;
            private BokehEffectType effectTypeId;
            private VexFwkOrientation imageOrientation;
            private int reLightLevel;
            private boolean saveAsFlip;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BokehLens(BokehEffectType effectTypeId, int i11, int i12, VexFwkOrientation imageOrientation, boolean z9) {
                super(null);
                AbstractC6405j.m14278f(effectTypeId, "effectTypeId");
                AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
                this.effectTypeId = effectTypeId;
                this.effectLevel = i11;
                this.reLightLevel = i12;
                this.imageOrientation = imageOrientation;
                this.saveAsFlip = z9;
            }

            public static /* synthetic */ BokehLens copy$default(BokehLens bokehLens, BokehEffectType bokehEffectType, int i11, int i12, VexFwkOrientation vexFwkOrientation, boolean z9, int i13, Object obj) {
                if ((i13 & 1) != 0) {
                    bokehEffectType = bokehLens.effectTypeId;
                }
                if ((i13 & 2) != 0) {
                    i11 = bokehLens.effectLevel;
                }
                if ((i13 & 4) != 0) {
                    i12 = bokehLens.reLightLevel;
                }
                if ((i13 & 8) != 0) {
                    vexFwkOrientation = bokehLens.imageOrientation;
                }
                if ((i13 & 16) != 0) {
                    z9 = bokehLens.saveAsFlip;
                }
                boolean z11 = z9;
                int i14 = i12;
                return bokehLens.copy(bokehEffectType, i11, i14, vexFwkOrientation, z11);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BokehEffectType getEffectTypeId() {
                return this.effectTypeId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getEffectLevel() {
                return this.effectLevel;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getReLightLevel() {
                return this.reLightLevel;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final VexFwkOrientation getImageOrientation() {
                return this.imageOrientation;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getSaveAsFlip() {
                return this.saveAsFlip;
            }

            public final BokehLens copy(BokehEffectType effectTypeId, int effectLevel, int reLightLevel, VexFwkOrientation imageOrientation, boolean saveAsFlip) {
                AbstractC6405j.m14278f(effectTypeId, "effectTypeId");
                AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
                return new BokehLens(effectTypeId, effectLevel, reLightLevel, imageOrientation, saveAsFlip);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BokehLens)) {
                    return false;
                }
                BokehLens bokehLens = (BokehLens) other;
                return this.effectTypeId == bokehLens.effectTypeId && this.effectLevel == bokehLens.effectLevel && this.reLightLevel == bokehLens.reLightLevel && this.imageOrientation == bokehLens.imageOrientation && this.saveAsFlip == bokehLens.saveAsFlip;
            }

            public final int getEffectLevel() {
                return this.effectLevel;
            }

            public final BokehEffectType getEffectTypeId() {
                return this.effectTypeId;
            }

            public final VexFwkOrientation getImageOrientation() {
                return this.imageOrientation;
            }

            public final int getReLightLevel() {
                return this.reLightLevel;
            }

            public final boolean getSaveAsFlip() {
                return this.saveAsFlip;
            }

            public int hashCode() {
                return Boolean.hashCode(this.saveAsFlip) + ((this.imageOrientation.hashCode() + AbstractC2834b.m8485b(this.reLightLevel, AbstractC2834b.m8485b(this.effectLevel, this.effectTypeId.hashCode() * 31, 31), 31)) * 31);
            }

            public final void setEffectLevel(int i11) {
                this.effectLevel = i11;
            }

            public final void setEffectTypeId(BokehEffectType bokehEffectType) {
                AbstractC6405j.m14278f(bokehEffectType, "<set-?>");
                this.effectTypeId = bokehEffectType;
            }

            public final void setImageOrientation(VexFwkOrientation vexFwkOrientation) {
                AbstractC6405j.m14278f(vexFwkOrientation, "<set-?>");
                this.imageOrientation = vexFwkOrientation;
            }

            public final void setReLightLevel(int i11) {
                this.reLightLevel = i11;
            }

            public final void setSaveAsFlip(boolean z9) {
                this.saveAsFlip = z9;
            }

            public String toString() {
                return "BokehLens(effectTypeId=" + this.effectTypeId + ", effectLevel=" + this.effectLevel + ", reLightLevel=" + this.reLightLevel + ", imageOrientation=" + this.imageOrientation + ", saveAsFlip=" + this.saveAsFlip + ")";
            }
        }

        public /* synthetic */ BokehEffect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private BokehEffect() {
        }
    }

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0012\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0012\u0010\u0015R!\u0010\u0017\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_IMAGE", "STREAM_ID_OUTPUT_SEGMENTATION_MAP", "MIN_AVAILABLE_VERSION", "bokehEffectVersion", "getBokehEffectVersion", "()Ljava/lang/String;", "bokehEffectVersion$delegate", "Lkotlin/Lazy;", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "isSegmentationMapSupported", "isSegmentationMapSupported$annotations", "isSegmentationMapSupported$delegate", "getEffect", "Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$BokehEffect;", "effectType", "Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BokehEffectType.values().length];
                try {
                    iArr[BokehEffectType.EFFECT_TYPE_BOKEH_LENS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getBokehEffectVersion() {
            return (String) VexFwkPortraitBokehEffect.bokehEffectVersion$delegate.getValue();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public static /* synthetic */ void isSegmentationMapSupported$annotations() {
        }

        public final BokehEffect getEffect(BokehEffectType effectType) {
            AbstractC6405j.m14278f(effectType, "effectType");
            if (WhenMappings.$EnumSwitchMapping$0[effectType.ordinal()] == 1) {
                return new BokehEffect.BokehLens(BokehEffectType.EFFECT_TYPE_BOKEH_LENS, 5, 5, VexFwkOrientation.ORIENTATION_ROTATE_0, false);
            }
            throw new C0436e0(7);
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkPortraitBokehEffect.isAvailable$delegate.getValue()).booleanValue();
        }

        public final boolean isSegmentationMapSupported() {
            return ((Boolean) VexFwkPortraitBokehEffect.isSegmentationMapSupported$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/bokeheffect/VexFwkPortraitBokehEffect$Result;", "", "image", "Landroid/graphics/Bitmap;", "segmentationMap", "", "<init>", "(Landroid/graphics/Bitmap;[I)V", "getImage", "()Landroid/graphics/Bitmap;", "getSegmentationMap", "()[I", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Result {
        private final Bitmap image;
        private final int[] segmentationMap;

        public Result(Bitmap image, int[] segmentationMap) {
            AbstractC6405j.m14278f(image, "image");
            AbstractC6405j.m14278f(segmentationMap, "segmentationMap");
            this.image = image;
            this.segmentationMap = segmentationMap;
        }

        public final Bitmap getImage() {
            return this.image;
        }

        public final int[] getSegmentationMap() {
            return this.segmentationMap;
        }
    }

    private final Pair applyBokehEffectInternal(Bitmap bitmap, BokehEffect effect, String pipelineName) {
        VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.setSettingMetadata(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), new C0261d(23, convertToBokehEffectParams(effect), pipelineName))).build();
        try {
            Object objM22730processRequestIoAF18A = getSession(VexFwkUsecase.PORTRAIT_BOKEH_EFFECT).m22730processRequestIoAF18A(syncBuild);
            AbstractC12489ke.m21999a(syncBuild, null);
            AbstractC11267qe.m20542b(objM22730processRequestIoAF18A);
            AutoCloseable autoCloseable = (AutoCloseable) objM22730processRequestIoAF18A;
            try {
                Pair pairHandleProcessResult = handleProcessResult((VexFwkSessionTotalResult) autoCloseable);
                AbstractC12489ke.m21999a(autoCloseable, null);
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace != null) {
                    ((Bitmap) pairHandleProcessResult.f28131a).setColorSpace(colorSpace);
                }
                return pairHandleProcessResult;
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
    public static final Unit applyBokehEffectInternal$lambda$13(VexFwkBokehEffectParamsV1 bokehEffectParam, String pipelineName, VexFwkMetadataNative setSettingMetadata) {
        AbstractC6405j.m14278f(bokehEffectParam, "$bokehEffectParam");
        AbstractC6405j.m14278f(pipelineName, "$pipelineName");
        AbstractC6405j.m14278f(setSettingMetadata, "$this$setSettingMetadata");
        setSettingMetadata.set(VexFwkMetadataKey.PORTRAIT_BOKEH_EFFECT_V1.INSTANCE, bokehEffectParam);
        setSettingMetadata.set(VexFwkMetadataKey.PORTRAIT_BOKEH_EFFECT.INSTANCE, bokehEffectParam.convertToVexFwkBokehEffectParams());
        setSettingMetadata.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, pipelineName);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap applyEffect$lambda$2(VexFwkPortraitBokehEffect this$0, Bitmap bitmap, BokehEffect effect) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(effect, "$effect");
        String str = TAG;
        Log.d(str, "applyEffect : E");
        Bitmap bitmap2 = (Bitmap) this$0.applyBokehEffectInternal(bitmap, effect, "default").f28131a;
        Log.d(str, "applyEffect : X");
        return bitmap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result applyEffectWithSegMapOutput$lambda$5(VexFwkPortraitBokehEffect this$0, Bitmap bitmap, BokehEffect effect) {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(effect, "$effect");
        String str = TAG;
        Log.d(str, "applyEffectWithMap : E");
        if (!INSTANCE.isSegmentationMapSupported()) {
            throw new IllegalStateException("Bokeh effect with segmentation map is not supported on this device.");
        }
        Pair pairApplyBokehEffectInternal = this$0.applyBokehEffectInternal(bitmap, effect, "segmentation_map_output");
        Bitmap bitmap2 = (Bitmap) pairApplyBokehEffectInternal.f28131a;
        int[] iArr = (int[]) pairApplyBokehEffectInternal.f28132b;
        if (iArr == null) {
            throw new IllegalStateException("Segmentation map is null. This should not happen. Please report this issue.");
        }
        Log.d(str, "applyEffectWithMap : X");
        return new Result(bitmap2, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bokehEffectVersion_delegate$lambda$18() {
        return (String) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.PORTRAIT_BOKEH_EFFECT, VexFwkMetadataKey.PROPERTY_BOKEH_EFFECT_VERSION.INSTANCE, new C4193a(13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bokehEffectVersion_delegate$lambda$18$lambda$17() {
        return "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkPortraitBokehEffect configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.PORTRAIT_BOKEH_EFFECT, new C4010a(23));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkStreamUsage vexFwkStreamUsage = VexFwkStreamUsage.IMAGE;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, vexFwkStreamUsage, 0, 0, 0, null, MOCRLang.KANNADA, null);
        if (INSTANCE.isSegmentationMapSupported()) {
            VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 2, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        }
        return Unit.f28134a;
    }

    private final VexFwkBokehEffectParamsV1 convertToBokehEffectParams(BokehEffect bokehEffect) {
        if (!(bokehEffect instanceof BokehEffect.BokehLens)) {
            throw new C0436e0(7);
        }
        BokehEffect.BokehLens bokehLens = (BokehEffect.BokehLens) bokehEffect;
        return new VexFwkBokehEffectParamsV1(bokehLens.getEffectTypeId(), bokehLens.getEffectLevel(), bokehLens.getReLightLevel(), bokehLens.getImageOrientation(), bokehLens.getSaveAsFlip());
    }

    public static final BokehEffect getEffect(BokehEffectType bokehEffectType) {
        return INSTANCE.getEffect(bokehEffectType);
    }

    private final Pair handleProcessResult(VexFwkSessionTotalResult totalResult) {
        Object next;
        Object next2;
        if (totalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE) != VexFwkNodeResultCode.OK) {
            throw new IllegalStateException("Failed to apply bokeh effect");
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
        Bitmap bitmapConvertToBitmap$default = vexFwkBuffer != null ? VexFwkHardwareBufferNative.Companion.convertToBitmap$default(VexFwkHardwareBufferNative.INSTANCE, vexFwkBuffer.getHardwareBuffer(), false, null, 6, null) : null;
        if (bitmapConvertToBitmap$default == null) {
            throw new IllegalStateException("Output buffer for image not found");
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((VexFwkBuffer) next2).getStreamId() != 2);
        VexFwkBuffer vexFwkBuffer2 = (VexFwkBuffer) next2;
        return new Pair(bitmapConvertToBitmap$default, vexFwkBuffer2 != null ? VexFwkHardwareBufferNative.INSTANCE.convertToArgbIntArray(vexFwkBuffer2.getHardwareBuffer()) : null);
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$19() {
        if (!VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.PORTRAIT_BOKEH_EFFECT)) {
            return false;
        }
        Companion companion = INSTANCE;
        boolean z9 = companion.getBokehEffectVersion().compareTo(MIN_AVAILABLE_VERSION) >= 0;
        Log.d(TAG, "Current version " + companion.getBokehEffectVersion() + ", minimum available version 1 -> isAvailable " + z9);
        return z9;
    }

    public static final boolean isSegmentationMapSupported() {
        return INSTANCE.isSegmentationMapSupported();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSegmentationMapSupported_delegate$lambda$21() {
        if (!INSTANCE.isAvailable()) {
            return false;
        }
        boolean zContains = ((List) VexFwkSdkBase.INSTANCE.getProperties(VexFwkUsecase.PORTRAIT_BOKEH_EFFECT, VexFwkMetadataKey.PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES.INSTANCE, new C4193a(12))).contains(VexFwkBokehEffectFeature.SEGMENTATION_MAP_OUTPUT);
        Log.d(TAG, "Is segmentation map supported? " + zContains);
        return zContains;
    }

    public final CompletableFuture<Bitmap> applyEffect(Bitmap bitmap, BokehEffect effect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(effect, "effect");
        CompletableFuture<Bitmap> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C5428a(this, bitmap, effect, 0));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final CompletableFuture<Result> applyEffectWithSegMapOutput(Bitmap bitmap, BokehEffect effect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(effect, "effect");
        CompletableFuture<Result> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C5428a(this, bitmap, effect, 1));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }

    public final VexFwkPortraitBokehEffect configure() {
        return (VexFwkPortraitBokehEffect) configureWith(this, new C4010a(22));
    }
}
