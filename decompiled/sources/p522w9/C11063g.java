package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C11063g extends AbstractC5365a {
    public static final Parcelable.Creator<C11063g> CREATOR = new C10949a(8);

    /* JADX INFO: renamed from: a */
    public final int f43851a;

    /* JADX INFO: renamed from: b */
    public final int f43852b;

    /* JADX INFO: renamed from: c */
    public final int f43853c;

    /* JADX INFO: renamed from: d */
    public final long f43854d;

    /* JADX INFO: renamed from: e */
    public final int f43855e;

    public C11063g(int i11, int i12, int i13, long j11, int i14) {
        this.f43851a = i11;
        this.f43852b = i12;
        this.f43853c = i13;
        this.f43854d = j11;
        this.f43855e = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f43851a);
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(this.f43852b);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeInt(this.f43853c);
        AbstractC11178m1.m20484h(parcel, 5, 8);
        parcel.writeLong(this.f43854d);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeInt(this.f43855e);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
