package p100dr;

import kotlin.jvm.functions.Function1;
import p008a7.C0120a0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4033u extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f20879H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f20880L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4035w f20881M;

    /* JADX INFO: renamed from: Q */
    public int f20882Q;

    /* JADX INFO: renamed from: e */
    public String f20883e;

    /* JADX INFO: renamed from: f */
    public Function1 f20884f;

    /* JADX INFO: renamed from: s */
    public C0120a0 f20885s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4033u(C4035w c4035w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20881M = c4035w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20880L = obj;
        this.f20882Q |= Integer.MIN_VALUE;
        return this.f20881M.m11462a(null, null, 0L, false, null, this);
    }
}
