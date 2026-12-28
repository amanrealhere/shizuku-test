package p131ey;

import androidx.room.C0668p;
import gt.AbstractC5163e;
import is.C5829c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import ls.AbstractC6835b;
import p099dq.C4010a;
import p619zr.C13177c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C4402o extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public Object f21854H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f21855L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f21856M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f21857Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f21858X;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21859e;

    /* JADX INFO: renamed from: f */
    public int f21860f;

    /* JADX INFO: renamed from: s */
    public Object f21861s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4402o(Object obj, Object obj2, Continuation continuation, int i11) {
        super(3, continuation);
        this.f21859e = i11;
        this.f21857Q = obj;
        this.f21858X = obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f21859e) {
            case 0:
                C4402o c4402o = new C4402o((C4010a) this.f21857Q, (C0668p) this.f21858X, (Continuation) obj3, 0);
                c4402o.f21855L = (CoroutineScope) obj;
                c4402o.f21856M = (InterfaceC4390k) obj2;
                return c4402o.invokeSuspend(Unit.f28134a);
            default:
                C4402o c4402o2 = new C4402o((C5829c) this.f21857Q, (C13177c) this.f21858X, (Continuation) obj3, 1);
                c4402o2.f21855L = (AbstractC5163e) obj;
                c4402o2.f21856M = (AbstractC6835b) obj2;
                return c4402o2.invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0139  */
    /* JADX WARN: Code duplicated, block: B:39:0x0140  */
    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
    /* JADX WARN: Code duplicated, block: B:42:0x0156  */
    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175  */
    /* JADX WARN: Code duplicated, block: B:55:0x018b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01af  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p131ey.C4402o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
