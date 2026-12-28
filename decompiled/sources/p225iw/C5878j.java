package p225iw;

import aq.C0726b0;
import cx.C3575a;
import cx.InterfaceC3579e;
import g10.C5031p;
import gw.C5191b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.SequencedCollection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mw.C7376d;
import p004a3.C0076d;
import p027b4.C0998f;
import p129ew.AbstractC4329p;
import p129ew.AbstractC4336w;
import p129ew.C4328o;
import p201hw.C5480a;
import p201hw.C5482c;
import p201hw.InterfaceC5484e;
import p250jw.C6199a;
import p295lx.AbstractC7022x;
import p295lx.EnumC7023x0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9224s0;
import p474u9.AbstractC10064a8;
import p488uv.C10439i;
import p488uv.C10458r0;
import p522w9.AbstractC11208nc;
import p522w9.AbstractC11382x1;
import p534wx.AbstractC11564l;
import p534wx.C11558f;
import p545x9.AbstractC11725g;
import p564xv.AbstractC12106b0;
import p564xv.C12104a0;
import p564xv.C12108c0;
import p564xv.C12116i;
import p564xv.C12117j;
import p564xv.C12118k;
import p564xv.C12122o;
import p564xv.C12125r;
import p564xv.C12131x;
import sv.C9540f;
import sv.C9541g;

