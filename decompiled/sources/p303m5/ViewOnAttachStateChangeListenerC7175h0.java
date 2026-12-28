package p303m5;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: m5.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC7175h0 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalFocusChangeListener, ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final RecyclerView f30492a;

    /* JADX INFO: renamed from: b */
    public boolean f30493b;

    /* JADX INFO: renamed from: c */
    public boolean f30494c;

    public ViewOnAttachStateChangeListenerC7175h0(RecyclerView recyclerView) {
        this.f30492a = recyclerView;
        recyclerView.addOnAttachStateChangeListener(this);
        if (recyclerView.f2814o2) {
            onViewAttachedToWindow(recyclerView);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        RecyclerView recyclerView = this.f30492a;
        boolean zHasFocus = recyclerView.hasFocus();
        if (zHasFocus || this.f30493b) {
            boolean zM823g = SeslStrokeDrawable.m823g();
            this.f30494c = zM823g;
            if (zM823g) {
                recyclerView.invalidate();
            }
        }
        this.f30493b = zHasFocus;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        RecyclerView recyclerView = this.f30492a;
        this.f30493b = recyclerView.hasFocus();
        this.f30494c = SeslStrokeDrawable.m823g();
        ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
        viewTreeObserver.addOnWindowFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver = this.f30492a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z9) {
        RecyclerView recyclerView = this.f30492a;
        if (recyclerView.hasFocus()) {
            boolean zM823g = SeslStrokeDrawable.m823g();
            this.f30494c = zM823g;
            if (zM823g) {
                recyclerView.invalidate();
            }
        }
    }
}
