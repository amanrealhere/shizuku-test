package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufArtifactFile;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/sec/spac/core/domain/model/tuf/TufArtifactFile;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$loadPersistedTargets$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$loadPersistedTargets$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ TufSignedMetadata $targetsMetadata;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$loadPersistedTargets$2(TufSignedMetadata tufSignedMetadata, C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.$targetsMetadata = tufSignedMetadata;
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$loadPersistedTargets$2(this.$targetsMetadata, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$loadPersistedTargets$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.$targetsMetadata.getTargets().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) ((TufTargetInfo) entry.getValue()).getHashes().get("sha256");
            if (str2 == null) {
                return null;
            }
            File file = new File((File) this.this$0.f18814e.getValue(), C3298b.m10045k(this.this$0, str2, str));
            if (!file.exists()) {
                return null;
            }
            byte[] bArrM21534d = AbstractC12102j.m21534d(file);
            String absolutePath = file.getAbsolutePath();
            AbstractC6405j.m14277e(absolutePath, "getAbsolutePath(...)");
            arrayList.add(new TufArtifactFile(str, bArrM21534d, absolutePath));
        }
        return arrayList;
    }
}
