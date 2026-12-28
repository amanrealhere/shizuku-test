package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.l1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11159l1 {
    /* JADX INFO: renamed from: a */
    public static Parcelable m20449a(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM20459k = m20459k(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM20459k == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM20459k);
        return parcelable;
    }

    /* JADX INFO: renamed from: b */
    public static String m20450b(Parcel parcel, int i11) {
        int iM20459k = m20459k(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM20459k == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM20459k);
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static String[] m20451c(Parcel parcel, int i11) {
        int iM20459k = m20459k(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM20459k == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iM20459k);
        return strArrCreateStringArray;
    }

    /* JADX INFO: renamed from: d */
    public static Object[] m20452d(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM20459k = m20459k(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM20459k == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM20459k);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m20453e(Parcel parcel, int i11, Parcelable.Creator creator) {
        int iM20459k = m20459k(parcel, i11);
        int iDataPosition = parcel.dataPosition();
        if (iM20459k == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM20459k);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: f */
    public static void m20454f(Parcel parcel, int i11) {
        if (parcel.dataPosition() != i11) {
            throw new C0436e0(AbstractC8471a.m17545f(i11, "Overread allowed size end="), parcel);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m20455g(Parcel parcel, int i11) {
        m20463o(parcel, i11, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: h */
    public static float m20456h(Parcel parcel, int i11) {
        m20463o(parcel, i11, 4);
        return parcel.readFloat();
    }

    /* JADX INFO: renamed from: i */
    public static int m20457i(Parcel parcel, int i11) {
        m20463o(parcel, i11, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: j */
    public static long m20458j(Parcel parcel, int i11) {
        m20463o(parcel, i11, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: k */
    public static int m20459k(Parcel parcel, int i11) {
        return (i11 & (-65536)) != -65536 ? (char) (i11 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: l */
    public static void m20460l(Parcel parcel, int i11) {
        parcel.setDataPosition(parcel.dataPosition() + m20459k(parcel, i11));
    }

    /* JADX INFO: renamed from: m */
    public static int m20461m(Parcel parcel) {
        int i11 = parcel.readInt();
        int iM20459k = m20459k(parcel, i11);
        char c11 = (char) i11;
        int iDataPosition = parcel.dataPosition();
        if (c11 != 20293) {
            throw new C0436e0("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i11))), parcel);
        }
        int i12 = iM20459k + iDataPosition;
        if (i12 < iDataPosition || i12 > parcel.dataSize()) {
            throw new C0436e0(AbstractC6317a.m14163g(iDataPosition, i12, "Size read is invalid start=", " end="), parcel);
        }
        return i12;
    }

    /* JADX INFO: renamed from: n */
    public static void m20462n(Parcel parcel, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        throw new C0436e0(AbstractC0073a.m167s(AbstractC2834b.m8502s("Expected size ", " got ", " (0x", i12, i11), Integer.toHexString(i11), ")"), parcel);
    }

    /* JADX INFO: renamed from: o */
    public static void m20463o(Parcel parcel, int i11, int i12) {
        int iM20459k = m20459k(parcel, i11);
        if (iM20459k == i12) {
            return;
        }
        throw new C0436e0(AbstractC0073a.m167s(AbstractC2834b.m8502s("Expected size ", " got ", " (0x", i12, iM20459k), Integer.toHexString(iM20459k), ")"), parcel);
    }
}
