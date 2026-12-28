package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import p099dq.AbstractC4012c;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$commitStagedUpdates$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$commitStagedUpdates$2 extends AbstractC9534h implements Function2 {
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$commitStagedUpdates$2(C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$commitStagedUpdates$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        TufLocalDataSource$commitStagedUpdates$2 tufLocalDataSource$commitStagedUpdates$2 = (TufLocalDataSource$commitStagedUpdates$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        tufLocalDataSource$commitStagedUpdates$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        File[] fileArrListFiles = C3298b.m10050w(this.this$0).listFiles();
        if (fileArrListFiles != null) {
            C3298b c3298b = this.this$0;
            for (File file : fileArrListFiles) {
                AbstractC12102j.m21531a(file, new File(c3298b.m10062n(), file.getName()));
                file.delete();
                ref$BooleanRef.f28135a = true;
                String name = file.getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                Pair pairM10048s = C3298b.m10048s(c3298b, name);
                if (pairM10048s != null) {
                    C3298b.m10046l(c3298b, (TufMetadataRole) pairM10048s.f28131a, ((Number) pairM10048s.f28132b).intValue());
                }
            }
        }
        File[] fileArrListFiles2 = C3298b.m10051z(this.this$0).listFiles();
        if (fileArrListFiles2 != null) {
            C3298b c3298b2 = this.this$0;
            for (File file2 : fileArrListFiles2) {
                if (file2.isFile()) {
                    AbstractC12102j.m21531a(file2, new File((File) c3298b2.f18814e.getValue(), file2.getName()));
                    file2.delete();
                    ref$BooleanRef2.f28135a = true;
                }
            }
        }
        if (ref$BooleanRef.f28135a) {
            AbstractC12102j.m21532b(C3298b.m10050w(this.this$0));
            C3298b.m10050w(this.this$0).mkdirs();
        }
        if (ref$BooleanRef2.f28135a) {
            AbstractC12102j.m21532b(C3298b.m10051z(this.this$0));
            C3298b.m10051z(this.this$0).mkdirs();
        }
        AbstractC4012c.m11453e("TufLocalDataSource", "Committed staged TUF updates to final storage (metadata=" + ref$BooleanRef.f28135a + ", targets=" + ref$BooleanRef2.f28135a + ")");
        return Unit.f28134a;
    }
}
