package p430rr;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import io.grpc.Metadata;
import java.util.concurrent.atomic.AtomicInteger;
import p316n5.C7480a;
import p403qr.AbstractC8630h;
import p403qr.C8610b;
import p403qr.C8668t1;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9042k extends AbstractC8981b1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9001e0 f37542a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f37543b = new AtomicInteger(-2147483647);

    /* JADX INFO: renamed from: c */
    public volatile C8668t1 f37544c;

    /* JADX INFO: renamed from: d */
    public C8668t1 f37545d;

    public C9042k(C9049l c9049l, InterfaceC9001e0 interfaceC9001e0, String str) {
        new C9035j(this);
        AbstractC12580pf.m22112i(interfaceC9001e0, "delegate");
        this.f37542a = interfaceC9001e0;
    }

    @Override // p430rr.AbstractC8981b1, p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: a */
    public final void mo18266a(C8668t1 c8668t1) {
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        synchronized (this) {
            try {
                if (this.f37543b.get() < 0) {
                    this.f37544c = c8668t1;
                    this.f37543b.addAndGet(EnumC1814f0.EDITION_MAX_VALUE);
                    if (this.f37543b.get() != 0) {
                        return;
                    }
                    super.mo18266a(c8668t1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.AbstractC8981b1, p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: b */
    public final void mo18267b(C8668t1 c8668t1) {
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        synchronized (this) {
            try {
                if (this.f37543b.get() < 0) {
                    this.f37544c = c8668t1;
                    this.f37543b.addAndGet(EnumC1814f0.EDITION_MAX_VALUE);
                } else if (this.f37545d != null) {
                    return;
                }
                if (this.f37543b.get() != 0) {
                    this.f37545d = c8668t1;
                } else {
                    super.mo18267b(c8668t1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC9143z
    /* JADX INFO: renamed from: c */
    public final InterfaceC9125w mo18375c(C7480a c7480a, Metadata metadata, C8610b c8610b, AbstractC8630h[] abstractC8630hArr) {
        c8610b.getClass();
        return this.f37543b.get() >= 0 ? new C9132x0(this.f37544c, EnumC9131x.PROCESSED, abstractC8630hArr) : this.f37542a.mo18375c(c7480a, metadata, c8610b, abstractC8630hArr);
    }

    @Override // p430rr.AbstractC8981b1
    /* JADX INFO: renamed from: f */
    public final InterfaceC9001e0 mo18269f() {
        return this.f37542a;
    }
}
