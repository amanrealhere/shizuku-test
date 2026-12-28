package r50;

import p227iz.InterfaceC5908i;
import p513vy.AbstractC10866h0;
import p513vy.C10884w;

/* JADX INFO: renamed from: r50.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C8891w extends AbstractC10866h0 {

    /* JADX INFO: renamed from: b */
    public final C10884w f37046b;

    /* JADX INFO: renamed from: c */
    public final long f37047c;

    public C8891w(C10884w c10884w, long j11) {
        this.f37046b = c10884w;
        this.f37047c = j11;
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: d */
    public final long mo2498d() {
        return this.f37047c;
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: e */
    public final C10884w mo2499e() {
        return this.f37046b;
    }

    @Override // p513vy.AbstractC10866h0
    /* JADX INFO: renamed from: h */
    public final InterfaceC5908i mo2500h() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
