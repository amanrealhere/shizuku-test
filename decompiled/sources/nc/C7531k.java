package nc;

import java.util.HashMap;
import p342oc.AbstractC7853a;
import p342oc.C7872t;
import p373pc.C8218c;
import p373pc.InterfaceC8219d;
import p392qc.InterfaceC8568i;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nc.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7531k implements InterfaceC8219d, InterfaceC8568i, Comparable {

    /* JADX INFO: renamed from: c */
    public static final HashMap f31433c = new HashMap(1000);

    /* JADX INFO: renamed from: d */
    public static final C7530j f31434d = new C7530j();

    /* JADX INFO: renamed from: a */
    public final int f31435a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8219d f31436b;

    public C7531k(int i11, InterfaceC8219d interfaceC8219d) {
        if (i11 < 0) {
            throw new IllegalArgumentException("reg < 0");
        }
        if (interfaceC8219d == null) {
            throw new NullPointerException("type == null");
        }
        this.f31435a = i11;
        this.f31436b = interfaceC8219d;
    }

    /* JADX INFO: renamed from: d */
    public static C7531k m16056d(int i11, InterfaceC8219d interfaceC8219d) {
        HashMap map = f31433c;
        synchronized (map) {
            try {
                C7530j c7530j = f31434d;
                c7530j.f31431a = i11;
                c7530j.f31432b = interfaceC8219d;
                C7531k c7531k = (C7531k) map.get(c7530j);
                if (c7531k != null) {
                    return c7531k;
                }
                C7531k c7531k2 = new C7531k(c7530j.f31431a, c7530j.f31432b);
                map.put(c7531k2, c7531k2);
                return c7531k2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return m16060f(true);
    }

    @Override // p373pc.InterfaceC8219d
    /* JADX INFO: renamed from: b */
    public final int mo16057b() {
        return this.f31436b.mo16057b();
    }

    /* JADX INFO: renamed from: c */
    public final int m16058c() {
        return this.f31436b.getType().m17324e();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C7531k c7531k = (C7531k) obj;
        int i11 = c7531k.f31435a;
        int i12 = this.f31435a;
        if (i12 < i11) {
            return -1;
        }
        if (i12 > i11) {
            return 1;
        }
        int iCompareTo = this.f31436b.getType().f34720a.compareTo(c7531k.f31436b.getType().f34720a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m16059e() {
        return AbstractC8471a.m17545f(this.f31435a, "v");
    }

    public final boolean equals(Object obj) {
        boolean z9 = obj instanceof C7531k;
        InterfaceC8219d interfaceC8219d = this.f31436b;
        int i11 = this.f31435a;
        if (z9) {
            C7531k c7531k = (C7531k) obj;
            return i11 == c7531k.f31435a && interfaceC8219d.equals(c7531k.f31436b);
        }
        if (obj instanceof C7530j) {
            C7530j c7530j = (C7530j) obj;
            int i12 = c7530j.f31431a;
            InterfaceC8219d interfaceC8219d2 = c7530j.f31432b;
            if (i11 == i12 && interfaceC8219d.equals(interfaceC8219d2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m16060f(boolean z9) {
        StringBuffer stringBuffer = new StringBuffer(40);
        stringBuffer.append(m16059e());
        stringBuffer.append(":");
        InterfaceC8219d interfaceC8219d = this.f31436b;
        C8218c type = interfaceC8219d.getType();
        stringBuffer.append(type);
        if (type != interfaceC8219d) {
            stringBuffer.append("=");
            if (z9 && (interfaceC8219d instanceof C7872t)) {
                stringBuffer.append(((C7872t) interfaceC8219d).m16613f());
            } else if (z9 && (interfaceC8219d instanceof AbstractC7853a)) {
                stringBuffer.append(interfaceC8219d.mo13896a());
            } else {
                stringBuffer.append(interfaceC8219d);
            }
        }
        return stringBuffer.toString();
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return this.f31436b.getType();
    }

    public final int hashCode() {
        return (this.f31436b.hashCode() * 31) + this.f31435a;
    }

    public final String toString() {
        return m16060f(false);
    }
}
