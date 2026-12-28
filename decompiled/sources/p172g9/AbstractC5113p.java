package p172g9;

import android.os.Bundle;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3971a;

/* JADX INFO: renamed from: g9.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5113p {

    /* JADX INFO: renamed from: a */
    public Boolean f24028a;

    /* JADX INFO: renamed from: b */
    public boolean f24029b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1716a f24030c;

    /* JADX INFO: renamed from: d */
    public final int f24031d;

    /* JADX INFO: renamed from: e */
    public final Bundle f24032e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC1716a f24033f;

    public AbstractC5113p(AbstractC1716a abstractC1716a, int i11, Bundle bundle) {
        this.f24033f = abstractC1716a;
        Boolean bool = Boolean.TRUE;
        this.f24030c = abstractC1716a;
        this.f24028a = bool;
        this.f24029b = false;
        this.f24031d = i11;
        this.f24032e = bundle;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo12587a(C3971a c3971a);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo12588b();

    /* JADX INFO: renamed from: c */
    public final void m12589c() {
        synchronized (this) {
            this.f24028a = null;
        }
        synchronized (this.f24030c.f6838k) {
            this.f24030c.f6838k.remove(this);
        }
    }
}
