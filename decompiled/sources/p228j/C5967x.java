package p228j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import java.util.WeakHashMap;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3913u0;
import p143f9.C4679l;
import p449t.AbstractC9604b;

/* JADX INFO: renamed from: j.x */
/* JADX INFO: loaded from: classes.dex */
public final class C5967x extends AbstractC3913u0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9604b f26795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4679l f26796b;

    public C5967x(C4679l c4679l, AbstractC9604b abstractC9604b) {
        this.f26796b = c4679l;
        this.f26795a = abstractC9604b;
    }

    @Override // p083d4.InterfaceC3911t0
    public final void onAnimationEnd() {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) this.f26796b.f22898c;
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C5937f0.f26657l2;
        if (actionBarContextView != null) {
            actionBarContextView.setVisibility(8);
            PopupWindow popupWindow = layoutInflaterFactory2C5937f0.f26658m2;
            if (popupWindow != null) {
                popupWindow.dismiss();
            } else if (layoutInflaterFactory2C5937f0.f26657l2.getParent() instanceof View) {
                View view = (View) layoutInflaterFactory2C5937f0.f26657l2.getParent();
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3874f0.m11267b(view);
            }
            layoutInflaterFactory2C5937f0.f26657l2.m637e();
            layoutInflaterFactory2C5937f0.f26660o2.m11333d(null);
            layoutInflaterFactory2C5937f0.f26660o2 = null;
            ViewGroup viewGroup = layoutInflaterFactory2C5937f0.f26662q2;
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            AbstractC3874f0.m11267b(viewGroup);
        }
        this.f26795a.getClass();
    }
}
