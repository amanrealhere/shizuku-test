package p154fs;

import as.C0770b;
import ca.C1603a;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p267ks.C6431d;
import p267ks.C6433f;
import p522w9.AbstractC11267qe;
import p619zr.C13177c;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: fs.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4852f0 implements InterfaceC4868n0 {

    /* JADX INFO: renamed from: a */
    public final C13177c f23225a;

    /* JADX INFO: renamed from: b */
    public int f23226b;

    /* JADX INFO: renamed from: c */
    public C0770b f23227c;

    public C4852f0(C13177c client) {
        AbstractC6405j.m14278f(client, "client");
        this.f23225a = client;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p154fs.InterfaceC4868n0
    /* JADX INFO: renamed from: a */
    public final Object mo12332a(C6431d c6431d, AbstractC9529c abstractC9529c) {
        C4850e0 c4850e0;
        if (abstractC9529c instanceof C4850e0) {
            c4850e0 = (C4850e0) abstractC9529c;
            int i11 = c4850e0.f23218H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4850e0.f23218H = i11 - Integer.MIN_VALUE;
            } else {
                c4850e0 = new C4850e0(this, abstractC9529c);
            }
        } else {
            c4850e0 = new C4850e0(this, abstractC9529c);
        }
        Object objM12624a = c4850e0.f23220f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4850e0.f23218H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM12624a);
            C0770b c0770b = this.f23227c;
            if (c0770b != null) {
                AbstractC0878d0.m2368j(c0770b, null);
            }
            int i13 = this.f23226b;
            if (i13 >= 20) {
                throw new C1603a("Max send count 20 exceeded. Consider increasing the property maxSendCount if more is required.", 3);
            }
            this.f23226b = i13 + 1;
            C6433f c6433f = this.f23225a.f48409s;
            Object obj = c6431d.f28189d;
            c4850e0.f23219e = this;
            c4850e0.f23218H = 1;
            objM12624a = c6433f.m12624a(c6431d, obj, c4850e0);
            if (objM12624a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c4850e0.f23219e;
            AbstractC11267qe.m20542b(objM12624a);
        }
        C0770b c0770b2 = objM12624a instanceof C0770b ? (C0770b) objM12624a : null;
        if (c0770b2 != null) {
            this.f23227c = c0770b2;
            return c0770b2;
        }
        throw new IllegalStateException(("Failed to execute send pipeline. Expected [HttpClientCall], but received " + objM12624a).toString());
    }
}
