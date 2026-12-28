package p403qr;

import ac.AbstractC0220f;
import java.util.List;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.g1 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC8629g1 {
    /* JADX INFO: renamed from: b */
    default void mo17133b(C8664s0 c8664s0, List list, List list2) {
        boolean z9 = false;
        boolean z11 = list != null && list.size() == c8664s0.f36441b.size();
        AbstractC0220f abstractC0220f = c8664s0.f36441b;
        AbstractC0220f abstractC0220f2 = c8664s0.f36442c;
        AbstractC12580pf.m22105b(abstractC0220f.size(), "Incorrect number of required labels provided. Expected: %s", z11);
        if (list2 != null && list2.size() == abstractC0220f2.size()) {
            z9 = true;
        }
        AbstractC12580pf.m22105b(abstractC0220f2.size(), "Incorrect number of optional labels provided. Expected: %s", z9);
    }

    /* JADX INFO: renamed from: i */
    default void mo17137i(C8664s0 c8664s0, long j11, List list, List list2) {
        boolean z9 = false;
        boolean z11 = list != null && list.size() == c8664s0.f36441b.size();
        AbstractC0220f abstractC0220f = c8664s0.f36441b;
        AbstractC0220f abstractC0220f2 = c8664s0.f36442c;
        AbstractC12580pf.m22105b(abstractC0220f.size(), "Incorrect number of required labels provided. Expected: %s", z11);
        if (list2 != null && list2.size() == abstractC0220f2.size()) {
            z9 = true;
        }
        AbstractC12580pf.m22105b(abstractC0220f2.size(), "Incorrect number of optional labels provided. Expected: %s", z9);
    }
}
