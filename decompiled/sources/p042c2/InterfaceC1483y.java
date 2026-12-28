package p042c2;

import p003a2.C0036j;
import p003a2.C0050q;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: c2.y */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1483y extends InterfaceC1447m {
    /* JADX INFO: renamed from: G */
    default int mo3083G(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return mo136e(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC1446l1.Min, EnumC1449m1.Width, 2), AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }

    /* JADX INFO: renamed from: P */
    default int mo3085P(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return mo136e(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC1446l1.Max, EnumC1449m1.Height, 2), AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    /* JADX INFO: renamed from: e */
    InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11);

    /* JADX INFO: renamed from: f0 */
    default int mo3093f0(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return mo136e(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC1446l1.Min, EnumC1449m1.Height, 2), AbstractC12324ba.m21847b(i11, 0, 13)).getHeight();
    }

    /* JADX INFO: renamed from: v */
    default int mo3100v(AbstractC1475v0 abstractC1475v0, InterfaceC0032h0 interfaceC0032h0, int i11) {
        return mo136e(new C0050q(abstractC1475v0, abstractC1475v0.getLayoutDirection()), new C0036j(interfaceC0032h0, EnumC1446l1.Max, EnumC1449m1.Width, 2), AbstractC12324ba.m21847b(0, i11, 7)).getWidth();
    }
}
