package p318n7;

import android.net.NetworkRequest;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p213i7.AbstractC5653g;
import p213i7.C5652f;
import p522w9.AbstractC11121j1;
import p578y9.AbstractC12365df;
import p606z6.C13030d;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.C13045k0;
import p606z6.C13049m0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: n7.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7507m implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final C13049m0 f31369a;

    /* JADX INFO: renamed from: b */
    public static final String[] f31368b = new String[0];
    public static final Parcelable.Creator<C7507m> CREATOR = new C7495a(10);

    public C7507m(C13049m0 c13049m0) {
        this.f31369a = c13049m0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C13049m0 c13049m0 = this.f31369a;
        parcel.writeString(c13049m0.f48192a.toString());
        parcel.writeInt(AbstractC11121j1.m20425k(c13049m0.f48193b));
        C13038h data = c13049m0.f48195d;
        AbstractC6405j.m14278f(data, "data");
        C13038h c13038h = C13038h.f48185b;
        parcel.writeByteArray(AbstractC12365df.m21892c(data));
        parcel.writeStringArray((String[]) new ArrayList(c13049m0.f48194c).toArray(f31368b));
        C13038h data2 = c13049m0.f48196e;
        AbstractC6405j.m14278f(data2, "data");
        parcel.writeByteArray(AbstractC12365df.m21892c(data2));
        parcel.writeInt(c13049m0.f48197f);
        parcel.writeInt(c13049m0.f48198g);
        new C7496b(c13049m0.f48199h).writeToParcel(parcel, i11);
        parcel.writeLong(c13049m0.f48200i);
        C13045k0 c13045k0 = c13049m0.f48201j;
        int i12 = c13045k0 != null ? 1 : 0;
        parcel.writeInt(i12);
        if (i12 != 0) {
            parcel.writeLong(c13045k0.f48190a);
            parcel.writeLong(c13045k0.f48191b);
        }
        parcel.writeLong(c13049m0.f48202k);
        parcel.writeInt(c13049m0.f48203l);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public C7507m(Parcel parcel) {
        C13038h c13038hM21890a;
        EnumC13067z enumC13067z;
        C5652f c5652f;
        C13038h c13038hM21890a2;
        UUID uuidFromString = UUID.fromString(parcel.readString());
        EnumC13047l0 enumC13047l0M20421g = AbstractC11121j1.m20421g(parcel.readInt());
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            C13038h c13038h = C13038h.f48185b;
            c13038hM21890a = AbstractC12365df.m21890a(bArrCreateByteArray);
            c13038hM21890a = c13038hM21890a == null ? C13038h.f48185b : c13038hM21890a;
        }
        C13038h data = c13038hM21890a;
        AbstractC6405j.m14278f(data, "data");
        HashSet hashSet = new HashSet(Arrays.asList(parcel.createStringArray()));
        byte[] bArrCreateByteArray2 = parcel.createByteArray();
        C13038h data2 = (bArrCreateByteArray2 == null || (c13038hM21890a2 = AbstractC12365df.m21890a(bArrCreateByteArray2)) == null) ? C13038h.f48185b : c13038hM21890a2;
        AbstractC6405j.m14278f(data2, "data");
        int i11 = parcel.readInt();
        int i12 = parcel.readInt();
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
        this.f31369a = new C13049m0(uuidFromString, enumC13047l0M20421g, hashSet, data, data2, i11, i12, new C13032e(c5652f, enumC13067z, z11, z13, z9, z12, millis2, millis, AbstractC7332o.m15711A0(linkedHashSet)), parcel.readLong(), parcel.readInt() == 1 ? new C13045k0(parcel.readLong(), parcel.readLong()) : null, parcel.readLong(), parcel.readInt());
    }
}
