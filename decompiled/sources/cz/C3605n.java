package cz;

import java.io.IOException;
import p227iz.C5906g;
import p598yy.AbstractC12899a;

/* JADX INFO: renamed from: cz.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3605n extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3610s f19487e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19488f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5906g f19489g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f19490h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3605n(String str, C3610s c3610s, int i11, C5906g c5906g, int i12, boolean z9) {
        super(str, true);
        this.f19487e = c3610s;
        this.f19488f = i11;
        this.f19489g = c5906g;
        this.f19490h = i12;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        try {
            C3594e0 c3594e0 = this.f19487e.f19506Q;
            C5906g c5906g = this.f19489g;
            int i11 = this.f19490h;
            c3594e0.getClass();
            c5906g.skip(i11);
            this.f19487e.f19524o2.m10819r(this.f19488f, EnumC3589c.CANCEL);
            synchronized (this.f19487e) {
                this.f19487e.f19526q2.remove(Integer.valueOf(this.f19488f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
