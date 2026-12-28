package androidx.core.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.picker.eyeDropper.SeslEyeDropperActivity;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.ArrayList;
import lb.C6676i;
import na.C7517a;
import na.C7519c;
import p279l6.AbstractC6651u;
import p304m6.C7201f;

/* JADX INFO: renamed from: androidx.core.widget.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0333t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1587b;

    public /* synthetic */ C0333t(int i11, Object obj) {
        this.f1586a = i11;
        this.f1587b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1586a) {
            case 7:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1587b;
                actionBarOverlayLayout.f972u2 = null;
                actionBarOverlayLayout.f949M = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1586a) {
            case 0:
                C0334u c0334u = (C0334u) this.f1587b;
                c0334u.m882a(2);
                c0334u.f1593f.run();
                break;
            case 1:
                ((HideBottomViewOnScrollBehavior) this.f1587b).f7002Q = null;
                break;
            case 2:
                ((HideViewOnScrollBehavior) this.f1587b).f7013Q = null;
                break;
            case 3:
                SeslEyeDropperActivity seslEyeDropperActivity = (SeslEyeDropperActivity) this.f1587b;
                seslEyeDropperActivity.f2293t2.setClickable(true);
                seslEyeDropperActivity.f2293t2.setEnabled(true);
                break;
            case 4:
                ((AbstractC6651u) this.f1587b).m14736p();
                animator.removeListener(this);
                break;
            case 5:
                C6676i c6676i = (C6676i) this.f1587b;
                c6676i.m14799p();
                c6676i.f29144r.start();
                break;
            case 6:
                C7201f c7201f = (C7201f) this.f1587b;
                ArrayList arrayList = new ArrayList(c7201f.f30567e);
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ColorStateList colorStateList = ((C7517a) arrayList.get(i11)).f31384b.f31399j2;
                    if (colorStateList != null) {
                        c7201f.setTintList(colorStateList);
                    }
                }
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1587b;
                actionBarOverlayLayout.f972u2 = null;
                actionBarOverlayLayout.f949M = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f1586a) {
            case 0:
                ((C0334u) this.f1587b).m882a(1);
                break;
            case 6:
                C7201f c7201f = (C7201f) this.f1587b;
                ArrayList arrayList = new ArrayList(c7201f.f30567e);
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C7519c c7519c = ((C7517a) arrayList.get(i11)).f31384b;
                    ColorStateList colorStateList = c7519c.f31399j2;
                    if (colorStateList != null) {
                        c7201f.setTint(colorStateList.getColorForState(c7519c.f31403n2, colorStateList.getDefaultColor()));
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
