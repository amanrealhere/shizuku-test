package p430rr;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import java.io.InputStream;
import java.util.logging.Logger;
import p005a4.RunnableC0090b;
import p403qr.InterfaceC8636j;
import p509vt.AbstractC10805b;
import p578y9.AbstractC12580pf;
import sr.C9493k;
import sr.C9494l;

/* JADX INFO: renamed from: rr.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9000e implements InterfaceC9069n5 {

    /* JADX INFO: renamed from: a */
    public static final Logger f37382a = Logger.getLogger(AbstractC9000e.class.getName());

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: a */
    public final void mo18302a(int i11) {
        C9493k c9493k = ((C9494l) this).f39020m;
        c9493k.getClass();
        AbstractC10805b.m20141b();
        RunnableC0090b runnableC0090b = new RunnableC0090b(i11, 5, c9493k);
        synchronized (c9493k.f39012x) {
            runnableC0090b.run();
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: b */
    public final void mo18303b(InterfaceC8636j interfaceC8636j) {
        ((AbstractC8986c) this).f37350c.mo12449b(interfaceC8636j);
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: d */
    public final void mo18304d(InputStream inputStream) {
        AbstractC12580pf.m22112i(inputStream, Contract.MESSAGE);
        try {
            if (!((AbstractC8986c) this).f37350c.isClosed()) {
                ((AbstractC8986c) this).f37350c.mo12454j(inputStream);
            }
        } finally {
            AbstractC9023h1.m18315b(inputStream);
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: e */
    public final void mo18305e() {
        C9493k c9493k = ((C9494l) this).f39020m;
        C9025h3 c9025h3 = c9493k.f37319d;
        c9025h3.f37453a = c9493k;
        c9493k.f37316a = c9025h3;
    }

    @Override // p430rr.InterfaceC9069n5
    public final void flush() {
        InterfaceC8995d1 interfaceC8995d1 = ((AbstractC8986c) this).f37350c;
        if (interfaceC8995d1.isClosed()) {
            return;
        }
        interfaceC8995d1.flush();
    }
}
