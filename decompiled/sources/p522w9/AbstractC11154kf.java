package p522w9;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p203hy.C5518c;
import p305m7.C7224m;
import p569y.InterfaceC12187a;
import p602z2.C12978n;
import p602z2.C12979o;

/* JADX INFO: renamed from: w9.kf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11154kf {
    /* JADX INFO: renamed from: a */
    public static final C12978n m20447a(C12978n c12978n, InterfaceC12187a transformation, Executor executor) {
        AbstractC6405j.m14278f(transformation, "transformation");
        AbstractC6405j.m14278f(executor, "executor");
        C5518c c5518c = C12979o.f47982a;
        return C12979o.m22517a(AbstractC0878d0.m2376r(executor), false, new C7224m(transformation, c12978n, null, 0));
    }
}
