package lv;

import bz.C1234h;
import cx.C3576b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lu.C6867p;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p251jx.C6225r;
import p328nw.C7667f;
import p359ow.C8055d;
import p359ow.EnumC8053b;
import p406qv.C8719o;
import p474u9.AbstractC10075b8;
import p489uw.C10469b;
import p489uw.C10470c;
import p499v8.C10725d;
import p511vw.C10843t;
import p522w9.AbstractC11250pg;
import p532wv.C11524b;
import p532wv.C11527e;
import p564xv.AbstractC12109d;
import pw.C8303f0;
import rw.C9243e;
import tw.C9898f;
import tw.C9900h;

/* JADX INFO: renamed from: lv.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6950u0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30002a;

    /* JADX INFO: renamed from: b */
    public final C6956w0 f30003b;

    public /* synthetic */ C6950u0(C6956w0 c6956w0, int i11) {
        this.f30002a = i11;
        this.f30003b = c6956w0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Iterable] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws C10843t {
        ?? M15779i;
        switch (this.f30002a) {
            case 0:
                C6956w0 c6956w0 = this.f30003b;
                C6889c2 c6889c2 = c6956w0.f30018c;
                KProperty kProperty = C6956w0.f30017g[0];
                C11524b c11524b = (C11524b) c6889c2.invoke();
                if (c11524b == null) {
                    return C4353n.f21720b;
                }
                C6889c2 c6889c3 = c6956w0.f29910a;
                KProperty kProperty2 = AbstractC6899f0.f29909b[0];
                Object objInvoke = c6889c3.invoke();
                AbstractC6405j.m14277e(objInvoke, "getValue(...)");
                C10725d c10725d = ((C11527e) objInvoke).f44562b;
                C7667f c7667f = (C7667f) c10725d.f42839b;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c10725d.f42841d;
                Class cls = c11524b.f44556a;
                C10469b c10469bM21542a = AbstractC12109d.m21542a(cls);
                Object obj = concurrentHashMap.get(c10469bM21542a);
                if (obj == null) {
                    C10470c c10470c = AbstractC12109d.m21542a(cls).f41880a;
                    C1234h c1234h = c11524b.f44557b;
                    EnumC8053b enumC8053b = (EnumC8053b) c1234h.f5163c;
                    EnumC8053b enumC8053b2 = EnumC8053b.MULTIFILE_CLASS;
                    if (enumC8053b == enumC8053b2) {
                        String[] strArr = (String[]) c1234h.f5165e;
                        if (enumC8053b != enumC8053b2) {
                            strArr = null;
                        }
                        List listM15686c = strArr != null ? AbstractC7329l.m15686c(strArr) : null;
                        if (listM15686c == null) {
                            listM15686c = C7339v.f30921a;
                        }
                        M15779i = new ArrayList();
                        Iterator it = listM15686c.iterator();
                        while (it.hasNext()) {
                            C10470c c10470c2 = new C10470c(C3576b.m10790c((String) it.next()).f19405a.replace('/', '.'));
                            C10469b c10469b = new C10469b(c10470c2.m19761b(), c10470c2.f41884a.m19768g());
                            C8055d c8055d = (C8055d) c10725d.f42840c;
                            c7667f.m16199c().f25283c.getClass();
                            C11524b c11524bM20530a = AbstractC11250pg.m20530a(c8055d, c10469b, C9243e.f38160g);
                            if (c11524bM20530a != null) {
                                M15779i.add(c11524bM20530a);
                            }
                        }
                    } else {
                        M15779i = AbstractC7333p.m15779i(c11524b);
                    }
                    C8719o c8719o = new C8719o(c7667f.m16199c().f25282b, c10470c, 1);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = M15779i.iterator();
                    while (it2.hasNext()) {
                        C6225r c6225rM16197a = c7667f.m16197a(c8719o, (C11524b) it2.next());
                        if (c6225rM16197a != null) {
                            arrayList.add(c6225rM16197a);
                        }
                    }
                    InterfaceC4354o interfaceC4354oM19331a = AbstractC10075b8.m19331a("package " + c10470c + " (" + c11524b + ')', AbstractC7332o.m15762v0(arrayList));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(c10469bM21542a, interfaceC4354oM19331a);
                    obj = objPutIfAbsent == null ? interfaceC4354oM19331a : objPutIfAbsent;
                }
                AbstractC6405j.m14277e(obj, "getOrPut(...)");
                return (InterfaceC4354o) obj;
            default:
                C6889c2 c6889c4 = this.f30003b.f30018c;
                KProperty kProperty3 = C6956w0.f30017g[0];
                C11524b c11524b2 = (C11524b) c6889c4.invoke();
                if (c11524b2 != null) {
                    C1234h c1234h2 = c11524b2.f44557b;
                    String[] strArr2 = (String[]) c1234h2.f5165e;
                    String[] strArr3 = (String[]) c1234h2.f5167g;
                    if (strArr2 != null && strArr3 != null) {
                        Pair pairM19137h = C9900h.m19137h(strArr2, strArr3);
                        return new C6867p((C9898f) pairM19137h.f28131a, (C8303f0) pairM19137h.f28132b, (C9243e) c1234h2.f5164d);
                    }
                }
                return null;
        }
    }
}
