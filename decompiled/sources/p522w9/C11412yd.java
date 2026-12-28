package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.yd */
/* JADX INFO: loaded from: classes.dex */
public final class C11412yd extends AbstractC5365a {
    public static final Parcelable.Creator<C11412yd> CREATOR = new C10949a(6);

    /* JADX INFO: renamed from: a */
    public String f44305a;

    /* JADX INFO: renamed from: b */
    public String f44306b;

    /* JADX INFO: renamed from: c */
    public int f44307c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f44305a, 2);
        AbstractC11178m1.m20478b(parcel, this.f44306b, 3);
        int i12 = this.f44307c;
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
