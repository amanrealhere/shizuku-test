package p564xv;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xv.n */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12121n extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C12121n f46057a = new C12121n(1, C12131x.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Method p3 = (Method) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return new C12131x(p3);
    }
}
