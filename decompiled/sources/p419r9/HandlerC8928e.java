package p419r9;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: r9.e */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC8928e extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC8928e(Looper looper, int i11) {
        super(looper);
        switch (i11) {
            case 1:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }
}
