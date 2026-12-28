package com.samsung.android.app.sdk.deepsky.contract.suggestion.view;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00018Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0003H\u0016J\b\u0010'\u001a\u00020\u0003H\u0016J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003Jj\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001a\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00069"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "Landroid/os/Parcelable;", "revision", "", "surfaceHash", "", "hostToken", "Landroid/os/IBinder;", "displayId", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "minHeight", "extras", "Landroid/os/Bundle;", "<init>", "(ILjava/lang/String;Landroid/os/IBinder;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/os/Bundle;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getRevision", "()I", "getSurfaceHash", "()Ljava/lang/String;", "getHostToken", "()Landroid/os/IBinder;", "getDisplayId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWidth", "setWidth", "(Ljava/lang/Integer;)V", "getHeight", "setHeight", "getMinHeight", "getExtras", "()Landroid/os/Bundle;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Landroid/os/IBinder;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/os/Bundle;)Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SurfaceViewInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer displayId;
    private final Bundle extras;
    private Integer height;
    private final IBinder hostToken;
    private final Integer minHeight;
    private final int revision;
    private final String surfaceHash;
    private Integer width;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.view.SurfaceViewInfo$CREATOR, reason: from kotlin metadata */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", CaptureRoutineContract.Tool.PARAM_SIZE, "", "(I)[Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/SurfaceViewInfo;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion implements Parcelable.Creator<SurfaceViewInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SurfaceViewInfo createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SurfaceViewInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SurfaceViewInfo[] newArray(int size) {
            return new SurfaceViewInfo[size];
        }
    }

    public SurfaceViewInfo(int i11, String surfaceHash, IBinder iBinder, Integer num, Integer num2, Integer num3, Integer num4, Bundle bundle) {
        AbstractC6405j.m14278f(surfaceHash, "surfaceHash");
        this.revision = i11;
        this.surfaceHash = surfaceHash;
        this.hostToken = iBinder;
        this.displayId = num;
        this.width = num2;
        this.height = num3;
        this.minHeight = num4;
        this.extras = bundle;
    }

    public static /* synthetic */ SurfaceViewInfo copy$default(SurfaceViewInfo surfaceViewInfo, int i11, String str, IBinder iBinder, Integer num, Integer num2, Integer num3, Integer num4, Bundle bundle, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = surfaceViewInfo.revision;
        }
        if ((i12 & 2) != 0) {
            str = surfaceViewInfo.surfaceHash;
        }
        if ((i12 & 4) != 0) {
            iBinder = surfaceViewInfo.hostToken;
        }
        if ((i12 & 8) != 0) {
            num = surfaceViewInfo.displayId;
        }
        if ((i12 & 16) != 0) {
            num2 = surfaceViewInfo.width;
        }
        if ((i12 & 32) != 0) {
            num3 = surfaceViewInfo.height;
        }
        if ((i12 & 64) != 0) {
            num4 = surfaceViewInfo.minHeight;
        }
        if ((i12 & 128) != 0) {
            bundle = surfaceViewInfo.extras;
        }
        Integer num5 = num4;
        Bundle bundle2 = bundle;
        Integer num6 = num2;
        Integer num7 = num3;
        return surfaceViewInfo.copy(i11, str, iBinder, num, num6, num7, num5, bundle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSurfaceHash() {
        return this.surfaceHash;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IBinder getHostToken() {
        return this.hostToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMinHeight() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Bundle getExtras() {
        return this.extras;
    }

    public final SurfaceViewInfo copy(int revision, String surfaceHash, IBinder hostToken, Integer displayId, Integer width, Integer height, Integer minHeight, Bundle extras) {
        AbstractC6405j.m14278f(surfaceHash, "surfaceHash");
        return new SurfaceViewInfo(revision, surfaceHash, hostToken, displayId, width, height, minHeight, extras);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurfaceViewInfo)) {
            return false;
        }
        SurfaceViewInfo surfaceViewInfo = (SurfaceViewInfo) other;
        return this.revision == surfaceViewInfo.revision && AbstractC6405j.m14274b(this.surfaceHash, surfaceViewInfo.surfaceHash) && AbstractC6405j.m14274b(this.hostToken, surfaceViewInfo.hostToken) && AbstractC6405j.m14274b(this.displayId, surfaceViewInfo.displayId) && AbstractC6405j.m14274b(this.width, surfaceViewInfo.width) && AbstractC6405j.m14274b(this.height, surfaceViewInfo.height) && AbstractC6405j.m14274b(this.minHeight, surfaceViewInfo.minHeight) && AbstractC6405j.m14274b(this.extras, surfaceViewInfo.extras);
    }

    public final Integer getDisplayId() {
        return this.displayId;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final IBinder getHostToken() {
        return this.hostToken;
    }

    public final Integer getMinHeight() {
        return this.minHeight;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final String getSurfaceHash() {
        return this.surfaceHash;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(Integer.hashCode(this.revision) * 31, 31, this.surfaceHash);
        IBinder iBinder = this.hostToken;
        int iHashCode = (iM14159c + (iBinder == null ? 0 : iBinder.hashCode())) * 31;
        Integer num = this.displayId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.height;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.minHeight;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Bundle bundle = this.extras;
        return iHashCode5 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        int i11 = this.revision;
        String str = this.surfaceHash;
        IBinder iBinder = this.hostToken;
        Integer num = this.displayId;
        Integer num2 = this.width;
        Integer num3 = this.height;
        Integer num4 = this.minHeight;
        Bundle bundle = this.extras;
        StringBuilder sbM8499p = AbstractC2834b.m8499p("SurfaceViewInfo(revision=", i11, ", surfaceHash=", str, ", hostToken=");
        sbM8499p.append(iBinder);
        sbM8499p.append(", displayId=");
        sbM8499p.append(num);
        sbM8499p.append(", width=");
        sbM8499p.append(num2);
        sbM8499p.append(", height=");
        sbM8499p.append(num3);
        sbM8499p.append(", minHeight=");
        sbM8499p.append(num4);
        sbM8499p.append(", extras=");
        sbM8499p.append(bundle);
        sbM8499p.append(")");
        return sbM8499p.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeInt(this.revision);
        parcel.writeString(this.surfaceHash);
        parcel.writeStrongBinder(this.hostToken);
        parcel.writeValue(this.displayId);
        parcel.writeValue(this.width);
        parcel.writeValue(this.height);
        parcel.writeValue(this.minHeight);
        parcel.writeBundle(this.extras);
    }

    public /* synthetic */ SurfaceViewInfo(int i11, String str, IBinder iBinder, Integer num, Integer num2, Integer num3, Integer num4, Bundle bundle, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 2 : i11, str, (i12 & 4) != 0 ? null : iBinder, (i12 & 8) != 0 ? null : num, (i12 & 16) != 0 ? null : num2, (i12 & 32) != 0 ? null : num3, (i12 & 64) != 0 ? null : num4, (i12 & 128) != 0 ? null : bundle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SurfaceViewInfo(Parcel parcel) {
        AbstractC6405j.m14278f(parcel, "parcel");
        int i11 = parcel.readInt();
        String string = parcel.readString();
        if (string != null) {
            IBinder strongBinder = parcel.readStrongBinder();
            Class cls = Integer.TYPE;
            Object value = parcel.readValue(cls.getClassLoader());
            Integer num = value instanceof Integer ? (Integer) value : null;
            Object value2 = parcel.readValue(cls.getClassLoader());
            Integer num2 = value2 instanceof Integer ? (Integer) value2 : null;
            Object value3 = parcel.readValue(cls.getClassLoader());
            Integer num3 = value3 instanceof Integer ? (Integer) value3 : null;
            Object value4 = parcel.readValue(cls.getClassLoader());
            this(i11, string, strongBinder, num, num2, num3, value4 instanceof Integer ? (Integer) value4 : null, parcel.readBundle(Bundle.class.getClassLoader()));
            return;
        }
        throw new IllegalStateException("surfaceHash is null");
    }
}
