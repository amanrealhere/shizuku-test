package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/LongPressDetector;", "", "context", "Landroid/content/Context;", "longPressTimeout", "", "touchSlop", "", "longPressListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/LongPressListener;", "<init>", "(Landroid/content/Context;JILcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/LongPressListener;)V", "job", "Lkotlinx/coroutines/Job;", "lastTouchX", "lastTouchY", "handleTouchEvent", "", "event", "Landroid/view/MotionEvent;", "cancelJob", "", "isTouchedWithinSlop", "x", "y", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LongPressDetector {
    private Job job;
    private int lastTouchX;
    private int lastTouchY;
    private final LongPressListener longPressListener;
    private final long longPressTimeout;
    private final int touchSlop;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressDetector$handleTouchEvent$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressDetector$handleTouchEvent$1", m18691f = "LongPressDetector.kt", m18692l = {44}, m18693m = "invokeSuspend")
    public static final class C22011 extends AbstractC9534h implements Function2 {
        final /* synthetic */ int $rawX;
        final /* synthetic */ int $rawY;

        /* JADX INFO: renamed from: $x */
        final /* synthetic */ int f9940$x;

        /* JADX INFO: renamed from: $y */
        final /* synthetic */ int f9941$y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22011(int i11, int i12, int i13, int i14, Continuation<? super C22011> continuation) {
            super(2, continuation);
            this.$rawX = i11;
            this.$rawY = i12;
            this.f9940$x = i13;
            this.f9941$y = i14;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LongPressDetector.this.new C22011(this.$rawX, this.$rawY, this.f9940$x, this.f9941$y, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Job job;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                long j11 = LongPressDetector.this.longPressTimeout;
                this.label = 1;
                if (AbstractC0878d0.m2373o(j11, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            if (LongPressDetector.this.isTouchedWithinSlop(this.$rawX, this.$rawY) && (job = LongPressDetector.this.job) != null && job.mo2415a()) {
                LongPressDetector.this.longPressListener.onLongPress(this.f9940$x, this.f9941$y);
            }
            LongPressDetector.this.job = null;
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22011) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public LongPressDetector(Context context, long j11, int i11, LongPressListener longPressListener) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(longPressListener, "longPressListener");
        this.longPressTimeout = j11;
        this.touchSlop = i11;
        this.longPressListener = longPressListener;
        LibLogger.m5344i("LongPressDetector", "LongPressDetector initialized with timeout(" + j11 + "), slop(" + i11 + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTouchedWithinSlop(int x2, int y6) {
        return Math.abs(this.lastTouchX - x2) <= this.touchSlop && Math.abs(this.lastTouchY - y6) <= this.touchSlop;
    }

    public final void cancelJob() {
        this.longPressListener.onLongPressCancelled();
        Job job = this.job;
        if (job != null) {
            job.mo2419e(null);
        }
        this.job = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r11 != 5) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        int rawX = (int) (event.getRawX() + 0.5f);
        int rawY = (int) (event.getRawY() + 0.5f);
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        int action = event.getAction();
        if (action == 0) {
            this.lastTouchX = rawX;
            this.lastTouchY = rawY;
            C6237f c6237f = AbstractC0899k0.f3948a;
            this.job = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C22011(rawX, rawY, x2, y6, null), 3);
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                }
            } else if (!isTouchedWithinSlop(rawX, rawY)) {
                cancelJob();
            }
            return true;
        }
        Job job = this.job;
        if (job != null) {
            job.mo2419e(null);
        }
        this.job = null;
        return true;
    }

    public /* synthetic */ LongPressDetector(Context context, long j11, int i11, LongPressListener longPressListener, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? ViewConfiguration.getLongPressTimeout() : j11, (i12 & 4) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() : i11, longPressListener);
    }
}
