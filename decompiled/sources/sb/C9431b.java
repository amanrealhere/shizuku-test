package sb;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p193hd.C5414c;
import p421rb.InterfaceC8945f;
import p475ub.AbstractC10347h;
import p475ub.C10345f;
import p475ub.C10350k;
import p475ub.C10351l;
import p475ub.C10354o;
import p475ub.C10358s;
import p578y9.AbstractC12333c1;
import p578y9.AbstractC12580pf;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: sb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9431b implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    public final C5414c f38825a;

    public C9431b(C5414c c5414c) {
        this.f38825a = c5414c;
        c5414c.m12951D(EnumC13122z.LENIENT);
    }

    /* JADX INFO: renamed from: a */
    public final void m18592a(Object obj, boolean z9) {
        boolean z11;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        boolean zM19609c = AbstractC10347h.m19609c(obj);
        C5414c c5414c = this.f38825a;
        if (zM19609c) {
            c5414c.mo3536t();
            return;
        }
        if (obj instanceof String) {
            c5414c.mo3527T((String) obj);
            return;
        }
        if (obj instanceof Number) {
            if (z9) {
                c5414c.mo3527T(obj.toString());
                return;
            }
            if (obj instanceof BigDecimal) {
                c5414c.mo3526P((BigDecimal) obj);
                return;
            }
            if (obj instanceof BigInteger) {
                c5414c.mo3526P((BigInteger) obj);
                return;
            }
            if (obj instanceof Long) {
                c5414c.mo3524L(((Long) obj).longValue());
                return;
            }
            if (!(obj instanceof Float)) {
                if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                    c5414c.mo3524L(((Number) obj).intValue());
                    return;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                AbstractC12580pf.m22107d((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true);
                c5414c.mo3523J(dDoubleValue);
                return;
            }
            float fFloatValue = ((Number) obj).floatValue();
            AbstractC12580pf.m22107d((Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) ? false : true);
            c5414c.m12953W();
            if (c5414c.f25095H != EnumC13122z.LENIENT && (Float.isNaN(fFloatValue) || Float.isInfinite(fFloatValue))) {
                throw new IllegalArgumentException("Numeric values must be finite, but was " + fFloatValue);
            }
            c5414c.m12954a();
            c5414c.f25099a.append((CharSequence) Float.toString(fFloatValue));
            return;
        }
        if (obj instanceof Boolean) {
            c5414c.mo3528U(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof C10351l) {
            c5414c.mo3527T(((C10351l) obj).m19618b());
            return;
        }
        if (((obj instanceof Iterable) || cls.isArray()) && !(obj instanceof Map) && !(obj instanceof C10358s)) {
            c5414c.mo3531d();
            Iterator it = AbstractC12333c1.m21868h(obj).iterator();
            while (it.hasNext()) {
                m18592a(it.next(), z9);
            }
            c5414c.mo3533j();
            return;
        }
        if (cls.isEnum()) {
            String str = C10354o.m19620b((Enum) obj).f41524d;
            if (str == null) {
                c5414c.mo3536t();
                return;
            } else {
                c5414c.mo3527T(str);
                return;
            }
        }
        c5414c.mo3532e();
        boolean z12 = obj instanceof Map;
        boolean z13 = z12 && !(obj instanceof C10358s);
        C10345f c10345fM19605b = z13 ? null : C10345f.m19605b(cls, false);
        Map c10350k = AbstractC10347h.m19609c(obj) ? Collections.EMPTY_MAP : z12 ? (Map) obj : new C10350k(obj, false);
        for (Map.Entry entry : c10350k.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String str2 = (String) entry.getKey();
                if (z13) {
                    z11 = z9;
                } else {
                    C10354o c10354oM19606a = c10345fM19605b.m19606a(str2);
                    Field field = c10354oM19606a == null ? null : c10354oM19606a.f41522b;
                    z11 = (field == null || field.getAnnotation(InterfaceC8945f.class) == null) ? false : true;
                }
                c5414c.mo3535r(str2);
                m18592a(value, z11);
            }
        }
        c5414c.mo3534l();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f38825a.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f38825a.flush();
    }
}
