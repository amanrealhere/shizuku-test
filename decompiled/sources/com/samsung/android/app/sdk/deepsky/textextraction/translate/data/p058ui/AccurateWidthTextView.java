package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.AccurateWidthTextView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p200hv.C5478g;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J,\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0016R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/AccurateWidthTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "extraPaddingRight", "Ljava/lang/Integer;", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasureInternal", "getMaxLineWidth", "", "layout", "Landroid/text/Layout;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawTranslatedHorizontally", "xTranslation", "drawingAction", "Lkotlin/Function1;", "getCompoundPaddingRight", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AccurateWidthTextView extends AppCompatTextView {
    private Integer extraPaddingRight;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExplicitLayoutAlignment.values().length];
            try {
                iArr[ExplicitLayoutAlignment.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExplicitLayoutAlignment.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccurateWidthTextView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final void drawTranslatedHorizontally(Canvas canvas, int xTranslation, Function1 drawingAction) {
        this.extraPaddingRight = Integer.valueOf(xTranslation);
        canvas.save();
        canvas.translate(xTranslation, 0.0f);
        drawingAction.invoke(canvas);
        this.extraPaddingRight = null;
        canvas.restore();
    }

    private final float getMaxLineWidth(Layout layout) {
        Float fValueOf;
        Iterator it = AbstractC11346v1.m20600g(0, layout.getLineCount()).iterator();
        if (it.hasNext()) {
            C5478g c5478g = (C5478g) it;
            float lineWidth = layout.getLineWidth(c5478g.nextInt());
            while (it.hasNext()) {
                lineWidth = Math.max(lineWidth, layout.getLineWidth(c5478g.nextInt()));
            }
            fValueOf = Float.valueOf(lineWidth);
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$1(AccurateWidthTextView accurateWidthTextView, Canvas it) {
        AbstractC6405j.m14278f(it, "it");
        super.onDraw(it);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDraw$lambda$2(AccurateWidthTextView accurateWidthTextView, Canvas it) {
        AbstractC6405j.m14278f(it, "it");
        super.onDraw(it);
        return Unit.f28134a;
    }

    private final void onMeasureInternal() {
        Layout layout = getLayout();
        AbstractC6405j.m14277e(layout, "getLayout(...)");
        setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(getMaxLineWidth(layout)))), getMeasuredHeight());
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Integer num = this.extraPaddingRight;
        return num != null ? num.intValue() : super.getCompoundPaddingRight();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            super.onDraw(canvas);
            return;
        }
        Layout layout = getLayout();
        AbstractC6405j.m14277e(layout, "getLayout(...)");
        ExplicitLayoutAlignment explicitAlignment = AccurateWidthTextViewKt.getExplicitAlignment(layout);
        if (explicitAlignment == ExplicitLayoutAlignment.MIXED) {
            super.onDraw(canvas);
            return;
        }
        int width = getLayout().getWidth();
        Layout layout2 = getLayout();
        AbstractC6405j.m14277e(layout2, "getLayout(...)");
        int iCeil = (int) Math.ceil(getMaxLineWidth(layout2));
        if (width == iCeil) {
            super.onDraw(canvas);
            return;
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[explicitAlignment.ordinal()];
        if (i11 == 1) {
            final int i12 = 0;
            drawTranslatedHorizontally(canvas, (width - iCeil) * (-1), new Function1(this) { // from class: mg.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AccurateWidthTextView f30756b;

                {
                    this.f30756b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i13 = i12;
                    AccurateWidthTextView accurateWidthTextView = this.f30756b;
                    Canvas canvas2 = (Canvas) obj;
                    switch (i13) {
                        case 0:
                            return AccurateWidthTextView.onDraw$lambda$1(accurateWidthTextView, canvas2);
                        default:
                            return AccurateWidthTextView.onDraw$lambda$2(accurateWidthTextView, canvas2);
                    }
                }
            });
        } else if (i11 != 2) {
            super.onDraw(canvas);
        } else {
            final int i13 = 1;
            drawTranslatedHorizontally(canvas, ((width - iCeil) * (-1)) / 2, new Function1(this) { // from class: mg.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AccurateWidthTextView f30756b;

                {
                    this.f30756b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i14 = i13;
                    AccurateWidthTextView accurateWidthTextView = this.f30756b;
                    Canvas canvas2 = (Canvas) obj;
                    switch (i14) {
                        case 0:
                            return AccurateWidthTextView.onDraw$lambda$1(accurateWidthTextView, canvas2);
                        default:
                            return AccurateWidthTextView.onDraw$lambda$2(accurateWidthTextView, canvas2);
                    }
                }
            });
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            return;
        }
        onMeasureInternal();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccurateWidthTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public /* synthetic */ AccurateWidthTextView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccurateWidthTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
    }
}
