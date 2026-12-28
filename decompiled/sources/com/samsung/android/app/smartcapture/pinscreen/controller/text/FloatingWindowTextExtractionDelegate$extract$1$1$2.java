package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$1$2", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class FloatingWindowTextExtractionDelegate$extract$1$1$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f13704H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Ref$BooleanRef f13705e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ExtractionListener f13706f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ TextData f13707s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingWindowTextExtractionDelegate$extract$1$1$2(Ref$BooleanRef ref$BooleanRef, ExtractionListener extractionListener, TextData textData, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f13705e = ref$BooleanRef;
        this.f13706f = extractionListener;
        this.f13707s = textData;
        this.f13704H = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new FloatingWindowTextExtractionDelegate$extract$1$1$2(this.f13705e, this.f13706f, this.f13707s, this.f13704H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FloatingWindowTextExtractionDelegate$extract$1$1$2 floatingWindowTextExtractionDelegate$extract$1$1$2 = (FloatingWindowTextExtractionDelegate$extract$1$1$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        floatingWindowTextExtractionDelegate$extract$1$1$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f13705e.f28135a = true;
        TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1 = (TextExtractionHelper$executeTextExtractionAsyncTask$1) this.f13706f;
        textExtractionHelper$executeTextExtractionAsyncTask$1.getClass();
        TextExtractionHelper textExtractionHelper = textExtractionHelper$executeTextExtractionAsyncTask$1.f13738a;
        FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate = textExtractionHelper.f13728l;
        AbstractC6405j.m14275c(floatingWindowTextExtractionDelegate);
        if (!floatingWindowTextExtractionDelegate.m6980a()) {
            textExtractionHelper.f13736t = this.f13707s;
            textExtractionHelper.f13737u = this.f13704H;
            if (textExtractionHelper.f13732p) {
                textExtractionHelper.f13732p = false;
                textExtractionHelper.f13719c.findViewById(R.id.progress_dialog_pin).setVisibility(4);
                textExtractionHelper.m6984d();
            }
        }
        return Unit.f28134a;
    }
}
