package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import com.google.common.util.concurrent.EnumC1736k;
import com.google.common.util.concurrent.InterfaceC1738m;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.RunnableC0089a;
import p021ay.C0904m;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0082@¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"await", "T", "Lcom/google/common/util/concurrent/ListenableFuture;", "(Lcom/google/common/util/concurrent/ListenableFuture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class VexV2ImageTranslationEngineKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object await(final ListenableFuture listenableFuture, Continuation<? super T> continuation) {
        final C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        InterfaceC1738m interfaceC1738m = new InterfaceC1738m() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV2ImageTranslationEngineKt$await$2$1
            @Override // com.google.common.util.concurrent.InterfaceC1738m
            public void onFailure(Throwable t5) {
                AbstractC6405j.m14278f(t5, "t");
                c0904m.resumeWith(AbstractC11267qe.m20541a(t5));
            }

            @Override // com.google.common.util.concurrent.InterfaceC1738m
            public void onSuccess(T result) {
                c0904m.resumeWith(result);
            }
        };
        listenableFuture.addListener(new RunnableC0089a(8, listenableFuture, interfaceC1738m), EnumC1736k.INSTANCE);
        c0904m.m2461s(new Function1() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexV2ImageTranslationEngineKt$await$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f28134a;
            }

            public final void invoke(Throwable th2) {
                listenableFuture.cancel(false);
            }
        });
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }
}
