package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.e4 */
/* JADX INFO: loaded from: classes.dex */
public final class C11030e4 extends AbstractC5365a {
    public static final Parcelable.Creator<C11030e4> CREATOR = new C10949a(11);

    /* JADX INFO: renamed from: H */
    public String f43797H;

    /* JADX INFO: renamed from: a */
    public int f43798a;

    /* JADX INFO: renamed from: b */
    public int f43799b;

    /* JADX INFO: renamed from: c */
    public int f43800c;

    /* JADX INFO: renamed from: d */
    public int f43801d;

    /* JADX INFO: renamed from: e */
    public int f43802e;

    /* JADX INFO: renamed from: f */
    public int f43803f;

    /* JADX INFO: renamed from: s */
    public boolean f43804s;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f43798a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        int i13 = this.f43799b;
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(i13);
        int i14 = this.f43800c;
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(i14);
        int i15 = this.f43801d;
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(i15);
        int i16 = this.f43802e;
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeInt(i16);
        int i17 = this.f43803f;
        AbstractC11178m1.m20484h(parcel, 7, 4);
        parcel.writeInt(i17);
        boolean z9 = this.f43804s;
        AbstractC11178m1.m20484h(parcel, 8, 4);
        parcel.writeInt(z9 ? 1 : 0);
        AbstractC11178m1.m20478b(parcel, this.f43797H, 9);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
