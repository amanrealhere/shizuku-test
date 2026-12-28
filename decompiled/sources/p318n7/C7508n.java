package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p606z6.C13049m0;

/* JADX INFO: renamed from: n7.n */
/* JADX INFO: loaded from: classes.dex */
public final class C7508n implements Parcelable {
    public static final Parcelable.Creator<C7508n> CREATOR = new C7495a(11);

    /* JADX INFO: renamed from: a */
    public final List f31370a;

    public C7508n(List list) {
        this.f31370a = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f31370a;
        C7507m[] c7507mArr = new C7507m[list.size()];
        for (int i12 = 0; i12 < list.size(); i12++) {
            c7507mArr[i12] = new C7507m((C13049m0) list.get(i12));
        }
        parcel.writeParcelableArray(c7507mArr, i11);
    }

    public C7508n(Parcel parcel) {
        Parcelable[] parcelableArray = parcel.readParcelableArray(C7508n.class.getClassLoader());
        this.f31370a = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            this.f31370a.add(((C7507m) parcelable).f31369a);
        }
    }
}
