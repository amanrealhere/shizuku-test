package p511vw;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p036bq.C1192c;

/* JADX INFO: renamed from: vw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C10827i {

    /* JADX INFO: renamed from: c */
    public static final C10827i f43151c = new C10827i(0);

    /* JADX INFO: renamed from: a */
    public final C10812a0 f43152a = new C10812a0(16);

    /* JADX INFO: renamed from: b */
    public boolean f43153b;

    public C10827i() {
    }

    /* JADX INFO: renamed from: c */
    public static int m20196c(EnumC10834l0 enumC10834l0, Object obj) {
        switch (AbstractC10825h.f43150b[enumC10834l0.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return C1192c.m2869i(((Long) obj).longValue());
            case 4:
                return C1192c.m2869i(((Long) obj).longValue());
            case 5:
                return C1192c.m2865d(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return C1192c.m2868h(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e2) {
                    throw new RuntimeException("UTF-8 not supported.", e2);
                }
            case 10:
                if (obj instanceof AbstractC10817d) {
                    AbstractC10817d abstractC10817d = (AbstractC10817d) obj;
                    return abstractC10817d.size() + C1192c.m2868h(abstractC10817d.size());
                }
                byte[] bArr = (byte[]) obj;
                return C1192c.m2868h(bArr.length) + bArr.length;
            case 11:
                return C1192c.m2868h(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return C1192c.m2868h((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return C1192c.m2869i((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((AbstractC10811a) obj).mo17392c();
            case 17:
                return C1192c.m2867g((AbstractC10811a) obj);
            case 18:
                return obj instanceof InterfaceC10840q ? C1192c.m2865d(((InterfaceC10840q) obj).mo17401a()) : C1192c.m2865d(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m20197d(C10837n c10837n, Object obj) {
        EnumC10834l0 enumC10834l0 = c10837n.f43160b;
        int i11 = c10837n.f43159a;
        if (!c10837n.f43161c) {
            int iM2870k = C1192c.m2870k(i11);
            if (enumC10834l0 == EnumC10834l0.GROUP) {
                iM2870k *= 2;
            }
            return m20196c(enumC10834l0, obj) + iM2870k;
        }
        int iM20196c = 0;
        for (Object obj2 : (List) obj) {
            int iM2870k2 = C1192c.m2870k(i11);
            if (enumC10834l0 == EnumC10834l0.GROUP) {
                iM2870k2 *= 2;
            }
            iM20196c += m20196c(enumC10834l0, obj2) + iM2870k2;
        }
        return iM20196c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m20198e(Map.Entry entry) {
        C10837n c10837n = (C10837n) entry.getKey();
        if (c10837n.f43160b.m20209a() != EnumC10836m0.MESSAGE) {
            return true;
        }
        if (!c10837n.f43161c) {
            Object value = entry.getValue();
            if (value instanceof AbstractC10811a) {
                return ((AbstractC10811a) value).mo17391b();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((AbstractC10811a) it.next()).mo17391b()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static Object m20199h(C10819e c10819e, EnumC10834l0 enumC10834l0) {
        switch (AbstractC10825h.f43150b[enumC10834l0.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(c10819e.m20181j()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(c10819e.m20180i()));
            case 3:
                return Long.valueOf(c10819e.m20183l());
            case 4:
                return Long.valueOf(c10819e.m20183l());
            case 5:
                return Integer.valueOf(c10819e.m20182k());
            case 6:
                return Long.valueOf(c10819e.m20181j());
            case 7:
                return Integer.valueOf(c10819e.m20180i());
            case 8:
                return Boolean.valueOf(c10819e.m20183l() != 0);
            case 9:
                int iM20182k = c10819e.m20182k();
                int i11 = c10819e.f43132b;
                int i12 = c10819e.f43134d;
                if (iM20182k > i11 - i12 || iM20182k <= 0) {
                    return iM20182k == 0 ? "" : new String(c10819e.m20179h(iM20182k), "UTF-8");
                }
                String str = new String(c10819e.f43131a, i12, iM20182k, "UTF-8");
                c10819e.f43134d += iM20182k;
                return str;
            case 10:
                return c10819e.m20176e();
            case 11:
                return Integer.valueOf(c10819e.m20182k());
            case 12:
                return Integer.valueOf(c10819e.m20180i());
            case 13:
                return Long.valueOf(c10819e.m20181j());
            case 14:
                int iM20182k2 = c10819e.m20182k();
                return Integer.valueOf((-(iM20182k2 & 1)) ^ (iM20182k2 >>> 1));
            case 15:
                long jM20183l = c10819e.m20183l();
                return Long.valueOf((-(jM20183l & 1)) ^ (jM20183l >>> 1));
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX INFO: renamed from: j */
    public static void m20200j(EnumC10834l0 enumC10834l0, Object obj) {
        obj.getClass();
        boolean z9 = true;
        boolean z11 = false;
        switch (AbstractC10825h.f43149a[enumC10834l0.m20209a().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof AbstractC10817d) && !(obj instanceof byte[])) {
                    z9 = false;
                }
                z11 = z9;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof InterfaceC10840q)) {
                    z9 = false;
                }
                z11 = z9;
                break;
            case 9:
                z11 = obj instanceof AbstractC10811a;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m20201k(C1192c c1192c, EnumC10834l0 enumC10834l0, Object obj) throws IOException {
        switch (AbstractC10825h.f43150b[enumC10834l0.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                c1192c.getClass();
                c1192c.m2873B(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                c1192c.getClass();
                c1192c.m2872A(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                c1192c.m2875D(((Long) obj).longValue());
                break;
            case 4:
                c1192c.m2875D(((Long) obj).longValue());
                break;
            case 5:
                c1192c.m2888u(((Integer) obj).intValue());
                break;
            case 6:
                c1192c.m2873B(((Long) obj).longValue());
                break;
            case 7:
                c1192c.m2872A(((Integer) obj).intValue());
                break;
            case 8:
                c1192c.m2891x(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                c1192c.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                c1192c.m2874C(bytes.length);
                c1192c.m2893z(bytes);
                break;
            case 10:
                if (!(obj instanceof AbstractC10817d)) {
                    byte[] bArr = (byte[]) obj;
                    c1192c.getClass();
                    c1192c.m2874C(bArr.length);
                    c1192c.m2893z(bArr);
                } else {
                    AbstractC10817d abstractC10817d = (AbstractC10817d) obj;
                    c1192c.getClass();
                    c1192c.m2874C(abstractC10817d.size());
                    c1192c.m2892y(abstractC10817d);
                }
                break;
            case 11:
                c1192c.m2874C(((Integer) obj).intValue());
                break;
            case 12:
                c1192c.m2872A(((Integer) obj).intValue());
                break;
            case 13:
                c1192c.m2873B(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                c1192c.m2874C((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                c1192c.m2875D((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                c1192c.getClass();
                ((AbstractC10811a) obj).mo17395f(c1192c);
                break;
            case 17:
                c1192c.m2890w((AbstractC10811a) obj);
                break;
            case 18:
                if (!(obj instanceof InterfaceC10840q)) {
                    c1192c.m2888u(((Integer) obj).intValue());
                } else {
                    c1192c.m2888u(((InterfaceC10840q) obj).mo17401a());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20202a(C10837n c10837n, Object obj) {
        List arrayList;
        if (!c10837n.f43161c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m20200j(c10837n.f43160b, obj);
        C10812a0 c10812a0 = this.f43152a;
        Object obj2 = c10812a0.get(c10837n);
        if (obj2 == null) {
            arrayList = new ArrayList();
            c10812a0.put(c10837n, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C10827i clone() {
        C10812a0 c10812a0;
        C10827i c10827i = new C10827i();
        int i11 = 0;
        while (true) {
            c10812a0 = this.f43152a;
            if (i11 >= c10812a0.f43118b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c10812a0.f43118b.get(i11);
            c10827i.m20206i((C10837n) entry.getKey(), entry.getValue());
            i11++;
        }
        for (Map.Entry entry2 : c10812a0.m20147c()) {
            c10827i.m20206i((C10837n) entry2.getKey(), entry2.getValue());
        }
        return c10827i;
    }

    /* JADX INFO: renamed from: f */
    public final void m20204f() {
        if (this.f43153b) {
            return;
        }
        C10812a0 c10812a0 = this.f43152a;
        if (!c10812a0.f43120d) {
            for (int i11 = 0; i11 < c10812a0.f43118b.size(); i11++) {
                Map.Entry entry = (Map.Entry) c10812a0.f43118b.get(i11);
                if (((C10837n) entry.getKey()).f43161c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : c10812a0.m20147c()) {
                if (((C10837n) entry2.getKey()).f43161c) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!c10812a0.f43120d) {
            c10812a0.f43119c = c10812a0.f43119c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c10812a0.f43119c);
            c10812a0.f43120d = true;
        }
        this.f43153b = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m20205g(Map.Entry entry) {
        C10837n c10837n = (C10837n) entry.getKey();
        Object value = entry.getValue();
        boolean z9 = c10837n.f43161c;
        C10812a0 c10812a0 = this.f43152a;
        if (z9) {
            Object arrayList = c10812a0.get(c10837n);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            c10812a0.put(c10837n, arrayList);
            return;
        }
        if (c10837n.f43160b.m20209a() != EnumC10836m0.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            c10812a0.put(c10837n, value);
            return;
        }
        Object obj2 = c10812a0.get(c10837n);
        if (obj2 != null) {
            c10812a0.put(c10837n, ((AbstractC10811a) obj2).mo17394e().mo17380e((AbstractC10839p) ((AbstractC10811a) value)).mo17378c());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        c10812a0.put(c10837n, value);
    }

    /* JADX INFO: renamed from: i */
    public final void m20206i(C10837n c10837n, Object obj) {
        boolean z9 = c10837n.f43161c;
        EnumC10834l0 enumC10834l0 = c10837n.f43160b;
        if (!z9) {
            m20200j(enumC10834l0, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m20200j(enumC10834l0, it.next());
            }
            obj = arrayList;
        }
        this.f43152a.put(c10837n, obj);
    }

    public C10827i(int i11) {
        m20204f();
    }
}
