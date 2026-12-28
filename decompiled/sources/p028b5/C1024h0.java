package p028b5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p010a9.C0181f;

/* JADX INFO: renamed from: b5.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1024h0 implements Parcelable {
    public static final Parcelable.Creator<C1024h0> CREATOR = new C0181f(15);

    /* JADX INFO: renamed from: a */
    public final InterfaceC1022g0[] f4480a;

    /* JADX INFO: renamed from: b */
    public final long f4481b;

    public C1024h0(Parcel parcel) {
        this.f4480a = new InterfaceC1022g0[parcel.readInt()];
        int i11 = 0;
        while (true) {
            InterfaceC1022g0[] interfaceC1022g0Arr = this.f4480a;
            if (i11 >= interfaceC1022g0Arr.length) {
                this.f4481b = parcel.readLong();
                return;
            } else {
                interfaceC1022g0Arr[i11] = (InterfaceC1022g0) parcel.readParcelable(InterfaceC1022g0.class.getClassLoader());
                i11++;
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1024h0.class == obj.getClass()) {
            C1024h0 c1024h0 = (C1024h0) obj;
            if (Arrays.equals(this.f4480a, c1024h0.f4480a) && this.f4481b == c1024h0.f4481b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4481b) + (Arrays.hashCode(this.f4480a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("entries=");
        sb2.append(Arrays.toString(this.f4480a));
        long j11 = this.f4481b;
        if (j11 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j11;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        InterfaceC1022g0[] interfaceC1022g0Arr = this.f4480a;
        parcel.writeInt(interfaceC1022g0Arr.length);
        for (InterfaceC1022g0 interfaceC1022g0 : interfaceC1022g0Arr) {
            parcel.writeParcelable(null, 0);
        }
        parcel.writeLong(this.f4481b);
    }
}
