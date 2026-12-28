package com.sec.spac.core.data.local;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12665ua;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$loadMetadataBundle$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$loadMetadataBundle$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ TufConfiguration $configuration;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$loadMetadataBundle$2(C3298b c3298b, TufConfiguration tufConfiguration, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
        this.$configuration = tufConfiguration;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$loadMetadataBundle$2(this.this$0, this.$configuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$loadMetadataBundle$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        TufSignedMetadata tufSignedMetadataM10054b;
        Pair pairM22178b;
        TufSignedMetadata tufSignedMetadataM10054b2;
        TufSignedMetadata tufSignedMetadataM10054b3;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        try {
            Integer numM10044c = C3298b.m10044c(this.this$0, ".root.json");
            if (numM10044c != null) {
                int iIntValue = numM10044c.intValue();
                C3298b c3298b = this.this$0;
                TufMetadataRole tufMetadataRole = TufMetadataRole.ROOT;
                TufSignedMetadata tufSignedMetadataM10054b4 = c3298b.m10054b(tufMetadataRole, tufMetadataRole.m10359a(new Integer(iIntValue)));
                if (tufSignedMetadataM10054b4 != null && (tufSignedMetadataM10054b = this.this$0.m10054b(TufMetadataRole.TIMESTAMP, TufMetadataRole.TIMESTAMP_FILE)) != null && (pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadataM10054b)) != null && (tufSignedMetadataM10054b2 = this.this$0.m10054b(TufMetadataRole.SNAPSHOT, (String) pairM22178b.f28131a)) != null) {
                    Map meta = tufSignedMetadataM10054b2.getMeta();
                    TufMetadataRole tufMetadataRole2 = TufMetadataRole.TARGETS;
                    Pair pairM22179c = AbstractC12665ua.m22179c(meta, tufMetadataRole2);
                    if (pairM22179c != null && (tufSignedMetadataM10054b3 = this.this$0.m10054b(tufMetadataRole2, (String) pairM22179c.f28131a)) != null) {
                        return new TufMetadataBundle(this.$configuration, tufSignedMetadataM10054b4, tufSignedMetadataM10054b, tufSignedMetadataM10054b2, tufSignedMetadataM10054b3);
                    }
                }
            }
            return null;
        } catch (IOException e2) {
            AbstractC2834b.m8480A("Failed to load persisted TUF metadata: ", e2.getMessage(), "TufLocalDataSource", null);
            return null;
        }
    }
}
