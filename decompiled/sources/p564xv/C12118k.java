package p564xv;

import java.lang.reflect.Constructor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xv.k */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12118k extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C12118k f46054a = new C12118k(1, C12125r.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Constructor p3 = (Constructor) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return new C12125r(p3);
    }
}
