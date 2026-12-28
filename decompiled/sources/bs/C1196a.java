package bs;

import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0548l0;
import io.ktor.utils.p222io.C5751g0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import ms.AbstractC7305b;
import ms.C7306c;
import p021ay.C0921r1;
import p021ay.C0932v0;
import p355os.C7978e;
import p355os.C7999w;
import p355os.InterfaceC7989m;
import p522w9.AbstractC11263qa;
import p522w9.AbstractC11373wa;
import rs.AbstractC9152d;
import rs.AbstractC9153e;
import rs.AbstractC9154f;
import rs.C9155g;

/* JADX INFO: renamed from: bs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1196a extends AbstractC9153e {

    /* JADX INFO: renamed from: a */
    public final AbstractC9154f f5084a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f5085b;

    /* JADX INFO: renamed from: c */
    public final Function3 f5086c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC5753h0 f5087d;

    public C1196a(AbstractC9154f delegate, C0921r1 callContext, Function3 function3) {
        InterfaceC5753h0 interfaceC5753h0Mo2903e;
        AbstractC6405j.m14278f(delegate, "delegate");
        AbstractC6405j.m14278f(callContext, "callContext");
        this.f5084a = delegate;
        this.f5085b = callContext;
        this.f5086c = function3;
        if (delegate instanceof AbstractC9152d) {
            interfaceC5753h0Mo2903e = AbstractC11263qa.m20539a(((AbstractC9152d) delegate).mo12335e());
        } else if (delegate instanceof C7306c) {
            InterfaceC5753h0.f26096a.getClass();
            interfaceC5753h0Mo2903e = (InterfaceC5753h0) C5751g0.f26090b.getValue();
        } else if (delegate instanceof AbstractC9153e) {
            interfaceC5753h0Mo2903e = ((AbstractC9153e) delegate).mo2903e();
        } else {
            if (!(delegate instanceof C9155g)) {
                throw new C0436e0(7);
            }
            interfaceC5753h0Mo2903e = AbstractC11373wa.m20615c(C0932v0.f3988a, callContext, true, new C0548l0(this, (Continuation) null, 3)).f26206b;
        }
        this.f5087d = interfaceC5753h0Mo2903e;
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: a */
    public final Long mo2899a() {
        return this.f5084a.mo2899a();
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: b */
    public final C7978e mo2900b() {
        return this.f5084a.mo2900b();
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: c */
    public final InterfaceC7989m mo2901c() {
        return this.f5084a.mo2901c();
    }

    @Override // rs.AbstractC9154f
    /* JADX INFO: renamed from: d */
    public final C7999w mo2902d() {
        return this.f5084a.mo2902d();
    }

    @Override // rs.AbstractC9153e
    /* JADX INFO: renamed from: e */
    public final InterfaceC5753h0 mo2903e() {
        return AbstractC7305b.m15620a(this.f5087d, this.f5085b, this.f5084a.mo2899a(), this.f5086c);
    }
}
