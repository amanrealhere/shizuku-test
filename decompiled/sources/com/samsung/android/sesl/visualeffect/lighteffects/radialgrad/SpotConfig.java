package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.graphics.PointF;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotConfig;", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "", WiggleAnimationConfig.KEY_COLORINT, "", WiggleAnimationConfig.KEY_POSITION, "Landroid/graphics/PointF;", WiggleAnimationConfig.KEY_SCALE, "", "wiggle", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/WiggleAnimationConfig;", "<init>", "(ZILandroid/graphics/PointF;FLcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/WiggleAnimationConfig;)V", "getEnabled", "()Z", "getColor", "()I", "getPosition", "()Landroid/graphics/PointF;", "getScale", "()F", "getWiggle", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/WiggleAnimationConfig;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpotConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int color;
    private final boolean enabled;
    private final PointF position;
    private final float scale;
    private final WiggleAnimationConfig wiggle;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotConfig$Companion;", "", "<init>", "()V", "createDefaultSpot", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotConfig;", "spotIndex", "", WiggleAnimationConfig.KEY_COLORINT, "fps", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpotConfig createDefaultSpot(int spotIndex, int color, float fps) {
            PointF pos_spot1;
            float f11;
            if (spotIndex < 0 || spotIndex >= 4) {
                throw new IllegalArgumentException("Spot index must be between 0 and 3");
            }
            if (spotIndex == 0) {
                pos_spot1 = Constants.SpotPositions.INSTANCE.getPOS_SPOT1();
            } else if (spotIndex == 1) {
                pos_spot1 = Constants.SpotPositions.INSTANCE.getPOS_SPOT2();
            } else if (spotIndex != 2) {
                pos_spot1 = spotIndex != 3 ? Constants.SpotPositions.INSTANCE.getPOS_SPOT1() : Constants.SpotPositions.INSTANCE.getPOS_SPOT4();
            } else {
                pos_spot1 = Constants.SpotPositions.INSTANCE.getPOS_SPOT3();
            }
            PointF pointF = pos_spot1;
            float f12 = 2.5f;
            if (spotIndex == 0) {
                f11 = f12;
            } else {
                if (spotIndex != 1) {
                    if (spotIndex == 2) {
                        f12 = 0.95f;
                    } else if (spotIndex != 3) {
                    }
                    f11 = f12;
                }
                f11 = 2.25f;
            }
            return new SpotConfig(false, color, pointF, f11, new WiggleAnimationConfig(Constants.WGL_INTERVAL, Constants.INSTANCE.getCUBIC_BEZIER_INTERPOLATOR(), Float.valueOf(0.35f), Float.valueOf(0.5f), null, fps, 16, null), 1, null);
        }

        private Companion() {
        }
    }

    public SpotConfig(boolean z9, int i11, PointF position, float f11, WiggleAnimationConfig wiggleAnimationConfig) {
        AbstractC6405j.m14278f(position, "position");
        this.enabled = z9;
        this.color = i11;
        this.position = position;
        this.scale = f11;
        this.wiggle = wiggleAnimationConfig;
    }

    public static /* synthetic */ SpotConfig copy$default(SpotConfig spotConfig, boolean z9, int i11, PointF pointF, float f11, WiggleAnimationConfig wiggleAnimationConfig, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z9 = spotConfig.enabled;
        }
        if ((i12 & 2) != 0) {
            i11 = spotConfig.color;
        }
        if ((i12 & 4) != 0) {
            pointF = spotConfig.position;
        }
        if ((i12 & 8) != 0) {
            f11 = spotConfig.scale;
        }
        if ((i12 & 16) != 0) {
            wiggleAnimationConfig = spotConfig.wiggle;
        }
        WiggleAnimationConfig wiggleAnimationConfig2 = wiggleAnimationConfig;
        PointF pointF2 = pointF;
        return spotConfig.copy(z9, i11, pointF2, f11, wiggleAnimationConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointF getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WiggleAnimationConfig getWiggle() {
        return this.wiggle;
    }

    public final SpotConfig copy(boolean enabled, int color, PointF position, float scale, WiggleAnimationConfig wiggle) {
        AbstractC6405j.m14278f(position, "position");
        return new SpotConfig(enabled, color, position, scale, wiggle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpotConfig)) {
            return false;
        }
        SpotConfig spotConfig = (SpotConfig) other;
        return this.enabled == spotConfig.enabled && this.color == spotConfig.color && AbstractC6405j.m14274b(this.position, spotConfig.position) && Float.compare(this.scale, spotConfig.scale) == 0 && AbstractC6405j.m14274b(this.wiggle, spotConfig.wiggle);
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final PointF getPosition() {
        return this.position;
    }

    public final float getScale() {
        return this.scale;
    }

    public final WiggleAnimationConfig getWiggle() {
        return this.wiggle;
    }

    public int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.scale, (this.position.hashCode() + AbstractC2834b.m8485b(this.color, Boolean.hashCode(this.enabled) * 31, 31)) * 31, 31);
        WiggleAnimationConfig wiggleAnimationConfig = this.wiggle;
        return iM149a + (wiggleAnimationConfig == null ? 0 : wiggleAnimationConfig.hashCode());
    }

    public String toString() {
        return "SpotConfig(enabled=" + this.enabled + ", color=" + this.color + ", position=" + this.position + ", scale=" + this.scale + ", wiggle=" + this.wiggle + ")";
    }

    public /* synthetic */ SpotConfig(boolean z9, int i11, PointF pointF, float f11, WiggleAnimationConfig wiggleAnimationConfig, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z9, i11, pointF, f11, (i12 & 16) != 0 ? null : wiggleAnimationConfig);
    }
}
