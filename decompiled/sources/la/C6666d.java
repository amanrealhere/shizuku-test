package la;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.samsung.android.ocr.AbstractC2834b;
import fj.RunnableC4750h;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p089da.AbstractC3985a;
import p191hb.AbstractC5393y;
import p191hb.C5369a;
import p191hb.C5377i;
import p191hb.C5380l;
import p191hb.C5381m;
import p191hb.C5392x;
import p191hb.InterfaceC5391w;
import p234j5.C6099a;
import p315n4.C7476g;
import p320nb.AbstractC7520a;
import p403qr.C8626f1;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p491v.C10581r;
import p522w9.AbstractC11216o1;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11411yc;

/* JADX INFO: renamed from: la.d */
/* JADX INFO: loaded from: classes.dex */
public class C6666d extends C10581r implements Checkable, InterfaceC5391w {

    /* JADX INFO: renamed from: w2 */
    public static final int[] f29063w2 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: x2 */
    public static final int[] f29064x2 = {R.attr.state_checked};

    /* JADX INFO: renamed from: H */
    public ColorStateList f29065H;

    /* JADX INFO: renamed from: L */
    public Drawable f29066L;

    /* JADX INFO: renamed from: M */
    public String f29067M;

    /* JADX INFO: renamed from: Q */
    public int f29068Q;

    /* JADX INFO: renamed from: V1 */
    public int f29069V1;

    /* JADX INFO: renamed from: e */
    public final C6667e f29070e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f29071f;

    /* JADX INFO: renamed from: h2 */
    public int f29072h2;

    /* JADX INFO: renamed from: i2 */
    public int f29073i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f29074j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f29075k2;

    /* JADX INFO: renamed from: l2 */
    public int f29076l2;

    /* JADX INFO: renamed from: m2 */
    public int f29077m2;

    /* JADX INFO: renamed from: n2 */
    public float f29078n2;

    /* JADX INFO: renamed from: o2 */
    public int f29079o2;

    /* JADX INFO: renamed from: p2 */
    public int f29080p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f29081q2;

    /* JADX INFO: renamed from: r2 */
    public int f29082r2;

    /* JADX INFO: renamed from: s */
    public PorterDuff.Mode f29083s;

    /* JADX INFO: renamed from: s2 */
    public int f29084s2;

    /* JADX INFO: renamed from: t2 */
    public int f29085t2;

    /* JADX INFO: renamed from: u2 */
    public float f29086u2;

    /* JADX INFO: renamed from: v2 */
    public float f29087v2;

