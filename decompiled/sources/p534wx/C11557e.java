package p534wx;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wx.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C11557e implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44659a;

    /* JADX INFO: renamed from: b */
    public final Iterator f44660b;

    /* JADX INFO: renamed from: c */
    public int f44661c;

    /* JADX INFO: renamed from: d */
    public Object f44662d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC11562j f44663e;

    public C11557e(C11558f c11558f) {
        this.f44659a = 0;
        this.f44663e = c11558f;
        this.f44660b = c11558f.f44664a.iterator();
        this.f44661c = -1;
    }

    /* JADX INFO: renamed from: a */
    public void m20803a() {
        Object next;
        C11558f c11558f = (C11558f) this.f44663e;
        do {
            Iterator it = this.f44660b;
            if (!it.hasNext()) {
                this.f44661c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) c11558f.f44666c.invoke(next)).booleanValue() != c11558f.f44665b);
        this.f44662d = next;
        this.f44661c = 1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20804b() {
        Iterator it;
        Iterator it2 = (Iterator) this.f44662d;
        if (it2 != null && it2.hasNext()) {
            this.f44661c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f44660b;
            if (!it3.hasNext()) {
                this.f44661c = 2;
                this.f44662d = null;
                return false;
            }
            Object next = it3.next();
            C11559g c11559g = (C11559g) this.f44663e;
            it = (Iterator) c11559g.f44669c.invoke(c11559g.f44668b.invoke(next));
        } while (!it.hasNext());
        this.f44662d = it;
        this.f44661c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f44659a) {
            case 0:
                if (this.f44661c == -1) {
                    m20803a();
                }
                return this.f44661c == 1;
            default:
                int i11 = this.f44661c;
                if (i11 == 1) {
                    return true;
                }
                if (i11 == 2) {
                    return false;
                }
                return m20804b();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f44659a) {
            case 0:
                if (this.f44661c == -1) {
                    m20803a();
                }
                if (this.f44661c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f44662d;
                this.f44662d = null;
                this.f44661c = -1;
                return obj;
            default:
                int i11 = this.f44661c;
                if (i11 == 2) {
                    throw new NoSuchElementException();
                }
                if (i11 == 0 && !m20804b()) {
                    throw new NoSuchElementException();
                }
                this.f44661c = 0;
                Iterator it = (Iterator) this.f44662d;
                AbstractC6405j.m14275c(it);
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f44659a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C11557e(C11559g c11559g) {
        this.f44659a = 1;
        this.f44663e = c11559g;
        this.f44660b = c11559g.f44667a.iterator();
    }
}
