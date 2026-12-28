package p534wx;

import bv.InterfaceC1205a;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3903p0;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9209l;
import p600z.C12928a0;
import p600z.C12959z;
import p601z0.C12960a;

/* JADX INFO: renamed from: wx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C11560h implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44670a;

    /* JADX INFO: renamed from: b */
    public int f44671b;

    /* JADX INFO: renamed from: c */
    public Object f44672c;

    /* JADX INFO: renamed from: d */
    public final Object f44673d;

    public C11560h(Object obj, Map map) {
        this.f44670a = 4;
        this.f44672c = obj;
        this.f44673d = map;
    }

    /* JADX INFO: renamed from: a */
    public void m20805a() {
        Object objInvoke;
        C11561i c11561i = (C11561i) this.f44673d;
        if (this.f44671b == -2) {
            objInvoke = ((Function0) c11561i.f44675b).invoke();
        } else {
            Function1 function1 = (Function1) c11561i.f44676c;
            Object obj = this.f44672c;
            AbstractC6405j.m14275c(obj);
            objInvoke = function1.invoke(obj);
        }
        this.f44672c = objInvoke;
        this.f44671b = objInvoke == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: b */
    public void m20806b() {
        Iterator it = (Iterator) this.f44673d;
        if (it.hasNext()) {
            Object next = it.next();
            InterfaceC9209l it2 = (InterfaceC9209l) next;
            AbstractC6405j.m14278f(it2, "it");
            if (it2 instanceof InterfaceC9184b) {
                this.f44671b = 1;
                this.f44672c = next;
                return;
            }
        }
        this.f44671b = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f44670a) {
            case 0:
                if (this.f44671b < 0) {
                    m20805a();
                }
                return this.f44671b == 1;
            case 1:
                C11567o c11567o = (C11567o) this.f44673d;
                Iterator it = (Iterator) this.f44672c;
                while (this.f44671b < c11567o.f44683b && it.hasNext()) {
                    it.next();
                    this.f44671b++;
                }
                return this.f44671b < c11567o.f44684c && it.hasNext();
            case 2:
                if (this.f44671b == -1) {
                    m20806b();
                }
                return this.f44671b == 1;
            case 3:
                return ((C11563k) this.f44672c).hasNext();
            default:
                return this.f44671b < ((Map) this.f44673d).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f44670a) {
            case 0:
                if (this.f44671b < 0) {
                    m20805a();
                }
                if (this.f44671b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f44672c;
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f44671b = -1;
                return obj;
            case 1:
                C11567o c11567o = (C11567o) this.f44673d;
                Iterator it = (Iterator) this.f44672c;
                while (this.f44671b < c11567o.f44683b && it.hasNext()) {
                    it.next();
                    this.f44671b++;
                }
                int i11 = this.f44671b;
                if (i11 >= c11567o.f44684c) {
                    throw new NoSuchElementException();
                }
                this.f44671b = i11 + 1;
                return it.next();
            case 2:
                if (this.f44671b == -1) {
                    m20806b();
                }
                if (this.f44671b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f44672c;
                this.f44672c = null;
                this.f44671b = -1;
                return obj2;
            case 3:
                return ((C11563k) this.f44672c).next();
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f44672c;
                this.f44671b++;
                Object obj4 = ((Map) this.f44673d).get(obj3);
                if (obj4 != null) {
                    this.f44672c = ((C12960a) obj4).f47945b;
                    return obj3;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj3 + ") has changed after it was added to the persistent set.");
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f44670a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                int i11 = this.f44671b;
                if (i11 != -1) {
                    ((C12928a0) this.f44673d).f47839b.m22505k(i11);
                    this.f44671b = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C11560h(C11567o c11567o) {
        this.f44670a = 1;
        this.f44673d = c11567o;
        this.f44672c = c11567o.f44682a.iterator();
    }

    public C11560h(C3903p0 c3903p0) {
        this.f44670a = 2;
        this.f44673d = ((InterfaceC11562j) c3903p0.f20477b).iterator();
        this.f44671b = -1;
    }

    public C11560h(C11561i c11561i) {
        this.f44670a = 0;
        this.f44673d = c11561i;
        this.f44671b = -2;
    }

    public C11560h(C12928a0 c12928a0) {
        this.f44670a = 3;
        this.f44673d = c12928a0;
        this.f44671b = -1;
        this.f44672c = AbstractC11565m.m20820a(new C12959z(c12928a0, this, null));
    }
}
