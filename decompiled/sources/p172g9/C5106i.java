package p172g9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.i */
/* JADX INFO: loaded from: classes.dex */
public final class C5106i extends AbstractC5365a {
    public static final Parcelable.Creator<C5106i> CREATOR = new C5069p(10);

    /* JADX INFO: renamed from: a */
    public final int f24005a;

    /* JADX INFO: renamed from: b */
    public final boolean f24006b;

    /* JADX INFO: renamed from: c */
    public final boolean f24007c;

    /* JADX INFO: renamed from: d */
    public final int f24008d;

    /* JADX INFO: renamed from: e */
    public final int f24009e;

    public C5106i(int i11, int i12, int i13, boolean z9, boolean z11) {
        this.f24005a = i11;
        this.f24006b = z9;
        this.f24007c = z11;
        this.f24008d = i12;
        this.f24009e = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f24005a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f24006b ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f24007c ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f24008d);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f24009e);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
