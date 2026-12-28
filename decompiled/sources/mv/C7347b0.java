package mv;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lv.AbstractC6911i0;
import lv.AbstractC6917j2;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9208k0;
import p432rv.InterfaceC9227u;
import p522w9.AbstractC11396xf;
import p564xv.AbstractC12109d;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: mv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7347b0 implements InterfaceC7353g {

    /* JADX INFO: renamed from: a */
    public final Method f30927a;

    /* JADX INFO: renamed from: b */
    public final Method f30928b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f30929c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f30930d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f30931e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    public C7347b0(InterfaceC9227u interfaceC9227u, AbstractC6911i0 container, String constructorDesc, List list) {
        ?? M15779i;
        AbstractC6405j.m14278f(container, "container");
        AbstractC6405j.m14278f(constructorDesc, "constructorDesc");
        Method methodM15080o = container.m15080o("constructor-impl", constructorDesc);
        AbstractC6405j.m14275c(methodM15080o);
        this.f30927a = methodM15080o;
        Method methodM15080o2 = container.m15080o("box-impl", AbstractC12165o.m21656K(constructorDesc, "V") + AbstractC12109d.m21543b(container.mo14264f()));
        AbstractC6405j.m14275c(methodM15080o2);
        this.f30928b = methodM15080o2;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (true) {
            List listM15779i = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC7022x type = ((InterfaceC9208k0) it.next()).getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            AbstractC6977b0 abstractC6977b0M15140b = AbstractC6979c.m15140b(type);
            ArrayList arrayListM20671e = AbstractC11396xf.m20671e(abstractC6977b0M15140b);
            if (arrayListM20671e == null) {
                Class clsM20673g = AbstractC11396xf.m20673g(abstractC6977b0M15140b);
                if (clsM20673g != null) {
                    listM15779i = AbstractC7333p.m15779i(AbstractC11396xf.m20670d(clsM20673g, interfaceC9227u));
                }
            } else {
                listM15779i = arrayListM20671e;
            }
            arrayList.add(listM15779i);
        }
        this.f30929c = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            InterfaceC9203i interfaceC9203iMo13435f = ((InterfaceC9208k0) obj).getType().mo15168i0().mo13435f();
            AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9203iMo13435f;
            List list2 = (List) this.f30929c.get(i11);
            if (list2 != null) {
                M15779i = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    M15779i.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class clsM15094j = AbstractC6917j2.m15094j(interfaceC9196f);
                AbstractC6405j.m14275c(clsM15094j);
                M15779i = AbstractC7333p.m15779i(clsM15094j);
            }
            arrayList2.add(M15779i);
            i11 = i12;
        }
        this.f30930d = arrayList2;
        this.f30931e = AbstractC7333p.m15776f(arrayList2);
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: a */
    public final List mo15791a() {
        return this.f30931e;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Member mo15792b() {
        return null;
    }

    @Override // mv.InterfaceC7353g
    /* JADX INFO: renamed from: c */
    public final /* bridge */ boolean mo15793c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    @Override // mv.InterfaceC7353g
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        ?? M15779i;
        AbstractC6405j.m14278f(args, "args");
        ArrayList other = this.f30929c;
        AbstractC6405j.m14278f(other, "other");
        int length = args.length;
        ArrayList<Pair> arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(other, 10), length));
        int i11 = 0;
        for (Object obj : other) {
            if (i11 >= length) {
                break;
            }
            arrayList.add(new Pair(args[i11], obj));
            i11++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            Object obj2 = pair.f28131a;
            List list = (List) pair.f28132b;
            if (list != null) {
                M15779i = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    M15779i.add(((Method) it.next()).invoke(obj2, null));
                }
            } else {
                M15779i = AbstractC7333p.m15779i(obj2);
            }
            AbstractC7337t.m15788r(arrayList2, M15779i);
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        this.f30927a.invoke(null, Arrays.copyOf(array, array.length));
        return this.f30928b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // mv.InterfaceC7353g
    public final Type getReturnType() {
        Class<?> returnType = this.f30928b.getReturnType();
        AbstractC6405j.m14277e(returnType, "getReturnType(...)");
        return returnType;
    }
}
