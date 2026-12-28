package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0126d0;
import p187h7.C5349r;
import p522w9.AbstractC11121j1;
import p578y9.AbstractC12365df;
import p606z6.AbstractC13055p0;
import p606z6.C13038h;

/* JADX INFO: renamed from: n7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C7510p implements Parcelable {
    public static final Parcelable.Creator<C7510p> CREATOR = new C7495a(13);

    /* JADX INFO: renamed from: a */
    public final AbstractC13055p0 f31372a;

    public C7510p(AbstractC13055p0 abstractC13055p0) {
        this.f31372a = abstractC13055p0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC13055p0 abstractC13055p0 = this.f31372a;
        parcel.writeString(abstractC13055p0.m22543a());
        parcel.writeStringList(new ArrayList(abstractC13055p0.f48214c));
        C5349r c5349r = abstractC13055p0.f48213b;
        parcel.writeString(c5349r.f24772c);
        parcel.writeString(c5349r.f24773d);
        parcel.writeInt(AbstractC11121j1.m20425k(c5349r.f24771b));
        C13038h data = c5349r.f24774e;
        AbstractC6405j.m14278f(data, "data");
        C13038h c13038h = C13038h.f48185b;
        parcel.writeByteArray(AbstractC12365df.m21892c(data));
        C13038h data2 = c5349r.f24775f;
        AbstractC6405j.m14278f(data2, "data");
        parcel.writeByteArray(AbstractC12365df.m21892c(data2));
        parcel.writeLong(c5349r.f24776g);
        parcel.writeLong(c5349r.f24777h);
        parcel.writeLong(c5349r.f24778i);
        parcel.writeInt(c5349r.f24780k);
        parcel.writeParcelable(new C7496b(c5349r.f24779j), i11);
        parcel.writeInt(AbstractC11121j1.m20415a(c5349r.f24781l));
        parcel.writeLong(c5349r.f24782m);
        parcel.writeLong(c5349r.f24784o);
        parcel.writeLong(c5349r.f24785p);
        parcel.writeInt(c5349r.f24786q ? 1 : 0);
        parcel.writeInt(AbstractC11121j1.m20423i(c5349r.f24787r));
        parcel.writeString(c5349r.f24793x);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    public C7510p(Parcel parcel) {
        C13038h data;
        String string = parcel.readString();
        HashSet hashSet = new HashSet(parcel.createStringArrayList());
        C5349r c5349r = new C5349r(string, parcel.readString());
        c5349r.f24773d = parcel.readString();
        c5349r.f24771b = AbstractC11121j1.m20421g(parcel.readInt());
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            C13038h c13038h = C13038h.f48185b;
            data = AbstractC12365df.m21890a(bArrCreateByteArray);
            data = data == null ? C13038h.f48185b : data;
        }
        AbstractC6405j.m14278f(data, "data");
        c5349r.f24774e = data;
        byte[] bArrCreateByteArray2 = parcel.createByteArray();
        C13038h data2 = (bArrCreateByteArray2 == null || (data2 = AbstractC12365df.m21890a(bArrCreateByteArray2)) == null) ? C13038h.f48185b : data2;
        AbstractC6405j.m14278f(data2, "data");
        c5349r.f24775f = data2;
        c5349r.f24776g = parcel.readLong();
        c5349r.f24777h = parcel.readLong();
        c5349r.f24778i = parcel.readLong();
        c5349r.f24780k = parcel.readInt();
        c5349r.f24779j = ((C7496b) parcel.readParcelable(C7510p.class.getClassLoader())).f31349a;
        c5349r.f24781l = AbstractC11121j1.m20418d(parcel.readInt());
        c5349r.f24782m = parcel.readLong();
        c5349r.f24784o = parcel.readLong();
        c5349r.f24785p = parcel.readLong();
        c5349r.f24786q = parcel.readInt() == 1;
        c5349r.f24787r = AbstractC11121j1.m20420f(parcel.readInt());
        c5349r.f24793x = parcel.readString();
        this.f31372a = new C0126d0(UUID.fromString(string), c5349r, hashSet);
    }
}
