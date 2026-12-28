package p076cs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import ls.AbstractC6835b;
import ms.AbstractC7305b;
import p021ay.AbstractC0878d0;
import p619zr.C13177c;

/* JADX INFO: renamed from: cs.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3528b extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19311b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13177c f19312c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3528b(C13177c c13177c) {
        super(1);
        this.f19312c = c13177c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19311b) {
            case 0:
                if (((Throwable) obj) != null) {
                    this.f19312c.f48401M.m26K(AbstractC7305b.f30886e);
                }
                break;
            default:
                if (((Throwable) obj) != null) {
                    AbstractC0878d0.m2368j(this.f19312c.f48403a, null);
                }
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3528b(C13177c c13177c, AbstractC6835b abstractC6835b) {
        super(1);
        this.f19312c = c13177c;
    }
}
