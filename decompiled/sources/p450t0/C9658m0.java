package p450t0;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p040c0.C1276f0;
import p203hy.C5518c;

/* JADX INFO: renamed from: t0.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9658m0 implements InterfaceC9656l1 {

    /* JADX INFO: renamed from: a */
    public final Function2 f39864a;

    /* JADX INFO: renamed from: b */
    public final C5518c f39865b;

    /* JADX INFO: renamed from: c */
    public C0915p1 f39866c;

    public C9658m0(CoroutineContext coroutineContext, Function2 function2) {
        this.f39864a = function2;
        this.f39865b = AbstractC0878d0.m2361c(coroutineContext);
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: b */
    public final void mo3034b() {
        C0915p1 c0915p1 = this.f39866c;
        if (c0915p1 != null) {
            c0915p1.mo2400B(new C1276f0());
        }
        this.f39866c = null;
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: c */
    public final void mo3035c() {
        C0915p1 c0915p1 = this.f39866c;
        if (c0915p1 != null) {
            c0915p1.mo2400B(new C1276f0());
        }
        this.f39866c = null;
    }

    @Override // p450t0.InterfaceC9656l1
    /* JADX INFO: renamed from: d */
    public final void mo3036d() {
        C0915p1 c0915p1 = this.f39866c;
        if (c0915p1 != null) {
            c0915p1.mo2419e(AbstractC0878d0.m2359a("Old job was still running!", null));
        }
        this.f39866c = AbstractC0878d0.m2345C(this.f39865b, null, null, this.f39864a, 3);
    }
}
