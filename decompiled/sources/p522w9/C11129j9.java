package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.j9 */
/* JADX INFO: loaded from: classes.dex */
public final class C11129j9 extends AbstractC5365a {
    public static final Parcelable.Creator<C11129j9> CREATOR = new C10949a(1);

    /* JADX INFO: renamed from: a */
    public double f43955a;

    /* JADX INFO: renamed from: b */
    public double f43956b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        double d11 = this.f43955a;
        AbstractC11178m1.m20484h(parcel, 2, 8);
        parcel.writeDouble(d11);
        double d12 = this.f43956b;
        AbstractC11178m1.m20484h(parcel, 3, 8);
        parcel.writeDouble(d12);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
