package p081d2;

import android.view.ViewParent;

/* JADX INFO: renamed from: d2.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3801t2 {

    /* JADX INFO: renamed from: a */
    public static final C3801t2 f20281a = new C3801t2();

    /* JADX INFO: renamed from: a */
    public final void m11153a(C3790r c3790r) {
        ViewParent parent = c3790r.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c3790r, c3790r);
        }
    }
}
