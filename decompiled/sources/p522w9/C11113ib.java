package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.ib */
/* JADX INFO: loaded from: classes.dex */
public final class C11113ib extends AbstractC5365a {
    public static final Parcelable.Creator<C11113ib> CREATOR = new C10949a(3);

    /* JADX INFO: renamed from: a */
    public int f43925a;

    /* JADX INFO: renamed from: b */
    public String f43926b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f43925a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20478b(parcel, this.f43926b, 3);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
