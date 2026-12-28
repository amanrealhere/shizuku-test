package cz;

import java.io.IOException;
import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C3609r extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3610s f19499e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19500f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f19501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3609r(String str, C3610s c3610s, int i11, long j11) {
        super(str, true);
        this.f19499e = c3610s;
        this.f19500f = i11;
        this.f19501g = j11;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        C3610s c3610s = this.f19499e;
        try {
            c3610s.f19524o2.m10820s(this.f19500f, this.f19501g);
            return -1L;
        } catch (IOException e2) {
            c3610s.m10843d(e2);
            return -1L;
        }
    }
}
