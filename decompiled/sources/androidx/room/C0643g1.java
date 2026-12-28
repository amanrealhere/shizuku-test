package androidx.room;

import at.C0777b;
import bt.C1202f;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import my.C7420h;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1426f;
import p079d0.C3675v;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p134f0.C4457d;
import p134f0.C4458e;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4461h;
import p160fy.C4916f;
import p160fy.C4920j;
import p160fy.C4921k;
import p160fy.C4922l;
import p160fy.C4923m;
import p160fy.C4935y;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: androidx.room.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0643g1 implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3177c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f3178d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f3179e;

    public C0643g1(InterfaceC4390k interfaceC4390k, Charset charset, C5470a c5470a, InterfaceC5753h0 interfaceC5753h0) {
        this.f3175a = 1;
        this.f3176b = interfaceC4390k;
        this.f3177c = charset;
        this.f3178d = c5470a;
        this.f3179e = interfaceC5753h0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public Object m2069a(InterfaceC4387j interfaceC4387j, Continuation continuation) {
        C4916f c4916f;
        if (continuation instanceof C4916f) {
            c4916f = (C4916f) continuation;
            int i11 = c4916f.f23371L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4916f.f23371L = i11 - Integer.MIN_VALUE;
            } else {
                c4916f = new C4916f(this, continuation);
            }
        } else {
            c4916f = new C4916f(this, continuation);
        }
        Object obj = c4916f.f23374s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4916f.f23371L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            Job job = (Job) this.f3177c;
            if (job != null && !job.mo2415a()) {
                throw job.mo2432t();
            }
            C7420h c7420h = (C7420h) this.f3176b;
            c4916f.f23372e = this;
            c4916f.f23373f = interfaceC4387j;
            c4916f.f23371L = 1;
            if (c7420h.m15946b(c4916f) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4387j = c4916f.f23373f;
            this = c4916f.f23372e;
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC0878d0.m2345C((InterfaceC4077z) this.f3178d, null, null, new C0154r0(interfaceC4387j, (C4935y) this.f3179e, (C7420h) this.f3176b, null, 20), 3);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (r1.mo2071h(r12, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if (r1.mo2071h(r12, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        return r4;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m2070b(int[] iArr, Continuation continuation) {
        C0640f1 c0640f1;
        String[] strArr = (String[]) this.f3178d;
        InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f3176b;
        C6415t c6415t = (C6415t) this.f3177c;
        if (continuation instanceof C0640f1) {
            c0640f1 = (C0640f1) continuation;
            int i11 = c0640f1.f3169H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0640f1.f3169H = i11 - Integer.MIN_VALUE;
            } else {
                c0640f1 = new C0640f1(this, continuation);
            }
        } else {
            c0640f1 = new C0640f1(this, continuation);
        }
        Object obj = c0640f1.f3171f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0640f1.f3169H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (c6415t.f28155a == null) {
                Set setM15683Q = AbstractC7329l.m15683Q(strArr);
                c0640f1.f3170e = iArr;
                c0640f1.f3169H = 1;
            } else {
                int[] iArr2 = (int[]) this.f3179e;
                ArrayList arrayList = new ArrayList();
                int length = strArr.length;
                int i13 = 0;
                int i14 = 0;
                while (i13 < length) {
                    String str = strArr[i13];
                    int i15 = i14 + 1;
                    Object obj2 = c6415t.f28155a;
                    if (obj2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    int i16 = iArr2[i14];
                    if (((int[]) obj2)[i16] != iArr[i16]) {
                        arrayList.add(str);
                    }
                    i13++;
                    i14 = i15;
                }
                if (!arrayList.isEmpty()) {
                    Set setM15711A0 = AbstractC7332o.m15711A0(arrayList);
                    c0640f1.f3170e = iArr;
                    c0640f1.f3169H = 2;
                }
            }
        } else {
            if (i12 != 1 && i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iArr = c0640f1.f3170e;
            AbstractC11267qe.m20542b(obj);
        }
        c6415t.f28155a = iArr;
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0129  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) throws Throwable {
        C0777b c0777b;
        InterfaceC4390k interfaceC4390k;
        C4921k c4921k;
        switch (this.f3175a) {
            case 0:
                return m2070b((int[]) obj, continuation);
            case 1:
                if (continuation instanceof C0777b) {
                    c0777b = (C0777b) continuation;
                    int i11 = c0777b.f3761f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0777b.f3761f = i11 - Integer.MIN_VALUE;
                    } else {
                        c0777b = new C0777b(this, continuation);
                    }
                } else {
                    c0777b = new C0777b(this, continuation);
                }
                Object obj2 = c0777b.f3760e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c0777b.f3761f;
                if (i12 != 0) {
                    if (i12 == 1) {
                        interfaceC4390k = c0777b.f3762s;
                        AbstractC11267qe.m20542b(obj2);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj2);
                    }
                    return Unit.f28134a;
                }
                AbstractC11267qe.m20542b(obj2);
                InterfaceC4390k interfaceC4390k2 = (InterfaceC4390k) this.f3176b;
                Charset charset = (Charset) this.f3177c;
                C5470a c5470a = (C5470a) this.f3178d;
                InterfaceC5753h0 interfaceC5753h0 = (InterfaceC5753h0) this.f3179e;
                c0777b.f3762s = interfaceC4390k2;
                c0777b.f3761f = 1;
                Object objM2905b = ((C1202f) obj).m2905b(charset, c5470a, interfaceC5753h0, c0777b);
                if (objM2905b == enumC9174a) {
                    return enumC9174a;
                }
                obj2 = objM2905b;
                interfaceC4390k = interfaceC4390k2;
                c0777b.f3762s = null;
                c0777b.f3761f = 2;
                if (interfaceC4390k.mo2071h(obj2, c0777b) == enumC9174a) {
                    return enumC9174a;
                }
                return Unit.f28134a;
            case 2:
                InterfaceC4461h interfaceC4461h = (InterfaceC4461h) obj;
                C6413r c6413r = (C6413r) this.f3178d;
                C6413r c6413r2 = (C6413r) this.f3176b;
                C6413r c6413r3 = (C6413r) this.f3177c;
                boolean z9 = true;
                if (interfaceC4461h instanceof C4464k) {
                    c6413r3.f28153a++;
                } else if ((interfaceC4461h instanceof C4465l) || (interfaceC4461h instanceof C4463j)) {
                    c6413r3.f28153a--;
                } else if (interfaceC4461h instanceof C4459f) {
                    c6413r2.f28153a++;
                } else if (interfaceC4461h instanceof C4460g) {
                    c6413r2.f28153a--;
                } else if (interfaceC4461h instanceof C4457d) {
                    c6413r.f28153a++;
                } else if (interfaceC4461h instanceof C4458e) {
                    c6413r.f28153a--;
                }
                int i13 = c6413r3.f28153a;
                boolean z11 = false;
                boolean z12 = i13 > 0;
                boolean z13 = c6413r2.f28153a > 0;
                boolean z14 = c6413r.f28153a > 0;
                C3675v c3675v = (C3675v) this.f3179e;
                if (c3675v.f19753V1 != z12) {
                    c3675v.f19753V1 = z12;
                    z11 = true;
                }
                if (c3675v.f19755h2 != z13) {
                    c3675v.f19755h2 = z13;
                    z11 = true;
                }
                if (c3675v.f19756i2 != z14) {
                    c3675v.f19756i2 = z14;
                } else {
                    z9 = z11;
                }
                if (z9) {
                    AbstractC1426f.m3129n(c3675v);
                }
                return Unit.f28134a;
            case 3:
                return m2069a((InterfaceC4387j) obj, continuation);
            default:
                if (continuation instanceof C4921k) {
                    c4921k = (C4921k) continuation;
                    int i14 = c4921k.f23385M;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c4921k.f23385M = i14 - Integer.MIN_VALUE;
                    } else {
                        c4921k = new C4921k(this, continuation);
                    }
                } else {
                    c4921k = new C4921k(this, continuation);
                }
                Object obj3 = c4921k.f23383H;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = c4921k.f23385M;
                if (i15 == 0) {
                    AbstractC11267qe.m20542b(obj3);
                    Job job = (Job) ((C6415t) this.f3177c).f28155a;
                    if (job != null) {
                        job.mo2419e(new C4923m("Child of the scoped flow was cancelled"));
                        c4921k.f23386e = this;
                        c4921k.f23387f = obj;
                        c4921k.f23388s = job;
                        c4921k.f23385M = 1;
                        if (job.mo2426l(c4921k) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c4921k.f23387f;
                    this = c4921k.f23386e;
                    AbstractC11267qe.m20542b(obj3);
                }
                ((C6415t) this.f3177c).f28155a = AbstractC0878d0.m2345C((CoroutineScope) this.f3178d, null, CoroutineStart.UNDISPATCHED, new C4920j((C4922l) this.f3179e, (InterfaceC4390k) this.f3176b, obj, null), 1);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C0643g1(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f3175a = i11;
        this.f3177c = obj;
        this.f3176b = obj2;
        this.f3178d = obj3;
        this.f3179e = obj4;
    }

    public C0643g1(C6415t c6415t, CoroutineScope coroutineScope, C4922l c4922l, InterfaceC4390k interfaceC4390k) {
        this.f3175a = 4;
        this.f3177c = c6415t;
        this.f3178d = coroutineScope;
        this.f3179e = c4922l;
        this.f3176b = interfaceC4390k;
    }
}
