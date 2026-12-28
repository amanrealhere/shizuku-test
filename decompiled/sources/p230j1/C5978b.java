package p230j1;

import a10.C0009b;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p023b0.C0960d;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p042c2.InterfaceC1452n1;
import p042c2.InterfaceC1453o;
import p135f1.AbstractC4518k;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12396fa;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: j1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5978b extends AbstractC4518k implements InterfaceC1452n1, InterfaceC5977a, InterfaceC1453o {

    /* JADX INFO: renamed from: V1 */
    public boolean f26818V1;

    /* JADX INFO: renamed from: Z */
    public final C5979c f26819Z;

    /* JADX INFO: renamed from: h2 */
    public final C0960d f26820h2;

    public C5978b(C5979c c5979c, C0960d c0960d) {
        this.f26819Z = c5979c;
        this.f26820h2 = c0960d;
        c5979c.f26821a = this;
    }

    @Override // p042c2.InterfaceC1452n1
    /* JADX INFO: renamed from: S */
    public final void mo3267S() {
        m13681v0();
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        boolean z9 = this.f26818V1;
        C5979c c5979c = this.f26819Z;
        if (!z9) {
            c5979c.f26822b = null;
            AbstractC1426f.m3134s(this, new C1275f(8, this, c5979c));
            if (c5979c.f26822b == null) {
                AbstractC12687ve.m22204c("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f26818V1 = true;
        }
        C0009b c0009b = c5979c.f26822b;
        AbstractC6405j.m14275c(c0009b);
        ((AbstractC6406k) c0009b.f33b).invoke(c1439j0);
    }

    @Override // p230j1.InterfaceC5977a
    /* JADX INFO: renamed from: b */
    public final InterfaceC10641b mo3090b() {
        return AbstractC1426f.m3137v(this).f5756i2;
    }

    @Override // p230j1.InterfaceC5977a
    /* JADX INFO: renamed from: c */
    public final long mo3091c() {
        return AbstractC12396fa.m21910b(AbstractC1426f.m3135t(this, 128).f106c);
    }

    @Override // p230j1.InterfaceC5977a
    public final EnumC10649j getLayoutDirection() {
        return AbstractC1426f.m3137v(this).f5757j2;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13681v0() {
        this.f26818V1 = false;
        this.f26819Z.f26822b = null;
        AbstractC1426f.m3129n(this);
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: z */
    public final void mo3104z() {
        m13681v0();
    }
}
