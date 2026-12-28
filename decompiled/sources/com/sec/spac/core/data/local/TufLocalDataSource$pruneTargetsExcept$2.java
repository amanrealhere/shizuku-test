package com.sec.spac.core.data.local;

import cg.C1701c;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7329l;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p534wx.C11558f;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$pruneTargetsExcept$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$pruneTargetsExcept$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Set<String> $keepRelativePaths;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$pruneTargetsExcept$2(C3298b c3298b, Set set, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
        this.$keepRelativePaths = set;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$pruneTargetsExcept$2(this.this$0, this.$keepRelativePaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$pruneTargetsExcept$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        File[] fileArrListFiles = ((File) this.this$0.f18814e.getValue()).listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        C11558f c11558fM20811d = AbstractC11564l.m20811d(AbstractC7329l.m15687d(fileArrListFiles), new C1701c(13));
        Set<String> set = this.$keepRelativePaths;
        C11557e c11557e = new C11557e(c11558fM20811d);
        while (c11557e.hasNext()) {
            File file = (File) c11557e.next();
            if (!set.contains(file.getName()) && !file.delete()) {
                AbstractC2834b.m8480A("Failed to prune obsolete target artifact: ", file.getName(), "TufLocalDataSource", null);
            }
        }
        return Unit.f28134a;
    }
}
