package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7500f implements Parcelable {
    public static final Parcelable.Creator<C7500f> CREATOR = new C7495a(4);

    /* JADX INFO: renamed from: a */
    public final String f31354a;

    /* JADX INFO: renamed from: b */
    public final int f31355b;

    public C7500f(String str, int i11) {
        this.f31354a = str;
        this.f31355b = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7500f)) {
            return false;
        }
        C7500f c7500f = (C7500f) obj;
        return AbstractC6405j.m14274b(this.f31354a, c7500f.f31354a) && this.f31355b == c7500f.f31355b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31355b) + (this.f31354a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParcelableInterruptRequest(id=");
        sb2.append(this.f31354a);
        sb2.append(", stopReason=");
        return AbstractC0073a.m166r(sb2, this.f31355b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC6405j.m14278f(parcel, "parcel");
        parcel.writeString(this.f31354a);
        parcel.writeInt(this.f31355b);
    }
}
