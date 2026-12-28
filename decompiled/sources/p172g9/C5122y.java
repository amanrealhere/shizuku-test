package p172g9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p088d9.C3973c;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.y */
/* JADX INFO: loaded from: classes.dex */
public final class C5122y extends AbstractC5365a {
    public static final Parcelable.Creator<C5122y> CREATOR = new C5069p(11);

    /* JADX INFO: renamed from: a */
    public Bundle f24046a;

    /* JADX INFO: renamed from: b */
    public C3973c[] f24047b;

    /* JADX INFO: renamed from: c */
    public int f24048c;

    /* JADX INFO: renamed from: d */
    public C5098c f24049d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        Bundle bundle = this.f24046a;
        if (bundle != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 1);
            parcel.writeBundle(bundle);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20480d(parcel, 2, this.f24047b, i11);
        int i12 = this.f24048c;
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(i12);
        AbstractC11178m1.m20477a(parcel, 4, this.f24049d, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
