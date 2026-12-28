package p474u9;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p500v9.C10729a;
import p500v9.C10730b;
import p500v9.C10731c;
import p522w9.C11083h0;
import p522w9.C11102i0;
import p522w9.C11120j0;
import p545x9.C11928wa;
import p545x9.C11940xa;
import p545x9.C11952ya;
import p578y9.AbstractC12720xb;
import p578y9.C12708x;
import p578y9.C12726y;
import p578y9.C12743z;

/* JADX INFO: renamed from: u9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10077c implements Map, Serializable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41130a;

    /* JADX INFO: renamed from: b */
    public final transient Object[] f41131b;

    /* JADX INFO: renamed from: c */
    public transient AbstractCollection f41132c;

    /* JADX INFO: renamed from: d */
    public transient AbstractCollection f41133d;

    /* JADX INFO: renamed from: e */
    public transient AbstractCollection f41134e;

    public /* synthetic */ C10077c(int i11, Object[] objArr) {
        this.f41130a = i11;
        this.f41131b = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.f41130a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f41130a) {
            case 0:
                return get(obj) != null;
            case 1:
                return get(obj) != null;
            case 2:
                return get(obj) != null;
            case 3:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.f41130a) {
            case 0:
                C10066b c10066b = (C10066b) this.f41134e;
                if (c10066b == null) {
                    c10066b = new C10066b(1, this.f41131b);
                    this.f41134e = c10066b;
                }
                return c10066b.contains(obj);
            case 1:
                C10731c c10731c = (C10731c) this.f41134e;
                if (c10731c == null) {
                    c10731c = new C10731c(1, this.f41131b);
                    this.f41134e = c10731c;
                }
                return c10731c.contains(obj);
            case 2:
                C11120j0 c11120j0 = (C11120j0) this.f41134e;
                if (c11120j0 == null) {
                    c11120j0 = new C11120j0(1, this.f41131b);
                    this.f41134e = c11120j0;
                }
                return c11120j0.contains(obj);
            case 3:
                C11952ya c11952ya = (C11952ya) this.f41134e;
                if (c11952ya == null) {
                    c11952ya = new C11952ya(1, this.f41131b);
                    this.f41134e = c11952ya;
                }
                return c11952ya.contains(obj);
            default:
                C12743z c12743z = (C12743z) this.f41134e;
                if (c12743z == null) {
                    c12743z = new C12743z(1, this.f41131b);
                    this.f41134e = c12743z;
                }
                return c12743z.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.f41130a) {
            case 0:
                C10208n9 c10208n9 = (C10208n9) this.f41132c;
                if (c10208n9 != null) {
                    return c10208n9;
                }
                C10208n9 c10208n10 = new C10208n9(this, this.f41131b);
                this.f41132c = c10208n10;
                return c10208n10;
            case 1:
                C10729a c10729a = (C10729a) this.f41132c;
                if (c10729a != null) {
                    return c10729a;
                }
                C10729a c10729a2 = new C10729a(this, this.f41131b);
                this.f41132c = c10729a2;
                return c10729a2;
            case 2:
                C11083h0 c11083h0 = (C11083h0) this.f41132c;
                if (c11083h0 != null) {
                    return c11083h0;
                }
                C11083h0 c11083h1 = new C11083h0(this, this.f41131b);
                this.f41132c = c11083h1;
                return c11083h1;
            case 3:
                C11928wa c11928wa = (C11928wa) this.f41132c;
                if (c11928wa != null) {
                    return c11928wa;
                }
                C11928wa c11928wa2 = new C11928wa(this, this.f41131b);
                this.f41132c = c11928wa2;
                return c11928wa2;
            default:
                C12708x c12708x = (C12708x) this.f41132c;
                if (c12708x != null) {
                    return c12708x;
                }
                C12708x c12708x2 = new C12708x(this, this.f41131b);
                this.f41132c = c12708x2;
                return c12708x2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.f41130a) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:6:0x0008  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        switch (this.f41130a) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object[] objArr = this.f41131b;
                    Object obj7 = objArr[0];
                    obj7.getClass();
                    if (obj7.equals(obj)) {
                        obj2 = objArr[1];
                        obj2.getClass();
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            case 1:
                if (obj == null) {
                    obj3 = null;
                } else {
                    Object[] objArr2 = this.f41131b;
                    Object obj8 = objArr2[0];
                    obj8.getClass();
                    if (obj8.equals(obj)) {
                        obj3 = objArr2[1];
                        obj3.getClass();
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
            case 2:
                if (obj == null) {
                    obj4 = null;
                } else {
                    Object[] objArr3 = this.f41131b;
                    Object obj9 = objArr3[0];
                    Objects.requireNonNull(obj9);
                    if (obj9.equals(obj)) {
                        obj4 = objArr3[1];
                        Objects.requireNonNull(obj4);
                    } else {
                        obj4 = null;
                    }
                }
                if (obj4 == null) {
                    return null;
                }
                return obj4;
            case 3:
                if (obj == null) {
                    obj5 = null;
                } else {
                    Object[] objArr4 = this.f41131b;
                    Object obj10 = objArr4[0];
                    obj10.getClass();
                    if (obj10.equals(obj)) {
                        obj5 = objArr4[1];
                        obj5.getClass();
                    } else {
                        obj5 = null;
                    }
                }
                if (obj5 == null) {
                    return null;
                }
                return obj5;
            default:
                if (obj == null) {
                    obj6 = null;
                } else {
                    Object[] objArr5 = this.f41131b;
                    Object obj11 = objArr5[0];
                    Objects.requireNonNull(obj11);
                    if (obj11.equals(obj)) {
                        obj6 = objArr5[1];
                        Objects.requireNonNull(obj6);
                    } else {
                        obj6 = null;
                    }
                }
                if (obj6 == null) {
                    return null;
                }
                return obj6;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.f41130a) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            case 2:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
            case 3:
                Object obj6 = get(obj);
                return obj6 != null ? obj6 : obj2;
            default:
                Object obj7 = get(obj);
                return obj7 != null ? obj7 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.f41130a) {
            case 0:
                C10208n9 c10208n9 = (C10208n9) this.f41132c;
                if (c10208n9 == null) {
                    c10208n9 = new C10208n9(this, this.f41131b);
                    this.f41132c = c10208n9;
                }
                Iterator it = c10208n9.iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
            case 1:
                C10729a c10729a = (C10729a) this.f41132c;
                if (c10729a == null) {
                    c10729a = new C10729a(this, this.f41131b);
                    this.f41132c = c10729a;
                }
                Iterator it2 = c10729a.iterator();
                int iHashCode2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode2 += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode2;
            case 2:
                C11083h0 c11083h0 = (C11083h0) this.f41132c;
                if (c11083h0 == null) {
                    c11083h0 = new C11083h0(this, this.f41131b);
                    this.f41132c = c11083h0;
                }
                return AbstractC12720xb.m22235a(c11083h0);
            case 3:
                C11928wa c11928wa = (C11928wa) this.f41132c;
                if (c11928wa == null) {
                    c11928wa = new C11928wa(this, this.f41131b);
                    this.f41132c = c11928wa;
                }
                Iterator it3 = c11928wa.iterator();
                int iHashCode3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    iHashCode3 += next3 != null ? next3.hashCode() : 0;
                }
                return iHashCode3;
            default:
                C12708x c12708x = (C12708x) this.f41132c;
                if (c12708x == null) {
                    c12708x = new C12708x(this, this.f41131b);
                    this.f41132c = c12708x;
                }
                Iterator it4 = c12708x.iterator();
                int iHashCode4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    iHashCode4 += next4 != null ? next4.hashCode() : 0;
                }
                return iHashCode4;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.f41130a) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.f41130a) {
            case 0:
                C10055a c10055a = (C10055a) this.f41133d;
                if (c10055a != null) {
                    return c10055a;
                }
                C10055a c10055a2 = new C10055a(this, new C10066b(0, this.f41131b));
                this.f41133d = c10055a2;
                return c10055a2;
            case 1:
                C10730b c10730b = (C10730b) this.f41133d;
                if (c10730b != null) {
                    return c10730b;
                }
                C10730b c10730b2 = new C10730b(this, new C10731c(0, this.f41131b));
                this.f41133d = c10730b2;
                return c10730b2;
            case 2:
                C11102i0 c11102i0 = (C11102i0) this.f41133d;
                if (c11102i0 != null) {
                    return c11102i0;
                }
                C11102i0 c11102i1 = new C11102i0(this, new C11120j0(0, this.f41131b));
                this.f41133d = c11102i1;
                return c11102i1;
            case 3:
                C11940xa c11940xa = (C11940xa) this.f41133d;
                if (c11940xa != null) {
                    return c11940xa;
                }
                C11940xa c11940xa2 = new C11940xa(this, new C11952ya(0, this.f41131b));
                this.f41133d = c11940xa2;
                return c11940xa2;
            default:
                C12726y c12726y = (C12726y) this.f41133d;
                if (c12726y != null) {
                    return c12726y;
                }
                C12726y c12726y2 = new C12726y(this, new C12743z(0, this.f41131b));
                this.f41133d = c12726y2;
                return c12726y2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.f41130a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.f41130a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.f41130a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.f41130a) {
        }
        return 1;
    }

    public final String toString() {
        switch (this.f41130a) {
            case 0:
                boolean z9 = true;
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry : (C10208n9) entrySet()) {
                    if (!z9) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(entry.getKey());
                    sb2.append('=');
                    sb2.append(entry.getValue());
                    z9 = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 1:
                boolean z11 = true;
                StringBuilder sb3 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb3.append('{');
                for (Map.Entry entry2 : (C10729a) entrySet()) {
                    if (!z11) {
                        sb3.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb3.append(entry2.getKey());
                    sb3.append('=');
                    sb3.append(entry2.getValue());
                    z11 = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 2:
                boolean z12 = true;
                StringBuilder sb4 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb4.append('{');
                for (Map.Entry entry3 : (C11083h0) entrySet()) {
                    if (!z12) {
                        sb4.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb4.append(entry3.getKey());
                    sb4.append('=');
                    sb4.append(entry3.getValue());
                    z12 = false;
                }
                sb4.append('}');
                return sb4.toString();
            case 3:
                boolean z13 = true;
                StringBuilder sb5 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb5.append('{');
                for (Map.Entry entry4 : (C11928wa) entrySet()) {
                    if (!z13) {
                        sb5.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb5.append(entry4.getKey());
                    sb5.append('=');
                    sb5.append(entry4.getValue());
                    z13 = false;
                }
                sb5.append('}');
                return sb5.toString();
            default:
                boolean z14 = true;
                StringBuilder sb6 = new StringBuilder((int) Math.min(((long) 1) * 8, 1073741824L));
                sb6.append('{');
                for (Map.Entry entry5 : (C12708x) entrySet()) {
                    if (!z14) {
                        sb6.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb6.append(entry5.getKey());
                    sb6.append('=');
                    sb6.append(entry5.getValue());
                    z14 = false;
                }
                sb6.append('}');
                return sb6.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.f41130a) {
            case 0:
                C10066b c10066b = (C10066b) this.f41134e;
                if (c10066b != null) {
                    return c10066b;
                }
                C10066b c10066b2 = new C10066b(1, this.f41131b);
                this.f41134e = c10066b2;
                return c10066b2;
            case 1:
                C10731c c10731c = (C10731c) this.f41134e;
                if (c10731c != null) {
                    return c10731c;
                }
                C10731c c10731c2 = new C10731c(1, this.f41131b);
                this.f41134e = c10731c2;
                return c10731c2;
            case 2:
                C11120j0 c11120j0 = (C11120j0) this.f41134e;
                if (c11120j0 != null) {
                    return c11120j0;
                }
                C11120j0 c11120j1 = new C11120j0(1, this.f41131b);
                this.f41134e = c11120j1;
                return c11120j1;
            case 3:
                C11952ya c11952ya = (C11952ya) this.f41134e;
                if (c11952ya != null) {
                    return c11952ya;
                }
                C11952ya c11952ya2 = new C11952ya(1, this.f41131b);
                this.f41134e = c11952ya2;
                return c11952ya2;
            default:
                C12743z c12743z = (C12743z) this.f41134e;
                if (c12743z != null) {
                    return c12743z;
                }
                C12743z c12743z2 = new C12743z(1, this.f41131b);
                this.f41134e = c12743z2;
                return c12743z2;
        }
    }
}
