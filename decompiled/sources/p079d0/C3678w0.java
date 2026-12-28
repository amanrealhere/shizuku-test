package p079d0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p023b0.C0960d;
import p042c2.C1439j0;
import p108e0.C4101c1;
import p108e0.C4104d1;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.C7073y;
import p299m1.InterfaceC7052h0;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import ru.EnumC9174a;

/* JADX INFO: renamed from: d0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3678w0 implements InterfaceC3658m0, InterfaceC3684z0, InterfaceC7052h0 {

    /* JADX INFO: renamed from: b */
    public static final C3678w0 f19760b = new C3678w0(0);

    /* JADX INFO: renamed from: c */
    public static final C3678w0 f19761c = new C3678w0(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19762a;

    public /* synthetic */ C3678w0(int i11) {
        this.f19762a = i11;
    }

    @Override // p299m1.InterfaceC7052h0
    /* JADX INFO: renamed from: a */
    public AbstractC7038a0 mo10897a(long j11, EnumC10649j enumC10649j, InterfaceC10641b interfaceC10641b) {
        switch (this.f19762a) {
            case 3:
                float fMo119T = interfaceC10641b.mo119T(AbstractC3673u.f19740a);
                return new C7073y(new C6519d(0.0f, -fMo119T, C6521f.m14539d(j11), C6521f.m14537b(j11) + fMo119T));
            default:
                float fMo119T2 = interfaceC10641b.mo119T(AbstractC3673u.f19740a);
                return new C7073y(new C6519d(-fMo119T2, 0.0f, C6521f.m14539d(j11) + fMo119T2, C6521f.m14537b(j11)));
        }
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: b */
    public InterfaceC4519l mo10871b() {
        return C4516i.f22167a;
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: c */
    public boolean mo10872c() {
        return false;
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: d */
    public long mo10873d(long j11, int i11, C0960d c0960d) {
        c0960d.getClass();
        C4104d1 c4104d1 = (C4104d1) c0960d.f4035c;
        return new C6518c(C4104d1.m11545a(c4104d1, c4104d1.f21032h, j11, c4104d1.f21031g)).f28596a;
    }

    @Override // p079d0.InterfaceC3684z0
    /* JADX INFO: renamed from: e */
    public Object mo10874e(long j11, C4101c1 c4101c1, Continuation continuation) {
        C4101c1 c4101c2 = new C4101c1(c4101c1.f21018H, continuation);
        c4101c2.f21021s = j11;
        Unit unit = Unit.f28134a;
        Object objInvokeSuspend = c4101c2.invokeSuspend(unit);
        return objInvokeSuspend == EnumC9174a.COROUTINE_SUSPENDED ? objInvokeSuspend : unit;
    }

    @Override // p079d0.InterfaceC3658m0
    /* JADX INFO: renamed from: f */
    public void mo10888f(C1439j0 c1439j0) {
        c1439j0.m3203a();
    }
}
