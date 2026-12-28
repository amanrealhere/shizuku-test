package p199hs;

import androidx.lifecycle.C0550m0;
import com.samsung.android.ocr.AbstractC2834b;
import io.ktor.utils.p222io.C5743c0;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0932v0;
import p077ct.C3540a;
import p077ct.C3542c;
import p086d7.C3951i;
import p154fs.C4841a;
import p267ks.C6431d;
import p267ks.InterfaceC6429b;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p522w9.AbstractC11282ra;
import p522w9.AbstractC11292s1;
import p522w9.AbstractC11310t1;
import p545x9.AbstractC11690d0;
import p545x9.AbstractC11917w;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import rs.AbstractC9154f;

/* JADX INFO: renamed from: hs.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5466k {

    /* JADX INFO: renamed from: e */
    public static final C4841a f25193e = new C4841a(7);

    /* JADX INFO: renamed from: f */
    public static final C3540a f25194f = new C3540a("ClientLogging");

    /* JADX INFO: renamed from: a */
    public final InterfaceC5462g f25195a;

    /* JADX INFO: renamed from: b */
    public final EnumC5460e f25196b;

    /* JADX INFO: renamed from: c */
    public final List f25197c;

    /* JADX INFO: renamed from: d */
    public final List f25198d;

    public C5466k(InterfaceC5462g interfaceC5462g, EnumC5460e enumC5460e, List list, List list2) {
        this.f25195a = interfaceC5462g;
        this.f25196b = enumC5460e;
        this.f25197c = list;
        this.f25198d = list2;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m13012a(C5466k c5466k, C6431d c6431d, C3951i c3951i) {
        Charset charsetM21308a;
        List list = c5466k.f25198d;
        Object obj = c6431d.f28189d;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type io.ktor.http.content.OutgoingContent");
        AbstractC9154f abstractC9154f = (AbstractC9154f) obj;
        C5459d c5459d = new C5459d(c5466k.f25195a);
        c6431d.f28191f.m10778f(AbstractC5467l.f25199a, c5459d);
        StringBuilder sb2 = new StringBuilder();
        EnumC5460e enumC5460e = c5466k.f25196b;
        if (enumC5460e.m13011c()) {
            sb2.append("REQUEST: " + AbstractC11690d0.m20969a(c6431d.f28186a));
            sb2.append('\n');
            sb2.append("METHOD: " + c6431d.f28187b);
            sb2.append('\n');
        }
        if (enumC5460e.m13010b()) {
            sb2.append("COMMON HEADERS\n");
            AbstractC11292s1.m20555b(sb2, c6431d.f28188c.entries(), list);
            sb2.append("CONTENT HEADERS");
            sb2.append('\n');
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                throw AbstractC2834b.m8490g(it2);
            }
            Long lMo2899a = abstractC9154f.mo2899a();
            if (lMo2899a != null) {
                long jLongValue = lMo2899a.longValue();
                List list2 = AbstractC7994r.f33901a;
                AbstractC11292s1.m20554a(sb2, "Content-Length", String.valueOf(jLongValue));
            }
            C7978e c7978eMo2900b = abstractC9154f.mo2900b();
            if (c7978eMo2900b != null) {
                List list3 = AbstractC7994r.f33901a;
                AbstractC11292s1.m20554a(sb2, "Content-Type", c7978eMo2900b.toString());
            }
            AbstractC11292s1.m20555b(sb2, abstractC9154f.mo2901c().entries(), list);
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        if (string.length() > 0) {
            String string2 = AbstractC12165o.m21669X(string).toString();
            StringBuilder sb3 = c5459d.f25178b;
            sb3.append(string2);
            sb3.append('\n');
        }
        Continuation continuation = null;
        if (string.length() == 0 || !enumC5460e.m13009a()) {
            c5459d.m13004a();
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("BODY Content-Type: " + abstractC9154f.mo2900b());
        sb4.append('\n');
        C7978e c7978eMo2900b2 = abstractC9154f.mo2900b();
        if (c7978eMo2900b2 == null || (charsetM21308a = AbstractC11917w.m21308a(c7978eMo2900b2)) == null) {
            charsetM21308a = AbstractC12151a.f46090a;
        }
        Charset charset = charsetM21308a;
        C5743c0 c5743c0M20545a = AbstractC11282ra.m20545a();
        AbstractC0878d0.m2345C(C0932v0.f3988a, AbstractC0899k0.f3949b, null, new C0550m0(c5743c0M20545a, charset, sb4, continuation, 12), 2).mo2405J(new C3542c(16, c5459d, sb4));
        return AbstractC11310t1.m20565a(abstractC9154f, c5743c0M20545a, c3951i);
    }

    /* JADX INFO: renamed from: b */
    public static final void m13013b(C5466k c5466k, StringBuilder sb2, InterfaceC6429b interfaceC6429b, Throwable th2) {
        if (c5466k.f25196b.m13011c()) {
            sb2.append("RESPONSE " + interfaceC6429b.mo2302s() + " failed with exception: " + th2);
        }
    }
}
