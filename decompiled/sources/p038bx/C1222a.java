package p038bx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import mu.AbstractC7333p;
import mu.C7339v;
import p432rv.InterfaceC9190d;
import p488uv.C10458r0;
import p490ux.InterfaceC10478a;

/* JADX INFO: renamed from: bx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1222a implements InterfaceC10478a {

    /* JADX INFO: renamed from: b */
    public static final C1222a f5133b = new C1222a(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5134a;

    public /* synthetic */ C1222a(int i11) {
        this.f5134a = i11;
    }

    @Override // p490ux.InterfaceC10478a
    /* JADX INFO: renamed from: f */
    public final Iterable mo2936f(Object obj) {
        Collection collectionMo16242k;
        switch (this.f5134a) {
            case 0:
                int i11 = AbstractC1226e.f5141a;
                Collection collectionMo16242k2 = ((C10458r0) obj).mo16242k();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collectionMo16242k2, 10));
                Iterator it = ((ArrayList) collectionMo16242k2).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C10458r0) it.next()).mo16224a());
                }
                return arrayList;
            default:
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) obj;
                return (interfaceC9190d == null || (collectionMo16242k = interfaceC9190d.mo16242k()) == null) ? C7339v.f30921a : collectionMo16242k;
        }
    }
}
