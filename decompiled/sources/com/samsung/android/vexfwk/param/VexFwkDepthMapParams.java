package com.samsung.android.vexfwk.param;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.depthmap.DepthDataType;
import com.samsung.android.vexfwk.depthmap.DepthModeType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDepthMapParams;", "Landroid/os/Parcelable;", "depthMode", "Lcom/samsung/android/vexfwk/depthmap/DepthModeType;", "depthData", "Lcom/samsung/android/vexfwk/depthmap/DepthDataType;", "focalLength", "", "imageOrientation", "Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "<init>", "(Lcom/samsung/android/vexfwk/depthmap/DepthModeType;Lcom/samsung/android/vexfwk/depthmap/DepthDataType;ILcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "getDepthMode", "()Lcom/samsung/android/vexfwk/depthmap/DepthModeType;", "setDepthMode", "(Lcom/samsung/android/vexfwk/depthmap/DepthModeType;)V", "getDepthData", "()Lcom/samsung/android/vexfwk/depthmap/DepthDataType;", "setDepthData", "(Lcom/samsung/android/vexfwk/depthmap/DepthDataType;)V", "getFocalLength", "()I", "setFocalLength", "(I)V", "getImageOrientation", "()Lcom/samsung/android/vexfwk/param/VexFwkOrientation;", "setImageOrientation", "(Lcom/samsung/android/vexfwk/param/VexFwkOrientation;)V", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDepthMapParams implements Parcelable {
    private DepthDataType depthData;
    private DepthModeType depthMode;
    private int focalLength;
    private VexFwkOrientation imageOrientation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkDepthMapParams> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDepthMapParams$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkDepthMapParams;", "<init>", "()V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkDepthMapParams> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(new C2848a(6));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkDepthMapParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDepthMapParams createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new VexFwkDepthMapParams(DepthModeType.valueOf(parcel.readString()), DepthDataType.valueOf(parcel.readString()), parcel.readInt(), VexFwkOrientation.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkDepthMapParams[] newArray(int i11) {
            return new VexFwkDepthMapParams[i11];
        }
    }

    public VexFwkDepthMapParams(DepthModeType depthMode, DepthDataType depthData, int i11, VexFwkOrientation imageOrientation) {
        AbstractC6405j.m14278f(depthMode, "depthMode");
        AbstractC6405j.m14278f(depthData, "depthData");
        AbstractC6405j.m14278f(imageOrientation, "imageOrientation");
        this.depthMode = depthMode;
        this.depthData = depthData;
        this.focalLength = i11;
        this.imageOrientation = imageOrientation;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final DepthDataType getDepthData() {
        return this.depthData;
    }

    public final DepthModeType getDepthMode() {
        return this.depthMode;
    }

    public final int getFocalLength() {
        return this.focalLength;
    }

    public final VexFwkOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    public final void setDepthData(DepthDataType depthDataType) {
        AbstractC6405j.m14278f(depthDataType, "<set-?>");
        this.depthData = depthDataType;
    }

    public final void setDepthMode(DepthModeType depthModeType) {
        AbstractC6405j.m14278f(depthModeType, "<set-?>");
        this.depthMode = depthModeType;
    }

    public final void setFocalLength(int i11) {
        this.focalLength = i11;
    }

    public final void setImageOrientation(VexFwkOrientation vexFwkOrientation) {
        AbstractC6405j.m14278f(vexFwkOrientation, "<set-?>");
        this.imageOrientation = vexFwkOrientation;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.depthMode.name());
        dest.writeString(this.depthData.name());
        dest.writeInt(this.focalLength);
        dest.writeString(this.imageOrientation.name());
    }
}
