package p259k9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p088d9.C3973c;
import p522w9.AbstractC11159l1;

/* JADX INFO: renamed from: k9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6332e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM20461m = AbstractC11159l1.m20461m(parcel);
        ArrayList arrayListM20453e = null;
        String strM20450b = null;
        boolean zM20455g = false;
        String strM20450b2 = null;
        while (parcel.dataPosition() < iM20461m) {
            int i11 = parcel.readInt();
            char c11 = (char) i11;
            if (c11 == 1) {
                arrayListM20453e = AbstractC11159l1.m20453e(parcel, i11, C3973c.CREATOR);
            } else if (c11 == 2) {
                zM20455g = AbstractC11159l1.m20455g(parcel, i11);
            } else if (c11 == 3) {
                strM20450b2 = AbstractC11159l1.m20450b(parcel, i11);
            } else if (c11 != 4) {
                AbstractC11159l1.m20460l(parcel, i11);
            } else {
                strM20450b = AbstractC11159l1.m20450b(parcel, i11);
            }
        }
        AbstractC11159l1.m20454f(parcel, iM20461m);
        return new C6328a(arrayListM20453e, zM20455g, strM20450b2, strM20450b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new C6328a[i11];
    }
}
