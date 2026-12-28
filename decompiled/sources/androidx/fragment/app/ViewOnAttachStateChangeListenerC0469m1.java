package androidx.fragment.app;

import android.view.View;
import java.util.WeakHashMap;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;

/* JADX INFO: renamed from: androidx.fragment.app.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0469m1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f1984a;

    public ViewOnAttachStateChangeListenerC0469m1(View view) {
        this.f1984a = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        View view2 = this.f1984a;
        view2.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(view2);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
