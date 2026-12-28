package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C11010d3 extends AbstractC5365a {
    public static final Parcelable.Creator<C11010d3> CREATOR = new C10949a(9);

    /* JADX INFO: renamed from: a */
    public int f43779a;

    /* JADX INFO: renamed from: b */
    public String[] f43780b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f43779a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20479c(parcel, 3, this.f43780b);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
