package p207i1;

import at.C0776a;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import lt.C6845c;
import lt.C6846d;
import p042c2.EnumC1411a2;
import p403qr.C8642l;
import p522w9.AbstractC11172le;

/* JADX INFO: renamed from: i1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5596d extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25549b = 1;

    public /* synthetic */ C5596d(int i11) {
        super(i11);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws C0776a {
        switch (this.f25549b) {
            case 0:
                C5597e c5597e = (C5597e) obj;
                if (!c5597e.f22174a.f22173Y) {
                    return EnumC1411a2.SkipSubtreeAndContinueTraversal;
                }
                c5597e.f25550Z = null;
                return EnumC1411a2.ContinueTraversal;
            default:
                C6845c sendHandshakeRecord = (C6845c) obj;
                AbstractC6405j.m14278f(sendHandshakeRecord, "$this$sendHandshakeRecord");
                C6845c c6845c = new C6845c();
                try {
                    C6846d c6846dM15032r = c6845c.m15032r();
                    int iM15046l = (int) c6846dM15032r.m15046l();
                    sendHandshakeRecord.m15035x((byte) ((iM15046l >>> 16) & ScoverState.TYPE_NFC_SMART_COVER));
                    AbstractC11172le.m20472a(sendHandshakeRecord, (short) (iM15046l & 65535));
                    sendHandshakeRecord.m15036y(c6846dM15032r);
                    return Unit.f28134a;
                } catch (Throwable th2) {
                    c6845c.close();
                    throw th2;
                }
        }
    }

    public C5596d(C8642l c8642l) {
        super(1);
    }
}
