package com.samsung.android.app.smartcapture.screenrecorder.partial;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.HeroBoxHandler;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.utils.AliveShotImageUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7325h0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController$extractHeroRect$1", m18691f = "PartialRecordingController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class PartialRecordingController$extractHeroRect$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ PartialRecordingController f14018e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6415t f14019f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenAiOption f14020s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialRecordingController$extractHeroRect$1(PartialRecordingController partialRecordingController, C6415t c6415t, ScreenAiOption screenAiOption, Continuation continuation) {
        super(2, continuation);
        this.f14018e = partialRecordingController;
        this.f14019f = c6415t;
        this.f14020s = screenAiOption;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new PartialRecordingController$extractHeroRect$1(this.f14018e, this.f14019f, this.f14020s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PartialRecordingController$extractHeroRect$1 partialRecordingController$extractHeroRect$1 = (PartialRecordingController$extractHeroRect$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        partialRecordingController$extractHeroRect$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        PartialRecordingController partialRecordingController = this.f14018e;
        Bitmap bitmapM6190a = AliveShotImageUtils.m6190a(partialRecordingController.f14002a);
        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
        Context context = partialRecordingController.f14002a;
        screenAiEngine.getClass();
        ScreenAnalysisImpl screenAnalysisImplM7818c = ScreenAiEngine.m7818c(context);
        this.f14019f.f28155a = screenAnalysisImplM7818c;
        AbstractC6405j.m14275c(bitmapM6190a);
        ScreenAiOption screenAiOption = this.f14020s;
        List<OnScreenEntity> list = (List) screenAnalysisImplM7818c.m7826c(bitmapM6190a, AbstractC7325h0.m15659g(screenAiOption), new ScreenAiContext(0)).get(screenAiOption);
        ArrayList arrayList = new ArrayList();
        int i11 = DeviceUtils.m6284I(partialRecordingController.f14002a, WindowInsets.Type.statusBars(), false).top;
        Rect rect = new Rect(0, i11, partialRecordingController.m7052a().width(), new MultiWindowManagerReflection().m6588q() ? partialRecordingController.m7052a().height() / 2 : partialRecordingController.m7052a().height());
        int i12 = partialRecordingController.f14015n;
        Rect rect2 = new Rect(0, 0, i12, i12);
        Rect rect3 = new Rect(partialRecordingController.m7052a().width() - partialRecordingController.f14015n, 0, partialRecordingController.m7052a().width(), partialRecordingController.f14015n);
        if (list != null) {
            for (OnScreenEntity onScreenEntity : list) {
                Rect rect4 = new Rect();
                RectUtils rectUtils = RectUtils.f13146a;
                Rect f16738a = onScreenEntity.getF16738a();
                AbstractC6405j.m14275c(bitmapM6190a);
                rectUtils.getClass();
                RectUtils.m6483c(bitmapM6190a, f16738a).round(rect4);
                if (rect.contains(rect4) && (i11 != 0 || (!Rect.intersects(rect4, rect2) && !Rect.intersects(rect4, rect3)))) {
                    arrayList.add(rect4);
                }
            }
        }
        Rect rectM6185b = new HeroBoxHandler(bitmapM6190a, arrayList).m6185b();
        Log.m7178d("PartialRecordingController", "extracted hero rect: " + rectM6185b);
        if (rectM6185b != null) {
            partialRecordingController.m7053b().setCropRect(new RectF(rectM6185b));
        }
        return Unit.f28134a;
    }
}
