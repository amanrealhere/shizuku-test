package p430rr;

import aq.C0726b0;
import io.grpc.Metadata;
import java.util.logging.Level;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p509vt.AbstractC10805b;
import p509vt.C10804a;

/* JADX INFO: renamed from: rr.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C9105t extends AbstractRunnableC9008f0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8668t1 f37726c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Metadata f37727d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7238b f37728e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9105t(C7238b c7238b, C8668t1 c8668t1, Metadata metadata) {
        super(0, ((C9119v) c7238b.f30699d).f37769n);
        this.f37728e = c7238b;
        this.f37726c = c8668t1;
        this.f37727d = metadata;
    }

    @Override // p430rr.AbstractRunnableC9008f0
    /* JADX INFO: renamed from: b */
    public final void mo18309b() {
        AbstractC10805b.m20142c();
        try {
            AbstractC10805b.m20140a();
            C10804a c10804a = AbstractC10805b.f43109a;
            c10804a.getClass();
            m18408c();
            c10804a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m18408c() {
        Metadata metadata;
        C7238b c7238b = this.f37728e;
        C9119v c9119v = (C9119v) c7238b.f30699d;
        c9119v.f37770o.m18402b();
        C8668t1 c8668t1 = (C8668t1) c7238b.f30698c;
        if (c8668t1 != null) {
            metadata = new Metadata();
        } else {
            c8668t1 = this.f37726c;
            metadata = this.f37727d;
        }
        try {
            try {
                ((AbstractC8618d) c7238b.f30697b).mo12320y(c8668t1, metadata);
            } catch (RuntimeException e2) {
                C9119v.f37763x.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", (Throwable) e2);
            }
            C0726b0 c0726b0 = c9119v.f37768m;
            if (c8668t1.m17839f()) {
                ((InterfaceC9010f2) c0726b0.f3521d).mo17193i();
            } else {
                ((InterfaceC9010f2) c0726b0.f3522e).mo17193i();
            }
        } catch (Throwable th2) {
            C0726b0 c0726b1 = c9119v.f37768m;
            if (c8668t1.m17839f()) {
                ((InterfaceC9010f2) c0726b1.f3521d).mo17193i();
            } else {
                ((InterfaceC9010f2) c0726b1.f3522e).mo17193i();
            }
            throw th2;
        }
    }
}
