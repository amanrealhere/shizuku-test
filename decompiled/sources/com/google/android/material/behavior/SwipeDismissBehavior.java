package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p083d4.AbstractC3898n0;
import p111e4.C4176b;
import p115e8.C4206c;
import p183h3.AbstractC5299c;
import p184h4.C5313e;
import p216ia.C5669c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC5299c {

    /* JADX INFO: renamed from: a */
    public C5313e f7021a;

    /* JADX INFO: renamed from: b */
    public boolean f7022b;

    /* JADX INFO: renamed from: c */
    public boolean f7023c;

    /* JADX INFO: renamed from: d */
    public int f7024d = 2;

    /* JADX INFO: renamed from: e */
    public float f7025e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f7026f = 0.5f;

    /* JADX INFO: renamed from: s */
    public final C5669c f7027s = new C5669c(this);

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: g */
    public boolean mo3678g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM803i = this.f7022b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM803i = coordinatorLayout.m803i(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f7022b = zM803i;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7022b = false;
        }
        if (zM803i) {
            if (this.f7021a == null) {
                this.f7021a = new C5313e(coordinatorLayout.getContext(), coordinatorLayout, this.f7027s);
            }
            if (!this.f7023c && this.f7021a.m12786o(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_MATH);
            AbstractC3898n0.m11318d(view, 0);
            if (mo3679t()) {
                AbstractC3898n0.m11321g(view, C4176b.f21281l, new C4206c(15, this));
            }
        }
        return false;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: s */
    public final boolean mo3654s(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f7021a == null) {
            return false;
        }
        if (this.f7023c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f7021a.m12780i(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo3679t() {
        return true;
    }
}
