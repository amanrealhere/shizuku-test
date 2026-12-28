package p153fq;

import io.grpc.ClientInterceptor;
import io.grpc.Metadata;
import java.util.BitSet;
import kotlin.jvm.internal.AbstractC6405j;
import p127eq.AbstractC4293e;
import p316n5.C7480a;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8676w0;
import p403qr.C8682y0;

/* JADX INFO: renamed from: fq.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4834c implements ClientInterceptor {

    /* JADX INFO: renamed from: a */
    public static final C8676w0 f23184a;

    /* JADX INFO: renamed from: b */
    public static final C8682y0 f23185b;

    static {
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        f23184a = new C8676w0("X-Request-Id", c8633i);
        f23185b = AbstractC4293e.f21553a;
    }

    @Override // io.grpc.ClientInterceptor
    /* JADX INFO: renamed from: a */
    public final AbstractC8618d mo12323a(C7480a method, C8610b callOptions, AbstractC8618d next) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(callOptions, "callOptions");
        AbstractC6405j.m14278f(next, "next");
        return new C4833b(method, next.mo15618w(method, callOptions));
    }
}
