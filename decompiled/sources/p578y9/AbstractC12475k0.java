package p578y9;

import android.view.KeyEvent;

/* JADX INFO: renamed from: y9.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12475k0 {
    /* JADX INFO: renamed from: a */
    public static final int m21991a(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }
}
