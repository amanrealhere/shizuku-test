package p292lp;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lp.i */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6806i extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C6806i f29627a = new C6806i(1, AbstractC6808j.class, "isRetryableServiceEndpointFailure", "isRetryableServiceEndpointFailure(Ljava/lang/Throwable;)Z", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable p3 = (Throwable) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return Boolean.valueOf(AbstractC6808j.m14989c(p3));
    }
}
