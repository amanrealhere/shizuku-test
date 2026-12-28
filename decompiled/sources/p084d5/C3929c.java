package p084d5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p005a4.RunnableC0089a;
import p015ak.RunnableC0272g;
import p088d9.C3971a;
import p112e5.C4193a;
import p143f9.C4669b;
import p143f9.C4671d;
import p143f9.C4682o;
import p172g9.InterfaceC5096b;
import p316n5.C7480a;
import p403qr.EnumC8623e1;
import p403qr.InterfaceC8620d1;

/* JADX INFO: renamed from: d5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3929c implements InterfaceC5096b {

    /* JADX INFO: renamed from: b */
    public Object f20520b;

    /* JADX INFO: renamed from: c */
    public Object f20521c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: f */
    public Object f20524f = new Object();

    /* JADX INFO: renamed from: d */
    public Object f20522d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    public Object f20523e = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    public boolean f20519a = true;

    public C3929c(Looper looper, C4193a c4193a) {
        this.f20520b = new C3932f(new Handler(looper, new C3928b(0, this)));
    }

    @Override // p172g9.InterfaceC5096b
    /* JADX INFO: renamed from: a */
    public void mo11359a(C3971a c3971a) {
        ((C4671d) this.f20524f).f22884m.post(new RunnableC0089a(11, this, c3971a, false));
    }

    /* JADX INFO: renamed from: b */
    public C7480a m11360b() {
        return new C7480a((EnumC8623e1) this.f20522d, (String) this.f20523e, (InterfaceC8620d1) this.f20520b, (InterfaceC8620d1) this.f20521c, this.f20524f, this.f20519a);
    }

    /* JADX INFO: renamed from: c */
    public void m11361c() {
        C3931e c3931e;
        m11364f();
        if (((ArrayDeque) this.f20523e).isEmpty()) {
            return;
        }
        if (!((C3932f) this.f20520b).f20529a.hasMessages(1)) {
            C3932f c3932f = (C3932f) this.f20520b;
            c3932f.getClass();
            ArrayList arrayList = C3932f.f20528b;
            synchronized (arrayList) {
                try {
                    c3931e = arrayList.isEmpty() ? new C3931e() : (C3931e) arrayList.remove(arrayList.size() - 1);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Message messageObtainMessage = c3932f.f20529a.obtainMessage(1);
            c3931e.getClass();
            Handler handler = c3932f.f20529a;
            messageObtainMessage.getClass();
            handler.sendMessageAtFrontOfQueue(messageObtainMessage);
            synchronized (arrayList) {
                try {
                    if (arrayList.size() < 50) {
                        arrayList.add(c3931e);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        boolean zIsEmpty = ((ArrayDeque) this.f20522d).isEmpty();
        ((ArrayDeque) this.f20522d).addAll((ArrayDeque) this.f20523e);
        ((ArrayDeque) this.f20523e).clear();
        if (zIsEmpty) {
            while (!((ArrayDeque) this.f20522d).isEmpty()) {
                ((Runnable) ((ArrayDeque) this.f20522d).peekFirst()).run();
                ((ArrayDeque) this.f20522d).removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m11362d(int i11, C4193a c4193a) {
        m11364f();
        ((ArrayDeque) this.f20523e).add(new RunnableC0272g(new CopyOnWriteArraySet((CopyOnWriteArraySet) this.f20521c), i11, c4193a));
    }

    /* JADX INFO: renamed from: e */
    public void m11363e() {
        m11364f();
        synchronized (this.f20524f) {
        }
        Iterator it = ((CopyOnWriteArraySet) this.f20521c).iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        ((CopyOnWriteArraySet) this.f20521c).clear();
    }

    /* JADX INFO: renamed from: f */
    public void m11364f() {
        if (this.f20519a) {
            AbstractC3927a.m11354e(Thread.currentThread() == ((C3932f) this.f20520b).f20529a.getLooper().getThread());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m11365g(C3971a c3971a) {
        C4682o c4682o = (C4682o) ((C4671d) this.f20524f).f22881j.get((C4669b) this.f20521c);
        if (c4682o != null) {
            c4682o.m12175o(c3971a);
        }
    }
}
