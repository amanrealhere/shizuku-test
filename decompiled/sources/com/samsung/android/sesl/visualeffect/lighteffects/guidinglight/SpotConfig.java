package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.PointF;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0000J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J1\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/SpotConfig;", "", "index", "", WiggleAnimationConfig.KEY_COLORINT, WiggleAnimationConfig.KEY_SCALE, "", WiggleAnimationConfig.KEY_POSITION, "Landroid/graphics/PointF;", "<init>", "(IIFLandroid/graphics/PointF;)V", "getIndex", "()I", "getColor", "setColor", "(I)V", "getScale", "()F", "setScale", "(F)V", "getPosition", "()Landroid/graphics/PointF;", "setPosition", "(Landroid/graphics/PointF;)V", EternalContract.METHOD_VALIDATE, "", "validated", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class SpotConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int color;
    private final int index;
    private PointF position;
    private float scale;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/SpotConfig$Companion;", "", "<init>", "()V", "createDefault", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/SpotConfig;", "index", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpotConfig createDefault(int index) {
            return new SpotConfig(index, -1, 1.0f, new PointF(0.5f, 0.5f));
        }

        private Companion() {
        }
    }

    public SpotConfig(int i11, int i12, float f11, PointF position) {
        AbstractC6405j.m14278f(position, "position");
        this.index = i11;
        this.color = i12;
        this.scale = f11;
        this.position = position;
    }

    public static /* synthetic */ SpotConfig copy$default(SpotConfig spotConfig, int i11, int i12, float f11, PointF pointF, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = spotConfig.index;
        }
        if ((i13 & 2) != 0) {
            i12 = spotConfig.color;
        }
        if ((i13 & 4) != 0) {
            f11 = spotConfig.scale;
        }
        if ((i13 & 8) != 0) {
            pointF = spotConfig.position;
        }
        return spotConfig.copy(i11, i12, f11, pointF);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PointF getPosition() {
        return this.position;
    }

    public final SpotConfig copy(int index, int color, float scale, PointF position) {
        AbstractC6405j.m14278f(position, "position");
        return new SpotConfig(index, color, scale, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpotConfig)) {
            return false;
        }
        SpotConfig spotConfig = (SpotConfig) other;
        return this.index == spotConfig.index && this.color == spotConfig.color && Float.compare(this.scale, spotConfig.scale) == 0 && AbstractC6405j.m14274b(this.position, spotConfig.position);
    }

    public final int getColor() {
        return this.color;
    }

    public final int getIndex() {
        return this.index;
    }

    public final PointF getPosition() {
        return this.position;
    }

    public final float getScale() {
        return this.scale;
    }

    public int hashCode() {
        return this.position.hashCode() + AbstractC0073a.m149a(this.scale, AbstractC2834b.m8485b(this.color, Integer.hashCode(this.index) * 31, 31), 31);
    }

    public final void setColor(int i11) {
        this.color = i11;
    }

    public final void setPosition(PointF pointF) {
        AbstractC6405j.m14278f(pointF, "<set-?>");
        this.position = pointF;
    }

    public final void setScale(float f11) {
        this.scale = f11;
    }

    public String toString() {
        int i11 = this.index;
        int i12 = this.color;
        float f11 = this.scale;
        PointF pointF = this.position;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("SpotConfig(index=", ", color=", ", scale=", i11, i12);
        sbM8502s.append(f11);
        sbM8502s.append(", position=");
        sbM8502s.append(pointF);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }

    public final void validate() {
        int i11 = this.index;
        if (i11 < 0 || i11 >= 4) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Spot index must be between 0 and 3, but was ").toString());
        }
        float f11 = this.scale;
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException(("Scale must be positive, but was " + f11).toString());
        }
        PointF pointF = this.position;
        float f12 = pointF.x;
        if (0.0f <= f12 && f12 <= 1.0f) {
            float f13 = pointF.y;
            if (0.0f <= f13 && f13 <= 1.0f) {
                return;
            }
        }
        throw new IllegalArgumentException(("Position must be within normalized coordinates (0.0 to 1.0), but was " + pointF).toString());
    }

    public final SpotConfig validated() {
        SpotConfig spotConfigCopy$default = copy$default(this, 0, 0, 0.0f, null, 15, null);
        spotConfigCopy$default.validate();
        return spotConfigCopy$default;
    }
}
