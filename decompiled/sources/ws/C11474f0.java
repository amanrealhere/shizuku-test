package ws;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import lt.C6845c;
import lt.C6846d;

/* JADX INFO: renamed from: ws.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11474f0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f44436b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6846d f44437c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11474f0(C6846d c6846d, int i11) {
        super(1);
        this.f44436b = i11;
        this.f44437c = c6846d;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f44436b) {
            case 0:
                C6845c sendHandshakeRecord = (C6845c) obj;
                AbstractC6405j.m14278f(sendHandshakeRecord, "$this$sendHandshakeRecord");
                sendHandshakeRecord.m15036y(this.f44437c);
                break;
            default:
                C6845c sendHandshakeRecord2 = (C6845c) obj;
                AbstractC6405j.m14278f(sendHandshakeRecord2, "$this$sendHandshakeRecord");
                sendHandshakeRecord2.m15036y(this.f44437c);
                break;
        }
        return Unit.f28134a;
    }
}
