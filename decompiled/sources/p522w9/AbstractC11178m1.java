package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: w9.m1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11178m1 {
    /* JADX INFO: renamed from: a */
    public static void m20477a(Parcel parcel, int i11, Parcelable parcelable, int i12) {
        if (parcelable == null) {
            return;
        }
        int iM20482f = m20482f(parcel, i11);
        parcelable.writeToParcel(parcel, i12);
        m20483g(parcel, iM20482f);
    }

    /* JADX INFO: renamed from: b */
    public static void m20478b(Parcel parcel, String str, int i11) {
        if (str == null) {
            return;
        }
        int iM20482f = m20482f(parcel, i11);
        parcel.writeString(str);
        m20483g(parcel, iM20482f);
    }

    /* JADX INFO: renamed from: c */
    public static void m20479c(Parcel parcel, int i11, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iM20482f = m20482f(parcel, i11);
        parcel.writeStringArray(strArr);
        m20483g(parcel, iM20482f);
    }

    /* JADX INFO: renamed from: d */
    public static void m20480d(Parcel parcel, int i11, Parcelable[] parcelableArr, int i12) {
        if (parcelableArr == null) {
            return;
        }
        int iM20482f = m20482f(parcel, i11);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i12);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m20483g(parcel, iM20482f);
    }

    /* JADX INFO: renamed from: e */
    public static void m20481e(Parcel parcel, List list, int i11) {
        if (list == null) {
            return;
        }
        int iM20482f = m20482f(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            Parcelable parcelable = (Parcelable) list.get(i12);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m20483g(parcel, iM20482f);
    }

    /* JADX INFO: renamed from: f */
    public static int m20482f(Parcel parcel, int i11) {
        parcel.writeInt(i11 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: g */
    public static void m20483g(Parcel parcel, int i11) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i11 - 4);
        parcel.writeInt(iDataPosition - i11);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: h */
    public static void m20484h(Parcel parcel, int i11, int i12) {
        parcel.writeInt(i11 | (i12 << 16));
    }
}
