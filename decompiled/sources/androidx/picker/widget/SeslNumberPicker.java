package androidx.picker.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.OverScroller;
import android.widget.Scroller;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import java.lang.reflect.Method;
import java.util.List;
import p004a3.AbstractC0073a;
import p278l5.C6583c0;
import p278l5.C6613v;
import p278l5.InterfaceC6608q;
import p278l5.InterfaceC6609r;
import p278l5.InterfaceC6610s;
import p278l5.InterfaceC6611t;
import p278l5.InterfaceC6612u;
import p278l5.RunnableC6591g0;
import p278l5.RunnableC6616y;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12522mb;

/* JADX INFO: loaded from: classes.dex */
public class SeslNumberPicker extends LinearLayout {

    /* JADX INFO: renamed from: b */
    public static final C6613v f2404b = new C6613v();

    /* JADX INFO: renamed from: a */
    public final C0581a f2405a;

    public static class CustomEditText extends EditText {

        /* JADX INFO: renamed from: a */
        public String f2406a;

        /* JADX INFO: renamed from: b */
        public int f2407b;

        public CustomEditText(Context context, AttributeSet attributeSet) {
            Method method;
            super(context, attributeSet);
            try {
                method = TextView.class.getMethod("setLocalePreferredLineHeightForMinimumUsed", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                method = null;
            }
            if (method != null) {
                AbstractC11804m6.m21109h(this, method, Boolean.FALSE);
            }
            this.f2406a = "";
        }

        @Override // android.widget.TextView, android.view.View
        public final void onDraw(Canvas canvas) {
            canvas.translate(0.0f, this.f2407b);
            super.onDraw(canvas);
        }

        @Override // android.widget.TextView
        public final void onEditorAction(int i11) {
            super.onEditorAction(i11);
            if (i11 == 6) {
                clearFocus();
            }
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            Object objM21109h;
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
            Method methodM21106e = AbstractC11804m6.m21106e("android.view.accessibility.AccessibilityManager", "semIsScreenReaderEnabled", new Class[0]);
            if ((methodM21106e == null || (objM21109h = AbstractC11804m6.m21109h(accessibilityManager, methodM21106e, new Object[0])) == null) ? true : ((Boolean) objM21109h).booleanValue()) {
                accessibilityNodeInfo.setText(getText());
                accessibilityNodeInfo.setTooltipText(this.f2406a);
                return;
            }
            CharSequence text = getText();
            if (!this.f2406a.equals("")) {
                if (TextUtils.isEmpty(text)) {
                    text = ArcCommonLog.TAG_COMMA + this.f2406a;
                } else {
                    text = text.toString() + ArcCommonLog.TAG_COMMA + this.f2406a;
                }
            }
            accessibilityNodeInfo.setText(text);
        }

        @Override // android.view.View
        public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            int size = accessibilityEvent.getText().size();
            super.onPopulateAccessibilityEvent(accessibilityEvent);
            int size2 = accessibilityEvent.getText().size();
            if (size2 > size) {
                accessibilityEvent.getText().remove(size2 - 1);
            }
            Editable text = getText();
            if (!TextUtils.isEmpty(text)) {
                accessibilityEvent.getText().add(text);
            }
            accessibilityEvent.setContentDescription(this.f2406a);
        }
    }

    public SeslNumberPicker(Context context) {
        this(context, null);
    }

    public static InterfaceC6609r getTwoDigitFormatter() {
        return f2404b;
    }

    /* JADX INFO: renamed from: a */
    public final void m1586a() {
        EditText editText = this.f2405a.f2477f;
        editText.setImeOptions(33554432);
        editText.setPrivateImeOptions("inputType=YearDateTime_edittext");
        editText.setText("");
    }

