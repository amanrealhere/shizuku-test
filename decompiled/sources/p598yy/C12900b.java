package p598yy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC6405j;
import p535wy.AbstractC11571b;
import p578y9.AbstractC12579pe;

/* JADX INFO: renamed from: yy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12900b {

    /* JADX INFO: renamed from: a */
    public final C12901c f47669a;

    /* JADX INFO: renamed from: b */
    public final String f47670b;

    /* JADX INFO: renamed from: c */
    public boolean f47671c;

    /* JADX INFO: renamed from: d */
    public AbstractC12899a f47672d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f47673e;

    /* JADX INFO: renamed from: f */
    public boolean f47674f;

    public C12900b(C12901c c12901c, String name) {
        AbstractC6405j.m14278f(name, "name");
        this.f47669a = c12901c;
        this.f47670b = name;
        this.f47673e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m22384a() {
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (this.f47669a) {
            if (m22385b()) {
                this.f47669a.m22392d(this);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22385b() {
        AbstractC12899a abstractC12899a = this.f47672d;
        if (abstractC12899a != null && abstractC12899a.f47666b) {
            this.f47674f = true;
        }
        ArrayList arrayList = this.f47673e;
        boolean z9 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((AbstractC12899a) arrayList.get(size)).f47666b) {
                AbstractC12899a abstractC12899a2 = (AbstractC12899a) arrayList.get(size);
                if (C12901c.f47676i.isLoggable(Level.FINE)) {
                    AbstractC12579pe.m22102a(abstractC12899a2, this, "canceled");
                }
                arrayList.remove(size);
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: c */
    public final void m22386c(AbstractC12899a task, long j11) {
        AbstractC6405j.m14278f(task, "task");
        synchronized (this.f47669a) {
            if (!this.f47671c) {
                if (m22387d(task, j11, false)) {
                    this.f47669a.m22392d(this);
                }
            } else if (task.f47666b) {
                if (C12901c.f47676i.isLoggable(Level.FINE)) {
                    AbstractC12579pe.m22102a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C12901c.f47676i.isLoggable(Level.FINE)) {
                    AbstractC12579pe.m22102a(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078 A[LOOP:0: B:23:0x0064->B:28:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c A[EDGE_INSN: B:40:0x007c->B:30:0x007c BREAK  A[LOOP:0: B:23:0x0064->B:28:0x0078], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final boolean m22387d(AbstractC12899a task, long j11, boolean z9) {
        Iterator it;
        int size;
        String strConcat;
        AbstractC6405j.m14278f(task, "task");
        C12900b c12900b = task.f47667c;
        if (c12900b != this) {
            if (c12900b != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f47667c = this;
        }
        long jNanoTime = System.nanoTime();
        long j12 = jNanoTime + j11;
        ArrayList arrayList = this.f47673e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f47668d = j12;
            if (C12901c.f47676i.isLoggable(Level.FINE)) {
                if (z9) {
                    strConcat = "run again after ".concat(AbstractC12579pe.m22103b(j12 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(AbstractC12579pe.m22103b(j12 - jNanoTime));
                }
                AbstractC12579pe.m22102a(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((AbstractC12899a) it.next()).f47668d - jNanoTime > j11) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (task.f47668d > j12) {
            arrayList.remove(iIndexOf);
            task.f47668d = j12;
            if (C12901c.f47676i.isLoggable(Level.FINE)) {
                if (z9) {
                    strConcat = "run again after ".concat(AbstractC12579pe.m22103b(j12 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(AbstractC12579pe.m22103b(j12 - jNanoTime));
                }
                AbstractC12579pe.m22102a(task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((AbstractC12899a) it.next()).f47668d - jNanoTime > j11) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (C12901c.f47676i.isLoggable(Level.FINE)) {
            AbstractC12579pe.m22102a(task, this, "already scheduled");
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m22388e() {
        byte[] bArr = AbstractC11571b.f44690a;
        synchronized (this.f47669a) {
            this.f47671c = true;
            if (m22385b()) {
                this.f47669a.m22392d(this);
            }
        }
    }

    public final String toString() {
        return this.f47670b;
    }
}
