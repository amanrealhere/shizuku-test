package p318n7;

import android.app.Notification;
import android.os.Parcel;
import android.os.Parcelable;
import p606z6.C13050n;

/* JADX INFO: renamed from: n7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7499e implements Parcelable {
    public static final Parcelable.Creator<C7499e> CREATOR = new C7495a(3);

    /* JADX INFO: renamed from: a */
    public final String f31352a;

    /* JADX INFO: renamed from: b */
    public final C13050n f31353b;

    public C7499e(Parcel parcel) {
        this.f31352a = parcel.readString();
        this.f31353b = new C13050n(parcel.readInt(), (Notification) parcel.readParcelable(C7499e.class.getClassLoader()), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f31352a);
        C13050n c13050n = this.f31353b;
        parcel.writeInt(c13050n.f48204a);
        parcel.writeInt(c13050n.f48205b);
        parcel.writeParcelable(c13050n.f48206c, i11);
    }
}