    @Override // android.view.View
    public final void computeScroll() {
        C0581a c0581a = this.f2405a;
        if (c0581a.f2460X0) {
            return;
        }
        Scroller scroller = c0581a.f2425G;
        if (scroller.isFinished()) {
            scroller = c0581a.f2429I;
            if (scroller.isFinished()) {
                return;
            }
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        if (c0581a.f2431J == 0) {
            c0581a.f2431J = scroller.getStartY();
        }
        c0581a.m1608U(currY - c0581a.f2431J);
        c0581a.f2431J = currY;
        if (!scroller.isFinished()) {
            ((SeslNumberPicker) c0581a.f19914b).invalidate();
            return;
        }
        if (scroller == c0581a.f2425G) {
            if (!c0581a.m1593D(0)) {
                c0581a.m1616c0();
            }
            c0581a.m1604Q(0);
        } else if (c0581a.f2457W != 1) {
            c0581a.m1616c0();
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return ((SeslNumberPicker) this.f2405a.f19914b).getHeight();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return this.f2405a.f2423F;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        C0581a c0581a = this.f2405a;
        return ((c0581a.f2498o - c0581a.f2496n) + 1) * c0581a.f2419D;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i11;
        C0581a c0581a = this.f2405a;
        if (c0581a.m1602N()) {
            return super.dispatchHoverEvent(motionEvent);
        }
        if (!c0581a.f2470c1.isEnabled()) {
            return false;
        }
        int y6 = (int) motionEvent.getY();
        int i12 = 2;
        if (!c0581a.f2491k0) {
            if (y6 <= c0581a.f2465a0) {
                i12 = 1;
            } else if (c0581a.f2467b0 <= y6) {
                i12 = 3;
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7 || actionMasked == 9) {
            int i13 = c0581a.f2469c0;
            if (i13 != i12) {
                c0581a.f2469c0 = i12;
                C6583c0 c6583c0M1595F = c0581a.m1595F();
                c6583c0M1595F.m14648h(i12, 128);
                c6583c0M1595F.m14648h(i13, 256);
                return true;
            }
        } else {
            if (actionMasked != 10 || (i11 = c0581a.f2469c0) == Integer.MIN_VALUE) {
                return false;
            }
            if (i11 != Integer.MIN_VALUE) {
                c0581a.f2469c0 = Integer.MIN_VALUE;
                C6583c0 c6583c0M1595F2 = c0581a.m1595F();
                c6583c0M1595F2.m14648h(Integer.MIN_VALUE, 128);
                c6583c0M1595F2.m14648h(i11, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i11;
        C0581a c0581a = this.f2405a;
        EditText editText = c0581a.f2477f;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        int action = keyEvent.getAction();
        int keyCode = keyEvent.getKeyCode();
        c0581a.m1617d0(keyEvent, false);
        if (keyCode != 66 && keyCode != 160) {
            switch (keyCode) {
                case 19:
                case 20:
                    if (!c0581a.f2491k0) {
                        if (action == 0) {
                            if (keyCode == 20) {
                                int i12 = c0581a.f2478f0;
                                if (i12 == 1) {
                                    c0581a.f2478f0 = 2;
                                    seslNumberPicker.invalidate();
                                    return true;
                                }
                                if (i12 == 2 && (c0581a.f2451T || c0581a.f2500p != c0581a.f2498o)) {
                                    c0581a.f2478f0 = 3;
                                    seslNumberPicker.invalidate();
                                    return true;
                                }
                            } else if (keyCode == 19) {
                                int i13 = c0581a.f2478f0;
                                if (i13 != 2) {
                                    if (i13 == 3) {
                                        c0581a.f2478f0 = 2;
                                        seslNumberPicker.invalidate();
                                        return true;
                                    }
                                } else if (c0581a.f2451T || c0581a.f2500p != c0581a.f2496n) {
                                    c0581a.f2478f0 = 1;
                                    seslNumberPicker.invalidate();
                                    return true;
                                }
                            }
                        } else if (action == 1 && c0581a.f2470c1.isEnabled()) {
                            C6583c0 c6583c0M1595F = c0581a.m1595F();
                            if (c6583c0M1595F != null) {
                                c6583c0M1595F.performAction(c0581a.f2478f0, 64, null);
                            }
                            return true;
                        }
                    }
                    break;
                case 21:
                case 22:
                    if (action == 0) {
                        if (keyCode == 21) {
                            View viewFocusSearch = seslNumberPicker.focusSearch(17);
                            if (viewFocusSearch != null) {
                                viewFocusSearch.requestFocus(17);
                                return true;
                            }
                        } else if (keyCode == 22) {
                            View viewFocusSearch2 = seslNumberPicker.focusSearch(66);
                            if (viewFocusSearch2 != null) {
                                viewFocusSearch2.requestFocus(66);
                                return true;
                            }
                        }
                        return true;
                    }
                    break;
                case 23:
                    if (!c0581a.f2491k0) {
                        if (c0581a.f2478f0 != 2) {
                            if (c0581a.f2425G.isFinished()) {
                                i11 = c0581a.f2478f0;
                                if (i11 != 1) {
                                    c0581a.m1613Z(false);
                                    c0581a.m1591B(false);
                                    if (!c0581a.f2451T) {
                                        c0581a.f2478f0 = 2;
                                    }
                                    c0581a.m1613Z(true);
                                } else if (i11 == 3) {
                                    c0581a.m1613Z(false);
                                    c0581a.m1591B(true);
                                    if (!c0581a.f2451T) {
                                        c0581a.f2478f0 = 2;
                                    }
                                    c0581a.m1613Z(true);
                                }
                            }
                        } else if (c0581a.f2489j0) {
                            editText.setVisibility(0);
                            editText.requestFocus();
                            c0581a.m1612Y();
                            c0581a.m1607T();
                            return true;
                        }
                    }
                    break;
            }
        } else if (!c0581a.f2491k0 && action == 1) {
            if (c0581a.f2478f0 != 2) {
                if (c0581a.f2489j0) {
                    editText.setVisibility(0);
                    editText.requestFocus();
                    c0581a.m1612Y();
                    c0581a.m1607T();
                    return true;
                }
            } else if (c0581a.f2425G.isFinished()) {
                i11 = c0581a.f2478f0;
                if (i11 != 1) {
                    c0581a.m1613Z(false);
                    c0581a.m1591B(false);
                    if (!c0581a.f2451T && c0581a.f2500p == c0581a.f2496n + 1) {
                        c0581a.f2478f0 = 2;
                    }
                    c0581a.m1613Z(true);
                } else if (i11 == 3) {
                    c0581a.m1613Z(false);
                    c0581a.m1591B(true);
                    if (!c0581a.f2451T && c0581a.f2500p == c0581a.f2498o - 1) {
                        c0581a.f2478f0 = 2;
                    }
                    c0581a.m1613Z(true);
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0581a c0581a = this.f2405a;
        if (c0581a.f2489j0) {
            c0581a.m1617d0(keyEvent, true);
            if ((c0581a.f2477f.hasFocus() || (!c0581a.f2489j0 && ((SeslNumberPicker) c0581a.f19914b).hasFocus())) && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                c0581a.f2506s = true;
                c0581a.m1599J();
                c0581a.m1609V(false);
                return true;
            }
            c0581a.f2506s = false;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C0581a c0581a = this.f2405a;
        c0581a.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            c0581a.m1607T();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        C0581a c0581a = this.f2405a;
        c0581a.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            c0581a.m1607T();
        }
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        C0581a c0581a = this.f2405a;
        return c0581a.m1602N() ? super.getAccessibilityNodeProvider() : c0581a.m1595F();
    }

    public String[] getDisplayedValues() {
        return this.f2405a.f2494m;
    }

    public EditText getEditText() {
        return this.f2405a.f2477f;
    }

    public int[] getEnableStateSet() {
        return LinearLayout.ENABLED_STATE_SET;
    }

    public int getMaxValue() {
        return this.f2405a.f2498o;
    }

    public int getMinValue() {
        return this.f2405a.f2496n;
    }

    public int getPaintFlags() {
        return this.f2405a.f2520z.getFlags();
    }

    public int getValue() {
        return this.f2405a.f2500p;
    }

    public boolean getWrapSelectorWheel() {
        return this.f2405a.f2451T;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0581a c0581a = this.f2405a;
        ((SeslNumberPicker) c0581a.f19914b).getViewTreeObserver().addOnPreDrawListener(c0581a.f2497n0);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0581a c0581a = this.f2405a;
        EditText editText = c0581a.f2477f;
        boolean z9 = c0581a.f2422E0;
        boolean z11 = Settings.Global.getInt(((Context) c0581a.f19915c).getContentResolver(), "bold_text", 0) != 0;
        c0581a.f2422E0 = z11;
        if (z9 != z11) {
            c0581a.f2520z.setFakeBoldText(z11);
        }
        if (c0581a.f2416B0) {
            return;
        }
        if (!C0581a.m1587M()) {
            editText.setIncludeFontPadding(false);
            c0581a.m1610W();
            c0581a.m1615b0();
        } else {
            editText.setIncludeFontPadding(true);
            Typeface typeface = c0581a.f2430I0;
            c0581a.f2424F0 = typeface;
            c0581a.f2426G0 = Typeface.create(typeface, 0);
            c0581a.f2428H0 = Typeface.create(c0581a.f2424F0, 1);
            c0581a.m1610W();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        OnBackInvokedDispatcher onBackInvokedDispatcherM1596G;
        super.onDetachedFromWindow();
        C0581a c0581a = this.f2405a;
        c0581a.f2427H.abortAnimation();
        c0581a.f2458W0.mo1236c();
        c0581a.f2460X0 = false;
        c0581a.m1607T();
        ((SeslNumberPicker) c0581a.f19914b).getViewTreeObserver().removeOnPreDrawListener(c0581a.f2497n0);
        if (c0581a.f2473d1 == null || (onBackInvokedDispatcherM1596G = c0581a.m1596G()) == null) {
            return;
        }
        onBackInvokedDispatcherM1596G.unregisterOnBackInvokedCallback(c0581a.f2473d1);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0162  */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z9;
        C0581a c0581a = this.f2405a;
        if (c0581a.m1602N()) {
            super.onDraw(canvas);
            return;
        }
        float f11 = c0581a.f2446Q0;
        Rect rect = c0581a.f2417C;
        Paint paint = c0581a.f2520z;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        int right = seslNumberPicker.getRight();
        int left = seslNumberPicker.getLeft();
        int bottom = seslNumberPicker.getBottom();
        int top = seslNumberPicker.getTop();
        int i11 = right - left;
        float f12 = 2.0f;
        float f13 = i11 / 2.0f;
        float f14 = c0581a.f2423F - c0581a.f2419D;
        if (c0581a.f2457W == 0) {
            int i12 = c0581a.f2478f0;
            if (i12 == 1) {
                rect.set(0, 0, i11, c0581a.f2465a0);
            } else if (i12 == 2) {
                rect.set(0, c0581a.f2465a0, i11, c0581a.f2467b0);
            } else if (i12 == 3) {
                rect.set(0, c0581a.f2467b0, i11, bottom - top);
            }
            if (SeslStrokeDrawable.m823g()) {
                SeslStrokeDrawable seslStrokeDrawable = c0581a.f2415B;
                if (seslStrokeDrawable != null) {
                    seslStrokeDrawable.setState(seslNumberPicker.getDrawableState());
                    c0581a.f2415B.setBounds(rect);
                    c0581a.f2415B.draw(canvas);
                }
            } else {
                GradientDrawable gradientDrawable = c0581a.f2413A;
                if (gradientDrawable != null) {
                    gradientDrawable.setState(seslNumberPicker.getDrawableState());
                    c0581a.f2413A.setBounds(rect);
                    c0581a.f2413A.draw(canvas);
                }
            }
        }
        int[] iArr = c0581a.f2518y;
        int i13 = 0;
        while (i13 < iArr.length) {
            String string = (String) c0581a.f2516x.get(iArr[i13]);
            if (string != null && !string.isEmpty() && !c0581a.f2471d.isEmpty()) {
                StringBuilder sbM170v = AbstractC0073a.m170v(string);
                sbM170v.append(c0581a.f2471d);
                string = sbM170v.toString();
            }
            float f15 = c0581a.f2448R0;
            float f16 = c0581a.f2444P0;
            if (f15 < f16) {
                f15 = f16;
            }
            int iDescent = (int) ((((paint.descent() - paint.ascent()) / f12) + f14) - paint.descent());
            int i14 = c0581a.f2465a0;
            float f17 = f12;
            int i15 = c0581a.f2421E;
            if (f14 >= i14 - i15) {
                int i16 = c0581a.f2467b0;
                if (f14 > i15 + i16) {
                    z9 = false;
                    canvas.save();
                    paint.setAlpha((int) (f15 * 255.0f * f11));
                    paint.setTypeface(c0581a.f2426G0);
                    canvas.drawText(string, f13, iDescent, paint);
                    canvas.restore();
                } else if (f14 <= (i14 + i16) / f17) {
                    canvas.save();
                    canvas.clipRect(0, c0581a.f2465a0, right, c0581a.f2467b0);
                    paint.setColor(c0581a.f2515w0);
                    paint.setTypeface(c0581a.f2424F0);
                    float f18 = iDescent;
                    canvas.drawText(string, f13, f18, paint);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0, 0, right, c0581a.f2465a0);
                    paint.setTypeface(c0581a.f2426G0);
                    paint.setAlpha((int) (f15 * 255.0f * f11));
                    canvas.drawText(string, f13, f18, paint);
                    canvas.restore();
                    z9 = false;
                } else {
                    canvas.save();
                    z9 = false;
                    canvas.clipRect(0, c0581a.f2465a0, right, c0581a.f2467b0);
                    paint.setTypeface(c0581a.f2424F0);
                    paint.setColor(c0581a.f2515w0);
                    float f19 = iDescent;
                    canvas.drawText(string, f13, f19, paint);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0, c0581a.f2467b0, right, bottom);
                    paint.setAlpha((int) (f15 * 255.0f * f11));
                    paint.setTypeface(c0581a.f2426G0);
                    canvas.drawText(string, f13, f19, paint);
                    canvas.restore();
                }
            } else {
                z9 = false;
                canvas.save();
                paint.setAlpha((int) (f15 * 255.0f * f11));
                paint.setTypeface(c0581a.f2426G0);
                canvas.drawText(string, f13, iDescent, paint);
                canvas.restore();
            }
            f14 += c0581a.f2419D;
            i13++;
            f12 = f17;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        C6583c0 c6583c0M1595F;
        C6583c0 c6583c0M1595F2;
        C0581a c0581a = this.f2405a;
        EditText editText = c0581a.f2477f;
        AccessibilityManager accessibilityManager = c0581a.f2470c1;
        if (z9) {
            if (c0581a.f2491k0) {
                c0581a.f2478f0 = -1;
                if (editText.getVisibility() == 0) {
                    editText.requestFocus();
                }
            } else {
                c0581a.f2478f0 = 1;
                if (!c0581a.f2451T && c0581a.f2500p == c0581a.f2496n) {
                    c0581a.f2478f0 = 2;
                }
            }
            if (accessibilityManager.isEnabled() && (c6583c0M1595F = c0581a.m1595F()) != null) {
                if (c0581a.f2491k0) {
                    c0581a.f2478f0 = 2;
                }
                c6583c0M1595F.performAction(c0581a.f2478f0, 64, null);
            }
        } else {
            if (accessibilityManager.isEnabled() && (c6583c0M1595F2 = c0581a.m1595F()) != null) {
                if (c0581a.f2491k0) {
                    c0581a.f2478f0 = 2;
                }
                c6583c0M1595F2.performAction(c0581a.f2478f0, 128, null);
            }
            c0581a.f2478f0 = -1;
            c0581a.f2469c0 = Integer.MIN_VALUE;
        }
        ((SeslNumberPicker) c0581a.f19914b).invalidate();
        super.onFocusChanged(z9, i11, rect);
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        C0581a c0581a = this.f2405a;
        if (((SeslNumberPicker) c0581a.f19914b).isEnabled() && !c0581a.f2491k0 && !c0581a.f2507s0 && (motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                c0581a.m1613Z(false);
                c0581a.m1591B(axisValue < 0.0f);
                c0581a.m1613Z(true);
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        C0581a c0581a = this.f2405a;
        c0581a.getClass();
        accessibilityEvent.setClassName(NumberPicker.class.getName());
        accessibilityEvent.setScrollable(true);
        accessibilityEvent.setScrollY((c0581a.f2496n + c0581a.f2500p) * c0581a.f2419D);
        accessibilityEvent.setMaxScrollY((c0581a.f2498o - c0581a.f2496n) * c0581a.f2419D);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C0581a c0581a = this.f2405a;
        OverScroller overScroller = c0581a.f2427H;
        SpringAnimation springAnimation = c0581a.f2458W0;
        RunnableC6591g0 runnableC6591g0 = c0581a.f2484h0;
        Scroller scroller = c0581a.f2429I;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        if (!seslNumberPicker.isEnabled() || c0581a.f2491k0 || c0581a.f2507s0 || motionEvent.getActionMasked() != 0) {
            return false;
        }
        c0581a.m1607T();
        c0581a.f2477f.setVisibility(4);
        float y6 = motionEvent.getY();
        c0581a.f2439N = y6;
        c0581a.f2441O = y6;
        motionEvent.getEventTime();
        c0581a.f2459X = false;
        c0581a.f2461Y = false;
        c0581a.f2463Z = false;
        c0581a.f2438M0 = false;
        float f11 = c0581a.f2439N;
        if (f11 < c0581a.f2465a0) {
            c0581a.m1613Z(false);
            if (c0581a.f2457W == 0) {
                runnableC6591g0.m14650a();
                runnableC6591g0.f28778b = 1;
                runnableC6591g0.f28777a = 2;
                ((SeslNumberPicker) runnableC6591g0.f28779c.f19914b).postDelayed(runnableC6591g0, ViewConfiguration.getTapTimeout());
            }
        } else if (f11 > c0581a.f2467b0) {
            c0581a.m1613Z(false);
            if (c0581a.f2457W == 0) {
                runnableC6591g0.m14650a();
                runnableC6591g0.f28778b = 1;
                runnableC6591g0.f28777a = 1;
                ((SeslNumberPicker) runnableC6591g0.f28779c.f19914b).postDelayed(runnableC6591g0, ViewConfiguration.getTapTimeout());
            }
        }
        seslNumberPicker.getParent().requestDisallowInterceptTouchEvent(true);
        if (!c0581a.f2425G.isFinished()) {
            c0581a.f2425G.forceFinished(true);
            scroller.forceFinished(true);
            if (c0581a.f2457W == 2) {
                c0581a.f2425G.abortAnimation();
                scroller.abortAnimation();
            }
            c0581a.m1604Q(0);
            return true;
        }
        if (springAnimation.f1767f) {
            overScroller.forceFinished(true);
            scroller.forceFinished(true);
            springAnimation.mo1236c();
            c0581a.f2460X0 = false;
            if (c0581a.f2457W == 2) {
                overScroller.abortAnimation();
                scroller.abortAnimation();
            }
            c0581a.m1604Q(0);
            return true;
        }
        if (!scroller.isFinished()) {
            c0581a.f2425G.forceFinished(true);
            scroller.forceFinished(true);
            return true;
        }
        float f12 = c0581a.f2439N;
        if (f12 < c0581a.f2465a0) {
            if (c0581a.f2502q != 1) {
                c0581a.m1606S();
                return true;
            }
        } else {
            if (f12 <= c0581a.f2467b0) {
                c0581a.f2463Z = true;
                if (c0581a.f2502q != 1) {
                    c0581a.m1606S();
                    return true;
                }
                RunnableC6616y runnableC6616y = c0581a.f2437M;
                if (runnableC6616y == null) {
                    c0581a.f2437M = new RunnableC6616y(c0581a, 2);
                } else {
                    seslNumberPicker.removeCallbacks(runnableC6616y);
                }
                seslNumberPicker.postDelayed(c0581a.f2437M, ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (c0581a.f2502q != 1) {
                c0581a.m1606S();
            }
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        C0581a c0581a = this.f2405a;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        int measuredWidth = seslNumberPicker.getMeasuredWidth();
        int measuredHeight = seslNumberPicker.getMeasuredHeight();
        EditText editText = c0581a.f2477f;
        int measuredWidth2 = editText.getMeasuredWidth();
        int iMax = Math.max(editText.getMeasuredHeight(), (int) Math.floor(measuredHeight * c0581a.f2432J0));
        c0581a.f2434K0 = iMax;
        int i15 = (measuredWidth - measuredWidth2) / 2;
        int i16 = (measuredHeight - iMax) / 2;
        int i17 = iMax + i16;
        editText.layout(i15, i16, measuredWidth2 + i15, i17);
        if (z9) {
            Paint paint = c0581a.f2520z;
            if (c0581a.f2507s0) {
                if (!c0581a.m1603P(c0581a.f2425G)) {
                    c0581a.m1603P(c0581a.f2429I);
                }
                c0581a.m1614a0();
            } else {
                c0581a.m1601L();
            }
            int bottom = c0581a.f2492l + ((int) ((((seslNumberPicker.getBottom() - seslNumberPicker.getTop()) - (c0581a.f2492l * 3)) / 3) + 0.5f));
            c0581a.f2419D = bottom;
            int height = c0581a.f2434K0;
            if (height > bottom || c0581a.f2487i0) {
                height = seslNumberPicker.getHeight() / 3;
            }
            c0581a.f2436L0 = height;
            int top = ((c0581a.f2434K0 / 2) + editText.getTop()) - c0581a.f2419D;
            c0581a.f2421E = top;
            c0581a.f2423F = top;
            ((CustomEditText) editText).f2407b = ((int) (((paint.descent() - paint.ascent()) / 2.0f) - paint.descent())) - (editText.getBaseline() - (c0581a.f2434K0 / 2));
            if (c0581a.f2509t0) {
                ValueAnimator valueAnimator = c0581a.f2456V0;
                ValueAnimator valueAnimator2 = c0581a.f2454U0;
                ValueAnimator valueAnimator3 = c0581a.f2450S0;
                ValueAnimator valueAnimator4 = c0581a.f2452T0;
                if (!c0581a.f2491k0 && (c0581a.f2487i0 || c0581a.f2451T || c0581a.f2500p - c0581a.f2496n != 0)) {
                    if (valueAnimator4.isStarted()) {
                        valueAnimator4.cancel();
                    }
                    if (valueAnimator3.isStarted()) {
                        valueAnimator3.cancel();
                    }
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    seslNumberPicker.post(new RunnableC6616y(c0581a, 1));
                }
                c0581a.f2509t0 = false;
            }
            if (c0581a.f2434K0 <= c0581a.f2419D) {
                c0581a.f2465a0 = i16;
                c0581a.f2467b0 = i17;
            } else {
                int i18 = c0581a.f2436L0;
                c0581a.f2465a0 = i18;
                c0581a.f2467b0 = i18 * 2;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        C0581a c0581a = this.f2405a;
        int iM1588O = C0581a.m1588O(i11, c0581a.f2488j);
        int iM1588O2 = C0581a.m1588O(i12, c0581a.f2483h);
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        super.onMeasure(iM1588O, iM1588O2);
        int i13 = c0581a.f2486i;
        int measuredWidth = seslNumberPicker.getMeasuredWidth();
        if (i13 != -1) {
            measuredWidth = View.resolveSizeAndState(Math.max(i13, measuredWidth), i11, 0);
        }
        int i14 = c0581a.f2480g;
        int measuredHeight = seslNumberPicker.getMeasuredHeight();
        if (i14 != -1) {
            measuredHeight = View.resolveSizeAndState(Math.max(i14, measuredHeight), i12, 0);
        }
        seslNumberPicker.setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        C0581a c0581a = this.f2405a;
        c0581a.getClass();
        List<CharSequence> text = accessibilityEvent.getText();
        C6583c0 c6583c0M1595F = c0581a.m1595F();
        int i11 = C6583c0.f28758e;
        text.add(c6583c0M1595F.m14644c(true));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0581a c0581a = this.f2405a;
        RunnableC6591g0 runnableC6591g0 = c0581a.f2484h0;
        int i11 = c0581a.f2445Q;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        if (!seslNumberPicker.isEnabled() || c0581a.f2491k0 || c0581a.f2507s0) {
            return false;
        }
        if (c0581a.f2443P == null) {
            c0581a.f2443P = VelocityTracker.obtain();
        }
        c0581a.f2443P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            RunnableC6616y runnableC6616y = c0581a.f2437M;
            if (runnableC6616y != null) {
                seslNumberPicker.removeCallbacks(runnableC6616y);
            }
            RunnableC6616y runnableC6616y2 = c0581a.f2435L;
            if (runnableC6616y2 != null) {
                seslNumberPicker.removeCallbacks(runnableC6616y2);
            }
            if (!c0581a.f2461Y) {
                runnableC6591g0.m14650a();
                C0581a c0581a2 = runnableC6591g0.f28779c;
                VelocityTracker velocityTracker = c0581a.f2443P;
                velocityTracker.computeCurrentVelocity(1000, c0581a.f2449S);
                int yVelocity = (int) velocityTracker.getYVelocity();
                int y6 = (int) motionEvent.getY();
                int iAbs = (int) Math.abs(y6 - c0581a.f2439N);
                if (!c0581a.f2489j0 && c0581a.f2459X) {
                    c0581a.m1593D(0);
                    c0581a.m1613Z(true);
                    c0581a.m1604Q(0);
                } else if (Math.abs(yVelocity) <= c0581a.f2447R || Math.abs(yVelocity) <= c0581a.f2464Z0) {
                    if (iAbs > i11) {
                        if (c0581a.f2505r0) {
                            c0581a.m1612Y();
                            c0581a.f2505r0 = false;
                        }
                        c0581a.m1593D(iAbs);
                        c0581a.m1613Z(true);
                    } else if (c0581a.f2463Z) {
                        c0581a.f2463Z = false;
                        if (c0581a.f2489j0) {
                            c0581a.m1612Y();
                        }
                    } else {
                        if (y6 > c0581a.f2467b0) {
                            c0581a.m1591B(true);
                            runnableC6591g0.m14650a();
                            runnableC6591g0.f28778b = 2;
                            runnableC6591g0.f28777a = 1;
                            ((SeslNumberPicker) c0581a2.f19914b).post(runnableC6591g0);
                        } else if (y6 < c0581a.f2465a0) {
                            c0581a.m1591B(false);
                            runnableC6591g0.m14650a();
                            runnableC6591g0.f28778b = 2;
                            runnableC6591g0.f28777a = 2;
                            ((SeslNumberPicker) c0581a2.f19914b).post(runnableC6591g0);
                        } else {
                            c0581a.m1593D(iAbs);
                        }
                        c0581a.m1613Z(true);
                    }
                    c0581a.f2438M0 = false;
                    c0581a.m1604Q(0);
                } else if (iAbs > i11 || !c0581a.f2463Z) {
                    OverScroller overScroller = c0581a.f2427H;
                    SpringAnimation springAnimation = c0581a.f2458W0;
                    boolean z9 = c0581a.f2451T;
                    if (!z9 && yVelocity > 0 && c0581a.f2500p == c0581a.f2496n) {
                        c0581a.m1613Z(true);
                    } else if (z9 || yVelocity >= 0 || c0581a.f2500p != c0581a.f2498o) {
                        c0581a.f2431J = 0;
                        Math.abs(yVelocity);
                        c0581a.f2433K = c0581a.f2423F;
                        springAnimation.f1762a = yVelocity;
                        overScroller.forceFinished(true);
                        overScroller.fling(0, c0581a.f2423F, 0, yVelocity, 0, 0, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
                        int iRound = Math.round((overScroller.getFinalY() + c0581a.f2423F) / c0581a.f2419D);
                        int i12 = c0581a.f2419D;
                        int i13 = c0581a.f2421E;
                        int i14 = (iRound * i12) + i13;
                        float fMax = yVelocity > 0 ? Math.max(i14, i12 + i13) : Math.min(i14, (-i12) + i13);
                        springAnimation.m1240h(c0581a.f2423F);
                        c0581a.f2460X0 = true;
                        springAnimation.m1242j(fMax);
                        seslNumberPicker.invalidate();
                    } else {
                        c0581a.m1613Z(true);
                    }
                    c0581a.m1604Q(2);
                } else {
                    c0581a.f2463Z = false;
                    if (c0581a.f2489j0) {
                        c0581a.m1612Y();
                    }
                    c0581a.m1604Q(0);
                }
                c0581a.f2443P.recycle();
                c0581a.f2443P = null;
                return true;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                c0581a.m1593D(0);
                c0581a.m1613Z(true);
                c0581a.m1604Q(0);
                return true;
            }
        } else if (!c0581a.f2459X) {
            float y11 = motionEvent.getY();
            if (c0581a.f2457W == 1) {
                int i15 = (int) (y11 - c0581a.f2441O);
                c0581a.f2443P.computeCurrentVelocity(1000);
                c0581a.f2462Y0 = Math.abs(c0581a.f2443P.getYVelocity());
                c0581a.m1608U(i15);
                seslNumberPicker.invalidate();
            } else if (((int) Math.abs(y11 - c0581a.f2439N)) > i11) {
                c0581a.m1607T();
                c0581a.m1613Z(false);
                c0581a.m1604Q(1);
            }
            c0581a.f2441O = y11;
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        InputMethodManager inputMethodManager;
        super.onWindowFocusChanged(z9);
        C0581a c0581a = this.f2405a;
        Paint paint = c0581a.f2520z;
        OverScroller overScroller = c0581a.f2427H;
        Scroller scroller = c0581a.f2429I;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        EditText editText = c0581a.f2477f;
        if (z9 && c0581a.f2491k0 && editText.isFocused()) {
            seslNumberPicker.postDelayed(new RunnableC6616y(c0581a, 0), 20L);
        } else if (z9 && c0581a.f2491k0 && !editText.isFocused() && (inputMethodManager = (InputMethodManager) ((Context) c0581a.f19915c).getSystemService("input_method")) != null && inputMethodManager.isActive(editText)) {
            inputMethodManager.hideSoftInputFromWindow(seslNumberPicker.getWindowToken(), 0);
        }
        if (!c0581a.f2507s0) {
            if (!c0581a.f2425G.isFinished()) {
                c0581a.f2425G.forceFinished(true);
            }
            if (!scroller.isFinished()) {
                scroller.forceFinished(true);
            }
            if (!overScroller.isFinished()) {
                overScroller.forceFinished(true);
            }
            SpringAnimation springAnimation = c0581a.f2458W0;
            if (springAnimation.f1767f) {
                springAnimation.mo1236c();
                c0581a.f2460X0 = false;
            }
            c0581a.m1593D(0);
        }
        c0581a.f2420D0 = AbstractC12522mb.m22031b(editText);
        paint.setTextSize(c0581a.f2492l);
        paint.setTypeface(c0581a.f2424F0);
        c0581a.m1610W();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i11) {
        this.f2405a.getClass();
        super.onWindowVisibilityChanged(i11);
    }

    @Override // android.view.View
    public final boolean performClick() {
        C0581a c0581a = this.f2405a;
        if (c0581a.m1602N()) {
            return super.performClick();
        }
        if (super.performClick() || !c0581a.f2489j0) {
            return true;
        }
        c0581a.m1612Y();
        return true;
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        if (!super.performLongClick()) {
            C0581a c0581a = this.f2405a;
            c0581a.f2459X = true;
            if (c0581a.f2489j0) {
                c0581a.f2505r0 = true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void scrollBy(int i11, int i12) {
        this.f2405a.m1608U(i12);
    }

    public void setCustomIntervalValue(int i11) {
        this.f2405a.f2502q = i11;
    }

    public void setCustomNumberPickerIdleColor(int i11) {
        C0581a c0581a = this.f2405a;
        c0581a.f2477f.setTextColor(i11);
        c0581a.m1600K((Context) c0581a.f19915c);
        c0581a.f2520z.setColor(c0581a.f2515w0);
        c0581a.f2454U0.setIntValues(c0581a.f2517x0, c0581a.f2519y0);
        c0581a.f2456V0.setIntValues(c0581a.f2519y0, c0581a.f2517x0);
        ((SeslNumberPicker) c0581a.f19914b).invalidate();
    }

    public void setCustomNumberPickerScrollColor(int i11) {
        C0581a c0581a = this.f2405a;
        c0581a.f2418C0 = true;
        c0581a.f2521z0 = i11;
        c0581a.m1600K((Context) c0581a.f19915c);
        c0581a.f2454U0.setIntValues(c0581a.f2517x0, c0581a.f2519y0);
        c0581a.f2456V0.setIntValues(c0581a.f2519y0, c0581a.f2517x0);
        ((SeslNumberPicker) c0581a.f19914b).invalidate();
    }

    public void setCustomTalkbackFormatter(InterfaceC6608q interfaceC6608q) {
        this.f2405a.f2514w = interfaceC6608q;
    }

    public void setDateUnit(int i11) {
        C0581a c0581a = this.f2405a;
        Context context = (Context) c0581a.f19915c;
        if (i11 == -1) {
            c0581a.f2471d = "";
            return;
        }
        switch (i11) {
            case 997:
                c0581a.f2471d = context.getResources().getString(R.string.sesl_date_picker_day);
                break;
            case EDITION_PROTO2_VALUE:
                c0581a.f2471d = context.getResources().getString(R.string.sesl_date_picker_month);
                break;
            case 999:
                c0581a.f2471d = context.getResources().getString(R.string.sesl_date_picker_year);
                break;
        }
    }

    public void setDisplayedValues(String[] strArr) {
        C0581a c0581a = this.f2405a;
        EditText editText = c0581a.f2477f;
        if (c0581a.f2494m == strArr) {
            return;
        }
        c0581a.f2494m = strArr;
        if (strArr != null) {
            editText.setRawInputType(524289);
        } else {
            editText.setRawInputType(2);
        }
        c0581a.m1616c0();
        c0581a.m1601L();
        c0581a.m1615b0();
    }

    public void setEditTextMode(boolean z9) {
        this.f2405a.m1609V(z9);
    }

    public void setEditTextModeEnabled(boolean z9) {
        C0581a c0581a = this.f2405a;
        if (c0581a.f2489j0 == z9 || z9) {
            return;
        }
        if (c0581a.f2491k0) {
            c0581a.m1609V(false);
        }
        c0581a.f2477f.setAccessibilityDelegate(null);
        c0581a.f2489j0 = z9;
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        C0581a c0581a = this.f2405a;
        c0581a.f2477f.setEnabled(z9);
        if (z9 || c0581a.f2457W == 0) {
            return;
        }
        c0581a.m1614a0();
        c0581a.m1604Q(0);
    }

    public void setErrorToastMessage(String str) {
        C0581a c0581a = this.f2405a;
        c0581a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c0581a.f2466a1 = str;
    }

    public void setFormatter(InterfaceC6609r interfaceC6609r) {
        C0581a c0581a = this.f2405a;
        if (interfaceC6609r == c0581a.f2512v) {
            return;
        }
        c0581a.f2512v = interfaceC6609r;
        c0581a.m1601L();
        c0581a.m1616c0();
    }

    public void setMaxInputLength(int i11) {
        EditText editText = this.f2405a.f2477f;
        editText.setFilters(new InputFilter[]{editText.getFilters()[0], new InputFilter.LengthFilter(i11)});
    }

    public void setMaxValue(int i11) {
        C0581a c0581a = this.f2405a;
        if (c0581a.f2498o == i11) {
            return;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("maxValue must be >= 0");
        }
        boolean z9 = c0581a.f2451T;
        int i12 = c0581a.f2502q;
        if (i12 == 1 || ((z9 ? 1 : 0) + i11) % i12 == 0) {
            c0581a.f2498o = i11;
            if (i11 < c0581a.f2500p) {
                c0581a.f2500p = i11;
            }
            c0581a.m1618e0();
            c0581a.m1601L();
            c0581a.m1616c0();
            c0581a.m1615b0();
            ((SeslNumberPicker) c0581a.f19914b).invalidate();
        }
    }

    public void setMinValue(int i11) {
        C0581a c0581a = this.f2405a;
        if (c0581a.f2496n == i11) {
            return;
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("minValue must be >= 0");
        }
        int i12 = c0581a.f2502q;
        if (i12 == 1 || i11 % i12 == 0) {
            c0581a.f2496n = i11;
            if (i11 > c0581a.f2500p) {
                c0581a.f2500p = i11;
            }
            c0581a.m1618e0();
            c0581a.m1601L();
            c0581a.m1616c0();
            c0581a.m1615b0();
            ((SeslNumberPicker) c0581a.f19914b).invalidate();
        }
    }

    public void setOnEditTextModeChangedListener(InterfaceC6610s interfaceC6610s) {
        this.f2405a.f2510u = interfaceC6610s;
    }

    public void setOnLongPressUpdateInterval(long j11) {
    }

    public void setOnScrollListener(InterfaceC6611t interfaceC6611t) {
        this.f2405a.getClass();
    }

    public void setOnValueChangedListener(InterfaceC6612u interfaceC6612u) {
        this.f2405a.f2508t = interfaceC6612u;
    }

    public void setPaintFlags(int i11) {
        C0581a c0581a = this.f2405a;
        Paint paint = c0581a.f2520z;
        if (paint.getFlags() != i11) {
            paint.setFlags(i11);
            c0581a.f2477f.setPaintFlags(i11);
            c0581a.m1615b0();
        }
    }

    public void setPickerContentDescription(String str) {
        C0581a c0581a = this.f2405a;
        c0581a.f2474e = str;
        ((CustomEditText) c0581a.f2477f).f2406a = str;
    }

    public void setSkipValuesOnLongPressEnabled(boolean z9) {
    }

    public void setSubTextSize(float f11) {
        this.f2405a.getClass();
    }

    public void setSubTextTypeface(Typeface typeface) {
        C0581a c0581a = this.f2405a;
        c0581a.f2416B0 = true;
        c0581a.f2426G0 = typeface;
        c0581a.f2520z.setTypeface(c0581a.f2424F0);
        c0581a.f2428H0 = Typeface.create(c0581a.f2424F0, 1);
        c0581a.m1610W();
        c0581a.m1615b0();
    }

    public void setTextSize(float f11) {
        C0581a c0581a = this.f2405a;
        int iApplyDimension = (int) TypedValue.applyDimension(1, f11, ((Context) c0581a.f19915c).getResources().getDisplayMetrics());
        c0581a.f2492l = iApplyDimension;
        c0581a.f2520z.setTextSize(iApplyDimension);
        c0581a.f2477f.setTextSize(0, c0581a.f2492l);
        c0581a.m1615b0();
    }

    public void setTextTypeface(Typeface typeface) {
        C0581a c0581a = this.f2405a;
        c0581a.f2416B0 = true;
        c0581a.f2424F0 = typeface;
        c0581a.f2426G0 = Typeface.create(typeface, 0);
        c0581a.f2520z.setTypeface(c0581a.f2424F0);
        c0581a.f2428H0 = Typeface.create(c0581a.f2424F0, 1);
        c0581a.m1610W();
        c0581a.m1615b0();
    }

    public void setValue(int i11) {
        C0581a c0581a = this.f2405a;
        if (!c0581a.f2425G.isFinished() || c0581a.f2458W0.f1767f) {
            c0581a.m1614a0();
        }
        c0581a.m1611X(i11, false);
    }

    public void setWrapSelectorWheel(boolean z9) {
        C0581a c0581a = this.f2405a;
        c0581a.f2453U = z9;
        c0581a.m1618e0();
    }

    public SeslNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeslNumberPicker(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslNumberPicker(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2405a = new C0581a(this, context, attributeSet, i11, i12);
    }
}
