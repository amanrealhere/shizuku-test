package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.imageenhancer.EnhanceType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageEnhancerParams;", "Landroid/os/Parcelable;", "enhanceType", "Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;", "<init>", "(Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;)V", "getEnhanceType", "()Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkImageEnhancerParams implements Parcelable {
    private final EnhanceType enhanceType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkImageEnhancerParams> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageEnhancerParams$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkImageEnhancerParams;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkImageEnhancerParams> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(12));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkImageEnhancerParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageEnhancerParams createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkImageEnhancerParams(EnhanceType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkImageEnhancerParams[] newArray(int i11) {
            return new VexFwkImageEnhancerParams[i11];
        }
    }

    public VexFwkImageEnhancerParams(EnhanceType enhanceType) {
        AbstractC6405j.m14278f(enhanceType, "enhanceType");
        this.enhanceType = enhanceType;
    }

    public static /* synthetic */ VexFwkImageEnhancerParams copy$default(VexFwkImageEnhancerParams vexFwkImageEnhancerParams, EnhanceType enhanceType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            enhanceType = vexFwkImageEnhancerParams.enhanceType;
        }
        return vexFwkImageEnhancerParams.copy(enhanceType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnhanceType getEnhanceType() {
        return this.enhanceType;
    }

    public final VexFwkImageEnhancerParams copy(EnhanceType enhanceType) {
        AbstractC6405j.m14278f(enhanceType, "enhanceType");
        return new VexFwkImageEnhancerParams(enhanceType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VexFwkImageEnhancerParams) && this.enhanceType == ((VexFwkImageEnhancerParams) other).enhanceType;
    }

    public final EnhanceType getEnhanceType() {
        return this.enhanceType;
    }

    public int hashCode() {
        return this.enhanceType.hashCode();
    }

    public String toString() {
        return "VexFwkImageEnhancerParams(enhanceType=" + this.enhanceType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.enhanceType.name());
    }
}
