package p028b5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;
import p010a9.C0181f;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1025i implements Comparator, Parcelable {
    public static final Parcelable.Creator<C1025i> CREATOR = new C0181f(13);

    /* JADX INFO: renamed from: a */
    public final C1023h[] f4482a;

    /* JADX INFO: renamed from: b */
    public int f4483b;

    /* JADX INFO: renamed from: c */
    public final String f4484c;

    public C1025i(Parcel parcel) {
        this.f4484c = parcel.readString();
        C1023h[] c1023hArr = (C1023h[]) parcel.createTypedArray(C1023h.CREATOR);
        int i11 = AbstractC3933g.f20530a;
        this.f4482a = c1023hArr;
        int length = c1023hArr.length;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1023h c1023h = (C1023h) obj;
        C1023h c1023h2 = (C1023h) obj2;
        UUID uuid = AbstractC1015e.f4336a;
        if (uuid.equals(c1023h.f4476b)) {
            return uuid.equals(c1023h2.f4476b) ? 0 : 1;
        }
        return c1023h.f4476b.compareTo(c1023h2.f4476b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1025i.class == obj.getClass()) {
            C1025i c1025i = (C1025i) obj;
            String str = c1025i.f4484c;
            int i11 = AbstractC3933g.f20530a;
            if (Objects.equals(this.f4484c, str) && Arrays.equals(this.f4482a, c1025i.f4482a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4483b == 0) {
            String str = this.f4484c;
            this.f4483b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f4482a);
        }
        return this.f4483b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f4484c);
        parcel.writeTypedArray(this.f4482a, 0);
    }
}
