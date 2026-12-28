package p172g9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5104g extends AbstractC5365a {
    public static final Parcelable.Creator<C5104g> CREATOR = new C5069p(7);

    /* JADX INFO: renamed from: H */
    public final int f23993H;

    /* JADX INFO: renamed from: L */
    public final int f23994L;

    /* JADX INFO: renamed from: a */
    public final int f23995a;

    /* JADX INFO: renamed from: b */
    public final int f23996b;

    /* JADX INFO: renamed from: c */
    public final int f23997c;

    /* JADX INFO: renamed from: d */
    public final long f23998d;

    /* JADX INFO: renamed from: e */
    public final long f23999e;

    /* JADX INFO: renamed from: f */
    public final String f24000f;

    /* JADX INFO: renamed from: s */
    public final String f24001s;

    public C5104g(int i11, int i12, int i13, long j11, long j12, String str, String str2, int i14, int i15) {
        this.f23995a = i11;
        this.f23996b = i12;
        this.f23997c = i13;
        this.f23998d = j11;
        this.f23999e = j12;
        this.f24000f = str;
        this.f24001s = str2;
        this.f23993H = i14;
        this.f23994L = i15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f23995a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f23996b);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f23997c);
        AbstractC11178m1.m20484h(parcel, 4, 8);
        parcel.writeLong(this.f23998d);
        AbstractC11178m1.m20484h(parcel, 5, 8);
        parcel.writeLong(this.f23999e);
        AbstractC11178m1.m20478b(parcel, this.f24000f, 6);
        AbstractC11178m1.m20478b(parcel, this.f24001s, 7);
        AbstractC11178m1.m20484h(parcel, 8, 4);
        parcel.writeInt(this.f23993H);
        AbstractC11178m1.m20484h(parcel, 9, 4);
        parcel.writeInt(this.f23994L);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
