package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6416u;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessor$runObjectCaptureWithLongPress$1", m18691f = "ObjectLongPressProcessor.kt", m18692l = {96}, m18693m = "invokeSuspend", m18694v = 1)
final class ObjectLongPressProcessor$runObjectCaptureWithLongPress$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ MotionEvent f11599H;

    /* JADX INFO: renamed from: e */
    public int f11600e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ObjectLongPressProcessor f11601f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f11602s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectLongPressProcessor$runObjectCaptureWithLongPress$1(ObjectLongPressProcessor objectLongPressProcessor, Bitmap bitmap, MotionEvent motionEvent, Continuation continuation) {
        super(2, continuation);
        this.f11601f = objectLongPressProcessor;
        this.f11602s = bitmap;
        this.f11599H = motionEvent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ObjectLongPressProcessor$runObjectCaptureWithLongPress$1(this.f11601f, this.f11602s, this.f11599H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ObjectLongPressProcessor$runObjectCaptureWithLongPress$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ObjectLongPressProcessor objectLongPressProcessor = this.f11601f;
        ObjectLongPressProcessorDependencies objectLongPressProcessorDependencies = objectLongPressProcessor.f11593a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11600e;
        Bitmap bitmap = this.f11602s;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                ScreenAiViewModel screenAiViewModel = objectLongPressProcessorDependencies.f11610e;
                this.f11600e = 1;
                obj = screenAiViewModel.m5641o(bitmap, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            List list = (List) obj;
            if (list != null) {
                ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(list);
                MotionEvent motionEvent = this.f11599H;
                if (objectLongPressProcessorDependencies.f11610e.f10562d.m6815u0()) {
                    objectLongPressProcessorDependencies.f11609d.m5626i(bitmap, objectLongPressProcessor.f11597e.f11653b, motionEvent, (ClippedImageEntity) AbstractC7332o.m15722J(arrayListM15766x0));
                }
                if (!arrayListM15766x0.isEmpty()) {
                    DataCollector dataCollector = objectLongPressProcessorDependencies.f11608c;
                    dataCollector.m5993e(AbstractC6416u.f28156a.mo14287b(ClippedImageEntity.class));
                    dataCollector.m5989a(arrayListM15766x0);
                    dataCollector.m5994f();
                }
            }
            objectLongPressProcessor.f11598f = null;
            return Unit.f28134a;
        } catch (Throwable th2) {
            objectLongPressProcessor.f11598f = null;
            throw th2;
        }
    }
}
