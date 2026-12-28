package ba;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;
import p088d9.C3971a;
import p172g9.C5112o;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: ba.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1091g extends AbstractC5365a {
    public static final Parcelable.Creator<C1091g> CREATOR = new C0181f(21);

    /* JADX INFO: renamed from: a */
    public final int f4863a;

    /* JADX INFO: renamed from: b */
    public final C3971a f4864b;

    /* JADX INFO: renamed from: c */
    public final C5112o f4865c;

    public C1091g(int i11, C3971a c3971a, C5112o c5112o) {
        this.f4863a = i11;
        this.f4864b = c3971a;
        this.f4865c = c5112o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f4863a);
        AbstractC11178m1.m20477a(parcel, 2, this.f4864b, i11);
        AbstractC11178m1.m20477a(parcel, 3, this.f4865c, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
