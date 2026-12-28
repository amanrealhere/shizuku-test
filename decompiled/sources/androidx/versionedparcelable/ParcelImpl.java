package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p317n6.C7493c;
import p317n6.InterfaceC7494d;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C5069p(29);

    /* JADX INFO: renamed from: a */
    public final InterfaceC7494d f3332a;

    public ParcelImpl(Parcel parcel) {
        this.f3332a = new C7493c(parcel).m16041g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        new C7493c(parcel).m16044j(this.f3332a);
    }
}
