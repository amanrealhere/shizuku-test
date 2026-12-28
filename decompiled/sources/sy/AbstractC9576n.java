package sy;

import g10.C5031p;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import p434ry.AbstractC9354z0;
import p434ry.C9294f0;
import p434ry.C9325p1;
import p463ty.C9910i;

/* JADX INFO: renamed from: sy.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9576n {

    /* JADX INFO: renamed from: a */
    public static final C9294f0 f39298a = AbstractC9354z0.m18514a("kotlinx.serialization.json.JsonUnquotedLiteral", C9325p1.f38324a);

    /* JADX INFO: renamed from: a */
    public static final AbstractC9563b0 m18715a(Number number) {
        return new C9580r(number, false, null);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC9563b0 m18716b(String str) {
        return str == null ? C9583u.INSTANCE : new C9580r(str, true, null);
    }

    /* JADX INFO: renamed from: c */
    public static final void m18717c(String str, AbstractC9575m abstractC9575m) {
        throw new IllegalArgumentException("Element " + AbstractC6416u.f28156a.mo14287b(abstractC9575m.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: d */
    public static final int m18718d(AbstractC9563b0 abstractC9563b0) {
        try {
            long jM12506r = new C5031p(abstractC9563b0.mo18710e()).m12506r();
            if (-2147483648L <= jM12506r && jM12506r <= 2147483647L) {
                return (int) jM12506r;
            }
            throw new NumberFormatException(abstractC9563b0.mo18710e() + " is not an Int");
        } catch (C9910i e2) {
            throw new NumberFormatException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C9567e m18719e(AbstractC9575m abstractC9575m) {
        AbstractC6405j.m14278f(abstractC9575m, "<this>");
        C9567e c9567e = abstractC9575m instanceof C9567e ? (C9567e) abstractC9575m : null;
        if (c9567e != null) {
            return c9567e;
        }
        m18717c("JsonArray", abstractC9575m);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC9563b0 m18720f(AbstractC9575m abstractC9575m) {
        AbstractC6405j.m14278f(abstractC9575m, "<this>");
        AbstractC9563b0 abstractC9563b0 = abstractC9575m instanceof AbstractC9563b0 ? (AbstractC9563b0) abstractC9575m : null;
        if (abstractC9563b0 != null) {
            return abstractC9563b0;
        }
        m18717c("JsonPrimitive", abstractC9575m);
        throw null;
    }
}
