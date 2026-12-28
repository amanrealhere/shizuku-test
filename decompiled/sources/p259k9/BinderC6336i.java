package p259k9;

import ca.C1610h;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.atomic.AtomicReference;
import p143f9.C4674g;
import p172g9.AbstractC5116s;
import p238j9.C6120d;
import p238j9.InterfaceC6117a;
import p474u9.AbstractC10228p8;

/* JADX INFO: renamed from: k9.i */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6336i extends AbstractBinderC6329b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AtomicReference f27959i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1610h f27960j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC6117a f27961k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C6337j f27962l;

    public BinderC6336i(C6337j c6337j, AtomicReference atomicReference, C1610h c1610h, InterfaceC6117a interfaceC6117a) {
        this.f27962l = c6337j;
        this.f27959i = atomicReference;
        this.f27960j = c1610h;
        this.f27961k = interfaceC6117a;
    }

    @Override // p259k9.AbstractBinderC6329b, p259k9.InterfaceC6333f
    /* JADX INFO: renamed from: a */
    public final void mo14186a(Status status, C6120d c6120d) {
        if (c6120d != null) {
            this.f27959i.set(c6120d);
        }
        AbstractC10228p8.m19492a(status, null, this.f27960j);
        if (status.f6823a > 0 || (c6120d != null && c6120d.f27229b)) {
            String simpleName = InterfaceC6117a.class.getSimpleName();
            InterfaceC6117a interfaceC6117a = this.f27961k;
            AbstractC5116s.m12596f(interfaceC6117a, "Listener must not be null");
            AbstractC5116s.m12594d(simpleName, "Listener type must not be empty");
            this.f27962l.m11681b(new C4674g(interfaceC6117a, simpleName));
        }
    }
}
