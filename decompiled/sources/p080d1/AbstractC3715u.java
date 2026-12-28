package p080d1;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p450t0.C9629d;

/* JADX INFO: renamed from: d1.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3715u {

    /* JADX INFO: renamed from: a */
    public static final Object f19874a = new Object();

    /* JADX INFO: renamed from: a */
    public static final void m10989a(int i11, int i12) {
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException("index (" + i11 + ") is out of bound of [0, " + i12 + ')');
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m10990b(int i11, int[] iArr) {
        int length = iArr.length - 1;
        int i12 = 0;
        while (i12 <= length) {
            int i13 = (i12 + length) >>> 1;
            int i14 = iArr[i13];
            if (i11 > i14) {
                i12 = i13 + 1;
            } else {
                if (i11 >= i14) {
                    return i13;
                }
                length = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC3702h m10991c() {
        return (AbstractC3702h) AbstractC3709o.f19854a.m15563p();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC3702h m10992d(AbstractC3702h abstractC3702h) {
        if (abstractC3702h instanceof C3698e0) {
            C3698e0 c3698e0 = (C3698e0) abstractC3702h;
            if (c3698e0.f19821t == C9629d.m18781v()) {
                c3698e0.f19819r = null;
                return abstractC3702h;
            }
        }
        if (abstractC3702h instanceof C3700f0) {
            C3700f0 c3700f0 = (C3700f0) abstractC3702h;
            if (c3700f0.f19827h == C9629d.m18781v()) {
                c3700f0.f19826g = null;
                return abstractC3702h;
            }
        }
        AbstractC3702h abstractC3702hM10967h = AbstractC3709o.m10967h(abstractC3702h, null, false);
        abstractC3702hM10967h.m10950j();
        return abstractC3702hM10967h;
    }

    /* JADX INFO: renamed from: e */
    public static Object m10993e(Function1 function1, Function0 function0) {
        AbstractC3702h c3698e0;
        if (function1 == null) {
            return function0.invoke();
        }
        AbstractC3702h abstractC3702h = (AbstractC3702h) AbstractC3709o.f19854a.m15563p();
        if (abstractC3702h instanceof C3698e0) {
            C3698e0 c3698e1 = (C3698e0) abstractC3702h;
            if (c3698e1.f19821t == C9629d.m18781v()) {
                Function1 function2 = c3698e1.f19819r;
                Function1 function3 = c3698e1.f19820s;
                try {
                    ((C3698e0) abstractC3702h).f19819r = AbstractC3709o.m10971l(function1, function2, true);
                    ((C3698e0) abstractC3702h).f19820s = function3;
                    return function0.invoke();
                } finally {
                    c3698e1.f19819r = function2;
                    c3698e1.f19820s = function3;
                }
            }
        }
        if (abstractC3702h == null || (abstractC3702h instanceof C3695d)) {
            c3698e0 = new C3698e0(abstractC3702h instanceof C3695d ? (C3695d) abstractC3702h : null, function1, null, true, false);
        } else {
            if (function1 == null) {
                return function0.invoke();
            }
            c3698e0 = abstractC3702h.mo10925t(function1);
        }
        try {
            AbstractC3702h abstractC3702hM10950j = c3698e0.m10950j();
            try {
                Object objInvoke = function0.invoke();
                AbstractC3702h.m10948p(abstractC3702hM10950j);
                c3698e0.mo10921c();
                return objInvoke;
            } catch (Throwable th2) {
                AbstractC3702h.m10948p(abstractC3702hM10950j);
                throw th2;
            }
        } catch (Throwable th3) {
            c3698e0.mo10921c();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m10994f(AbstractC3702h abstractC3702h, AbstractC3702h abstractC3702h2, Function1 function1) {
        if (abstractC3702h != abstractC3702h2) {
            abstractC3702h2.getClass();
            AbstractC3702h.m10948p(abstractC3702h);
            abstractC3702h2.mo10921c();
        } else if (abstractC3702h instanceof C3698e0) {
            ((C3698e0) abstractC3702h).f19819r = function1;
        } else if (abstractC3702h instanceof C3700f0) {
            ((C3700f0) abstractC3702h).f19826g = function1;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC3702h).toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m10995g() {
        throw new UnsupportedOperationException();
    }
}
