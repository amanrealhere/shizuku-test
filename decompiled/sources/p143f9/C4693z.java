package p143f9;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.fragment.app.C0468m0;
import ca.C1610h;
import com.google.android.gms.common.api.Status;
import p010a9.C0179d;
import p042c2.C1422d1;
import p088d9.C3973c;
import p115e8.C4208e;
import p116e9.C4212d;

/* JADX INFO: renamed from: f9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C4693z extends AbstractC4686s {

    /* JADX INFO: renamed from: b */
    public final C1610h f22941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22942c;

    /* JADX INFO: renamed from: d */
    public final Object f22943d;

    public C4693z(int i11, C1610h c1610h) {
        super(i11);
        this.f22941b = c1610h;
    }

    /* JADX INFO: renamed from: i */
    private final /* bridge */ /* synthetic */ void m12179i(C4679l c4679l, boolean z9) {
    }

    /* JADX INFO: renamed from: j */
    private final /* bridge */ /* synthetic */ void m12180j(C4679l c4679l, boolean z9) {
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: a */
    public final boolean mo12110a(C4682o c4682o) {
        switch (this.f22942c) {
            case 0:
                return ((C4690w) this.f22943d).f22930a.f1980b;
            default:
                C4690w c4690w = (C4690w) c4682o.f22905l.get((C4674g) this.f22943d);
                return c4690w != null && c4690w.f22930a.f1980b;
        }
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: b */
    public final C3973c[] mo12111b(C4682o c4682o) {
        switch (this.f22942c) {
            case 0:
                return (C3973c[]) ((C4690w) this.f22943d).f22930a.f1982d;
            default:
                C4690w c4690w = (C4690w) c4682o.f22905l.get((C4674g) this.f22943d);
                if (c4690w == null) {
                    return null;
                }
                return (C3973c[]) c4690w.f22930a.f1982d;
        }
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: c */
    public final void mo12112c(Status status) {
        this.f22941b.m3454a(new C4212d(status));
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: d */
    public final void mo12113d(Exception exc) {
        this.f22941b.m3454a(exc);
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: e */
    public final void mo12114e(C4682o c4682o) throws DeadObjectException {
        try {
            m12181h(c4682o);
        } catch (DeadObjectException e2) {
            mo12112c(AbstractC4686s.m12177g(e2));
            throw e2;
        } catch (RemoteException e11) {
            mo12112c(AbstractC4686s.m12177g(e11));
        } catch (RuntimeException e12) {
            this.f22941b.m3454a(e12);
        }
    }

    @Override // p143f9.AbstractC4686s
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ void mo12115f(C4679l c4679l, boolean z9) {
        int i11 = this.f22942c;
    }

    /* JADX INFO: renamed from: h */
    public final void m12181h(C4682o c4682o) {
        switch (this.f22942c) {
            case 0:
                C0468m0 c0468m0 = ((C4690w) this.f22943d).f22930a;
                ((C0179d) ((C1422d1) c0468m0.f1983e).f5703c).accept(c4682o.f22901h, this.f22941b);
                C4674g c4674g = (C4674g) ((C4675h) ((C4690w) this.f22943d).f22930a.f1981c).f22890c;
                if (c4674g != null) {
                    c4682o.f22905l.put(c4674g, (C4690w) this.f22943d);
                }
                break;
            default:
                C4690w c4690w = (C4690w) c4682o.f22905l.remove((C4674g) this.f22943d);
                if (c4690w == null) {
                    C1610h c1610h = this.f22941b;
                    c1610h.f6535a.m3465j(Boolean.FALSE);
                } else {
                    ((C4208e) ((C1422d1) c4690w.f22931b.f21324b).f5704d).accept(c4682o.f22901h, this.f22941b);
                    C4675h c4675h = (C4675h) c4690w.f22930a.f1981c;
                    c4675h.f22889b = null;
                    c4675h.f22890c = null;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4693z(C4674g c4674g, C1610h c1610h) {
        this(4, c1610h);
        this.f22942c = 1;
        this.f22943d = c4674g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4693z(C4690w c4690w, C1610h c1610h) {
        this(3, c1610h);
        this.f22942c = 0;
        this.f22943d = c4690w;
    }
}
