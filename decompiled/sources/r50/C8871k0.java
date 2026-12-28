package r50;

import p227iz.C5909j;
import p227iz.InterfaceC5907h;
import p513vy.AbstractC10860e0;
import p513vy.C10884w;

/* JADX INFO: renamed from: r50.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8871k0 extends AbstractC10860e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36962a = 0;

    /* JADX INFO: renamed from: b */
    public final C10884w f36963b;

    /* JADX INFO: renamed from: c */
    public final Object f36964c;

    public C8871k0(C10884w c10884w, C5909j c5909j) {
        this.f36963b = c10884w;
        this.f36964c = c5909j;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: a */
    public final long mo18140a() {
        switch (this.f36962a) {
            case 0:
                return ((AbstractC10860e0) this.f36964c).mo18140a();
            default:
                return ((C5909j) this.f36964c).mo13546c();
        }
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: d */
    public final C10884w mo13987d() {
        switch (this.f36962a) {
            case 0:
                break;
        }
        return this.f36963b;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: e */
    public final void mo13988e(InterfaceC5907h interfaceC5907h) {
        switch (this.f36962a) {
            case 0:
                ((AbstractC10860e0) this.f36964c).mo13988e(interfaceC5907h);
                break;
            default:
                interfaceC5907h.mo13504A((C5909j) this.f36964c);
                break;
        }
    }

    public C8871k0(AbstractC10860e0 abstractC10860e0, C10884w c10884w) {
        this.f36964c = abstractC10860e0;
        this.f36963b = c10884w;
    }
}
