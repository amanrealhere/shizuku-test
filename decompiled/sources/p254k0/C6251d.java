package p254k0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: k0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6251d extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f27696b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f27697c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6251d(Function1 function1, boolean z9) {
        super(0);
        this.f27696b = function1;
        this.f27697c = z9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f27696b.invoke(Boolean.valueOf(!this.f27697c));
        return Unit.f28134a;
    }
}
