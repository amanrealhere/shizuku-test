package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C0436e0;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.Bokeheffect.BokehEffectType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0006\u0010\"\u001a\u00020\u000eJ\u0006\u0010#\u001a\u00020\u0005J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParamsV1;", "Landroid/os/Parcelable;", "effectTypeId", "Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "effectLevel", "", "reLightLevel", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "saveAsFlip", "", "<init>", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;IILcom/samsung/android/vexfwk/param/VexFwkOrientation;Z)V", "effectParams", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams;", "(Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams;)V", "getEffectTypeId", "()Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;", "setEffectTypeId", "(Lcom/samsung/android/vexfwk/Bokeheffect/BokehEffectType;)V", "getEffectLevel", "()I", "setEffectLevel", "(I)V", "getReLightLevel", "setReLightLevel", "getImageOrientation", "()Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "setImageOrientation", "(Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "getSaveAsFlip", "()Z", "setSaveAsFlip", "(Z)V", "convertToVexFwkBokehEffectParams", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkBokehEffectParamsV1 implements Parcelable {
    private int effectLevel;
    private BokehEffectType effectTypeId;
    private VexFwkOrientation imageOrientation;
    private int reLightLevel;
    private boolean saveAsFlip;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkBokehEffectParamsV1> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParamsV1$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParamsV1;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkBokehEffectParamsV1> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(5));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkBokehEffectParamsV1> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBokehEffectParamsV1 createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkBokehEffectParamsV1(BokehEffectType.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), VexFwkOrientation.valueOf(parcel.readString()), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkBokehEffectParamsV1[] newArray(int i11) {
            return new VexFwkBokehEffectParamsV1[i11];
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkOrientation.values().length];
            try {
                iArr[VexFwkOrientation.ORIENTATION_ROTATE_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VexFwkOrientation.ORIENTATION_ROTATE_90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VexFwkOrientation.ORIENTATION_ROTATE_180.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VexFwkOrientation.ORIENTATION_ROTATE_270.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VexFwkBokehEffectParamsV1(BokehEffectType effectTypeId, int i11, int i12, VexFwkOrientation imageOrientation, boolean z9) {
        AbstractC6405j.m14278f(effectTypeId, "effectTypeId");
        AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
        this.effectTypeId = effectTypeId;
        this.effectLevel = i11;
        this.reLightLevel = i12;
        this.imageOrientation = imageOrientation;
        this.saveAsFlip = z9;
    }

    public final VexFwkBokehEffectParams convertToVexFwkBokehEffectParams() {
        int i11;
        BokehEffectType bokehEffectType = this.effectTypeId;
        int i12 = this.effectLevel;
        int i13 = WhenMappings.$EnumSwitchMapping$0[this.imageOrientation.ordinal()];
        if (i13 == 1) {
            i11 = 270;
        } else if (i13 == 2) {
            i11 = 0;
        } else if (i13 == 3) {
            i11 = 90;
        } else {
            if (i13 != 4) {
                throw new C0436e0(7);
            }
            i11 = 180;
        }
        boolean z9 = this.saveAsFlip;
        return new VexFwkBokehEffectParams(bokehEffectType, i12, i11, z9 ? 1 : 0, this.reLightLevel);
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

    public final VexFwkOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    public final int getReLightLevel() {
        return this.reLightLevel;
    }

    public final boolean getSaveAsFlip() {
        return this.saveAsFlip;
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

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.effectTypeId.name());
        dest.writeInt(this.effectLevel);
        dest.writeInt(this.reLightLevel);
        dest.writeString(this.imageOrientation.name());
        dest.writeInt(this.saveAsFlip ? 1 : 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VexFwkBokehEffectParamsV1(VexFwkBokehEffectParams effectParams) {
        VexFwkOrientation vexFwkOrientation;
        AbstractC6405j.m14278f(effectParams, "effectParams");
        BokehEffectType effectTypeId = effectParams.getEffectTypeId();
        int effectLevel = effectParams.getEffectLevel();
        int reLightLevel = effectParams.getReLightLevel();
        int imageOrientation = effectParams.getImageOrientation();
        if (imageOrientation == 0) {
            vexFwkOrientation = VexFwkOrientation.ORIENTATION_ROTATE_90;
        } else if (imageOrientation == 90) {
            vexFwkOrientation = VexFwkOrientation.ORIENTATION_ROTATE_180;
        } else if (imageOrientation == 180) {
            vexFwkOrientation = VexFwkOrientation.ORIENTATION_ROTATE_270;
        } else if (imageOrientation == 270) {
            vexFwkOrientation = VexFwkOrientation.ORIENTATION_ROTATE_0;
        } else {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(effectParams.getImageOrientation(), "Not supported image orientation "));
        }
        this(effectTypeId, effectLevel, reLightLevel, vexFwkOrientation, effectParams.getSaveAsFlip() == 1);
    }
}
