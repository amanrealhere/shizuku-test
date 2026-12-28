package p430rr;

import dz.AbstractC4080c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import p403qr.C8626f1;
import p403qr.C8664s0;
import p403qr.InterfaceC8629g1;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.o5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9076o5 {

    /* JADX INFO: renamed from: b */
    public static final C8664s0 f37646b;

    /* JADX INFO: renamed from: c */
    public static final C8664s0 f37647c;

    /* JADX INFO: renamed from: d */
    public static final C8664s0 f37648d;

    /* JADX INFO: renamed from: e */
    public static final C8664s0 f37649e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8629g1 f37650a;

    static {
        C8664s0 c8664s0;
        C8626f1 c8626f1M17725o = C8626f1.m17725o();
        f37646b = c8626f1M17725o.m17733r("grpc.subchannel.disconnections", "EXPERIMENTAL. Number of times the selected subchannel becomes disconnected", "{disconnection}", AbstractC4080c.m11523a("grpc.target"), AbstractC4080c.m11523a("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"));
        f37647c = c8626f1M17725o.m17733r("grpc.subchannel.connection_attempts_succeeded", "EXPERIMENTAL. Number of successful connection attempts", "{attempt}", AbstractC4080c.m11523a("grpc.target"), AbstractC4080c.m11523a("grpc.lb.backend_service", "grpc.lb.locality"));
        f37648d = c8626f1M17725o.m17733r("grpc.subchannel.connection_attempts_failed", "EXPERIMENTAL. Number of failed connection attempts", "{attempt}", AbstractC4080c.m11523a("grpc.target"), AbstractC4080c.m11523a("grpc.lb.backend_service", "grpc.lb.locality"));
        ArrayList arrayListM11523a = AbstractC4080c.m11523a("grpc.target");
        ArrayList arrayListM11523a2 = AbstractC4080c.m11523a("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality");
        AbstractC12580pf.m22108e(!AbstractC12562of.m22086a("grpc.subchannel.open_connections"), "missing metric name");
        synchronized (c8626f1M17725o.f36354b) {
            if (((HashSet) c8626f1M17725o.f36355c).contains("grpc.subchannel.open_connections")) {
                throw new IllegalStateException("Metric with name grpc.subchannel.open_connections already exists");
            }
            int i11 = c8626f1M17725o.f36353a;
            int i12 = i11 + 1;
            C8664s0[] c8664s0Arr = (C8664s0[]) c8626f1M17725o.f36356d;
            if (i12 == c8664s0Arr.length) {
                c8626f1M17725o.f36356d = (C8664s0[]) Arrays.copyOf(c8664s0Arr, c8664s0Arr.length + 5);
            }
            c8664s0 = new C8664s0(i11, "grpc.subchannel.open_connections", arrayListM11523a, arrayListM11523a2);
            ((C8664s0[]) c8626f1M17725o.f36356d)[i11] = c8664s0;
            ((HashSet) c8626f1M17725o.f36355c).add("grpc.subchannel.open_connections");
            c8626f1M17725o.f36353a++;
        }
        f37649e = c8664s0;
    }

    public C9076o5(InterfaceC8629g1 interfaceC8629g1) {
        this.f37650a = interfaceC8629g1;
    }
}
