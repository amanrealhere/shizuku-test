package gt;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gt.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5163e implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final Object f24158a;

    public AbstractC5163e(Object context) {
        AbstractC6405j.m14278f(context, "context");
        this.f24158a = context;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo12618a(Object obj, AbstractC9529c abstractC9529c);

    /* JADX INFO: renamed from: b */
    public abstract Object mo12619b();

    /* JADX INFO: renamed from: c */
    public abstract Object mo12620c(Continuation continuation);

    /* JADX INFO: renamed from: e */
    public abstract Object mo12621e(Object obj, Continuation continuation);
}
