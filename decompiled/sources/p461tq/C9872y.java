package p461tq;

import androidx.lifecycle.C0554o0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0919r;
import p021ay.C0921r1;
import p203hy.C5518c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C9872y {

    /* JADX INFO: renamed from: a */
    public final long f40489a;

    /* JADX INFO: renamed from: b */
    public final CoroutineScope f40490b;

    /* JADX INFO: renamed from: c */
    public final C7414b f40491c;

    /* JADX INFO: renamed from: d */
    public C0919r f40492d;

    /* JADX INFO: renamed from: e */
    public Long f40493e;

    public C9872y(long j11) {
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e));
        this.f40489a = j11;
        this.f40490b = c5518cM2361c;
        this.f40491c = new C7414b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m19081a(long j11, boolean z9, Function1 function1, AbstractC9529c abstractC9529c) {
        C9870x c9870x;
        C7414b c7414b;
        Function1 function2;
        Pair pair;
        if (abstractC9529c instanceof C9870x) {
            c9870x = (C9870x) abstractC9529c;
            int i11 = c9870x.f40483X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9870x.f40483X = i11 - Integer.MIN_VALUE;
            } else {
                c9870x = new C9870x(this, abstractC9529c);
            }
        } else {
            c9870x = new C9870x(this, abstractC9529c);
        }
        Object obj = c9870x.f40481M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9870x.f40483X;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                c9870x.f40484e = this;
                c9870x.f40485f = (AbstractC9534h) function1;
                c7414b = this.f40491c;
                c9870x.f40486s = c7414b;
                c9870x.f40479H = j11;
                c9870x.f40480L = z9;
                c9870x.f40483X = 1;
                function2 = function1;
                if (c7414b.mo14314a(c9870x) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            z9 = c9870x.f40480L;
            j11 = c9870x.f40479H;
            C7414b c7414b2 = c9870x.f40486s;
            Function1 function3 = (Function1) c9870x.f40485f;
            C9872y c9872y = c9870x.f40484e;
            AbstractC11267qe.m20542b(obj);
            c7414b = c7414b2;
            this = c9872y;
            function2 = function3;
            C0919r c0919r = this.f40492d;
            Long l11 = this.f40493e;
            if (c0919r != null) {
                pair = new Pair(c0919r, Boolean.FALSE);
            } else if (l11 == null || j11 - l11.longValue() >= this.f40489a) {
                C0919r c0919rM2360b = AbstractC0878d0.m2360b();
                this.f40492d = c0919rM2360b;
                this.f40493e = new Long(j11);
                pair = new Pair(c0919rM2360b, Boolean.TRUE);
            } else {
                pair = new Pair(null, Boolean.FALSE);
            }
            c7414b.mo14315d(null);
            CompletableDeferred completableDeferred = (CompletableDeferred) pair.f28131a;
            boolean zBooleanValue = ((Boolean) pair.f28132b).booleanValue();
            if (completableDeferred != null) {
                if (zBooleanValue) {
                    AbstractC0878d0.m2345C(this.f40490b, null, null, new C0554o0(function2, this, completableDeferred, (Continuation) null), 3);
                }
                if (z9) {
                    c9870x.f40484e = null;
                    c9870x.f40485f = null;
                    c9870x.f40486s = null;
                    c9870x.f40483X = 2;
                    if (completableDeferred.mo2387x(c9870x) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
            return unit;
        } catch (Throwable th2) {
            c7414b.mo14315d(null);
            throw th2;
        }
    }
}
