package lt;

import kotlin.jvm.internal.AbstractC6405j;
import mt.C7308b;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: lt.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6846d extends AbstractC6850h {

    /* JADX INFO: renamed from: H */
    public static final C6846d f29809H = new C6846d(C7308b.f30891l, 0, C7308b.f30890k);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6846d(C7308b head, long j11, InterfaceC7650g pool) {
        super(head, j11, pool);
        AbstractC6405j.m14278f(head, "head");
        AbstractC6405j.m14278f(pool, "pool");
        if (this.f29820s) {
            return;
        }
        this.f29820s = true;
    }

    /* JADX INFO: renamed from: D */
    public final C6846d m15037D() {
        C7308b c7308bM15045j = m15045j();
        C7308b c7308bM15623h = c7308bM15045j.m15623h();
        C7308b c7308bM15624i = c7308bM15045j.m15624i();
        if (c7308bM15624i != null) {
            C7308b c7308b = c7308bM15623h;
            while (true) {
                C7308b c7308bM15623h2 = c7308bM15624i.m15623h();
                c7308b.m15628m(c7308bM15623h2);
                c7308bM15624i = c7308bM15624i.m15624i();
                if (c7308bM15624i == null) {
                    break;
                }
                c7308b = c7308bM15623h2;
            }
        }
        return new C6846d(c7308bM15623h, m15046l(), this.f29814a);
    }

    public final String toString() {
        return "ByteReadPacket[" + hashCode() + ']';
    }
}
