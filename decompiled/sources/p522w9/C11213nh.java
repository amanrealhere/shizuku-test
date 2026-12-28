package p522w9;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.nh */
/* JADX INFO: loaded from: classes.dex */
public final class C11213nh extends AbstractC5365a {
    public static final Parcelable.Creator<C11213nh> CREATOR = new C10949a(15);

    /* JADX INFO: renamed from: H */
    public final C11137jh f44048H;

    /* JADX INFO: renamed from: L */
    public final C11156kh f44049L;

    /* JADX INFO: renamed from: M */
    public final C11194mh f44050M;

    /* JADX INFO: renamed from: Q */
    public final C11175lh f44051Q;

    /* JADX INFO: renamed from: V1 */
    public final C11062fh f44052V1;

    /* JADX INFO: renamed from: X */
    public final C11100hh f44053X;

    /* JADX INFO: renamed from: Y */
    public final C11024dh f44054Y;

    /* JADX INFO: renamed from: Z */
    public final C11043eh f44055Z;

    /* JADX INFO: renamed from: a */
    public final int f44056a;

    /* JADX INFO: renamed from: b */
    public final String f44057b;

    /* JADX INFO: renamed from: c */
    public final String f44058c;

    /* JADX INFO: renamed from: d */
    public final byte[] f44059d;

    /* JADX INFO: renamed from: e */
    public final Point[] f44060e;

    /* JADX INFO: renamed from: f */
    public final int f44061f;

    /* JADX INFO: renamed from: s */
    public final C11081gh f44062s;

    public C11213nh(int i11, String str, String str2, byte[] bArr, Point[] pointArr, int i12, C11081gh c11081gh, C11137jh c11137jh, C11156kh c11156kh, C11194mh c11194mh, C11175lh c11175lh, C11100hh c11100hh, C11024dh c11024dh, C11043eh c11043eh, C11062fh c11062fh) {
        this.f44056a = i11;
        this.f44057b = str;
        this.f44058c = str2;
        this.f44059d = bArr;
        this.f44060e = pointArr;
        this.f44061f = i12;
        this.f44062s = c11081gh;
        this.f44048H = c11137jh;
        this.f44049L = c11156kh;
        this.f44050M = c11194mh;
        this.f44051Q = c11175lh;
        this.f44053X = c11100hh;
        this.f44054Y = c11024dh;
        this.f44055Z = c11043eh;
        this.f44052V1 = c11062fh;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f44056a);
        AbstractC11178m1.m20478b(parcel, this.f44057b, 2);
        AbstractC11178m1.m20478b(parcel, this.f44058c, 3);
        byte[] bArr = this.f44059d;
        if (bArr != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 4);
            parcel.writeByteArray(bArr);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20480d(parcel, 5, this.f44060e, i11);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeInt(this.f44061f);
        AbstractC11178m1.m20477a(parcel, 7, this.f44062s, i11);
        AbstractC11178m1.m20477a(parcel, 8, this.f44048H, i11);
        AbstractC11178m1.m20477a(parcel, 9, this.f44049L, i11);
        AbstractC11178m1.m20477a(parcel, 10, this.f44050M, i11);
        AbstractC11178m1.m20477a(parcel, 11, this.f44051Q, i11);
        AbstractC11178m1.m20477a(parcel, 12, this.f44053X, i11);
        AbstractC11178m1.m20477a(parcel, 13, this.f44054Y, i11);
        AbstractC11178m1.m20477a(parcel, 14, this.f44055Z, i11);
        AbstractC11178m1.m20477a(parcel, 15, this.f44052V1, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
