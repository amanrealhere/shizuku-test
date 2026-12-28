package p564xv;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xv.m */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12120m extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C12120m f46056a = new C12120m(1, C12128u.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Field p3 = (Field) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return new C12128u(p3);
    }
}
