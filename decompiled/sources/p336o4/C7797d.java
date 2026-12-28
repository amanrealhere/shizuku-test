package p336o4;

import aq.C0726b0;
import java.util.ArrayList;
import p005a4.RunnableC0090b;
import p143f9.C4675h;
import p306m8.C7238b;
import p545x9.AbstractC11797m;

/* JADX INFO: renamed from: o4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7797d extends AbstractC11797m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4675h f32591a;

    public C7797d(C4675h c4675h) {
        this.f32591a = c4675h;
    }

    @Override // p545x9.AbstractC11797m
    /* JADX INFO: renamed from: a */
    public final void mo16528a(Throwable th2) {
        ((C7801h) this.f32591a.f22888a).m16537e(th2);
    }

    @Override // p545x9.AbstractC11797m
    /* JADX INFO: renamed from: b */
    public final void mo16529b(C0726b0 c0726b0) {
        C4675h c4675h = this.f32591a;
        c4675h.f22890c = c0726b0;
        C0726b0 c0726b1 = (C0726b0) c4675h.f22890c;
        C7801h c7801h = (C7801h) c4675h.f22888a;
        c4675h.f22889b = new C7238b(c0726b1, c7801h.f32600g, c7801h.f32602i, AbstractC7805l.m16540a());
        C7801h c7801h2 = (C7801h) c4675h.f22888a;
        c7801h2.getClass();
        ArrayList arrayList = new ArrayList();
        c7801h2.f32594a.writeLock().lock();
        try {
            c7801h2.f32596c = 1;
            arrayList.addAll(c7801h2.f32595b);
            c7801h2.f32595b.clear();
            c7801h2.f32594a.writeLock().unlock();
            c7801h2.f32597d.post(new RunnableC0090b(arrayList, c7801h2.f32596c, (Throwable) null));
        } catch (Throwable th2) {
            c7801h2.f32594a.writeLock().unlock();
            throw th2;
        }
    }
}
