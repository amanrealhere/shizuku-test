package p522w9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: w9.fg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11061fg {
    /* JADX INFO: renamed from: a */
    public static byte[] m20385a(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m20386b(byte[] bArr, Parcelable.Creator creator) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }
}
