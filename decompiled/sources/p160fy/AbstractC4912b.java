package p160fy;

import com.google.protobuf.EnumC1814f0;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p106dy.EnumC4052c;
import p131ey.InterfaceC4404o1;

/* JADX INFO: renamed from: fy.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4912b {

    /* JADX INFO: renamed from: a */
    public AbstractC4914d[] f23359a;

    /* JADX INFO: renamed from: b */
    public int f23360b;

    /* JADX INFO: renamed from: c */
    public int f23361c;

    /* JADX INFO: renamed from: d */
    public C4911a0 f23362d;

    /* JADX INFO: renamed from: f */
    public final AbstractC4914d m12364f() {
        AbstractC4914d abstractC4914dMo11820i;
        C4911a0 c4911a0;
        synchronized (this) {
            try {
                AbstractC4914d[] abstractC4914dArrMo11821j = this.f23359a;
                if (abstractC4914dArrMo11821j == null) {
                    abstractC4914dArrMo11821j = mo11821j();
                    this.f23359a = abstractC4914dArrMo11821j;
                } else if (this.f23360b >= abstractC4914dArrMo11821j.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC4914dArrMo11821j, abstractC4914dArrMo11821j.length * 2);
                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                    this.f23359a = (AbstractC4914d[]) objArrCopyOf;
                    abstractC4914dArrMo11821j = (AbstractC4914d[]) objArrCopyOf;
                }
                int i11 = this.f23361c;
                do {
                    abstractC4914dMo11820i = abstractC4914dArrMo11821j[i11];
                    if (abstractC4914dMo11820i == null) {
                        abstractC4914dMo11820i = mo11820i();
                        abstractC4914dArrMo11821j[i11] = abstractC4914dMo11820i;
                    }
                    i11++;
                    if (i11 >= abstractC4914dArrMo11821j.length) {
                        i11 = 0;
                    }
                } while (!abstractC4914dMo11820i.mo11852a(this));
                this.f23361c = i11;
                this.f23360b++;
                c4911a0 = this.f23362d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c4911a0 != null) {
            c4911a0.m12363y(1);
        }
        return abstractC4914dMo11820i;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC4404o1 m12365g() {
        C4911a0 c4911a0;
        synchronized (this) {
            c4911a0 = this.f23362d;
            if (c4911a0 == null) {
                int i11 = this.f23360b;
                c4911a0 = new C4911a0(1, EnumC1814f0.EDITION_MAX_VALUE, EnumC4052c.DROP_OLDEST);
                c4911a0.mo4803e(Integer.valueOf(i11));
                this.f23362d = c4911a0;
            }
        }
        return c4911a0;
    }

    /* JADX INFO: renamed from: i */
    public abstract AbstractC4914d mo11820i();

    /* JADX INFO: renamed from: j */
    public abstract AbstractC4914d[] mo11821j();

    /* JADX INFO: renamed from: k */
    public final void m12366k(AbstractC4914d abstractC4914d) {
        C4911a0 c4911a0;
        int i11;
        Continuation[] continuationArrMo11853b;
        synchronized (this) {
            try {
                int i12 = this.f23360b - 1;
                this.f23360b = i12;
                c4911a0 = this.f23362d;
                if (i12 == 0) {
                    this.f23361c = 0;
                }
                AbstractC6405j.m14276d(abstractC4914d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo11853b = abstractC4914d.mo11853b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrMo11853b) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f28134a);
            }
        }
        if (c4911a0 != null) {
            c4911a0.m12363y(-1);
        }
    }
}
