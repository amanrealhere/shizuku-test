package p522w9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: w9.q1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11254q1 {
    /* JADX INFO: renamed from: a */
    public static Object m20538a(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }
}
