package p008a7;

import a10.C0009b;
import ai.C0261d;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0548l0;
import androidx.lifecycle.C0559r;
import androidx.room.C0667o1;
import androidx.room.C0668p;
import androidx.room.C0674s;
import androidx.room.InterfaceC0631c1;
import aq.C0726b0;
import aq.C0745o;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.infra.storage.C3417n;
import cy.C3582c;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import is.C5829c;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import ls.AbstractC6835b;
import my.C7420h;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.C0919r;
import p021ay.C0940y;
import p021ay.InterfaceC0905m0;
import p042c2.AbstractC1440j1;
import p077ct.C3542c;
import p079d0.C3667r;
import p079d0.EnumC3670s0;
import p086d7.C3946d;
import p086d7.C3952j;
import p086d7.C3953k;
import p086d7.InterfaceC3948f;
import p106dy.AbstractC4065n;
import p106dy.C4061j;
import p106dy.C4066o;
import p106dy.C4067p;
import p106dy.C4068q;
import p106dy.C4071t;
import p106dy.InterfaceC4053c0;
import p106dy.InterfaceC4077z;
import p108e0.C4094a0;
import p108e0.C4098b1;
import p108e0.C4104d1;
import p108e0.C4109f0;
import p108e0.C4114h;
import p108e0.C4120j;
import p108e0.C4127l0;
import p108e0.InterfaceC4130m0;
import p115e8.C4206c;
import p131ey.C4398m1;
import p131ey.C4402o;
import p131ey.C4410q1;
import p131ey.C4411r;
import p131ey.C4416s1;
import p131ey.C4427y;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p134f0.C4462i;
import p134f0.InterfaceC4461h;
import p160fy.AbstractC4915e;
import p160fy.C4935y;
import p187h7.C5349r;
import p199hs.AbstractC5467l;
import p199hs.C5459d;
import p199hs.C5466k;
import p199hs.EnumC5460e;
import p200hv.C5479h;
import p229j0.C5971b;
import p229j0.C5973d;
import p233j4.AbstractC6047c1;
import p233j4.C6048d;
import p233j4.C6050d1;
import p233j4.C6060h0;
import p233j4.C6064j0;
import p233j4.C6069m;
import p233j4.C6071n;
import p233j4.C6078q0;
import p233j4.C6082s0;
import p233j4.C6084t0;
import p233j4.C6093y;
import p233j4.FileObserverC6080r0;
import p267ks.C6431d;
import p274l1.C6519d;
import p292lp.C6815m0;
import p355os.C7978e;
import p382q0.C8414l2;
import p405qu.InterfaceC8701e;
import p492v0.C10629d;
import p504vm.C10762a;
import p517w1.C10909n;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11292s1;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11941y;
import p566xx.AbstractC12165o;
import p606z6.AbstractC13065x;
import p606z6.C13032e;
import p606z6.InterfaceC13052o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import us.C10404d;

