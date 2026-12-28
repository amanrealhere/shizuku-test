package p252jy;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC6422a;
import p203hy.AbstractC5516a;

/* JADX INFO: renamed from: jy.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C6244m extends AbstractC6422a {

    /* JADX INFO: renamed from: c */
    public static final C6244m f27682c = new C6244m();

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: D */
    public final void mo2478D(CoroutineContext coroutineContext, Runnable runnable) {
        C6237f.f27670d.f27672c.m14067d(runnable, true, false);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: f0 */
    public final void mo13059f0(CoroutineContext coroutineContext, Runnable runnable) {
        C6237f.f27670d.f27672c.m14067d(runnable, true, true);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(i11);
        return i11 >= AbstractC6243l.f27679d ? this : super.mo2470h0(i11);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return "Dispatchers.IO";
    }
}
