package p430rr;

import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import p004a3.C0079g;
import p032bc.AbstractC1100e;
import p032bc.C1104i;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.C8672v;
import p594yr.C12855f;
import p594yr.C12873x;
import p594yr.C12874y;

/* JADX INFO: renamed from: rr.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9144z0 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f37991j = 1;

    /* JADX INFO: renamed from: k */
    public final Object f37992k;

    /* JADX INFO: renamed from: l */
    public final Object f37993l;

    public C9144z0(AbstractC8618d abstractC8618d) {
        int iNextInt = new Random().nextInt();
        this.f37992k = new C12855f(abstractC8618d);
        int i11 = AbstractC1100e.f4916a;
        this.f37993l = new C1104i(iNextInt);
    }

    /* JADX INFO: renamed from: O */
    private final void m18448O() {
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        switch (this.f37991j) {
            case 0:
                break;
            default:
                ((C12855f) this.f37992k).mo17702I();
                break;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        switch (this.f37991j) {
            case 0:
                AbstractC8618d abstractC8618d = (AbstractC8618d) this.f37992k;
                C8974a1 c8974a1 = (C8974a1) this.f37993l;
                abstractC8618d.mo17706N(c8974a1.f37302k, c8974a1.f37303l);
                return c8974a1.f37304m;
            default:
                C12874y c12874y = (C12874y) c8649n0.f36417c;
                int i11 = c12874y.f47641a;
                List list = c8649n0.f36415a;
                if (i11 < list.size()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            C8672v c8672v = (C8672v) it.next();
                            C1104i c1104i = (C1104i) this.f37993l;
                            String string = ((SocketAddress) c8672v.f36469a.get(0)).toString();
                            Charset charset = StandardCharsets.UTF_8;
                            c1104i.getClass();
                            arrayList.add(new C12873x(c8672v, c1104i.mo2764a().mo2763c(string.toString().getBytes(charset)).mo2761a().m2760a()));
                        } else {
                            Collections.sort(arrayList, new C0079g(25));
                            ArrayList arrayList2 = new ArrayList(i11);
                            for (int i12 = 0; i12 < i11; i12++) {
                                arrayList2.add(((C12873x) arrayList.get(i12)).f47639a);
                            }
                            C7238b c7238bM17817a = c8649n0.m17817a();
                            c7238bM17817a.f30697b = arrayList2;
                            c8649n0 = c7238bM17817a.m15558j();
                        }
                    }
                }
                C12855f c12855f = (C12855f) this.f37992k;
                C7238b c7238bM17817a2 = c8649n0.m17817a();
                c7238bM17817a2.f30699d = c12874y.f47642b;
                return c12855f.mo17707f(c7238bM17817a2.m15558j());
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        switch (this.f37991j) {
            case 0:
                AbstractC8618d abstractC8618d = (AbstractC8618d) this.f37992k;
                C8974a1 c8974a1 = (C8974a1) this.f37993l;
                abstractC8618d.mo17706N(c8974a1.f37302k, c8974a1.f37303l);
                break;
            default:
                ((C12855f) this.f37992k).mo17716r(c8668t1);
                break;
        }
    }

    public C9144z0(C8974a1 c8974a1, AbstractC8618d abstractC8618d) {
        this.f37993l = c8974a1;
        this.f37992k = abstractC8618d;
    }
}
