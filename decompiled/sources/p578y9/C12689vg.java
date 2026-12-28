package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.vg */
/* JADX INFO: loaded from: classes.dex */
public final class C12689vg extends AbstractC5365a {
    public static final Parcelable.Creator<C12689vg> CREATOR = new C12317b3(8);

    /* JADX INFO: renamed from: a */
    public final String f47109a;

    /* JADX INFO: renamed from: b */
    public final List f47110b;

    public C12689vg(String str, ArrayList arrayList) {
        this.f47109a = str;
        this.f47110b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47109a, 1);
        AbstractC11178m1.m20481e(parcel, this.f47110b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
