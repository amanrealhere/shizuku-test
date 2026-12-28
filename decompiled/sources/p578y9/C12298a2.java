package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C12298a2 extends AbstractC5365a {
    public static final Parcelable.Creator<C12298a2> CREATOR = new C12317b3(0);

    /* JADX INFO: renamed from: a */
    public final int f46600a;

    /* JADX INFO: renamed from: b */
    public final int f46601b;

    /* JADX INFO: renamed from: c */
    public final int f46602c;

    /* JADX INFO: renamed from: d */
    public final int f46603d;

    /* JADX INFO: renamed from: e */
    public final float f46604e;

    public C12298a2(float f11, int i11, int i12, int i13, int i14) {
        this.f46600a = i11;
        this.f46601b = i12;
        this.f46602c = i13;
        this.f46603d = i14;
        this.f46604e = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f46600a);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f46601b);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f46602c);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f46603d);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeFloat(this.f46604e);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
