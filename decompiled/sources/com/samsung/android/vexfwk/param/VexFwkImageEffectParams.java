package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.imageeffect.ImageEffectType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0001;BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003JY\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010/\u001a\u00020\u0005J\u0013\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\u0005HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006<"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageEffectParams;", "Landroid/os/Parcelable;", "effect", "Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "intensity", "", "temperature", "saturation", "contrast", "grain", "radius", "", "applyNegativeSegMap", "", "<init>", "(Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;IIIIIFZ)V", "getEffect", "()Lcom/samsung/android/vexfwk/imageeffect/ImageEffectType;", "getIntensity", "()I", "setIntensity", "(I)V", "getTemperature", "setTemperature", "getSaturation", "setSaturation", "getContrast", "setContrast", "getGrain", "setGrain", "getRadius", "()F", "setRadius", "(F)V", "getApplyNegativeSegMap", "()Z", "setApplyNegativeSegMap", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkImageEffectParams implements Parcelable {
    private boolean applyNegativeSegMap;
    private int contrast;
    private final ImageEffectType effect;
    private int grain;
    private int intensity;
    private float radius;
    private int saturation;
    private int temperature;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkImageEffectParams> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageEffectParams$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkImageEffectParams;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkImageEffectParams> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(11));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkImageEffectParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageEffectParams createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkImageEffectParams(ImageEffectType.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageEffectParams[] newArray(int i11) {
            return new VexFwkImageEffectParams[i11];
        }
    }

    public VexFwkImageEffectParams(ImageEffectType effect, int i11, int i12, int i13, int i14, int i15, float f11, boolean z9) {
        AbstractC6405j.m14278f(effect, "effect");
        this.effect = effect;
        this.intensity = i11;
        this.temperature = i12;
        this.saturation = i13;
        this.contrast = i14;
        this.grain = i15;
        this.radius = f11;
        this.applyNegativeSegMap = z9;
    }

    public static /* synthetic */ VexFwkImageEffectParams copy$default(VexFwkImageEffectParams vexFwkImageEffectParams, ImageEffectType imageEffectType, int i11, int i12, int i13, int i14, int i15, float f11, boolean z9, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            imageEffectType = vexFwkImageEffectParams.effect;
        }
        if ((i16 & 2) != 0) {
            i11 = vexFwkImageEffectParams.intensity;
        }
        if ((i16 & 4) != 0) {
            i12 = vexFwkImageEffectParams.temperature;
        }
        if ((i16 & 8) != 0) {
            i13 = vexFwkImageEffectParams.saturation;
        }
        if ((i16 & 16) != 0) {
            i14 = vexFwkImageEffectParams.contrast;
        }
        if ((i16 & 32) != 0) {
            i15 = vexFwkImageEffectParams.grain;
        }
        if ((i16 & 64) != 0) {
            f11 = vexFwkImageEffectParams.radius;
        }
        if ((i16 & 128) != 0) {
            z9 = vexFwkImageEffectParams.applyNegativeSegMap;
        }
        float f12 = f11;
        boolean z11 = z9;
        int i17 = i14;
        int i18 = i15;
        return vexFwkImageEffectParams.copy(imageEffectType, i11, i12, i13, i17, i18, f12, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageEffectType getEffect() {
        return this.effect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIntensity() {
        return this.intensity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSaturation() {
        return this.saturation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getContrast() {
        return this.contrast;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getGrain() {
        return this.grain;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getApplyNegativeSegMap() {
        return this.applyNegativeSegMap;
    }

    public final VexFwkImageEffectParams copy(ImageEffectType effect, int intensity, int temperature, int saturation, int contrast, int grain, float radius, boolean applyNegativeSegMap) {
        AbstractC6405j.m14278f(effect, "effect");
        return new VexFwkImageEffectParams(effect, intensity, temperature, saturation, contrast, grain, radius, applyNegativeSegMap);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkImageEffectParams)) {
            return false;
        }
        VexFwkImageEffectParams vexFwkImageEffectParams = (VexFwkImageEffectParams) other;
        return this.effect == vexFwkImageEffectParams.effect && this.intensity == vexFwkImageEffectParams.intensity && this.temperature == vexFwkImageEffectParams.temperature && this.saturation == vexFwkImageEffectParams.saturation && this.contrast == vexFwkImageEffectParams.contrast && this.grain == vexFwkImageEffectParams.grain && Float.compare(this.radius, vexFwkImageEffectParams.radius) == 0 && this.applyNegativeSegMap == vexFwkImageEffectParams.applyNegativeSegMap;
    }

    public final boolean getApplyNegativeSegMap() {
        return this.applyNegativeSegMap;
    }

    public final int getContrast() {
        return this.contrast;
    }

    public final ImageEffectType getEffect() {
        return this.effect;
    }

    public final int getGrain() {
        return this.grain;
    }

    public final int getIntensity() {
        return this.intensity;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final int getSaturation() {
        return this.saturation;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public int hashCode() {
        return Boolean.hashCode(this.applyNegativeSegMap) + AbstractC0073a.m149a(this.radius, AbstractC2834b.m8485b(this.grain, AbstractC2834b.m8485b(this.contrast, AbstractC2834b.m8485b(this.saturation, AbstractC2834b.m8485b(this.temperature, AbstractC2834b.m8485b(this.intensity, this.effect.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void setApplyNegativeSegMap(boolean z9) {
        this.applyNegativeSegMap = z9;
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

    public final void setRadius(float f11) {
        this.radius = f11;
    }

    public final void setSaturation(int i11) {
        this.saturation = i11;
    }

    public final void setTemperature(int i11) {
        this.temperature = i11;
    }

    public String toString() {
        ImageEffectType imageEffectType = this.effect;
        int i11 = this.intensity;
        int i12 = this.temperature;
        int i13 = this.saturation;
        int i14 = this.contrast;
        int i15 = this.grain;
        float f11 = this.radius;
        boolean z9 = this.applyNegativeSegMap;
        StringBuilder sb2 = new StringBuilder("VexFwkImageEffectParams(effect=");
        sb2.append(imageEffectType);
        sb2.append(", intensity=");
        sb2.append(i11);
        sb2.append(", temperature=");
        AbstractC6317a.m14178v(sb2, i12, ", saturation=", i13, ", contrast=");
        AbstractC6317a.m14178v(sb2, i14, ", grain=", i15, ", radius=");
        sb2.append(f11);
        sb2.append(", applyNegativeSegMap=");
        sb2.append(z9);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.effect.name());
        dest.writeInt(this.intensity);
        dest.writeInt(this.temperature);
        dest.writeInt(this.saturation);
        dest.writeInt(this.contrast);
        dest.writeInt(this.grain);
        dest.writeFloat(this.radius);
        dest.writeInt(this.applyNegativeSegMap ? 1 : 0);
    }
}
