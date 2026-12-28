package p522w9;

import aq.C0741k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C6415t;
import p233j4.C6051e;
import p233j4.C6065k;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.ob */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11226ob {
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    public static final Object m20515a(List list, C6065k c6065k, AbstractC9529c abstractC9529c) throws Throwable {
        C6051e c6051e;
        List list2;
        C6415t c6415t;
        Iterator it;
        Throwable th2;
        Function1 function1;
        if (abstractC9529c instanceof C6051e) {
            c6051e = (C6051e) abstractC9529c;
            int i11 = c6051e.f27013H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6051e.f27013H = i11 - Integer.MIN_VALUE;
            } else {
                c6051e = new C6051e(abstractC9529c);
            }
        } else {
            c6051e = new C6051e(abstractC9529c);
        }
        Object obj = c6051e.f27016s;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6051e.f27013H;
        if (i12 != 0) {
            if (i12 == 1) {
                list2 = (List) c6051e.f27014e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c6051e.f27015f;
                c6415t = (C6415t) c6051e.f27014e;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th3) {
                    Object obj3 = c6415t.f28155a;
                    if (obj3 == null) {
                        c6415t.f28155a = th3;
                    } else {
                        AbstractC11229oe.m20518a((Throwable) obj3, th3);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                c6051e.f27014e = c6415t;
                c6051e.f27015f = it;
                c6051e.f27013H = 2;
                if (function1.invoke(c6051e) == obj2) {
                    return obj2;
                }
            }
            th2 = (Throwable) c6415t.f28155a;
            if (th2 == null) {
                return Unit.f28134a;
            }
            throw th2;
        }
        AbstractC11267qe.m20542b(obj);
        ArrayList arrayList = new ArrayList();
        C0741k c0741k = new C0741k(list, arrayList, null);
        c6051e.f27014e = arrayList;
        c6051e.f27013H = 1;
        if (c6065k.m13862a(c0741k, c6051e) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        c6415t = new C6415t();
        it = list2.iterator();
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            c6051e.f27014e = c6415t;
            c6051e.f27015f = it;
            c6051e.f27013H = 2;
            if (function1.invoke(c6051e) == obj2) {
                return obj2;
            }
        }
        th2 = (Throwable) c6415t.f28155a;
        if (th2 == null) {
            return Unit.f28134a;
        }
        throw th2;
    }
}
