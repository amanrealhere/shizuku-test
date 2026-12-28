package aq;

import androidx.room.C0665o;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C0753w extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f3655e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0665o f3656f;

    /* JADX INFO: renamed from: s */
    public int f3657s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0753w(C0665o c0665o, Continuation continuation) {
        super(continuation);
        this.f3656f = c0665o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3655e = obj;
        this.f3657s |= Integer.MIN_VALUE;
        return this.f3656f.m2077a(null, this);
    }
}
