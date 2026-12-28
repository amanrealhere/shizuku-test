package p267ks;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import mu.C7341x;
import p021ay.C0921r1;
import p076cs.AbstractC3533g;
import p077ct.C3548i;
import p154fs.C4862k0;
import p154fs.C4864l0;
import p355os.C7983g0;
import p355os.C7991o;
import p355os.C7997u;
import rs.AbstractC9154f;

/* JADX INFO: renamed from: ks.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6432e {

    /* JADX INFO: renamed from: a */
    public final C7983g0 f28192a;

    /* JADX INFO: renamed from: b */
    public final C7997u f28193b;

    /* JADX INFO: renamed from: c */
    public final C7991o f28194c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9154f f28195d;

    /* JADX INFO: renamed from: e */
    public final Job f28196e;

    /* JADX INFO: renamed from: f */
    public final C3548i f28197f;

    /* JADX INFO: renamed from: g */
    public final Set f28198g;

    public C6432e(C7983g0 c7983g0, C7997u method, C7991o c7991o, AbstractC9154f abstractC9154f, C0921r1 executionContext, C3548i attributes) {
        Set setKeySet;
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(executionContext, "executionContext");
        AbstractC6405j.m14278f(attributes, "attributes");
        this.f28192a = c7983g0;
        this.f28193b = method;
        this.f28194c = c7991o;
        this.f28195d = abstractC9154f;
        this.f28196e = executionContext;
        this.f28197f = attributes;
        Map map = (Map) attributes.m10777e(AbstractC3533g.f19323a);
        this.f28198g = (map == null || (setKeySet = map.keySet()) == null) ? C7341x.f30923a : setKeySet;
    }

    /* JADX INFO: renamed from: a */
    public final Object m14319a() {
        C4862k0 c4862k0 = C4864l0.f23253d;
        Map map = (Map) this.f28197f.m10777e(AbstractC3533g.f19323a);
        if (map != null) {
            return map.get(c4862k0);
        }
        return null;
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.f28192a + ", method=" + this.f28193b + ')';
    }
}
