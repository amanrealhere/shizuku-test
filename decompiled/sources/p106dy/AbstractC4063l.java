package p106dy;

import ec.C4223b;
import kotlin.jvm.functions.Function3;
import p021ay.InterfaceC0898k;
import p203hy.AbstractC5516a;

/* JADX INFO: renamed from: dy.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4063l {

    /* JADX INFO: renamed from: a */
    public static final C4069r f20933a = new C4069r(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f20934b = AbstractC5516a.m13052j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c */
    public static final int f20935c = AbstractC5516a.m13052j(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* JADX INFO: renamed from: d */
    public static final C4223b f20936d = new C4223b("BUFFERED", 1);

    /* JADX INFO: renamed from: e */
    public static final C4223b f20937e = new C4223b("SHOULD_BUFFER", 1);

    /* JADX INFO: renamed from: f */
    public static final C4223b f20938f = new C4223b("S_RESUMING_BY_RCV", 1);

    /* JADX INFO: renamed from: g */
    public static final C4223b f20939g = new C4223b("RESUMING_BY_EB", 1);

    /* JADX INFO: renamed from: h */
    public static final C4223b f20940h = new C4223b("POISONED", 1);

    /* JADX INFO: renamed from: i */
    public static final C4223b f20941i = new C4223b("DONE_RCV", 1);

    /* JADX INFO: renamed from: j */
    public static final C4223b f20942j = new C4223b("INTERRUPTED_SEND", 1);

    /* JADX INFO: renamed from: k */
    public static final C4223b f20943k = new C4223b("INTERRUPTED_RCV", 1);

    /* JADX INFO: renamed from: l */
    public static final C4223b f20944l = new C4223b("CHANNEL_CLOSED", 1);

    /* JADX INFO: renamed from: m */
    public static final C4223b f20945m = new C4223b("SUSPEND", 1);

    /* JADX INFO: renamed from: n */
    public static final C4223b f20946n = new C4223b("SUSPEND_NO_WAITER", 1);

    /* JADX INFO: renamed from: o */
    public static final C4223b f20947o = new C4223b("FAILED", 1);

    /* JADX INFO: renamed from: p */
    public static final C4223b f20948p = new C4223b("NO_RECEIVE_RESULT", 1);

    /* JADX INFO: renamed from: q */
    public static final C4223b f20949q = new C4223b("CLOSE_HANDLER_CLOSED", 1);

    /* JADX INFO: renamed from: r */
    public static final C4223b f20950r = new C4223b("CLOSE_HANDLER_INVOKED", 1);

    /* JADX INFO: renamed from: s */
    public static final C4223b f20951s = new C4223b("NO_CLOSE_CAUSE", 1);

    /* JADX INFO: renamed from: a */
    public static final boolean m11507a(InterfaceC0898k interfaceC0898k, Object obj, Function3 function3) {
        C4223b c4223bMo2441q = interfaceC0898k.mo2441q(obj, function3);
        if (c4223bMo2441q == null) {
            return false;
        }
        interfaceC0898k.mo2444z(c4223bMo2441q);
        return true;
    }
}
