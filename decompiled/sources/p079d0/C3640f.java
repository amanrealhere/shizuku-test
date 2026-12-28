package p079d0;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p517w1.C10916u;
import p534wx.C11563k;
import su.AbstractC9533g;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3640f extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f19618H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f19619L;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19620f;

    /* JADX INFO: renamed from: s */
    public int f19621s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3640f(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f19620f = i11;
        this.f19619L = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19620f) {
            case 0:
                C3640f c3640f = new C3640f((C3643g) this.f19619L, continuation, 0);
                c3640f.f19618H = obj;
                return c3640f;
            default:
                C3640f c3640f2 = new C3640f((View) this.f19619L, continuation, 1);
                c3640f2.f19618H = obj;
                return c3640f2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19620f) {
            case 0:
                return ((C3640f) create((C10916u) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C3640f) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x010f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ca -> B:42:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x007c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p079d0.C3640f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
