package p403qr;

import gt.C5165g;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8672v {

    /* JADX INFO: renamed from: d */
    public static final C5165g f36465d;

    /* JADX INFO: renamed from: e */
    public static final C5165g f36466e;

    /* JADX INFO: renamed from: f */
    public static final C5165g f36467f;

    /* JADX INFO: renamed from: g */
    public static final C5165g f36468g;

    /* JADX INFO: renamed from: a */
    public final List f36469a;

    /* JADX INFO: renamed from: b */
    public final C8606a f36470b;

    /* JADX INFO: renamed from: c */
    public final int f36471c;

    static {
        int i11 = 2;
        f36465d = new C5165g("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE", i11);
        f36466e = new C5165g("io.grpc.EquivalentAddressGroup.LOCALITY", i11);
        f36467f = new C5165g("io.grpc.EquivalentAddressGroup.BACKEND_SERVICE", i11);
        f36468g = new C5165g("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT", i11);
    }

    public C8672v(List list, C8606a c8606a) {
        AbstractC12580pf.m22108e(!list.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f36469a = listUnmodifiableList;
        AbstractC12580pf.m22112i(c8606a, "attrs");
        this.f36470b = c8606a;
        this.f36471c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8672v)) {
            return false;
        }
        C8672v c8672v = (C8672v) obj;
        List list = c8672v.f36469a;
        List list2 = this.f36469a;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            if (!((SocketAddress) list2.get(i11)).equals(list.get(i11))) {
                return false;
            }
        }
        return this.f36470b.equals(c8672v.f36470b);
    }

    public final int hashCode() {
        return this.f36471c;
    }

    public final String toString() {
        return "[" + this.f36469a + "/" + this.f36470b + "]";
    }

    public C8672v(SocketAddress socketAddress) {
        this(socketAddress, C8606a.f36290b);
    }

    public C8672v(SocketAddress socketAddress, C8606a c8606a) {
        this(Collections.singletonList(socketAddress), c8606a);
    }
}
