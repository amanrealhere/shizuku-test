package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/samsung/android/app/smartcapture/solution/model/ClippedImageEntity;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$getLongPressClippedImageEntityList$2", m18691f = "ScreenAiViewModel.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$getLongPressClippedImageEntityList$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ScreenAiViewModel f10637e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f10638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$getLongPressClippedImageEntityList$2(ScreenAiViewModel screenAiViewModel, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f10637e = screenAiViewModel;
        this.f10638f = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$getLongPressClippedImageEntityList$2(this.f10637e, this.f10638f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$getLongPressClippedImageEntityList$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object next;
        List list;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ScreenAiViewModel screenAiViewModel = this.f10637e;
        screenAiViewModel.f10553L.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ScreenAiOptionBuildDelegate.m5629b(linkedHashSet, true);
        Iterator it = ((ScreenAnalysisImpl) screenAiViewModel.m5642p()).m7826c(this.f10638f, linkedHashSet, new ScreenAiContext(0)).entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ScreenAiOption) ((Map.Entry) next).getKey()).f16502a != ScreenAiFeature.IMAGE_CLIPPING);
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (list = (List) entry.getValue()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof ClippedImageEntity) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
