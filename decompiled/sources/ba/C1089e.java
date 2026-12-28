package ba;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p010a9.C0181f;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: ba.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1089e extends AbstractC5365a {
    public static final Parcelable.Creator<C1089e> CREATOR = new C0181f(19);

    /* JADX INFO: renamed from: a */
    public final List f4859a;

    /* JADX INFO: renamed from: b */
    public final String f4860b;

    public C1089e(String str, ArrayList arrayList) {
        this.f4859a = arrayList;
        this.f4860b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        List<String> list = this.f4859a;
        if (list != null) {
            int iM20482f2 = AbstractC11178m1.m20482f(parcel, 1);
            parcel.writeStringList(list);
            AbstractC11178m1.m20483g(parcel, iM20482f2);
        }
        AbstractC11178m1.m20478b(parcel, this.f4860b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
