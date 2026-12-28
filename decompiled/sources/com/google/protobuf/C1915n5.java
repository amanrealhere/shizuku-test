package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.n5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1915n5 {

    /* JADX INFO: renamed from: d */
    public static final C1915n5 f7864d;

    /* JADX INFO: renamed from: a */
    public final C1871j9 f7865a;

    /* JADX INFO: renamed from: b */
    public boolean f7866b;

    /* JADX INFO: renamed from: c */
    public boolean f7867c;

    static {
        C1915n5 c1915n5 = new C1915n5(C1871j9.m4166g());
        c1915n5.m4349q();
        f7864d = c1915n5;
    }

    public C1915n5() {
        this.f7865a = C1871j9.m4166g();
    }

    /* JADX INFO: renamed from: b */
    public static C1871j9 m4328b(C1871j9 c1871j9, boolean z9, boolean z11) {
        C1871j9 c1871j9M4166g = C1871j9.m4166g();
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            m4329c(c1871j9M4166g, c1871j9.m4169c(i11), z9, z11);
        }
        Iterator it = c1871j9.m4170d().iterator();
        while (it.hasNext()) {
            m4329c(c1871j9M4166g, (Map.Entry) it.next(), z9, z11);
        }
        return c1871j9M4166g;
    }

    /* JADX INFO: renamed from: c */
    public static void m4329c(C1871j9 c1871j9, Map.Entry entry, boolean z9, boolean z11) {
        InterfaceC1903m5 interfaceC1903m5 = (InterfaceC1903m5) entry.getKey();
        Object value = entry.getValue();
        if (z11 && (value instanceof C1881k7)) {
            c1871j9.put(interfaceC1903m5, ((C1881k7) value).m4228a());
        } else if (z9 && (value instanceof List)) {
            c1871j9.put(interfaceC1903m5, new ArrayList((List) value));
        } else {
            c1871j9.put(interfaceC1903m5, value);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m4330d(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static int m4331e(EnumC2004ua enumC2004ua, Object obj) {
        int iMo3885k;
        int iM4645m;
        switch (AbstractC1879k5.f7739b[enumC2004ua.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = AbstractC1993u.f8112b;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC1993u.f8112b;
                return 4;
            case 3:
                return AbstractC1993u.m4646n(((Long) obj).longValue());
            case 4:
                return AbstractC1993u.m4646n(((Long) obj).longValue());
            case 5:
                return AbstractC1993u.m4646n(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC1993u.f8112b;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC1993u.f8112b;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC1993u.f8112b;
                return 1;
            case 9:
                Logger logger6 = AbstractC1993u.f8112b;
                return ((InterfaceC1870j8) obj).mo3885k();
            case 10:
                if (obj instanceof C1881k7) {
                    return AbstractC1993u.m4639g((C1881k7) obj);
                }
                Logger logger7 = AbstractC1993u.f8112b;
                iMo3885k = ((InterfaceC1870j8) obj).mo3885k();
                iM4645m = AbstractC1993u.m4645m(iMo3885k);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    return AbstractC1993u.m4643k((String) obj);
                }
                Logger logger8 = AbstractC1993u.f8112b;
                iMo3885k = ((ByteString) obj).size();
                iM4645m = AbstractC1993u.m4645m(iMo3885k);
                break;
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    Logger logger9 = AbstractC1993u.f8112b;
                    iMo3885k = ((byte[]) obj).length;
                    iM4645m = AbstractC1993u.m4645m(iMo3885k);
                } else {
                    Logger logger10 = AbstractC1993u.f8112b;
                    iMo3885k = ((ByteString) obj).size();
                    iM4645m = AbstractC1993u.m4645m(iMo3885k);
                }
                break;
            case 13:
                return AbstractC1993u.m4645m(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger11 = AbstractC1993u.f8112b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger12 = AbstractC1993u.f8112b;
                return 8;
            case 16:
                return AbstractC1993u.m4641i(((Integer) obj).intValue());
            case 17:
                return AbstractC1993u.m4642j(((Long) obj).longValue());
            case 18:
                return obj instanceof InterfaceC1988t6 ? AbstractC1993u.m4646n(((InterfaceC1988t6) obj).mo3888a()) : AbstractC1993u.m4646n(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM4645m + iMo3885k;
    }

    /* JADX INFO: renamed from: f */
    public static int m4332f(InterfaceC1903m5 interfaceC1903m5, Object obj) {
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        EnumC2004ua enumC2004uaM4205q = c1878k4.m4205q();
        int i11 = c1878k4.f7734d.f8154e;
        if (!c1878k4.m4213y()) {
            int iM4644l = AbstractC1993u.m4644l(i11);
            if (enumC2004uaM4205q == EnumC2004ua.GROUP) {
                iM4644l *= 2;
            }
            return m4331e(enumC2004uaM4205q, obj) + iM4644l;
        }
        List list = (List) obj;
        int size = list.size();
        int i12 = 0;
        if (c1878k4.m4212x()) {
            if (list.isEmpty()) {
                return 0;
            }
            int iM4331e = 0;
            while (i12 < size) {
                iM4331e += m4331e(enumC2004uaM4205q, list.get(i12));
                i12++;
            }
            return AbstractC1993u.m4645m(iM4331e) + AbstractC1993u.m4644l(i11) + iM4331e;
        }
        int iM4331e2 = 0;
        while (i12 < size) {
            Object obj2 = list.get(i12);
            int iM4644l2 = AbstractC1993u.m4644l(i11);
            if (enumC2004uaM4205q == EnumC2004ua.GROUP) {
                iM4644l2 *= 2;
            }
            iM4331e2 += m4331e(enumC2004uaM4205q, obj2) + iM4644l2;
            i12++;
        }
        return iM4331e2;
    }

    /* JADX INFO: renamed from: j */
    public static int m4333j(Map.Entry entry) {
        InterfaceC1903m5 interfaceC1903m5 = (InterfaceC1903m5) entry.getKey();
        Object value = entry.getValue();
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        if (c1878k4.m4204p() != EnumC2016va.MESSAGE || c1878k4.m4213y() || c1878k4.m4212x()) {
            return m4332f(c1878k4, value);
        }
        if (!(value instanceof C1881k7)) {
            int i11 = ((C1878k4) ((InterfaceC1903m5) entry.getKey())).f7734d.f8154e;
            return AbstractC1993u.m4640h(3, (InterfaceC1870j8) value) + AbstractC1993u.m4645m(i11) + AbstractC1993u.m4644l(2) + (AbstractC1993u.m4644l(1) * 2);
        }
        int i12 = ((C1878k4) ((InterfaceC1903m5) entry.getKey())).f7734d.f8154e;
        return AbstractC1993u.m4639g((C1881k7) value) + AbstractC1993u.m4644l(3) + AbstractC1993u.m4645m(i12) + AbstractC1993u.m4644l(2) + (AbstractC1993u.m4644l(1) * 2);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m4334n(Map.Entry entry) {
        boolean zMo3882b;
        C1878k4 c1878k4 = (C1878k4) ((InterfaceC1903m5) entry.getKey());
        if (c1878k4.m4204p() == EnumC2016va.MESSAGE) {
            if (!c1878k4.m4213y()) {
                Object value = entry.getValue();
                if (value instanceof InterfaceC1882k8) {
                    return ((InterfaceC1882k8) value).mo3882b();
                }
                if (value instanceof C1881k7) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                if (obj instanceof InterfaceC1882k8) {
                    zMo3882b = ((InterfaceC1882k8) obj).mo3882b();
                } else {
                    if (!(obj instanceof C1881k7)) {
                        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                    }
                    zMo3882b = true;
                }
                if (!zMo3882b) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m4335o(EnumC2004ua enumC2004ua, Object obj) {
        Charset charset = AbstractC2048y6.f8318a;
        obj.getClass();
        switch (AbstractC1879k5.f7738a[enumC2004ua.m4678a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof InterfaceC1988t6);
            case 9:
                return (obj instanceof InterfaceC1870j8) || (obj instanceof C1881k7);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m4336t(InterfaceC1903m5 interfaceC1903m5, Object obj) {
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        if (!m4335o(c1878k4.m4205q(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(c1878k4.f7734d.f8154e), c1878k4.m4205q().m4678a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m4337u(AbstractC1993u abstractC1993u, EnumC2004ua enumC2004ua, int i11, Object obj) {
        if (enumC2004ua != EnumC2004ua.GROUP) {
            abstractC1993u.mo4578I(i11, enumC2004ua.m4679b());
            m4338v(abstractC1993u, enumC2004ua, obj);
        } else {
            abstractC1993u.mo4578I(i11, 3);
            ((InterfaceC1870j8) obj).mo3884f(abstractC1993u);
            abstractC1993u.mo4578I(i11, 4);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m4338v(AbstractC1993u abstractC1993u, EnumC2004ua enumC2004ua, Object obj) {
        switch (AbstractC1879k5.f7739b[enumC2004ua.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                abstractC1993u.getClass();
                abstractC1993u.mo4594y(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                abstractC1993u.getClass();
                abstractC1993u.mo4592w(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                abstractC1993u.mo4582M(((Long) obj).longValue());
                break;
            case 4:
                abstractC1993u.mo4582M(((Long) obj).longValue());
                break;
            case 5:
                abstractC1993u.mo4570A(((Integer) obj).intValue());
                break;
            case 6:
                abstractC1993u.mo4594y(((Long) obj).longValue());
                break;
            case 7:
                abstractC1993u.mo4592w(((Integer) obj).intValue());
                break;
            case 8:
                abstractC1993u.mo4586q(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                abstractC1993u.getClass();
                ((InterfaceC1870j8) obj).mo3884f(abstractC1993u);
                break;
            case 10:
                abstractC1993u.mo4573D((InterfaceC1870j8) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    abstractC1993u.mo4577H((String) obj);
                } else {
                    abstractC1993u.mo4590u((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC1993u.getClass();
                    abstractC1993u.mo4588s(bArr.length, bArr);
                } else {
                    abstractC1993u.mo4590u((ByteString) obj);
                }
                break;
            case 13:
                abstractC1993u.mo4580K(((Integer) obj).intValue());
                break;
            case 14:
                abstractC1993u.mo4592w(((Integer) obj).intValue());
                break;
            case 15:
                abstractC1993u.mo4594y(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC1993u.mo4580K((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC1993u.mo4582M((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof InterfaceC1988t6)) {
                    abstractC1993u.mo4570A(((Integer) obj).intValue());
                } else {
                    abstractC1993u.mo4570A(((InterfaceC1988t6) obj).mo3888a());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m4339w(InterfaceC1903m5 interfaceC1903m5, Object obj, AbstractC1993u abstractC1993u) {
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        EnumC2004ua enumC2004uaM4205q = c1878k4.m4205q();
        int i11 = c1878k4.f7734d.f8154e;
        if (!c1878k4.m4213y()) {
            if (obj instanceof C1881k7) {
                m4337u(abstractC1993u, enumC2004uaM4205q, i11, ((C1881k7) obj).m4228a());
                return;
            } else {
                m4337u(abstractC1993u, enumC2004uaM4205q, i11, obj);
                return;
            }
        }
        List list = (List) obj;
        int size = list.size();
        int i12 = 0;
        if (!c1878k4.m4212x()) {
            while (i12 < size) {
                m4337u(abstractC1993u, enumC2004uaM4205q, i11, list.get(i12));
                i12++;
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4331e = 0;
            for (int i13 = 0; i13 < size; i13++) {
                iM4331e += m4331e(enumC2004uaM4205q, list.get(i13));
            }
            abstractC1993u.mo4580K(iM4331e);
            while (i12 < size) {
                m4338v(abstractC1993u, enumC2004uaM4205q, list.get(i12));
                i12++;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m4340x(Map.Entry entry, AbstractC1993u abstractC1993u) {
        C1878k4 c1878k4 = (C1878k4) ((InterfaceC1903m5) entry.getKey());
        if (c1878k4.m4204p() != EnumC2016va.MESSAGE || c1878k4.m4213y() || c1878k4.m4212x()) {
            m4339w(c1878k4, entry.getValue(), abstractC1993u);
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof C1881k7)) {
            abstractC1993u.mo4574E(((C1878k4) ((InterfaceC1903m5) entry.getKey())).f7734d.f8154e, (InterfaceC1870j8) value);
        } else {
            abstractC1993u.mo4575F(((C1878k4) ((InterfaceC1903m5) entry.getKey())).f7734d.f8154e, ((C1881k7) value).m4229b());
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C1915n5 clone() {
        C1915n5 c1915n5 = new C1915n5();
        C1871j9 c1871j9 = this.f7865a;
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            Map.Entry entryM4169c = c1871j9.m4169c(i11);
            c1915n5.m4351s((InterfaceC1903m5) entryM4169c.getKey(), entryM4169c.getValue());
        }
        for (Map.Entry entry : c1871j9.m4170d()) {
            c1915n5.m4351s((InterfaceC1903m5) entry.getKey(), entry.getValue());
        }
        c1915n5.f7867c = this.f7867c;
        return c1915n5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1915n5) {
            return this.f7865a.equals(((C1915n5) obj).f7865a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final Map m4342g() {
        boolean z9 = this.f7867c;
        C1871j9 c1871j9 = this.f7865a;
        if (!z9) {
            return c1871j9.f7681c ? c1871j9 : Collections.unmodifiableMap(c1871j9);
        }
        C1871j9 c1871j9M4328b = m4328b(c1871j9, false, true);
        if (c1871j9.f7681c) {
            c1871j9M4328b.m4172f();
        }
        return c1871j9M4328b;
    }

    /* JADX INFO: renamed from: h */
    public final Object m4343h(C1878k4 c1878k4) {
        Object obj = this.f7865a.get(c1878k4);
        return obj instanceof C1881k7 ? ((C1881k7) obj).m4228a() : obj;
    }

    public final int hashCode() {
        return this.f7865a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final int m4344i() {
        C1871j9 c1871j9 = this.f7865a;
        int size = c1871j9.f7679a.size();
        int iM4333j = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM4333j += m4333j(c1871j9.m4169c(i11));
        }
        Iterator it = c1871j9.m4170d().iterator();
        while (it.hasNext()) {
            iM4333j += m4333j((Map.Entry) it.next());
        }
        return iM4333j;
    }

    /* JADX INFO: renamed from: k */
    public final int m4345k() {
        C1871j9 c1871j9 = this.f7865a;
        int size = c1871j9.f7679a.size();
        int iM4332f = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Map.Entry entryM4169c = c1871j9.m4169c(i11);
            iM4332f += m4332f((InterfaceC1903m5) entryM4169c.getKey(), entryM4169c.getValue());
        }
        for (Map.Entry entry : c1871j9.m4170d()) {
            iM4332f += m4332f((InterfaceC1903m5) entry.getKey(), entry.getValue());
        }
        return iM4332f;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4346l(C1878k4 c1878k4) {
        if (c1878k4.m4213y()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f7865a.get(c1878k4) != null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m4347m() {
        C1871j9 c1871j9 = this.f7865a;
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!m4334n(c1871j9.m4169c(i11))) {
                return false;
            }
        }
        Iterator it = c1871j9.m4170d().iterator();
        while (it.hasNext()) {
            if (!m4334n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final Iterator m4348p() {
        C1871j9 c1871j9 = this.f7865a;
        if (c1871j9.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f7867c ? new C1869j7(((C0367i1) c1871j9.entrySet()).iterator()) : ((C0367i1) c1871j9.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: q */
    public final void m4349q() {
        if (this.f7866b) {
            return;
        }
        C1871j9 c1871j9 = this.f7865a;
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            Map.Entry entryM4169c = c1871j9.m4169c(i11);
            if (entryM4169c.getValue() instanceof AbstractC1940p6) {
                ((AbstractC1940p6) entryM4169c.getValue()).m4463D();
            }
        }
        c1871j9.m4172f();
        this.f7866b = true;
    }

    /* JADX INFO: renamed from: r */
    public final void m4350r(Map.Entry entry) {
        InterfaceC1903m5 interfaceC1903m5 = (InterfaceC1903m5) entry.getKey();
        Object value = entry.getValue();
        boolean z9 = value instanceof C1881k7;
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        boolean zM4213y = c1878k4.m4213y();
        C1871j9 c1871j9 = this.f7865a;
        if (zM4213y) {
            if (z9) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objM4343h = m4343h(c1878k4);
            if (objM4343h == null) {
                objM4343h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM4343h).add(m4330d(it.next()));
            }
            c1871j9.put(c1878k4, objM4343h);
            return;
        }
        if (c1878k4.m4204p() != EnumC2016va.MESSAGE) {
            if (z9) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            c1871j9.put(c1878k4, m4330d(value));
            return;
        }
        Object objM4343h2 = m4343h(c1878k4);
        if (objM4343h2 != null) {
            if (z9) {
                value = ((C1881k7) value).m4228a();
            }
            c1871j9.put(c1878k4, ((AbstractC1752a) ((InterfaceC1870j8) objM4343h2).mo3883d()).mo3863J((AbstractC1777c) ((InterfaceC1870j8) value)).mo3874z());
        } else {
            c1871j9.put(c1878k4, m4330d(value));
            if (z9) {
                this.f7867c = true;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m4351s(InterfaceC1903m5 interfaceC1903m5, Object obj) {
        C1878k4 c1878k4 = (C1878k4) interfaceC1903m5;
        if (!c1878k4.m4213y()) {
            m4336t(c1878k4, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m4336t(c1878k4, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C1881k7) {
            this.f7867c = true;
        }
        this.f7865a.put(c1878k4, obj);
    }

    public C1915n5(C1871j9 c1871j9) {
        this.f7865a = c1871j9;
        m4349q();
    }
}
