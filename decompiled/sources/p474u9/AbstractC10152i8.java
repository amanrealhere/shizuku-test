package p474u9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: u9.i8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10152i8 {
    /* JADX INFO: renamed from: a */
    public static Object m19396a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }
}
