package p520w6;

import android.content.Context;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import p012ab.C0204p;
import p316n5.ExecutorC7483d;
import p497v6.InterfaceC10686a;

/* JADX INFO: renamed from: w6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10936d implements InterfaceC10686a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f43568a;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f43569b = new ReentrantLock();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f43570c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f43571d = new LinkedHashMap();

    public C10936d(WindowLayoutComponent windowLayoutComponent) {
        this.f43568a = windowLayoutComponent;
    }

    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: a */
    public final void mo20020a(AbstractActivityC0464l0 abstractActivityC0464l0, ExecutorC7483d executorC7483d, C0204p c0204p) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.f43570c;
        ReentrantLock reentrantLock = this.f43569b;
        reentrantLock.lock();
        try {
            C10938f c10938f = (C10938f) linkedHashMap.get(abstractActivityC0464l0);
            LinkedHashMap linkedHashMap2 = this.f43571d;
            if (c10938f != null) {
                c10938f.m20316b(c0204p);
                linkedHashMap2.put(c0204p, abstractActivityC0464l0);
                unit = Unit.f28134a;
            } else {
                unit = null;
            }
            if (unit == null) {
                C10938f c10938f2 = new C10938f(abstractActivityC0464l0);
                linkedHashMap.put(abstractActivityC0464l0, c10938f2);
                linkedHashMap2.put(c0204p, abstractActivityC0464l0);
                c10938f2.m20316b(c0204p);
                this.f43568a.addWindowLayoutInfoListener(abstractActivityC0464l0, c10938f2);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: b */
    public final void mo20021b(C0204p c0204p) {
        LinkedHashMap linkedHashMap = this.f43570c;
        LinkedHashMap linkedHashMap2 = this.f43571d;
        ReentrantLock reentrantLock = this.f43569b;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(c0204p);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            C10938f c10938f = (C10938f) linkedHashMap.get(context);
            if (c10938f == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = c10938f.f43575d;
            ReentrantLock reentrantLock2 = c10938f.f43573b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(c0204p);
                reentrantLock2.unlock();
                linkedHashMap2.remove(c0204p);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    this.f43568a.removeWindowLayoutInfoListener(c10938f);
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }
}
