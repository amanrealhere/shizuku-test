package p108e0;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.AbstractC0287a;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import p003a2.C0056t;
import p003a2.C0069z0;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p023b0.C0960d;
import p027b4.C0998f;
import p040c0.C1311x;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1452n1;
import p042c2.InterfaceC1485y1;
import p079d0.C3638e0;
import p079d0.EnumC3670s0;
import p079d0.InterfaceC3684z0;
import p134f0.C4462i;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5612i;
import p229j0.C5973d;
import p255k1.C6274u;
import p255k1.InterfaceC6264k;
import p255k1.InterfaceC6267n;
import p274l1.C6518c;
import p306m8.C7238b;
import p466u1.C9995a;
import p466u1.InterfaceC9997c;
import p493v1.C10638e;
import p494v2.InterfaceC10641b;
import p517w1.C10902g;
import p517w1.C10909n;
import p517w1.EnumC10903h;
import p522w9.AbstractC11247pd;
import p578y9.AbstractC12475k0;
import p578y9.AbstractC12493l0;
import ru.EnumC9174a;
import tm.C9809a;

/* JADX INFO: renamed from: e0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4155w0 extends AbstractC4097b0 implements InterfaceC1452n1, InterfaceC6267n, InterfaceC9997c, InterfaceC1485y1 {

    /* JADX INFO: renamed from: p2 */
    public InterfaceC3684z0 f21212p2;

    /* JADX INFO: renamed from: q2 */
    public C4129m f21213q2;

    /* JADX INFO: renamed from: r2 */
    public final C7238b f21214r2;

    /* JADX INFO: renamed from: s2 */
    public final C4133n0 f21215s2;

    /* JADX INFO: renamed from: t2 */
    public final C4129m f21216t2;

    /* JADX INFO: renamed from: u2 */
    public final C4104d1 f21217u2;

    /* JADX INFO: renamed from: v2 */
    public final C0998f f21218v2;

    /* JADX INFO: renamed from: w2 */
    public final C4120j f21219w2;

    /* JADX INFO: renamed from: x2 */
    public C4093a f21220x2;

    /* JADX INFO: renamed from: y2 */
    public C0056t f21221y2;

    /* JADX INFO: renamed from: z2 */
    public C4149t0 f21222z2;

    public C4155w0(InterfaceC3684z0 interfaceC3684z0, C4129m c4129m, EnumC4118i0 enumC4118i0, InterfaceC4157x0 interfaceC4157x0, C4462i c4462i, boolean z9, boolean z11) {
        super(C4105e.f21037e, z9, c4462i, enumC4118i0);
        this.f21212p2 = interfaceC3684z0;
        this.f21213q2 = c4129m;
        C7238b c7238b = new C7238b(29);
        this.f21214r2 = c7238b;
        C4133n0 c4133n0 = new C4133n0();
        c4133n0.f21140Z = z9;
        m3264v0(c4133n0);
        this.f21215s2 = c4133n0;
        C4129m c4129m2 = new C4129m(new C1311x(new C9809a(AbstractC0287a.f1266c)));
        this.f21216t2 = c4129m2;
        InterfaceC3684z0 interfaceC3684z1 = this.f21212p2;
        C4129m c4129m3 = this.f21213q2;
        C4104d1 c4104d1 = new C4104d1(interfaceC4157x0, interfaceC3684z1, c4129m3 == null ? c4129m2 : c4129m3, enumC4118i0, z11, c7238b);
        this.f21217u2 = c4104d1;
        C0998f c0998f = new C0998f(c4104d1, z9, 3);
        this.f21218v2 = c0998f;
        C4120j c4120j = new C4120j(enumC4118i0, c4104d1, z11);
        m3264v0(c4120j);
        this.f21219w2 = c4120j;
        m3264v0(new C10638e(c0998f, c7238b));
        m3264v0(new C6274u());
        C5973d c5973d = new C5973d();
        c5973d.f26807Z = c4120j;
        m3264v0(c5973d);
        C0960d c0960d = new C0960d(14, this);
        C3638e0 c3638e0 = new C3638e0();
        c3638e0.f19615Z = c0960d;
        m3264v0(c3638e0);
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: C0 */
    public final Object mo11537C0(C4094a0 c4094a0, C4094a0 c4094a1) {
        EnumC3670s0 enumC3670s0 = EnumC3670s0.UserInput;
        C4104d1 c4104d1 = this.f21217u2;
        Object objM11549e = c4104d1.m11549e(enumC3670s0, new C0154r0(c4094a0, c4104d1, (Continuation) null, 14), c4094a1);
        return objM11549e == EnumC9174a.COROUTINE_SUSPENDED ? objM11549e : Unit.f28134a;
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: D0 */
    public final void mo11538D0(long j11) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: E0 */
    public final void mo11539E0(long j11) {
        CoroutineScope coroutineScope = (CoroutineScope) ((AbstractC6406k) this.f21214r2.f30698c).invoke();
        if (coroutineScope == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        AbstractC0878d0.m2345C(coroutineScope, null, null, new C4149t0(this, j11, null, 0), 3);
    }

    @Override // p108e0.AbstractC4097b0
    /* JADX INFO: renamed from: F0 */
    public final boolean mo11540F0() {
        C4104d1 c4104d1 = this.f21217u2;
        if (c4104d1.f21025a.mo10865b()) {
            return true;
        }
        InterfaceC3684z0 interfaceC3684z0 = c4104d1.f21026b;
        return interfaceC3684z0 != null ? interfaceC3684z0.mo10872c() : false;
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        if (this.f21007j2 && (this.f21221y2 == null || this.f21222z2 == null)) {
            this.f21221y2 = new C0056t(7, this);
            this.f21222z2 = new C4149t0(this, null);
        }
        C0056t c0056t = this.f21221y2;
        if (c0056t != null) {
            KProperty[] kPropertyArr = AbstractC5621r.f25675a;
            c5612i.m13122f(AbstractC5611h.f25592d, new C5604a(null, c0056t));
        }
        C4149t0 c4149t0 = this.f21222z2;
        if (c4149t0 != null) {
            KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
            c5612i.m13122f(AbstractC5611h.f25593e, c4149t0);
        }
    }

    @Override // p042c2.InterfaceC1452n1
    /* JADX INFO: renamed from: S */
    public final void mo3267S() {
        AbstractC1426f.m3134s(this, new C0069z0(12, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p108e0.AbstractC4097b0, p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public final void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        long j12;
        ?? r1 = c10902g.f43465a;
        int size = r1.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((Boolean) this.f21006i2.invoke((C10909n) r1.get(i11))).booleanValue()) {
                super.mo3092c0(c10902g, enumC10903h, j11);
                break;
            }
        }
        if (enumC10903h == EnumC10903h.Main && c10902g.f43466b == 6) {
            ?? r12 = c10902g.f43465a;
            int size2 = r12.size();
            for (int i12 = 0; i12 < size2; i12++) {
                if (((C10909n) r12.get(i12)).m20300b()) {
                    return;
                }
            }
            AbstractC6405j.m14275c(this.f21220x2);
            InterfaceC10641b interfaceC10641b = AbstractC1426f.m3137v(this).f5756i2;
            C6518c c6518c = new C6518c(0L);
            int size3 = r12.size();
            int i13 = 0;
            while (true) {
                j12 = c6518c.f28596a;
                if (i13 >= size3) {
                    break;
                }
                c6518c = new C6518c(C6518c.m14526h(j12, ((C10909n) r12.get(i13)).f43479j));
                i13++;
            }
            AbstractC0878d0.m2345C(m11933j0(), null, null, new C4149t0(this, C6518c.m14527i(j12, -interfaceC10641b.mo118N(64)), null, 2), 3);
            int size4 = r12.size();
            for (int i14 = 0; i14 < size4; i14++) {
                ((C10909n) r12.get(i14)).m20299a();
            }
        }
    }

    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: f */
    public final boolean mo10893f(KeyEvent keyEvent) {
        return false;
    }

    @Override // p255k1.InterfaceC6267n
    /* JADX INFO: renamed from: i0 */
    public final void mo3095i0(InterfaceC6264k interfaceC6264k) {
        interfaceC6264k.mo3141b(false);
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        AbstractC1426f.m3134s(this, new C0069z0(12, this));
        this.f21220x2 = C4093a.f20990a;
    }

    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: q */
    public final boolean mo10894q(KeyEvent keyEvent) {
        long jM20526a;
        if (!this.f21007j2) {
            return false;
        }
        if ((!C9995a.m19278a(AbstractC12493l0.m22005a(keyEvent.getKeyCode()), C9995a.f40901l) && !C9995a.m19278a(AbstractC12493l0.m22005a(keyEvent.getKeyCode()), C9995a.f40900k)) || AbstractC12475k0.m21991a(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        EnumC4118i0 enumC4118i0 = this.f21217u2.f21028d;
        EnumC4118i0 enumC4118i1 = EnumC4118i0.Vertical;
        C4120j c4120j = this.f21219w2;
        if (enumC4118i0 == enumC4118i1) {
            int i11 = (int) (c4120j.f21090m2 & SeslTokenColorPrimitives.basic_token_gray_white);
            jM20526a = AbstractC11247pd.m20526a(0.0f, C9995a.m19278a(AbstractC12493l0.m22005a(keyEvent.getKeyCode()), C9995a.f40900k) ? i11 : -i11);
        } else {
            int i12 = (int) (c4120j.f21090m2 >> 32);
            jM20526a = AbstractC11247pd.m20526a(C9995a.m19278a(AbstractC12493l0.m22005a(keyEvent.getKeyCode()), C9995a.f40900k) ? i12 : -i12, 0.0f);
        }
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C4149t0(this, jM20526a, null, 1), 3);
        return true;
    }
}
