package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.hh */
/* JADX INFO: loaded from: classes.dex */
public final class C11100hh extends AbstractC5365a {
    public static final Parcelable.Creator<C11100hh> CREATOR = new C10949a(21);

    /* JADX INFO: renamed from: a */
    public final double f43906a;

    /* JADX INFO: renamed from: b */
    public final double f43907b;

    public C11100hh(double d11, double d12) {
        this.f43906a = d11;
        this.f43907b = d12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 8);
        parcel.writeDouble(this.f43906a);
        AbstractC11178m1.m20484h(parcel, 2, 8);
        parcel.writeDouble(this.f43907b);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
