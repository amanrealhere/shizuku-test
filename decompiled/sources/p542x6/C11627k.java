package p542x6;

import android.app.Activity;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractActivityC0464l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import mu.C7339v;
import p012ab.C0204p;
import p081d2.ViewOnAttachStateChangeListenerC3765k2;
import p316n5.ExecutorC7483d;
import p471u6.C10044i;
import p497v6.InterfaceC10686a;
import r50.C8886s;

/* JADX INFO: renamed from: x6.k */
/* JADX INFO: loaded from: classes.dex */
public final class C11627k implements InterfaceC10686a {

    /* JADX INFO: renamed from: c */
    public static volatile C11627k f45010c;

    /* JADX INFO: renamed from: d */
    public static final ReentrantLock f45011d = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public final InterfaceC11617a f45012a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f45013b = new CopyOnWriteArrayList();

    public C11627k(C11625i c11625i) {
        this.f45012a = c11625i;
        if (c11625i != null) {
            c11625i.m20930d(new C8886s(this));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: a */
    public final void mo20020a(AbstractActivityC0464l0 abstractActivityC0464l0, ExecutorC7483d executorC7483d, C0204p c0204p) {
        Object next;
        WindowManager.LayoutParams attributes;
        C7339v c7339v = C7339v.f30921a;
        ReentrantLock reentrantLock = f45011d;
        reentrantLock.lock();
        try {
            InterfaceC11617a interfaceC11617a = this.f45012a;
            if (interfaceC11617a == null) {
                c0204p.accept(new C10044i(c7339v));
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f45013b;
            boolean z9 = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (((C11626j) it.next()).f45007a.equals(abstractActivityC0464l0)) {
                        z9 = true;
                        break;
                    }
                }
            }
            C11626j c11626j = new C11626j(abstractActivityC0464l0, executorC7483d, c0204p);
            copyOnWriteArrayList.add(c11626j);
            iBinder = null;
            IBinder iBinder = null;
            if (z9) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!abstractActivityC0464l0.equals(((C11626j) next).f45007a));
                C11626j c11626j2 = (C11626j) next;
                C10044i c10044i = c11626j2 != null ? c11626j2.f45009c : null;
                if (c10044i != null) {
                    c11626j.f45009c = c10044i;
                    c11626j.f45008b.accept(c10044i);
                }
            } else {
                C11625i c11625i = (C11625i) interfaceC11617a;
                Window window = abstractActivityC0464l0.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    c11625i.m20929c(iBinder, abstractActivityC0464l0);
                } else {
                    abstractActivityC0464l0.getWindow().getDecorView().addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3765k2(c11625i, abstractActivityC0464l0));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p497v6.InterfaceC10686a
    /* JADX INFO: renamed from: b */
    public final void mo20021b(C0204p c0204p) {
        synchronized (f45011d) {
            try {
                if (this.f45012a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (C11626j c11626j : this.f45013b) {
                    if (c11626j.f45008b == c0204p) {
                        arrayList.add(c11626j);
                    }
                }
                this.f45013b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((C11626j) it.next()).f45007a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f45013b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((C11626j) it2.next()).f45007a.equals(activity)) {
                                }
                            }
                        }
                    }
                    InterfaceC11617a interfaceC11617a = this.f45012a;
                    if (interfaceC11617a != null) {
                        ((C11625i) interfaceC11617a).m20928b(activity);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
