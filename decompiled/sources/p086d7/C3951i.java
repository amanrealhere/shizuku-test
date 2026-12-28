package p086d7;

import a10.C0009b;
import as.C0770b;
import com.samsung.android.ocr.AbstractC2834b;
import et.C4298b;
import gs.C5155g;
import gt.AbstractC5163e;
import h50.InterfaceC5323a;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.jvm.javaio.AbstractC5782e;
import io.ktor.utils.p222io.jvm.javaio.C5786i;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlinx.coroutines.Job;
import ls.AbstractC6835b;
import ls.C6836c;
import lu.C6866o;
import ms.AbstractC7305b;
import p021ay.C0873b1;
import p021ay.C0921r1;
import p021ay.C0928u;
import p021ay.C0940y;
import p021ay.InterfaceC0922s;
import p023b0.C0960d;
import p076cs.C3537k;
import p131ey.InterfaceC4390k;
import p154fs.AbstractC4847d;
import p154fs.AbstractC4848d0;
import p154fs.C4867n;
import p199hs.AbstractC5467l;
import p199hs.C5466k;
import p267ks.C6431d;
import p355os.AbstractC7994r;
import p355os.InterfaceC7989m;
import p405qu.InterfaceC8701e;
import p522w9.AbstractC10961ab;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11690d0;
import p593yq.C12832l;
import p619zr.C13177c;
import rs.AbstractC9154f;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3951i extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f20567H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20568e;

    /* JADX INFO: renamed from: f */
    public int f20569f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f20570s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3951i(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f20568e = i12;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f20568e) {
            case 0:
                C3951i c3951i = new C3951i(3, (Continuation) obj3, 0);
                c3951i.f20570s = (InterfaceC4390k) obj;
                c3951i.f20567H = (Object[]) obj2;
                return c3951i.invokeSuspend(Unit.f28134a);
            case 1:
                C3951i c3951i2 = new C3951i(3, (Continuation) obj3, 1);
                c3951i2.f20570s = (AbstractC5163e) obj;
                c3951i2.f20567H = (AbstractC6835b) obj2;
                return c3951i2.invokeSuspend(Unit.f28134a);
            case 2:
                C3951i c3951i3 = new C3951i(3, (Continuation) obj3, 2);
                c3951i3.f20570s = (AbstractC5163e) obj;
                c3951i3.f20567H = (C6836c) obj2;
                return c3951i3.invokeSuspend(Unit.f28134a);
            case 3:
                C3951i c3951i4 = new C3951i((C13177c) this.f20567H, (Continuation) obj3, 3);
                c3951i4.f20570s = (AbstractC5163e) obj;
                return c3951i4.invokeSuspend(Unit.f28134a);
            case 4:
                C3951i c3951i5 = new C3951i((C5155g) this.f20567H, (Continuation) obj3, 4);
                c3951i5.f20570s = (AbstractC5163e) obj;
                return c3951i5.invokeSuspend(Unit.f28134a);
            case 5:
                C3951i c3951i6 = new C3951i((C5466k) this.f20567H, (Continuation) obj3, 5);
                c3951i6.f20570s = (AbstractC5163e) obj;
                return c3951i6.invokeSuspend(Unit.f28134a);
            case 6:
                C3951i c3951i7 = new C3951i(3, (Continuation) obj3, 6);
                c3951i7.f20570s = (String) obj;
                c3951i7.f20567H = (Set) obj2;
                return c3951i7.invokeSuspend(Unit.f28134a);
            default:
                C3951i c3951i8 = new C3951i((C13177c) this.f20567H, (Continuation) obj3, 7);
                c3951i8.f20570s = (AbstractC5163e) obj;
                return c3951i8.invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r11v32, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [gt.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        InterfaceC0922s interfaceC0922s;
        AbstractC5163e abstractC5163e;
        ?? r11;
        AbstractC5163e abstractC5163e2;
        Throwable th2;
        int i11 = this.f20568e;
        int i12 = 0;
        Object objMo12619b = null;
        Unit unit = Unit.f28134a;
        ?? r5 = "call to 'resume' before 'invoke' with coroutine";
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f20569f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f20570s;
                AbstractC3945c[] abstractC3945cArr = (AbstractC3945c[]) ((Object[]) this.f20567H);
                int length = abstractC3945cArr.length;
                while (true) {
                    obj2 = C3943a.f20553a;
                    if (i12 < length) {
                        AbstractC3945c abstractC3945c = abstractC3945cArr[i12];
                        if (AbstractC6405j.m14274b(abstractC3945c, obj2)) {
                            i12++;
                        } else {
                            objMo12619b = abstractC3945c;
                        }
                    }
                }
                if (objMo12619b != null) {
                    obj2 = objMo12619b;
                }
                this.f20569f = 1;
                return interfaceC4390k.mo2071h(obj2, this) == enumC9174a ? enumC9174a : unit;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f20569f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e3 = (AbstractC5163e) this.f20570s;
                AbstractC6835b abstractC6835b = (AbstractC6835b) this.f20567H;
                Function3 function3 = (Function3) abstractC6835b.mo2303b().m2297c().getAttributes().m10777e(AbstractC4847d.f23214b);
                if (function3 == null) {
                    return unit;
                }
                InterfaceC5753h0 interfaceC5753h0Mo2304c = abstractC6835b.mo2304c();
                CoroutineContext coroutineContextMo1514d = abstractC6835b.mo1514d();
                InterfaceC7989m interfaceC7989mMo2301a = abstractC6835b.mo2301a();
                List list = AbstractC7994r.f33901a;
                String strMo10783n = interfaceC7989mMo2301a.mo10783n("Content-Length");
                AbstractC6835b abstractC6835bM2298e = AbstractC10961ab.m20326a(abstractC6835b.mo2303b(), AbstractC7305b.m15620a(interfaceC5753h0Mo2304c, coroutineContextMo1514d, strMo10783n != null ? Long.valueOf(Long.parseLong(strMo10783n)) : null, function3)).m2298e();
                this.f20570s = null;
                this.f20569f = 1;
                return abstractC5163e3.mo12621e(abstractC6835bM2298e, this) == enumC9174a2 ? enumC9174a2 : unit;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f20569f;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e4 = (AbstractC5163e) this.f20570s;
                C6836c c6836c = (C6836c) this.f20567H;
                C5470a c5470a = c6836c.f29773a;
                Object obj3 = c6836c.f29774b;
                if (!(obj3 instanceof InterfaceC5753h0) || !AbstractC6405j.m14274b(c5470a.f25209a, AbstractC6416u.f28156a.mo14287b(InputStream.class))) {
                    return unit;
                }
                Job job = (Job) ((C0770b) abstractC5163e4.f24158a).mo1514d().mo2090U(C0940y.f3999b);
                C6866o c6866o = AbstractC5782e.f26169a;
                C6836c c6836c2 = new C6836c(c5470a, new C4867n(new C5786i(job, (InterfaceC5753h0) obj3), abstractC5163e4));
                this.f20570s = null;
                this.f20569f = 1;
                return abstractC5163e4.mo12621e(c6836c2, this) == enumC9174a3 ? enumC9174a3 : unit;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f20569f;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0922s = (InterfaceC0922s) this.f20570s;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        ((C0873b1) interfaceC0922s).m2335q0();
                        return unit;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            C0873b1 c0873b1 = (C0873b1) interfaceC0922s;
                            c0873b1.getClass();
                            c0873b1.m2418d0(new C0928u(th, false));
                            throw th;
                        } catch (Throwable th4) {
                            ((C0873b1) interfaceC0922s).m2335q0();
                            throw th4;
                        }
                    }
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e5 = (AbstractC5163e) this.f20570s;
                C0921r1 c0921r1 = new C0921r1(((C6431d) abstractC5163e5.f24158a).f28190e);
                InterfaceC8701e interfaceC8701eMo2090U = ((C13177c) this.f20567H).f48406d.mo2090U(C0940y.f3999b);
                AbstractC6405j.m14275c(interfaceC8701eMo2090U);
                InterfaceC5323a interfaceC5323a = AbstractC4848d0.f23215a;
                c0921r1.mo2405J(new C3537k(((Job) interfaceC8701eMo2090U).mo2405J(new C0960d(18, c0921r1)), 1));
                try {
                    C6431d c6431d = (C6431d) abstractC5163e5.f24158a;
                    try {
                        c6431d.getClass();
                        c6431d.f28190e = c0921r1;
                        this.f20570s = c0921r1;
                        this.f20569f = 1;
                        if (abstractC5163e5.mo12620c(this) == enumC9174a4) {
                            return enumC9174a4;
                        }
                        interfaceC0922s = c0921r1;
                        ((C0873b1) interfaceC0922s).m2335q0();
                        return unit;
                    } catch (Throwable th5) {
                        th = th5;
                        interfaceC0922s = c0921r1;
                        C0873b1 c0873b2 = (C0873b1) interfaceC0922s;
                        c0873b2.getClass();
                        c0873b2.m2418d0(new C0928u(th, false));
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                break;
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f20569f;
                if (i17 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    abstractC5163e = (AbstractC5163e) this.f20570s;
                    C5155g c5155g = (C5155g) this.f20567H;
                    C6431d c6431d2 = (C6431d) abstractC5163e.f24158a;
                    Object objMo12619b2 = abstractC5163e.mo12619b();
                    this.f20570s = abstractC5163e;
                    this.f20569f = 1;
                    obj = c5155g.m12616a(c6431d2, objMo12619b2, this);
                    if (obj != enumC9174a5) {
                    }
                    return enumC9174a5;
                }
                if (i17 != 1) {
                    if (i17 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                abstractC5163e = (AbstractC5163e) this.f20570s;
                AbstractC11267qe.m20542b(obj);
                if (obj == null) {
                    return unit;
                }
                this.f20570s = null;
                this.f20569f = 2;
                if (abstractC5163e.mo12621e(obj, this) != enumC9174a5) {
                    return unit;
                }
                return enumC9174a5;
            case 5:
                C5466k c5466k = (C5466k) this.f20567H;
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = this.f20569f;
                try {
                    if (i18 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        AbstractC5163e abstractC5163e6 = (AbstractC5163e) this.f20570s;
                        Object obj4 = abstractC5163e6.f24158a;
                        C6431d c6431d3 = (C6431d) obj4;
                        List list2 = c5466k.f25197c;
                        if (!list2.isEmpty()) {
                            if (!list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                do {
                                    if (it.hasNext()) {
                                    }
                                } while (!((Boolean) ((Function1) it.next()).invoke(c6431d3)).booleanValue());
                            }
                            ((C6431d) obj4).f28191f.m10778f(AbstractC5467l.f25200b, unit);
                            return unit;
                        }
                        this.f20570s = abstractC5163e6;
                        this.f20569f = 1;
                        obj = C5466k.m13012a(c5466k, (C6431d) obj4, this);
                        r5 = abstractC5163e6;
                        if (obj == enumC9174a6) {
                        }
                        return enumC9174a6;
                    }
                    if (i18 == 1) {
                        AbstractC5163e abstractC5163e7 = (AbstractC5163e) this.f20570s;
                        AbstractC11267qe.m20542b(obj);
                        r5 = abstractC5163e7;
                    } else {
                        if (i18 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r11 = (AbstractC5163e) this.f20570s;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            return unit;
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                    C6431d c6431d4 = (C6431d) r11.f24158a;
                    if (c5466k.f25196b.m13011c()) {
                        c5466k.f25195a.mo4964m("REQUEST " + AbstractC11690d0.m20969a(c6431d4.f28186a) + " failed with exception: " + th);
                    }
                    throw th;
                    objMo12619b = (AbstractC9154f) obj;
                } catch (Throwable unused) {
                }
                if (objMo12619b == null) {
                    try {
                        objMo12619b = r5.mo12619b();
                    } catch (Throwable th8) {
                        th = th8;
                        r11 = r5;
                    }
                }
                this.f20570s = r5;
                this.f20569f = 2;
                if (r5.mo12621e(objMo12619b, this) != enumC9174a6) {
                    return unit;
                }
                return enumC9174a6;
            case 6:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i19 = this.f20569f;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                String str = (String) this.f20570s;
                Set set = (Set) this.f20567H;
                C12832l c12832l = C12832l.f47463a;
                this.f20570s = null;
                this.f20569f = 1;
                return C12832l.m22321n(str, set, this) == enumC9174a7 ? enumC9174a7 : unit;
            default:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                int i21 = this.f20569f;
                if (i21 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    AbstractC5163e abstractC5163e8 = (AbstractC5163e) this.f20570s;
                    try {
                        this.f20570s = abstractC5163e8;
                        this.f20569f = 1;
                        return abstractC5163e8.mo12620c(this) == enumC9174a8 ? enumC9174a8 : unit;
                    } catch (Throwable th9) {
                        abstractC5163e2 = abstractC5163e8;
                        th2 = th9;
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    abstractC5163e2 = (AbstractC5163e) this.f20570s;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        return unit;
                    } catch (Throwable th10) {
                        th2 = th10;
                    }
                }
                C0009b c0009b = ((C13177c) this.f20567H).f48401M;
                ((C0770b) abstractC5163e2.f24158a).m2298e();
                c0009b.getClass();
                AbstractC2834b.m8509z(((C4298b) c0009b.f33b).m11761a(AbstractC7305b.f30885d));
                throw th2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3951i(Object obj, Continuation continuation, int i11) {
        super(3, continuation);
        this.f20568e = i11;
        this.f20567H = obj;
    }
}
