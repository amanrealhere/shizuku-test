package p522w9;

import kotlin.jvm.functions.Function0;
import lv.C6889c2;
import p432rv.InterfaceC9190d;

/* JADX INFO: renamed from: w9.we */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11377we {
    /* JADX INFO: renamed from: a */
    public static C6889c2 m20634a(InterfaceC9190d interfaceC9190d, Function0 function0) {
        if (function0 != null) {
            return new C6889c2(interfaceC9190d, function0);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }
}
