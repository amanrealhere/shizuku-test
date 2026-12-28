package p367p5;

import android.os.Parcel;
import android.os.Parcelable;
import p318n7.C7495a;

/* JADX INFO: renamed from: p5.r */
/* JADX INFO: loaded from: classes.dex */
public final class C8157r implements Parcelable {
    public static final Parcelable.Creator<C8157r> CREATOR = new C7495a(17);

    /* JADX INFO: renamed from: a */
    public int f34491a;

    /* JADX INFO: renamed from: b */
    public int f34492b;

    /* JADX INFO: renamed from: c */
    public boolean f34493c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f34491a);
        parcel.writeInt(this.f34492b);
        parcel.writeInt(this.f34493c ? 1 : 0);
    }
}
