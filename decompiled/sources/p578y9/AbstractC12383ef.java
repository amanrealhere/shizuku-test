package p578y9;

import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import p602z2.C12975k;

/* JADX INFO: renamed from: y9.ef */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12383ef {
    /* JADX INFO: renamed from: a */
    public static final C12975k m21905a(Executor executor, String str, Function0 function0) {
        AbstractC6405j.m14278f(executor, "<this>");
        return AbstractC12723xe.m22240a(new C3058g(executor, str, function0, 12));
    }

    /* JADX INFO: renamed from: b */
    public static C12975k m21906b(CoroutineContext context, Function2 function2) {
        CoroutineStart start = CoroutineStart.DEFAULT;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(start, "start");
        return AbstractC12723xe.m22240a(new C3058g(context, start, function2));
    }
}
