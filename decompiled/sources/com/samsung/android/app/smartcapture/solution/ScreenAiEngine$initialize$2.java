package com.samsung.android.app.smartcapture.solution;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.ScspManager;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResource;
import com.samsung.android.app.smartcapture.solution.provisioning.resource.SolutionResourceKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.C7339v;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.ScreenAiEngine$initialize$2", m18691f = "ScreenAiEngine.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiEngine$initialize$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f16397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiEngine$initialize$2(Context context, Continuation continuation) {
        super(2, continuation);
        this.f16397e = context;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiEngine$initialize$2(this.f16397e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenAiEngine$initialize$2 screenAiEngine$initialize$2 = (ScreenAiEngine$initialize$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        screenAiEngine$initialize$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        List listM8022a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ConfigurationRepository.f12930a.getClass();
        if (ConfigurationRepository.m6266d().m6776Q().m6895M0() == Configuration.SmallVisionLanguageModel.TINY_CLIP) {
            EnumEntries enumEntriesM8015b = SolutionResource.m8015b();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : enumEntriesM8015b) {
                if (((SolutionResource) obj2) == SolutionResource.MULTIMODAL_EMBEDDING_TEXT_RESOURCE) {
                    arrayList.add(obj2);
                }
            }
            listM8022a = SolutionResourceKt.m8022a(arrayList);
        } else {
            listM8022a = C7339v.f30921a;
        }
        ScspManager.f12910a.getClass();
        ScspManager.m6255a(this.f16397e, listM8022a);
        return Unit.f28134a;
    }
}
