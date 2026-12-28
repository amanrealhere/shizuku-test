package p295lx;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p130ex.InterfaceC4354o;
import p329nx.C7689g;
import p329nx.C7695m;

/* JADX INFO: renamed from: lx.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6980c0 extends AbstractC6977b0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC7001m0 f30050b;

    /* JADX INFO: renamed from: c */
    public final List f30051c;

    /* JADX INFO: renamed from: d */
    public final boolean f30052d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4354o f30053e;

    /* JADX INFO: renamed from: f */
    public final Function1 f30054f;

    public C6980c0(InterfaceC7001m0 constructor, List arguments, boolean z9, InterfaceC4354o memberScope, Function1 function1) {
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6405j.m14278f(memberScope, "memberScope");
        this.f30050b = constructor;
        this.f30051c = arguments;
        this.f30052d = z9;
        this.f30053e = memberScope;
        this.f30054f = function1;
        if (!(memberScope instanceof C7689g) || (memberScope instanceof C7695m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        if (z9 == this.f30052d) {
            return this;
        }
        return z9 ? new C6974a0(this, 1) : new C6974a0(this, 0);
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C6983d0(this, newAttributes);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        return this.f30053e;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return this.f30051c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        C6993i0.f30074b.getClass();
        return C6993i0.f30075c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return this.f30050b;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return this.f30052d;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) this.f30054f.invoke(kotlinTypeRefiner);
        return abstractC6977b0 == null ? this : abstractC6977b0;
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) this.f30054f.invoke(kotlinTypeRefiner);
        return abstractC6977b0 == null ? this : abstractC6977b0;
    }
}
