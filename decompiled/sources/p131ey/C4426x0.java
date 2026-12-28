package p131ey;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p021ay.C0915p1;
import p106dy.EnumC4052c;
import p160fy.InterfaceC4929s;

/* JADX INFO: renamed from: ey.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4426x0 implements InterfaceC4430z0, InterfaceC4387j, InterfaceC4929s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4422v0 f21939a;

    public C4426x0(InterfaceC4422v0 interfaceC4422v0, C0915p1 c0915p1) {
        this.f21939a = interfaceC4422v0;
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        return this.f21939a.mo4801a();
    }

    @Override // p160fy.InterfaceC4929s
    /* JADX INFO: renamed from: b */
    public final InterfaceC4387j mo11819b(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return AbstractC4374e1.m11851r(this, coroutineContext, i11, enumC4052c);
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        return this.f21939a.mo2086c(interfaceC4390k, continuation);
    }
}
