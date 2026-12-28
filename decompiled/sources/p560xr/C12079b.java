package p560xr;

import io.grpc.stub.StreamObserver;
import p015ak.RunnableC0272g;
import p403qr.AbstractC8618d;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: xr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12079b implements StreamObserver {

    /* JADX INFO: renamed from: a */
    public boolean f45979a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8618d f45980b;

    /* JADX INFO: renamed from: c */
    public final boolean f45981c;

    /* JADX INFO: renamed from: d */
    public RunnableC0272g f45982d;

    /* JADX INFO: renamed from: e */
    public boolean f45983e = false;

    /* JADX INFO: renamed from: f */
    public boolean f45984f = false;

    public C12079b(AbstractC8618d abstractC8618d, boolean z9) {
        this.f45980b = abstractC8618d;
        this.f45981c = z9;
    }

    @Override // io.grpc.stub.StreamObserver
    public final void onCompleted() {
        this.f45980b.mo12615q();
        this.f45984f = true;
    }

    @Override // io.grpc.stub.StreamObserver
    public final void onError(Throwable th2) {
        this.f45980b.mo12614h("Cancelled by client with StreamObserver.onError()", th2);
        this.f45983e = true;
    }

    @Override // io.grpc.stub.StreamObserver
    public final void onNext(Object obj) {
        AbstractC12580pf.m22117n("Stream was terminated by error, no further calls are allowed", !this.f45983e);
        AbstractC12580pf.m22117n("Stream is already completed, no further calls are allowed", !this.f45984f);
        this.f45980b.mo12613H(obj);
    }
}
