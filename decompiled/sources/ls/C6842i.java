package ls;

import as.C0770b;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import ms.AbstractC7305b;
import p021ay.C0873b1;
import p021ay.C0891h1;
import p021ay.C0940y;
import p021ay.InterfaceC0922s;
import p076cs.AbstractC3533g;
import p154fs.AbstractC4876v;
import p154fs.InterfaceC4875u;
import p267ks.C6431d;
import p405qu.InterfaceC8701e;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11337ua;
import p619zr.C13177c;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ls.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6842i {

    /* JADX INFO: renamed from: a */
    public final C6431d f29792a;

    /* JADX INFO: renamed from: b */
    public final C13177c f29793b;

    public C6842i(C6431d c6431d, C13177c client) {
        Set setKeySet;
        AbstractC6405j.m14278f(client, "client");
        this.f29792a = c6431d;
        this.f29793b = client;
        Map map = (Map) c6431d.f28191f.m10777e(AbstractC3533g.f19323a);
        if (map == null || (setKeySet = map.keySet()) == null) {
            return;
        }
        ArrayList<InterfaceC4875u> arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (obj instanceof InterfaceC4875u) {
                arrayList.add(obj);
            }
        }
        for (InterfaceC4875u interfaceC4875u : arrayList) {
            if (AbstractC4876v.m12341b(this.f29793b, interfaceC4875u) == null) {
                throw new IllegalArgumentException(("Consider installing " + interfaceC4875u + " plugin because the request requires it to be installed").toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m15017a(AbstractC6835b abstractC6835b, AbstractC9529c abstractC9529c) {
        C6838e c6838e;
        if (abstractC9529c instanceof C6838e) {
            c6838e = (C6838e) abstractC9529c;
            int i11 = c6838e.f29780s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6838e.f29780s = i11 - Integer.MIN_VALUE;
            } else {
                c6838e = new C6838e(this, abstractC9529c);
            }
        } else {
            c6838e = new C6838e(this, abstractC9529c);
        }
        Object obj = c6838e.f29778e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6838e.f29780s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            InterfaceC8701e interfaceC8701eMo2090U = abstractC6835b.mo1514d().mo2090U(C0940y.f3999b);
            AbstractC6405j.m14275c(interfaceC8701eMo2090U);
            Job job = (InterfaceC0922s) interfaceC8701eMo2090U;
            ((C0873b1) job).m2335q0();
            try {
                AbstractC11337ua.m20579a(abstractC6835b.mo2304c());
            } catch (Throwable unused) {
            }
            c6838e.f29780s = 1;
            if (((C0891h1) job).mo2426l(c6838e) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4 A[Catch: CancellationException -> 0x00a5, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00a5, blocks: (B:17:0x0039, B:49:0x00a4, B:20:0x0040, B:40:0x0085, B:46:0x0097, B:29:0x005e, B:35:0x0072, B:32:0x0065), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m15018b(C6840g c6840g, AbstractC9529c abstractC9529c) throws Throwable {
        C6839f c6839f;
        Function2 function2;
        AbstractC6835b abstractC6835b;
        Throwable th2;
        C6842i c6842i;
        AbstractC6835b abstractC6835b2;
        Throwable th3;
        if (abstractC9529c instanceof C6839f) {
            c6839f = (C6839f) abstractC9529c;
            int i11 = c6839f.f29782L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6839f.f29782L = i11 - Integer.MIN_VALUE;
            } else {
                c6839f = new C6839f(this, abstractC9529c);
            }
        } else {
            c6839f = new C6839f(this, abstractC9529c);
        }
        Object objM15019c = c6839f.f29785s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6839f.f29782L;
        try {
            try {
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objM15019c);
                    c6839f.f29783e = this;
                    c6839f.f29784f = c6840g;
                    c6839f.f29782L = 1;
                    objM15019c = m15019c(c6839f);
                    function2 = c6840g;
                    if (objM15019c == enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i12 == 1) {
                    Function2 function3 = (Function2) c6839f.f29784f;
                    this = (C6842i) c6839f.f29783e;
                    AbstractC11267qe.m20542b(objM15019c);
                    function2 = function3;
                } else {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            Object obj = c6839f.f29783e;
                            AbstractC11267qe.m20542b(objM15019c);
                            return obj;
                        }
                        if (i12 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th4 = (Throwable) c6839f.f29783e;
                        AbstractC11267qe.m20542b(objM15019c);
                        throw th4;
                    }
                    abstractC6835b2 = (AbstractC6835b) c6839f.f29784f;
                    c6842i = (C6842i) c6839f.f29783e;
                    try {
                        AbstractC11267qe.m20542b(objM15019c);
                        c6839f.f29783e = objM15019c;
                        c6839f.f29784f = null;
                        c6839f.f29782L = 3;
                        if (c6842i.m15017a(abstractC6835b2, c6839f) != enumC9174a) {
                            return enumC9174a;
                        }
                        return objM15019c;
                    } catch (Throwable th5) {
                        th2 = th5;
                        abstractC6835b = abstractC6835b2;
                        th3 = th2;
                        c6839f.f29783e = th3;
                        c6839f.f29784f = null;
                        c6839f.f29782L = 4;
                        if (c6842i.m15017a(abstractC6835b, c6839f) != enumC9174a) {
                            throw th3;
                        }
                    }
                }
                c6839f.f29783e = this;
                c6839f.f29784f = abstractC6835b;
                c6839f.f29782L = 2;
                Object objInvoke = function2.invoke(abstractC6835b, c6839f);
                if (objInvoke != enumC9174a) {
                    c6842i = this;
                    abstractC6835b2 = abstractC6835b;
                    objM15019c = objInvoke;
                    c6839f.f29783e = objM15019c;
                    c6839f.f29784f = null;
                    c6839f.f29782L = 3;
                    if (c6842i.m15017a(abstractC6835b2, c6839f) != enumC9174a) {
                        return objM15019c;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                c6842i = this;
                th3 = th2;
                c6839f.f29783e = th3;
                c6839f.f29784f = null;
                c6839f.f29782L = 4;
                if (c6842i.m15017a(abstractC6835b, c6839f) != enumC9174a) {
                    throw th3;
                }
            }
            abstractC6835b = (AbstractC6835b) objM15019c;
            return enumC9174a;
        } catch (CancellationException e2) {
            throw AbstractC7305b.m15621b(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m15019c(AbstractC9529c abstractC9529c) throws Throwable {
        C6841h c6841h;
        if (abstractC9529c instanceof C6841h) {
            c6841h = (C6841h) abstractC9529c;
            int i11 = c6841h.f29791s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6841h.f29791s = i11 - Integer.MIN_VALUE;
            } else {
                c6841h = new C6841h(this, abstractC9529c);
            }
        } else {
            c6841h = new C6841h(this, abstractC9529c);
        }
        Object objM22663a = c6841h.f29789e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6841h.f29791s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM22663a);
                C6431d c6431d = new C6431d();
                c6431d.m14318d(this.f29792a);
                C13177c c13177c = this.f29793b;
                c6841h.f29791s = 1;
                objM22663a = c13177c.m22663a(c6431d, c6841h);
                if (objM22663a == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM22663a);
            }
            return ((C0770b) objM22663a).m2298e();
        } catch (CancellationException e2) {
            throw AbstractC7305b.m15621b(e2);
        }
    }

    public final String toString() {
        return "HttpStatement[" + this.f29792a.f28186a + ']';
    }
}
