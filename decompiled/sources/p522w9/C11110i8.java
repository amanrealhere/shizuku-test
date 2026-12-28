package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.i8 */
/* JADX INFO: loaded from: classes.dex */
public final class C11110i8 extends AbstractC5365a {
    public static final Parcelable.Creator<C11110i8> CREATOR = new C10949a(0);

    /* JADX INFO: renamed from: a */
    public int f43920a;

    /* JADX INFO: renamed from: b */
    public String f43921b;

    /* JADX INFO: renamed from: c */
    public String f43922c;

    /* JADX INFO: renamed from: d */
    public String f43923d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f43920a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20478b(parcel, this.f43921b, 3);
        AbstractC11178m1.m20478b(parcel, this.f43922c, 4);
        AbstractC11178m1.m20478b(parcel, this.f43923d, 5);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
