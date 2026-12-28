package p488uv;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import p130ex.C4350k;
import p257k3.AbstractC6317a;
import p271kx.C6449i;
import p271kx.C6452l;
import p432rv.InterfaceC9206j0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p489uw.C10470c;
import p489uw.C10471d;
import sv.C9541g;

/* JADX INFO: renamed from: uv.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C10464w extends AbstractC10447m implements InterfaceC9206j0 {

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ KProperty[] f41857L;

    /* JADX INFO: renamed from: H */
    public final C4350k f41858H;

    /* JADX INFO: renamed from: d */
    public final C10467z f41859d;

    /* JADX INFO: renamed from: e */
    public final C10470c f41860e;

    /* JADX INFO: renamed from: f */
    public final C6449i f41861f;

    /* JADX INFO: renamed from: s */
    public final C6449i f41862s;

    static {
        C6410o c6410o = new C6410o(C10464w.class, "fragments", "getFragments()Ljava/util/List;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f41857L = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C10464w.class, "empty", "getEmpty()Z", 0, c6417v)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C10464w(C10467z c10467z, C10470c fqName, C6452l storageManager) {
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC6405j.m14278f(storageManager, "storageManager");
        C10471d c10471d = fqName.f41884a;
        super(C9541g.f39176a, c10471d.m19765c() ? C10471d.f41886e : c10471d.m19768g());
        this.f41859d = c10467z;
        this.f41860e = fqName;
        this.f41861f = new C6449i(storageManager, new C10463v(this, 0));
        this.f41862s = new C6449i(storageManager, new C10463v(this, 1));
        this.f41858H = new C4350k(storageManager, new C10463v(this, 2));
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo20E(this, obj);
    }

    @Override // p031b8.AbstractC1084g
    public final boolean equals(Object obj) {
        InterfaceC9206j0 interfaceC9206j0 = obj instanceof InterfaceC9206j0 ? (InterfaceC9206j0) obj : null;
        if (interfaceC9206j0 == null) {
            return false;
        }
        C10464w c10464w = (C10464w) interfaceC9206j0;
        return AbstractC6405j.m14274b(this.f41860e, c10464w.f41860e) && AbstractC6405j.m14274b(this.f41859d, c10464w.f41859d);
    }

    public final int hashCode() {
        return this.f41860e.hashCode() + (this.f41859d.hashCode() * 31);
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        C10470c c10470c = this.f41860e;
        if (c10470c.f41884a.m19765c()) {
            return null;
        }
        return this.f41859d.mo16221E(c10470c.m19761b());
    }
}
