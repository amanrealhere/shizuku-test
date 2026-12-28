package androidx.recyclerview.widget;

import java.util.concurrent.Executors;
import p271kx.C6455o;
import p367p5.AbstractC8125b;
import p367p5.C8161t;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0616t extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a */
    public final C0586c f3072a;

    public AbstractC0616t(AbstractC8125b abstractC8125b) {
        C8161t c8161t = new C8161t(this);
        C0584b c0584b = new C0584b(this);
        synchronized (AbstractC8125b.f34376a) {
            try {
                if (AbstractC8125b.f34377b == null) {
                    AbstractC8125b.f34377b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C0586c c0586c = new C0586c(c0584b, new C6455o(23, AbstractC8125b.f34377b, abstractC8125b));
        this.f3072a = c0586c;
        c0586c.f2919d.add(c8161t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f3072a.f2921f.size();
    }
}
