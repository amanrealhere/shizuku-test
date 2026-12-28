package p520w6;

import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0204p;
import p044c4.InterfaceC1530a;
import p471u6.C10044i;

/* JADX INFO: renamed from: w6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10938f implements InterfaceC1530a, Consumer {

    /* JADX INFO: renamed from: a */
    public final AbstractActivityC0464l0 f43572a;

    /* JADX INFO: renamed from: c */
    public C10044i f43574c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f43573b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f43575d = new LinkedHashSet();

    public C10938f(AbstractActivityC0464l0 abstractActivityC0464l0) {
        this.f43572a = abstractActivityC0464l0;
    }

    @Override // p044c4.InterfaceC1530a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo value) {
        AbstractC6405j.m14278f(value, "value");
        ReentrantLock reentrantLock = this.f43573b;
        reentrantLock.lock();
        try {
            this.f43574c = AbstractC10937e.m20313b(this.f43572a, value);
            Iterator it = this.f43575d.iterator();
            while (it.hasNext()) {
                ((InterfaceC1530a) it.next()).accept(this.f43574c);
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m20316b(C0204p c0204p) {
        ReentrantLock reentrantLock = this.f43573b;
        reentrantLock.lock();
        try {
            C10044i c10044i = this.f43574c;
            if (c10044i != null) {
                c0204p.accept(c10044i);
            }
            this.f43575d.add(c0204p);
        } finally {
            reentrantLock.unlock();
        }
    }
}
