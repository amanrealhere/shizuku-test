package p224iv;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iv.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5839e0 extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C5839e0 f26357a = new C5839e0(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Class p3 = (Class) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return p3.getComponentType();
    }
}
