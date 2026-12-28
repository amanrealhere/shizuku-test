package lv;

import aw.AbstractC0840o;
import aw.C0839n0;
import aw.EnumC0842p;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p038bx.AbstractC1226e;
import p251jx.C6222o;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8034d;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9224s0;
import p489uw.C10469b;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11359ve;
import p564xv.AbstractC12109d;
import p565xw.AbstractC12138e;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12488kd;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: lv.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C6961y implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30034a;

    /* JADX INFO: renamed from: b */
    public final C6879a0 f30035b;

    /* JADX INFO: renamed from: c */
    public final C6891d0 f30036c;

    public /* synthetic */ C6961y(C6879a0 c6879a0, C6891d0 c6891d0, int i11) {
        this.f30034a = i11;
        this.f30035b = c6879a0;
        this.f30036c = c6891d0;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Boolean bool;
        Class[] clsArr;
        ArrayList arrayList;
        Field declaredField;
        int i11 = this.f30034a;
        int i12 = 0;
        ArrayList arrayList2 = null;
        C6891d0 c6891d0 = this.f30036c;
        C6879a0 c6879a0 = this.f30035b;
        switch (i11) {
            case 0:
                Class cls = c6891d0.f29900b;
                ClassLoader classLoaderM21545d = AbstractC12109d.m21545d(cls);
                C0839n0 c0839n0 = (C0839n0) c6879a0.f29853c.getValue();
                if (c0839n0 != null) {
                    ArrayList<String> arrayList3 = c0839n0.f3828l;
                    ArrayList arrayList4 = new ArrayList();
                    for (String name : arrayList3) {
                        AbstractC6405j.m14278f(name, "name");
                        Class clsM15092h = AbstractC6917j2.m15092h(classLoaderM21545d, AbstractC11359ve.m20607a(name), 0);
                        KClass kClassM22195e = clsM15092h != null ? AbstractC12670uf.m22195e(clsM15092h) : null;
                        if (kClassM22195e != null) {
                            arrayList4.add(kClassM22195e);
                        }
                    }
                    return arrayList4;
                }
                Method method = (Method) AbstractC12488kd.m21998a().f41256a;
                if (method == null) {
                    bool = null;
                } else {
                    Object objInvoke = method.invoke(cls, null);
                    AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                    bool = (Boolean) objInvoke;
                }
                if (AbstractC6405j.m14274b(bool, Boolean.TRUE)) {
                    Method method2 = (Method) AbstractC12488kd.m21998a().f41257b;
                    if (method2 == null) {
                        clsArr = null;
                    } else {
                        Object objInvoke2 = method2.invoke(cls, null);
                        AbstractC6405j.m14276d(objInvoke2, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
                        clsArr = (Class[]) objInvoke2;
                    }
                    if (clsArr != null) {
                        arrayList2 = new ArrayList(clsArr.length);
                        int length = clsArr.length;
                        while (i12 < length) {
                            arrayList2.add(AbstractC12670uf.m22195e(clsArr[i12]));
                            i12++;
                        }
                    }
                    if (arrayList2 != null) {
                        return arrayList2;
                    }
                }
                return C7339v.f30921a;
            case 1:
                Class cls2 = c6891d0.f29900b;
                C0839n0 c0839n1 = (C0839n0) c6879a0.f29853c.getValue();
                if (c0839n1 != null) {
                    String str = c0839n1.f3818b;
                    if (str == null) {
                        AbstractC6405j.m14283k("name");
                        throw null;
                    }
                    C10469b c10469bM20607a = AbstractC11359ve.m20607a(str);
                    ClassLoader classLoaderM21545d2 = AbstractC12109d.m21545d(cls2);
                    ArrayList arrayList5 = c0839n1.f3825i;
                    arrayList = new ArrayList();
                    Iterator it = arrayList5.iterator();
                    while (it.hasNext()) {
                        Class clsM15092h2 = AbstractC6917j2.m15092h(classLoaderM21545d2, c10469bM20607a.m19756d(C10473f.m19773e((String) it.next())), 0);
                        KClass kClassM22195e2 = clsM15092h2 != null ? AbstractC12670uf.m22195e(clsM15092h2) : null;
                        if (kClassM22195e2 != null) {
                            arrayList.add(kClassM22195e2);
                        }
                    }
                } else {
                    Class<?>[] declaredClasses = cls2.getDeclaredClasses();
                    AbstractC6405j.m14277e(declaredClasses, "getDeclaredClasses(...)");
                    arrayList = new ArrayList();
                    int length2 = declaredClasses.length;
                    while (i12 < length2) {
                        Class<?> cls3 = declaredClasses[i12];
                        AbstractC6405j.m14275c(cls3);
                        arrayList.add(AbstractC12670uf.m22195e(cls3));
                        i12++;
                    }
                }
                return arrayList;
            case 2:
                Class cls4 = c6891d0.f29900b;
                C0839n0 c0839n2 = (C0839n0) c6879a0.f29853c.getValue();
                if (c0839n2 == null) {
                    return null;
                }
                if (AbstractC0840o.m2323a(c0839n2) != EnumC0842p.OBJECT && AbstractC0840o.m2323a(c0839n2) != EnumC0842p.COMPANION_OBJECT) {
                    return null;
                }
                if (AbstractC0840o.m2323a(c0839n2) == EnumC0842p.COMPANION_OBJECT) {
                    LinkedHashSet linkedHashSet = AbstractC8034d.f34007a;
                    String str2 = c0839n2.f3818b;
                    if (str2 == null) {
                        AbstractC6405j.m14283k("name");
                        throw null;
                    }
                    if (AbstractC7332o.m15710A(linkedHashSet, AbstractC11359ve.m20607a(str2).m19757e())) {
                        declaredField = cls4.getDeclaredField("INSTANCE");
                    } else {
                        Class<?> enclosingClass = cls4.getEnclosingClass();
                        String str3 = c0839n2.f3818b;
                        if (str3 == null) {
                            AbstractC6405j.m14283k("name");
                            throw null;
                        }
                        if (AbstractC12172v.m21694o(str3, ".", false)) {
                            throw new IllegalArgumentException("Local class is not supported: ".concat(str3).toString());
                        }
                        String strM21665T = AbstractC12165o.m21665T('/', str3, str3);
                        declaredField = enclosingClass.getDeclaredField(AbstractC12165o.m21665T('.', strM21665T, strM21665T));
                    }
                } else {
                    declaredField = cls4.getDeclaredField("INSTANCE");
                }
                Object obj = declaredField.get(null);
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return obj;
            case 3:
                List<InterfaceC9224s0> listMo13448p = c6879a0.m15052a().mo13448p();
                AbstractC6405j.m14277e(listMo13448p, "getDeclaredTypeParameters(...)");
                ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(listMo13448p, 10));
                for (InterfaceC9224s0 interfaceC9224s0 : listMo13448p) {
                    AbstractC6405j.m14275c(interfaceC9224s0);
                    arrayList6.add(new C6966z1(c6891d0, interfaceC9224s0));
                }
                return arrayList6;
            default:
                Collection<AbstractC7022x> collectionMo15193g = c6879a0.m15052a().mo13451s().mo15193g();
                AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
                ArrayList arrayList7 = new ArrayList(collectionMo15193g.size());
                for (AbstractC7022x abstractC7022x : collectionMo15193g) {
                    AbstractC6405j.m14275c(abstractC7022x);
                    arrayList7.add(new C6960x1(abstractC7022x, new C6222o(abstractC7022x, c6879a0, c6891d0, 1)));
                }
                InterfaceC9196f interfaceC9196fM15052a = c6879a0.m15052a();
                C10473f c10473f = AbstractC8039i.f34015e;
                if (!AbstractC8039i.m17076b(interfaceC9196fM15052a, AbstractC8046p.f34055a) && !AbstractC8039i.m17076b(interfaceC9196fM15052a, AbstractC8046p.f34057b)) {
                    if (arrayList7.isEmpty()) {
                        arrayList7.add(new C6960x1(AbstractC1226e.m2944e(c6879a0.m15052a()).m17084e(), C6964z.f30040a));
                    } else {
                        Iterator it2 = arrayList7.iterator();
                        while (it2.hasNext()) {
                            EnumC9199g enumC9199gMo13444f = AbstractC12138e.m21568c(((C6960x1) it2.next()).f30029a).mo13444f();
                            AbstractC6405j.m14277e(enumC9199gMo13444f, "getKind(...)");
                            if (enumC9199gMo13444f == EnumC9199g.INTERFACE || enumC9199gMo13444f == EnumC9199g.ANNOTATION_CLASS) {
                            }
                        }
                        arrayList7.add(new C6960x1(AbstractC1226e.m2944e(c6879a0.m15052a()).m17084e(), C6964z.f30040a));
                    }
                }
                return AbstractC10488k.m19783d(arrayList7);
        }
    }

    public C6961y(C6891d0 c6891d0, C6879a0 c6879a0) {
        this.f30034a = 0;
        this.f30036c = c6891d0;
        this.f30035b = c6879a0;
    }
}