/* JADX INFO: renamed from: iw.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5878j implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26430a = 1;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f26431b;

    /* JADX INFO: renamed from: c */
    public final C5882n f26432c;

    public C5878j(C0726b0 c0726b0, C5882n c5882n) {
        this.f26431b = c0726b0;
        this.f26432c = c5882n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [iw.n] */
    /* JADX WARN: Type inference failed for: r1v28, types: [iw.n] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12, types: [gw.b, uv.i, uv.t] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        C5882n c5882n;
        ?? arrayList;
        ?? r13;
        ?? r1;
        Pair pair;
        List listM21558d;
        switch (this.f26430a) {
            case 0:
                C5882n c5882n2 = this.f26432c;
                C12122o c12122o = c5882n2.f26445o;
                C0726b0 c0726b0 = c5882n2.f26373b;
                InterfaceC9196f thisDescriptor = c5882n2.f26444n;
                Constructor<?>[] declaredConstructors = c12122o.f46058a.getDeclaredConstructors();
                AbstractC6405j.m14277e(declaredConstructors, "getDeclaredConstructors(...)");
                boolean z9 = false;
                List<C12125r> listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(new C11558f(AbstractC7329l.m15687d(declaredConstructors), false, C12117j.f46053a), C12118k.f46054a));
                SequencedCollection arrayList2 = new ArrayList(listM20819l.size());
                for (C12125r c12125r : listM20819l) {
                    C5482c c5482cM20650a = AbstractC11382x1.m20650a(c0726b0, c12125r);
                    C5480a c5480a = (C5480a) c0726b0.f3519b;
                    C5191b c5191bM12640q1 = C5191b.m12640q1(thisDescriptor, c5482cM20650a, z9, c5480a.f25239j.m20734b(c12125r));
                    C0726b0 c0726b1 = new C0726b0(c5480a, new C5031p(c0726b0, c5191bM12640q1, c12125r, thisDescriptor.mo13448p().size()), (Lazy) c0726b0.f3521d);
                    Constructor constructor = c12125r.f46062a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    AbstractC6405j.m14275c(genericParameterTypes);
                    if (genericParameterTypes.length == 0) {
                        listM21558d = C7339v.f30921a;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) AbstractC7329l.m15698o(1, genericParameterTypes.length, genericParameterTypes);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            throw new IllegalStateException("Illegal generic signature: " + constructor);
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) AbstractC7329l.m15698o(parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length, parameterAnnotations);
                        }
                        listM21558d = c12125r.m21558d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    C0998f c0998fM13414u = AbstractC5864a0.m13414u(c0726b1, c5191bM12640q1, listM21558d);
                    List listMo13448p = thisDescriptor.mo13448p();
                    AbstractC6405j.m14277e(listMo13448p, "getDeclaredTypeParameters(...)");
                    ArrayList typeParameters = c12125r.getTypeParameters();
                    ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(typeParameters, 10));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        InterfaceC9224s0 interfaceC9224s0Mo12495b = ((InterfaceC5484e) c0726b1.f3520c).mo12495b((C12108c0) it.next());
                        AbstractC6405j.m14275c(interfaceC9224s0Mo12495b);
                        arrayList3.add(interfaceC9224s0Mo12495b);
                    }
                    c5191bM12640q1.m19703o1((List) c0998fM13414u.f4149c, AbstractC10064a8.m19325a(c12125r.m21559e()), AbstractC7332o.m15744f0(listMo13448p, arrayList3));
                    c5191bM12640q1.mo12643h1(false);
                    c5191bM12640q1.mo12644i1(c0998fM13414u.f4148b);
                    c5191bM12640q1.m19744j1(thisDescriptor.mo14055n());
                    ((C5480a) c0726b1.f3519b).f25236g.getClass();
                    arrayList2.add(c5191bM12640q1);
                    z9 = false;
                }
                boolean zM21554g = c12122o.m21554g();
                Class cls = c12122o.f46058a;
                C0726b0 c11 = this.f26431b;
                C9540f c9540f = C9541g.f39176a;
                if (zM21554g) {
                    C5191b c5191bM12640q2 = C5191b.m12640q1(thisDescriptor, c9540f, true, ((C5480a) c0726b0.f3519b).f25239j.m20734b(c12122o));
                    ArrayList<C12104a0> arrayListM21553f = c12122o.m21553f();
                    ArrayList arrayList4 = new ArrayList(arrayListM21553f.size());
                    C6199a c6199aM20503a = AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, null, 6);
                    int i11 = 0;
                    for (C12104a0 c12104a0 : arrayListM21553f) {
                        arrayList4.add(new C10458r0(c5191bM12640q2, null, i11, c9540f, c12104a0.m21557c(), ((C0076d) c0726b0.f3522e).m203J(c12104a0.m21540f(), c6199aM20503a), false, false, false, null, ((C5480a) c0726b0.f3519b).f25239j.m20734b(c12104a0)));
                        i11++;
                        c5882n2 = c5882n2;
                    }
                    c5882n = c5882n2;
                    c5191bM12640q2.mo12644i1(false);
                    C4328o PROTECTED_AND_PACKAGE = thisDescriptor.getVisibility();
                    AbstractC6405j.m14277e(PROTECTED_AND_PACKAGE, "getVisibility(...)");
                    if (PROTECTED_AND_PACKAGE.equals(AbstractC4329p.f21624b)) {
                        PROTECTED_AND_PACKAGE = AbstractC4329p.f21625c;
                        AbstractC6405j.m14277e(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
                    }
                    c5191bM12640q2.m19702n1(arrayList4, PROTECTED_AND_PACKAGE);
                    c5191bM12640q2.mo12643h1(false);
                    c5191bM12640q2.m19744j1(thisDescriptor.mo14055n());
                    String strM21018a = AbstractC11725g.m21018a(c5191bM12640q2, 2);
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(c5191bM12640q2);
                        ((C5480a) c11.f3519b).f25236g.getClass();
                    } else {
                        Iterator it2 = arrayList2.iterator();
                        do {
                            if (!it2.hasNext()) {
                                arrayList2.add(c5191bM12640q2);
                                ((C5480a) c11.f3519b).f25236g.getClass();
                            }
                        } while (!AbstractC6405j.m14274b(AbstractC11725g.m21018a((C10439i) it2.next(), 2), strM21018a));
                    }
                } else {
                    c5882n = c5882n2;
                }
                ((C3575a) ((C5480a) c11.f3519b).f25253x).getClass();
                AbstractC6405j.m14278f(thisDescriptor, "thisDescriptor");
                AbstractC6405j.m14278f(c11, "c");
                C7376d c7376d = ((C5480a) c11.f3519b).f25247r;
                if (arrayList2.isEmpty()) {
                    boolean zIsAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (zIsAnnotation) {
                        C5480a c5480a2 = (C5480a) c0726b0.f3519b;
                        C0076d c0076d = (C0076d) c0726b0.f3522e;
                        ?? M12640q1 = C5191b.m12640q1(thisDescriptor, c9540f, true, c5480a2.f25239j.m20734b(c12122o));
                        if (zIsAnnotation) {
                            List listM21551d = c12122o.m21551d();
                            arrayList = new ArrayList(listM21551d.size());
                            C6199a c6199aM20503a2 = AbstractC11208nc.m20503a(EnumC7023x0.COMMON, true, null, 6);
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList<C12131x> arrayList6 = new ArrayList();
                            for (Object obj : listM21551d) {
                                if (AbstractC6405j.m14274b(((C12131x) obj).m21557c(), AbstractC4336w.f21643b)) {
                                    arrayList5.add(obj);
                                } else {
                                    arrayList6.add(obj);
                                }
                            }
                            arrayList5.size();
                            C12131x c12131x = (C12131x) AbstractC7332o.m15722J(arrayList5);
                            if (c12131x != null) {
                                AbstractC12106b0 abstractC12106b0M21560f = c12131x.m21560f();
                                if (abstractC12106b0M21560f instanceof C12116i) {
                                    C12116i c12116i = (C12116i) abstractC12106b0M21560f;
                                    pair = new Pair(c0076d.m202I(c12116i, c6199aM20503a2, true), c0076d.m203J(c12116i.f46051b, c6199aM20503a2));
                                } else {
                                    pair = new Pair(c0076d.m203J(abstractC12106b0M21560f, c6199aM20503a2), null);
                                }
                                ?? r5 = c5882n;
                                r5.m13472v(arrayList, M12640q1, 0, c12131x, (AbstractC7022x) pair.f28131a, (AbstractC7022x) pair.f28132b);
                                r1 = r5;
                            } else {
                                r1 = c5882n;
                            }
                            int i12 = c12131x != null ? 1 : 0;
                            int i13 = 0;
                            for (C12131x c12131x2 : arrayList6) {
                                r1.m13472v(arrayList, M12640q1, i13 + i12, c12131x2, c0076d.m203J(c12131x2.m21560f(), c6199aM20503a2), null);
                                i13++;
                            }
                        } else {
                            arrayList = Collections.EMPTY_LIST;
                        }
                        M12640q1.mo12644i1(false);
                        C4328o PROTECTED_AND_PACKAGE2 = thisDescriptor.getVisibility();
                        AbstractC6405j.m14277e(PROTECTED_AND_PACKAGE2, "getVisibility(...)");
                        if (PROTECTED_AND_PACKAGE2.equals(AbstractC4329p.f21624b)) {
                            PROTECTED_AND_PACKAGE2 = AbstractC4329p.f21625c;
                            AbstractC6405j.m14277e(PROTECTED_AND_PACKAGE2, "PROTECTED_AND_PACKAGE");
                        }
                        M12640q1.m19702n1(arrayList, PROTECTED_AND_PACKAGE2);
                        M12640q1.mo12643h1(true);
                        M12640q1.m19744j1(thisDescriptor.mo14055n());
                        ((C5480a) c0726b0.f3519b).f25236g.getClass();
                        r13 = M12640q1;
                    } else {
                        r13 = 0;
                    }
                    arrayList2 = AbstractC7333p.m15781k(r13);
                }
                return AbstractC7332o.m15762v0(c7376d.m15803e(c11, arrayList2));
            default:
                C0726b0 c12 = this.f26431b;
                InterfaceC3579e interfaceC3579e = ((C5480a) c12.f3519b).f25253x;
                InterfaceC9196f thisDescriptor2 = this.f26432c.f26444n;
                ((C3575a) interfaceC3579e).getClass();
                AbstractC6405j.m14278f(thisDescriptor2, "thisDescriptor");
                AbstractC6405j.m14278f(c12, "c");
                return AbstractC7332o.m15711A0(new ArrayList());
        }
    }

    public C5878j(C5882n c5882n, C0726b0 c0726b0) {
        this.f26432c = c5882n;
        this.f26431b = c0726b0;
    }
}
