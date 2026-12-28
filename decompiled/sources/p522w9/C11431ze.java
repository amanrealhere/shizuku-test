package p522w9;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.ze */
/* JADX INFO: loaded from: classes.dex */
public final class C11431ze extends AbstractC5365a {
    public static final Parcelable.Creator<C11431ze> CREATOR = new C10949a(10);

    /* JADX INFO: renamed from: H */
    public C11038ec f44323H;

    /* JADX INFO: renamed from: L */
    public C11412yd f44324L;

    /* JADX INFO: renamed from: M */
    public C11429zc f44325M;

    /* JADX INFO: renamed from: Q */
    public C11129j9 f44326Q;

    /* JADX INFO: renamed from: V1 */
    public byte[] f44327V1;

    /* JADX INFO: renamed from: X */
    public C11050f5 f44328X;

    /* JADX INFO: renamed from: Y */
    public C11070g6 f44329Y;

    /* JADX INFO: renamed from: Z */
    public C11090h7 f44330Z;

    /* JADX INFO: renamed from: a */
    public int f44331a;

    /* JADX INFO: renamed from: b */
    public String f44332b;

    /* JADX INFO: renamed from: c */
    public String f44333c;

    /* JADX INFO: renamed from: d */
    public int f44334d;

    /* JADX INFO: renamed from: e */
    public Point[] f44335e;

    /* JADX INFO: renamed from: f */
    public C11110i8 f44336f;

    /* JADX INFO: renamed from: h2 */
    public boolean f44337h2;

    /* JADX INFO: renamed from: i2 */
    public double f44338i2;

    /* JADX INFO: renamed from: s */
    public C11113ib f44339s;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f44331a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20478b(parcel, this.f44332b, 3);
        AbstractC11178m1.m20478b(parcel, this.f44333c, 4);
        int i13 = this.f44334d;
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(i13);
        AbstractC11178m1.m20480d(parcel, 6, this.f44335e, i11);
        AbstractC11178m1.m20477a(parcel, 7, this.f44336f, i11);
        AbstractC11178m1.m20477a(parcel, 8, this.f44339s, i11);
        AbstractC11178m1.m20477a(parcel, 9, this.f44323H, i11);
        AbstractC11178m1.m20477a(parcel, 10, this.f44324L, i11);
        AbstractC11178m1.m20477a(parcel, 11, this.f44325M, i11);
        AbstractC11178m1.m20477a(parcel, 12, this.f44326Q, i11);
        AbstractC11178m1.m20477a(parcel, 13, this.f44328X, i11);
        AbstractC11178m1.m20477a(parcel, 14, this.f44329Y, i11);
        AbstractC11178m1.m20477a(parcel, 15, this.f44330Z, i11);
        byte[] bArr = this.f44327V1;
        if (bArr != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 16);
            parcel.writeByteArray(bArr);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        boolean z9 = this.f44337h2;
        AbstractC11178m1.m20484h(parcel, 17, 4);
        parcel.writeInt(z9 ? 1 : 0);
        double d11 = this.f44338i2;
        AbstractC11178m1.m20484h(parcel, 18, 8);
        parcel.writeDouble(d11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
