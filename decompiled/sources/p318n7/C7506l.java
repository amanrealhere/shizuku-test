package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import p606z6.AbstractC13055p0;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: n7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7506l implements Parcelable {

    /* JADX INFO: renamed from: a */
    public C7505k f31367a;

    /* JADX INFO: renamed from: b */
    public static final EnumC13048m[] f31366b = EnumC13048m.values();
    public static final Parcelable.Creator<C7506l> CREATOR = new C7495a(9);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C7505k c7505k = this.f31367a;
        String str = c7505k.f31362a;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        parcel.writeInt(!zIsEmpty ? 1 : 0);
        if (!zIsEmpty) {
            parcel.writeString(str);
        }
        parcel.writeInt(c7505k.f31363b.ordinal());
        List list = c7505k.f31364c;
        parcel.writeInt(list.size());
        if (!list.isEmpty()) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                parcel.writeParcelable(new C7510p((AbstractC13055p0) list.get(i12)), i11);
            }
        }
        List list2 = c7505k.f31365d;
        int i13 = (list2 == null || list2.isEmpty()) ? 0 : 1;
        parcel.writeInt(i13);
        if (i13 != 0) {
            parcel.writeInt(list2.size());
            for (int i14 = 0; i14 < list2.size(); i14++) {
                C7505k c7505k2 = (C7505k) list2.get(i14);
                C7506l c7506l = new C7506l();
                c7506l.f31367a = c7505k2;
                parcel.writeParcelable(c7506l, i11);
            }
        }
    }
}
