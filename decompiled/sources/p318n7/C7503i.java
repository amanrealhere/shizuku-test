package p318n7;

import android.net.Network;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p499v8.C10725d;

/* JADX INFO: renamed from: n7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7503i implements Parcelable {
    public static final Parcelable.Creator<C7503i> CREATOR = new C7495a(7);

    /* JADX INFO: renamed from: a */
    public C10725d f31359a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C10725d c10725d = this.f31359a;
        Network network = (Network) c10725d.f42841d;
        int i12 = 0;
        int i13 = network != null ? 1 : 0;
        parcel.writeInt(i13);
        if (i13 != 0) {
            parcel.writeParcelable(network, i11);
        }
        List list = (List) c10725d.f42840c;
        List<String> list2 = (List) c10725d.f42839b;
        int i14 = (list == null || list.isEmpty()) ? 0 : 1;
        parcel.writeInt(i14);
        if (i14 != 0) {
            int size = list.size();
            Uri[] uriArr = new Uri[size];
            for (int i15 = 0; i15 < size; i15++) {
                uriArr[i15] = (Uri) list.get(i15);
            }
            parcel.writeParcelableArray(uriArr, i11);
        }
        if (list2 != null && !list2.isEmpty()) {
            i12 = 1;
        }
        parcel.writeInt(i12);
        if (i12 != 0) {
            parcel.writeStringList(list2);
        }
    }
}
