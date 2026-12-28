package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.C0332s;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onMoveDragListener$1;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onStartDragListener$1;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureAnimator;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureDataManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeObjectCaptureUiState$1", m18691f = "AiSelectStateObserver.kt", m18692l = {89}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeObjectCaptureUiState$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11792e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11793f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeObjectCaptureUiState$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "state", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeObjectCaptureUiState$1$1", m18691f = "AiSelectStateObserver.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22961 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f11794e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AiSelectStateObserver f11795f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22961(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f11795f = aiSelectStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C22961 c22961 = new C22961(this.f11795f, continuation);
            c22961.f11794e = obj;
            return c22961;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            C22961 c22961 = (C22961) create((ObjectCaptureUiState) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22961.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ObjectCaptureUiState state = (ObjectCaptureUiState) this.f11794e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            AiSelectStateHandler aiSelectStateHandler = this.f11795f.f11783j;
            if (aiSelectStateHandler != null) {
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiSelectStateHandler.f11760b;
                OverlayViewController overlayViewController = aiSelectStateHandler.f11765g;
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiSelectStateHandler.f11759a;
                SelectionHandler selectionHandler = aiSelectStateHandler.f11770l;
                ObjectCaptureViewModel objectCaptureViewModel = aiSelectStateHandler.f11764f;
                CropBoundaryHolder cropBoundaryHolder = aiSelectStateHandler.f11767i;
                AbstractC6405j.m14278f(state, "state");
                if (state instanceof ObjectCaptureUiState.Init) {
                    View viewFindViewById = aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.objectCaptureResultLayout);
                    AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                    objectCaptureViewModel.getClass();
                    ObjectCaptureDataManager objectCaptureDataManager = objectCaptureViewModel.f10523b;
                    ObjectCaptureViewModel$onStartDragListener$1 objectCaptureViewModel$onStartDragListener$1 = objectCaptureViewModel.f10521H;
                    ObjectCaptureViewModel$onMoveDragListener$1 objectCaptureViewModel$onMoveDragListener$1 = objectCaptureViewModel.f10522L;
                    objectCaptureDataManager.getClass();
                    ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = objectCaptureDataManager.f11521c;
                    ObjectCaptureDrawHelper objectCaptureDrawHelper = objectCaptureDrawHelperWrapper.f17623a;
                    ObjectCaptureDrawHelper objectCaptureDrawHelper2 = objectCaptureDrawHelperWrapper.f17623a;
                    objectCaptureDrawHelper.init((FrameLayout) viewFindViewById);
                    if (objectCaptureViewModel$onStartDragListener$1 != null) {
                        objectCaptureDrawHelper2.setOnStartDragListener(objectCaptureViewModel$onStartDragListener$1);
                    }
                    if (objectCaptureViewModel$onMoveDragListener$1 != null) {
                        objectCaptureDrawHelper2.setOnMoveClipListener(objectCaptureViewModel$onMoveDragListener$1);
                    }
                } else if (state instanceof ObjectCaptureUiState.ShowIndicator) {
                    ImageView imageView = (ImageView) aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.loading_icon);
                    selectionHandler.f11632t = 1;
                    float dimension = aiAssistSmartSelectActivity.getResources().getDimension(R.dimen.image_clipper_progress_icon_size);
                    ((FrameLayout) aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.objectCaptureLayout)).setVisibility(0);
                    ObjectCaptureAnimator objectCaptureAnimator = ObjectCaptureAnimator.f11516a;
                    AbstractC6405j.m14275c(imageView);
                    MotionEvent motionEvent = ((ObjectCaptureUiState.ShowIndicator) state).f11822a;
                    Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
                    objectCaptureAnimator.getClass();
                    float f11 = dimension / 2;
                    imageView.setX(point.x - f11);
                    imageView.setY(point.y - f11);
                    imageView.setVisibility(0);
                    Drawable drawable = imageView.getDrawable();
                    AbstractC6405j.m14276d(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
                    final AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    animatedVectorDrawable.clearAnimationCallbacks();
                    animatedVectorDrawable.reset();
                    imageView.setAlpha(1.0f);
                    animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureAnimator$showIndicator$1
                        @Override // android.graphics.drawable.Animatable2.AnimationCallback
                        public final void onAnimationEnd(Drawable drawable2) {
                            AbstractC6405j.m14278f(drawable2, "drawable");
                            animatedVectorDrawable.start();
                        }
                    });
                    animatedVectorDrawable.start();
                } else if (state instanceof ObjectCaptureUiState.ShowObjectCaptureResult) {
                    ImageView imageView2 = (ImageView) aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.loading_icon);
                    ObjectCaptureAnimator objectCaptureAnimator2 = ObjectCaptureAnimator.f11516a;
                    AbstractC6405j.m14275c(imageView2);
                    objectCaptureAnimator2.getClass();
                    Drawable drawable2 = imageView2.getDrawable();
                    AbstractC6405j.m14276d(drawable2, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
                    ((AnimatedVectorDrawable) drawable2).stop();
                    imageView2.setVisibility(8);
                    ObjectCaptureUiState.ShowObjectCaptureResult showObjectCaptureResult = (ObjectCaptureUiState.ShowObjectCaptureResult) state;
                    MotionEvent motionEvent2 = showObjectCaptureResult.f11824b;
                    RectF rectF = showObjectCaptureResult.f11823a;
                    PointF pointF = new PointF(motionEvent2.getX(), motionEvent2.getY());
                    ClippedImageEntity clippedImageEntity = showObjectCaptureResult.f11825c;
                    aiSelectStateHandler.m5925b(rectF);
                    if (overlayViewController != null) {
                        OverlayView overlayView = overlayViewController.f12735a;
                        overlayView.f12717h2 = true;
                        overlayView.invalidate();
                    }
                    aiSelectStateHandler.f11763e.m5907f();
                    Rect rect = new Rect();
                    rectF.roundOut(rect);
                    aiSelectStateHandler.m5924a(clippedImageEntity, pointF, rect);
                    SelectedDataType selectedDataType = SelectedDataType.OBJECT_CAPTURE;
                    CapsuleUiViewModel capsuleUiViewModel = aiSelectStateHandler.f11762d;
                    RectF rectF2 = cropBoundaryHolder.f11652a;
                    int i11 = CapsuleUiViewModel.f10813V1;
                    capsuleUiViewModel.m5695m(rectF2, selectedDataType, null);
                    SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
                    ArrayList arrayListM15782l = AbstractC7333p.m15782l(clippedImageEntity);
                    RectF rectF3 = cropBoundaryHolder.f11653b;
                    int i12 = selectionHandler.f11632t;
                    selectedDataTypeUtils.getClass();
                    SelectedDataType selectedDataTypeM5999a = SelectedDataTypeUtils.m5999a(arrayListM15782l, rectF3, i12, false);
                    CapsuleUiViewModel capsuleUiViewModel2 = aiSelectStateHandler.f11762d;
                    boolean z9 = aiSelectStateHandler.f11771m;
                    ArrayList arrayListM15782l2 = AbstractC7333p.m15782l(clippedImageEntity);
                    ArrayList arrayList = new ArrayList();
                    AbstractC7332o.m15757s0(arrayListM15782l2, arrayList);
                    CapsuleUiViewModel.m5687f(capsuleUiViewModel2, z9, arrayList, cropBoundaryHolder.f11652a, null, selectedDataTypeM5999a, objectCaptureViewModel.f10524c, 192);
                } else if (state instanceof ObjectCaptureUiState.ShowClipResult) {
                    ImageView imageView3 = (ImageView) aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.loading_icon);
                    ObjectCaptureAnimator objectCaptureAnimator3 = ObjectCaptureAnimator.f11516a;
                    AbstractC6405j.m14275c(imageView3);
                    objectCaptureAnimator3.getClass();
                    Drawable drawable3 = imageView3.getDrawable();
                    AbstractC6405j.m14276d(drawable3, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
                    ((AnimatedVectorDrawable) drawable3).stop();
                    imageView3.setVisibility(8);
                    ObjectCaptureUiState.ShowClipResult showClipResult = (ObjectCaptureUiState.ShowClipResult) state;
                    MotionEvent motionEvent3 = showClipResult.f11820b;
                    RectF rectF4 = showClipResult.f11819a;
                    PointF pointF2 = new PointF(motionEvent3.getX(), motionEvent3.getY());
                    ClippedImageEntity clippedImageEntity2 = showClipResult.f11821c;
                    aiSelectStateHandler.m5925b(rectF4);
                    if (overlayViewController != null) {
                        OverlayView overlayView2 = overlayViewController.f12735a;
                        overlayView2.f12717h2 = true;
                        overlayView2.invalidate();
                    }
                    Rect rect2 = new Rect();
                    rectF4.roundOut(rect2);
                    aiSelectStateHandler.m5924a(clippedImageEntity2, pointF2, rect2);
                } else if (state instanceof ObjectCaptureUiState.HideIndicator) {
                    final ImageView imageView4 = (ImageView) aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.loading_icon);
                    ObjectCaptureAnimator objectCaptureAnimator4 = ObjectCaptureAnimator.f11516a;
                    AbstractC6405j.m14275c(imageView4);
                    objectCaptureAnimator4.getClass();
                    if (imageView4.getVisibility() != 8) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setDuration(100L);
                        valueAnimatorOfFloat.addUpdateListener(new C0332s(14, imageView4));
                        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureAnimator$hideIndicator$lambda$0$$inlined$doOnEnd$1
                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Drawable drawable4 = imageView4.getDrawable();
                                AbstractC6405j.m14276d(drawable4, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
                                AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                                animatedVectorDrawable2.stop();
                                animatedVectorDrawable2.clearAnimationCallbacks();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                            }
                        });
                        valueAnimatorOfFloat.start();
                        imageView4.setVisibility(8);
                    }
                } else {
                    if (!(state instanceof ObjectCaptureUiState.Release)) {
                        throw new C0436e0(7);
                    }
                    aiAssistSmartSelectActivity.finish();
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeObjectCaptureUiState$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11793f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeObjectCaptureUiState$1(this.f11793f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeObjectCaptureUiState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11792e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectStateObserver aiSelectStateObserver = this.f11793f;
            C4410q1 c4410q1 = aiSelectStateObserver.f11779f.f10527f;
            C22961 c22961 = new C22961(aiSelectStateObserver, null);
            this.f11792e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c22961, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
