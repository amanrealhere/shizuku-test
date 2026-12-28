package lv;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: lv.c2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6889c2 implements Function0 {

    /* JADX INFO: renamed from: c */
    public static final C6893d2 f29892c = new C6893d2();

    /* JADX INFO: renamed from: a */
    public final Function0 f29893a;

    /* JADX INFO: renamed from: b */
    public volatile SoftReference f29894b;

    public C6889c2(Object obj, Function0 function0) {
        if (function0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        this.f29894b = null;
        this.f29893a = function0;
        if (obj != null) {
            this.f29894b = new SoftReference(obj);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Object obj2 = f29892c;
        SoftReference softReference = this.f29894b;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.f29893a.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.f29894b = new SoftReference(obj2);
        return objInvoke;
    }
}