    /* JADX WARN: Code duplicated, block: B:12:0x00a0  */
    public C6666d(Context context, AttributeSet attributeSet) {
        C5392x c5392x;
        int next;
        int resourceId;
        Drawable drawableM20516a;
        super(AbstractC7520a.m16048b(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.materialButtonStyle, com.samsung.android.app.smartcapture.R.style.Widget_MaterialComponents_Button, new int[]{com.samsung.android.app.smartcapture.R.attr.materialSizeOverlay}), attributeSet, com.samsung.android.app.smartcapture.R.attr.materialButtonStyle);
        this.f29071f = new LinkedHashSet();
        this.f29074j2 = false;
        this.f29075k2 = false;
        this.f29077m2 = -1;
        this.f29078n2 = -1.0f;
        this.f29079o2 = -1;
        this.f29080p2 = -1;
        this.f29084s2 = -1;
        Context context2 = getContext();
        TypedArray typedArrayM18235e = AbstractC8939k.m18235e(context2, attributeSet, AbstractC3985a.f20728m, com.samsung.android.app.smartcapture.R.attr.materialButtonStyle, com.samsung.android.app.smartcapture.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f29073i2 = typedArrayM18235e.getDimensionPixelSize(13, 0);
        this.f29083s = AbstractC8939k.m18236f(typedArrayM18235e.getInt(16, -1), PorterDuff.Mode.SRC_IN);
        this.f29065H = AbstractC10248r8.m19518a(getContext(), typedArrayM18235e, 15);
        this.f29066L = (!typedArrayM18235e.hasValue(11) || (resourceId = typedArrayM18235e.getResourceId(11, 0)) == 0 || (drawableM20516a = AbstractC11227oc.m20516a(getContext(), resourceId)) == null) ? typedArrayM18235e.getDrawable(11) : drawableM20516a;
        this.f29076l2 = typedArrayM18235e.getInteger(12, 1);
        this.f29068Q = typedArrayM18235e.getDimensionPixelSize(14, 0);
        int resourceId2 = typedArrayM18235e.getResourceId(19, 0);
        if (resourceId2 != 0 && Objects.equals(context2.getResources().getResourceTypeName(resourceId2), "xml")) {
            C8626f1 c8626f1 = new C8626f1();
            c8626f1.f36354b = new C5381m();
            c8626f1.f36355c = new int[10][];
            c8626f1.f36356d = new C5381m[10];
            try {
                XmlResourceParser xml = context2.getResources().getXml(resourceId2);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (xml.getName().equals("selector")) {
                        C5392x.m12911a(c8626f1, context2, xml, attributeSetAsAttributeSet, context2.getTheme());
                    }
                    xml.close();
                    if (c8626f1.f36353a == 0) {
                        c5392x = null;
                    } else {
                        c5392x = new C5392x(c8626f1);
                    }
                } catch (Throwable th2) {
                    if (xml == null) {
                        throw th2;
                    }
                    try {
                        xml.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                c8626f1.f36354b = new C5381m();
                c8626f1.f36355c = new int[10][];
                c8626f1.f36356d = new C5381m[10];
            }
        } else {
            c5392x = null;
        }
        C5381m c5381mM12889a = c5392x != null ? c5392x.f25010b : C5381m.m12894b(context2, attributeSet, com.samsung.android.app.smartcapture.R.attr.materialButtonStyle, com.samsung.android.app.smartcapture.R.style.Widget_MaterialComponents_Button).m12889a();
        boolean z9 = typedArrayM18235e.getBoolean(17, false);
        C6667e c6667e = new C6667e(this, c5381mM12889a);
        this.f29070e = c6667e;
        c6667e.f29093f = typedArrayM18235e.getDimensionPixelOffset(2, 0);
        c6667e.f29094g = typedArrayM18235e.getDimensionPixelOffset(3, 0);
        c6667e.f29095h = typedArrayM18235e.getDimensionPixelOffset(4, 0);
        c6667e.f29096i = typedArrayM18235e.getDimensionPixelOffset(5, 0);
        if (typedArrayM18235e.hasValue(9)) {
            int dimensionPixelSize = typedArrayM18235e.getDimensionPixelSize(9, -1);
            c6667e.f29097j = dimensionPixelSize;
            float f11 = dimensionPixelSize;
            C5380l c5380lM12898f = c6667e.f29089b.m12898f();
            c5380lM12898f.f24956e = new C5369a(f11);
            c5380lM12898f.f24957f = new C5369a(f11);
            c5380lM12898f.f24958g = new C5369a(f11);
            c5380lM12898f.f24959h = new C5369a(f11);
            c6667e.f29089b = c5380lM12898f.m12889a();
            c6667e.f29090c = null;
            c6667e.m14761d();
            c6667e.f29106s = true;
        }
        c6667e.f29098k = typedArrayM18235e.getDimensionPixelSize(22, 0);
        c6667e.f29099l = AbstractC8939k.m18236f(typedArrayM18235e.getInt(8, -1), PorterDuff.Mode.SRC_IN);
        c6667e.f29100m = AbstractC10248r8.m19518a(getContext(), typedArrayM18235e, 7);
        c6667e.f29101n = AbstractC10248r8.m19518a(getContext(), typedArrayM18235e, 21);
        c6667e.f29102o = AbstractC10248r8.m19518a(getContext(), typedArrayM18235e, 18);
        c6667e.f29107t = typedArrayM18235e.getBoolean(6, false);
        c6667e.f29110w = typedArrayM18235e.getDimensionPixelSize(10, 0);
        c6667e.f29108u = typedArrayM18235e.getBoolean(23, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayM18235e.hasValue(0)) {
            c6667e.f29105r = true;
            setSupportBackgroundTintList(c6667e.f29100m);
            setSupportBackgroundTintMode(c6667e.f29099l);
        } else {
            c6667e.m14760c();
        }
        setPaddingRelative(paddingStart + c6667e.f29093f, paddingTop + c6667e.f29095h, paddingEnd + c6667e.f29094g, paddingBottom + c6667e.f29096i);
        setCheckedInternal(typedArrayM18235e.getBoolean(1, false));
        if (c5392x != null) {
            c6667e.f29091d = m14752d();
            if (c6667e.f29090c != null) {
                c6667e.m14761d();
            }
            c6667e.f29090c = c5392x;
            c6667e.m14761d();
        }
        setOpticalCenterEnabled(z9);
        typedArrayM18235e.recycle();
        setCompoundDrawablePadding(this.f29073i2);
        m14755g(this.f29066L != null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14749a(C6666d c6666d) {
        c6666d.f29082r2 = c6666d.getOpticalCenterShift();
        c6666d.m14757i();
        c6666d.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.f29086u2;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < lineCount; i11++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i11));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z9) {
        C6667e c6667e = this.f29070e;
        if (c6667e == null || !c6667e.f29107t || this.f29074j2 == z9) {
            return;
        }
        this.f29074j2 = z9;
        refreshDrawableState();
        getParent();
        if (this.f29075k2) {
            return;
        }
        this.f29075k2 = true;
        Iterator it = this.f29071f.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        this.f29075k2 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f11) {
        if (this.f29086u2 != f11) {
            this.f29086u2 = f11;
            m14757i();
            invalidate();
            getParent();
        }
    }

    /* JADX INFO: renamed from: d */
    public final C7476g m14752d() {
        Context context = getContext();
        TypedValue typedValueM19507a = AbstractC10238q8.m19507a(context, com.samsung.android.app.smartcapture.R.attr.motionSpringFastSpatial);
        int[] iArr = AbstractC3985a.f20732q;
        TypedArray typedArrayObtainStyledAttributes = typedValueM19507a == null ? context.obtainStyledAttributes(null, iArr, 0, com.samsung.android.app.smartcapture.R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueM19507a.resourceId, iArr);
        C7476g c7476g = new C7476g();
        try {
            float f11 = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f11 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f12 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f12 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            c7476g.m16002b(f11);
            c7476g.m16001a(f12);
            typedArrayObtainStyledAttributes.recycle();
            return c7476g;
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m14753e() {
        C6667e c6667e = this.f29070e;
        return (c6667e == null || c6667e.f29105r) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public final void m14754f() {
        int i11 = this.f29076l2;
        if (i11 == 1 || i11 == 2) {
            setCompoundDrawablesRelative(this.f29066L, null, null, null);
            return;
        }
        if (i11 == 3 || i11 == 4) {
            setCompoundDrawablesRelative(null, null, this.f29066L, null);
        } else if (i11 == 16 || i11 == 32) {
            setCompoundDrawablesRelative(null, this.f29066L, null, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14755g(boolean z9) {
        Drawable drawable = this.f29066L;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f29066L = drawableMutate;
            drawableMutate.setTintList(this.f29065H);
            PorterDuff.Mode mode = this.f29083s;
            if (mode != null) {
                this.f29066L.setTintMode(mode);
            }
            int intrinsicWidth = this.f29068Q;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f29066L.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f29068Q;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f29066L.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f29066L;
            int i11 = this.f29069V1;
            int i12 = this.f29072h2;
            drawable2.setBounds(i11, i12, intrinsicWidth + i11, intrinsicHeight + i12);
            this.f29066L.setVisible(true, z9);
        }
        if (z9) {
            m14754f();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i13 = this.f29076l2;
        if (((i13 == 1 || i13 == 2) && drawable3 != this.f29066L) || (((i13 == 3 || i13 == 4) && drawable5 != this.f29066L) || ((i13 == 16 || i13 == 32) && drawable4 != this.f29066L))) {
            m14754f();
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f29067M)) {
            return this.f29067M;
        }
        C6667e c6667e = this.f29070e;
        return ((c6667e == null || !c6667e.f29107t) ? Button.class : CompoundButton.class).getName();
    }

    public int getAllowedWidthDecrease() {
        return this.f29084s2;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m14753e()) {
            return this.f29070e.f29097j;
        }
        return 0;
    }

    public C7476g getCornerSpringForce() {
        return this.f29070e.f29091d;
    }

    public Drawable getIcon() {
        return this.f29066L;
    }

    public int getIconGravity() {
        return this.f29076l2;
    }

    public int getIconPadding() {
        return this.f29073i2;
    }

    public int getIconSize() {
        return this.f29068Q;
    }

    public ColorStateList getIconTint() {
        return this.f29065H;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f29083s;
    }

    public int getInsetBottom() {
        return this.f29070e.f29096i;
    }

    public int getInsetTop() {
        return this.f29070e.f29095h;
    }

    public ColorStateList getRippleColor() {
        if (m14753e()) {
            return this.f29070e.f29102o;
        }
        return null;
    }

    public C5381m getShapeAppearanceModel() {
        if (m14753e()) {
            return this.f29070e.f29089b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public C5392x getStateListShapeAppearanceModel() {
        if (m14753e()) {
            return this.f29070e.f29090c;
        }
        throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m14753e()) {
            return this.f29070e.f29101n;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m14753e()) {
            return this.f29070e.f29098k;
        }
        return 0;
    }

    @Override // p491v.C10581r
    public ColorStateList getSupportBackgroundTintList() {
        return m14753e() ? this.f29070e.f29100m : super.getSupportBackgroundTintList();
    }

    @Override // p491v.C10581r
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m14753e() ? this.f29070e.f29099l : super.getSupportBackgroundTintMode();
    }

    /* JADX INFO: renamed from: h */
    public final void m14756h(int i11, int i12) {
        if (this.f29066L == null || getLayout() == null) {
            return;
        }
        int i13 = this.f29076l2;
        if (i13 != 1 && i13 != 2 && i13 != 3 && i13 != 4) {
            if (i13 == 16 || i13 == 32) {
                this.f29069V1 = 0;
                if (i13 == 16) {
                    this.f29072h2 = 0;
                    m14755g(false);
                    return;
                }
                int intrinsicHeight = this.f29068Q;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f29066L.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i12 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f29073i2) - getPaddingBottom()) / 2);
                if (this.f29072h2 != iMax) {
                    this.f29072h2 = iMax;
                    m14755g(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f29072h2 = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i14 = this.f29076l2;
        if (i14 == 1 || i14 == 3 || ((i14 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i14 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f29069V1 = 0;
            m14755g(false);
            return;
        }
        int intrinsicWidth = this.f29068Q;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f29066L.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i11 - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.f29073i2) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f29076l2 == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f29069V1 != textLayoutWidth) {
            this.f29069V1 = textLayoutWidth;
            m14755g(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m14757i() {
        int i11 = (int) (this.f29086u2 - this.f29087v2);
        int i12 = (i11 / 2) + this.f29082r2;
        getLayoutParams().width = (int) (this.f29078n2 + i11);
        setPaddingRelative(this.f29079o2 + i12, getPaddingTop(), (this.f29080p2 + i11) - i12, getPaddingBottom());
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f29074j2;
    }

    @Override // p491v.C10581r, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m14753e()) {
            AbstractC11216o1.m20513b(this, this.f29070e.m14758a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        C6667e c6667e = this.f29070e;
        if (c6667e != null && c6667e.f29107t) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f29063w2);
        }
        if (this.f29074j2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f29064x2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p491v.C10581r, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f29074j2);
    }

    @Override // p491v.C10581r, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        C6667e c6667e = this.f29070e;
        accessibilityNodeInfo.setCheckable(c6667e != null && c6667e.f29107t);
        accessibilityNodeInfo.setChecked(this.f29074j2);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p491v.C10581r, android.widget.TextView, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int i15;
        super.onLayout(z9, i11, i12, i13, i14);
        m14756h(getMeasuredWidth(), getMeasuredHeight());
        int i16 = getResources().getConfiguration().orientation;
        if (this.f29077m2 != i16) {
            this.f29077m2 = i16;
            this.f29078n2 = -1.0f;
        }
        if (this.f29078n2 == -1.0f) {
            this.f29078n2 = getMeasuredWidth();
            getParent();
        }
        if (this.f29084s2 == -1) {
            if (this.f29066L == null) {
                i15 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f29068Q;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f29066L.getIntrinsicWidth();
                }
                i15 = iconPadding + intrinsicWidth;
            }
            this.f29084s2 = (getMeasuredWidth() - getTextLayoutWidth()) - i15;
        }
        if (this.f29079o2 == -1) {
            this.f29079o2 = getPaddingStart();
        }
        if (this.f29080p2 == -1) {
            this.f29080p2 = getPaddingEnd();
        }
        getParent();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C6665c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C6665c c6665c = (C6665c) parcelable;
        super.onRestoreInstanceState(c6665c.f23778a);
        setChecked(c6665c.f29062c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C6665c c6665c = new C6665c(super.onSaveInstanceState());
        c6665c.f29062c = this.f29074j2;
        return c6665c;
    }

    @Override // p491v.C10581r, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        m14756h(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.f29070e.f29108u) {
            toggle();
        }
        return super.performClick();
    }

    @Override // p491v.C10581r, android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f29066L != null) {
            if (this.f29066L.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f29067M = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        if (!m14753e()) {
            super.setBackgroundColor(i11);
            return;
        }
        C6667e c6667e = this.f29070e;
        if (c6667e.m14758a(false) != null) {
            c6667e.m14758a(false).setTint(i11);
        }
    }

    @Override // p491v.C10581r, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m14753e()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        C6667e c6667e = this.f29070e;
        c6667e.f29105r = true;
        C6666d c6666d = c6667e.f29088a;
        c6666d.setSupportBackgroundTintList(c6667e.f29100m);
        c6666d.setSupportBackgroundTintMode(c6667e.f29099l);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p491v.C10581r, android.view.View
    public void setBackgroundResource(int i11) {
        setBackgroundDrawable(i11 != 0 ? AbstractC11227oc.m20516a(getContext(), i11) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z9) {
        if (m14753e()) {
            this.f29070e.f29107t = z9;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z9) {
        setCheckedInternal(z9);
    }

    public void setCornerRadius(int i11) {
        if (m14753e()) {
            C6667e c6667e = this.f29070e;
            if (c6667e.f29106s && c6667e.f29097j == i11) {
                return;
            }
            c6667e.f29097j = i11;
            c6667e.f29106s = true;
            float f11 = i11;
            C5380l c5380lM12898f = c6667e.f29089b.m12898f();
            c5380lM12898f.f24956e = new C5369a(f11);
            c5380lM12898f.f24957f = new C5369a(f11);
            c5380lM12898f.f24958g = new C5369a(f11);
            c5380lM12898f.f24959h = new C5369a(f11);
            c6667e.f29089b = c5380lM12898f.m12889a();
            c6667e.f29090c = null;
            c6667e.m14761d();
        }
    }

    public void setCornerRadiusResource(int i11) {
        if (m14753e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCornerSpringForce(C7476g c7476g) {
        C6667e c6667e = this.f29070e;
        c6667e.f29091d = c7476g;
        if (c6667e.f29090c != null) {
            c6667e.m14761d();
        }
    }

    public void setDisplayedWidthDecrease(int i11) {
        this.f29087v2 = Math.min(i11, this.f29084s2);
        m14757i();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        if (m14753e()) {
            this.f29070e.m14758a(false).m12881i(f11);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f29066L != drawable) {
            this.f29066L = drawable;
            m14755g(true);
            m14756h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i11) {
        if (this.f29076l2 != i11) {
            this.f29076l2 = i11;
            m14756h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i11) {
        if (this.f29073i2 != i11) {
            this.f29073i2 = i11;
            setCompoundDrawablePadding(i11);
        }
    }

    public void setIconResource(int i11) {
        setIcon(i11 != 0 ? AbstractC11227oc.m20516a(getContext(), i11) : null);
    }

    public void setIconSize(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f29068Q != i11) {
            this.f29068Q = i11;
            m14755g(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f29065H != colorStateList) {
            this.f29065H = colorStateList;
            m14755g(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f29083s != mode) {
            this.f29083s = mode;
            m14755g(false);
        }
    }

    public void setIconTintResource(int i11) {
        setIconTint(AbstractC11411yc.m20680a(getContext(), i11));
    }

    public void setInsetBottom(int i11) {
        C6667e c6667e = this.f29070e;
        c6667e.m14759b(c6667e.f29095h, i11);
    }

    public void setInsetTop(int i11) {
        C6667e c6667e = this.f29070e;
        c6667e.m14759b(i11, c6667e.f29096i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC6664b interfaceC6664b) {
    }

    public void setOpticalCenterEnabled(boolean z9) {
        if (this.f29081q2 != z9) {
            this.f29081q2 = z9;
            C6667e c6667e = this.f29070e;
            if (z9) {
                C6099a c6099a = new C6099a(3, this);
                c6667e.f29092e = c6099a;
                C5377i c5377iM14758a = c6667e.m14758a(false);
                if (c5377iM14758a != null) {
                    c5377iM14758a.f24950u2 = c6099a;
                }
            } else {
                c6667e.f29092e = null;
                C5377i c5377iM14758a2 = c6667e.m14758a(false);
                if (c5377iM14758a2 != null) {
                    c5377iM14758a2.f24950u2 = null;
                }
            }
            post(new RunnableC4750h(18, this));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z9) {
        super.setPressed(z9);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m14753e()) {
            C6667e c6667e = this.f29070e;
            C6666d c6666d = c6667e.f29088a;
            if (c6667e.f29102o != colorStateList) {
                c6667e.f29102o = colorStateList;
                if (c6666d.getBackground() instanceof RippleDrawable) {
                    RippleDrawable rippleDrawable = (RippleDrawable) c6666d.getBackground();
                    if (colorStateList == null) {
                        colorStateList = ColorStateList.valueOf(0);
                    }
                    rippleDrawable.setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i11) {
        if (m14753e()) {
            setRippleColor(AbstractC11411yc.m20680a(getContext(), i11));
        }
    }

    @Override // p191hb.InterfaceC5391w
    public void setShapeAppearanceModel(C5381m c5381m) {
        if (!m14753e()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        C6667e c6667e = this.f29070e;
        c6667e.f29089b = c5381m;
        c6667e.f29090c = null;
        c6667e.m14761d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z9) {
        if (m14753e()) {
            C6667e c6667e = this.f29070e;
            c6667e.f29104q = z9;
            c6667e.m14762e();
        }
    }

    public void setSizeChange(AbstractC5393y abstractC5393y) {
    }

    public void setStateListShapeAppearanceModel(C5392x c5392x) {
        if (!m14753e()) {
            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        C6667e c6667e = this.f29070e;
        if (c6667e.f29091d == null && c5392x.f25009a > 1) {
            c6667e.f29091d = m14752d();
            if (c6667e.f29090c != null) {
                c6667e.m14761d();
            }
        }
        c6667e.f29090c = c5392x;
        c6667e.m14761d();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m14753e()) {
            C6667e c6667e = this.f29070e;
            if (c6667e.f29101n != colorStateList) {
                c6667e.f29101n = colorStateList;
                c6667e.m14762e();
            }
        }
    }

    public void setStrokeColorResource(int i11) {
        if (m14753e()) {
            setStrokeColor(AbstractC11411yc.m20680a(getContext(), i11));
        }
    }

    public void setStrokeWidth(int i11) {
        if (m14753e()) {
            C6667e c6667e = this.f29070e;
            if (c6667e.f29098k != i11) {
                c6667e.f29098k = i11;
                c6667e.m14762e();
            }
        }
    }

    public void setStrokeWidthResource(int i11) {
        if (m14753e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i11));
        }
    }

    @Override // p491v.C10581r
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m14753e()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        C6667e c6667e = this.f29070e;
        if (c6667e.f29100m != colorStateList) {
            c6667e.f29100m = colorStateList;
            if (c6667e.m14758a(false) != null) {
                c6667e.m14758a(false).setTintList(c6667e.f29100m);
            }
        }
    }

    @Override // p491v.C10581r
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m14753e()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        C6667e c6667e = this.f29070e;
        if (c6667e.f29099l != mode) {
            c6667e.f29099l = mode;
            if (c6667e.m14758a(false) == null || c6667e.f29099l == null) {
                return;
            }
            c6667e.m14758a(false).setTintMode(c6667e.f29099l);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i11) {
        super.setTextAlignment(i11);
        m14756h(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z9) {
        this.f29070e.f29108u = z9;
    }

    @Override // android.widget.TextView
    public void setWidth(int i11) {
        this.f29078n2 = -1.0f;
        super.setWidth(i11);
    }

    public void setWidthChangeMax(int i11) {
        if (this.f29085t2 != i11) {
            this.f29085t2 = i11;
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f29074j2);
    }
}
