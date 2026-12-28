package p131ey;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p021ay.C0915p1;
import p106dy.EnumC4052c;
import p160fy.InterfaceC4929s;

/* JADX INFO: renamed from: ey.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4428y0 implements InterfaceC4404o1, InterfaceC4387j, InterfaceC4929s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4404o1 f21943a;

    public C4428y0(InterfaceC4424w0 interfaceC4424w0, C0915p1 c0915p1) {
        this.f21943a = interfaceC4424w0;
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        return this.f21943a.mo4801a();
    }

    @Override // p160fy.InterfaceC4929s
    /* JADX INFO: renamed from: b */
    public final InterfaceC4387j mo11819b(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return (((i11 < 0 || i11 >= 2) && i11 != -2) || enumC4052c != EnumC4052c.DROP_OLDEST) ? AbstractC4374e1.m11851r(this, coroutineContext, i11, enumC4052c) : this;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        return this.f21943a.mo2086c(interfaceC4390k, continuation);
    }

    @Override // p131ey.InterfaceC4404o1
    public final Object getValue() {
        return this.f21943a.getValue();
    }
}
