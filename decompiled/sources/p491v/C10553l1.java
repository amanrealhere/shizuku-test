package p491v;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.core.widget.ViewOnTouchListenerC0309d;
import com.samsung.android.app.smartcapture.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p540x3.C11607b;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11935x5;

/* JADX INFO: renamed from: v.l1 */
/* JADX INFO: loaded from: classes.dex */
public class C10553l1 extends ListView {

    /* JADX INFO: renamed from: H */
    public SeslStrokeDrawable f42142H;

    /* JADX INFO: renamed from: L */
    public int f42143L;

    /* JADX INFO: renamed from: M */
    public boolean f42144M;

    /* JADX INFO: renamed from: Q */
    public boolean f42145Q;

    /* JADX INFO: renamed from: V1 */
    public final int f42146V1;

    /* JADX INFO: renamed from: a */
    public final Rect f42147a;

    /* JADX INFO: renamed from: b */
    public int f42148b;

    /* JADX INFO: renamed from: c */
    public int f42149c;

    /* JADX INFO: renamed from: d */
    public int f42150d;

    /* JADX INFO: renamed from: e */
    public int f42151e;

    /* JADX INFO: renamed from: f */
    public int f42152f;

    /* JADX INFO: renamed from: h2 */
    public boolean f42153h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f42154i2;

    /* JADX INFO: renamed from: j2 */
    public final RunnableC10523f1 f42155j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f42156k2;

    /* JADX INFO: renamed from: l2 */
    public final boolean f42157l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f42158m2;

    /* JADX INFO: renamed from: n2 */
    public ViewOnTouchListenerC0309d f42159n2;

    /* JADX INFO: renamed from: o2 */
    public RunnableC10548k1 f42160o2;

    /* JADX INFO: renamed from: s */
    public C10543j1 f42161s;

