package p594yr;

import androidx.fragment.app.C0468m0;
import java.util.concurrent.ScheduledExecutorService;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.ExecutorC8686z1;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: yr.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12847a extends AbstractC8618d {
    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: E */
    public final void mo17700E() {
        mo22348O().mo17700E();
    }

    /* JADX INFO: renamed from: O */
    public abstract AbstractC8618d mo22348O();

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: i */
    public AbstractC8618d mo17708i(C7238b c7238b) {
        return mo22348O().mo17708i(c7238b);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: l */
    public final AbstractC8618d mo17711l() {
        return mo22348O().mo17711l();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: n */
    public final ScheduledExecutorService mo17713n() {
        return mo22348O().mo17713n();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: p */
    public final ExecutorC8686z1 mo17715p() {
        return mo22348O().mo17715p();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(mo22348O(), "delegate");
        return c0468m0M22073b.toString();
    }
}
