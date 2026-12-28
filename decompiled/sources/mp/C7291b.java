package mp;

import androidx.room.C0624a0;
import aq.C0729d;
import bo.C1172o;
import bo.EnumC1170n;
import io.grpc.stub.StreamObserver;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0130f0;
import p099dq.AbstractC4012c;
import p559xq.C12067g;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: mp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7291b implements StreamObserver {

    /* JADX INFO: renamed from: a */
    public C0729d f30827a;

    /* JADX INFO: renamed from: b */
    public C0729d f30828b;

    /* JADX INFO: renamed from: c */
    public C0729d f30829c;

    /* JADX INFO: renamed from: d */
    public C0130f0 f30830d;

    /* JADX INFO: renamed from: e */
    public C0729d f30831e;

    /* JADX INFO: renamed from: f */
    public C0624a0 f30832f;

    @Override // io.grpc.stub.StreamObserver
    public final void onCompleted() {
        C0130f0 c0130f0 = this.f30830d;
        if (c0130f0 != null) {
            c0130f0.invoke();
        }
        AbstractC4012c.m11453e("InvokeStreamObserver", "onCompleted Connection closed by server");
    }

    @Override // io.grpc.stub.StreamObserver
    public final void onError(Throwable th2) {
        C0729d c0729d = this.f30831e;
        if (c0729d != null) {
            c0729d.invoke(th2);
        }
        th2.printStackTrace();
        AbstractC4012c.m11452d("InvokeStreamObserver", "onError: " + th2.getMessage(), null);
        String message = th2.getMessage();
        if (message == null || !AbstractC12165o.m21672s(message, "UNAVAILABLE", false)) {
            return;
        }
        AbstractC4012c.m11453e("InvokeStreamObserver", "onError resetConnectBackoff");
        C12067g.f45921a.m21508z();
    }

    @Override // io.grpc.stub.StreamObserver
    public final void onNext(Object obj) {
        C0729d c0729d;
        C1172o value = (C1172o) obj;
        AbstractC6405j.m14278f(value, "value");
        EnumC1170n enumC1170nM2846w = value.m2846w();
        int i11 = enumC1170nM2846w == null ? -1 : AbstractC7290a.f30826a[enumC1170nM2846w.ordinal()];
        if (i11 == 1) {
            C0729d c0729d2 = this.f30828b;
            if (c0729d2 != null) {
                c0729d2.invoke(value);
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 == 3 && (c0729d = this.f30829c) != null) {
                c0729d.invoke(value);
                return;
            }
            return;
        }
        C0729d c0729d3 = this.f30827a;
        if (c0729d3 != null) {
            c0729d3.invoke(value);
        }
    }
}
