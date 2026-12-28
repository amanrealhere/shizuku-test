package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import my.C7414b;
import org.tensorflow.lite.Interpreter;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.clip.ClipImageEncoder$close$1", m18691f = "ClipImageEncoder.kt", m18692l = {217}, m18693m = "invokeSuspend", m18694v = 1)
final class ClipImageEncoder$close$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ClipImageEncoder f17028H;

    /* JADX INFO: renamed from: e */
    public C7414b f17029e;

    /* JADX INFO: renamed from: f */
    public ClipImageEncoder f17030f;

    /* JADX INFO: renamed from: s */
    public int f17031s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClipImageEncoder$close$1(ClipImageEncoder clipImageEncoder, Continuation continuation) {
        super(2, continuation);
        this.f17028H = clipImageEncoder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ClipImageEncoder$close$1(this.f17028H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClipImageEncoder$close$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C7414b c7414b;
        ClipImageEncoder clipImageEncoder;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17031s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7414b c7414b2 = ClipImageEncoder.f17020l;
            this.f17029e = c7414b2;
            ClipImageEncoder clipImageEncoder2 = this.f17028H;
            this.f17030f = clipImageEncoder2;
            this.f17031s = 1;
            if (c7414b2.mo14314a(this) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
            clipImageEncoder = clipImageEncoder2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            clipImageEncoder = this.f17030f;
            c7414b = this.f17029e;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            Interpreter interpreter = ClipImageEncoder.f17019k;
            if (interpreter != null) {
                interpreter.m17013j();
            }
            Interpreter interpreter2 = ClipImageEncoder.f17019k;
            if (interpreter2 != null) {
                interpreter2.close();
            }
            ClipImageEncoder.f17019k = null;
            clipImageEncoder.f17022b.mo6511c("ClipVisionEncoder closed.", new Object[0]);
            return Unit.f28134a;
        } finally {
            c7414b.mo14315d(null);
        }
    }
}
