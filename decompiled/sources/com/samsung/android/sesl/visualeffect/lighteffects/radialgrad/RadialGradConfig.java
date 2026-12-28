package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.graphics.Bitmap;
import android.util.Size;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.BaseVibeEffectConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u0019\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/BaseVibeEffectConfig;", "backgroundColor", "", "radialMap", "Landroid/graphics/Bitmap;", "drawingBufferSize", "Landroid/util/Size;", "blurRadius", "ditherVariation", "", "spotConfigs", "Ljava/util/ArrayList;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/SpotConfig;", "Lkotlin/collections/ArrayList;", "<init>", "(ILandroid/graphics/Bitmap;Landroid/util/Size;IFLjava/util/ArrayList;)V", "getBackgroundColor", "()I", "getRadialMap", "()Landroid/graphics/Bitmap;", "getDrawingBufferSize", "()Landroid/util/Size;", "getBlurRadius", "getDitherVariation", "()F", "getSpotConfigs", "()Ljava/util/ArrayList;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class RadialGradConfig extends BaseVibeEffectConfig {
    private final int backgroundColor;
    private final int blurRadius;
    private final float ditherVariation;
    private final Size drawingBufferSize;
    private final Bitmap radialMap;
    private final ArrayList<SpotConfig> spotConfigs;

    public RadialGradConfig() {
        this(0, null, null, 0, 0.0f, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadialGradConfig copy$default(RadialGradConfig radialGradConfig, int i11, Bitmap bitmap, Size size, int i12, float f11, ArrayList arrayList, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = radialGradConfig.backgroundColor;
        }
        if ((i13 & 2) != 0) {
            bitmap = radialGradConfig.radialMap;
        }
        if ((i13 & 4) != 0) {
            size = radialGradConfig.drawingBufferSize;
        }
        if ((i13 & 8) != 0) {
            i12 = radialGradConfig.blurRadius;
        }
        if ((i13 & 16) != 0) {
            f11 = radialGradConfig.ditherVariation;
        }
        if ((i13 & 32) != 0) {
            arrayList = radialGradConfig.spotConfigs;
        }
        float f12 = f11;
        ArrayList arrayList2 = arrayList;
        return radialGradConfig.copy(i11, bitmap, size, i12, f12, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getRadialMap() {
        return this.radialMap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Size getDrawingBufferSize() {
        return this.drawingBufferSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBlurRadius() {
        return this.blurRadius;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    public final ArrayList<SpotConfig> component6() {
        return this.spotConfigs;
    }

    public final RadialGradConfig copy(int backgroundColor, Bitmap radialMap, Size drawingBufferSize, int blurRadius, float ditherVariation, ArrayList<SpotConfig> spotConfigs) {
        AbstractC6405j.m14278f(spotConfigs, "spotConfigs");
        return new RadialGradConfig(backgroundColor, radialMap, drawingBufferSize, blurRadius, ditherVariation, spotConfigs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadialGradConfig)) {
            return false;
        }
        RadialGradConfig radialGradConfig = (RadialGradConfig) other;
        return this.backgroundColor == radialGradConfig.backgroundColor && AbstractC6405j.m14274b(this.radialMap, radialGradConfig.radialMap) && AbstractC6405j.m14274b(this.drawingBufferSize, radialGradConfig.drawingBufferSize) && this.blurRadius == radialGradConfig.blurRadius && Float.compare(this.ditherVariation, radialGradConfig.ditherVariation) == 0 && AbstractC6405j.m14274b(this.spotConfigs, radialGradConfig.spotConfigs);
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getBlurRadius() {
        return this.blurRadius;
    }

    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    public final Size getDrawingBufferSize() {
        return this.drawingBufferSize;
    }

    public final Bitmap getRadialMap() {
        return this.radialMap;
    }

    public final ArrayList<SpotConfig> getSpotConfigs() {
        return this.spotConfigs;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.backgroundColor) * 31;
        Bitmap bitmap = this.radialMap;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Size size = this.drawingBufferSize;
        return this.spotConfigs.hashCode() + AbstractC0073a.m149a(this.ditherVariation, AbstractC2834b.m8485b(this.blurRadius, (iHashCode2 + (size != null ? size.hashCode() : 0)) * 31, 31), 31);
    }

    public String toString() {
        return "RadialGradConfig(backgroundColor=" + this.backgroundColor + ", radialMap=" + this.radialMap + ", drawingBufferSize=" + this.drawingBufferSize + ", blurRadius=" + this.blurRadius + ", ditherVariation=" + this.ditherVariation + ", spotConfigs=" + this.spotConfigs + ")";
    }

    public /* synthetic */ RadialGradConfig(int i11, Bitmap bitmap, Size size, int i12, float f11, ArrayList arrayList, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? -1 : i11, (i13 & 2) != 0 ? null : bitmap, (i13 & 4) != 0 ? null : size, (i13 & 8) != 0 ? 0 : i12, (i13 & 16) != 0 ? 0.07f : f11, (i13 & 32) != 0 ? new ArrayList() : arrayList);
    }

    public RadialGradConfig(int i11, Bitmap bitmap, Size size, int i12, float f11, ArrayList<SpotConfig> spotConfigs) {
        AbstractC6405j.m14278f(spotConfigs, "spotConfigs");
        this.backgroundColor = i11;
        this.radialMap = bitmap;
        this.drawingBufferSize = size;
        this.blurRadius = i12;
        this.ditherVariation = f11;
        this.spotConfigs = spotConfigs;
    }
}
