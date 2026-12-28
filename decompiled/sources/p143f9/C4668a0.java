package p143f9;

import android.os.DeadObjectException;
import android.os.RemoteException;
import ca.AbstractC1611i;
import ca.C1610h;
import ca.C1612j;
import ca.C1615m;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p004a3.C0080h;
import p088d9.C3973c;
import p116e9.C4212d;
import p116e9.C4219k;

/* JADX INFO: renamed from: f9.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4668a0 extends AbstractC4686s {

    /* JADX INFO: renamed from: b */
    public final C4678k f22856b;

    /* JADX INFO: renamed from: c */
    public final C1610h f22857c;

    /* JADX INFO: renamed from: d */
    public final C4667a f22858d;

    public C4668a0(int i11, C4678k c4678k, C1610h c1610h, C4667a c4667a) {
        super(i11);
        this.f22857c = c1610h;
        this.f22856b = c4678k;
        this.f22858d = c4667a;
        if (i11 == 2 && c4678k.f22893c) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: a */
    public final boolean mo12110a(C4682o c4682o) {
        return this.f22856b.f22893c;
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: b */
    public final C3973c[] mo12111b(C4682o c4682o) {
        return (C3973c[]) this.f22856b.f22892b;
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: c */
    public final void mo12112c(Status status) {
        this.f22858d.getClass();
        this.f22857c.m3454a(status.f6825c != null ? new C4219k(status) : new C4212d(status));
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: d */
    public final void mo12113d(Exception exc) {
        this.f22857c.m3454a(exc);
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: e */
    public final void mo12114e(C4682o c4682o) throws DeadObjectException {
        C1610h c1610h = this.f22857c;
        try {
            C4678k c4678k = this.f22856b;
            ((InterfaceC4677j) ((C4678k) c4678k.f22895e).f22895e).accept(c4682o.f22901h, c1610h);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e11) {
            mo12112c(AbstractC4686s.m12177g(e11));
        } catch (RuntimeException e12) {
            c1610h.m3454a(e12);
        }
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: f */
    public final void mo12115f(C4679l c4679l, boolean z9) {
        Boolean boolValueOf = Boolean.valueOf(z9);
        Map map = (Map) c4679l.f22898c;
        C1610h c1610h = this.f22857c;
        map.put(c1610h, boolValueOf);
        C1615m c1615m = c1610h.f6535a;
        C0080h c0080h = new C0080h(29, c4679l, c1610h, false);
        c1615m.getClass();
        c1615m.f6546b.m13933m(new C1612j(AbstractC1611i.f6536a, c0080h));
        c1615m.m3467l();
    }
}
