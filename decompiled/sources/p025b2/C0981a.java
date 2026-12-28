package p025b2;

import p474u9.AbstractC10198n;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: b2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0981a extends AbstractC10198n {

    /* JADX INFO: renamed from: a */
    public InterfaceC0986f f4115a;

    @Override // p474u9.AbstractC10198n
    /* JADX INFO: renamed from: a */
    public final boolean mo2532a(C0988h c0988h) {
        return c0988h == this.f4115a.getKey();
    }

    @Override // p474u9.AbstractC10198n
    /* JADX INFO: renamed from: b */
    public final Object mo2533b(C0988h c0988h) {
        if (c0988h == this.f4115a.getKey()) {
            return this.f4115a.getValue();
        }
        AbstractC12687ve.m22203b("Check failed.");
        throw null;
    }
}
