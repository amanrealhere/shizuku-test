package p040c0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.C3707m;

/* JADX INFO: renamed from: c0.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1298q0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5376b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC6406k f5377c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1298q0(int i11, Function1 function1) {
        super(1);
        this.f5376b = i11;
        switch (i11) {
            case 1:
                this.f5377c = (AbstractC6406k) function1;
                super(1);
                break;
            default:
                this.f5377c = (AbstractC6406k) function1;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5376b) {
            case 0:
                return this.f5377c.invoke(Long.valueOf(((Number) obj).longValue()));
            case 1:
                AbstractC3702h abstractC3702h = (AbstractC3702h) this.f5377c.invoke((C3707m) obj);
                synchronized (AbstractC3709o.f19855b) {
                    AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(abstractC3702h.mo10943d());
                }
                return abstractC3702h;
            default:
                return this.f5377c.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1298q0(Function0 function0) {
        super(1);
        this.f5376b = 2;
        this.f5377c = (AbstractC6406k) function0;
    }
}
