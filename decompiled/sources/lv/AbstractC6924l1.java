package lv;

import mv.InterfaceC7353g;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5851o;
import p432rv.InterfaceC9210l0;
import p488uv.AbstractC10434f0;

/* JADX INFO: renamed from: lv.l1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6924l1 extends AbstractC6949u implements InterfaceC5840f, InterfaceC5851o {
    @Override // p224iv.InterfaceC5840f
    public final boolean isExternal() {
        return ((AbstractC10434f0) mo15105u()).f41715s;
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isInfix() {
        mo15105u();
        return false;
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isInline() {
        return ((AbstractC10434f0) mo15105u()).f41710M;
    }

    @Override // p224iv.InterfaceC5840f
    public final boolean isOperator() {
        mo15105u();
        return false;
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isSuspend() {
        mo15105u();
        return false;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: o */
    public final AbstractC6911i0 mo15098o() {
        return mo15058v().f29975H;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: p */
    public final InterfaceC7353g mo15099p() {
        return null;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: t */
    public final boolean mo15101t() {
        return mo15058v().mo15101t();
    }

    /* JADX INFO: renamed from: u */
    public abstract InterfaceC9210l0 mo15105u();

    /* JADX INFO: renamed from: v */
    public abstract AbstractC6939q1 mo15058v();
}
