package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0395s {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f1722c = 0;

    /* JADX INFO: renamed from: a */
    public final C0358f1 f1723a = C0358f1.m956f();

    /* JADX INFO: renamed from: b */
    public boolean f1724b;

    static {
        new C0395s(0);
    }

    public C0395s() {
    }

    /* JADX INFO: renamed from: b */
    public static void m1189b(C0377m c0377m, EnumC0415y1 enumC0415y1, int i11, Object obj) {
        if (enumC0415y1 == EnumC0415y1.GROUP) {
            c0377m.m1123C(i11, 3);
            ((AbstractC0340a) obj).mo887b(c0377m);
            c0377m.m1123C(i11, 4);
        }
        c0377m.m1123C(i11, enumC0415y1.m1232b());
        switch (AbstractC0392r.f1719b[enumC0415y1.ordinal()]) {
            case 1:
                c0377m.m1144w(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                c0377m.m1142u(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                c0377m.m1127G(((Long) obj).longValue());
                break;
            case 4:
                c0377m.m1127G(((Long) obj).longValue());
                break;
            case 5:
                c0377m.m1146y(((Integer) obj).intValue());
                break;
            case 6:
                c0377m.m1144w(((Long) obj).longValue());
                break;
            case 7:
                c0377m.m1142u(((Integer) obj).intValue());
                break;
            case 8:
                c0377m.m1136o(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((AbstractC0340a) obj).mo887b(c0377m);
                break;
            case 10:
                AbstractC0340a abstractC0340a = (AbstractC0340a) obj;
                c0377m.getClass();
                c0377m.m1125E(((AbstractC0341a0) abstractC0340a).mo886a(null));
                abstractC0340a.mo887b(c0377m);
                break;
            case 11:
                if (!(obj instanceof C0356f)) {
                    c0377m.m1122B((String) obj);
                } else {
                    c0377m.m1140s((C0356f) obj);
                }
                break;
            case 12:
                if (!(obj instanceof C0356f)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0377m.m1125E(length);
                    c0377m.m1137p(bArr, 0, length);
                } else {
                    c0377m.m1140s((C0356f) obj);
                }
                break;
            case 13:
                c0377m.m1125E(((Integer) obj).intValue());
                break;
            case 14:
                c0377m.m1142u(((Integer) obj).intValue());
                break;
            case 15:
                c0377m.m1144w(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0377m.m1125E((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0377m.m1127G((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                c0377m.m1146y(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1190a() {
        if (this.f1724b) {
            return;
        }
        C0358f1 c0358f1 = this.f1723a;
        int size = c0358f1.f1638a.size();
        for (int i11 = 0; i11 < size; i11++) {
            Map.Entry entryM959c = c0358f1.m959c(i11);
            if (entryM959c.getValue() instanceof AbstractC0341a0) {
                AbstractC0341a0 abstractC0341a0 = (AbstractC0341a0) entryM959c.getValue();
                abstractC0341a0.getClass();
                C0342a1 c0342a1 = C0342a1.f1611c;
                c0342a1.getClass();
                c0342a1.m897a(abstractC0341a0.getClass()).mo906b(abstractC0341a0);
                abstractC0341a0.m894h();
            }
        }
        if (!c0358f1.f1640c) {
            if (c0358f1.f1638a.size() > 0) {
                c0358f1.m959c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c0358f1.m960d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0358f1.f1640c) {
            c0358f1.f1639b = c0358f1.f1639b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c0358f1.f1639b);
            c0358f1.f1642e = c0358f1.f1642e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c0358f1.f1642e);
            c0358f1.f1640c = true;
        }
        this.f1724b = true;
    }

    public final Object clone() {
        C0395s c0395s = new C0395s();
        C0358f1 c0358f1 = this.f1723a;
        if (c0358f1.f1638a.size() > 0) {
            Map.Entry entryM959c = c0358f1.m959c(0);
            if (entryM959c.getKey() != null) {
                throw new ClassCastException();
            }
            entryM959c.getValue();
            throw null;
        }
        Iterator it = c0358f1.m960d().iterator();
        if (!it.hasNext()) {
            return c0395s;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0395s) {
            return this.f1723a.equals(((C0395s) obj).f1723a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1723a.hashCode();
    }

    public C0395s(int i11) {
        m1190a();
        m1190a();
    }
}
