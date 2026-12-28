package p228j;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3913u0;
import p143f9.C4679l;

/* JADX INFO: renamed from: j.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5957p0 extends AbstractC3913u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5961r0 f26747b;

    public /* synthetic */ C5957p0(C5961r0 c5961r0, int i11) {
        this.f26746a = i11;
        this.f26747b = c5961r0;
    }

    @Override // p083d4.InterfaceC3911t0
    public final void onAnimationEnd() {
        View view;
        int i11 = this.f26746a;
        C5961r0 c5961r0 = this.f26747b;
        switch (i11) {
            case 0:
                if (c5961r0.f26769o && (view = c5961r0.f26761g) != null) {
                    view.setTranslationY(0.0f);
                    c5961r0.f26758d.setTranslationY(0.0f);
                }
                c5961r0.f26758d.setVisibility(8);
                c5961r0.f26758d.setTransitioning(false);
                c5961r0.f26773s = null;
                C4679l c4679l = c5961r0.f26765k;
                if (c4679l != null) {
                    c4679l.m12137J(c5961r0.f26764j);
                    c5961r0.f26764j = null;
                    c5961r0.f26765k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = c5961r0.f26757c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    AbstractC3874f0.m11267b(actionBarOverlayLayout);
                }
                break;
            default:
                c5961r0.f26773s = null;
                c5961r0.f26758d.requestLayout();
                break;
        }
    }
}
