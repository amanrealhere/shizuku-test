package p172g9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p168g5.C5069p;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: g9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5107j extends AbstractC5365a {
    public static final Parcelable.Creator<C5107j> CREATOR = new C5069p(6);

    /* JADX INFO: renamed from: a */
    public final int f24010a;

    /* JADX INFO: renamed from: b */
    public List f24011b;

    public C5107j(int i11, List list) {
        this.f24010a = i11;
        this.f24011b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f24010a);
        AbstractC11178m1.m20481e(parcel, this.f24011b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
