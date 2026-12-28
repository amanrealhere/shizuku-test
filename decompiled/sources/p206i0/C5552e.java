package p206i0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: i0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5552e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new C5554f(parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new C5554f[i11];
    }
}
