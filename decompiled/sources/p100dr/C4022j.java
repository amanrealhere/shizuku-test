package p100dr;

import android.content.Context;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import su.AbstractC9529c;

/* JADX INFO: renamed from: dr.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4022j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public TokenValidationPolicyModel f20838H;

    /* JADX INFO: renamed from: L */
    public boolean f20839L;

    /* JADX INFO: renamed from: M */
    public boolean f20840M;

    /* JADX INFO: renamed from: Q */
    public long f20841Q;

    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object f20842X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ C4035w f20843Y;

    /* JADX INFO: renamed from: Z */
    public int f20844Z;

    /* JADX INFO: renamed from: e */
    public C4035w f20845e;

    /* JADX INFO: renamed from: f */
    public Context f20846f;

    /* JADX INFO: renamed from: s */
    public Object f20847s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4022j(C4035w c4035w, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f20843Y = c4035w;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f20842X = obj;
        this.f20844Z |= Integer.MIN_VALUE;
        return this.f20843Y.m11463b(null, false, false, this);
    }
}