    public C10553l1(Context context, boolean z9) {
        Method methodM21105d;
        super(context, null, R.attr.dropDownListViewStyle);
        this.f42147a = new Rect();
        this.f42148b = 0;
        this.f42149c = 0;
        this.f42150d = 0;
        this.f42151e = 0;
        this.f42143L = -1;
        this.f42144M = true;
        this.f42146V1 = -1;
        this.f42155j2 = new RunnableC10523f1(0, this);
        this.f42157l2 = z9;
        setCacheColorHint(0);
        if (!SeslStrokeDrawable.m823g() || (methodM21105d = AbstractC11804m6.m21105d(AbsListView.class, "hidden_semSetFocusStrokeEnabled", Boolean.TYPE)) == null) {
            return;
        }
        AbstractC11804m6.m21109h(this, methodM21105d, Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public final int m19831a(int i11, int i12) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i13 = 0;
        View view = null;
        for (int i14 = 0; i14 < count; i14++) {
            int itemViewType = adapter.getItemViewType(i14);
            if (itemViewType != i13) {
                view = null;
                i13 = itemViewType;
            }
            view = adapter.getView(i14, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i15 = layoutParams.height;
            view.measure(i11, i15 > 0 ? View.MeasureSpec.makeMeasureSpec(i15, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i14 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i12) {
                return i12;
            }
        }
        return measuredHeight;
    }

    /* JADX INFO: renamed from: b */
    public final void m19832b(View view, int i11) {
        boolean z9 = (this.f42146V1 == -1 || this.f42161s == null) ? false : true;
        boolean z11 = z9 && this.f42161s.f42086b;
        if (z9) {
            this.f42161s.f42086b = false;
        }
        if (AbstractC10533h1.f42070d) {
            try {
                AbstractC10533h1.f42067a.invoke(this, Integer.valueOf(i11), view, Boolean.FALSE, -1, -1);
                AbstractC10533h1.f42068b.invoke(this, Integer.valueOf(i11));
                AbstractC10533h1.f42069c.invoke(this, Integer.valueOf(i11));
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        } else {
            setSelectionFromTop(i11, view.getTop() - getTop());
        }
        if (z9) {
            this.f42161s.f42086b = z11;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m19833c(boolean z9) {
        if (this.f42145Q == z9) {
            return;
        }
        this.f42145Q = z9;
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: d */
    public final void m19834d(View view, int i11, float f11, float f12) {
        View childAt;
        m19833c(true);
        this.f42158m2 = true;
        AbstractC10528g1.m19809a(this, f11, f12);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i12 = this.f42152f;
        if (i12 != -1 && (childAt = getChildAt(i12 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f42152f = i11;
        AbstractC10528g1.m19809a(view, f11 - view.getLeft(), f12 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        Drawable selector = getSelector();
        boolean z9 = (selector == null || i11 == -1) ? false : true;
        if (z9) {
            selector.setVisible(false, false);
        }
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        Rect rect = this.f42147a;
        rect.set(left, top, right, bottom);
        rect.left -= this.f42148b;
        rect.top -= this.f42149c;
        rect.right += this.f42150d;
        rect.bottom += this.f42151e;
        boolean zM19821a = AbstractC10538i1.m19821a(this);
        if (view.isEnabled() != zM19821a) {
            AbstractC10538i1.m19822b(this, !zM19821a);
            if (i11 != -1) {
                refreshDrawableState();
            }
        }
        if (z9) {
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            selector.setHotspot(fExactCenterX, fExactCenterY);
        }
        Drawable selector2 = getSelector();
        if (selector2 != null && i11 != -1) {
            selector2.setHotspot(f11, f12);
        }
        C10543j1 c10543j1 = this.f42161s;
        if (c10543j1 != null) {
            c10543j1.f42086b = false;
        }
        refreshDrawableState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f42147a;
        int i11 = this.f42146V1;
        if (i11 != -1) {
            View childAt = getChildAt(i11 - getFirstVisiblePosition());
            if (childAt == 0) {
                rect.setEmpty();
            } else {
                rect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                if (childAt instanceof AbsListView.SelectionBoundsAdjuster) {
                    ((AbsListView.SelectionBoundsAdjuster) childAt).adjustListItemSelectionBounds(rect);
                }
                rect.left -= this.f42148b;
                rect.top -= this.f42149c;
                rect.right += this.f42150d;
                rect.bottom += this.f42151e;
            }
        }
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        this.f42153h2 = (this.f42146V1 == -1 || rect.isEmpty()) ? false : true;
        super.dispatchDraw(canvas);
        this.f42153h2 = false;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f42160o2 != null) {
            return;
        }
        super.drawableStateChanged();
        C10543j1 c10543j1 = this.f42161s;
        if (c10543j1 != null) {
            c10543j1.f42086b = true;
        }
        m19835e();
    }

    /* JADX INFO: renamed from: e */
    public final void m19835e() {
        Drawable selector = getSelector();
        if (selector != null) {
            if ((this.f42158m2 && isPressed()) || isHovered()) {
                selector.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f42157l2 || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f42157l2 || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f42157l2 || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f42157l2 && this.f42156k2) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public final void layoutChildren() {
        boolean z9 = (this.f42146V1 == -1 || this.f42161s == null) ? false : true;
        boolean z11 = z9 && this.f42161s.f42086b;
        if (z9) {
            this.f42161s.f42086b = false;
        }
        super.layoutChildren();
        if (z9) {
            this.f42161s.f42086b = z11;
            if (z11) {
                m19835e();
            }
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f42160o2 = null;
        removeCallbacks(this.f42155j2);
        this.f42154i2 = false;
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int iIntValue;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        boolean z9 = false;
        boolean z11 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(16386);
        if (actionMasked == 10 && this.f42160o2 == null) {
            RunnableC10548k1 runnableC10548k1 = new RunnableC10548k1(0, this);
            this.f42160o2 = runnableC10548k1;
            post(runnableC10548k1);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            Field fieldM21104c = AbstractC11804m6.m21104c("mSelectedPosition", AdapterView.class);
            if (fieldM21104c != null) {
                Object objM21102a = AbstractC11804m6.m21102a(this, fieldM21104c);
                if (objM21102a instanceof Integer) {
                    iIntValue = ((Integer) objM21102a).intValue();
                } else {
                    iIntValue = -1;
                }
            } else {
                iIntValue = -1;
            }
            if (iPointToPosition != -1) {
                m19833c(true);
                View childAt2 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt2.isEnabled()) {
                    requestFocus();
                    if (z11 && iPointToPosition != iIntValue && !AbstractC11935x5.m21321d(getContext())) {
                        m19832b(childAt2, iPointToPosition);
                    }
                    if (!isHovered()) {
                        setHovered(true);
                    }
                }
                drawableStateChanged();
            }
        } else {
            setSelection(-1);
            if (z11 && !AbstractC11935x5.m21321d(getContext())) {
                z9 = true;
            }
            int i11 = this.f42146V1;
            if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null) {
                if (z9) {
                    m19832b(childAt, i11);
                }
                this.f42158m2 = true;
                if (!isPressed()) {
                    setPressed(true);
                    return zOnHoverEvent;
                }
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        m19833c(false);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f42152f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            m19833c(true);
        }
        RunnableC10548k1 runnableC10548k1 = this.f42160o2;
        if (runnableC10548k1 != null) {
            C10553l1 c10553l1 = (C10553l1) runnableC10548k1.f42099b;
            c10553l1.f42160o2 = null;
            c10553l1.removeCallbacks(runnableC10548k1);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (this.f42154i2 && (actionMasked == 1 || actionMasked == 3)) {
            m19835e();
            RunnableC10523f1 runnableC10523f1 = this.f42155j2;
            removeCallbacks(runnableC10523f1);
            postDelayed(runnableC10523f1, ViewConfiguration.getPressedStateDuration());
        }
        return zOnTouchEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        int i11;
        View childAt;
        super.onWindowFocusChanged(z9);
        if (z9 || (i11 = this.f42146V1) == -1 || (childAt = getChildAt(i11 - getFirstVisiblePosition())) == null) {
            return;
        }
        boolean z11 = this.f42145Q;
        m19834d(childAt, i11, (childAt.getWidth() / 2.0f) + childAt.getLeft(), (childAt.getHeight() / 2.0f) + childAt.getTop());
        childAt.setPressed(false);
        m19833c(z11);
    }

    public void setListSelectionHidden(boolean z9) {
        this.f42156k2 = z9;
    }

    @Override // android.view.View
    public void setPressed(boolean z9) {
        if (z9 || !this.f42154i2 || this.f42146V1 == -1) {
            super.setPressed(z9);
        }
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C10543j1 c10543j1;
        if (drawable != null) {
            c10543j1 = new C10543j1(drawable);
            c10543j1.f42086b = true;
        } else {
            c10543j1 = null;
        }
        this.f42161s = c10543j1;
        super.setSelector(c10543j1);
        C10543j1 c10543j2 = this.f42161s;
        if (c10543j2 != null) {
            c10543j2.f42087c = this;
        }
        this.f42142H = null;
        this.f42143L = -1;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            for (int i11 = 0; i11 < layerDrawable.getNumberOfLayers(); i11++) {
                if (layerDrawable.getDrawable(i11) instanceof SeslStrokeDrawable) {
                    SeslStrokeDrawable seslStrokeDrawableM822d = SeslStrokeDrawable.m822d(layerDrawable.getDrawable(i11));
                    this.f42142H = seslStrokeDrawableM822d;
                    if (seslStrokeDrawableM822d == null) {
                        break;
                    }
                    C11607b c11607b = seslStrokeDrawableM822d.f1491Z;
                    if (!c11607b.f44974t) {
                        break;
                    }
                    c11607b.f44974t = false;
                    seslStrokeDrawableM822d.m839s();
                    seslStrokeDrawableM822d.invalidateSelf();
                    break;
                }
            }
        }
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f42148b = rect.left;
        this.f42149c = rect.top;
        this.f42150d = rect.right;
        this.f42151e = rect.bottom;
    }
}
