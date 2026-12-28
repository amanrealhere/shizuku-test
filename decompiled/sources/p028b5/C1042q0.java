package p028b5;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1042q0 implements Comparable, Parcelable {
    public static final Parcelable.Creator<C1042q0> CREATOR = new C0181f(16);

    /* JADX INFO: renamed from: d */
    public static final String f4645d;

    /* JADX INFO: renamed from: e */
    public static final String f4646e;

    /* JADX INFO: renamed from: f */
    public static final String f4647f;

    /* JADX INFO: renamed from: a */
    public final int f4648a;

    /* JADX INFO: renamed from: b */
    public final int f4649b;

    /* JADX INFO: renamed from: c */
    public final int f4650c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4645d = Integer.toString(0, 36);
        f4646e = Integer.toString(1, 36);
        f4647f = Integer.toString(2, 36);
    }

    public C1042q0(int i11, int i12, int i13) {
        this.f4648a = i11;
        this.f4649b = i12;
        this.f4650c = i13;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1042q0 c1042q0 = (C1042q0) obj;
        int i11 = this.f4648a - c1042q0.f4648a;
        return (i11 == 0 && (i11 = this.f4649b - c1042q0.f4649b) == 0) ? this.f4650c - c1042q0.f4650c : i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1042q0.class == obj.getClass()) {
            C1042q0 c1042q0 = (C1042q0) obj;
            if (this.f4648a == c1042q0.f4648a && this.f4649b == c1042q0.f4649b && this.f4650c == c1042q0.f4650c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f4648a * 31) + this.f4649b) * 31) + this.f4650c;
    }

    public final String toString() {
        return this.f4648a + "." + this.f4649b + "." + this.f4650c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f4648a);
        parcel.writeInt(this.f4649b);
        parcel.writeInt(this.f4650c);
    }

    public C1042q0(Parcel parcel) {
        this.f4648a = parcel.readInt();
        this.f4649b = parcel.readInt();
        this.f4650c = parcel.readInt();
    }
}
