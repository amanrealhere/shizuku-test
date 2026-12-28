package p080d1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3689a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f19791c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function1 f19792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3689a(int i11, Function1 function1, Function1 function2) {
        super(1);
        this.f19790b = i11;
        this.f19791c = function1;
        this.f19792d = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11;
        switch (this.f19790b) {
            case 0:
                C3707m c3707m = (C3707m) obj;
                synchronized (AbstractC3709o.f19855b) {
                    i11 = AbstractC3709o.f19857d;
                    AbstractC3709o.f19857d = i11 + 1;
                }
                return new C3695d(i11, c3707m, this.f19791c, this.f19792d);
            case 1:
                this.f19791c.invoke(obj);
                this.f19792d.invoke(obj);
                return Unit.f28134a;
            case 2:
                this.f19791c.invoke(obj);
                this.f19792d.invoke(obj);
                return Unit.f28134a;
            default:
                AbstractC6405j.m14278f(obj, "$this$null");
                Function1 function1 = this.f19791c;
                if (function1 != null) {
                    function1.invoke(obj);
                }
                this.f19792d.invoke(obj);
                return Unit.f28134a;
        }
    }
}
