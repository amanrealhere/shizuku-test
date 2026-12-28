package p228j;

import p083d4.AbstractC3913u0;

/* JADX INFO: renamed from: j.w */
/* JADX INFO: loaded from: classes.dex */
public final class C5966w extends AbstractC3913u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26793a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26794b;

    public /* synthetic */ C5966w(int i11, Object obj) {
        this.f26793a = i11;
        this.f26794b = obj;
    }

    @Override // p083d4.InterfaceC3911t0
    public final void onAnimationEnd() {
        switch (this.f26793a) {
            case 0:
                LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = ((RunnableC5965v) this.f26794b).f26792b;
                layoutInflaterFactory2C5937f0.f26657l2.setAlpha(1.0f);
                layoutInflaterFactory2C5937f0.f26660o2.m11333d(null);
                layoutInflaterFactory2C5937f0.f26660o2 = null;
                break;
            default:
                LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f1 = (LayoutInflaterFactory2C5937f0) this.f26794b;
                layoutInflaterFactory2C5937f1.f26657l2.setAlpha(1.0f);
                layoutInflaterFactory2C5937f1.f26660o2.m11333d(null);
                layoutInflaterFactory2C5937f1.f26660o2 = null;
                break;
        }
    }
}
