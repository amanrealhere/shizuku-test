package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.yb */
/* JADX INFO: loaded from: classes.dex */
public final class C12738yb extends AbstractC5365a {
    public static final Parcelable.Creator<C12738yb> CREATOR = new C12317b3(3);

    /* JADX INFO: renamed from: a */
    public final String f47172a;

    public C12738yb(String str) {
        this.f47172a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47172a, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
