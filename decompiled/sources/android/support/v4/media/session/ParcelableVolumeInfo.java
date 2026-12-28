package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C0279a(3);

    /* JADX INFO: renamed from: a */
    public int f833a;

    /* JADX INFO: renamed from: b */
    public int f834b;

    /* JADX INFO: renamed from: c */
    public int f835c;

    /* JADX INFO: renamed from: d */
    public int f836d;

    /* JADX INFO: renamed from: e */
    public int f837e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f833a);
        parcel.writeInt(this.f835c);
        parcel.writeInt(this.f836d);
        parcel.writeInt(this.f837e);
        parcel.writeInt(this.f834b);
    }
}
