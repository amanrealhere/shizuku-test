package p302m4;

import a20.C0072c;
import androidx.datastore.preferences.protobuf.AbstractC0341a0;
import androidx.datastore.preferences.protobuf.AbstractC0348c0;
import androidx.datastore.preferences.protobuf.C0354e0;
import androidx.datastore.preferences.protobuf.C0356f;
import androidx.datastore.preferences.protobuf.C0377m;
import androidx.datastore.preferences.protobuf.InterfaceC0345b0;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0548l0;
import im.C5685a;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p203hy.C5518c;
import p233j4.C6042b;
import p233j4.C6043b0;
import p233j4.C6093y;
import p233j4.InterfaceC6045c;
import p233j4.InterfaceC6088v0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p277l4.C6568b;
import p277l4.C6570d;
import p277l4.C6571e;
import p277l4.C6572f;
import p277l4.C6573g;
import p277l4.C6575i;
import p277l4.EnumC6574h;
import p522w9.AbstractC11079gf;
import p545x9.AbstractC11960z6;
import tm.C9809a;

/* JADX INFO: renamed from: m4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7153e implements InterfaceC6088v0 {

    /* JADX INFO: renamed from: a */
    public static final C7153e f30438a = new C7153e();

    /* JADX INFO: renamed from: d */
    public static C7151c m15498d(C9809a c9809a, Function0 function0, int i11) {
        Continuation continuation = null;
        C9809a c9809a2 = c9809a;
        if ((i11 & 1) != 0) {
            c9809a2 = null;
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        executorC6236e.getClass();
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c0921r1M2363e, executorC6236e));
        C6043b0 c6043b0 = new C6043b0(f30438a, new C5685a(2), new C7152d(0, function0));
        InterfaceC6045c c7247b = c9809a2;
        if (c9809a2 == null) {
            c7247b = new C7247b(9);
        }
        return new C7151c(new C7151c(new C6093y(c6043b0, AbstractC7333p.m15779i(new C0548l0(C7339v.f30921a, continuation, 24)), c7247b, c5518cM2361c)));
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: a */
    public Object mo6273a() {
        return new C7149a(true);
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: b */
    public Object mo6274b(FileInputStream fileInputStream) throws C6042b {
        byte[] bArr;
        try {
            C6570d c6570dM14616o = C6570d.m14616o(fileInputStream);
            C7149a c7149a = new C7149a(false);
            AbstractC7155g[] pairs = (AbstractC7155g[]) Arrays.copyOf(new AbstractC7155g[0], 0);
            AbstractC6405j.m14278f(pairs, "pairs");
            c7149a.m15493b();
            if (pairs.length > 0) {
                AbstractC7155g abstractC7155g = pairs[0];
                throw null;
            }
            Map mapM14617m = c6570dM14616o.m14617m();
            AbstractC6405j.m14277e(mapM14617m, "getPreferencesMap(...)");
            for (Map.Entry entry : mapM14617m.entrySet()) {
                String str = (String) entry.getKey();
                C6575i c6575i = (C6575i) entry.getValue();
                AbstractC6405j.m14275c(str);
                AbstractC6405j.m14275c(c6575i);
                EnumC6574h enumC6574hM14634C = c6575i.m14634C();
                switch (enumC6574hM14634C == null ? -1 : AbstractC7156h.f30440a[enumC6574hM14634C.ordinal()]) {
                    case -1:
                        throw new C6042b("Value case is null.", null);
                    case 0:
                    default:
                        throw new C0436e0(7);
                    case 1:
                        c7149a.m15497f(new C7154f(str), Boolean.valueOf(c6575i.m14635t()));
                        break;
                    case 2:
                        c7149a.m15497f(new C7154f(str), Float.valueOf(c6575i.m14638x()));
                        break;
                    case 3:
                        c7149a.m15497f(new C7154f(str), Double.valueOf(c6575i.m14637w()));
                        break;
                    case 4:
                        c7149a.m15497f(new C7154f(str), Integer.valueOf(c6575i.m14639y()));
                        break;
                    case 5:
                        c7149a.m15497f(AbstractC11079gf.m20392a(str), Long.valueOf(c6575i.m14640z()));
                        break;
                    case 6:
                        c7149a.m15497f(AbstractC11079gf.m20393b(str), c6575i.m14632A());
                        break;
                    case 7:
                        C7154f c7154f = new C7154f(str);
                        InterfaceC0345b0 interfaceC0345b0M14621n = c6575i.m14633B().m14621n();
                        AbstractC6405j.m14277e(interfaceC0345b0M14621n, "getStringsList(...)");
                        c7149a.m15497f(c7154f, AbstractC7332o.m15711A0(interfaceC0345b0M14621n));
                        break;
                    case 8:
                        C7154f c7154f2 = new C7154f(str);
                        C0356f c0356fM14636u = c6575i.m14636u();
                        int size = c0356fM14636u.size();
                        if (size == 0) {
                            bArr = AbstractC0348c0.f1621b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0356fM14636u.mo915j(size, bArr2);
                            bArr = bArr2;
                        }
                        c7149a.m15497f(c7154f2, bArr);
                        break;
                    case 9:
                        throw new C6042b("Value not set.", null);
                }
            }
            return new C7149a(AbstractC7313b0.m15646m(c7149a.m15492a()), true);
        } catch (C0354e0 e2) {
            throw new C6042b("Unable to parse preferences proto.", e2);
        }
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: c */
    public void mo6275c(Object obj, C0072c c0072c) throws IOException {
        AbstractC0341a0 abstractC0341a0M1228a;
        Map mapM15492a = ((C7149a) obj).m15492a();
        C6568b c6568bM14615n = C6570d.m14615n();
        for (Map.Entry entry : mapM15492a.entrySet()) {
            C7154f c7154f = (C7154f) entry.getKey();
            Object value = entry.getValue();
            String str = c7154f.f30439a;
            if (value instanceof Boolean) {
                C6573g c6573gM14622D = C6575i.m14622D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                c6573gM14622D.m1230c();
                C6575i.m14628q((C6575i) c6573gM14622D.f1753b, zBooleanValue);
                abstractC0341a0M1228a = c6573gM14622D.m1228a();
            } else if (value instanceof Float) {
                C6573g c6573gM14622D2 = C6575i.m14622D();
                float fFloatValue = ((Number) value).floatValue();
                c6573gM14622D2.m1230c();
                C6575i.m14629r((C6575i) c6573gM14622D2.f1753b, fFloatValue);
                abstractC0341a0M1228a = c6573gM14622D2.m1228a();
            } else if (value instanceof Double) {
                C6573g c6573gM14622D3 = C6575i.m14622D();
                double dDoubleValue = ((Number) value).doubleValue();
                c6573gM14622D3.m1230c();
                C6575i.m14626o((C6575i) c6573gM14622D3.f1753b, dDoubleValue);
                abstractC0341a0M1228a = c6573gM14622D3.m1228a();
            } else if (value instanceof Integer) {
                C6573g c6573gM14622D4 = C6575i.m14622D();
                int iIntValue = ((Number) value).intValue();
                c6573gM14622D4.m1230c();
                C6575i.m14630s((C6575i) c6573gM14622D4.f1753b, iIntValue);
                abstractC0341a0M1228a = c6573gM14622D4.m1228a();
            } else if (value instanceof Long) {
                C6573g c6573gM14622D5 = C6575i.m14622D();
                long jLongValue = ((Number) value).longValue();
                c6573gM14622D5.m1230c();
                C6575i.m14623l((C6575i) c6573gM14622D5.f1753b, jLongValue);
                abstractC0341a0M1228a = c6573gM14622D5.m1228a();
            } else if (value instanceof String) {
                C6573g c6573gM14622D6 = C6575i.m14622D();
                c6573gM14622D6.m1230c();
                C6575i.m14624m((C6575i) c6573gM14622D6.f1753b, (String) value);
                abstractC0341a0M1228a = c6573gM14622D6.m1228a();
            } else if (value instanceof Set) {
                C6573g c6573gM14622D7 = C6575i.m14622D();
                C6571e c6571eM14620o = C6572f.m14620o();
                c6571eM14620o.m1230c();
                C6572f.m14618l((C6572f) c6571eM14620o.f1753b, (Set) value);
                c6573gM14622D7.m1230c();
                C6575i.m14625n((C6575i) c6573gM14622D7.f1753b, (C6572f) c6571eM14620o.m1228a());
                abstractC0341a0M1228a = c6573gM14622D7.m1228a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C6573g c6573gM14622D8 = C6575i.m14622D();
                byte[] bArr = (byte[]) value;
                C0356f c0356fM954h = C0356f.m954h(0, bArr.length, bArr);
                c6573gM14622D8.m1230c();
                C6575i.m14627p((C6575i) c6573gM14622D8.f1753b, c0356fM954h);
                abstractC0341a0M1228a = c6573gM14622D8.m1228a();
            }
            c6568bM14615n.getClass();
            str.getClass();
            c6568bM14615n.m1230c();
            C6570d.m14614l((C6570d) c6568bM14615n.f1753b).put(str, (C6575i) abstractC0341a0M1228a);
        }
        C6570d c6570d = (C6570d) c6568bM14615n.m1228a();
        int iMo886a = c6570d.mo886a(null);
        Logger logger = C0377m.f1689f;
        if (iMo886a > 4096) {
            iMo886a = 4096;
        }
        C0377m c0377m = new C0377m(c0072c, iMo886a);
        c6570d.mo887b(c0377m);
        if (c0377m.f1694d > 0) {
            c0377m.m1134m();
        }
    }
}
