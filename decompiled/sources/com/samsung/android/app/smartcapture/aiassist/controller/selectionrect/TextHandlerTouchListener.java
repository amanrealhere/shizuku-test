package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import p526wg.C11450b;
import p526wg.RunnableC11451c;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TextHandlerTouchListener;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextHandlerTouchListener implements TextExtractionDrawHelper.SelectionHandleListener {

    /* JADX INFO: renamed from: a */
    public final TextHandlerTouchListenerContext f11721a;

    /* JADX INFO: renamed from: b */
    public final RunnableC11451c f11722b;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListener$onHandleStop$1 */
    @Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListener$onHandleStop$1", m18691f = "TextHandlerTouchListener.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22911 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MotionEvent f11724f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22911(MotionEvent motionEvent, Continuation continuation) {
            super(2, continuation);
            this.f11724f = motionEvent;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return TextHandlerTouchListener.this.new C22911(this.f11724f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22911 c22911 = (C22911) create((Unit) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22911.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            C11450b c11450b = TextHandlerTouchListener.this.f11721a.f11729c;
            MotionEvent motionEvent = this.f11724f;
            AbstractC6405j.m14275c(motionEvent);
            c11450b.invoke(new TextHandlerTouchListenerCallbackContext(motionEvent, SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER));
            return Unit.f28134a;
        }
    }

    public TextHandlerTouchListener(TextHandlerTouchListenerContext textHandlerTouchListenerContext, RunnableC11451c runnableC11451c) {
        this.f11721a = textHandlerTouchListenerContext;
        this.f11722b = runnableC11451c;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.SelectionHandleListener
    public final void onHandleMove() {
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.SelectionHandleListener
    public final void onHandleStop() {
        TextHandlerTouchListenerContext textHandlerTouchListenerContext = this.f11721a;
        textHandlerTouchListenerContext.f11728b.f11720a = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        CropBoundaryHolder cropBoundaryHolder = textHandlerTouchListenerContext.f11727a;
        RectF rectF = cropBoundaryHolder.f11653b;
        float fWidth = rectF.width() + rectF.left;
        RectF rectF2 = cropBoundaryHolder.f11653b;
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new C22911(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis2, 1, fWidth, rectF2.height() + rectF2.top, 0), null)), null, null, 15);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.SelectionHandleListener
    public final void onHandleTouchDown() {
        this.f11721a.f11728b.f11720a = true;
        this.f11722b.run();
    }
}
