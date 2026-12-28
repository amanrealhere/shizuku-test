package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p083d4.C3903p0;
import p099dq.C4010a;
import p534wx.AbstractC11564l;
import p534wx.C11557e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/TextExtractionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "a", "Lkotlin/jvm/functions/Function1;", "getCallbackForSelection", "()Lkotlin/jvm/functions/Function1;", "setCallbackForSelection", "(Lkotlin/jvm/functions/Function1;)V", "callbackForSelection", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionView extends FrameLayout {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f12798b = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1 callbackForSelection;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextExtractionView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList views, int i11, int i12) {
        AbstractC6405j.m14278f(views, "views");
        if (getVisibility() != 0) {
            return;
        }
        C11557e c11557e = new C11557e(AbstractC11564l.m20811d(new C3903p0(0, this), new C4010a(28)));
        while (c11557e.hasNext()) {
            ((View) c11557e.next()).addFocusables(views, i11, i12);
        }
    }

    public final Function1 getCallbackForSelection() {
        return this.callbackForSelection;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        this.callbackForSelection.invoke(canvas);
        super.onDraw(canvas);
    }

    public final void setCallbackForSelection(Function1 function1) {
        AbstractC6405j.m14278f(function1, "<set-?>");
        this.callbackForSelection = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextExtractionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextExtractionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.callbackForSelection = new C4010a(29);
    }

    public /* synthetic */ TextExtractionView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
