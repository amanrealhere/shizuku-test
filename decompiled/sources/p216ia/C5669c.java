package p216ia;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import p005a4.RunnableC0089a;
import p522w9.AbstractC11065g1;

/* JADX INFO: renamed from: ia.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5669c extends AbstractC11065g1 {

    /* JADX INFO: renamed from: a */
    public int f25793a;

    /* JADX INFO: renamed from: b */
    public int f25794b = -1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ SwipeDismissBehavior f25795c;

    public C5669c(SwipeDismissBehavior swipeDismissBehavior) {
        this.f25795c = swipeDismissBehavior;
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: a */
    public final int mo13191a(View view, int i11) {
        int width;
        int width2;
        int width3;
        boolean z9 = view.getLayoutDirection() == 1;
        int i12 = this.f25795c.f7024d;
        if (i12 == 0) {
            if (z9) {
                width = this.f25793a - view.getWidth();
                width2 = this.f25793a;
            } else {
                width = this.f25793a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i12 != 1) {
            width = this.f25793a - view.getWidth();
            width2 = this.f25793a + view.getWidth();
        } else if (z9) {
            width = this.f25793a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f25793a - view.getWidth();
            width2 = this.f25793a;
        }
        return Math.min(Math.max(width, i11), width2);
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: b */
    public final int mo13192b(View view, int i11) {
        return view.getTop();
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: c */
    public final int mo13193c(View view) {
        return view.getWidth();
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: e */
    public final void mo13194e(View view, int i11) {
        this.f25794b = i11;
        this.f25793a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f25795c;
            swipeDismissBehavior.f7023c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f7023c = false;
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: f */
    public final void mo13195f(int i11) {
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: g */
    public final void mo13196g(View view, int i11, int i12) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f25795c;
        float f11 = width * swipeDismissBehavior.f7025e;
        float width2 = view.getWidth() * swipeDismissBehavior.f7026f;
        float fAbs = Math.abs(i11 - this.f25793a);
        if (fAbs <= f11) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f11) / (width2 - f11))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: h */
    public final void mo13197h(View view, float f11, float f12) {
        int i11;
        int left;
        int i12;
        this.f25794b = -1;
        int width = view.getWidth();
        boolean z9 = false;
        SwipeDismissBehavior swipeDismissBehavior = this.f25795c;
        if (f11 != 0.0f) {
            boolean z11 = view.getLayoutDirection() == 1;
            int i13 = swipeDismissBehavior.f7024d;
            if (i13 != 2 && (i13 != 0 ? i13 != 1 || (!z11 ? f11 < 0.0f : f11 > 0.0f) : !z11 ? f11 > 0.0f : f11 < 0.0f)) {
                i11 = this.f25793a;
            } else {
                if (f11 >= 0.0f) {
                    left = view.getLeft();
                    i12 = this.f25793a;
                    if (left < i12) {
                        i11 = this.f25793a - width;
                    } else {
                        i11 = i12 + width;
                    }
                } else {
                    i11 = this.f25793a - width;
                }
                z9 = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.f25793a) >= Math.round(view.getWidth() * 0.5f)) {
                if (f11 >= 0.0f) {
                    left = view.getLeft();
                    i12 = this.f25793a;
                    if (left < i12) {
                        i11 = this.f25793a - width;
                    } else {
                        i11 = i12 + width;
                    }
                } else {
                    i11 = this.f25793a - width;
                }
                z9 = true;
            } else {
                i11 = this.f25793a;
            }
        }
        if (swipeDismissBehavior.f7021a.m12785n(i11, view.getTop())) {
            view.postOnAnimation(new RunnableC0089a(swipeDismissBehavior, view, z9));
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: i */
    public final boolean mo13198i(View view, int i11) {
        int i12 = this.f25794b;
        return (i12 == -1 || i12 == i11) && this.f25795c.mo3679t();
    }
}
