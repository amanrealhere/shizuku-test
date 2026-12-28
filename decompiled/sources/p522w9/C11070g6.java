package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.g6 */
/* JADX INFO: loaded from: classes.dex */
public final class C11070g6 extends AbstractC5365a {
    public static final Parcelable.Creator<C11070g6> CREATOR = new C10949a(14);

    /* JADX INFO: renamed from: a */
    public C11130ja f43866a;

    /* JADX INFO: renamed from: b */
    public String f43867b;

    /* JADX INFO: renamed from: c */
    public String f43868c;

    /* JADX INFO: renamed from: d */
    public C11113ib[] f43869d;

    /* JADX INFO: renamed from: e */
    public C11110i8[] f43870e;

    /* JADX INFO: renamed from: f */
    public String[] f43871f;

    /* JADX INFO: renamed from: s */
    public C11010d3[] f43872s;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20477a(parcel, 2, this.f43866a, i11);
        AbstractC11178m1.m20478b(parcel, this.f43867b, 3);
        AbstractC11178m1.m20478b(parcel, this.f43868c, 4);
        AbstractC11178m1.m20480d(parcel, 5, this.f43869d, i11);
        AbstractC11178m1.m20480d(parcel, 6, this.f43870e, i11);
        AbstractC11178m1.m20479c(parcel, 7, this.f43871f);
        AbstractC11178m1.m20480d(parcel, 8, this.f43872s, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
