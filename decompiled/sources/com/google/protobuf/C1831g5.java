package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.g5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1831g5 extends AbstractC1807e5 {

    /* JADX INFO: renamed from: a */
    public static final long f7587a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f7588b = 0;

    static {
        try {
            f7587a = AbstractC1896la.f7806c.m4236l(AbstractC2047y5.class.getDeclaredField("c"));
        } catch (Throwable unused) {
            throw new IllegalStateException("Unable to lookup extension field offset");
        }
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: a */
    public final int mo4010a(Map.Entry entry) {
        return ((C1878k4) entry.getKey()).f7734d.f8154e;
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: b */
    public final Object mo4011b(C1795d5 c1795d5, InterfaceC1870j8 interfaceC1870j8, int i11) {
        return (C2058z4) ((C1758a5) c1795d5).f7418f.get(new C2046y4(((AbstractC1777c) interfaceC1870j8).mo3893g(), i11));
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: c */
    public final C1915n5 mo4012c(Object obj) {
        return (C1915n5) AbstractC1896la.f7806c.m4235k(f7587a, obj);
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: d */
    public final C1915n5 mo4013d(Object obj) {
        C1915n5 c1915n5Mo4012c = mo4012c(obj);
        if (!c1915n5Mo4012c.f7866b) {
            return c1915n5Mo4012c;
        }
        C1915n5 c1915n5Clone = c1915n5Mo4012c.clone();
        AbstractC1896la.m4300p(f7587a, obj, c1915n5Clone);
        return c1915n5Clone;
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: e */
    public final boolean mo4014e(InterfaceC1870j8 interfaceC1870j8) {
        return interfaceC1870j8 instanceof AbstractC2047y5;
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: f */
    public final void mo4015f(Object obj) {
        mo4012c(obj).m4349q();
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: g */
    public final Object mo4016g(Object obj, C0371k c0371k, Object obj2, C1795d5 c1795d5, C1915n5 c1915n5, Object obj3, AbstractC2027w9 abstractC2027w9) throws C1760a7 {
        Object objValueOf;
        Object objM4343h;
        List arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C2058z4 c2058z4 = (C2058z4) obj2;
        C1878k4 c1878k4 = c2058z4.f8349a;
        AbstractC1777c abstractC1777c = c2058z4.f8350b;
        int i11 = c1878k4.f7734d.f8154e;
        if (!c1878k4.m4213y() || !c1878k4.m4212x()) {
            if (c1878k4.m4205q() != EnumC2004ua.ENUM) {
                switch (AbstractC1819f5.f7568a[c1878k4.m4205q().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(c0371k.m1102y());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(c0371k.m1044Q());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(c0371k.m1053Z());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(c0371k.m1022D0());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(c0371k.m1049V());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(c0371k.m1039M());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(c0371k.m1031I());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(c0371k.m1082o());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(c0371k.m1105z0());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(c0371k.m1063e0());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(c0371k.m1071i0());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(c0371k.m1079m0());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(c0371k.m1087q0());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = c0371k.m1092t();
                        break;
                    case 16:
                        objValueOf = c0371k.m1095u0();
                        break;
                    case 17:
                        Class<?> cls = abstractC1777c.getClass();
                        c0371k.m1038L0(3);
                        InterfaceC1835g9 interfaceC1835g9M4781a = C2062z8.f8351c.m4781a(cls);
                        objValueOf = interfaceC1835g9M4781a.mo4054d();
                        c0371k.m1070i(objValueOf, interfaceC1835g9M4781a, c1795d5);
                        interfaceC1835g9M4781a.mo4052b(objValueOf);
                        break;
                    case 18:
                        Class<?> cls2 = abstractC1777c.getClass();
                        c0371k.m1038L0(2);
                        InterfaceC1835g9 interfaceC1835g9M4781a2 = C2062z8.f8351c.m4781a(cls2);
                        objValueOf = interfaceC1835g9M4781a2.mo4054d();
                        c0371k.m1078m(objValueOf, interfaceC1835g9M4781a2, c1795d5);
                        interfaceC1835g9M4781a2.mo4052b(objValueOf);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iM1049V = c0371k.m1049V();
                objValueOf = c1878k4.m4201m().m4033l(iM1049V);
                if (objValueOf == null) {
                    return AbstractC1847h9.m4097n(obj, i11, iM1049V, obj3, abstractC2027w9);
                }
            }
            if (!c1878k4.m4213y()) {
                int i12 = AbstractC1819f5.f7568a[c1878k4.m4205q().ordinal()];
                if ((i12 == 17 || i12 == 18) && (objM4343h = c1915n5.m4343h(c1878k4)) != null) {
                    objValueOf = ((InterfaceC1870j8) objM4343h).mo3883d().mo3871r((InterfaceC1870j8) objValueOf).mo3894t();
                }
                c1915n5.m4351s(c1878k4, objValueOf);
                return obj3;
            }
            c1915n5.getClass();
            if (!c1878k4.m4213y()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            C1915n5.m4336t(c1878k4, objValueOf);
            Object objM4343h2 = c1915n5.m4343h(c1878k4);
            if (objM4343h2 == null) {
                arrayList = new ArrayList();
                c1915n5.f7865a.put(c1878k4, arrayList);
            } else {
                arrayList = (List) objM4343h2;
            }
            arrayList.add(objValueOf);
            return obj3;
        }
        switch (AbstractC1819f5.f7568a[c1878k4.m4205q().ordinal()]) {
            case 1:
                arrayList2 = new ArrayList();
                c0371k.m1017B(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 2:
                arrayList2 = new ArrayList();
                c0371k.m1047T(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 3:
                arrayList2 = new ArrayList();
                c0371k.m1059c0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 4:
                arrayList2 = new ArrayList();
                c0371k.m1028G0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 5:
                arrayList2 = new ArrayList();
                c0371k.m1052Y(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 6:
                arrayList2 = new ArrayList();
                c0371k.m1043P(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 7:
                arrayList2 = new ArrayList();
                c0371k.m1037L(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 8:
                arrayList2 = new ArrayList();
                c0371k.m1088r(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 9:
                arrayList2 = new ArrayList();
                c0371k.m1020C0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 10:
                arrayList2 = new ArrayList();
                c0371k.m1069h0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 11:
                arrayList2 = new ArrayList();
                c0371k.m1077l0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 12:
                arrayList2 = new ArrayList();
                c0371k.m1085p0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 13:
                arrayList2 = new ArrayList();
                c0371k.m1093t0(arrayList2);
                arrayList3 = arrayList2;
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            case 14:
                ArrayList arrayList4 = new ArrayList();
                c0371k.m1025F(arrayList4);
                arrayList3 = new ArrayList();
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    C1842h4 c1842h4M4033l = c1878k4.m4201m().m4033l(iIntValue);
                    if (c1842h4M4033l != null) {
                        arrayList3.add(c1842h4M4033l);
                    } else {
                        obj3 = AbstractC1847h9.m4097n(obj, i11, iIntValue, obj3, abstractC2027w9);
                    }
                }
                c1915n5.m4351s(c1878k4, arrayList3);
                return obj3;
            default:
                throw new IllegalStateException("Type cannot be packed: " + c1878k4.m4205q());
        }
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: h */
    public final void mo4017h(C0371k c0371k, Object obj, C1795d5 c1795d5, C1915n5 c1915n5) {
        C2058z4 c2058z4 = (C2058z4) obj;
        C1795d5 c1795d6 = C1795d5.f7506b;
        c1915n5.m4351s(c2058z4.f8349a, new C1881k7(c2058z4.f8350b, c1795d5, c0371k.m1092t()));
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: i */
    public final void mo4018i(ByteString byteString, Object obj, C1795d5 c1795d5, C1915n5 c1915n5) {
        C2058z4 c2058z4 = (C2058z4) obj;
        AbstractC1777c abstractC1777c = c2058z4.f8350b;
        abstractC1777c.mo3886q().mo3894t();
        C1795d5 c1795d6 = C1795d5.f7506b;
        c1915n5.m4351s(c2058z4.f8349a, new C1881k7(abstractC1777c, c1795d5, byteString));
    }

    @Override // com.google.protobuf.AbstractC1807e5
    /* JADX INFO: renamed from: j */
    public final void mo4019j(C2001u7 c2001u7, Map.Entry entry) {
        C1878k4 c1878k4 = (C1878k4) entry.getKey();
        boolean zM4213y = c1878k4.m4213y();
        C2007v1 c2007v1 = c1878k4.f7734d;
        if (zM4213y) {
            int i11 = 0;
            switch (AbstractC1819f5.f7568a[c1878k4.m4205q().ordinal()]) {
                case 1:
                    AbstractC1847h9.m4100q(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 2:
                    AbstractC1847h9.m4104u(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 3:
                    AbstractC1847h9.m4107x(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 4:
                    AbstractC1847h9.m4083F(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 5:
                    AbstractC1847h9.m4106w(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 6:
                    AbstractC1847h9.m4103t(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 7:
                    AbstractC1847h9.m4102s(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 8:
                    AbstractC1847h9.m4098o(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 9:
                    AbstractC1847h9.m4082E(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 10:
                    AbstractC1847h9.m4109z(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 11:
                    AbstractC1847h9.m4078A(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 12:
                    AbstractC1847h9.m4079B(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 13:
                    AbstractC1847h9.m4080C(c2007v1.f8154e, (List) entry.getValue(), c2001u7, c1878k4.m4212x());
                    break;
                case 14:
                    List list = (List) entry.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((C1842h4) it.next()).f7613c.f8028e));
                    }
                    AbstractC1847h9.m4106w(c2007v1.f8154e, arrayList, c2001u7, c1878k4.m4212x());
                    break;
                case 15:
                    AbstractC1847h9.m4099p(c2007v1.f8154e, (List) entry.getValue(), c2001u7);
                    break;
                case 16:
                    AbstractC1847h9.m4081D(c2007v1.f8154e, (List) entry.getValue(), c2001u7);
                    break;
                case 17:
                    int i12 = c2007v1.f8154e;
                    List list2 = (List) entry.getValue();
                    Class cls = AbstractC1847h9.f7619a;
                    if (list2 != null && !list2.isEmpty()) {
                        c2001u7.getClass();
                        while (i11 < list2.size()) {
                            Object obj = list2.get(i11);
                            AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
                            abstractC1993u.mo4578I(i12, 3);
                            ((InterfaceC1870j8) obj).mo3884f(abstractC1993u);
                            abstractC1993u.mo4578I(i12, 4);
                            i11++;
                        }
                        break;
                    }
                    break;
                case 18:
                    int i13 = c2007v1.f8154e;
                    List list3 = (List) entry.getValue();
                    Class cls2 = AbstractC1847h9.f7619a;
                    if (list3 != null && !list3.isEmpty()) {
                        c2001u7.getClass();
                        while (i11 < list3.size()) {
                            ((AbstractC1993u) c2001u7.f8139b).mo4571B(i13, (InterfaceC1870j8) list3.get(i11));
                            i11++;
                        }
                        break;
                    }
                    break;
            }
        }
        switch (AbstractC1819f5.f7568a[c1878k4.m4205q().ordinal()]) {
            case 1:
                int i14 = c2007v1.f8154e;
                double dDoubleValue = ((Double) entry.getValue()).doubleValue();
                AbstractC1993u abstractC1993u2 = (AbstractC1993u) c2001u7.f8139b;
                abstractC1993u2.getClass();
                abstractC1993u2.mo4593x(i14, Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                int i15 = c2007v1.f8154e;
                float fFloatValue = ((Float) entry.getValue()).floatValue();
                AbstractC1993u abstractC1993u3 = (AbstractC1993u) c2001u7.f8139b;
                abstractC1993u3.getClass();
                abstractC1993u3.mo4591v(i15, Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                c2001u7.m4676r(c2007v1.f8154e, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((AbstractC1993u) c2001u7.f8139b).mo4581L(c2007v1.f8154e, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                c2001u7.m4675q(c2007v1.f8154e, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                c2001u7.m4673o(c2007v1.f8154e, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                c2001u7.m4672n(c2007v1.f8154e, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((AbstractC1993u) c2001u7.f8139b).mo4587r(c2007v1.f8154e, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((AbstractC1993u) c2001u7.f8139b).mo4579J(c2007v1.f8154e, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((AbstractC1993u) c2001u7.f8139b).mo4591v(c2007v1.f8154e, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((AbstractC1993u) c2001u7.f8139b).mo4593x(c2007v1.f8154e, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                int i16 = c2007v1.f8154e;
                int iIntValue = ((Integer) entry.getValue()).intValue();
                ((AbstractC1993u) c2001u7.f8139b).mo4579J(i16, (iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 13:
                int i17 = c2007v1.f8154e;
                long jLongValue = ((Long) entry.getValue()).longValue();
                ((AbstractC1993u) c2001u7.f8139b).mo4581L(i17, (jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 14:
                c2001u7.m4675q(c2007v1.f8154e, ((C1842h4) entry.getValue()).f7613c.f8028e);
                break;
            case 15:
                c2001u7.m4671m(c2007v1.f8154e, (ByteString) entry.getValue());
                break;
            case 16:
                ((AbstractC1993u) c2001u7.f8139b).mo4576G(c2007v1.f8154e, (String) entry.getValue());
                break;
            case 17:
                int i18 = c2007v1.f8154e;
                Object value = entry.getValue();
                AbstractC1993u abstractC1993u4 = (AbstractC1993u) c2001u7.f8139b;
                abstractC1993u4.mo4578I(i18, 3);
                ((InterfaceC1870j8) value).mo3884f(abstractC1993u4);
                abstractC1993u4.mo4578I(i18, 4);
                break;
            case 18:
                ((AbstractC1993u) c2001u7.f8139b).mo4571B(c2007v1.f8154e, (InterfaceC1870j8) entry.getValue());
                break;
        }
    }
}
