package as;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import ls.AbstractC6835b;
import p088d9.C3973c;
import p355os.AbstractC7994r;
import p355os.InterfaceC7989m;
import p566xx.AbstractC12166p;

/* JADX INFO: renamed from: as.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0771c extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3741a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f3742b;

    public C0771c(C3973c c3973c) {
        this.f3742b = c3973c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        switch (this.f3741a) {
            case 0:
                return (String) this.f3742b;
            default:
                return "Missing ".concat(String.valueOf((C3973c) this.f3742b));
        }
    }

    public C0771c(AbstractC6835b abstractC6835b, KClass from, KClass to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        StringBuilder sb2 = new StringBuilder("\n        Expected response body of the type '");
        sb2.append(to);
        sb2.append("' but was '");
        sb2.append(from);
        sb2.append("'\n        In response from `");
        sb2.append(abstractC6835b.mo2303b().m2297c().mo2302s());
        sb2.append("`\n        Response status `");
        sb2.append(abstractC6835b.mo2307g());
        sb2.append("`\n        Response header `ContentType: ");
        InterfaceC7989m interfaceC7989mMo2301a = abstractC6835b.mo2301a();
        List list = AbstractC7994r.f33901a;
        sb2.append(interfaceC7989mMo2301a.mo10783n("Content-Type"));
        sb2.append("` \n        Request header `Accept: ");
        sb2.append(abstractC6835b.mo2303b().m2297c().mo2301a().mo10783n("Accept"));
        sb2.append("`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
        this.f3742b = AbstractC12166p.m21682c(sb2.toString());
    }
}
