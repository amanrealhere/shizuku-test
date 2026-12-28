package p287lh;

import android.content.ClipData;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessorDependencies;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.TextLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextDragAndDropListener;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.util.TextExtractionDragAndDropHelper;
import com.samsung.android.app.smartcapture.aiassist.util.TouchEventUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p276l3.AbstractC6559k;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: lh.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6739a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29342a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LongPressGestureHandler f29343b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MotionEvent f29344c;

    public /* synthetic */ C6739a(LongPressGestureHandler longPressGestureHandler, MotionEvent motionEvent, int i11) {
        this.f29342a = i11;
        this.f29343b = longPressGestureHandler;
        this.f29344c = motionEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f29342a;
        Unit unit = Unit.f28134a;
        MotionEvent motionEvent = this.f29344c;
        LongPressGestureHandler longPressGestureHandler = this.f29343b;
        switch (i11) {
            case 0:
                TextLongPressProcessor textLongPressProcessor = longPressGestureHandler.f11350h;
                if (textLongPressProcessor == null) {
                    AbstractC6405j.m14283k("textLongPressProcessor");
                    throw null;
                }
                LoggerBase loggerBase = textLongPressProcessor.f11649c;
                TouchEventUtils.f12474a.getClass();
                if (TouchEventUtils.m6107a(motionEvent)) {
                    loggerBase.mo6510b("We don't handle long press operation about text extraction when touch was palm touch", new Object[0]);
                } else {
                    boolean z9 = textLongPressProcessor.f11647a.m5890a(motionEvent) != TouchedHandlerView.NONE;
                    loggerBase.m6514d(AbstractC0073a.m164p("processTextLongPress ", z9), new Object[0]);
                    if (!z9) {
                        TextExtractionViewHelper textExtractionViewHelper = textLongPressProcessor.f11648b.f11878Q;
                        if (textExtractionViewHelper == null) {
                            AbstractC6405j.m14283k("textExtractionViewHelper");
                            throw null;
                        }
                        TextExtractionDragAndDropHelper textExtractionDragAndDropHelper = textExtractionViewHelper.f11848j;
                        String dragData = textExtractionViewHelper.f11850l;
                        int i12 = textExtractionDragAndDropHelper.f12465c;
                        AbstractC6405j.m14278f(dragData, "dragData");
                        if (textExtractionDragAndDropHelper.f12468f) {
                            String strM21691l = AbstractC12172v.m21691l(dragData, "\n", " ", false);
                            final TextView textView = new TextView(textExtractionDragAndDropHelper.f12463a);
                            textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                            textView.setText(strM21691l);
                            textView.setGravity(16);
                            int iM6136a = (int) DimensionUtilsKt.m6136a(textView.getContext().getResources().getDimension(R.dimen.drag_and_drop_shadow_padding));
                            textView.setPadding(iM6136a, iM6136a, iM6136a, iM6136a);
                            textView.setTextSize(2, textView.getContext().getResources().getDimension(R.dimen.drag_and_drop_text_size));
                            textView.setTextColor(textView.getContext().getColor(R.color.drag_and_drop_text_color));
                            textView.setMaxWidth(i12);
                            textView.setMaxLines(3);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            Resources resources = textView.getContext().getResources();
                            ThreadLocal threadLocal = AbstractC6559k.f28705a;
                            textView.setBackground(resources.getDrawable(R.drawable.drag_and_drop_background, null));
                            textView.measure(View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(textExtractionDragAndDropHelper.f12466d, Integer.MIN_VALUE));
                            textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
                            textExtractionDragAndDropHelper.f12467e.mo6511c(AbstractC6317a.m14163g(textView.getMeasuredWidth(), textView.getMeasuredHeight(), "shadow width: ", ", height: "), new Object[0]);
                            textExtractionDragAndDropHelper.f12464b.startDragAndDrop(ClipData.newPlainText("text", dragData), new View.DragShadowBuilder(textView) { // from class: com.samsung.android.app.smartcapture.aiassist.util.TextExtractionDragAndDropHelper$createDragShadowBuilder$1

                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ TextView f12470a;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(textView);
                                    this.f12470a = textView;
                                }

                                @Override // android.view.View.DragShadowBuilder
                                public final void onProvideShadowMetrics(Point point, Point point2) {
                                    TextView textView2 = this.f12470a;
                                    if (point != null) {
                                        point.x = textView2.getMeasuredWidth();
                                    }
                                    if (point != null) {
                                        point.y = textView2.getMeasuredHeight();
                                    }
                                    if (point2 != null) {
                                        point2.x = textView2.getMeasuredWidth() / 2;
                                    }
                                    if (point2 != null) {
                                        point2.y = textView2.getMeasuredHeight() / 2;
                                    }
                                }
                            }, null, 256);
                            TextDragAndDropListener textDragAndDropListener = textExtractionDragAndDropHelper.f12469g;
                            if (textDragAndDropListener != null) {
                                textDragAndDropListener.onDragAndDropStart();
                            }
                        }
                    }
                }
                return unit;
            case 1:
                ObjectLongPressProcessor objectLongPressProcessor = longPressGestureHandler.f11351i;
                if (objectLongPressProcessor == null) {
                    AbstractC6405j.m14283k("objectLongPressProcessor");
                    throw null;
                }
                ObjectLongPressProcessorDependencies objectLongPressProcessorDependencies = objectLongPressProcessor.f11593a;
                if (!objectLongPressProcessor.m5881b(motionEvent, "indicator operation") && objectLongPressProcessorDependencies.f11607b.m5890a(motionEvent) == TouchedHandlerView.NONE) {
                    ArrayList arrayListM5990b = objectLongPressProcessorDependencies.f11608c.m5990b(new Rect((int) motionEvent.getX(), (int) motionEvent.getY(), (int) motionEvent.getX(), (int) motionEvent.getY()));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListM5990b) {
                        if (obj instanceof ClippedImageEntity) {
                            arrayList.add(obj);
                        }
                    }
                    if (objectLongPressProcessor.m5882c(arrayList)) {
                        objectLongPressProcessor.f11596d.mo6511c("show indicator", new Object[0]);
                        objectLongPressProcessorDependencies.f11609d.m5627j(motionEvent);
                    }
                }
                return unit;
            default:
                ObjectLongPressProcessor objectLongPressProcessor2 = longPressGestureHandler.f11351i;
                if (objectLongPressProcessor2 != null) {
                    objectLongPressProcessor2.m5880a(motionEvent);
                    return unit;
                }
                AbstractC6405j.m14283k("objectLongPressProcessor");
                throw null;
        }
    }
}
