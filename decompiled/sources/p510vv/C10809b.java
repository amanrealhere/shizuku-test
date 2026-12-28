package p510vv;

import kotlin.jvm.internal.AbstractC6405j;
import nu.C7657g;
import o00.AbstractC7729g0;
import p432rv.AbstractC9198f1;
import p432rv.C9183a1;
import p432rv.C9186b1;
import p432rv.C9189c1;
import p432rv.C9234x0;

/* JADX INFO: renamed from: vv.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10809b extends AbstractC7729g0 {

    /* JADX INFO: renamed from: d */
    public static final C10809b f43114d = new C10809b("protected_and_package", true);

    @Override // o00.AbstractC7729g0
    /* JADX INFO: renamed from: d */
    public final Integer mo16352d(AbstractC7729g0 visibility) {
        AbstractC6405j.m14278f(visibility, "visibility");
        if (equals(visibility)) {
            return 0;
        }
        if (visibility == C9234x0.f38109d) {
            return null;
        }
        C7657g c7657g = AbstractC9198f1.f38070a;
        return (visibility == C9183a1.f38053d || visibility == C9186b1.f38056d) ? 1 : -1;
    }

    @Override // o00.AbstractC7729g0
    /* JADX INFO: renamed from: g */
    public final String mo16353g() {
        return "protected/*protected and package*/";
    }

    @Override // o00.AbstractC7729g0
    /* JADX INFO: renamed from: t */
    public final AbstractC7729g0 mo16354t() {
        return C9189c1.f38059d;
    }
}
