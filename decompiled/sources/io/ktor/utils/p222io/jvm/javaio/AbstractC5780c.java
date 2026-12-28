package io.ktor.utils.p222io.jvm.javaio;

import androidx.fragment.app.C0436e0;
import h50.InterfaceC5323a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0926t0;
import p021ay.AbstractC0927t1;
import p021ay.InterfaceC0905m0;
import p023b0.C0960d;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5780c {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26162f = AtomicReferenceFieldUpdater.newUpdater(AbstractC5780c.class, Object.class, "state");

    /* JADX INFO: renamed from: a */
    public final Job f26163a;

    /* JADX INFO: renamed from: b */
    public final C5779b f26164b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0905m0 f26165c;

    /* JADX INFO: renamed from: d */
    public int f26166d;

    /* JADX INFO: renamed from: e */
    public int f26167e;
    volatile /* synthetic */ int result;
    volatile /* synthetic */ Object state;

    public AbstractC5780c(Job job) {
        this.f26163a = job;
        C5779b c5779b = new C5779b(this);
        this.f26164b = c5779b;
        this.state = this;
        this.result = 0;
        Continuation continuation = null;
        this.f26165c = job != null ? job.mo2405J(new C0960d(28, this)) : null;
        C5778a c5778a = new C5778a(this, continuation, 0);
        AbstractC6419x.m14300e(1, c5778a);
        c5778a.invoke(c5779b);
        if (this.state == this) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC9174a m13373a(AbstractC5780c abstractC5780c, AbstractC9529c abstractC9529c) {
        Object obj;
        Continuation continuationM20977b;
        Object obj2 = null;
        while (true) {
            Object obj3 = abstractC5780c.state;
            if (obj3 instanceof Thread) {
                continuationM20977b = AbstractC11698d8.m20977b(abstractC9529c);
                obj = obj3;
            } else {
                if (!AbstractC6405j.m14274b(obj3, abstractC5780c)) {
                    throw new IllegalStateException("Already suspended or in finished state");
                }
                obj = obj2;
                continuationM20977b = AbstractC11698d8.m20977b(abstractC9529c);
            }
            if (f26162f.compareAndSet(abstractC5780c, obj3, continuationM20977b)) {
                if (obj != null) {
                    InterfaceC5789l interfaceC5789l = (InterfaceC5789l) AbstractC5790m.f26192a.get();
                    if (interfaceC5789l == null) {
                        interfaceC5789l = C5783f.f26172b;
                    }
                    interfaceC5789l.mo13378b(obj);
                }
                return EnumC9174a.COROUTINE_SUSPENDED;
            }
            obj2 = obj;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo13374b(AbstractC9529c abstractC9529c);

    /* JADX INFO: renamed from: c */
    public final int m13375c(int i11, int i12, byte[] bArr) {
        this.f26166d = i11;
        this.f26167e = i12;
        return m13376d(bArr);
    }

    /* JADX INFO: renamed from: d */
    public final int m13376d(Object jobToken) throws Throwable {
        Object obj;
        Object c0436e0;
        C5783f c5783f = C5783f.f26172b;
        AbstractC6405j.m14278f(jobToken, "jobToken");
        Thread thread = Thread.currentThread();
        Continuation continuation = null;
        do {
            obj = this.state;
            if (obj instanceof Continuation) {
                continuation = (Continuation) obj;
                c0436e0 = thread;
            } else {
                if (obj instanceof Unit) {
                    return this.result;
                }
                if (obj instanceof Throwable) {
                    throw ((Throwable) obj);
                }
                if (obj instanceof Thread) {
                    throw new IllegalStateException("There is already thread owning adapter");
                }
                if (AbstractC6405j.m14274b(obj, this)) {
                    throw new IllegalStateException("Not yet started");
                }
                c0436e0 = new C0436e0(7);
            }
            AbstractC6405j.m14277e(c0436e0, "when (value) {\n         …Exception()\n            }");
        } while (!f26162f.compareAndSet(this, obj, c0436e0));
        AbstractC6405j.m14275c(continuation);
        continuation.resumeWith(jobToken);
        AbstractC6405j.m14277e(thread, "thread");
        if (this.state == thread) {
            InterfaceC5789l interfaceC5789l = (InterfaceC5789l) AbstractC5790m.f26192a.get();
            if (interfaceC5789l == null) {
                interfaceC5789l = c5783f;
            }
            if (interfaceC5789l == C5783f.f26173c) {
                ((InterfaceC5323a) AbstractC5782e.f26169a.getValue()).mo12797c("Blocking network thread detected. \nIt can possible lead to a performance decline or even a deadlock.\nPlease make sure you're using blocking IO primitives like InputStream and OutputStream only in \nthe context of Dispatchers.IO:\n```\nwithContext(Dispatchers.IO) {\n    myInputStream.read()\n}\n```");
            }
            while (true) {
                AbstractC0926t0 abstractC0926t0 = (AbstractC0926t0) AbstractC0927t1.f3983a.get();
                long jMo2474m0 = abstractC0926t0 != null ? abstractC0926t0.mo2474m0() : Long.MAX_VALUE;
                if (this.state != thread) {
                    break;
                }
                if (jMo2474m0 > 0) {
                    InterfaceC5789l interfaceC5789l2 = (InterfaceC5789l) AbstractC5790m.f26192a.get();
                    if (interfaceC5789l2 == null) {
                        interfaceC5789l2 = c5783f;
                    }
                    interfaceC5789l2.mo13377a(jMo2474m0);
                }
            }
        }
        Object obj2 = this.state;
        if (obj2 instanceof Throwable) {
            throw ((Throwable) obj2);
        }
        return this.result;
    }
}
