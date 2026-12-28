package p522w9;

import p004a3.AbstractC0073a;
import p192hc.C5410q;
import p342oc.AbstractC7874v;
import p342oc.C7856d;
import p342oc.C7857e;
import p342oc.C7858f;
import p342oc.C7859g;
import p342oc.C7861i;
import p342oc.C7862j;
import p342oc.C7863k;
import p342oc.C7867o;
import p342oc.C7871s;
import p342oc.C7872t;
import p342oc.C7873u;

/* JADX INFO: renamed from: w9.p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11235p1 {
    /* JADX INFO: renamed from: a */
    public static AbstractC7874v m20522a(Object obj) {
        if (obj == null) {
            return C7863k.f32733a;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? C7856d.f32726c : C7856d.f32725b;
        }
        if (obj instanceof Byte) {
            return new C7857e(((Byte) obj).byteValue());
        }
        if (obj instanceof Character) {
            return new C7858f(((Character) obj).charValue());
        }
        if (obj instanceof Double) {
            return new C7859g(Double.doubleToLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return new C7861i(Float.floatToIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            return C7862j.m16608i(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C7867o(((Long) obj).longValue());
        }
        if (obj instanceof Short) {
            return new C7871s(((Short) obj).shortValue());
        }
        if (obj instanceof String) {
            return new C7872t((String) obj);
        }
        if (obj instanceof Class) {
            return new C7873u(C5410q.m12931a((Class) obj).f25073b);
        }
        if (obj instanceof C5410q) {
            return new C7873u(((C5410q) obj).f25073b);
        }
        throw new UnsupportedOperationException(AbstractC0073a.m158j(obj, "Not a constant: "));
    }
}
