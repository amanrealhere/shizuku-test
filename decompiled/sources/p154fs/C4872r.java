package p154fs;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import ls.AbstractC6835b;
import p077ct.C3540a;
import p267ks.InterfaceC6429b;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4872r {

    /* JADX INFO: renamed from: d */
    public static final C4841a f23273d = new C4841a(2);

    /* JADX INFO: renamed from: e */
    public static final C3540a f23274e = new C3540a("HttpResponseValidator");

    /* JADX INFO: renamed from: a */
    public final List f23275a;

    /* JADX INFO: renamed from: b */
    public final List f23276b;

    /* JADX INFO: renamed from: c */
    public final boolean f23277c;

    public C4872r(List list, List list2, boolean z9) {
        this.f23275a = list;
        this.f23276b = list2;
        this.f23277c = z9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final void m12338a(C4872r c4872r, Throwable th2, InterfaceC6429b interfaceC6429b, AbstractC9529c abstractC9529c) {
        C4870p c4870p;
        Iterator it;
        c4872r.getClass();
        if (abstractC9529c instanceof C4870p) {
            c4870p = (C4870p) abstractC9529c;
            int i11 = c4870p.f23267s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4870p.f23267s = i11 - Integer.MIN_VALUE;
            } else {
                c4870p = new C4870p(c4872r, abstractC9529c);
            }
        } else {
            c4870p = new C4870p(c4872r, abstractC9529c);
        }
        Object obj = c4870p.f23265e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4870p.f23267s;
        if (i12 != 0) {
            it = null;
            if (i12 != 1 && i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        } else {
            AbstractC11267qe.m20542b(obj);
            AbstractC4874t.f23282a.mo12798d("Processing exception " + th2 + " for request " + interfaceC6429b.mo2302s());
            it = c4872r.f23276b.iterator();
        }
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m12339b(C4872r c4872r, AbstractC6835b abstractC6835b, AbstractC9529c abstractC9529c) {
        C4871q c4871q;
        Iterator it;
        c4872r.getClass();
        if (abstractC9529c instanceof C4871q) {
            c4871q = (C4871q) abstractC9529c;
            int i11 = c4871q.f23269L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4871q.f23269L = i11 - Integer.MIN_VALUE;
            } else {
                c4871q = new C4871q(c4872r, abstractC9529c);
            }
        } else {
            c4871q = new C4871q(c4872r, abstractC9529c);
        }
        Object obj = c4871q.f23272s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4871q.f23269L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC4874t.f23282a.mo12798d("Validating response for request " + abstractC6835b.mo2303b().m2297c().mo2302s());
            it = c4872r.f23275a.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = c4871q.f23271f;
            abstractC6835b = c4871q.f23270e;
            AbstractC11267qe.m20542b(obj);
        }
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            c4871q.f23270e = abstractC6835b;
            c4871q.f23271f = it;
            c4871q.f23269L = 1;
            if (function2.invoke(abstractC6835b, c4871q) == enumC9174a) {
                return enumC9174a;
            }
        }
        return Unit.f28134a;
    }
}
