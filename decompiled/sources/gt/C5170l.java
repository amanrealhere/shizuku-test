package gt;

import io.ktor.utils.p222io.AbstractC5805q0;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gt.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5170l extends AbstractC5163e {

    /* JADX INFO: renamed from: b */
    public final List f24167b;

    /* JADX INFO: renamed from: c */
    public final C5169k f24168c;

    /* JADX INFO: renamed from: d */
    public Object f24169d;

    /* JADX INFO: renamed from: e */
    public final Continuation[] f24170e;

    /* JADX INFO: renamed from: f */
    public int f24171f;

    /* JADX INFO: renamed from: s */
    public int f24172s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5170l(Object initial, Object context, List blocks) {
        super(context);
        AbstractC6405j.m14278f(initial, "initial");
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(blocks, "blocks");
        this.f24167b = blocks;
        this.f24168c = new C5169k(this);
        this.f24169d = initial;
        this.f24170e = new Continuation[blocks.size()];
        this.f24171f = -1;
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: a */
    public final Object mo12618a(Object obj, AbstractC9529c abstractC9529c) {
        this.f24172s = 0;
        if (this.f24167b.size() == 0) {
            return obj;
        }
        AbstractC6405j.m14278f(obj, "<set-?>");
        this.f24169d = obj;
        if (this.f24171f < 0) {
            return mo12620c(abstractC9529c);
        }
        throw new IllegalStateException("Already started");
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: b */
    public final Object mo12619b() {
        return this.f24169d;
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: c */
    public final Object mo12620c(Continuation frame) {
        Object obj;
        if (this.f24172s == this.f24167b.size()) {
            obj = this.f24169d;
        } else {
            Continuation continuationM20977b = AbstractC11698d8.m20977b(frame);
            int i11 = this.f24171f + 1;
            this.f24171f = i11;
            Continuation[] continuationArr = this.f24170e;
            continuationArr[i11] = continuationM20977b;
            if (m12630f(true)) {
                int i12 = this.f24171f;
                if (i12 < 0) {
                    throw new IllegalStateException("No more continuations to resume");
                }
                this.f24171f = i12 - 1;
                continuationArr[i12] = null;
                obj = this.f24169d;
            } else {
                obj = EnumC9174a.COROUTINE_SUSPENDED;
            }
        }
        if (obj == EnumC9174a.COROUTINE_SUSPENDED) {
            AbstractC6405j.m14278f(frame, "frame");
        }
        return obj;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f24168c.getContext();
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: e */
    public final Object mo12621e(Object obj, Continuation continuation) {
        AbstractC6405j.m14278f(obj, "<set-?>");
        this.f24169d = obj;
        return mo12620c(continuation);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12630f(boolean z9) {
        int i11;
        List list;
        do {
            i11 = this.f24172s;
            list = this.f24167b;
            if (i11 == list.size()) {
                if (z9) {
                    return true;
                }
                m12631g(this.f24169d);
                return false;
            }
            this.f24172s = i11 + 1;
            try {
            } catch (Throwable th2) {
                m12631g(AbstractC11267qe.m20541a(th2));
                return false;
            }
        } while (((Function3) list.get(i11)).invoke(this, this.f24169d, this.f24168c) != EnumC9174a.COROUTINE_SUSPENDED);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m12631g(Object obj) {
        Throwable thM13380b;
        int i11 = this.f24171f;
        if (i11 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation[] continuationArr = this.f24170e;
        Continuation continuation = continuationArr[i11];
        AbstractC6405j.m14275c(continuation);
        int i12 = this.f24171f;
        this.f24171f = i12 - 1;
        continuationArr[i12] = null;
        if (!(obj instanceof C6864m)) {
            continuation.resumeWith(obj);
            return;
        }
        Throwable thM14262a = Result.m14262a(obj);
        AbstractC6405j.m14275c(thM14262a);
        try {
            Throwable cause = thM14262a.getCause();
            if (cause != null && !AbstractC6405j.m14274b(thM14262a.getCause(), cause) && (thM13380b = AbstractC5805q0.m13380b(thM14262a, cause)) != null) {
                thM13380b.setStackTrace(thM14262a.getStackTrace());
                thM14262a = thM13380b;
            }
        } catch (Throwable unused) {
        }
        continuation.resumeWith(AbstractC11267qe.m20541a(thM14262a));
    }
}
