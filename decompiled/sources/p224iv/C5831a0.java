package p224iv;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iv.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5831a0 extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C5831a0 f26351a = new C5831a0(1, AbstractC5841f0.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Type p3 = (Type) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return AbstractC5841f0.m13398a(p3);
    }
}
