package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;

/* JADX INFO: renamed from: androidx.fragment.app.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0465l1 implements Parcelable {
    public static final Parcelable.Creator<C0465l1> CREATOR = new C0181f(11);

    /* JADX INFO: renamed from: H */
    public final boolean f1959H;

    /* JADX INFO: renamed from: L */
    public final boolean f1960L;

    /* JADX INFO: renamed from: M */
    public final boolean f1961M;

    /* JADX INFO: renamed from: Q */
    public final boolean f1962Q;

    /* JADX INFO: renamed from: V1 */
    public final boolean f1963V1;

    /* JADX INFO: renamed from: X */
    public final int f1964X;

    /* JADX INFO: renamed from: Y */
    public final String f1965Y;

    /* JADX INFO: renamed from: Z */
    public final int f1966Z;

    /* JADX INFO: renamed from: a */
    public final String f1967a;

    /* JADX INFO: renamed from: b */
    public final String f1968b;

    /* JADX INFO: renamed from: c */
    public final boolean f1969c;

    /* JADX INFO: renamed from: d */
    public final boolean f1970d;

    /* JADX INFO: renamed from: e */
    public final int f1971e;

    /* JADX INFO: renamed from: f */
    public final int f1972f;

    /* JADX INFO: renamed from: s */
    public final String f1973s;

    public C0465l1(Fragment fragment) {
        this.f1967a = fragment.getClass().getName();
        this.f1968b = fragment.mWho;
        this.f1969c = fragment.mFromLayout;
        this.f1970d = fragment.mInDynamicContainer;
        this.f1971e = fragment.mFragmentId;
        this.f1972f = fragment.mContainerId;
        this.f1973s = fragment.mTag;
        this.f1959H = fragment.mRetainInstance;
        this.f1960L = fragment.mRemoving;
        this.f1961M = fragment.mDetached;
        this.f1962Q = fragment.mHidden;
        this.f1964X = fragment.mMaxState.ordinal();
        this.f1965Y = fragment.mTargetWho;
        this.f1966Z = fragment.mTargetRequestCode;
        this.f1963V1 = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f1967a);
        sb2.append(" (");
        sb2.append(this.f1968b);
        sb2.append(")}:");
        if (this.f1969c) {
            sb2.append(" fromLayout");
        }
        if (this.f1970d) {
            sb2.append(" dynamicContainer");
        }
        int i11 = this.f1972f;
        if (i11 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i11));
        }
        String str = this.f1973s;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f1959H) {
            sb2.append(" retainInstance");
        }
        if (this.f1960L) {
            sb2.append(" removing");
        }
        if (this.f1961M) {
            sb2.append(" detached");
        }
        if (this.f1962Q) {
            sb2.append(" hidden");
        }
        String str2 = this.f1965Y;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f1966Z);
        }
        if (this.f1963V1) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f1967a);
        parcel.writeString(this.f1968b);
        parcel.writeInt(this.f1969c ? 1 : 0);
        parcel.writeInt(this.f1970d ? 1 : 0);
        parcel.writeInt(this.f1971e);
        parcel.writeInt(this.f1972f);
        parcel.writeString(this.f1973s);
        parcel.writeInt(this.f1959H ? 1 : 0);
        parcel.writeInt(this.f1960L ? 1 : 0);
        parcel.writeInt(this.f1961M ? 1 : 0);
        parcel.writeInt(this.f1962Q ? 1 : 0);
        parcel.writeInt(this.f1964X);
        parcel.writeString(this.f1965Y);
        parcel.writeInt(this.f1966Z);
        parcel.writeInt(this.f1963V1 ? 1 : 0);
    }

    public C0465l1(Parcel parcel) {
        this.f1967a = parcel.readString();
        this.f1968b = parcel.readString();
        this.f1969c = parcel.readInt() != 0;
        this.f1970d = parcel.readInt() != 0;
        this.f1971e = parcel.readInt();
        this.f1972f = parcel.readInt();
        this.f1973s = parcel.readString();
        this.f1959H = parcel.readInt() != 0;
        this.f1960L = parcel.readInt() != 0;
        this.f1961M = parcel.readInt() != 0;
        this.f1962Q = parcel.readInt() != 0;
        this.f1964X = parcel.readInt();
        this.f1965Y = parcel.readString();
        this.f1966Z = parcel.readInt();
        this.f1963V1 = parcel.readInt() != 0;
    }
}
