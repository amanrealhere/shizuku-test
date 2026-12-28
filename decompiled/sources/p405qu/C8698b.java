package p405qu;

import java.io.Serializable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0934w;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8698b implements CoroutineContext, Serializable {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f36527a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8701e f36528b;

    public C8698b(CoroutineContext left, InterfaceC8701e element) {
        AbstractC6405j.m14278f(left, "left");
        AbstractC6405j.m14278f(element, "element");
        this.f36527a = left;
        this.f36528b = element;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        InterfaceC8701e interfaceC8701e = this.f36528b;
        InterfaceC8701e interfaceC8701eMo2090U = interfaceC8701e.mo2090U(key);
        CoroutineContext coroutineContext = this.f36527a;
        if (interfaceC8701eMo2090U != null) {
            return coroutineContext;
        }
        CoroutineContext coroutineContextMo2088F = coroutineContext.mo2088F(key);
        if (coroutineContextMo2088F == coroutineContext) {
            return this;
        }
        return coroutineContextMo2088F == C8703g.f36530a ? interfaceC8701e : new C8698b(coroutineContextMo2088F, interfaceC8701e);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(this.f36527a.mo2089P(obj, function2), this.f36528b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        while (true) {
            InterfaceC8701e interfaceC8701eMo2090U = this.f36528b.mo2090U(key);
            if (interfaceC8701eMo2090U != null) {
                return interfaceC8701eMo2090U;
            }
            CoroutineContext coroutineContext = this.f36527a;
            if (!(coroutineContext instanceof C8698b)) {
                return coroutineContext.mo2090U(key);
            }
            this = (C8698b) coroutineContext;
        }
    }

    public final boolean equals(Object obj) {
        boolean zM14274b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8698b) {
            C8698b c8698b = (C8698b) obj;
            int i11 = 2;
            C8698b c8698b2 = c8698b;
            int i12 = 2;
            while (true) {
                CoroutineContext coroutineContext = c8698b2.f36527a;
                c8698b2 = coroutineContext instanceof C8698b ? (C8698b) coroutineContext : null;
                if (c8698b2 == null) {
                    break;
                }
                i12++;
            }
            C8698b c8698b3 = this;
            while (true) {
                CoroutineContext coroutineContext2 = c8698b3.f36527a;
                c8698b3 = coroutineContext2 instanceof C8698b ? (C8698b) coroutineContext2 : null;
                if (c8698b3 == null) {
                    break;
                }
                i11++;
            }
            if (i12 == i11) {
                while (true) {
                    InterfaceC8701e interfaceC8701e = this.f36528b;
                    if (!AbstractC6405j.m14274b(c8698b.mo2090U(interfaceC8701e.getKey()), interfaceC8701e)) {
                        zM14274b = false;
                        break;
                    }
                    CoroutineContext coroutineContext3 = this.f36527a;
                    if (!(coroutineContext3 instanceof C8698b)) {
                        AbstractC6405j.m14276d(coroutineContext3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        InterfaceC8701e interfaceC8701e2 = (InterfaceC8701e) coroutineContext3;
                        zM14274b = AbstractC6405j.m14274b(c8698b.mo2090U(interfaceC8701e2.getKey()), interfaceC8701e2);
                        break;
                    }
                    this = (C8698b) coroutineContext3;
                }
                if (zM14274b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36528b.hashCode() + this.f36527a.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext context) {
        AbstractC6405j.m14278f(context, "context");
        return context == C8703g.f36530a ? this : (CoroutineContext) context.mo2089P(this, new C0934w(26));
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("["), (String) mo2089P("", new C0934w(25)), ']');
    }
}
