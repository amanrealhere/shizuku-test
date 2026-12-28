package md;

import java.util.ArrayDeque;
import java.util.Deque;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: md.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7259n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30735a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f30736b;

    public /* synthetic */ RunnableC7259n(int i11, Runnable runnable) {
        this.f30735a = i11;
        this.f30736b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30735a) {
            case 0:
                Deque deque = (Deque) C7254i.f30719b.get();
                AbstractC5116s.m12595e(deque);
                Runnable runnable = this.f30736b;
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                C7254i.f30719b.set(new ArrayDeque());
                this.f30736b.run();
                break;
        }
    }
}
