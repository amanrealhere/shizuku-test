package p450t0;

import android.os.Parcel;
import android.os.Parcelable;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t0.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9697z0 implements Parcelable.ClassLoaderCreator {
    /* JADX INFO: renamed from: a */
    public static C9619a1 m18971a(Parcel parcel, ClassLoader classLoader) {
        C9664o0 c9664o0;
        if (classLoader == null) {
            classLoader = C9697z0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i11 = parcel.readInt();
        if (i11 == 0) {
            c9664o0 = C9664o0.f39921c;
        } else if (i11 == 1) {
            c9664o0 = C9664o0.f39924f;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException(AbstractC8471a.m17546g(i11, "Unsupported MutableState policy ", " was restored"));
            }
            c9664o0 = C9664o0.f39922d;
        }
        return new C9619a1(value, c9664o0);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return m18971a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new C9619a1[i11];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return m18971a(parcel, null);
    }
}
