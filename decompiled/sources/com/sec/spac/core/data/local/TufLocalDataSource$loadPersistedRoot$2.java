package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$loadPersistedRoot$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$loadPersistedRoot$2 extends AbstractC9534h implements Function2 {
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$loadPersistedRoot$2(C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$loadPersistedRoot$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$loadPersistedRoot$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        Integer numM10044c = C3298b.m10044c(this.this$0, ".root.json");
        if (numM10044c == null) {
            return null;
        }
        int iIntValue = numM10044c.intValue();
        C3298b c3298b = this.this$0;
        TufMetadataRole tufMetadataRole = TufMetadataRole.ROOT;
        return c3298b.m10054b(tufMetadataRole, tufMetadataRole.m10359a(new Integer(iIntValue)));
    }
}
