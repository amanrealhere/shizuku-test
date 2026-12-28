package p080d1;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;

/* JADX INFO: renamed from: d1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3712r extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19868b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19869c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3712r(int i11, Collection collection) {
        super(1);
        this.f19869c = i11;
        this.f19870d = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19868b) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f19869c, (Collection) this.f19870d));
            default:
                AbstractC0053r0.m127d((AbstractC0053r0) obj, (AbstractC0055s0) this.f19870d, -this.f19869c, 0);
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3712r(AbstractC0055s0 abstractC0055s0, int i11) {
        super(1);
        this.f19870d = abstractC0055s0;
        this.f19869c = i11;
    }
}
