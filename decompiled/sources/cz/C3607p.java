package cz;

import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3607p extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3610s f19495e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3607p(String str, C3610s c3610s, int i11, EnumC3589c enumC3589c) {
        super(str, true);
        this.f19495e = c3610s;
        this.f19496f = i11;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        this.f19495e.f19506Q.getClass();
        synchronized (this.f19495e) {
            this.f19495e.f19526q2.remove(Integer.valueOf(this.f19496f));
        }
        return -1L;
    }
}
