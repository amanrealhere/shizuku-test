package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.RunnableC0089a;
import p008a7.RunnableC0129f;

/* JADX INFO: renamed from: androidx.room.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0625a1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3126a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f3127b;

    /* JADX INFO: renamed from: c */
    public final Executor f3128c;

    /* JADX INFO: renamed from: d */
    public Runnable f3129d;

    /* JADX INFO: renamed from: e */
    public final Object f3130e;

    public ExecutorC0625a1(Executor executor, int i11) {
        this.f3126a = i11;
        switch (i11) {
            case 1:
                this.f3128c = executor;
                this.f3127b = new ArrayDeque();
                this.f3130e = new Object();
                break;
            default:
                AbstractC6405j.m14278f(executor, "executor");
                this.f3128c = executor;
                this.f3127b = new ArrayDeque();
                this.f3130e = new Object();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2048a() {
        switch (this.f3126a) {
            case 0:
                synchronized (this.f3130e) {
                    Object objPoll = this.f3127b.poll();
                    Runnable runnable = (Runnable) objPoll;
                    this.f3129d = runnable;
                    if (objPoll != null) {
                        this.f3128c.execute(runnable);
                    }
                    break;
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.f3127b.poll();
                this.f3129d = runnable2;
                if (runnable2 != null) {
                    this.f3128c.execute(runnable2);
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable command) {
        switch (this.f3126a) {
            case 0:
                AbstractC6405j.m14278f(command, "command");
                synchronized (this.f3130e) {
                    this.f3127b.offer(new RunnableC0129f(4, command, this));
                    if (this.f3129d == null) {
                        m2048a();
                    }
                    break;
                }
                return;
            default:
                synchronized (this.f3130e) {
                    try {
                        this.f3127b.add(new RunnableC0089a(16, this, command));
                        if (this.f3129d == null) {
                            m2048a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
