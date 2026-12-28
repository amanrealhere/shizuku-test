package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import p010a9.C0181f;

/* JADX INFO: renamed from: androidx.fragment.app.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0423b implements Parcelable {
    public static final Parcelable.Creator<C0423b> CREATOR = new C0181f(7);

    /* JADX INFO: renamed from: H */
    public final int f1802H;

    /* JADX INFO: renamed from: L */
    public final CharSequence f1803L;

    /* JADX INFO: renamed from: M */
    public final int f1804M;

    /* JADX INFO: renamed from: Q */
    public final CharSequence f1805Q;

    /* JADX INFO: renamed from: X */
    public final ArrayList f1806X;

    /* JADX INFO: renamed from: Y */
    public final ArrayList f1807Y;

    /* JADX INFO: renamed from: Z */
    public final boolean f1808Z;

    /* JADX INFO: renamed from: a */
    public final int[] f1809a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1810b;

    /* JADX INFO: renamed from: c */
    public final int[] f1811c;

    /* JADX INFO: renamed from: d */
    public final int[] f1812d;

    /* JADX INFO: renamed from: e */
    public final int f1813e;

    /* JADX INFO: renamed from: f */
    public final String f1814f;

    /* JADX INFO: renamed from: s */
    public final int f1815s;

    public C0423b(C0419a c0419a) {
        int size = c0419a.f1777a.size();
        this.f1809a = new int[size * 6];
        if (!c0419a.f1783g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1810b = new ArrayList(size);
        this.f1811c = new int[size];
        this.f1812d = new int[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C0485q1 c0485q1 = (C0485q1) c0419a.f1777a.get(i12);
            int i13 = i11 + 1;
            this.f1809a[i11] = c0485q1.f2049a;
            ArrayList arrayList = this.f1810b;
            Fragment fragment = c0485q1.f2050b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1809a;
            iArr[i13] = c0485q1.f2051c ? 1 : 0;
            iArr[i11 + 2] = c0485q1.f2052d;
            iArr[i11 + 3] = c0485q1.f2053e;
            int i14 = i11 + 5;
            iArr[i11 + 4] = c0485q1.f2054f;
            i11 += 6;
            iArr[i14] = c0485q1.f2055g;
            this.f1811c[i12] = c0485q1.f2056h.ordinal();
            this.f1812d[i12] = c0485q1.f2057i.ordinal();
        }
        this.f1813e = c0419a.f1782f;
        this.f1814f = c0419a.f1785i;
        this.f1815s = c0419a.f1796t;
        this.f1802H = c0419a.f1786j;
        this.f1803L = c0419a.f1787k;
        this.f1804M = c0419a.f1788l;
        this.f1805Q = c0419a.f1789m;
        this.f1806X = c0419a.f1790n;
        this.f1807Y = c0419a.f1791o;
        this.f1808Z = c0419a.f1792p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeIntArray(this.f1809a);
        parcel.writeStringList(this.f1810b);
        parcel.writeIntArray(this.f1811c);
        parcel.writeIntArray(this.f1812d);
        parcel.writeInt(this.f1813e);
        parcel.writeString(this.f1814f);
        parcel.writeInt(this.f1815s);
        parcel.writeInt(this.f1802H);
        TextUtils.writeToParcel(this.f1803L, parcel, 0);
        parcel.writeInt(this.f1804M);
        TextUtils.writeToParcel(this.f1805Q, parcel, 0);
        parcel.writeStringList(this.f1806X);
        parcel.writeStringList(this.f1807Y);
        parcel.writeInt(this.f1808Z ? 1 : 0);
    }

    public C0423b(Parcel parcel) {
        this.f1809a = parcel.createIntArray();
        this.f1810b = parcel.createStringArrayList();
        this.f1811c = parcel.createIntArray();
        this.f1812d = parcel.createIntArray();
        this.f1813e = parcel.readInt();
        this.f1814f = parcel.readString();
        this.f1815s = parcel.readInt();
        this.f1802H = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1803L = (CharSequence) creator.createFromParcel(parcel);
        this.f1804M = parcel.readInt();
        this.f1805Q = (CharSequence) creator.createFromParcel(parcel);
        this.f1806X = parcel.createStringArrayList();
        this.f1807Y = parcel.createStringArrayList();
        this.f1808Z = parcel.readInt() != 0;
    }
}
