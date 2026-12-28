package p080d1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p154fs.C4851f;

/* JADX INFO: renamed from: d1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3691b extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19794b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f19795c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3691b(int i11, Function1 function1) {
        super(1);
        this.f19794b = i11;
        this.f19795c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11;
        switch (this.f19794b) {
            case 0:
                C3707m c3707m = (C3707m) obj;
                synchronized (AbstractC3709o.f19855b) {
                    i11 = AbstractC3709o.f19857d;
                    AbstractC3709o.f19857d = i11 + 1;
                }
                return new C3701g(i11, c3707m, this.f19795c);
            default:
                C4851f install = (C4851f) obj;
                AbstractC6405j.m14278f(install, "$this$install");
                this.f19795c.invoke(install);
                return Unit.f28134a;
        }
    }
}
