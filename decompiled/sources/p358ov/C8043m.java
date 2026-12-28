package p358ov;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p010a9.C0178c;
import p406qv.C8713i;
import p432rv.InterfaceC9204i0;
import p488uv.C10445l;
import p488uv.C10464w;
import p488uv.C10467z;

/* JADX INFO: renamed from: ov.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8043m implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34022a;

    /* JADX INFO: renamed from: b */
    public final C10467z f34023b;

    public /* synthetic */ C8043m(C10467z c10467z, int i11) {
        this.f34022a = i11;
        this.f34023b = c10467z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f34022a) {
            case 0:
                return ((C10464w) this.f34023b.mo16221E(AbstractC8047q.f34096i)).f41858H;
            case 1:
                return new C8713i(this.f34023b);
            default:
                C10467z c10467z = this.f34023b;
                C0178c c0178c = c10467z.f41869H;
                if (c0178c == null) {
                    StringBuilder sb2 = new StringBuilder("Dependencies of module ");
                    String str = c10467z.getName().f41892a;
                    AbstractC6405j.m14277e(str, "toString(...)");
                    sb2.append(str);
                    sb2.append(" were not set before querying module content");
                    throw new AssertionError(sb2.toString());
                }
                List list = c0178c.f521a;
                c10467z.m19752Y0();
                list.contains(c10467z);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C10467z) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC9204i0 interfaceC9204i0 = ((C10467z) it2.next()).f41870L;
                    AbstractC6405j.m14275c(interfaceC9204i0);
                    arrayList.add(interfaceC9204i0);
                }
                return new C10445l(arrayList, "CompositeProvider@ModuleDescriptor for " + c10467z.getName());
        }
    }
}
