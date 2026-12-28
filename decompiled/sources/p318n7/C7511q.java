package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p606z6.AbstractC13055p0;

/* JADX INFO: renamed from: n7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7511q implements Parcelable {
    public static final Parcelable.Creator<C7511q> CREATOR = new C7495a(14);

    /* JADX INFO: renamed from: a */
    public final ArrayList f31373a;

    public C7511q(Parcel parcel) {
        Parcelable[] parcelableArray = parcel.readParcelableArray(C7511q.class.getClassLoader());
        this.f31373a = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            this.f31373a.add(((C7510p) parcelable).f31372a);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        ArrayList arrayList = this.f31373a;
        C7510p[] c7510pArr = new C7510p[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            c7510pArr[i12] = new C7510p((AbstractC13055p0) arrayList.get(i12));
        }
        parcel.writeParcelableArray(c7510pArr, i11);
    }
}
