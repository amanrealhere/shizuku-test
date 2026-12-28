package p491v;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: v.q1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10578q1 extends ViewGroup {

    /* JADX INFO: renamed from: H */
    public boolean f42270H;

    /* JADX INFO: renamed from: L */
    public int[] f42271L;

    /* JADX INFO: renamed from: M */
    public int[] f42272M;

    /* JADX INFO: renamed from: Q */
    public Drawable f42273Q;

    /* JADX INFO: renamed from: V1 */
    public int f42274V1;

    /* JADX INFO: renamed from: a */
    public boolean f42275a;

    /* JADX INFO: renamed from: b */
    public int f42276b;

    /* JADX INFO: renamed from: c */
    public int f42277c;

    /* JADX INFO: renamed from: d */
    public int f42278d;

    /* JADX INFO: renamed from: e */
    public int f42279e;

    /* JADX INFO: renamed from: f */
    public int f42280f;

    /* JADX INFO: renamed from: h2 */
    public int f42281h2;

    /* JADX INFO: renamed from: i2 */
    public int f42282i2;

    /* JADX INFO: renamed from: j2 */
    public int f42283j2;

    /* JADX INFO: renamed from: s */
    public float f42284s;

    public AbstractC10578q1(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f42275a = true;
        this.f42276b = -1;
        this.f42277c = 0;
        this.f42279e = 8388659;
        int[] iArr = AbstractC5200a.f24270n;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArray, i11, 0);
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        int i12 = typedArray2.getInt(1, -1);
        if (i12 >= 0) {
            setOrientation(i12);
        }
        int i13 = typedArray2.getInt(0, -1);
        if (i13 >= 0) {
            setGravity(i13);
        }
        boolean z9 = typedArray2.getBoolean(2, true);
        if (!z9) {
            setBaselineAligned(z9);
        }
        this.f42284s = typedArray2.getFloat(4, -1.0f);
        this.f42276b = typedArray2.getInt(3, -1);
        this.f42270H = typedArray2.getBoolean(7, false);
        setDividerDrawable(c7238bM15540C.m15566s(5));
        this.f42282i2 = typedArray2.getInt(8, 0);
        this.f42283j2 = typedArray2.getDimensionPixelSize(6, 0);
        c7238bM15540C.m15545F();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10573p1;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i11;
        if (this.f42276b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i12 = this.f42276b;
        if (childCount <= i12) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i12);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f42276b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int iM19435a = this.f42277c;
        if (this.f42278d == 1 && (i11 = this.f42279e & 112) != 48) {
            if (i11 == 16) {
                iM19435a = AbstractC10177l0.m19435a(((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom(), this.f42280f, 2, iM19435a);
            } else if (i11 == 80) {
                iM19435a = ((getBottom() - getTop()) - getPaddingBottom()) - this.f42280f;
            }
        }
        return iM19435a + ((LinearLayout.LayoutParams) ((C10573p1) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f42276b;
    }

    public Drawable getDividerDrawable() {
        return this.f42273Q;
    }

    public int getDividerPadding() {
        return this.f42283j2;
    }

    public int getDividerWidth() {
        return this.f42274V1;
    }

    public int getGravity() {
        return this.f42279e;
    }

    public int getOrientation() {
        return this.f42278d;
    }

    public int getShowDividers() {
        return this.f42282i2;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f42284s;
    }

    /* JADX INFO: renamed from: h */
    public final void m19871h(Canvas canvas, int i11) {
        this.f42273Q.setBounds(getPaddingLeft() + this.f42283j2, i11, (getWidth() - getPaddingRight()) - this.f42283j2, this.f42281h2 + i11);
        this.f42273Q.draw(canvas);
    }

    /* JADX INFO: renamed from: i */
    public final void m19872i(Canvas canvas, int i11) {
        this.f42273Q.setBounds(i11, getPaddingTop() + this.f42283j2, this.f42274V1 + i11, (getHeight() - getPaddingBottom()) - this.f42283j2);
        this.f42273Q.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C10573p1 generateDefaultLayoutParams() {
        int i11 = this.f42278d;
        if (i11 == 0) {
            return new C10573p1(-2, -2);
        }
        if (i11 == 1) {
            return new C10573p1(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C10573p1 generateLayoutParams(AttributeSet attributeSet) {
        return new C10573p1(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C10573p1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C10573p1) {
            return new C10573p1((C10573p1) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C10573p1((ViewGroup.MarginLayoutParams) layoutParams) : new C10573p1(layoutParams);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m19873m(int i11) {
        if (i11 == 0) {
            return (this.f42282i2 & 1) != 0;
        }
        if (i11 == getChildCount()) {
            return (this.f42282i2 & 4) != 0;
        }
        if ((this.f42282i2 & 2) != 0) {
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                if (getChildAt(i12).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i11;
        int bottom;
        if (this.f42273Q == null) {
            return;
        }
        int i12 = 0;
        if (this.f42278d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i12 < virtualChildCount) {
                View childAt = getChildAt(i12);
                if (childAt != null && childAt.getVisibility() != 8 && m19873m(i12)) {
                    m19871h(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C10573p1) childAt.getLayoutParams())).topMargin) - this.f42281h2);
                }
                i12++;
            }
            if (m19873m(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f42281h2;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C10573p1) childAt2.getLayoutParams())).bottomMargin;
                }
                m19871h(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z9 = getLayoutDirection() == 1;
        while (i12 < virtualChildCount2) {
            View childAt3 = getChildAt(i12);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m19873m(i12)) {
                C10573p1 c10573p1 = (C10573p1) childAt3.getLayoutParams();
                m19872i(canvas, z9 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c10573p1).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c10573p1).leftMargin) - this.f42274V1);
            }
            i12++;
        }
        if (m19873m(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C10573p1 c10573p2 = (C10573p1) childAt4.getLayoutParams();
                if (z9) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c10573p2).leftMargin;
                    i11 = this.f42274V1;
                    right = left - i11;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c10573p2).rightMargin;
                }
            } else if (z9) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i11 = this.f42274V1;
                right = left - i11;
            }
            m19872i(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 'this'  ??, new type: v.q1
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v17 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r22v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 'this'  ??, new type: v.q1
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p491v.AbstractC10578q1.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:228:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:233:0x0501  */
    /* JADX WARN: Code duplicated, block: B:235:0x0505  */
    /* JADX WARN: Code duplicated, block: B:237:0x0526  */
    /* JADX WARN: Code duplicated, block: B:243:0x0536  */
    /* JADX WARN: Code duplicated, block: B:246:0x053d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x0540  */
    /* JADX WARN: Code duplicated, block: B:250:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x054a  */
    /* JADX WARN: Code duplicated, block: B:366:0x079c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int iMax;
        int i16;
        int baseline;
        int i17;
        int i18;
        int[] iArr;
        int i19;
        int i21;
        boolean z9;
        boolean z11;
        C10573p1 c10573p1;
        View view;
        int i22;
        int[] iArr2;
        int i23;
        int i24;
        boolean z12;
        int i25;
        int measuredHeight;
        boolean z13;
        boolean z14;
        int iMax2;
        int i26;
        int baseline2;
        int i27;
        int i28;
        int i29;
        int i31;
        int i32;
        boolean z15;
        int i33;
        int i34;
        int i35;
        View view2;
        boolean z16;
        AbstractC10578q1 abstractC10578q1 = this;
        int i36 = -2;
        int iMax3 = 0;
        int i37 = 1073741824;
        int i38 = 8;
        if (abstractC10578q1.f42278d == 1) {
            abstractC10578q1.f42280f = 0;
            int virtualChildCount = abstractC10578q1.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int i39 = abstractC10578q1.f42276b;
            boolean z17 = abstractC10578q1.f42270H;
            int i41 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z18 = false;
            int i42 = 0;
            boolean z19 = false;
            boolean z21 = true;
            float f11 = 0.0f;
            int iMax6 = 0;
            while (i41 < virtualChildCount) {
                int i43 = mode;
                View childAt = abstractC10578q1.getChildAt(i41);
                if (childAt == null) {
                    abstractC10578q1.f42280f = abstractC10578q1.f42280f;
                } else {
                    if (childAt.getVisibility() != i38) {
                        if (abstractC10578q1.m19873m(i41)) {
                            abstractC10578q1.f42280f += abstractC10578q1.f42281h2;
                        }
                        C10573p1 c10573p2 = (C10573p1) childAt.getLayoutParams();
                        float f12 = ((LinearLayout.LayoutParams) c10573p2).weight;
                        f11 += f12;
                        if (mode2 == i37 && ((LinearLayout.LayoutParams) c10573p2).height == 0 && f12 > 0.0f) {
                            int i44 = abstractC10578q1.f42280f;
                            abstractC10578q1.f42280f = Math.max(i44, ((LinearLayout.LayoutParams) c10573p2).topMargin + i44 + ((LinearLayout.LayoutParams) c10573p2).bottomMargin);
                            view2 = childAt;
                            i32 = mode2;
                            i33 = i39;
                            z15 = z17;
                            i34 = i41;
                            z18 = true;
                            i35 = i43;
                        } else {
                            if (((LinearLayout.LayoutParams) c10573p2).height != 0 || f12 <= 0.0f) {
                                i31 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) c10573p2).height = i36;
                                i31 = 0;
                            }
                            i32 = mode2;
                            z15 = z17;
                            i33 = i39;
                            i34 = i41;
                            i35 = i43;
                            abstractC10578q1.measureChildWithMargins(childAt, i11, 0, i12, f11 == 0.0f ? abstractC10578q1.f42280f : 0);
                            if (i31 != Integer.MIN_VALUE) {
                                ((LinearLayout.LayoutParams) c10573p2).height = i31;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i45 = abstractC10578q1.f42280f;
                            view2 = childAt;
                            abstractC10578q1.f42280f = Math.max(i45, i45 + measuredHeight2 + ((LinearLayout.LayoutParams) c10573p2).topMargin + ((LinearLayout.LayoutParams) c10573p2).bottomMargin);
                            if (z15) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i33 >= 0 && i33 == i34 + 1) {
                            abstractC10578q1.f42277c = abstractC10578q1.f42280f;
                        }
                        if (i34 < i33 && ((LinearLayout.LayoutParams) c10573p2).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i35 == 1073741824 || ((LinearLayout.LayoutParams) c10573p2).width != -1) {
                            z16 = false;
                        } else {
                            z16 = true;
                            z19 = true;
                        }
                        int i46 = ((LinearLayout.LayoutParams) c10573p2).leftMargin + ((LinearLayout.LayoutParams) c10573p2).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i46;
                        iMax3 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z22 = z16;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i42, measuredState);
                        if (z21) {
                            i42 = iCombineMeasuredStates;
                            boolean z23 = ((LinearLayout.LayoutParams) c10573p2).width == -1;
                            if (((LinearLayout.LayoutParams) c10573p2).weight > 0.0f) {
                                if (!z22) {
                                    i46 = measuredWidth;
                                }
                                iMax5 = Math.max(iMax5, i46);
                            } else {
                                if (!z22) {
                                    i46 = measuredWidth;
                                }
                                iMax4 = Math.max(iMax4, i46);
                            }
                            z21 = z23;
                        } else {
                            i42 = iCombineMeasuredStates;
                        }
                        if (((LinearLayout.LayoutParams) c10573p2).weight > 0.0f) {
                            if (!z22) {
                                i46 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i46);
                        } else {
                            if (!z22) {
                                i46 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i46);
                        }
                        z21 = z23;
                    }
                    i41 = i34 + 1;
                    i39 = i33;
                    mode = i35;
                    z17 = z15;
                    mode2 = i32;
                    i36 = -2;
                    i37 = 1073741824;
                    i38 = 8;
                }
                i32 = mode2;
                i33 = i39;
                z15 = z17;
                i34 = i41;
                i35 = i43;
                i41 = i34 + 1;
                i39 = i33;
                mode = i35;
                z17 = z15;
                mode2 = i32;
                i36 = -2;
                i37 = 1073741824;
                i38 = 8;
            }
            int i47 = mode;
            int i48 = mode2;
            boolean z24 = z17;
            int i49 = i42;
            int i51 = i12;
            if (abstractC10578q1.f42280f > 0 && abstractC10578q1.m19873m(virtualChildCount)) {
                abstractC10578q1.f42280f += abstractC10578q1.f42281h2;
            }
            if (z24 && (i48 == Integer.MIN_VALUE || i48 == 0)) {
                abstractC10578q1.f42280f = 0;
                for (int i52 = 0; i52 < virtualChildCount; i52++) {
                    View childAt2 = abstractC10578q1.getChildAt(i52);
                    if (childAt2 == null) {
                        abstractC10578q1.f42280f = abstractC10578q1.f42280f;
                    } else if (childAt2.getVisibility() != 8) {
                        C10573p1 c10573p3 = (C10573p1) childAt2.getLayoutParams();
                        int i53 = abstractC10578q1.f42280f;
                        abstractC10578q1.f42280f = Math.max(i53, i53 + iMax6 + ((LinearLayout.LayoutParams) c10573p3).topMargin + ((LinearLayout.LayoutParams) c10573p3).bottomMargin);
                    }
                }
            }
            int paddingBottom = abstractC10578q1.getPaddingBottom() + abstractC10578q1.getPaddingTop() + abstractC10578q1.f42280f;
            abstractC10578q1.f42280f = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, abstractC10578q1.getSuggestedMinimumHeight()), i51, 0);
            int i54 = (iResolveSizeAndState & CustomCodeBase.CUSTOM_CODE_VALUE_MASK) - abstractC10578q1.f42280f;
            if (z18 || (i54 != 0 && f11 > 0.0f)) {
                float f13 = abstractC10578q1.f42284s;
                if (f13 > 0.0f) {
                    f11 = f13;
                }
                abstractC10578q1.f42280f = 0;
                int iCombineMeasuredStates2 = i49;
                int i55 = 0;
                while (i55 < virtualChildCount) {
                    View childAt3 = abstractC10578q1.getChildAt(i55);
                    if (childAt3.getVisibility() == 8) {
                        i55 = i55;
                    } else {
                        C10573p1 c10573p4 = (C10573p1) childAt3.getLayoutParams();
                        float f14 = ((LinearLayout.LayoutParams) c10573p4).weight;
                        if (f14 > 0.0f) {
                            int i56 = (int) ((i54 * f14) / f11);
                            f11 -= f14;
                            i54 -= i56;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, abstractC10578q1.getPaddingRight() + abstractC10578q1.getPaddingLeft() + ((LinearLayout.LayoutParams) c10573p4).leftMargin + ((LinearLayout.LayoutParams) c10573p4).rightMargin, ((LinearLayout.LayoutParams) c10573p4).width);
                            if (((LinearLayout.LayoutParams) c10573p4).height == 0) {
                                i29 = 1073741824;
                                if (i48 == 1073741824) {
                                    if (i56 <= 0) {
                                        i56 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i56, 1073741824));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i29 = 1073741824;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i56;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i29));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i57 = ((LinearLayout.LayoutParams) c10573p4).leftMargin + ((LinearLayout.LayoutParams) c10573p4).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i57;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i47 != 1073741824) {
                            i28 = -1;
                            if (((LinearLayout.LayoutParams) c10573p4).width == -1) {
                                measuredWidth2 = i57;
                            }
                        } else {
                            i28 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z25 = z21 && ((LinearLayout.LayoutParams) c10573p4).width == i28;
                        int i58 = abstractC10578q1.f42280f;
                        abstractC10578q1.f42280f = Math.max(i58, childAt3.getMeasuredHeight() + i58 + ((LinearLayout.LayoutParams) c10573p4).topMargin + ((LinearLayout.LayoutParams) c10573p4).bottomMargin);
                        z21 = z25;
                    }
                    i55++;
                }
                abstractC10578q1.f42280f = abstractC10578q1.getPaddingBottom() + abstractC10578q1.getPaddingTop() + abstractC10578q1.f42280f;
                i49 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z24 && i48 != 1073741824) {
                    for (int i59 = 0; i59 < virtualChildCount; i59++) {
                        View childAt4 = abstractC10578q1.getChildAt(i59);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C10573p1) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824));
                        }
                    }
                }
            }
            if (z21 || i47 == 1073741824) {
                iMax4 = iMax3;
            }
            abstractC10578q1.setMeasuredDimension(View.resolveSizeAndState(Math.max(abstractC10578q1.getPaddingRight() + abstractC10578q1.getPaddingLeft() + iMax4, abstractC10578q1.getSuggestedMinimumWidth()), i11, i49), iResolveSizeAndState);
            if (z19) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(abstractC10578q1.getMeasuredWidth(), 1073741824);
                int i60 = 0;
                while (i60 < virtualChildCount) {
                    View childAt5 = abstractC10578q1.getChildAt(i60);
                    if (childAt5.getVisibility() != 8) {
                        C10573p1 c10573p5 = (C10573p1) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) c10573p5).width == -1) {
                            int i61 = ((LinearLayout.LayoutParams) c10573p5).height;
                            ((LinearLayout.LayoutParams) c10573p5).height = childAt5.getMeasuredHeight();
                            abstractC10578q1.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i51, 0);
                            ((LinearLayout.LayoutParams) c10573p5).height = i61;
                        }
                    }
                    i60++;
                    i51 = i12;
                }
                return;
            }
            return;
        }
        int i62 = i11;
        abstractC10578q1.f42280f = 0;
        int virtualChildCount2 = abstractC10578q1.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i62);
        int mode4 = View.MeasureSpec.getMode(i12);
        if (abstractC10578q1.f42271L == null || abstractC10578q1.f42272M == null) {
            abstractC10578q1.f42271L = new int[4];
            abstractC10578q1.f42272M = new int[4];
        }
        int[] iArr3 = abstractC10578q1.f42271L;
        int[] iArr4 = abstractC10578q1.f42272M;
        iArr3[3] = -1;
        char c11 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z26 = abstractC10578q1.f42275a;
        boolean z27 = abstractC10578q1.f42270H;
        boolean z28 = mode3 == 1073741824;
        float f15 = 0.0f;
        boolean z29 = true;
        int i63 = 0;
        int i64 = 0;
        int i65 = 0;
        int iMax7 = 0;
        int iMax8 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z31 = false;
        boolean z32 = false;
        while (i63 < virtualChildCount2) {
            char c12 = c11;
            View childAt6 = abstractC10578q1.getChildAt(i63);
            if (childAt6 == null) {
                abstractC10578q1.f42280f = abstractC10578q1.f42280f;
                i21 = i63;
                i26 = i65;
                iArr2 = iArr3;
                iArr = iArr4;
                z9 = z26;
                z11 = z27;
            } else {
                int i66 = i64;
                if (childAt6.getVisibility() == 8) {
                    i62 = i11;
                    i21 = i63;
                    i26 = i65;
                    iArr = iArr4;
                    z9 = z26;
                    z11 = z27;
                    i64 = i66;
                    iArr2 = iArr3;
                } else {
                    if (abstractC10578q1.m19873m(i63)) {
                        abstractC10578q1.f42280f += abstractC10578q1.f42274V1;
                    }
                    C10573p1 c10573p6 = (C10573p1) childAt6.getLayoutParams();
                    float f16 = ((LinearLayout.LayoutParams) c10573p6).weight;
                    f15 += f16;
                    int i67 = i63;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) c10573p6).width == 0 && f16 > 0.0f) {
                        if (z28) {
                            abstractC10578q1.f42280f = ((LinearLayout.LayoutParams) c10573p6).leftMargin + ((LinearLayout.LayoutParams) c10573p6).rightMargin + abstractC10578q1.f42280f;
                        } else {
                            int i68 = abstractC10578q1.f42280f;
                            abstractC10578q1.f42280f = Math.max(i68, ((LinearLayout.LayoutParams) c10573p6).leftMargin + i68 + ((LinearLayout.LayoutParams) c10573p6).rightMargin);
                        }
                        if (z26) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            view = childAt6;
                            z9 = z26;
                            z11 = z27;
                            i22 = i66;
                            i21 = i67;
                            c10573p1 = c10573p6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i11;
                            i23 = i65;
                            i19 = iMax7;
                        } else {
                            view = childAt6;
                            z9 = z26;
                            z11 = z27;
                            z32 = true;
                            i22 = i66;
                            i21 = i67;
                            i24 = 1073741824;
                            c10573p1 = c10573p6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i62 = i11;
                            i23 = i65;
                            i19 = iMax7;
                        }
                        if (mode4 == i24 && ((LinearLayout.LayoutParams) c10573p1).height == -1) {
                            z12 = true;
                            z31 = true;
                        } else {
                            z12 = false;
                        }
                        i25 = ((LinearLayout.LayoutParams) c10573p1).topMargin + ((LinearLayout.LayoutParams) c10573p1).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i25;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z9) {
                            baseline2 = view.getBaseline();
                            z13 = z12;
                            if (baseline2 != -1) {
                                i27 = ((LinearLayout.LayoutParams) c10573p1).gravity;
                                if (i27 < 0) {
                                    i27 = abstractC10578q1.f42279e;
                                }
                                int i69 = (((i27 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i69] = Math.max(iArr2[i69], baseline2);
                                iArr[i69] = Math.max(iArr[i69], measuredHeight - baseline2);
                            }
                        } else {
                            z13 = z12;
                        }
                        int iMax9 = Math.max(i22, measuredHeight);
                        if (z29 || ((LinearLayout.LayoutParams) c10573p1).height != -1) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (((LinearLayout.LayoutParams) c10573p1).weight > 0.0f) {
                            if (!z13) {
                                i25 = measuredHeight;
                            }
                            iMax7 = Math.max(i19, i25);
                            iMax2 = i23;
                        } else {
                            if (!z13) {
                                i25 = measuredHeight;
                            }
                            iMax2 = Math.max(i23, i25);
                            iMax7 = i19;
                        }
                        int i70 = iMax2;
                        i64 = iMax9;
                        i26 = i70;
                        z29 = z14;
                    } else {
                        if (((LinearLayout.LayoutParams) c10573p6).width != 0 || f16 <= 0.0f) {
                            i18 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c10573p6).width = -2;
                            i18 = 0;
                        }
                        iArr = iArr4;
                        i19 = iMax7;
                        i21 = i67;
                        z9 = z26;
                        z11 = z27;
                        int i71 = i18;
                        c10573p1 = c10573p6;
                        view = childAt6;
                        i22 = i66;
                        i62 = i11;
                        iArr2 = iArr3;
                        i23 = i65;
                        abstractC10578q1.measureChildWithMargins(view, i62, f15 == 0.0f ? abstractC10578q1.f42280f : 0, i12, 0);
                        if (i71 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c10573p1).width = i71;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        if (z28) {
                            abstractC10578q1.f42280f = ((LinearLayout.LayoutParams) c10573p1).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) c10573p1).rightMargin + abstractC10578q1.f42280f;
                        } else {
                            int i72 = abstractC10578q1.f42280f;
                            abstractC10578q1.f42280f = Math.max(i72, i72 + measuredWidth3 + ((LinearLayout.LayoutParams) c10573p1).leftMargin + ((LinearLayout.LayoutParams) c10573p1).rightMargin);
                        }
                        if (z11) {
                            iMax8 = Math.max(measuredWidth3, iMax8);
                        }
                    }
                    i24 = 1073741824;
                    if (mode4 == i24) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    i25 = ((LinearLayout.LayoutParams) c10573p1).topMargin + ((LinearLayout.LayoutParams) c10573p1).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i25;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z9) {
                        baseline2 = view.getBaseline();
                        z13 = z12;
                        if (baseline2 != -1) {
                            i27 = ((LinearLayout.LayoutParams) c10573p1).gravity;
                            if (i27 < 0) {
                                i27 = abstractC10578q1.f42279e;
                            }
                            int i610 = (((i27 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i610] = Math.max(iArr2[i610], baseline2);
                            iArr[i610] = Math.max(iArr[i610], measuredHeight - baseline2);
                        }
                    } else {
                        z13 = z12;
                    }
                    int iMax10 = Math.max(i22, measuredHeight);
                    if (z29) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (((LinearLayout.LayoutParams) c10573p1).weight > 0.0f) {
                        if (!z13) {
                            i25 = measuredHeight;
                        }
                        iMax7 = Math.max(i19, i25);
                        iMax2 = i23;
                    } else {
                        if (!z13) {
                            i25 = measuredHeight;
                        }
                        iMax2 = Math.max(i23, i25);
                        iMax7 = i19;
                    }
                    int i73 = iMax2;
                    i64 = iMax10;
                    i26 = i73;
                    z29 = z14;
                }
            }
            i65 = i26;
            i63 = i21 + 1;
            c11 = c12;
            iArr3 = iArr2;
            iArr4 = iArr;
            z26 = z9;
            z27 = z11;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c13 = c11;
        boolean z33 = z26;
        boolean z34 = z27;
        int i74 = i64;
        int i75 = i65;
        int i76 = iMax7;
        if (abstractC10578q1.f42280f > 0 && abstractC10578q1.m19873m(virtualChildCount2)) {
            abstractC10578q1.f42280f += abstractC10578q1.f42274V1;
        }
        int i77 = iArr5[1];
        int iMax11 = (i77 == -1 && iArr5[0] == -1 && iArr5[c13] == -1 && iArr5[3] == -1) ? i74 : Math.max(i74, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c13]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i77, iArr5[c13]))));
        if (z34 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            abstractC10578q1.f42280f = 0;
            for (int i78 = 0; i78 < virtualChildCount2; i78++) {
                View childAt7 = abstractC10578q1.getChildAt(i78);
                if (childAt7 == null) {
                    abstractC10578q1.f42280f = abstractC10578q1.f42280f;
                } else if (childAt7.getVisibility() != 8) {
                    C10573p1 c10573p7 = (C10573p1) childAt7.getLayoutParams();
                    if (z28) {
                        abstractC10578q1.f42280f = ((LinearLayout.LayoutParams) c10573p7).leftMargin + iMax8 + ((LinearLayout.LayoutParams) c10573p7).rightMargin + abstractC10578q1.f42280f;
                    } else {
                        int i79 = abstractC10578q1.f42280f;
                        abstractC10578q1.f42280f = Math.max(i79, i79 + iMax8 + ((LinearLayout.LayoutParams) c10573p7).leftMargin + ((LinearLayout.LayoutParams) c10573p7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = abstractC10578q1.getPaddingRight() + abstractC10578q1.getPaddingLeft() + abstractC10578q1.f42280f;
        abstractC10578q1.f42280f = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, abstractC10578q1.getSuggestedMinimumWidth()), i62, 0);
        int i80 = (iResolveSizeAndState2 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK) - abstractC10578q1.f42280f;
        if (z32 || (i80 != 0 && f15 > 0.0f)) {
            float f17 = abstractC10578q1.f42284s;
            if (f17 > 0.0f) {
                f15 = f17;
            }
            iArr5[3] = -1;
            iArr5[c13] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c13] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            abstractC10578q1.f42280f = 0;
            iMax11 = -1;
            int i81 = 0;
            while (i81 < virtualChildCount2) {
                View childAt8 = abstractC10578q1.getChildAt(i81);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    C10573p1 c10573p8 = (C10573p1) childAt8.getLayoutParams();
                    float f18 = ((LinearLayout.LayoutParams) c10573p8).weight;
                    if (f18 > 0.0f) {
                        int i82 = (int) ((i80 * f18) / f15);
                        f15 -= f18;
                        i80 -= i82;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, abstractC10578q1.getPaddingBottom() + abstractC10578q1.getPaddingTop() + ((LinearLayout.LayoutParams) c10573p8).topMargin + ((LinearLayout.LayoutParams) c10573p8).bottomMargin, ((LinearLayout.LayoutParams) c10573p8).height);
                        if (((LinearLayout.LayoutParams) c10573p8).width == 0) {
                            i17 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i82 <= 0) {
                                    i82 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i82, 1073741824), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i17 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i82;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i17), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    if (z28) {
                        abstractC10578q1.f42280f = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) c10573p8).leftMargin + ((LinearLayout.LayoutParams) c10573p8).rightMargin + abstractC10578q1.f42280f;
                    } else {
                        int i83 = abstractC10578q1.f42280f;
                        abstractC10578q1.f42280f = Math.max(i83, childAt8.getMeasuredWidth() + i83 + ((LinearLayout.LayoutParams) c10573p8).leftMargin + ((LinearLayout.LayoutParams) c10573p8).rightMargin);
                    }
                    boolean z35 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) c10573p8).height == -1;
                    int i84 = ((LinearLayout.LayoutParams) c10573p8).topMargin + ((LinearLayout.LayoutParams) c10573p8).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i84;
                    iMax11 = Math.max(iMax11, measuredHeight4);
                    if (!z35) {
                        i84 = measuredHeight4;
                    }
                    int iMax12 = Math.max(i75, i84);
                    if (z29) {
                        i16 = -1;
                        boolean z36 = ((LinearLayout.LayoutParams) c10573p8).height == -1;
                        if (!z33 && (baseline = childAt8.getBaseline()) != i16) {
                            int i85 = ((LinearLayout.LayoutParams) c10573p8).gravity;
                            if (i85 < 0) {
                                i85 = abstractC10578q1.f42279e;
                            }
                            int i86 = (((i85 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i86] = Math.max(iArr5[i86], baseline);
                            iArr6[i86] = Math.max(iArr6[i86], measuredHeight4 - baseline);
                        }
                        z29 = z36;
                        i75 = iMax12;
                    } else {
                        i16 = -1;
                    }
                    if (!z33) {
                    }
                    z29 = z36;
                    i75 = iMax12;
                }
                i81++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i13 = iResolveSizeAndState2;
            i14 = -16777216;
            abstractC10578q1.f42280f = abstractC10578q1.getPaddingRight() + abstractC10578q1.getPaddingLeft() + abstractC10578q1.f42280f;
            int i87 = iArr5[1];
            if (i87 == -1 && iArr5[0] == -1 && iArr5[c13] == -1 && iArr5[3] == -1) {
                i15 = 0;
            } else {
                i15 = 0;
                iMax11 = Math.max(iMax11, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c13]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i87, iArr5[c13]))));
            }
            iMax = i75;
        } else {
            iMax = Math.max(i75, i76);
            if (z34 && mode3 != 1073741824) {
                for (int i88 = 0; i88 < virtualChildCount2; i88++) {
                    View childAt9 = abstractC10578q1.getChildAt(i88);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C10573p1) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i13 = iResolveSizeAndState2;
            i14 = -16777216;
            i15 = 0;
        }
        if (!z29 && mode4 != 1073741824) {
            iMax11 = iMax;
        }
        abstractC10578q1.setMeasuredDimension(i13 | (iCombineMeasuredStates3 & i14), View.resolveSizeAndState(Math.max(abstractC10578q1.getPaddingBottom() + abstractC10578q1.getPaddingTop() + iMax11, abstractC10578q1.getSuggestedMinimumHeight()), i12, iCombineMeasuredStates3 << 16));
        if (z31) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(abstractC10578q1.getMeasuredHeight(), 1073741824);
            int i89 = i15;
            while (i89 < virtualChildCount2) {
                View childAt10 = abstractC10578q1.getChildAt(i89);
                if (childAt10.getVisibility() != 8) {
                    C10573p1 c10573p9 = (C10573p1) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c10573p9).height == -1) {
                        int i90 = ((LinearLayout.LayoutParams) c10573p9).width;
                        ((LinearLayout.LayoutParams) c10573p9).width = childAt10.getMeasuredWidth();
                        abstractC10578q1.measureChildWithMargins(childAt10, i62, 0, iMakeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) c10573p9).width = i90;
                    }
                }
                i89++;
                abstractC10578q1 = this;
                i62 = i11;
            }
        }
    }

    public void setBaselineAligned(boolean z9) {
        this.f42275a = z9;
    }

    public void setBaselineAlignedChildIndex(int i11) {
        if (i11 >= 0 && i11 < getChildCount()) {
            this.f42276b = i11;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f42273Q) {
            return;
        }
        this.f42273Q = drawable;
        if (drawable != null) {
            this.f42274V1 = drawable.getIntrinsicWidth();
            this.f42281h2 = drawable.getIntrinsicHeight();
        } else {
            this.f42274V1 = 0;
            this.f42281h2 = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i11) {
        this.f42283j2 = i11;
    }

    public void setGravity(int i11) {
        if (this.f42279e != i11) {
            if ((8388615 & i11) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & 112) == 0) {
                i11 |= 48;
            }
            this.f42279e = i11;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i11) {
        int i12 = i11 & 8388615;
        int i13 = this.f42279e;
        if ((8388615 & i13) != i12) {
            this.f42279e = i12 | ((-8388616) & i13);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z9) {
        this.f42270H = z9;
    }

    public void setOrientation(int i11) {
        if (this.f42278d != i11) {
            this.f42278d = i11;
            requestLayout();
        }
    }

    public void setShowDividers(int i11) {
        if (i11 != this.f42282i2) {
            requestLayout();
        }
        this.f42282i2 = i11;
    }

    public void setVerticalGravity(int i11) {
        int i12 = i11 & 112;
        int i13 = this.f42279e;
        if ((i13 & 112) != i12) {
            this.f42279e = i12 | (i13 & LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_TABULAR);
            requestLayout();
        }
    }

    public void setWeightSum(float f11) {
        this.f42284s = Math.max(0.0f, f11);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
