package p491v;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import p012ab.C0199k;

/* JADX INFO: renamed from: v.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10547k0 extends C10618y1 implements InterfaceC10557m0 {

    /* JADX INFO: renamed from: w2 */
    public CharSequence f42094w2;

    /* JADX INFO: renamed from: x2 */
    public C10537i0 f42095x2;

    /* JADX INFO: renamed from: y2 */
    public int f42096y2;

    /* JADX INFO: renamed from: z2 */
    public final /* synthetic */ AppCompatSpinner f42097z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10547k0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, 0);
        this.f42097z2 = appCompatSpinner;
        new Rect();
        this.f42387X = 0;
        this.f42386V1 = appCompatSpinner;
        this.f42405q2 = true;
        this.f42406r2.setFocusable(true);
        this.f42396h2 = new C10542j0(this);
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: c */
    public final CharSequence mo19812c() {
        return this.f42094w2;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: f */
    public final void mo19814f(CharSequence charSequence) {
        this.f42094w2 = charSequence;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: j */
    public final void mo19817j(int i11) {
        this.f42096y2 = i11;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: k */
    public final void mo19818k(int i11, int i12) {
        C10499b0 c10499b0 = this.f42406r2;
        boolean zIsShowing = c10499b0.isShowing();
        m19823s();
        c10499b0.setInputMethodMode(2);
        show();
        C10553l1 c10553l1 = this.f42392c;
        c10553l1.setTextDirection(i11);
        c10553l1.setTextAlignment(i12);
        if (zIsShowing) {
            return;
        }
        c10553l1.setChoiceMode(1);
        AppCompatSpinner appCompatSpinner = this.f42097z2;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        C10553l1 c10553l2 = this.f42392c;
        if (c10499b0.isShowing() && c10553l2 != null) {
            c10553l2.setListSelectionHidden(false);
            c10553l2.setSelection(selectedItemPosition);
            if (c10553l2.getChoiceMode() != 0) {
                c10553l2.setItemChecked(selectedItemPosition, true);
            }
        }
        ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
        if (viewTreeObserver == null || appCompatSpinner.f1004Q != null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC3093a viewTreeObserverOnGlobalLayoutListenerC3093a = new ViewTreeObserverOnGlobalLayoutListenerC3093a(6, this);
        appCompatSpinner.f1004Q = viewTreeObserverOnGlobalLayoutListenerC3093a;
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3093a);
        c10499b0.setOnDismissListener(new C0199k(1, this));
    }

    @Override // p491v.C10618y1, p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: n */
    public final void mo19820n(ListAdapter listAdapter) {
        super.mo19820n(listAdapter);
        this.f42095x2 = (C10537i0) listAdapter;
    }

    /* JADX INFO: renamed from: s */
    public final void m19823s() {
        int i11;
        AppCompatSpinner appCompatSpinner = this.f42097z2;
        Rect rect = appCompatSpinner.f1001H;
        C10499b0 c10499b0 = this.f42406r2;
        Drawable background = c10499b0.getBackground();
        if (background != null) {
            background.getPadding(rect);
            i11 = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i11 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i12 = appCompatSpinner.f1012s;
        if (i12 == -2) {
            int iM664a = appCompatSpinner.m664a(this.f42095x2, c10499b0.getBackground());
            int i13 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iM664a > i13) {
                iM664a = i13;
            }
            m19923r(Math.max(iM664a + 4, (width - paddingLeft) - paddingRight));
        } else if (i12 == -1) {
            m19923r((width - paddingLeft) - paddingRight);
        } else {
            m19923r(i12);
        }
        int i14 = appCompatSpinner.f1002L;
        if (i14 == 0) {
            i14 = this.f42096y2;
        }
        this.f42395f = appCompatSpinner.getLayoutDirection() == 1 ? (((i11 + width) - paddingRight) - this.f42394e) - i14 : i11 + paddingLeft + i14;
    }
}
