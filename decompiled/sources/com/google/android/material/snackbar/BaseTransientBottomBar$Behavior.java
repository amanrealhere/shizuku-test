package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import i00.C5590e;
import p191hb.C5374f;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: H */
    public final C5374f f7167H;

    public BaseTransientBottomBar$Behavior() {
        C5374f c5374f = new C5374f(8);
        this.f7025e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f7026f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f7024d = 0;
        this.f7167H = c5374f;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p183h3.AbstractC5299c
    /* JADX INFO: renamed from: g */
    public final boolean mo3678g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f7167H.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (C5590e.f25541b == null) {
                    C5590e.f25541b = new C5590e();
                }
                synchronized (C5590e.f25541b.f25542a) {
                }
            }
        } else if (coordinatorLayout.m803i(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (C5590e.f25541b == null) {
                C5590e.f25541b = new C5590e();
            }
            synchronized (C5590e.f25541b.f25542a) {
            }
        }
        return super.mo3678g(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* JADX INFO: renamed from: t */
    public final boolean mo3679t() {
        this.f7167H.getClass();
        return false;
    }
}
