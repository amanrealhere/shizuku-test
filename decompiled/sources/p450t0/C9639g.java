package p450t0;

import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p003a2.C0069z0;
import p021ay.C0904m;
import p077ct.C3542c;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: t0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9639g implements InterfaceC9667p0 {

    /* JADX INFO: renamed from: a */
    public final C0069z0 f39785a;

    /* JADX INFO: renamed from: c */
    public Throwable f39787c;

    /* JADX INFO: renamed from: b */
    public final Object f39786b = new Object();

    /* JADX INFO: renamed from: d */
    public ArrayList f39788d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public ArrayList f39789e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final C9633e f39790f = new C9633e(0);

    public C9639g(C0069z0 c0069z0) {
        this.f39785a = c0069z0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    @Override // p450t0.InterfaceC9667p0
    /* JADX INFO: renamed from: W */
    public final Object mo11162W(Function1 function1, AbstractC9529c abstractC9529c) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9529c));
        c0904m.m2459p();
        C9636f c9636f = new C9636f(c0904m, function1);
        synchronized (this.f39786b) {
            Throwable th2 = this.f39787c;
            if (th2 != null) {
                c0904m.resumeWith(AbstractC11267qe.m20541a(th2));
            } else {
                boolean zIsEmpty = this.f39788d.isEmpty();
                this.f39788d.add(c9636f);
                if (zIsEmpty) {
                    this.f39790f.set(1);
                }
                c0904m.m2461s(new C3542c(24, this, c9636f));
                if (zIsEmpty) {
                    try {
                        this.f39785a.invoke();
                    } catch (Throwable th3) {
                        synchronized (this.f39786b) {
                            try {
                                if (this.f39787c == null) {
                                    this.f39787c = th3;
                                    ArrayList arrayList = this.f39788d;
                                    int size = arrayList.size();
                                    for (int i11 = 0; i11 < size; i11++) {
                                        ((C9636f) arrayList.get(i11)).f39775b.resumeWith(AbstractC11267qe.m20541a(th3));
                                    }
                                    this.f39788d.clear();
                                    this.f39790f.set(0);
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
            }
        }
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX INFO: renamed from: b */
    public final void m18788b(long j11) {
        Object objM20541a;
        synchronized (this.f39786b) {
            try {
                ArrayList arrayList = this.f39788d;
                this.f39788d = this.f39789e;
                this.f39789e = arrayList;
                this.f39790f.set(0);
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C9636f c9636f = (C9636f) arrayList.get(i11);
                    C0904m c0904m = c9636f.f39775b;
                    try {
                        objM20541a = c9636f.f39774a.invoke(Long.valueOf(j11));
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    c0904m.resumeWith(objM20541a);
                }
                arrayList.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
