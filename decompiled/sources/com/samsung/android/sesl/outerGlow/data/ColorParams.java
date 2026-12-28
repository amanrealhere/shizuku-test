package com.samsung.android.sesl.outerGlow.data;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010#\u001a\u00020$H\u0016J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/ColorParams;", "", "color1", "", "color2", "color1Weight", "", "color2Weight", "color2Set1", "color2Set2", "color2Set1Weight", "color2Set2Weight", "([F[FFF[F[FFF)V", "getColor1", "()[F", "getColor1Weight", "()F", "getColor2", "getColor2Set1", "getColor2Set1Weight", "getColor2Set2", "getColor2Set2Weight", "getColor2Weight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class ColorParams {
    private final float[] color1;
    private final float color1Weight;
    private final float[] color2;
    private final float[] color2Set1;
    private final float color2Set1Weight;
    private final float[] color2Set2;
    private final float color2Set2Weight;
    private final float color2Weight;

    public ColorParams() {
        this(null, null, 0.0f, 0.0f, null, null, 0.0f, 0.0f, ScoverState.TYPE_NFC_SMART_COVER, null);
    }

    public static /* synthetic */ ColorParams copy$default(ColorParams colorParams, float[] fArr, float[] fArr2, float f11, float f12, float[] fArr3, float[] fArr4, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fArr = colorParams.color1;
        }
        if ((i11 & 2) != 0) {
            fArr2 = colorParams.color2;
        }
        if ((i11 & 4) != 0) {
            f11 = colorParams.color1Weight;
        }
        if ((i11 & 8) != 0) {
            f12 = colorParams.color2Weight;
        }
        if ((i11 & 16) != 0) {
            fArr3 = colorParams.color2Set1;
        }
        if ((i11 & 32) != 0) {
            fArr4 = colorParams.color2Set2;
        }
        if ((i11 & 64) != 0) {
            f13 = colorParams.color2Set1Weight;
        }
        if ((i11 & 128) != 0) {
            f14 = colorParams.color2Set2Weight;
        }
        float f15 = f13;
        float f16 = f14;
        float[] fArr5 = fArr3;
        float[] fArr6 = fArr4;
        return colorParams.copy(fArr, fArr2, f11, f12, fArr5, fArr6, f15, f16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float[] getColor1() {
        return this.color1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float[] getColor2() {
        return this.color2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getColor1Weight() {
        return this.color1Weight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getColor2Weight() {
        return this.color2Weight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float[] getColor2Set1() {
        return this.color2Set1;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float[] getColor2Set2() {
        return this.color2Set2;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getColor2Set1Weight() {
        return this.color2Set1Weight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getColor2Set2Weight() {
        return this.color2Set2Weight;
    }

    public final ColorParams copy(float[] color1, float[] color2, float color1Weight, float color2Weight, float[] color2Set1, float[] color2Set2, float color2Set1Weight, float color2Set2Weight) {
        AbstractC6405j.m14278f(color1, "color1");
        AbstractC6405j.m14278f(color2, "color2");
        AbstractC6405j.m14278f(color2Set1, "color2Set1");
        AbstractC6405j.m14278f(color2Set2, "color2Set2");
        return new ColorParams(color1, color2, color1Weight, color2Weight, color2Set1, color2Set2, color2Set1Weight, color2Set2Weight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ColorParams.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.samsung.android.sesl.outerGlow.data.ColorParams");
        ColorParams colorParams = (ColorParams) other;
        return Arrays.equals(this.color1, colorParams.color1) && Arrays.equals(this.color2, colorParams.color2) && this.color1Weight == colorParams.color1Weight && this.color2Weight == colorParams.color2Weight && Arrays.equals(this.color2Set1, colorParams.color2Set1) && Arrays.equals(this.color2Set2, colorParams.color2Set2) && this.color2Set1Weight == colorParams.color2Set1Weight && this.color2Set2Weight == colorParams.color2Set2Weight;
    }

    public final float[] getColor1() {
        return this.color1;
    }

    public final float getColor1Weight() {
        return this.color1Weight;
    }

    public final float[] getColor2() {
        return this.color2;
    }

    public final float[] getColor2Set1() {
        return this.color2Set1;
    }

    public final float getColor2Set1Weight() {
        return this.color2Set1Weight;
    }

    public final float[] getColor2Set2() {
        return this.color2Set2;
    }

    public final float getColor2Set2Weight() {
        return this.color2Set2Weight;
    }

    public final float getColor2Weight() {
        return this.color2Weight;
    }

    public int hashCode() {
        return Float.hashCode(this.color2Set2Weight) + AbstractC0073a.m149a(this.color2Set1Weight, (Arrays.hashCode(this.color2Set2) + ((Arrays.hashCode(this.color2Set1) + AbstractC0073a.m149a(this.color2Weight, AbstractC0073a.m149a(this.color1Weight, (Arrays.hashCode(this.color2) + (Arrays.hashCode(this.color1) * 31)) * 31, 31), 31)) * 31)) * 31, 31);
    }

    public String toString() {
        String string = Arrays.toString(this.color1);
        String string2 = Arrays.toString(this.color2);
        float f11 = this.color1Weight;
        float f12 = this.color2Weight;
        String string3 = Arrays.toString(this.color2Set1);
        String string4 = Arrays.toString(this.color2Set2);
        float f13 = this.color2Set1Weight;
        float f14 = this.color2Set2Weight;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ColorParams(color1=", string, ", color2=", string2, ", color1Weight=");
        AbstractC2834b.m8481B(sbM17555p, f11, ", color2Weight=", f12, ", color2Set1=");
        AbstractC0073a.m146B(sbM17555p, string3, ", color2Set2=", string4, ", color2Set1Weight=");
        sbM17555p.append(f13);
        sbM17555p.append(", color2Set2Weight=");
        sbM17555p.append(f14);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public ColorParams(float[] color1, float[] color2, float f11, float f12, float[] color2Set1, float[] color2Set2, float f13, float f14) {
        AbstractC6405j.m14278f(color1, "color1");
        AbstractC6405j.m14278f(color2, "color2");
        AbstractC6405j.m14278f(color2Set1, "color2Set1");
        AbstractC6405j.m14278f(color2Set2, "color2Set2");
        this.color1 = color1;
        this.color2 = color2;
        this.color1Weight = f11;
        this.color2Weight = f12;
        this.color2Set1 = color2Set1;
        this.color2Set2 = color2Set2;
        this.color2Set1Weight = f13;
        this.color2Set2Weight = f14;
    }

    public /* synthetic */ ColorParams(float[] fArr, float[] fArr2, float f11, float f12, float[] fArr3, float[] fArr4, float f13, float f14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new float[]{1.0f, 0.553f, 0.478f} : fArr, (i11 & 2) != 0 ? new float[]{0.761f, 0.698f, 1.0f} : fArr2, (i11 & 4) != 0 ? 1.0f : f11, (i11 & 8) != 0 ? 1.0f : f12, (i11 & 16) != 0 ? new float[]{0.545f, 0.741f, 1.0f} : fArr3, (i11 & 32) != 0 ? new float[]{0.533f, 0.902f, 0.89f} : fArr4, (i11 & 64) != 0 ? 1.0f : f13, (i11 & 128) != 0 ? 1.0f : f14);
    }
}
