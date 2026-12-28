package p206i0;

import android.os.Parcel;
import android.os.Parcelable;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: i0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5554f implements Parcelable {
    public static final Parcelable.Creator<C5554f> CREATOR = new C5552e();

    /* JADX INFO: renamed from: a */
    public final int f25446a;

    public C5554f(int i11) {
        this.f25446a = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5554f) && this.f25446a == ((C5554f) obj).f25446a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25446a);
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("DefaultLazyKey(index="), this.f25446a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f25446a);
    }
}
