package io.ktor.utils.p222io;

import java.io.Serializable;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5804q extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Serializable f26244H;

    /* JADX INFO: renamed from: L */
    public Ref$BooleanRef f26245L;

    /* JADX INFO: renamed from: M */
    public Ref$BooleanRef f26246M;

    /* JADX INFO: renamed from: Q */
    public char[] f26247Q;

    /* JADX INFO: renamed from: V1 */
    public /* synthetic */ Object f26248V1;

    /* JADX INFO: renamed from: X */
    public C6415t f26249X;

    /* JADX INFO: renamed from: Y */
    public C6413r f26250Y;

    /* JADX INFO: renamed from: Z */
    public int f26251Z;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26252e;

    /* JADX INFO: renamed from: f */
    public Object f26253f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ C5743c0 f26254h2;

    /* JADX INFO: renamed from: i2 */
    public int f26255i2;

    /* JADX INFO: renamed from: s */
    public Serializable f26256s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5804q(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26254h2 = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26248V1 = obj;
        this.f26255i2 |= Integer.MIN_VALUE;
        return this.f26254h2.m13298V(null, 0, this);
    }
}
