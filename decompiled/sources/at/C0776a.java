package at;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: at.a */
/* JADX INFO: loaded from: classes2.dex */
public class C0776a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0776a(String message, int i11) {
        super(message);
        switch (i11) {
            case 8:
                AbstractC6405j.m14278f(message, "message");
                super(message);
                break;
            default:
                AbstractC6405j.m14278f(message, "message");
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0776a(String str, int i11, int i12) {
        StringBuilder sbM171w = AbstractC0073a.m171w("Not enough free space to write ", i11, str, " of ", " bytes, available ");
        sbM171w.append(i12);
        sbM171w.append(" bytes.");
        String message = sbM171w.toString();
        AbstractC6405j.m14278f(message, "message");
        super(message);
    }
}
