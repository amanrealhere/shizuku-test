package p594yr;

import androidx.fragment.app.C0468m0;
import java.util.List;
import p403qr.AbstractC8618d;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: yr.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12849b extends AbstractC8618d {
    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        mo22349O().mo17701G();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public void mo17702I() {
        mo22349O().mo17702I();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: M */
    public void mo17705M(List list) {
        mo22349O().mo17705M(list);
    }

    /* JADX INFO: renamed from: O */
    public abstract AbstractC8618d mo22349O();

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: k */
    public final List mo17710k() {
        return mo22349O().mo17710k();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: l */
    public final AbstractC8618d mo17711l() {
        return mo22349O().mo17711l();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: m */
    public final Object mo17712m() {
        return mo22349O().mo17712m();
    }

    public String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(mo22349O(), "delegate");
        return c0468m0M22073b.toString();
    }
}
