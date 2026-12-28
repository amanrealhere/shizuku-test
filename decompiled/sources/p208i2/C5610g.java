package p208i2;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: i2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5610g {

    /* JADX INFO: renamed from: a */
    public final AbstractC6406k f25587a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6406k f25588b;

    /* JADX WARN: Multi-variable type inference failed */
    public C5610g(Function0 function0, Function0 function1) {
        this.f25587a = (AbstractC6406k) function0;
        this.f25588b = (AbstractC6406k) function1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX INFO: renamed from: a */
    public final Function0 m13120a() {
        return this.f25588b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f25587a.invoke()).floatValue() + ", maxValue=" + ((Number) this.f25588b.invoke()).floatValue() + ", reverseScrolling=false)";
    }
}
