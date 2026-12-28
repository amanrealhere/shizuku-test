package p303m5;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import p301m3.C7141d;
import p367p5.AbstractC8126b0;
import p367p5.InterfaceC8152o0;
import p436s.C9360c;
import p436s.C9361d;
import p573y3.C12263a;

/* JADX INFO: renamed from: m5.u */
/* JADX INFO: loaded from: classes.dex */
public final class C7190u extends AbstractC8126b0 implements InterfaceC8152o0 {

    /* JADX INFO: renamed from: a */
    public Drawable f30517a;

    /* JADX INFO: renamed from: b */
    public int f30518b;

    /* JADX INFO: renamed from: c */
    public boolean f30519c = true;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC7191v f30520d;

    public C7190u(AbstractC7191v abstractC7191v) {
        this.f30520d = abstractC7191v;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    @Override // p367p5.AbstractC8126b0
    /* JADX INFO: renamed from: c */
    public final void mo15512c(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int y6;
        boolean z9;
        boolean z11;
        int left;
        int top;
        int left2;
        int top2;
        boolean z12;
        View focusedChild;
        int childCount = recyclerView.getChildCount();
        int paddingLeft = recyclerView.getPaddingLeft() + recyclerView.getLeft();
        int right = recyclerView.getRight() - recyclerView.getPaddingRight();
        AbstractC7191v abstractC7191v = this.f30520d;
        boolean z13 = abstractC7191v.f30526X;
        ViewOnAttachStateChangeListenerC7175h0 viewOnAttachStateChangeListenerC7175h0 = abstractC7191v.f30532d;
        if (viewOnAttachStateChangeListenerC7175h0 == null || !viewOnAttachStateChangeListenerC7175h0.f30494c || (focusedChild = recyclerView.getFocusedChild()) == null || !C12263a.m21800f(focusedChild)) {
            height = 0;
            y6 = 0;
            z9 = false;
        } else {
            y6 = (int) focusedChild.getY();
            height = focusedChild.getHeight() + y6;
            z9 = true;
        }
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = recyclerView.getChildAt(i11);
            RecyclerView.ViewHolder viewHolderM1807Y = recyclerView.m1807Y(childAt);
            PreferenceViewHolder preferenceViewHolder = viewHolderM1807Y instanceof PreferenceViewHolder ? (PreferenceViewHolder) viewHolderM1807Y : null;
            abstractC7191v.getResources().getConfiguration().getLayoutDirection();
            int height2 = childAt.getHeight() + ((int) childAt.getY());
            boolean z14 = z9 && height2 < height && this.f30518b + height2 > y6;
            int i12 = childCount;
            if (this.f30517a != null) {
                RecyclerView.ViewHolder viewHolderM1807Y2 = recyclerView.m1807Y(childAt);
                z11 = z13;
                if ((viewHolderM1807Y2 instanceof PreferenceViewHolder) && ((PreferenceViewHolder) viewHolderM1807Y2).f2608z) {
                    boolean z15 = this.f30519c;
                    int iIndexOfChild = recyclerView.indexOfChild(childAt);
                    if (iIndexOfChild < recyclerView.getChildCount() - 1) {
                        RecyclerView.ViewHolder viewHolderM1807Y3 = recyclerView.m1807Y(recyclerView.getChildAt(iIndexOfChild + 1));
                        if ((viewHolderM1807Y3 instanceof PreferenceViewHolder) && ((PreferenceViewHolder) viewHolderM1807Y3).f2607y) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = z15;
                    }
                } else {
                    z12 = false;
                }
                if (z12 && !z14) {
                    this.f30517a.setBounds(paddingLeft, height2, right, this.f30518b + height2);
                    this.f30517a.draw(canvas);
                }
            } else {
                z11 = z13;
            }
            if (z11 && preferenceViewHolder != null && preferenceViewHolder.f2602C) {
                if (preferenceViewHolder.f2603D) {
                    abstractC7191v.f30523M.m18527c(preferenceViewHolder.f2601B);
                    C9361d c9361d = abstractC7191v.f30523M;
                    c9361d.getClass();
                    if (childAt.getTranslationY() != 0.0f) {
                        left2 = Math.round(childAt.getX());
                        top2 = Math.round(childAt.getY());
                    } else {
                        left2 = childAt.getLeft();
                        top2 = childAt.getTop();
                    }
                    c9361d.f38404k.set(left2, top2, childAt.getWidth() + left2, childAt.getHeight() + top2);
                    c9361d.m18528d(canvas);
                } else {
                    abstractC7191v.f30521H.m18527c(preferenceViewHolder.f2601B);
                    C9360c c9360c = abstractC7191v.f30521H;
                    c9360c.getClass();
                    if (childAt.getTranslationY() != 0.0f) {
                        left = Math.round(childAt.getX());
                        top = Math.round(childAt.getY());
                        canvas.translate((childAt.getX() - left) + 0.5f, (childAt.getY() - top) + 0.5f);
                    } else {
                        left = childAt.getLeft();
                        top = childAt.getTop();
                    }
                    c9360c.f38404k.set(left, top, childAt.getWidth() + left, childAt.getHeight() + top);
                    c9360c.m18525a(canvas);
                }
            }
            i11++;
            childCount = i12;
            z13 = z11;
        }
        if (z13) {
            C9360c c9360c2 = abstractC7191v.f30522L;
            c9360c2.f38405l = C7141d.m15477b(abstractC7191v.f30538k2, abstractC7191v.f30539l2, abstractC7191v.f30540m2, abstractC7191v.f30541n2);
            canvas.getClipBounds(c9360c2.f38404k);
            c9360c2.m18525a(canvas);
        }
    }
}
