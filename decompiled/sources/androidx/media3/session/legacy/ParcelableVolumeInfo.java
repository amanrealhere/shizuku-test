package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C5069p(3);

    /* JADX INFO: renamed from: a */
    public int f2261a;

    /* JADX INFO: renamed from: b */
    public int f2262b;

    /* JADX INFO: renamed from: c */
    public int f2263c;

    /* JADX INFO: renamed from: d */
    public int f2264d;

    /* JADX INFO: renamed from: e */
    public int f2265e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2261a);
        parcel.writeInt(this.f2263c);
        parcel.writeInt(this.f2264d);
        parcel.writeInt(this.f2265e);
        parcel.writeInt(this.f2262b);
    }
}
