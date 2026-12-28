package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.Bokeheffect.BokehEffectType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams;", "Landroid/os/Parcelable;", "effectTypeId", "Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "effectLevel", "", "imageOrientation", "saveAsFlip", "reLightLevel", "<init>", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;IIII)V", "getEffectTypeId", "()Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "setEffectTypeId", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;)V", "getEffectLevel", "()I", "setEffectLevel", "(I)V", "getImageOrientation", "setImageOrientation", "getSaveAsFlip", "setSaveAsFlip", "getReLightLevel", "setReLightLevel", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC6854c
public final class VexFwkBokehEffectParams implements Parcelable {
    private int effectLevel;
    private BokehEffectType effectTypeId;
    private int imageOrientation;
    private int reLightLevel;
    private int saveAsFlip;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkBokehEffectParams> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkBokehEffectParams> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(4));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkBokehEffectParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBokehEffectParams createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkBokehEffectParams(BokehEffectType.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBokehEffectParams[] newArray(int i11) {
            return new VexFwkBokehEffectParams[i11];
        }
    }

    public VexFwkBokehEffectParams(BokehEffectType effectTypeId, int i11, int i12, int i13, int i14) {
        AbstractC6405j.m14278f(effectTypeId, "effectTypeId");
        this.effectTypeId = effectTypeId;
        this.effectLevel = i11;
        this.imageOrientation = i12;
        this.saveAsFlip = i13;
        this.reLightLevel = i14;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getEffectLevel() {
        return this.effectLevel;
    }

    public final BokehEffectType getEffectTypeId() {
        return this.effectTypeId;
    }

    public final int getImageOrientation() {
        return this.imageOrientation;
    }

    public final int getReLightLevel() {
        return this.reLightLevel;
    }

    public final int getSaveAsFlip() {
        return this.saveAsFlip;
    }

    public final void setEffectLevel(int i11) {
        this.effectLevel = i11;
    }

    public final void setEffectTypeId(BokehEffectType bokehEffectType) {
        AbstractC6405j.m14278f(bokehEffectType, "<set-?>");
        this.effectTypeId = bokehEffectType;
    }

    public final void setImageOrientation(int i11) {
        this.imageOrientation = i11;
    }

    public final void setReLightLevel(int i11) {
        this.reLightLevel = i11;
    }

    public final void setSaveAsFlip(int i11) {
        this.saveAsFlip = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.effectTypeId.name());
        dest.writeInt(this.effectLevel);
        dest.writeInt(this.imageOrientation);
        dest.writeInt(this.saveAsFlip);
        dest.writeInt(this.reLightLevel);
    }
}
