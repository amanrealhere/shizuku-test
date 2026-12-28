package as;

import c50.C1558b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import ht.C5470a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import ls.AbstractC6835b;
import ls.C6834a;
import ls.C6836c;
import p021ay.AbstractC0878d0;
import p077ct.C3540a;
import p077ct.C3548i;
import p267ks.InterfaceC6429b;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11430zd;
import p578y9.AbstractC12670uf;
import p619zr.C13177c;
import rs.C9151c;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: as.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0770b implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final C13177c f3738a;

    /* JADX INFO: renamed from: b */
    public InterfaceC6429b f3739b;

    /* JADX INFO: renamed from: c */
    public AbstractC6835b f3740c;
    private volatile /* synthetic */ int received = 0;

    /* JADX INFO: renamed from: e */
    public static final C3540a f3737e = new C3540a("CustomResponse");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3736d = AtomicIntegerFieldUpdater.newUpdater(C0770b.class, "received");

    public C0770b(C13177c c13177c) {
        this.f3738a = c13177c;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:13:0x002c, B:46:0x00b4, B:51:0x00c4, B:54:0x00d4, B:55:0x00e9), top: B:65:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:13:0x002c, B:46:0x00b4, B:51:0x00c4, B:54:0x00d4, B:55:0x00e9), top: B:65:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m2295a(C5470a c5470a, AbstractC9529c abstractC9529c) {
        C0769a c0769a;
        C0770b c0770b;
        Throwable th2;
        C5470a c5470a2;
        Object obj;
        KClass type;
        if (abstractC9529c instanceof C0769a) {
            c0769a = (C0769a) abstractC9529c;
            int i11 = c0769a.f3732L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0769a.f3732L = i11 - Integer.MIN_VALUE;
            } else {
                c0769a = new C0769a(this, abstractC9529c);
            }
        } else {
            c0769a = new C0769a(this, abstractC9529c);
        }
        Object objM10777e = c0769a.f3735s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0769a.f3732L;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM10777e);
                AbstractC6835b abstractC6835bM2298e = m2298e();
                KClass type2 = c5470a.f25209a;
                AbstractC6405j.m14278f(type2, "type");
                if (AbstractC12670uf.m22192b(type2).isInstance(abstractC6835bM2298e)) {
                    AbstractC6835b abstractC6835bM2298e2 = m2298e();
                    AbstractC11430zd.m20690b(m2298e());
                    return abstractC6835bM2298e2;
                }
                if (!mo2296b() && !f3736d.compareAndSet(this, 0, 1)) {
                    throw new C1558b(this);
                }
                objM10777e = getAttributes().m10777e(f3737e);
                if (objM10777e == null) {
                    c0769a.f3733e = this;
                    c0769a.f3734f = c5470a;
                    c0769a.f3732L = 1;
                    objM10777e = mo2299f();
                    if (objM10777e == enumC9174a) {
                    }
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5470a2 = c0769a.f3734f;
                c0770b = c0769a.f3733e;
                try {
                    AbstractC11267qe.m20542b(objM10777e);
                    obj = ((C6836c) objM10777e).f29774b;
                    if (!AbstractC6405j.m14274b(obj, C9151c.f38010a)) {
                        obj = null;
                    }
                    if (obj != null) {
                        type = c5470a2.f25209a;
                        AbstractC6405j.m14278f(type, "type");
                        if (AbstractC12670uf.m22192b(type).isInstance(obj)) {
                            throw new C0771c(c0770b.m2298e(), AbstractC6416u.f28156a.mo14287b(obj.getClass()), c5470a2.f25209a);
                        }
                    }
                    AbstractC11430zd.m20690b(c0770b.m2298e());
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        AbstractC0878d0.m2368j(c0770b.m2298e(), AbstractC0878d0.m2359a("Receive failed", th2));
                        throw th2;
                    } catch (Throwable th4) {
                        AbstractC11430zd.m20690b(c0770b.m2298e());
                        throw th4;
                    }
                }
            }
            c5470a = c0769a.f3734f;
            this = c0769a.f3733e;
            AbstractC11267qe.m20542b(objM10777e);
            C6836c c6836c = new C6836c(c5470a, objM10777e);
            C6834a c6834a = this.f3738a.f48408f;
            c0769a.f3733e = this;
            c0769a.f3734f = c5470a;
            c0769a.f3732L = 2;
            objM10777e = c6834a.m12624a(this, c6836c, c0769a);
            if (objM10777e != enumC9174a) {
                C5470a c5470a3 = c5470a;
                c0770b = this;
                c5470a2 = c5470a3;
                obj = ((C6836c) objM10777e).f29774b;
                if (!AbstractC6405j.m14274b(obj, C9151c.f38010a)) {
                    obj = null;
                }
                if (obj != null) {
                    type = c5470a2.f25209a;
                    AbstractC6405j.m14278f(type, "type");
                    if (AbstractC12670uf.m22192b(type).isInstance(obj)) {
                        throw new C0771c(c0770b.m2298e(), AbstractC6416u.f28156a.mo14287b(obj.getClass()), c5470a2.f25209a);
                    }
                }
                AbstractC11430zd.m20690b(c0770b.m2298e());
                return obj;
            }
            return enumC9174a;
        } catch (Throwable th5) {
            c0770b = this;
            th2 = th5;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean mo2296b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC6429b m2297c() {
        InterfaceC6429b interfaceC6429b = this.f3739b;
        if (interfaceC6429b != null) {
            return interfaceC6429b;
        }
        AbstractC6405j.m14283k("request");
        throw null;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return m2298e().mo1514d();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC6835b m2298e() {
        AbstractC6835b abstractC6835b = this.f3740c;
        if (abstractC6835b != null) {
            return abstractC6835b;
        }
        AbstractC6405j.m14283k(Contract.RESPONSE);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public Object mo2299f() {
        return m2298e().mo2304c();
    }

    public final C3548i getAttributes() {
        return m2297c().getAttributes();
    }

    public final String toString() {
        return "HttpClientCall[" + m2297c().mo2302s() + ArcCommonLog.TAG_COMMA + m2298e().mo2307g() + ']';
    }
}
