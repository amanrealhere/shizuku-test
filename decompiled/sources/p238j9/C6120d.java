package p238j9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: j9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6120d extends AbstractC5365a {
    public static final Parcelable.Creator<C6120d> CREATOR = new C5069p(18);

    /* JADX INFO: renamed from: a */
    public final int f27228a;

    /* JADX INFO: renamed from: b */
    public final boolean f27229b;

    public C6120d(int i11, boolean z9) {
        this.f27228a = i11;
        this.f27229b = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f27228a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f27229b ? 1 : 0);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
