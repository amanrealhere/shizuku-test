package p080d1;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p534wx.C11563k;
import su.AbstractC9533g;

/* JADX INFO: renamed from: d1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3706l extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f19840H;

    /* JADX INFO: renamed from: L */
    public int f19841L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f19842M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C3707m f19843Q;

    /* JADX INFO: renamed from: f */
    public int[] f19844f;

    /* JADX INFO: renamed from: s */
    public int f19845s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3706l(C3707m c3707m, Continuation continuation) {
        super(2, continuation);
        this.f19843Q = c3707m;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C3706l c3706l = new C3706l(this.f19843Q, continuation);
        c3706l.f19842M = obj;
        return c3706l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3706l) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0077 -> B:19:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a1 -> B:31:0x00a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a4 -> B:31:0x00a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00cb -> B:42:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ce -> B:42:0x00cf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p080d1.C3706l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
