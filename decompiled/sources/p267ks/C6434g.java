package p267ks;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p155ft.AbstractC4881a;
import p155ft.C4882b;
import p355os.C7998v;
import p355os.C7999w;
import p355os.InterfaceC7989m;

/* JADX INFO: renamed from: ks.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C6434g {

    /* JADX INFO: renamed from: a */
    public final C7999w f28211a;

    /* JADX INFO: renamed from: b */
    public final C4882b f28212b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7989m f28213c;

    /* JADX INFO: renamed from: d */
    public final C7998v f28214d;

    /* JADX INFO: renamed from: e */
    public final Object f28215e;

    /* JADX INFO: renamed from: f */
    public final CoroutineContext f28216f;

    /* JADX INFO: renamed from: g */
    public final C4882b f28217g;

    public C6434g(C7999w c7999w, C4882b requestTime, InterfaceC7989m interfaceC7989m, C7998v version, Object body, CoroutineContext callContext) {
        AbstractC6405j.m14278f(requestTime, "requestTime");
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(body, "body");
        AbstractC6405j.m14278f(callContext, "callContext");
        this.f28211a = c7999w;
        this.f28212b = requestTime;
        this.f28213c = interfaceC7989m;
        this.f28214d = version;
        this.f28215e = body;
        this.f28216f = callContext;
        this.f28217g = AbstractC4881a.m12342a(null);
    }

    public final String toString() {
        return "HttpResponseData=(statusCode=" + this.f28211a + ')';
    }
}
