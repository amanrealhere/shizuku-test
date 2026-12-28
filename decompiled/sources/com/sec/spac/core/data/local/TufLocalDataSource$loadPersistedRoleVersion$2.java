package com.sec.spac.core.data.local;

import androidx.fragment.app.C0436e0;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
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
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$loadPersistedRoleVersion$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$loadPersistedRoleVersion$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ TufMetadataRole $role;
    int label;
    final /* synthetic */ C3298b this$0;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TufMetadataRole.values().length];
            try {
                iArr[TufMetadataRole.ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TufMetadataRole.TIMESTAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TufMetadataRole.SNAPSHOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TufMetadataRole.TARGETS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$loadPersistedRoleVersion$2(TufMetadataRole tufMetadataRole, C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.$role = tufMetadataRole;
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$loadPersistedRoleVersion$2(this.$role, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$loadPersistedRoleVersion$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.$role.ordinal()];
        if (i11 == 1) {
            return C3298b.m10044c(this.this$0, ".root.json");
        }
        if (i11 == 2) {
            TufSignedMetadata tufSignedMetadataM10054b = this.this$0.m10054b(this.$role, TufMetadataRole.TIMESTAMP_FILE);
            if (tufSignedMetadataM10054b != null) {
                return new Integer(tufSignedMetadataM10054b.getVersion());
            }
            return null;
        }
        if (i11 == 3) {
            return C3298b.m10044c(this.this$0, ".snapshot.json");
        }
        if (i11 == 4) {
            return C3298b.m10044c(this.this$0, ".targets.json");
        }
        throw new C0436e0(7);
    }
}
