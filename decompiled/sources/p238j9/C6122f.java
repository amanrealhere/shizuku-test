package p238j9;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: j9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6122f extends AbstractC5365a {
    public static final Parcelable.Creator<C6122f> CREATOR = new C5069p(19);

    /* JADX INFO: renamed from: a */
    public final int f27232a;

    /* JADX INFO: renamed from: b */
    public final int f27233b;

    /* JADX INFO: renamed from: c */
    public final Long f27234c;

    /* JADX INFO: renamed from: d */
    public final Long f27235d;

    /* JADX INFO: renamed from: e */
    public final int f27236e;

    /* JADX INFO: renamed from: f */
    public final C6121e f27237f;

    public C6122f(int i11, int i12, Long l11, Long l12, int i13) {
        this.f27232a = i11;
        this.f27233b = i12;
        this.f27234c = l11;
        this.f27235d = l12;
        this.f27236e = i13;
        this.f27237f = (l11 == null || l12 == null || l12.longValue() == 0) ? null : new C6121e(l11.longValue(), l12.longValue());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f27232a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f27233b);
        Long l11 = this.f27234c;
        if (l11 != null) {
            AbstractC11178m1.m20484h(parcel, 3, 8);
            parcel.writeLong(l11.longValue());
        }
        Long l12 = this.f27235d;
        if (l12 != null) {
            AbstractC11178m1.m20484h(parcel, 4, 8);
            parcel.writeLong(l12.longValue());
        }
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeInt(this.f27236e);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
