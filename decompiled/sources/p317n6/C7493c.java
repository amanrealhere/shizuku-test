package p317n6;

import android.os.Parcel;
import android.util.SparseIntArray;
import p004a3.AbstractC0073a;
import p600z.C12935e;

/* JADX INFO: renamed from: n6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7493c extends AbstractC7492b {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f31340d;

    /* JADX INFO: renamed from: e */
    public final Parcel f31341e;

    /* JADX INFO: renamed from: f */
    public final int f31342f;

    /* JADX INFO: renamed from: g */
    public final int f31343g;

    /* JADX INFO: renamed from: h */
    public final String f31344h;

    /* JADX INFO: renamed from: i */
    public int f31345i;

    /* JADX INFO: renamed from: j */
    public int f31346j;

    /* JADX INFO: renamed from: k */
    public int f31347k;

    public C7493c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C12935e(0), new C12935e(0), new C12935e(0));
    }

    @Override // p317n6.AbstractC7492b
    /* JADX INFO: renamed from: a */
    public final C7493c mo16035a() {
        Parcel parcel = this.f31341e;
        int iDataPosition = parcel.dataPosition();
        int i11 = this.f31346j;
        if (i11 == this.f31342f) {
            i11 = this.f31343g;
        }
        return new C7493c(parcel, iDataPosition, i11, AbstractC0073a.m167s(new StringBuilder(), this.f31344h, "  "), this.f31337a, this.f31338b, this.f31339c);
    }

    @Override // p317n6.AbstractC7492b
    /* JADX INFO: renamed from: e */
    public final boolean mo16039e(int i11) {
        while (this.f31346j < this.f31343g) {
            int i12 = this.f31347k;
            if (i12 == i11) {
                return true;
            }
            if (String.valueOf(i12).compareTo(String.valueOf(i11)) > 0) {
                return false;
            }
            int i13 = this.f31346j;
            Parcel parcel = this.f31341e;
            parcel.setDataPosition(i13);
            int i14 = parcel.readInt();
            this.f31347k = parcel.readInt();
            this.f31346j += i14;
        }
        return this.f31347k == i11;
    }

    @Override // p317n6.AbstractC7492b
    /* JADX INFO: renamed from: h */
    public final void mo16042h(int i11) {
        int i12 = this.f31345i;
        SparseIntArray sparseIntArray = this.f31340d;
        Parcel parcel = this.f31341e;
        if (i12 >= 0) {
            int i13 = sparseIntArray.get(i12);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i13);
            parcel.writeInt(iDataPosition - i13);
            parcel.setDataPosition(iDataPosition);
        }
        this.f31345i = i11;
        sparseIntArray.put(i11, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i11);
    }

    public C7493c(Parcel parcel, int i11, int i12, String str, C12935e c12935e, C12935e c12935e2, C12935e c12935e3) {
        super(c12935e, c12935e2, c12935e3);
        this.f31340d = new SparseIntArray();
        this.f31345i = -1;
        this.f31347k = -1;
        this.f31341e = parcel;
        this.f31342f = i11;
        this.f31343g = i12;
        this.f31346j = i11;
        this.f31344h = str;
    }
}
