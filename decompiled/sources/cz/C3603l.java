package cz;

import java.io.IOException;
import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C3603l extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3610s f19481e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19482f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f19483g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3603l(String str, C3610s c3610s, int i11, int i12) {
        super(str, true);
        this.f19481e = c3610s;
        this.f19482f = i11;
        this.f19483g = i12;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        C3610s c3610s = this.f19481e;
        try {
            c3610s.f19524o2.m10818l(this.f19482f, this.f19483g, true);
            return -1L;
        } catch (IOException e2) {
            c3610s.m10843d(e2);
            return -1L;
        }
    }
}
