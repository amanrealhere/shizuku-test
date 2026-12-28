package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm;

import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineErrorCode;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineException;
import cr.C3525b;
import cr.C3526c;
import java.util.Iterator;
import java.util.Optional;
import java.util.Spliterators;
import java.util.stream.BaseStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p015ak.RunnableC0272g;
import p20.C8114d;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p534wx.C11563k;
import p557xo.C12037a;
import p557xo.C12046j;
import p557xo.C12050n;
import p618zq.C13170a;
import ro.C8965b;
import ru.EnumC9174a;
import su.AbstractC9533g;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Lwx/k;", "", "", "<anonymous>", "(Lwx/k;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.SpacServer$inference$1", m18691f = "SpacServer.kt", m18692l = {112}, m18693m = "invokeSuspend", m18694v = 1)
final class SpacServer$inference$1 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f17508H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f17509L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C8965b f17510M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C12050n f17511Q;

    /* JADX INFO: renamed from: f */
    public C3526c f17512f;

    /* JADX INFO: renamed from: s */
    public Iterator f17513s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpacServer$inference$1(C8965b c8965b, C12050n c12050n, Continuation continuation) {
        super(2, continuation);
        this.f17510M = c8965b;
        this.f17511Q = c12050n;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        SpacServer$inference$1 spacServer$inference$1 = new SpacServer$inference$1(this.f17510M, this.f17511Q, continuation);
        spacServer$inference$1.f17509L = obj;
        return spacServer$inference$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpacServer$inference$1) create((C11563k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        C3526c c3526c;
        String str;
        C11563k c11563k = (C11563k) this.f17509L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17508H;
        C3526c c3526c2 = null;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            try {
                C3526c c3526cM17199p = new C8114d(17, ((C13170a) this.f17510M.f37287b.getValue()).f48383a).m17199p(this.f17511Q);
                try {
                    c3526cM17199p.getClass();
                    BaseStream baseStreamOnClose = StreamSupport.stream(Spliterators.spliteratorUnknownSize(new C3525b(0, c3526cM17199p), 16), false).onClose(new RunnableC0272g(16, c3526cM17199p));
                    AbstractC6405j.m14277e(baseStreamOnClose, "onClose(...)");
                    it = ((Stream) baseStreamOnClose).iterator();
                    AbstractC6405j.m14277e(it, "iterator(...)");
                    c3526c = c3526cM17199p;
                } catch (Throwable th2) {
                    th = th2;
                    c3526c2 = c3526cM17199p;
                    SpacServer.f17501b.mo6510b(AbstractC11229oe.m20519b(th), new Object[0]);
                    throw new PipelineException(PipelineErrorCode.NETWORK, th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f17513s;
            c3526c = this.f17512f;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (Throwable th4) {
                th = th4;
                c3526c2 = c3526c;
                try {
                    SpacServer.f17501b.mo6510b(AbstractC11229oe.m20519b(th), new Object[0]);
                    throw new PipelineException(PipelineErrorCode.NETWORK, th);
                } catch (Throwable th5) {
                    if (c3526c2 != null) {
                        c3526c2.close();
                    }
                    throw th5;
                }
            }
        }
        while (it.hasNext()) {
            C12037a c12037a = (C12037a) AbstractC7332o.m15722J(((C12046j) it.next()).f45882e);
            if (c12037a != null) {
                Optional optionalOfNullable = Optional.ofNullable(c12037a.f45841b.f45857b);
                AbstractC6405j.m14277e(optionalOfNullable, "ofNullable(...)");
                str = (String) optionalOfNullable.orElse(null);
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                this.f17509L = c11563k;
                this.f17512f = c3526c;
                this.f17513s = it;
                this.f17508H = 1;
                if (c11563k.m20808c(str, this) == enumC9174a) {
                    return enumC9174a;
                }
            }
        }
        if (c3526c != null) {
            c3526c.close();
        }
        return Unit.f28134a;
    }
}
