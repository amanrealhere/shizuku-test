package p605z5;

import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p367p5.C8164u0;

/* JADX INFO: renamed from: z5.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13003f extends C8164u0 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C13004g f48081h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13003f(C13004g c13004g) {
        super(25);
        this.f48081h = c13004g;
    }

    @Override // p367p5.C8164u0
    /* JADX INFO: renamed from: c */
    public final Object mo17285c(Object obj) {
        String key = (String) obj;
        AbstractC6405j.m14278f(key, "key");
        return this.f48081h.f48082a.mo2099d0(key);
    }

    @Override // p367p5.C8164u0
    /* JADX INFO: renamed from: d */
    public final void mo17286d(boolean z9, Object obj, Object obj2, Object obj3) throws Exception {
        Object key = (String) obj;
        InterfaceC4197a oldValue = (InterfaceC4197a) obj2;
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(oldValue, "oldValue");
        oldValue.close();
        super.mo17286d(z9, key, oldValue, (InterfaceC4197a) obj3);
    }
}
