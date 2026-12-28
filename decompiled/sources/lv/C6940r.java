package lv;

import aw.C0839n0;
import gw.InterfaceC5190a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import mu.C7339v;
import p224iv.AbstractC5841f0;
import p224iv.EnumC5849m;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5850n;
import p251jx.C6226s;
import p251jx.C6227t;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p488uv.AbstractC10434f0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10470c;
import p489uw.C10473f;
import pw.C8292b1;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: lv.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C6940r implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29981a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6949u f29982b;

    public /* synthetic */ C6940r(AbstractC6949u abstractC6949u, int i11) {
        this.f29981a = i11;
        this.f29982b = abstractC6949u;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x024a  */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Type[] lowerBounds;
        C10462u c10462uMo18460D0;
        Pair pair;
        Collection collection;
        int iM15110r;
        int i11 = this.f29981a;
        Type type = null;
        z = false;
        boolean z9 = false;
        int i12 = 1;
        AbstractC6949u abstractC6949u = this.f29982b;
        switch (i11) {
            case 0:
                return AbstractC6917j2.m15088d(abstractC6949u.mo15100q());
            case 1:
                if (abstractC6949u.isSuspend()) {
                    Object objM15730R = AbstractC7332o.m15730R(abstractC6949u.mo15097m().mo15791a());
                    ParameterizedType parameterizedType = objM15730R instanceof ParameterizedType ? (ParameterizedType) objM15730R : null;
                    if (AbstractC6405j.m14274b(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        AbstractC6405j.m14277e(actualTypeArguments, "getActualTypeArguments(...)");
                        Object objM15674H = AbstractC7329l.m15674H(actualTypeArguments);
                        WildcardType wildcardType = objM15674H instanceof WildcardType ? (WildcardType) objM15674H : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) AbstractC7329l.m15705v(lowerBounds);
                        }
                    }
                }
                return type == null ? abstractC6949u.mo15097m().getReturnType() : type;
            case 2:
                ArrayList arrayList = new ArrayList();
                InterfaceC9190d interfaceC9190dMo15100q = abstractC6949u.mo15100q();
                C10470c c10470c = AbstractC6917j2.f29930a;
                if (interfaceC9190dMo15100q.mo16232X() != null) {
                    InterfaceC9209l interfaceC9209lMo14041j = interfaceC9190dMo15100q.mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    c10462uMo18460D0 = ((InterfaceC9196f) interfaceC9209lMo14041j).mo18460D0();
                } else {
                    c10462uMo18460D0 = null;
                }
                if (c10462uMo18460D0 != null) {
                    arrayList.add(new C6880a1(abstractC6949u, arrayList.size(), EnumC5849m.INSTANCE, new C6946t(c10462uMo18460D0, 0)));
                }
                InterfaceC9190d interfaceC9190dMo15100q2 = abstractC6949u.mo15100q();
                if (interfaceC9190dMo15100q2 instanceof C6227t) {
                    C6227t c6227t = (C6227t) interfaceC9190dMo15100q2;
                    pair = new Pair(c6227t.f27630x2, c6227t.f27629w2.f34907V1);
                } else if (interfaceC9190dMo15100q2 instanceof C6226s) {
                    C6226s c6226s = (C6226s) interfaceC9190dMo15100q2;
                    pair = new Pair(c6226s.f27624u2, c6226s.f27623t2.f35099V1);
                } else if (interfaceC9190dMo15100q2 instanceof InterfaceC9210l0) {
                    InterfaceC9212m0 interfaceC9212m0M19686Z0 = ((AbstractC10434f0) ((InterfaceC9210l0) interfaceC9190dMo15100q2)).m19686Z0();
                    C6226s c6226s2 = interfaceC9212m0M19686Z0 instanceof C6226s ? (C6226s) interfaceC9212m0M19686Z0 : null;
                    if (c6226s2 != null) {
                        pair = new Pair(c6226s2.f27624u2, c6226s2.f27623t2.f35099V1);
                    } else {
                        pair = null;
                    }
                } else {
                    pair = null;
                }
                if (pair == null) {
                    collection = C7339v.f30921a;
                } else {
                    InterfaceC9244f interfaceC9244f = (InterfaceC9244f) pair.f28131a;
                    List list = (List) pair.f28132b;
                    List listMo16240h0 = interfaceC9190dMo15100q2.mo16240h0();
                    AbstractC6405j.m14277e(listMo16240h0, "getContextReceiverParameters(...)");
                    ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(listMo16240h0, 10));
                    int i13 = 0;
                    for (Object obj : listMo16240h0) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        C10462u c10462u = (C10462u) obj;
                        arrayList2.add(new C10458r0(interfaceC9190dMo15100q2, null, i13, c10462u.getAnnotations(), C10473f.m19772d(interfaceC9244f.getString(((C8292b1) list.get(i13)).f34937e)), c10462u.getType(), false, false, false, null, InterfaceC9216o0.f38079L0));
                        i13 = i14;
                    }
                    collection = arrayList2;
                }
                int size = collection.size();
                for (int i15 = 0; i15 < size; i15++) {
                    arrayList.add(new C6880a1(abstractC6949u, arrayList.size(), EnumC5849m.CONTEXT, new C6943s(i15, 1, collection)));
                }
                C10462u c10462uMo16236c0 = abstractC6949u.mo15100q().mo16236c0();
                if (c10462uMo16236c0 != null) {
                    arrayList.add(new C6880a1(abstractC6949u, arrayList.size(), EnumC5849m.EXTENSION_RECEIVER, new C6946t(c10462uMo16236c0, 1)));
                }
                return arrayList;
            case 3:
                InterfaceC9190d interfaceC9190dMo15100q3 = abstractC6949u.mo15100q();
                ArrayList arrayList3 = new ArrayList();
                if (!abstractC6949u.mo15101t()) {
                    Object objInvoke = abstractC6949u.f29996b.invoke();
                    AbstractC6405j.m14277e(objInvoke, "invoke(...)");
                    arrayList3.addAll((List) objInvoke);
                }
                int size2 = interfaceC9190dMo15100q3.mo16231Q().size();
                for (int i16 = 0; i16 < size2; i16++) {
                    arrayList3.add(new C6880a1(abstractC6949u, arrayList3.size(), EnumC5849m.VALUE, new C6943s(i16, 0, interfaceC9190dMo15100q3)));
                }
                if (abstractC6949u.m15111s() && (interfaceC9190dMo15100q3 instanceof InterfaceC5190a) && arrayList3.size() > 1) {
                    AbstractC7336s.m15787q(arrayList3, new C6906h(1));
                }
                arrayList3.trimToSize();
                return arrayList3;
            case 4:
                AbstractC7022x returnType = abstractC6949u.mo15100q().getReturnType();
                AbstractC6405j.m14275c(returnType);
                return new C6960x1(returnType, new C6940r(abstractC6949u, i12));
            case 5:
                List<InterfaceC9224s0> typeParameters = abstractC6949u.mo15100q().getTypeParameters();
                AbstractC6405j.m14277e(typeParameters, "getTypeParameters(...)");
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(typeParameters, 10));
                for (InterfaceC9224s0 interfaceC9224s0 : typeParameters) {
                    AbstractC6405j.m14275c(interfaceC9224s0);
                    arrayList4.add(new C6966z1(abstractC6949u, interfaceC9224s0));
                }
                return arrayList4;
            case 6:
                List<InterfaceC5850n> parameters = abstractC6949u.getParameters();
                int size3 = (abstractC6949u.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) abstractC6949u.f30001s.getValue()).booleanValue()) {
                    iM15110r = 0;
                    for (InterfaceC5850n interfaceC5850n : parameters) {
                        iM15110r += ((C6880a1) interfaceC5850n).f29869c == EnumC5849m.VALUE ? abstractC6949u.m15110r(interfaceC5850n) : 0;
                    }
                } else if (parameters.isEmpty()) {
                    iM15110r = 0;
                } else {
                    Iterator it = parameters.iterator();
                    iM15110r = 0;
                    while (it.hasNext()) {
                        if (((C6880a1) ((InterfaceC5850n) it.next())).f29869c == EnumC5849m.VALUE && (iM15110r = iM15110r + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                int i17 = (iM15110r + 31) / 32;
                Object[] objArr = new Object[size3 + i17 + 1];
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    C6880a1 c6880a1 = (C6880a1) ((InterfaceC5850n) it2.next());
                    boolean zM15055m = c6880a1.m15055m();
                    int i18 = c6880a1.f29868b;
                    if (zM15055m) {
                        C6960x1 c6960x1M15054g = c6880a1.m15054g();
                        C10470c c10470c2 = AbstractC6917j2.f29930a;
                        InterfaceC5836d interfaceC5836dMo13406e = c6960x1M15054g.mo13406e();
                        C6891d0 c6891d0 = interfaceC5836dMo13406e instanceof C6891d0 ? (C6891d0) interfaceC5836dMo13406e : null;
                        if (c6891d0 != null) {
                            C0839n0 c0839n0 = (C0839n0) ((C6879a0) c6891d0.f29901c.getValue()).f29853c.getValue();
                            if ((c0839n0 != null ? c0839n0.f3829m : null) != null) {
                            }
                        }
                        objArr[i18] = AbstractC6917j2.m15089e(AbstractC5841f0.m13401d(c6880a1.m15054g()));
                    }
                    if (c6880a1.m15056o()) {
                        objArr[i18] = AbstractC6949u.m15109g(c6880a1.m15054g());
                    }
                }
                for (int i19 = 0; i19 < i17; i19++) {
                    objArr[size3 + i19] = 0;
                }
                return objArr;
            default:
                List parameters2 = abstractC6949u.getParameters();
                if (!parameters2.isEmpty()) {
                    Iterator it3 = parameters2.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC6917j2.m15091g(((C6880a1) ((InterfaceC5850n) it3.next())).m15054g())) {
                            z9 = true;
                        }
                    }
                }
                return Boolean.valueOf(z9);
        }
    }
}
