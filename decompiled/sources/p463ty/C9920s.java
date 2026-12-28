package p463ty;

import java.util.LinkedHashMap;
import lu.C6853b;
import p403qr.C8627g;
import su.AbstractC9527a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ty.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9920s extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public String f40603H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f40604L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C8627g f40605M;

    /* JADX INFO: renamed from: Q */
    public int f40606Q;

    /* JADX INFO: renamed from: e */
    public C6853b f40607e;

    /* JADX INFO: renamed from: f */
    public C8627g f40608f;

    /* JADX INFO: renamed from: s */
    public LinkedHashMap f40609s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9920s(C8627g c8627g, AbstractC9527a abstractC9527a) {
        super(abstractC9527a);
        this.f40605M = c8627g;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40604L = obj;
        this.f40606Q |= Integer.MIN_VALUE;
        return C8627g.m17742a(this.f40605M, null, this);
    }
}
