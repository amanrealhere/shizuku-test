package mq;

import io.grpc.Metadata;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.C8676w0;

/* JADX INFO: renamed from: mq.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC7292a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC8618d f30834b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7293b f30835c;

    public /* synthetic */ RunnableC7292a(AbstractC8618d abstractC8618d, C7293b c7293b, int i11) {
        this.f30833a = i11;
        this.f30834b = abstractC8618d;
        this.f30835c = c7293b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30833a;
        C7293b c7293b = this.f30835c;
        AbstractC8618d abstractC8618d = this.f30834b;
        switch (i11) {
            case 0:
                abstractC8618d.mo12320y(C8668t1.f36450f.m17841h("Call cancelled before it was started"), new Metadata());
                c7293b.m15615O();
                return;
            case 1:
                abstractC8618d.mo12320y(C8668t1.f36452h.m17841h("Deadline expired before the OHTTP call started"), new Metadata());
                c7293b.m15615O();
                return;
            default:
                try {
                    abstractC8618d.mo12320y(C8668t1.f36449e, new Metadata());
                    return;
                } finally {
                    C8676w0 c8676w0 = C7293b.f30836w;
                    c7293b.m15615O();
                }
        }
    }
}
