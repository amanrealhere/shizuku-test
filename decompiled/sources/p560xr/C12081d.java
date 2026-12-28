package p560xr;

import androidx.room.C0624a0;
import io.grpc.Metadata;
import io.grpc.stub.StreamObserver;
import mp.C7291b;
import p015ak.RunnableC0272g;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.C8677w1;

/* JADX INFO: renamed from: xr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12081d extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f45986j;

    /* JADX INFO: renamed from: k */
    public boolean f45987k;

    /* JADX INFO: renamed from: l */
    public final Object f45988l;

    /* JADX INFO: renamed from: m */
    public Object f45989m;

    public C12081d(StreamObserver streamObserver, C12079b c12079b) {
        C0624a0 c0624a0;
        this.f45986j = 0;
        this.f45988l = streamObserver;
        this.f45989m = c12079b;
        if ((streamObserver instanceof C7291b) && (c0624a0 = ((C7291b) streamObserver).f30832f) != null) {
            c0624a0.invoke(c12079b);
        }
        c12079b.f45979a = true;
    }

    /* JADX INFO: renamed from: O */
    private final void m21515O(Metadata metadata) {
    }

    /* JADX INFO: renamed from: P */
    private final void m21516P(Metadata metadata) {
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: A */
    public final void mo12318A(Object obj) {
        switch (this.f45986j) {
            case 0:
                C12079b c12079b = (C12079b) this.f45989m;
                boolean z9 = c12079b.f45981c;
                if (this.f45987k && !z9) {
                    throw C8668t1.f36456l.m17841h("More than one responses received for unary or client-streaming call").m17837a();
                }
                this.f45987k = true;
                ((StreamObserver) this.f45988l).onNext(obj);
                if (z9) {
                    AbstractC8618d abstractC8618d = c12079b.f45980b;
                    if (z9) {
                        abstractC8618d.mo12612F(1);
                        return;
                    } else {
                        abstractC8618d.mo12612F(2);
                        return;
                    }
                }
                return;
            default:
                if (this.f45987k) {
                    throw C8668t1.f36456l.m17841h("More than one value received for unary call").m17837a();
                }
                this.f45989m = obj;
                this.f45987k = true;
                return;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: B */
    public void mo12319B() {
        switch (this.f45986j) {
            case 0:
                RunnableC0272g runnableC0272g = ((C12079b) this.f45989m).f45982d;
                if (runnableC0272g != null) {
                    runnableC0272g.run();
                }
                break;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m21517Q() {
        switch (this.f45986j) {
            case 0:
                C12079b c12079b = (C12079b) this.f45989m;
                AbstractC8618d abstractC8618d = c12079b.f45980b;
                if (!c12079b.f45981c) {
                    abstractC8618d.mo12612F(2);
                } else {
                    abstractC8618d.mo12612F(1);
                }
                break;
            default:
                ((C12080c) this.f45988l).f45985a.mo12612F(2);
                break;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: y */
    public final void mo12320y(C8668t1 c8668t1, Metadata metadata) {
        switch (this.f45986j) {
            case 0:
                StreamObserver streamObserver = (StreamObserver) this.f45988l;
                if (!c8668t1.m17839f()) {
                    streamObserver.onError(new C8677w1(c8668t1, metadata));
                } else {
                    streamObserver.onCompleted();
                }
                break;
            default:
                C12080c c12080c = (C12080c) this.f45988l;
                if (!c8668t1.m17839f()) {
                    c12080c.setException(new C8677w1(c8668t1, metadata));
                } else {
                    if (!this.f45987k) {
                        c12080c.setException(new C8677w1(C8668t1.f36456l.m17841h("No value received for unary call"), metadata));
                    }
                    c12080c.set(this.f45989m);
                }
                break;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: z */
    public final void mo12321z(Metadata metadata) {
        int i11 = this.f45986j;
    }

    public C12081d(C12080c c12080c) {
        this.f45986j = 1;
        this.f45987k = false;
        this.f45988l = c12080c;
    }
}
