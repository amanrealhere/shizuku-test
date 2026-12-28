package p356ot;

import com.samsung.android.ocr.AbstractC2834b;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0873b1;
import p021ay.C0940y;
import p102dt.AbstractC4037a;
import p106dy.C4061j;
import p292lp.C6803g0;
import p326nt.C7646c;
import p474u9.AbstractC10326z6;

/* JADX INFO: renamed from: ot.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C8021r implements CoroutineScope {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty[] f33958e;

    /* JADX INFO: renamed from: a */
    public final C4061j f33959a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f33960b;

    /* JADX INFO: renamed from: c */
    public final C8004a0 f33961c;

    /* JADX INFO: renamed from: d */
    public final C8027x f33962d;

    static {
        C6407l c6407l = new C6407l(C8021r.class, "maxFrameSize", "getMaxFrameSize()J", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f33958e = new KProperty[]{c6417v.mo14290e(c6407l), AbstractC2834b.m8488e(C8021r.class, "masking", "getMasking()Z", 0, c6417v)};
    }

    public C8021r(InterfaceC5753h0 input, InterfaceC5793k0 output, CoroutineContext coroutineContext) {
        C7646c pool = AbstractC4037a.f20893a;
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        AbstractC6405j.m14278f(pool, "pool");
        C0873b1 c0873b1 = new C0873b1((Job) coroutineContext.mo2090U(C0940y.f3999b));
        this.f33959a = AbstractC10326z6.m19579a(0, 6, null);
        CoroutineContext coroutineContextMo2091j = coroutineContext.mo2091j(c0873b1).mo2091j(new C0868a0("raw-ws"));
        this.f33960b = coroutineContextMo2091j;
        this.f33961c = new C8004a0(output, coroutineContextMo2091j, pool);
        this.f33962d = new C8027x(input, coroutineContextMo2091j, pool);
        AbstractC0878d0.m2345C(this, null, null, new C6803g0(this, null, 3), 3);
        c0873b1.m2335q0();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f33960b;
    }
}
