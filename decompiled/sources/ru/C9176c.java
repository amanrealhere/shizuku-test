package ru;

import androidx.room.C0656l;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6419x;
import p522w9.AbstractC11267qe;
import p602z2.C12978n;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ru.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9176c extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public int f38045e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0656l f38046f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9176c(C12978n c12978n, CoroutineContext coroutineContext, C0656l c0656l) {
        super(c12978n, coroutineContext);
        this.f38046f = c0656l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f38045e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f38045e = 2;
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        this.f38045e = 1;
        AbstractC11267qe.m20542b(obj);
        C0656l c0656l = this.f38046f;
        AbstractC6419x.m14300e(1, c0656l);
        return c0656l.invoke(this);
    }
}
