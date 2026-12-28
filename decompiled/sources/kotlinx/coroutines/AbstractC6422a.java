package kotlinx.coroutines;

import ag.C0255a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0937x;
import p203hy.AbstractC5516a;
import p203hy.C5522g;
import p405qu.AbstractC8697a;
import p405qu.C8699c;
import p405qu.C8703g;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;

/* JADX INFO: renamed from: kotlinx.coroutines.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6422a extends AbstractC8697a implements InterfaceC8700d {

    /* JADX INFO: renamed from: b */
    public static final C0937x f28160b = new C0937x(C8699c.f36529a, new C0255a(9));

    public AbstractC6422a() {
        super(C8699c.f36529a);
    }

    /* JADX INFO: renamed from: D */
    public abstract void mo2478D(CoroutineContext coroutineContext, Runnable runnable);

    @Override // p405qu.AbstractC8697a, kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f key) {
        AbstractC6405j.m14278f(key, "key");
        if (key instanceof C0937x) {
            C0937x c0937x = (C0937x) key;
            InterfaceC8702f interfaceC8702f = this.f36526a;
            if ((interfaceC8702f != c0937x && c0937x.f3996b != interfaceC8702f) || ((InterfaceC8701e) c0937x.f3995a.invoke(this)) == null) {
                return this;
            }
        } else if (C8699c.f36529a != key) {
            return this;
        }
        return C8703g.f36530a;
    }

    @Override // p405qu.AbstractC8697a, kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f key) {
        InterfaceC8701e interfaceC8701e;
        AbstractC6405j.m14278f(key, "key");
        if (key instanceof C0937x) {
            C0937x c0937x = (C0937x) key;
            InterfaceC8702f interfaceC8702f = this.f36526a;
            if ((interfaceC8702f == c0937x || c0937x.f3996b == interfaceC8702f) && (interfaceC8701e = (InterfaceC8701e) c0937x.f3995a.invoke(this)) != null) {
                return interfaceC8701e;
            }
        } else if (C8699c.f36529a == key) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public void mo13059f0(CoroutineContext coroutineContext, Runnable runnable) {
        mo2478D(coroutineContext, runnable);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean mo10800g0(CoroutineContext coroutineContext) {
        return !(this instanceof C6425d);
    }

    /* JADX INFO: renamed from: h0 */
    public AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(i11);
        return new C5522g(this, i11);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0878d0.m2378t(this);
    }
}
