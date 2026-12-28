package androidx.core.widget;

import a10.C0009b;
import af.C0254l;
import android.widget.ImageView;

/* JADX INFO: renamed from: androidx.core.widget.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0318h0 extends ImageView {

    /* JADX INFO: renamed from: a */
    public InterfaceC0316g0 f1573a;

    @Override // android.view.View
    public final void getLocationInWindow(int[] iArr) {
        super.getLocationInWindow(iArr);
        InterfaceC0316g0 interfaceC0316g0 = this.f1573a;
        if (interfaceC0316g0 != null) {
            C0310d0 c0310d0 = (C0310d0) ((C0254l) interfaceC0316g0).f754b;
            int[] iArr2 = new int[2];
            ((NestedScrollView) ((C0009b) c0310d0.f1538e).f33b).getLocationInWindow(iArr2);
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = (iArr2[1] - ((NestedScrollView) ((C0009b) c0310d0.f1538e).f33b).getScrollY()) + iArr[1];
        }
    }

    public InterfaceC0316g0 getWindowLocationProvider() {
        return this.f1573a;
    }

    public void setWindowLocationProvider(InterfaceC0316g0 interfaceC0316g0) {
        if (this.f1573a != interfaceC0316g0) {
            this.f1573a = interfaceC0316g0;
        }
    }
}
