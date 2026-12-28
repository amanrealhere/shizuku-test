package cd;

import bd.C1114j;
import bd.C1115k;
import bd.C1116l;
import bd.C1117m;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: renamed from: cd.r */
/* JADX INFO: loaded from: classes.dex */
public class C1677r extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public static final C1677r f6667a = new C1677r();

    private C1677r() {
    }

    /* JADX INFO: renamed from: d */
    public static JsonElement m3494d(C5412a c5412a) throws IOException {
        if (c5412a instanceof C1684u) {
            C1684u c1684u = (C1684u) c5412a;
            EnumC5413b enumC5413bMo3509g0 = c1684u.mo3509g0();
            if (enumC5413bMo3509g0 != EnumC5413b.NAME && enumC5413bMo3509g0 != EnumC5413b.END_ARRAY && enumC5413bMo3509g0 != EnumC5413b.END_OBJECT && enumC5413bMo3509g0 != EnumC5413b.END_DOCUMENT) {
                JsonElement jsonElement = (JsonElement) c1684u.m3518v0();
                c1684u.mo3512n0();
                return jsonElement;
            }
            throw new IllegalStateException("Unexpected " + enumC5413bMo3509g0 + " when reading a JsonElement.");
        }
        EnumC5413b enumC5413bMo3509g1 = c5412a.mo3509g0();
        JsonElement jsonElementM3496f = m3496f(c5412a, enumC5413bMo3509g1);
        if (jsonElementM3496f == null) {
            return m3495e(c5412a, enumC5413bMo3509g1);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c5412a.mo3522y()) {
                String strMo3504T = jsonElementM3496f instanceof C13113q ? c5412a.mo3504T() : null;
                EnumC5413b enumC5413bMo3509g2 = c5412a.mo3509g0();
                JsonElement jsonElementM3496f2 = m3496f(c5412a, enumC5413bMo3509g2);
                boolean z9 = jsonElementM3496f2 != null;
                if (jsonElementM3496f2 == null) {
                    jsonElementM3496f2 = m3495e(c5412a, enumC5413bMo3509g2);
                }
                if (jsonElementM3496f instanceof C13109m) {
                    ((C13109m) jsonElementM3496f).m22584v(jsonElementM3496f2);
                } else {
                    ((C13113q) jsonElementM3496f).m22590v(strMo3504T, jsonElementM3496f2);
                }
                if (z9) {
                    arrayDeque.addLast(jsonElementM3496f);
                    jsonElementM3496f = jsonElementM3496f2;
                }
            } else {
                if (jsonElementM3496f instanceof C13109m) {
                    c5412a.mo3510j();
                } else {
                    c5412a.mo3511l();
                }
                if (arrayDeque.isEmpty()) {
                    return jsonElementM3496f;
                }
                jsonElementM3496f = (JsonElement) arrayDeque.removeLast();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static JsonElement m3495e(C5412a c5412a, EnumC5413b enumC5413b) throws IOException {
        int i11 = AbstractC1674q.f6666a[enumC5413b.ordinal()];
        if (i11 == 3) {
            return new C13115s(c5412a.mo3507a0());
        }
        if (i11 == 4) {
            return new C13115s(new C1114j(c5412a.mo3507a0()));
        }
        if (i11 == 5) {
            return new C13115s(Boolean.valueOf(c5412a.mo3500J()));
        }
        if (i11 == 6) {
            c5412a.mo3505W();
            return C13112p.f48317a;
        }
        throw new IllegalStateException("Unexpected token: " + enumC5413b);
    }

    /* JADX INFO: renamed from: f */
    public static JsonElement m3496f(C5412a c5412a, EnumC5413b enumC5413b) throws IOException {
        int i11 = AbstractC1674q.f6666a[enumC5413b.ordinal()];
        if (i11 == 1) {
            c5412a.mo3506a();
            return new C13109m();
        }
        if (i11 != 2) {
            return null;
        }
        c5412a.mo3508d();
        return new C13113q();
    }

    /* JADX INFO: renamed from: g */
    public static void m3497g(JsonElement jsonElement, C5414c c5414c) throws IOException {
        if (jsonElement == null || (jsonElement instanceof C13112p)) {
            c5414c.mo3536t();
            return;
        }
        if (jsonElement instanceof C13115s) {
            C13115s c13115sM3826r = jsonElement.m3826r();
            Serializable serializable = c13115sM3826r.f48319a;
            if (serializable instanceof Number) {
                c5414c.mo3526P(c13115sM3826r.m22597w());
                return;
            } else if (serializable instanceof Boolean) {
                c5414c.mo3528U(c13115sM3826r.mo3820h());
                return;
            } else {
                c5414c.mo3527T(c13115sM3826r.mo3828t());
                return;
            }
        }
        if (jsonElement instanceof C13109m) {
            c5414c.mo3531d();
            Iterator it = jsonElement.m3824m().f48316a.iterator();
            while (it.hasNext()) {
                m3497g((JsonElement) it.next(), c5414c);
            }
            c5414c.mo3533j();
            return;
        }
        if (!(jsonElement instanceof C13113q)) {
            throw new IllegalArgumentException("Couldn't write " + jsonElement.getClass());
        }
        c5414c.mo3532e();
        Iterator it2 = ((C1116l) jsonElement.m3825q().f48318a.entrySet()).iterator();
        while (((C1115k) it2).hasNext()) {
            C1117m c1117mM2789b = ((C1115k) it2).m2789b();
            c5414c.mo3535r((String) c1117mM2789b.getKey());
            m3497g((JsonElement) c1117mM2789b.getValue(), c5414c);
        }
        c5414c.mo3534l();
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo2771b(C5412a c5412a) {
        return m3494d(c5412a);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo2772c(C5414c c5414c, Object obj) throws IOException {
        m3497g((JsonElement) obj, c5414c);
    }
}
