package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: a9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0184i implements Parcelable {
    public static final Parcelable.Creator<C0184i> CREATOR = new C0181f(1);

    /* JADX INFO: renamed from: a */
    public int f555a;

    /* JADX INFO: renamed from: b */
    public int f556b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
        sb2.append(this.f555a);
        sb2.append(", mAnchorOffset=");
        return AbstractC0073a.m166r(sb2, this.f556b, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f555a);
        parcel.writeInt(this.f556b);
    }
}
