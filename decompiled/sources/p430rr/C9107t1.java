package p430rr;

import aq.C0726b0;
import io.grpc.Metadata;
import p316n5.C7480a;
import p403qr.AbstractC8630h;
import p403qr.C8610b;

/* JADX INFO: renamed from: rr.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9107t1 extends AbstractC8981b1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9001e0 f37729a;

    /* JADX INFO: renamed from: b */
    public final C0726b0 f37730b;

    public C9107t1(InterfaceC9001e0 interfaceC9001e0, C0726b0 c0726b0) {
        this.f37729a = interfaceC9001e0;
        this.f37730b = c0726b0;
    }

    @Override // p430rr.InterfaceC9143z
    /* JADX INFO: renamed from: c */
    public final InterfaceC9125w mo18375c(C7480a c7480a, Metadata metadata, C8610b c8610b, AbstractC8630h[] abstractC8630hArr) {
        return new C9100s1(this, this.f37729a.mo18375c(c7480a, metadata, c8610b, abstractC8630hArr));
    }

    @Override // p430rr.AbstractC8981b1
    /* JADX INFO: renamed from: f */
    public final InterfaceC9001e0 mo18269f() {
        return this.f37729a;
    }
}
