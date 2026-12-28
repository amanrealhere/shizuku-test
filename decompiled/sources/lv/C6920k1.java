package lv;

import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.C7323g0;
import p021ay.C0875c0;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4335v;
import p129ew.C4328o;
import p358ov.AbstractC8034d;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p488uv.C10457r;
import p489uw.C10469b;
import p489uw.C10473f;
import p511vw.C10823g;
import p522w9.AbstractC11323te;
import p565xw.AbstractC12138e;
import p566xx.C12161k;
import p566xx.C12163m;
import pw.C8314j0;
import q00.AbstractC8471a;
import tw.C9896d;
import tw.C9900h;

/* JADX INFO: renamed from: lv.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6920k1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29939a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6939q1 f29940b;

    public /* synthetic */ C6920k1(AbstractC6939q1 abstractC6939q1, int i11) {
        this.f29939a = i11;
        this.f29940b = abstractC6939q1;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C10457r c10457rMo16239g0;
        boolean zMo13018n;
        Class<?> enclosingClass;
        int i11 = this.f29939a;
        int i12 = 2;
        AbstractC6939q1 abstractC6939q1 = this.f29940b;
        boolean z9 = true;
        switch (i11) {
            case 0:
                C10469b c10469b = AbstractC6909h2.f29920a;
                InterfaceC9212m0 interfaceC9212m0Mo15100q = abstractC6939q1.mo15100q();
                AbstractC6911i0 abstractC6911i0 = abstractC6939q1.f29975H;
                AbstractC11323te abstractC11323teM15073b = AbstractC6909h2.m15073b(interfaceC9212m0Mo15100q);
                if (!(abstractC11323teM15073b instanceof C6934p)) {
                    if (abstractC11323teM15073b instanceof C6928n) {
                        return ((C6928n) abstractC11323teM15073b).f29951a;
                    }
                    if ((abstractC11323teM15073b instanceof C6931o) || (abstractC11323teM15073b instanceof C6937q)) {
                        return null;
                    }
                    throw new C0436e0(7);
                }
                C6934p c6934p = (C6934p) abstractC11323teM15073b;
                C8314j0 c8314j0 = c6934p.f29962b;
                InterfaceC9212m0 interfaceC9212m0 = c6934p.f29961a;
                C10823g c10823g = C9900h.f40568a;
                C9896d c9896dM19131b = C9900h.m19131b(c8314j0, c6934p.f29964d, c6934p.f29965e, true);
                if (c9896dM19131b == null) {
                    return null;
                }
                if (interfaceC9212m0.mo16238f() != EnumC9187c.FAKE_OVERRIDE) {
                    InterfaceC9209l interfaceC9209lMo14041j = interfaceC9212m0.mo14041j();
                    if (interfaceC9209lMo14041j == null) {
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "companionObject", "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil", "isClassCompanionObjectWithBackingFieldsInOuter"));
                    }
                    if (AbstractC12138e.m21577l(interfaceC9209lMo14041j)) {
                        InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9209lMo14041j.mo14041j();
                        if (AbstractC12138e.m21578m(interfaceC9209lMo14041j2, EnumC9199g.CLASS) || AbstractC12138e.m21578m(interfaceC9209lMo14041j2, EnumC9199g.ENUM_CLASS)) {
                            InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j;
                            LinkedHashSet linkedHashSet = AbstractC8034d.f34007a;
                            if (AbstractC12138e.m21577l(interfaceC9196f)) {
                                LinkedHashSet linkedHashSet2 = AbstractC8034d.f34007a;
                                C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9196f);
                                if (AbstractC7332o.m15710A(linkedHashSet2, c10469bM2945f != null ? c10469bM2945f.m19757e() : null)) {
                                    if (AbstractC12138e.m21577l(interfaceC9212m0.mo14041j())) {
                                        c10457rMo16239g0 = interfaceC9212m0.mo16239g0();
                                        if (c10457rMo16239g0 == null && c10457rMo16239g0.getAnnotations().mo13018n(AbstractC4335v.f21640a)) {
                                            zMo13018n = true;
                                        } else {
                                            zMo13018n = interfaceC9212m0.getAnnotations().mo13018n(AbstractC4335v.f21640a);
                                        }
                                        if (!zMo13018n) {
                                            z9 = false;
                                        }
                                    } else {
                                        z9 = false;
                                    }
                                }
                            }
                        } else if (AbstractC12138e.m21577l(interfaceC9212m0.mo14041j())) {
                            z9 = false;
                        } else {
                            c10457rMo16239g0 = interfaceC9212m0.mo16239g0();
                            if (c10457rMo16239g0 == null) {
                                zMo13018n = interfaceC9212m0.getAnnotations().mo13018n(AbstractC4335v.f21640a);
                            } else {
                                zMo13018n = interfaceC9212m0.getAnnotations().mo13018n(AbstractC4335v.f21640a);
                            }
                            if (!zMo13018n) {
                                z9 = false;
                            }
                        }
                    } else if (AbstractC12138e.m21577l(interfaceC9212m0.mo14041j())) {
                        z9 = false;
                    } else {
                        c10457rMo16239g0 = interfaceC9212m0.mo16239g0();
                        if (c10457rMo16239g0 == null) {
                            zMo13018n = interfaceC9212m0.getAnnotations().mo13018n(AbstractC4335v.f21640a);
                        } else {
                            zMo13018n = interfaceC9212m0.getAnnotations().mo13018n(AbstractC4335v.f21640a);
                        }
                        if (!zMo13018n) {
                            z9 = false;
                        }
                    }
                } else {
                    z9 = false;
                }
                if (z9 || C9900h.m19133d(c8314j0)) {
                    enclosingClass = abstractC6911i0.mo14264f().getEnclosingClass();
                } else {
                    InterfaceC9209l interfaceC9209lMo14041j3 = interfaceC9212m0.mo14041j();
                    enclosingClass = interfaceC9209lMo14041j3 instanceof InterfaceC9196f ? AbstractC6917j2.m15094j((InterfaceC9196f) interfaceC9209lMo14041j3) : abstractC6911i0.mo14264f();
                }
                if (enclosingClass == null) {
                    return null;
                }
                try {
                    return enclosingClass.getDeclaredField(c9896dM19131b.f40559b);
                } catch (NoSuchFieldException unused) {
                    return null;
                }
            default:
                AbstractC6911i0 abstractC6911i1 = abstractC6939q1.f29975H;
                String name = abstractC6939q1.f29976L;
                String signature = abstractC6939q1.f29977M;
                abstractC6911i1.getClass();
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(signature, "signature");
                C12163m c12163m = AbstractC6911i0.f29922a;
                c12163m.getClass();
                Matcher matcher = c12163m.f46120a.matcher(signature);
                AbstractC6405j.m14277e(matcher, "matcher(...)");
                C12161k c12161k = matcher.matches() ? new C12161k(matcher, signature) : null;
                if (c12161k != null) {
                    String str = (String) ((C7323g0) c12161k.m21635a()).get(1);
                    InterfaceC9212m0 interfaceC9212m0Mo15066r = abstractC6911i1.mo15066r(Integer.parseInt(str));
                    if (interfaceC9212m0Mo15066r != null) {
                        return interfaceC9212m0Mo15066r;
                    }
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("Local property #", str, " not found in ");
                    sbM8501r.append(abstractC6911i1.mo14264f());
                    throw new C0875c0(sbM8501r.toString());
                }
                Collection collectionMo15067u = abstractC6911i1.mo15067u(C10473f.m19773e(name));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionMo15067u) {
                    if (AbstractC6405j.m14274b(AbstractC6909h2.m15073b((InterfaceC9212m0) obj).mo15106a(), signature)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbM17555p = AbstractC8471a.m17555p("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    sbM17555p.append(abstractC6911i1);
                    throw new C0875c0(sbM17555p.toString());
                }
                if (arrayList.size() == 1) {
                    return (InterfaceC9212m0) AbstractC7332o.m15749k0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    C4328o visibility = ((InterfaceC9212m0) obj2).getVisibility();
                    Object arrayList2 = linkedHashMap.get(visibility);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                Collection collectionValues = AbstractC7315c0.m15649c(linkedHashMap, new C6906h(i12)).values();
                AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                List list = (List) AbstractC7332o.m15728P(collectionValues);
                if (list.size() == 1) {
                    return (InterfaceC9212m0) AbstractC7332o.m15720H(list);
                }
                String strM15727O = AbstractC7332o.m15727O(abstractC6911i1.mo15067u(C10473f.m19773e(name)), "\n", null, null, C6886c.f29877L, 30);
                StringBuilder sbM17555p2 = AbstractC8471a.m17555p("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbM17555p2.append(abstractC6911i1);
                sbM17555p2.append(':');
                sbM17555p2.append(strM15727O.length() == 0 ? " no members found" : "\n".concat(strM15727O));
                throw new C0875c0(sbM17555p2.toString());
        }
    }
}
