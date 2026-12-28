package p534wx;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;

/* JADX INFO: renamed from: wx.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C11563k implements Iterator, Continuation, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f44677a;

    /* JADX INFO: renamed from: b */
    public Object f44678b;

    /* JADX INFO: renamed from: c */
    public Iterator f44679c;

    /* JADX INFO: renamed from: d */
    public Continuation f44680d;

    /* JADX INFO: renamed from: b */
    public final RuntimeException m20807b() {
        int i11 = this.f44677a;
        if (i11 == 4) {
            return new NoSuchElementException();
        }
        if (i11 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f44677a);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC9174a m20808c(Object obj, AbstractC9533g abstractC9533g) {
        this.f44678b = obj;
        this.f44677a = 3;
        this.f44680d = abstractC9533g;
        return EnumC9174a.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return C8703g.f36530a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i11 = this.f44677a;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2 || i11 == 3) {
                        return true;
                    }
                    if (i11 == 4) {
                        return false;
                    }
                    throw m20807b();
                }
                Iterator it = this.f44679c;
                AbstractC6405j.m14275c(it);
                if (it.hasNext()) {
                    this.f44677a = 2;
                    return true;
                }
                this.f44679c = null;
            }
            this.f44677a = 5;
            Continuation continuation = this.f44680d;
            AbstractC6405j.m14275c(continuation);
            this.f44680d = null;
            continuation.resumeWith(Unit.f28134a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f44677a;
        if (i11 == 0 || i11 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i11 == 2) {
            this.f44677a = 1;
            Iterator it = this.f44679c;
            AbstractC6405j.m14275c(it);
            return it.next();
        }
        if (i11 != 3) {
            throw m20807b();
        }
        this.f44677a = 0;
        Object obj = this.f44678b;
        this.f44678b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        AbstractC11267qe.m20542b(obj);
        this.f44677a = 4;
    }
}
