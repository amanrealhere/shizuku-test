package p318n7;

import android.net.NetworkRequest;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p213i7.AbstractC5653g;
import p213i7.C5652f;
import p522w9.AbstractC11121j1;
import p606z6.C13030d;
import p606z6.C13032e;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: n7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7496b implements Parcelable {
    public static final Parcelable.Creator<C7496b> CREATOR = new C7495a(0);

    /* JADX INFO: renamed from: a */
    public final C13032e f31349a;

    public C7496b(C13032e c13032e) {
        this.f31349a = c13032e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C13032e c13032e = this.f31349a;
        parcel.writeInt(AbstractC11121j1.m20422h(c13032e.f48163a));
        parcel.writeInt(c13032e.f48167e ? 1 : 0);
        parcel.writeInt(c13032e.f48165c ? 1 : 0);
        parcel.writeInt(c13032e.f48168f ? 1 : 0);
        parcel.writeInt(c13032e.f48166d ? 1 : 0);
        boolean zM22533b = c13032e.m22533b();
        parcel.writeInt(zM22533b ? 1 : 0);
        if (zM22533b) {
            parcel.writeByteArray(AbstractC11121j1.m20424j(c13032e.f48171i));
        }
        parcel.writeLong(c13032e.f48170h);
        parcel.writeLong(c13032e.f48169g);
        NetworkRequest networkRequestM22532a = c13032e.m22532a();
        int i12 = networkRequestM22532a != null ? 1 : 0;
        parcel.writeInt(i12);
        if (i12 != 0) {
            AbstractC6405j.m14278f(networkRequestM22532a, "<this>");
            int[] capabilities = networkRequestM22532a.getCapabilities();
            AbstractC6405j.m14277e(capabilities, "getCapabilities(...)");
            parcel.writeIntArray(capabilities);
            int[] transportTypes = networkRequestM22532a.getTransportTypes();
            AbstractC6405j.m14277e(transportTypes, "getTransportTypes(...)");
            parcel.writeIntArray(transportTypes);
        }
    }

    public C7496b(Parcel parcel) {
        EnumC13067z enumC13067z;
        C5652f c5652f;
        EnumC13067z enumC13067z2 = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = AbstractC11121j1.m20419e(parcel.readInt());
        AbstractC6405j.m14278f(networkType, "networkType");
        C5652f c5652f2 = new C5652f(null);
        boolean z9 = parcel.readInt() == 1;
        boolean z11 = parcel.readInt() == 1;
        boolean z12 = parcel.readInt() == 1;
        boolean z13 = parcel.readInt() == 1;
        if (parcel.readInt() == 1) {
            for (C13030d c13030d : AbstractC11121j1.m20416b(parcel.createByteArray())) {
                linkedHashSet.add(new C13030d(c13030d.f48161b, c13030d.f48160a));
            }
        }
        long j11 = parcel.readLong();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        long millis = timeUnit.toMillis(j11);
        long millis2 = timeUnit.toMillis(parcel.readLong());
        if (parcel.readInt() == 1) {
            NetworkRequest networkRequestM13180d = AbstractC5653g.m13180d(parcel.createIntArray(), parcel.createIntArray());
            EnumC13067z networkType2 = EnumC13067z.NOT_REQUIRED;
            AbstractC6405j.m14278f(networkType2, "networkType");
            if (networkRequestM13180d.getNetworkSpecifier() == null) {
                c5652f = new C5652f(networkRequestM13180d);
                enumC13067z = networkType2;
            } else {
                throw new IllegalArgumentException("NetworkRequests with NetworkSpecifiers set aren't supported.");
            }
        } else {
            enumC13067z = networkType;
            c5652f = c5652f2;
        }
        this.f31349a = new C13032e(c5652f, enumC13067z, z11, z13, z9, z12, millis2, millis, AbstractC7332o.m15711A0(linkedHashSet));
    }
}
