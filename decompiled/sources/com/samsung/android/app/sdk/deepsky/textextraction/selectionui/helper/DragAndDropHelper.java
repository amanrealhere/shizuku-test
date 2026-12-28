package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import android.content.ClipData;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p276l3.AbstractC6559k;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/DragAndDropHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "teView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "", "dragData", "Landroid/widget/TextView;", "createShadowTextView", "(Ljava/lang/String;)Landroid/widget/TextView;", "textView", "Landroid/view/View$DragShadowBuilder;", "createDragShadowBuilder", "(Landroid/widget/TextView;)Landroid/view/View$DragShadowBuilder;", "getTrimmedDragData", "(Ljava/lang/String;)Ljava/lang/String;", "", "startDragAndDrop", "(Ljava/lang/String;)V", "Landroid/content/Context;", "Landroid/view/View;", "", "shadowMaxWidth", "I", "shadowMaxHeight", "", "isDragAndDropEnabled", "Z", "()Z", "setDragAndDropEnabled", "(Z)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;", "dragAndDropListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;", "getDragAndDropListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;", "setDragAndDropListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;)V", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DragAndDropHelper {
    private final Context context;
    private TextExtractionDrawHelper.DragAndDropListener dragAndDropListener;
    private boolean isDragAndDropEnabled;
    private final int shadowMaxHeight;
    private final int shadowMaxWidth;
    private final View teView;

    public DragAndDropHelper(Context context, View teView) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(teView, "teView");
        this.context = context;
        this.teView = teView;
        DrawUtil drawUtil = DrawUtil.INSTANCE;
        this.shadowMaxWidth = drawUtil.convertDpToPx(context, Float.valueOf(context.getResources().getDimension(R$dimen.drag_and_drop_shadow_max_width)));
        this.shadowMaxHeight = drawUtil.convertDpToPx(context, Float.valueOf(context.getResources().getDimension(R$dimen.drag_and_drop_shadow_max_height)));
        this.isDragAndDropEnabled = true;
    }

    private final View.DragShadowBuilder createDragShadowBuilder(TextView textView) {
        return new View.DragShadowBuilder(textView) { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.DragAndDropHelper.createDragShadowBuilder.1
            final /* synthetic */ TextView $textView;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(textView);
                this.$textView = textView;
            }

            @Override // android.view.View.DragShadowBuilder
            public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
                if (outShadowSize != null) {
                    outShadowSize.x = this.$textView.getMeasuredWidth();
                }
                if (outShadowSize != null) {
                    outShadowSize.y = this.$textView.getMeasuredHeight();
                }
                if (outShadowTouchPoint != null) {
                    outShadowTouchPoint.x = this.$textView.getMeasuredWidth() / 2;
                }
                if (outShadowTouchPoint != null) {
                    outShadowTouchPoint.y = this.$textView.getMeasuredHeight() / 2;
                }
            }
        };
    }

    private final TextView createShadowTextView(String dragData) {
        TextView textView = new TextView(this.context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setText(dragData);
        textView.setGravity(16);
        DrawUtil drawUtil = DrawUtil.INSTANCE;
        Context context = textView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        int iConvertDpToPx = drawUtil.convertDpToPx(context, Float.valueOf(textView.getContext().getResources().getDimension(R$dimen.drag_and_drop_shadow_padding)));
        textView.setPadding(iConvertDpToPx, iConvertDpToPx, iConvertDpToPx, iConvertDpToPx);
        textView.setTextSize(2, textView.getContext().getResources().getDimension(R$dimen.drag_and_drop_text_size));
        textView.setTextColor(textView.getContext().getColor(R$color.drag_and_drop_text_color));
        textView.setMaxWidth(this.shadowMaxWidth);
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        Resources resources = textView.getContext().getResources();
        int i11 = R$drawable.drag_and_drop_background;
        ThreadLocal threadLocal = AbstractC6559k.f28705a;
        textView.setBackground(resources.getDrawable(i11, null));
        return textView;
    }

    private final String getTrimmedDragData(String dragData) {
        return AbstractC12172v.m21691l(dragData, "\n", " ", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startDragAndDrop$lambda$0(DragAndDropHelper dragAndDropHelper, View view, DragEvent dragEvent) {
        TextExtractionDrawHelper.DragAndDropListener dragAndDropListener;
        if (dragEvent.getAction() != 1) {
            return false;
        }
        if (dragEvent.getClipDescription().hasMimeType("text/plain") && (dragAndDropListener = dragAndDropHelper.dragAndDropListener) != null) {
            dragAndDropListener.onDragAndDropStart();
        }
        return true;
    }

    public final void setDragAndDropEnabled(boolean z9) {
        this.isDragAndDropEnabled = z9;
    }

    public final void startDragAndDrop(String dragData) {
        AbstractC6405j.m14278f(dragData, "dragData");
        if (this.isDragAndDropEnabled) {
            TextView textViewCreateShadowTextView = createShadowTextView(getTrimmedDragData(dragData));
            textViewCreateShadowTextView.measure(View.MeasureSpec.makeMeasureSpec(this.shadowMaxWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.shadowMaxHeight, Integer.MIN_VALUE));
            textViewCreateShadowTextView.layout(0, 0, textViewCreateShadowTextView.getMeasuredWidth(), textViewCreateShadowTextView.getMeasuredHeight());
            LibLogger.m5344i("DragAndDropHelper", "shadow width: " + textViewCreateShadowTextView.getMeasuredWidth() + ", height: " + textViewCreateShadowTextView.getMeasuredHeight());
            this.teView.startDragAndDrop(ClipData.newPlainText("text", dragData), createDragShadowBuilder(textViewCreateShadowTextView), null, 256);
            this.teView.setOnDragListener(new ViewOnDragListenerC2158f(3, this));
        }
    }
}
