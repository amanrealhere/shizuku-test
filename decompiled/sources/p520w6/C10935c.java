package p520w6;

import android.content.Context;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6416u;
import p012ab.C0204p;
import p316n5.ExecutorC7483d;
import p455t6.C9751d;
import p455t6.C9752e;
import p497v6.InterfaceC10686a;

/* JADX INFO: renamed from: w6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10935c implements InterfaceC10686a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f43562a;

    /* JADX INFO: renamed from: b */
    public final C9752e f43563b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f43564c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f43565d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f43566e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f43567f = new LinkedHashMap();

    public C10935c(WindowLayoutComponent windowLayoutComponent, C9752e c9752e) {
        this.f43562a = windowLayoutComponent;
        this.f43563b = c9752e;
    }

    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: a */
    public final void mo20020a(AbstractActivityC0464l0 abstractActivityC0464l0, ExecutorC7483d executorC7483d, C0204p c0204p) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.f43565d;
        ReentrantLock reentrantLock = this.f43564c;
        reentrantLock.lock();
        try {
            C10938f c10938f = (C10938f) linkedHashMap.get(abstractActivityC0464l0);
            LinkedHashMap linkedHashMap2 = this.f43566e;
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
                this.f43567f.put(c10938f2, this.f43563b.m19000a(this.f43562a, AbstractC6416u.f28156a.mo14287b(WindowLayoutInfo.class), abstractActivityC0464l0, new C10934b(1, 0, C10938f.class, c10938f2, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V")));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: b */
    public final void mo20021b(C0204p c0204p) {
        LinkedHashMap linkedHashMap = this.f43565d;
        LinkedHashMap linkedHashMap2 = this.f43566e;
        ReentrantLock reentrantLock = this.f43564c;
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
                    C9751d c9751d = (C9751d) this.f43567f.remove(c10938f);
                    if (c9751d != null) {
                        c9751d.f40112a.invoke(c9751d.f40113b, c9751d.f40114c);
                    }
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
