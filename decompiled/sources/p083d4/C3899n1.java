package p083d4;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p191hb.C5374f;

/* JADX INFO: renamed from: d4.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3899n1 {

    /* JADX INFO: renamed from: a */
    public final WindowInsetsController f20465a;

    /* JADX INFO: renamed from: b */
    public final Window f20466b;

    public C3899n1(Window window, C5374f c5374f) {
        this.f20465a = window.getInsetsController();
        this.f20466b = window;
    }

    /* JADX INFO: renamed from: a */
    public final void m11325a(int i11) {
        View decorView = this.f20466b.getDecorView();
        decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
    }

    /* JADX INFO: renamed from: b */
    public final void m11326b(int i11) {
        View decorView = this.f20466b.getDecorView();
        decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
    }
}
