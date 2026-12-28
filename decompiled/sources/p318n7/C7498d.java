package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.C13050n;

/* JADX INFO: renamed from: n7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7498d implements Parcelable {
    public static final Parcelable.Creator<C7498d> CREATOR = new C7495a(2);

    /* JADX INFO: renamed from: a */
    public final C13050n f31351a;

    public C7498d(C13050n foregroundInfo) {
        AbstractC6405j.m14278f(foregroundInfo, "foregroundInfo");
        this.f31351a = foregroundInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7498d) && AbstractC6405j.m14274b(this.f31351a, ((C7498d) obj).f31351a);
    }

    public final int hashCode() {
        return this.f31351a.hashCode();
    }

    public final String toString() {
        return "ParcelableForegroundInfo(foregroundInfo=" + this.f31351a + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC6405j.m14278f(parcel, "parcel");
        C13050n c13050n = this.f31351a;
        parcel.writeInt(c13050n.f48204a);
        parcel.writeParcelable(c13050n.f48206c, i11);
        parcel.writeInt(c13050n.f48205b);
    }
}
