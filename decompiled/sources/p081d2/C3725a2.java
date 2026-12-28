package p081d2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: d2.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3725a2 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19912a;

    public /* synthetic */ C3725a2(int i11) {
        this.f19912a = i11;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f19912a) {
            case 0:
                AbstractC6405j.m14276d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline outlineM11112b = ((C3733c2) view).f19947e.m11112b();
                AbstractC6405j.m14275c(outlineM11112b);
                outline.set(outlineM11112b);
                break;
            default:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                break;
        }
    }
}
