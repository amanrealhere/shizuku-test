package p564xv;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p489uw.C10473f;

/* JADX INFO: renamed from: xv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12107c implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C12107c f46031b = new C12107c(0);

    /* JADX INFO: renamed from: c */
    public static final C12107c f46032c = new C12107c(1);

    /* JADX INFO: renamed from: d */
    public static final C12107c f46033d = new C12107c(2);

    /* JADX INFO: renamed from: e */
    public static final C12107c f46034e = new C12107c(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46035a;

    public /* synthetic */ C12107c(int i11) {
        this.f46035a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f46035a) {
            case 0:
                ParameterizedType it = (ParameterizedType) obj;
                List list = AbstractC12109d.f46037a;
                AbstractC6405j.m14278f(it, "it");
                Type ownerType = it.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 1:
                ParameterizedType it2 = (ParameterizedType) obj;
                List list2 = AbstractC12109d.f46037a;
                AbstractC6405j.m14278f(it2, "it");
                Type[] actualTypeArguments = it2.getActualTypeArguments();
                AbstractC6405j.m14277e(actualTypeArguments, "getActualTypeArguments(...)");
                return AbstractC7329l.m15687d(actualTypeArguments);
            case 2:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            default:
                String simpleName = ((Class) obj).getSimpleName();
                if (!C10473f.m19774f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return C10473f.m19773e(simpleName);
                }
                return null;
        }
    }
}
