package androidx.room;

import androidx.fragment.app.C0436e0;
import aq.AbstractC0738h0;
import aq.C0726b0;
import aq.C0728c0;
import aq.C0730d0;
import aq.C0732e0;
import aq.C0734f0;
import aq.C0736g0;
import aq.C0753w;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.Attestation;
import g10.C5020e;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7325h0;
import np.C7612n0;
import nu.C7660j;
import p042c2.AbstractC1426f;
import p086d7.AbstractC3945c;
import p086d7.InterfaceC3948f;
import p131ey.C4367c0;
import p131ey.C4392k1;
import p131ey.C4398m1;
import p131ey.EnumC4380g1;
import p131ey.InterfaceC4390k;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4461h;
import p134f0.InterfaceC4466m;
import p160fy.C4910a;
import p187h7.C5349r;
import p299m1.C7064p;
import p363p0.AbstractC8090p;
import p363p0.AbstractC8094t;
import p363p0.C8075a;
import p363p0.C8080f;
import p363p0.C8086l;
import p363p0.C8088n;
import p382q0.C8462x2;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import ru.EnumC9174a;

/* JADX INFO: renamed from: androidx.room.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0665o implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3255b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3256c;

    public /* synthetic */ C0665o(int i11, Object obj, Object obj2) {
        this.f3254a = i11;
        this.f3255b = obj;
        this.f3256c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if (r1.m16139d(r2, "chat.completions", r4, r12, r6, r7, r8, r9) == r14) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c0, code lost:
    
        if (r1.m16137b(r12, r13, r9) == r14) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e7, code lost:
    
        if (r1.m16140e(r12, r9) == r14) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0118, code lost:
    
        if (r1.m16138c(r12, r0, r13, r9) == r14) goto L67;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m2077a(AbstractC0738h0 abstractC0738h0, Continuation continuation) {
        C0753w c0753w;
        Object objM20541a;
        Object objM20541a2;
        Object objM20541a3;
        Object objM20541a4;
        C7612n0 c7612n0 = (C7612n0) ((C0726b0) this.f3256c).f3521d;
        if (continuation instanceof C0753w) {
            c0753w = (C0753w) continuation;
            int i11 = c0753w.f3657s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0753w.f3657s = i11 - Integer.MIN_VALUE;
            } else {
                c0753w = new C0753w(this, continuation);
            }
        } else {
            c0753w = new C0753w(this, continuation);
        }
        C0753w c0753w2 = c0753w;
        Object obj = c0753w2.f3655e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0753w2.f3657s;
        Unit unit = Unit.f28134a;
        try {
            try {
                try {
                    try {
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj);
                            if (abstractC0738h0 instanceof C0734f0) {
                                String str = ((C0734f0) abstractC0738h0).f3536a;
                                String str2 = ((C0734f0) abstractC0738h0).f3537b;
                                String str3 = ((C0734f0) abstractC0738h0).f3538c;
                                boolean z9 = ((C0734f0) abstractC0738h0).f3539d;
                                Map map = ((C0734f0) abstractC0738h0).f3540e;
                                Map map2 = ((C0734f0) abstractC0738h0).f3541f;
                                c0753w2.f3657s = 1;
                            } else if (abstractC0738h0 instanceof C0732e0) {
                                String str4 = ((C0732e0) abstractC0738h0).f3533a;
                                Attestation attestation = ((C0732e0) abstractC0738h0).f3534b;
                                c0753w2.f3657s = 2;
                            } else if (abstractC0738h0 instanceof C0736g0) {
                                String str5 = ((C0736g0) abstractC0738h0).f3547a;
                                c0753w2.f3657s = 3;
                            } else {
                                if (!(abstractC0738h0 instanceof C0730d0)) {
                                    if (!(abstractC0738h0 instanceof C0728c0)) {
                                        throw new C0436e0(7);
                                    }
                                    ((C0728c0) abstractC0738h0).f3524a.m2418d0(unit);
                                    return unit;
                                }
                                String str6 = ((C0730d0) abstractC0738h0).f3528a;
                                String str7 = ((C0730d0) abstractC0738h0).f3529b;
                                Integer num = ((C0730d0) abstractC0738h0).f3530c;
                                c0753w2.f3657s = 4;
                            }
                            return enumC9174a;
                        }
                        if (i12 == 1) {
                            AbstractC11267qe.m20542b(obj);
                            objM20541a2 = unit;
                            Throwable thM14262a = Result.m14262a(objM20541a2);
                            if (thM14262a != null) {
                                AbstractC2834b.m8480A("Failed to record SPAC transparency report start: ", thM14262a.getMessage(), "Request", thM14262a);
                            }
                        } else if (i12 == 2) {
                            AbstractC11267qe.m20542b(obj);
                            objM20541a = unit;
                            Throwable thM14262a2 = Result.m14262a(objM20541a);
                            if (thM14262a2 != null) {
                                AbstractC2834b.m8480A("Failed to record served attestation: ", thM14262a2.getMessage(), "Request", thM14262a2);
                            }
                        } else if (i12 == 3) {
                            AbstractC11267qe.m20542b(obj);
                            objM20541a3 = unit;
                            Throwable thM14262a3 = Result.m14262a(objM20541a3);
                            if (thM14262a3 != null) {
                                AbstractC2834b.m8480A("Failed to record SPAC transparency report success: ", thM14262a3.getMessage(), "Request", thM14262a3);
                            }
                        } else {
                            if (i12 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj);
                            objM20541a4 = unit;
                            Throwable thM14262a4 = Result.m14262a(objM20541a4);
                            if (thM14262a4 != null) {
                                AbstractC2834b.m8480A("Failed to record SPAC transparency report failure: ", thM14262a4.getMessage(), "Request", thM14262a4);
                            }
                        }
                    } catch (Throwable th2) {
                        objM20541a4 = AbstractC11267qe.m20541a(th2);
                    }
                } catch (Throwable th3) {
                    objM20541a3 = AbstractC11267qe.m20541a(th3);
                }
            } catch (Throwable th4) {
                objM20541a2 = AbstractC11267qe.m20541a(th4);
            }
        } catch (Throwable th5) {
            objM20541a = AbstractC11267qe.m20541a(th5);
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public Object m2078b(int i11, Continuation continuation) {
        C4392k1 c4392k1;
        if (continuation instanceof C4392k1) {
            c4392k1 = (C4392k1) continuation;
            int i12 = c4392k1.f21821s;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c4392k1.f21821s = i12 - Integer.MIN_VALUE;
            } else {
                c4392k1 = new C4392k1(this, continuation);
            }
        } else {
            c4392k1 = new C4392k1(this, continuation);
        }
        Object obj = c4392k1.f21819e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c4392k1.f21821s;
        Unit unit = Unit.f28134a;
        if (i13 != 0) {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        if (i11 > 0) {
            Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f3256c;
            if (!ref$BooleanRef.f28135a) {
                ref$BooleanRef.f28135a = true;
                InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f3255b;
                EnumC4380g1 enumC4380g1 = EnumC4380g1.START;
                c4392k1.f21821s = 1;
                if (interfaceC4390k.mo2071h(enumC4380g1, c4392k1) == enumC9174a) {
                    return enumC9174a;
                }
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x0162  */
    /* JADX WARN: Code duplicated, block: B:82:0x0165  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        C0662n c0662n;
        C4367c0 c4367c0;
        switch (this.f3254a) {
            case 0:
                if (continuation instanceof C0662n) {
                    c0662n = (C0662n) continuation;
                    int i11 = c0662n.f3238f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0662n.f3238f = i11 - Integer.MIN_VALUE;
                    } else {
                        c0662n = new C0662n(this, continuation);
                    }
                } else {
                    c0662n = new C0662n(this, continuation);
                }
                Object obj2 = c0662n.f3237e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c0662n.f3238f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f3255b;
                    Set set = (Set) obj;
                    C7660j c7660j = new C7660j();
                    for (String str : (String[]) this.f3256c) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (AbstractC12172v.m21687h(str, (String) it.next(), true)) {
                                c7660j.add(str);
                            }
                        }
                    }
                    C7660j c7660jM15653a = AbstractC7325h0.m15653a(c7660j);
                    if (c7660jM15653a.f32106a.isEmpty()) {
                        c7660jM15653a = null;
                    }
                    if (c7660jM15653a != null) {
                        c0662n.f3238f = 1;
                        if (interfaceC4390k.mo2071h(c7660jM15653a, c0662n) == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return Unit.f28134a;
            case 1:
                return m2077a((AbstractC0738h0) obj, continuation);
            case 2:
                ((InterfaceC3948f) this.f3255b).mo2681b((C5349r) this.f3256c, (AbstractC3945c) obj);
                return Unit.f28134a;
            case 3:
                if (continuation instanceof C4367c0) {
                    c4367c0 = (C4367c0) continuation;
                    int i13 = c4367c0.f21759s;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c4367c0.f21759s = i13 - Integer.MIN_VALUE;
                    } else {
                        c4367c0 = new C4367c0(this, continuation);
                    }
                } else {
                    c4367c0 = new C4367c0(this, continuation);
                }
                Object objInvoke = c4367c0.f21758f;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c4367c0.f21759s;
                boolean z9 = true;
                if (i14 != 0) {
                    if (i14 == 1) {
                        obj = c4367c0.f21756L;
                        this = c4367c0.f21757e;
                        AbstractC11267qe.m20542b(objInvoke);
                    } else {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = c4367c0.f21757e;
                        AbstractC11267qe.m20542b(objInvoke);
                    }
                    if (z9) {
                        return Unit.f28134a;
                    }
                    throw new C4910a(this);
                }
                AbstractC11267qe.m20542b(objInvoke);
                C4398m1 c4398m1 = (C4398m1) this.f3256c;
                c4367c0.f21757e = this;
                c4367c0.f21756L = obj;
                c4367c0.f21759s = 1;
                objInvoke = c4398m1.invoke(obj, c4367c0);
                if (objInvoke == enumC9174a2) {
                    return enumC9174a2;
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    InterfaceC4390k interfaceC4390k2 = (InterfaceC4390k) this.f3255b;
                    c4367c0.f21757e = this;
                    c4367c0.f21756L = null;
                    c4367c0.f21759s = 2;
                    if (interfaceC4390k2.mo2071h(obj, c4367c0) == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    z9 = false;
                }
                if (z9) {
                    return Unit.f28134a;
                }
                throw new C4910a(this);
            case 4:
                return m2078b(((Number) obj).intValue(), continuation);
            case 5:
                InterfaceC4461h interfaceC4461h = (InterfaceC4461h) obj;
                C8075a c8075a = (C8075a) this.f3255b;
                if (interfaceC4461h instanceof C4464k) {
                    C4464k c4464k = (C4464k) interfaceC4461h;
                    C8086l c8086lM17178a = c8075a.f34143H;
                    if (c8086lM17178a == null) {
                        c8086lM17178a = AbstractC8094t.m17178a(c8075a.f34155s);
                        c8075a.f34143H = c8086lM17178a;
                    }
                    C8088n c8088nM17171a = c8086lM17178a.m17171a(c8075a);
                    c8088nM17171a.m17173b(c4464k, c8075a.f34151c, c8075a.f34146Q, c8075a.f34147X, ((C7064p) c8075a.f34153e.getValue()).f30212a, ((C8080f) c8075a.f34154f.getValue()).f34166d, c8075a.f34148Y);
                    c8075a.f34144L.setValue(c8088nM17171a);
                } else if (interfaceC4461h instanceof C4465l) {
                    C8088n c8088n = (C8088n) c8075a.f34144L.getValue();
                    if (c8088n != null) {
                        c8088n.m17175d();
                    }
                } else if (interfaceC4461h instanceof C4463j) {
                    C8088n c8088n2 = (C8088n) c8075a.f34144L.getValue();
                    if (c8088n2 != null) {
                        c8088n2.m17175d();
                    }
                } else {
                    c8075a.f34150b.m12457n(interfaceC4461h, (CoroutineScope) this.f3256c);
                }
                return Unit.f28134a;
            case 6:
                InterfaceC4461h interfaceC4461h2 = (InterfaceC4461h) obj;
                AbstractC8090p abstractC8090p = (AbstractC8090p) this.f3255b;
                if (!(interfaceC4461h2 instanceof InterfaceC4466m)) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.f3256c;
                    C5020e c5020e = abstractC8090p.f34207k2;
                    if (c5020e == null) {
                        c5020e = new C5020e(abstractC8090p.f34202V1, abstractC8090p.f34206j2);
                        AbstractC1426f.m3129n(abstractC8090p);
                        abstractC8090p.f34207k2 = c5020e;
                    }
                    c5020e.m12457n(interfaceC4461h2, coroutineScope);
                } else if (abstractC8090p.f34210n2) {
                    abstractC8090p.m17177x0((InterfaceC4466m) interfaceC4461h2);
                } else {
                    abstractC8090p.f34211o2.m22480a(interfaceC4461h2);
                }
                return Unit.f28134a;
            default:
                InterfaceC4461h interfaceC4461h3 = (InterfaceC4461h) obj;
                C6413r c6413r = (C6413r) this.f3255b;
                if (interfaceC4461h3 instanceof C4464k) {
                    c6413r.f28153a++;
                } else if ((interfaceC4461h3 instanceof C4465l) || (interfaceC4461h3 instanceof C4463j)) {
                    c6413r.f28153a--;
                }
                boolean z11 = c6413r.f28153a > 0;
                C8462x2 c8462x2 = (C8462x2) this.f3256c;
                if (c8462x2.f35899h2 != z11) {
                    c8462x2.f35899h2 = z11;
                    AbstractC1426f.m3130o(c8462x2);
                }
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C0665o(Serializable serializable, InterfaceC4390k interfaceC4390k, int i11) {
        this.f3254a = i11;
        this.f3256c = serializable;
        this.f3255b = interfaceC4390k;
    }
}
