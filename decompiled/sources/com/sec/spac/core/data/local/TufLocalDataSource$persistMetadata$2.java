package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$persistMetadata$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$persistMetadata$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ byte[] $content;
    final /* synthetic */ String $fileName;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$persistMetadata$2(C3298b c3298b, String str, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
        this.$fileName = str;
        this.$content = bArr;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$persistMetadata$2(this.this$0, this.$fileName, this.$content, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$persistMetadata$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        File fileM10062n = this.this$0.m10062n();
        C3298b c3298b = this.this$0;
        String str = this.$fileName;
        c3298b.getClass();
        File file = new File(fileM10062n, C3298b.m10049u(str));
        C3298b c3298b2 = this.this$0;
        byte[] bArr = this.$content;
        c3298b2.getClass();
        C3298b.m10047m(file, bArr);
        Pair pairM10048s = C3298b.m10048s(this.this$0, this.$fileName);
        if (pairM10048s != null) {
            C3298b.m10046l(this.this$0, (TufMetadataRole) pairM10048s.f28131a, ((Number) pairM10048s.f28132b).intValue());
        }
        return file.getAbsolutePath();
    }
}
