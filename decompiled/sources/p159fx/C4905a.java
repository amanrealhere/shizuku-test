package p159fx;

import kotlin.jvm.internal.AbstractC6405j;
import p031b8.AbstractC1084g;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p489uw.C10473f;

/* JADX INFO: renamed from: fx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4905a extends AbstractC1084g implements InterfaceC4908d {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23353c = 1;

    /* JADX INFO: renamed from: d */
    public final C10473f f23354d;

    /* JADX INFO: renamed from: e */
    public final Object f23355e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4905a(InterfaceC9184b declarationDescriptor, AbstractC7022x receiverType, C10473f c10473f) {
        super(receiverType);
        AbstractC6405j.m14278f(declarationDescriptor, "declarationDescriptor");
        AbstractC6405j.m14278f(receiverType, "receiverType");
        this.f23355e = declarationDescriptor;
        this.f23354d = c10473f;
    }

    /* JADX INFO: renamed from: X0 */
    public final C10473f m12362X0() {
        switch (this.f23353c) {
            case 0:
                break;
        }
        return this.f23354d;
    }

    @Override // p031b8.AbstractC1084g
    public final String toString() {
        switch (this.f23353c) {
            case 0:
                return getType() + ": Ctx { " + ((InterfaceC9196f) this.f23355e) + " }";
            default:
                return "Cxt { " + ((InterfaceC9184b) this.f23355e) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4905a(InterfaceC9196f interfaceC9196f, AbstractC7022x receiverType, C10473f c10473f) {
        super(receiverType);
        AbstractC6405j.m14278f(receiverType, "receiverType");
        this.f23355e = interfaceC9196f;
        this.f23354d = c10473f;
    }
}
