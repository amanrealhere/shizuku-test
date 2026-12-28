package p135f1;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p040c0.C1276f0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.C1455o1;
import p042c2.InterfaceC1447m;
import p079d0.C3683z;
import p081d2.C3790r;
import p203hy.C5518c;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: f1.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4518k implements InterfaceC1447m {

    /* JADX INFO: renamed from: H */
    public AbstractC1440j1 f22168H;

    /* JADX INFO: renamed from: L */
    public boolean f22169L;

    /* JADX INFO: renamed from: M */
    public boolean f22170M;

    /* JADX INFO: renamed from: Q */
    public boolean f22171Q;

    /* JADX INFO: renamed from: X */
    public boolean f22172X;

    /* JADX INFO: renamed from: Y */
    public boolean f22173Y;

    /* JADX INFO: renamed from: b */
    public C5518c f22175b;

    /* JADX INFO: renamed from: c */
    public int f22176c;

    /* JADX INFO: renamed from: e */
    public AbstractC4518k f22178e;

    /* JADX INFO: renamed from: f */
    public AbstractC4518k f22179f;

    /* JADX INFO: renamed from: s */
    public C1455o1 f22180s;

    /* JADX INFO: renamed from: a */
    public AbstractC4518k f22174a = this;

    /* JADX INFO: renamed from: d */
    public int f22177d = -1;

    /* JADX INFO: renamed from: j0 */
    public final CoroutineScope m11933j0() {
        C5518c c5518c = this.f22175b;
        if (c5518c != null) {
            return c5518c;
        }
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(((C3790r) AbstractC1426f.m3138w(this)).getCoroutineContext().mo2091j(new C0873b1((Job) ((C3790r) AbstractC1426f.m3138w(this)).getCoroutineContext().mo2090U(C0940y.f3999b))));
        this.f22175b = c5518cM2361c;
        return c5518cM2361c;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean mo114k0() {
        return !(this instanceof C3683z);
    }

    /* JADX INFO: renamed from: l0 */
    public void mo3257l0() {
        if (this.f22173Y) {
            AbstractC12687ve.m22203b("node attached multiple times");
            throw null;
        }
        if (this.f22168H == null) {
            AbstractC12687ve.m22203b("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f22173Y = true;
        this.f22171Q = true;
    }

    /* JADX INFO: renamed from: m0 */
    public void mo3258m0() {
        if (!this.f22173Y) {
            AbstractC12687ve.m22203b("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.f22171Q) {
            AbstractC12687ve.m22203b("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.f22172X) {
            AbstractC12687ve.m22203b("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f22173Y = false;
        C5518c c5518c = this.f22175b;
        if (c5518c != null) {
            AbstractC0878d0.m2368j(c5518c, new C1276f0("The Modifier.Node was detached", 2));
            this.f22175b = null;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void mo3097n0() {
    }

    /* JADX INFO: renamed from: o0 */
    public void mo3098o0() {
    }

    /* JADX INFO: renamed from: p0 */
    public void mo10862p0() {
    }

    /* JADX INFO: renamed from: q0 */
    public void mo3259q0() {
        if (this.f22173Y) {
            mo10862p0();
        } else {
            AbstractC12687ve.m22203b("reset() called on an unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void mo3260r0() {
        if (!this.f22173Y) {
            AbstractC12687ve.m22203b("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f22171Q) {
            AbstractC12687ve.m22203b("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f22171Q = false;
        mo3097n0();
        this.f22172X = true;
    }

    /* JADX INFO: renamed from: s0 */
    public void mo3261s0() {
        if (!this.f22173Y) {
            AbstractC12687ve.m22203b("node detached multiple times");
            throw null;
        }
        if (this.f22168H == null) {
            AbstractC12687ve.m22203b("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f22172X) {
            AbstractC12687ve.m22203b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f22172X = false;
        mo3098o0();
    }

    /* JADX INFO: renamed from: t0 */
    public void mo3262t0(AbstractC4518k abstractC4518k) {
        this.f22174a = abstractC4518k;
    }

    /* JADX INFO: renamed from: u0 */
    public void mo3263u0(AbstractC1440j1 abstractC1440j1) {
        this.f22168H = abstractC1440j1;
    }
}