/* JADX INFO: renamed from: a7.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0154r0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f425H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f426L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f427e;

    /* JADX INFO: renamed from: f */
    public int f428f;

    /* JADX INFO: renamed from: s */
    public Object f429s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0154r0(C4104d1 c4104d1, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f427e = 15;
        this.f425H = c4104d1;
        this.f426L = (AbstractC9534h) function2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d4 A[PHI: r1
      0x00d4: PHI (r1v17 hs.d) = (r1v12 hs.d), (r1v19 hs.d) binds: [B:31:0x00d1, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd A[PHI: r1
      0x00fd: PHI (r1v20 hs.d) = (r1v11 hs.d), (r1v22 hs.d) binds: [B:37:0x00fa, B:13:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0109 A[RETURN] */
    /* JADX INFO: renamed from: i */
    private final Object m374i(Object obj) throws Throwable {
        C5459d c5459d;
        StringBuilder sb2;
        String string;
        String string2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                AbstractC6835b abstractC6835b = (AbstractC6835b) this.f425H;
                if (((C5466k) this.f426L).f25196b != EnumC5460e.NONE && !abstractC6835b.mo2303b().getAttributes().m10774b(AbstractC5467l.f25200b)) {
                    c5459d = (C5459d) abstractC6835b.mo2303b().getAttributes().m10775c(AbstractC5467l.f25199a);
                    sb2 = new StringBuilder();
                    try {
                        C7978e c7978eM21327a = AbstractC11941y.m21327a(abstractC6835b);
                        InterfaceC5753h0 interfaceC5753h0Mo2304c = abstractC6835b.mo2304c();
                        this.f425H = c5459d;
                        this.f429s = sb2;
                        this.f428f = 1;
                        if (AbstractC11292s1.m20556c(sb2, c7978eM21327a, interfaceC5753h0Mo2304c, this) != enumC9174a) {
                            String string3 = sb2.toString();
                            AbstractC6405j.m14277e(string3, "log.toString()");
                            string2 = AbstractC12165o.m21669X(string3).toString();
                            this.f425H = c5459d;
                            this.f429s = null;
                            this.f428f = 2;
                            if (c5459d.m13006c(string2, this) != enumC9174a) {
                                this.f425H = null;
                                this.f428f = 3;
                                if (c5459d.m13005b(this) != enumC9174a) {
                                }
                            }
                        }
                    } catch (Throwable unused) {
                        String string4 = sb2.toString();
                        AbstractC6405j.m14277e(string4, "log.toString()");
                        string = AbstractC12165o.m21669X(string4).toString();
                        this.f425H = c5459d;
                        this.f429s = null;
                        this.f428f = 4;
                        if (c5459d.m13006c(string, this) != enumC9174a) {
                            this.f425H = null;
                            this.f428f = 5;
                            if (c5459d.m13005b(this) == enumC9174a) {
                                return unit;
                            }
                        }
                    }
                    return enumC9174a;
                }
                return unit;
            case 1:
                StringBuilder sb3 = (StringBuilder) this.f429s;
                C5459d c5459d2 = (C5459d) this.f425H;
                try {
                    AbstractC11267qe.m20542b(obj);
                    sb2 = sb3;
                    c5459d = c5459d2;
                    String string5 = sb2.toString();
                    AbstractC6405j.m14277e(string5, "log.toString()");
                    string2 = AbstractC12165o.m21669X(string5).toString();
                    this.f425H = c5459d;
                    this.f429s = null;
                    this.f428f = 2;
                    if (c5459d.m13006c(string2, this) != enumC9174a) {
                        this.f425H = null;
                        this.f428f = 3;
                        if (c5459d.m13005b(this) != enumC9174a) {
                            return unit;
                        }
                    }
                } catch (Throwable unused2) {
                    sb2 = sb3;
                    c5459d = c5459d2;
                    String string6 = sb2.toString();
                    AbstractC6405j.m14277e(string6, "log.toString()");
                    string = AbstractC12165o.m21669X(string6).toString();
                    this.f425H = c5459d;
                    this.f429s = null;
                    this.f428f = 4;
                    if (c5459d.m13006c(string, this) != enumC9174a) {
                        this.f425H = null;
                        this.f428f = 5;
                        if (c5459d.m13005b(this) == enumC9174a) {
                            return unit;
                        }
                    }
                }
                return enumC9174a;
            case 2:
                c5459d = (C5459d) this.f425H;
                AbstractC11267qe.m20542b(obj);
                this.f425H = null;
                this.f428f = 3;
                if (c5459d.m13005b(this) != enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 3:
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 4:
                c5459d = (C5459d) this.f425H;
                AbstractC11267qe.m20542b(obj);
                this.f425H = null;
                this.f428f = 5;
                if (c5459d.m13005b(this) == enumC9174a) {
                    return enumC9174a;
                }
                return unit;
            case 5:
                AbstractC11267qe.m20542b(obj);
                return unit;
            case 6:
                Throwable th2 = (Throwable) ((StringBuilder) this.f429s);
                C5459d c5459d3 = (C5459d) this.f425H;
                AbstractC11267qe.m20542b(obj);
                this.f425H = th2;
                this.f429s = null;
                this.f428f = 7;
                if (c5459d3.m13005b(this) != enumC9174a) {
                    throw th2;
                }
                return enumC9174a;
            case 7:
                Throwable th3 = (Throwable) this.f425H;
                AbstractC11267qe.m20542b(obj);
                throw th3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r8 == r3) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m375j(Object obj) throws Throwable {
        C0940y c0940y = C0940y.f3999b;
        C10404d c10404d = (C10404d) this.f426L;
        CoroutineContext coroutineContext = c10404d.f41659s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Job job = (Job) this.f425H;
                this.f428f = 1;
                if (job.mo2426l(this) != obj2) {
                }
                return obj2;
            }
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.f429s;
                    AbstractC11267qe.m20542b(obj);
                    throw th2;
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
            c10404d.close();
            InterfaceC8701e interfaceC8701eMo2090U = coroutineContext.mo2090U(c0940y);
            AbstractC6405j.m14275c(interfaceC8701eMo2090U);
            this.f428f = 2;
            this = ((Job) interfaceC8701eMo2090U).mo2426l(this);
        } catch (Throwable th3) {
            c10404d.close();
            InterfaceC8701e interfaceC8701eMo2090U2 = coroutineContext.mo2090U(c0940y);
            AbstractC6405j.m14275c(interfaceC8701eMo2090U2);
            this.f429s = th3;
            this.f428f = 3;
            if (((Job) interfaceC8701eMo2090U2).mo2426l(this) != obj2) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r2.invoke(r0, r5) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        return r1;
     */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m376k(Object obj) {
        AbstractC6835b abstractC6835b = (AbstractC6835b) this.f425H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    new Long(((Number) obj).longValue());
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f429s;
                ?? r5 = ((C5829c) this.f426L).f26349a;
                this.f429s = coroutineScope;
                this.f428f = 1;
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
            C5743c0 c5743c0 = (C5743c0) abstractC6835b.mo2304c();
            if (!c5743c0.m13339v()) {
                this.f429s = null;
                this.f428f = 2;
                obj = c5743c0.m13328p(Long.MAX_VALUE, this);
            }
        } catch (Throwable th3) {
            AbstractC11267qe.m20541a(th3);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: l */
    private final Object m377l(Object obj) {
        Object objM2458o;
        boolean z9;
        C5973d c5973d = (C5973d) this.f429s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        Unit unit = Unit.f28134a;
        boolean z11 = true;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        C4120j c4120j = c5973d.f26807Z;
        C5971b c5971b = new C5971b(c5973d, (AbstractC1440j1) this.f425H, (AbstractC6406k) this.f426L);
        this.f428f = 1;
        c4120j.getClass();
        C6519d c6519d = (C6519d) c5971b.invoke();
        if (c6519d == null || c4120j.m11554x0(c6519d, c4120j.f21090m2)) {
            objM2458o = unit;
        } else {
            C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(this));
            c0904m.m2459p();
            C4114h c4114h = new C4114h(c5971b, c0904m);
            C0009b c0009b = c4120j.f21086i2;
            C10629d c10629d = (C10629d) c0009b.f33b;
            C6519d c6519d2 = (C6519d) c5971b.invoke();
            if (c6519d2 == null) {
                c0904m.resumeWith(unit);
            } else {
                c0904m.m2461s(new C3542c(10, c0009b, c4114h));
                int i12 = new C5479h(0, c10629d.f42457c - 1, 1).f25223b;
                if (i12 < 0) {
                    c10629d.m19929a(0, c4114h);
                    break;
                }
                while (true) {
                    C6519d c6519d3 = (C6519d) ((C4114h) c10629d.f42455a[i12]).f21067a.invoke();
                    if (c6519d3 != null) {
                        z9 = z11;
                        C6519d c6519d4 = new C6519d(Math.max(c6519d2.f28598a, c6519d3.f28598a), Math.max(c6519d2.f28599b, c6519d3.f28599b), Math.min(c6519d2.f28600c, c6519d3.f28600c), Math.min(c6519d2.f28601d, c6519d3.f28601d));
                        if (!c6519d4.equals(c6519d2)) {
                            if (!c6519d4.equals(c6519d3)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i13 = c10629d.f42457c - 1;
                                if (i13 <= i12) {
                                    while (true) {
                                        ((C4114h) c10629d.f42455a[i12]).f21068b.mo2443w(cancellationException);
                                        if (i13 == i12) {
                                            break;
                                        }
                                        i13++;
                                    }
                                }
                            }
                        } else {
                            c10629d.m19929a(i12 + 1, c4114h);
                            break;
                        }
                    } else {
                        z9 = z11;
                    }
                    if (i12 == 0) {
                        c10629d.m19929a(0, c4114h);
                        break;
                    }
                    i12--;
                    z11 = z9;
                }
                if (!c4120j.f21091n2) {
                    c4120j.m11555y0();
                }
            }
            objM2458o = c0904m.m2458o();
            if (objM2458o != EnumC9174a.COROUTINE_SUSPENDED) {
                objM2458o = unit;
            }
        }
        return objM2458o == enumC9174a ? enumC9174a : unit;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX INFO: renamed from: n */
    private final Object m378n(Object obj) throws Throwable {
        InterfaceC4390k interfaceC4390k;
        Object obj2;
        C4411r c4411r;
        Object objMo2086c;
        C6093y c6093y = (C6093y) this.f426L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        Unit unit = Unit.f28134a;
        Continuation continuation = null;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            InterfaceC4390k interfaceC4390k2 = (InterfaceC4390k) this.f425H;
            this.f425H = interfaceC4390k2;
            this.f428f = 1;
            Object objM2355M = AbstractC0878d0.m2355M(c6093y.f27162c.mo1514d(), new C6069m(c6093y, continuation, 2), this);
            if (objM2355M != enumC9174a) {
                interfaceC4390k = interfaceC4390k2;
                obj = objM2355M;
            }
        }
        if (i11 == 1) {
            InterfaceC4390k interfaceC4390k3 = (InterfaceC4390k) this.f425H;
            AbstractC11267qe.m20542b(obj);
            interfaceC4390k = interfaceC4390k3;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            obj2 = (C6048d) this.f429s;
            interfaceC4390k = (InterfaceC4390k) this.f425H;
            AbstractC11267qe.m20542b(obj);
        }
        c4411r = new C4411r(new C3952j(5, new C4427y(new C0668p(new C0668p(new C6069m(c6093y, continuation, 0), (C4410q1) c6093y.f27167h.f21324b), new C4398m1(2, null, 1), 3), new C0559r(obj2, continuation, 2), 0)), new C6071n(c6093y, (Continuation) null));
        this.f425H = null;
        this.f429s = null;
        this.f428f = 3;
        if (!(interfaceC4390k instanceof C4416s1)) {
            throw ((C4416s1) interfaceC4390k).f21908a;
        }
        objMo2086c = c4411r.mo2086c(interfaceC4390k, this);
        if (objMo2086c != enumC9174a) {
            objMo2086c = unit;
        }
        return objMo2086c == enumC9174a ? enumC9174a : unit;
        obj2 = (AbstractC6047c1) obj;
        if (obj2 instanceof C6048d) {
            C6048d c6048d = (C6048d) obj2;
            Object obj3 = c6048d.f27004b;
            this.f425H = interfaceC4390k;
            this.f429s = c6048d;
            this.f428f = 2;
            if (interfaceC4390k.mo2071h(obj3, this) != enumC9174a) {
                c4411r = new C4411r(new C3952j(5, new C4427y(new C0668p(new C0668p(new C6069m(c6093y, continuation, 0), (C4410q1) c6093y.f27167h.f21324b), new C4398m1(2, null, 1), 3), new C0559r(obj2, continuation, 2), 0)), new C6071n(c6093y, (Continuation) null));
                this.f425H = null;
                this.f429s = null;
                this.f428f = 3;
                if (!(interfaceC4390k instanceof C4416s1)) {
                    throw ((C4416s1) interfaceC4390k).f21908a;
                }
                objMo2086c = c4411r.mo2086c(interfaceC4390k, this);
                if (objMo2086c != enumC9174a) {
                    objMo2086c = unit;
                }
                if (objMo2086c == enumC9174a) {
                }
            }
        }
        if (obj2 instanceof C6050d1) {
            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
        }
        if (obj2 instanceof C6084t0) {
            throw ((C6084t0) obj2).f27127b;
        }
        if (!(obj2 instanceof C6060h0)) {
            if (obj2 instanceof C6082s0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            throw new C0436e0(7);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX INFO: renamed from: o */
    private final Object m379o(Object obj) throws Throwable {
        C6093y c6093y = (C6093y) this.f425H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f429s;
        C0919r c0919rM2360b = AbstractC0878d0.m2360b();
        AbstractC6047c1 abstractC6047c1M11663T = c6093y.f27167h.m11663T();
        if (abstractC6047c1M11663T instanceof C6048d) {
            abstractC6047c1M11663T = new C6082s0(((C6048d) abstractC6047c1M11663T).f27003a);
        }
        C6064j0 c6064j0 = new C6064j0((AbstractC9534h) this.f426L, c0919rM2360b, abstractC6047c1M11663T, coroutineScope.mo1514d());
        C0726b0 c0726b0 = c6093y.f27171l;
        Object objMo11473c = ((C4061j) c0726b0.f3522e).mo11473c(c6064j0);
        if (objMo11473c instanceof C4066o) {
            Throwable thM11509a = C4068q.m11509a(objMo11473c);
            if (thM11509a == null) {
                throw new C4071t("Channel was closed normally");
            }
            throw thM11509a;
        }
        if (objMo11473c instanceof C4067p) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) ((C4206c) c0726b0.f3521d).f21320b).getAndIncrement() == 0) {
            AbstractC0878d0.m2345C((CoroutineScope) c0726b0.f3519b, null, null, new C0548l0(c0726b0, (Continuation) null, 28), 3);
        }
        this.f428f = 1;
        Object objM2433u = c0919rM2360b.m2433u(this);
        return objM2433u == enumC9174a ? enumC9174a : objM2433u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (p474u9.AbstractC10074b7.m19329a(r3, r9, r8) == r0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [dy.z] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m380p(Object obj) {
        ?? r5;
        C3582c c3582c;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f428f;
        int i12 = 1;
        if (i11 != 0) {
            if (i11 == 1) {
                c3582c = (C3582c) this.f429s;
                InterfaceC4077z interfaceC4077z = (InterfaceC4077z) this.f425H;
                AbstractC11267qe.m20542b(obj);
                r5 = interfaceC4077z;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
        AbstractC11267qe.m20542b(obj);
        Object obj2 = (InterfaceC4077z) this.f425H;
        File file = (File) this.f426L;
        C0261d c0261d = new C0261d(25, file, obj2);
        Object obj3 = FileObserverC6080r0.f27115b;
        File parentFile = file.getParentFile();
        AbstractC6405j.m14275c(parentFile);
        String path = parentFile.getCanonicalFile().getPath();
        synchronized (FileObserverC6080r0.f27115b) {
            try {
                LinkedHashMap linkedHashMap = FileObserverC6080r0.f27116c;
                Object fileObserverC6080r0 = linkedHashMap.get(path);
                if (fileObserverC6080r0 == null) {
                    AbstractC6405j.m14275c(path);
                    fileObserverC6080r0 = new FileObserverC6080r0(path);
                    linkedHashMap.put(path, fileObserverC6080r0);
                }
                FileObserverC6080r0 fileObserverC6080r1 = (FileObserverC6080r0) fileObserverC6080r0;
                fileObserverC6080r1.f27117a.add(c0261d);
                if (fileObserverC6080r1.f27117a.size() == 1) {
                    fileObserverC6080r1.startWatching();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3582c c3582c2 = new C3582c(i12, path, c0261d);
        Unit unit = Unit.f28134a;
        this.f425H = obj2;
        this.f429s = c3582c2;
        this.f428f = 1;
        if (((AbstractC4065n) obj2).f20954d.mo11474k(unit, this) != enumC9174a) {
            r5 = obj2;
            c3582c = c3582c2;
        }
        return enumC9174a;
        C6078q0 c6078q0 = new C6078q0(0, c3582c);
        this.f425H = null;
        this.f429s = null;
        this.f428f = 2;
    }

    /* JADX WARN: Type inference failed for: r8v26, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r8v43, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r8v47, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f427e) {
            case 0:
                return new C0154r0((C0156s0) this.f429s, (AbstractC13065x) this.f425H, (InterfaceC13052o) this.f426L, continuation, 0);
            case 1:
                return new C0154r0((String[]) this.f425H, (C0674s) this.f426L, continuation, 1);
            case 2:
                C0154r0 c0154r0 = new C0154r0((C0667o1) this.f426L, continuation, 2);
                c0154r0.f425H = obj;
                return c0154r0;
            case 3:
                return new C0154r0((C0745o) this.f426L, continuation, 3);
            case 4:
                return new C0154r0((String) this.f429s, (C0745o) this.f425H, (Function2) this.f426L, continuation, 4);
            case 5:
                return new C0154r0((C3417n) this.f426L, continuation, 5);
            case 6:
                return new C0154r0((C4462i) this.f429s, (InterfaceC4461h) this.f425H, (InterfaceC0905m0) this.f426L, continuation, 6);
            case 7:
                return new C0154r0((C4061j) this.f426L, continuation, 7);
            case 8:
                C0154r0 c0154r1 = new C0154r0((C13032e) this.f425H, (C3946d) this.f426L, continuation, 8);
                c0154r1.f429s = obj;
                return c0154r1;
            case 9:
                return new C0154r0((C3953k) this.f429s, (C5349r) this.f425H, (InterfaceC3948f) this.f426L, continuation, 9);
            case 10:
                C0154r0 c0154r2 = new C0154r0((InterfaceC4053c0) this.f425H, this.f426L, continuation, 10);
                c0154r2.f429s = obj;
                return c0154r2;
            case 11:
                C0154r0 c0154r3 = new C0154r0((C10762a) this.f425H, (Function2) this.f426L, continuation, 11);
                c0154r3.f429s = obj;
                return c0154r3;
            case 12:
                return new C0154r0((C10762a) this.f429s, (EnumC3670s0) this.f425H, (Function2) this.f426L, continuation, 12);
            case 13:
                C0154r0 c0154r4 = new C0154r0((C4094a0) this.f425H, (C4109f0) this.f426L, continuation, 13);
                c0154r4.f429s = obj;
                return c0154r4;
            case 14:
                C0154r0 c0154r5 = new C0154r0((C4094a0) this.f425H, (C4104d1) this.f426L, continuation, 14);
                c0154r5.f429s = obj;
                return c0154r5;
            case 15:
                C0154r0 c0154r6 = new C0154r0((C4104d1) this.f425H, (Function2) this.f426L, continuation);
                c0154r6.f429s = obj;
                return c0154r6;
            case 16:
                return new C0154r0((C3667r) this.f429s, (C4127l0) this.f425H, (C10909n) this.f426L, continuation, 16);
            case 17:
                C0154r0 c0154r7 = new C0154r0(this.f425H, (AbstractC6835b) this.f426L, continuation, 17);
                c0154r7.f429s = obj;
                return c0154r7;
            case 18:
                return new C0154r0((Long) this.f429s, (C6431d) this.f425H, (Job) this.f426L, continuation, 18);
            case 19:
                C0154r0 c0154r8 = new C0154r0((InterfaceC4390k) this.f425H, (AbstractC4915e) this.f426L, continuation, 19);
                c0154r8.f429s = obj;
                return c0154r8;
            case 20:
                return new C0154r0((InterfaceC4387j) this.f429s, (C4935y) this.f425H, (C7420h) this.f426L, continuation, 20);
            case 21:
                C0154r0 c0154r9 = new C0154r0((C4402o) this.f425H, (InterfaceC4390k) this.f426L, continuation, 21);
                c0154r9.f429s = obj;
                return c0154r9;
            case 22:
                C0154r0 c0154r10 = new C0154r0((C5466k) this.f426L, continuation, 22);
                c0154r10.f425H = obj;
                return c0154r10;
            case 23:
                return new C0154r0((Job) this.f425H, (C10404d) this.f426L, continuation, 23);
            case 24:
                C0154r0 c0154r11 = new C0154r0((AbstractC6835b) this.f425H, (C5829c) this.f426L, continuation, 24);
                c0154r11.f429s = obj;
                return c0154r11;
            case 25:
                return new C0154r0((C5973d) this.f429s, (AbstractC1440j1) this.f425H, (Function0) this.f426L, continuation);
            case 26:
                C0154r0 c0154r12 = new C0154r0((C6093y) this.f426L, continuation, 26);
                c0154r12.f425H = obj;
                return c0154r12;
            case 27:
                C0154r0 c0154r13 = new C0154r0((C6093y) this.f425H, (Function2) this.f426L, continuation);
                c0154r13.f429s = obj;
                return c0154r13;
            case 28:
                C0154r0 c0154r14 = new C0154r0((File) this.f426L, continuation, 28);
                c0154r14.f425H = obj;
                return c0154r14;
            default:
                return new C0154r0((byte[]) this.f429s, (PublicMetadata) this.f425H, (C6815m0) this.f426L, continuation, 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f427e) {
            case 0:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0154r0) create((InterfaceC0631c1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 7:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 8:
                return ((C0154r0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 9:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 10:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 11:
                return ((C0154r0) create((InterfaceC4130m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 12:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 13:
                return ((C0154r0) create((C8414l2) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 14:
                return ((C0154r0) create((C4098b1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 15:
                return ((C0154r0) create((InterfaceC4130m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 16:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 17:
                return ((C0154r0) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 18:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 19:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 20:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 21:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 22:
                return ((C0154r0) create((AbstractC6835b) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 23:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 24:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 25:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 26:
                return ((C0154r0) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 27:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 28:
                return ((C0154r0) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0154r0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x05d7 */
    /* JADX WARN: Code duplicated, block: B:295:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:298:0x0604 A[Catch: all -> 0x05d7, TryCatch #13 {, blocks: (B:285:0x05d1, B:296:0x05fc, B:298:0x0604, B:299:0x0611, B:308:0x062a, B:293:0x05ef, B:310:0x062d, B:311:0x0631, B:312:0x0632, B:292:0x05ea, B:300:0x0612, B:302:0x061e), top: B:535:0x05c5, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x061e A[Catch: all -> 0x0628, TRY_LEAVE, TryCatch #4 {all -> 0x0628, blocks: (B:300:0x0612, B:302:0x061e), top: B:519:0x0612, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x062d A[Catch: all -> 0x05d7, TryCatch #13 {, blocks: (B:285:0x05d1, B:296:0x05fc, B:298:0x0604, B:299:0x0611, B:308:0x062a, B:293:0x05ef, B:310:0x062d, B:311:0x0631, B:312:0x0632, B:292:0x05ea, B:300:0x0612, B:302:0x061e), top: B:535:0x05c5, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:400:0x0775  */
    /* JADX WARN: Code duplicated, block: B:429:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:519:0x0612 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:302:0x061e, B:305:0x0626], limit reached: 540 */
    /* JADX WARN: Type inference failed for: r1v115, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v35, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135 */
    /* JADX WARN: Type inference failed for: r2v41, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r2v43, types: [dy.j] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v45, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:294:0x05f9 -> B:296:0x05fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 2420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p008a7.C0154r0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0154r0(C5973d c5973d, AbstractC1440j1 abstractC1440j1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f427e = 25;
        this.f429s = c5973d;
        this.f425H = abstractC1440j1;
        this.f426L = (AbstractC6406k) function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0154r0(C6093y c6093y, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f427e = 27;
        this.f425H = c6093y;
        this.f426L = (AbstractC9534h) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0154r0(Object obj, Object obj2, Object obj3, Continuation continuation, int i11) {
        super(2, continuation);
        this.f427e = i11;
        this.f429s = obj;
        this.f425H = obj2;
        this.f426L = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0154r0(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f427e = i11;
        this.f425H = obj;
        this.f426L = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0154r0(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f427e = i11;
        this.f426L = obj;
    }
}
