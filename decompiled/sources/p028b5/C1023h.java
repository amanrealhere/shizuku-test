package p028b5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import p010a9.C0181f;
import p084d5.AbstractC3933g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: b5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1023h implements Parcelable {
    public static final Parcelable.Creator<C1023h> CREATOR = new C0181f(14);

    /* JADX INFO: renamed from: a */
    public int f4475a;

    /* JADX INFO: renamed from: b */
    public final UUID f4476b;

    /* JADX INFO: renamed from: c */
    public final String f4477c;

    /* JADX INFO: renamed from: d */
    public final String f4478d;

    /* JADX INFO: renamed from: e */
    public final byte[] f4479e;

    public C1023h(Parcel parcel) {
        this.f4476b = new UUID(parcel.readLong(), parcel.readLong());
        this.f4477c = parcel.readString();
        String string = parcel.readString();
        int i11 = AbstractC3933g.f20530a;
        this.f4478d = string;
        this.f4479e = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1023h)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1023h c1023h = (C1023h) obj;
        String str = c1023h.f4477c;
        int i11 = AbstractC3933g.f20530a;
        return Objects.equals(this.f4477c, str) && Objects.equals(this.f4478d, c1023h.f4478d) && Objects.equals(this.f4476b, c1023h.f4476b) && Arrays.equals(this.f4479e, c1023h.f4479e);
    }

    public final int hashCode() {
        if (this.f4475a == 0) {
            int iHashCode = this.f4476b.hashCode() * 31;
            String str = this.f4477c;
            this.f4475a = Arrays.hashCode(this.f4479e) + AbstractC6317a.m14159c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f4478d);
        }
        return this.f4475a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        UUID uuid = this.f4476b;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f4477c);
        parcel.writeString(this.f4478d);
        parcel.writeByteArray(this.f4479e);
    }
}
