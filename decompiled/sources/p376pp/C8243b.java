package p376pp;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: pp.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8243b extends AbstractC8244c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8243b(int i11, int i12, String msg, boolean z9) {
        super(i11, "Not found: ".concat(msg), null);
        switch (i12) {
            case 7:
                super(i11, "Unknown error: ".concat(msg), null);
                break;
            default:
                AbstractC6405j.m14278f(msg, "msg");
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8243b(String msg, int i11, byte b9) {
        super(800017, msg, null);
        switch (i11) {
            case 2:
                AbstractC6405j.m14278f(msg, "msg");
                super(800200, "Invalid argument: ".concat(msg), null);
                break;
            default:
                AbstractC6405j.m14278f(msg, "message");
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8243b(String msg, int i11, int i12) {
        i11 = (i12 & 2) != 0 ? 800300 : i11;
        AbstractC6405j.m14278f(msg, "msg");
        super(i11, "Invalid state: ".concat(msg), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8243b(String msg, int i11, Exception exc, int i12) {
        i11 = (i12 & 2) != 0 ? 800008 : i11;
        exc = (i12 & 4) != 0 ? null : exc;
        AbstractC6405j.m14278f(msg, "msg");
        super(i11, msg, exc);
    }

    public C8243b(int i11, Exception exc, String str) {
        super(800101, "Invalid initialization: ".concat(str), (i11 & 4) != 0 ? null : exc);
    }
}
