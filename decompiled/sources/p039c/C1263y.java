package p039c;

import kotlin.jvm.internal.AbstractC6405j;
import mu.C7328k;

/* JADX INFO: renamed from: c.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1263y implements InterfaceC1237b {

    /* JADX INFO: renamed from: a */
    public final AbstractC1258t f5245a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1264z f5246b;

    public C1263y(C1264z c1264z, AbstractC1258t onBackPressedCallback) {
        AbstractC6405j.m14278f(onBackPressedCallback, "onBackPressedCallback");
        this.f5246b = c1264z;
        this.f5245a = onBackPressedCallback;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.h] */
    @Override // p039c.InterfaceC1237b
    public final void cancel() {
        C1264z c1264z = this.f5246b;
        C7328k c7328k = c1264z.f5248b;
        AbstractC1258t abstractC1258t = this.f5245a;
        c7328k.remove(abstractC1258t);
        if (AbstractC6405j.m14274b(c1264z.f5249c, abstractC1258t)) {
            abstractC1258t.mo1446a();
            c1264z.f5249c = null;
        }
        abstractC1258t.f5231b.remove(this);
        ?? r5 = abstractC1258t.f5232c;
        if (r5 != 0) {
            r5.invoke();
        }
        abstractC1258t.f5232c = null;
    }
}
