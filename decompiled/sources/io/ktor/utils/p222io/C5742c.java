package io.ktor.utils.p222io;

import io.ktor.utils.p222io.internal.C5774s;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.C6414s;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5742c extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C5743c0 f26034H;

    /* JADX INFO: renamed from: L */
    public C5743c0 f26035L;

    /* JADX INFO: renamed from: M */
    public C5774s f26036M;

    /* JADX INFO: renamed from: Q */
    public C5774s f26037Q;

    /* JADX INFO: renamed from: V1 */
    public long f26038V1;

    /* JADX INFO: renamed from: X */
    public ByteBuffer f26039X;

    /* JADX INFO: renamed from: Y */
    public C5743c0 f26040Y;

    /* JADX INFO: renamed from: Z */
    public long f26041Z;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26042e;

    /* JADX INFO: renamed from: f */
    public C5743c0 f26043f;

    /* JADX INFO: renamed from: h2 */
    public boolean f26044h2;

    /* JADX INFO: renamed from: i2 */
    public /* synthetic */ Object f26045i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ C5743c0 f26046j2;

    /* JADX INFO: renamed from: k2 */
    public int f26047k2;

    /* JADX INFO: renamed from: s */
    public C6414s f26048s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5742c(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26046j2 = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26045i2 = obj;
        this.f26047k2 |= Integer.MIN_VALUE;
        return this.f26046j2.m13326o(null, 0L, this);
    }
}
