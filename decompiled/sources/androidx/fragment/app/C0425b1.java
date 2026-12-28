package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;

/* JADX INFO: renamed from: androidx.fragment.app.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0425b1 implements Parcelable {
    public static final Parcelable.Creator<C0425b1> CREATOR = new C0181f(9);

    /* JADX INFO: renamed from: a */
    public String f1817a;

    /* JADX INFO: renamed from: b */
    public int f1818b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f1817a);
        parcel.writeInt(this.f1818b);
    }
}
