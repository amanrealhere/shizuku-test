package p474u9;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: u9.j8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10163j8 {
    /* JADX INFO: renamed from: a */
    public static void m19415a(Parcel parcel, Bundle bundle) {
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, 0);
        }
    }
}
