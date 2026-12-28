package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.Iterator;
import java.util.Map;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C3518y {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f19285c = 0;

    /* JADX INFO: renamed from: a */
    public final C3496r1 f19286a = new C3496r1();

    /* JADX INFO: renamed from: b */
    public boolean f19287b;

    static {
        new C3518y(0);
    }

    public C3518y() {
    }

    /* JADX INFO: renamed from: b */
    public static void m10754b(AbstractC3490q abstractC3490q, EnumC3501s2 enumC3501s2, int i11, Object obj) {
        if (enumC3501s2 == EnumC3501s2.GROUP) {
            abstractC3490q.mo10678x(i11, 3);
            ((AbstractC3426a) obj).mo10434d(abstractC3490q);
            abstractC3490q.mo10678x(i11, 4);
        }
        abstractC3490q.mo10678x(i11, enumC3501s2.m10739b());
        switch (AbstractC3515x.f19284b[enumC3501s2.ordinal()]) {
            case 1:
                abstractC3490q.mo10671q(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                abstractC3490q.mo10669o(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                abstractC3490q.mo10660B(((Long) obj).longValue());
                break;
            case 4:
                abstractC3490q.mo10660B(((Long) obj).longValue());
                break;
            case 5:
                abstractC3490q.mo10673s(((Integer) obj).intValue());
                break;
            case 6:
                abstractC3490q.mo10671q(((Long) obj).longValue());
                break;
            case 7:
                abstractC3490q.mo10669o(((Integer) obj).intValue());
                break;
            case 8:
                abstractC3490q.mo10663i(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((AbstractC3426a) obj).mo10434d(abstractC3490q);
                break;
            case 10:
                abstractC3490q.mo10675u((AbstractC3426a) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC3458i)) {
                    abstractC3490q.mo10677w((String) obj);
                } else {
                    abstractC3490q.mo10667m((AbstractC3458i) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC3458i)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC3490q.mo10665k(bArr.length, bArr);
                } else {
                    abstractC3490q.mo10667m((AbstractC3458i) obj);
                }
                break;
            case 13:
                abstractC3490q.mo10680z(((Integer) obj).intValue());
                break;
            case 14:
                abstractC3490q.mo10669o(((Integer) obj).intValue());
                break;
            case 15:
                abstractC3490q.mo10671q(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC3490q.mo10680z((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC3490q.mo10660B((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof InterfaceC3463j0)) {
                    abstractC3490q.mo10673s(((Integer) obj).intValue());
                } else {
                    abstractC3490q.mo10673s(((InterfaceC3463j0) obj).mo2163a());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10755a() {
        if (this.f19287b) {
            return;
        }
        C3496r1 c3496r1 = this.f19286a;
        c3496r1.m10729d();
        if (c3496r1.f19270b > 0) {
            c3496r1.m10730e();
            throw null;
        }
        if (!c3496r1.f19271c) {
            c3496r1.m10729d();
            Object[] objArr = c3496r1.f19269a;
            if (objArr != null && c3496r1.f19270b > 0) {
                throw AbstractC0073a.m154f(objArr[0]);
            }
            c3496r1.f19271c = true;
        }
        this.f19287b = true;
    }

    public final Object clone() {
        C3518y c3518y = new C3518y();
        C3496r1 c3496r1 = this.f19286a;
        c3496r1.m10729d();
        if (c3496r1.f19270b <= 0) {
            return c3518y;
        }
        c3496r1.m10730e();
        throw null;
    }

    public final boolean equals(Object obj) {
        Object value;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3518y)) {
            return false;
        }
        C3496r1 c3496r1 = ((C3518y) obj).f19286a;
        C3496r1 c3496r2 = this.f19286a;
        c3496r2.m10729d();
        int i11 = c3496r2.f19270b;
        c3496r1.m10729d();
        if (i11 == c3496r1.f19270b && c3496r2.keySet().equals(c3496r1.keySet())) {
            Iterator it = ((C0367i1) c3496r2.entrySet()).iterator();
            do {
                C3492q1 c3492q1 = (C3492q1) it;
                if (!c3492q1.hasNext()) {
                    return true;
                }
                Map.Entry entry = (Map.Entry) c3492q1.next();
                Object key = entry.getKey();
                value = entry.getValue();
                c3496r1.get(key);
            } while (value == null);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19286a.hashCode();
    }

    public C3518y(int i11) {
        m10755a();
        m10755a();
    }
}
