package p225iw;

import aq.C0726b0;
import cx.C3575a;
import cx.InterfaceC3579e;
import gw.C5195f;
import gw.C5196g;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7332o;
import mu.C7339v;
import mx.C7404l;
import mx.InterfaceC7396d;
import p004a3.C0076d;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p158fw.C4902h;
import p201hw.C5480a;
import p201hw.C5482c;
import p294lw.InterfaceC6970d;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.EnumC7023x0;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8051u;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9230v0;
import p474u9.AbstractC10064a8;
import p488uv.C10438h0;
import p488uv.C10444k0;
import p488uv.C10462u;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p522w9.AbstractC11208nc;
import p522w9.AbstractC11382x1;
import p532wv.C11528f;
import p545x9.AbstractC11725g;
import p564xv.C12112e0;
import p564xv.C12116i;
import p564xv.C12124q;
import p564xv.C12128u;
import p564xv.C12131x;
import p564xv.C12133z;
import p565xw.AbstractC12138e;
import p565xw.AbstractC12149p;

/* JADX INFO: renamed from: iw.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5893y implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26477a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5864a0 f26478b;

    public /* synthetic */ C5893y(AbstractC5864a0 abstractC5864a0, int i11) {
        this.f26477a = i11;
        this.f26478b = abstractC5864a0;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0186  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0274  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char c11;
        boolean z9;
        InterfaceC6970d c12116i;
        InterfaceC6970d c12133z;
        int i11 = this.f26477a;
        AbstractC5864a0 abstractC5864a0 = this.f26478b;
        switch (i11) {
            case 0:
                C10473f name = (C10473f) obj;
                AbstractC6405j.m14278f(name, "name");
                AbstractC5864a0 abstractC5864a1 = abstractC5864a0.f26374c;
                if (abstractC5864a1 != null) {
                    return (Collection) abstractC5864a1.f26377f.invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((InterfaceC5867c) abstractC5864a0.f26376e.invoke()).mo13412f(name).iterator();
                while (it.hasNext()) {
                    C5195f c5195fM13426t = abstractC5864a0.m13426t((C12131x) it.next());
                    if (abstractC5864a0.mo13424r(c5195fM13426t)) {
                        ((C5480a) abstractC5864a0.f26373b.f3519b).f25236g.getClass();
                        arrayList.add(c5195fM13426t);
                    }
                }
                abstractC5864a0.mo13417j(arrayList, name);
                return arrayList;
            case 1:
                C10473f name2 = (C10473f) obj;
                AbstractC6405j.m14278f(name2, "name");
                AbstractC5864a0 abstractC5864a2 = abstractC5864a0.f26374c;
                if (abstractC5864a2 != null) {
                    return (InterfaceC9212m0) abstractC5864a2.f26378g.invoke(name2);
                }
                C12128u c12128uMo13408b = ((InterfaceC5867c) abstractC5864a0.f26376e.invoke()).mo13408b(name2);
                if (c12128uMo13408b != null) {
                    Field field = c12128uMo13408b.f46064a;
                    if (!field.isEnumConstant()) {
                        C6415t c6415t = new C6415t();
                        boolean z11 = !Modifier.isFinal(((Field) c12128uMo13408b.mo21539b()).getModifiers());
                        C0726b0 c12 = abstractC5864a0.f26373b;
                        C5482c c5482cM20650a = AbstractC11382x1.m20650a(c12, c12128uMo13408b);
                        C5480a c5480a = (C5480a) c12.f3519b;
                        InterfaceC9209l interfaceC9209lMo13423q = abstractC5864a0.mo13423q();
                        EnumC9237z enumC9237z = EnumC9237z.FINAL;
                        C4328o c4328oM19325a = AbstractC10064a8.m19325a(c12128uMo13408b.m21559e());
                        C10473f c10473fM21557c = c12128uMo13408b.m21557c();
                        C11528f c11528fM20734b = c5480a.f25239j.m20734b(c12128uMo13408b);
                        int i12 = 0;
                        if (Modifier.isFinal(((Field) c12128uMo13408b.mo21539b()).getModifiers()) && Modifier.isStatic(((Field) c12128uMo13408b.mo21539b()).getModifiers())) {
                            c11 = 1;
                            z9 = true;
                        } else {
                            c11 = 1;
                            z9 = false;
                        }
                        C5196g c5196gM12652h1 = C5196g.m12652h1(interfaceC9209lMo13423q, c5482cM20650a, enumC9237z, c4328oM19325a, z11, c10473fM21557c, c11528fM20734b, z9);
                        c6415t.f28155a = c5196gM12652h1;
                        c5196gM12652h1.m19696d1(null, null, null, null);
                        C0076d c0076d = (C0076d) c12.f3522e;
                        Type genericType = field.getGenericType();
                        AbstractC6405j.m14277e(genericType, "getGenericType(...)");
                        boolean z12 = genericType instanceof Class;
                        if (z12) {
                            Class cls = (Class) genericType;
                            if (cls.isPrimitive()) {
                                c12133z = new C12133z(cls);
                            } else {
                                if (!(genericType instanceof GenericArrayType) || (z12 && ((Class) genericType).isArray())) {
                                    c12116i = new C12116i(genericType);
                                } else {
                                    c12116i = genericType instanceof WildcardType ? new C12112e0((WildcardType) genericType) : new C12124q(genericType);
                                }
                                c12133z = c12116i;
                            }
                        } else {
                            if (genericType instanceof GenericArrayType) {
                                c12116i = new C12116i(genericType);
                            } else {
                                c12116i = new C12116i(genericType);
                            }
                            c12133z = c12116i;
                        }
                        AbstractC7022x abstractC7022xM203J = c0076d.m203J(c12133z, AbstractC11208nc.m20503a(EnumC7023x0.COMMON, false, null, 7));
                        if ((AbstractC8039i.m17071F(abstractC7022xM203J) || AbstractC8039i.m17072G(abstractC7022xM203J)) && Modifier.isFinal(((Field) c12128uMo13408b.mo21539b()).getModifiers())) {
                            Modifier.isStatic(((Field) c12128uMo13408b.mo21539b()).getModifiers());
                        }
                        C10438h0 c10438h0 = (C10438h0) c6415t.f28155a;
                        C10462u c10462uMo13422p = abstractC5864a0.mo13422p();
                        C7339v c7339v = C7339v.f30921a;
                        c10438h0.m19698g1(abstractC7022xM203J, c7339v, c10462uMo13422p, null, c7339v);
                        InterfaceC9209l interfaceC9209lMo13423q2 = abstractC5864a0.mo13423q();
                        if ((interfaceC9209lMo13423q2 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo13423q2 : null) != null) {
                            InterfaceC3579e interfaceC3579e = c5480a.f25253x;
                            C10438h0 propertyDescriptor = (C10438h0) c6415t.f28155a;
                            ((C3575a) interfaceC3579e).getClass();
                            AbstractC6405j.m14278f(propertyDescriptor, "propertyDescriptor");
                            AbstractC6405j.m14278f(c12, "c");
                            c6415t.f28155a = propertyDescriptor;
                        }
                        Object obj2 = c6415t.f28155a;
                        InterfaceC9230v0 interfaceC9230v0 = (InterfaceC9230v0) obj2;
                        AbstractC7022x type = ((C10438h0) obj2).getType();
                        if (interfaceC9230v0 == null) {
                            AbstractC12138e.m21566a(65);
                            throw null;
                        }
                        if (type == null) {
                            AbstractC12138e.m21566a(66);
                            throw null;
                        }
                        int i13 = AbstractC12138e.f46073a;
                        if (!interfaceC9230v0.mo16234b0() && !AbstractC6979c.m15149k(type)) {
                            if (AbstractC7027z0.m15227b(type)) {
                                ((C10438h0) c6415t.f28155a).m19697e1(null, new C5892x(abstractC5864a0, c12128uMo13408b, c6415t, i12));
                            } else {
                                AbstractC8039i abstractC8039iM2944e = AbstractC1226e.m2944e(interfaceC9230v0);
                                if (AbstractC8039i.m17071F(type)) {
                                    ((C10438h0) c6415t.f28155a).m19697e1(null, new C5892x(abstractC5864a0, c12128uMo13408b, c6415t, i12));
                                } else {
                                    C7404l c7404l = InterfaceC7396d.f31016a;
                                    if (c7404l.m15937a(abstractC8039iM2944e.m17098u(), type) || c7404l.m15937a(abstractC8039iM2944e.m17090k("Number").mo14055n(), type) || c7404l.m15937a(abstractC8039iM2944e.m17084e(), type) || AbstractC8051u.m17116a(type)) {
                                        ((C10438h0) c6415t.f28155a).m19697e1(null, new C5892x(abstractC5864a0, c12128uMo13408b, c6415t, i12));
                                    }
                                }
                            }
                        }
                        C4902h c4902h = c5480a.f25236g;
                        InterfaceC9212m0 interfaceC9212m0 = (InterfaceC9212m0) c6415t.f28155a;
                        c4902h.getClass();
                        if (interfaceC9212m0 != null) {
                            return (InterfaceC9212m0) c6415t.f28155a;
                        }
                        Object[] objArr = new Object[3];
                        switch (6) {
                            case 1:
                                objArr[0] = "member";
                                break;
                            case 2:
                            case 4:
                            case 6:
                            case 8:
                                objArr[0] = "descriptor";
                                break;
                            case 3:
                                objArr[0] = "element";
                                break;
                            case 5:
                                objArr[0] = "field";
                                break;
                            case 7:
                                objArr[0] = "javaClass";
                                break;
                            default:
                                objArr[0] = "fqName";
                                break;
                        }
                        objArr[c11] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                        switch (6) {
                            case 1:
                            case 2:
                                objArr[2] = "recordMethod";
                                break;
                            case 3:
                            case 4:
                                objArr[2] = "recordConstructor";
                                break;
                            case 5:
                            case 6:
                                objArr[2] = "recordField";
                                break;
                            case 7:
                            case 8:
                                objArr[2] = "recordClass";
                                break;
                            default:
                                objArr[2] = "getClassResolvedFromSource";
                                break;
                        }
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
                    }
                }
                return null;
            case 2:
                C10473f name3 = (C10473f) obj;
                AbstractC6405j.m14278f(name3, "name");
                SequencedCollection linkedHashSet = new LinkedHashSet((Collection) abstractC5864a0.f26377f.invoke(name3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : linkedHashSet) {
                    String strM21018a = AbstractC11725g.m21018a((C10444k0) obj3, 2);
                    Object arrayList2 = linkedHashMap.get(strM21018a);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strM21018a, arrayList2);
                    }
                    ((List) arrayList2).add(obj3);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        Collection collectionM21628o = AbstractC12149p.m21628o(list, C5880l.f26436c);
                        linkedHashSet.removeAll(list);
                        linkedHashSet.addAll(collectionM21628o);
                    }
                }
                abstractC5864a0.mo13419m(linkedHashSet, name3);
                C0726b0 c0726b0 = abstractC5864a0.f26373b;
                return AbstractC7332o.m15762v0(((C5480a) c0726b0.f3519b).f25247r.m15803e(c0726b0, linkedHashSet));
            default:
                C10473f name4 = (C10473f) obj;
                AbstractC6405j.m14278f(name4, "name");
                ArrayList arrayList3 = new ArrayList();
                AbstractC10488k.m19782a(arrayList3, abstractC5864a0.f26378g.invoke(name4));
                abstractC5864a0.mo13420n(arrayList3, name4);
                InterfaceC9209l interfaceC9209lMo13423q3 = abstractC5864a0.mo13423q();
                int i14 = AbstractC12138e.f46073a;
                if (AbstractC12138e.m21578m(interfaceC9209lMo13423q3, EnumC9199g.ANNOTATION_CLASS)) {
                    return AbstractC7332o.m15762v0(arrayList3);
                }
                C0726b0 c0726b1 = abstractC5864a0.f26373b;
                return AbstractC7332o.m15762v0(((C5480a) c0726b1.f3519b).f25247r.m15803e(c0726b1, arrayList3));
        }
    }
}
