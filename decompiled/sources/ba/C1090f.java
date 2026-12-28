package ba;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;
import p172g9.C5111n;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: ba.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1090f extends AbstractC5365a {
    public static final Parcelable.Creator<C1090f> CREATOR = new C0181f(20);

    /* JADX INFO: renamed from: a */
    public final int f4861a;

    /* JADX INFO: renamed from: b */
    public final C5111n f4862b;

    public C1090f(int i11, C5111n c5111n) {
        this.f4861a = i11;
        this.f4862b = c5111n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f4861a);
        AbstractC11178m1.m20477a(parcel, 2, this.f4862b, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
