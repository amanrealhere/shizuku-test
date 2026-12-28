package p131ey;

import ec.C4223b;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p021ay.C0904m;
import p106dy.EnumC4052c;
import p160fy.AbstractC4912b;
import p160fy.AbstractC4913c;
import p160fy.AbstractC4914d;
import p160fy.InterfaceC4929s;

/* JADX INFO: renamed from: ey.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4410q1 extends AbstractC4912b implements InterfaceC4424w0, InterfaceC4387j, InterfaceC4929s {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f21891f = AtomicReferenceFieldUpdater.newUpdater(C4410q1.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e */
    public int f21892e;

    public C4410q1(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        return AbstractC7333p.m15779i(getValue());
    }

    @Override // p160fy.InterfaceC4929s
    /* JADX INFO: renamed from: b */
    public final InterfaceC4387j mo11819b(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        return (((i11 < 0 || i11 >= 2) && i11 != -2) || enumC4052c != EnumC4052c.DROP_OLDEST) ? AbstractC4374e1.m11851r(this, coroutineContext, i11, enumC4052c) : this;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007b, B:33:0x0083, B:36:0x008a, B:37:0x008e, B:39:0x0091, B:49:0x00b2, B:52:0x00c2, B:54:0x00e4, B:55:0x00e7, B:41:0x0097, B:45:0x009e, B:21:0x004d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007b, B:33:0x0083, B:36:0x008a, B:37:0x008e, B:39:0x0091, B:49:0x00b2, B:52:0x00c2, B:54:0x00e4, B:55:0x00e7, B:41:0x0097, B:45:0x009e, B:21:0x004d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007b, B:33:0x0083, B:36:0x008a, B:37:0x008e, B:39:0x0091, B:49:0x00b2, B:52:0x00c2, B:54:0x00e4, B:55:0x00e7, B:41:0x0097, B:45:0x009e, B:21:0x004d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007b, B:33:0x0083, B:36:0x008a, B:37:0x008e, B:39:0x0091, B:49:0x00b2, B:52:0x00c2, B:54:0x00e4, B:55:0x00e7, B:41:0x0097, B:45:0x009e, B:21:0x004d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007b, B:33:0x0083, B:36:0x008a, B:37:0x008e, B:39:0x0091, B:49:0x00b2, B:52:0x00c2, B:54:0x00e4, B:55:0x00e7, B:41:0x0097, B:45:0x009e, B:21:0x004d), top: B:62:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [ey.r1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [fy.d] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ey.r1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [ey.r1] */
    /* JADX WARN: Type inference failed for: r2v8, types: [ey.r1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [fy.b] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [ey.q1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [ey.q1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [ey.q1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00c1 -> B:31:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final java.lang.Object mo2086c(p131ey.InterfaceC4390k r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p131ey.C4410q1.mo2086c(ey.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: d */
    public final void mo4802d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: e */
    public final boolean mo4803e(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // p131ey.InterfaceC4404o1
    public final Object getValue() {
        C4223b c4223b = AbstractC4913c.f23364b;
        Object obj = f21891f.get(this);
        if (obj == c4223b) {
            return null;
        }
        return obj;
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        setValue(obj);
        return Unit.f28134a;
    }

    @Override // p160fy.AbstractC4912b
    /* JADX INFO: renamed from: i */
    public final AbstractC4914d mo11820i() {
        return new C4413r1();
    }

    @Override // p160fy.AbstractC4912b
    /* JADX INFO: renamed from: j */
    public final AbstractC4914d[] mo11821j() {
        return new C4413r1[2];
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11856l(Object obj, Object obj2) {
        C4223b c4223b = AbstractC4913c.f23364b;
        if (obj == null) {
            obj = c4223b;
        }
        if (obj2 == null) {
            obj2 = c4223b;
        }
        return m11857m(obj, obj2);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11857m(Object obj, Object obj2) {
        int i11;
        AbstractC4914d[] abstractC4914dArr;
        C4223b c4223b;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f21891f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC6405j.m14274b(obj3, obj)) {
                return false;
            }
            if (AbstractC6405j.m14274b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i12 = this.f21892e;
            if ((i12 & 1) != 0) {
                this.f21892e = i12 + 2;
                return true;
            }
            int i13 = i12 + 1;
            this.f21892e = i13;
            AbstractC4914d[] abstractC4914dArr2 = this.f23359a;
            while (true) {
                C4413r1[] c4413r1Arr = (C4413r1[]) abstractC4914dArr2;
                if (c4413r1Arr != null) {
                    for (C4413r1 c4413r1 : c4413r1Arr) {
                        if (c4413r1 != null) {
                            AtomicReference atomicReference = c4413r1.f21896a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (c4223b = AbstractC4374e1.f21787c)) {
                                    break;
                                }
                                C4223b c4223b2 = AbstractC4374e1.f21786b;
                                if (obj4 != c4223b2) {
                                    if (atomicReference.compareAndSet(obj4, c4223b2)) {
                                        ((C0904m) obj4).resumeWith(Unit.f28134a);
                                        break;
                                    }
                                } else {
                                    if (atomicReference.compareAndSet(obj4, c4223b)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i11 = this.f21892e;
                    if (i11 == i13) {
                        this.f21892e = i13 + 1;
                        return true;
                    }
                    abstractC4914dArr = this.f23359a;
                }
                abstractC4914dArr2 = abstractC4914dArr;
                i13 = i11;
            }
        }
    }

    @Override // p131ey.InterfaceC4424w0
    public final void setValue(Object obj) {
        if (obj == null) {
            obj = AbstractC4913c.f23364b;
        }
        m11857m(null, obj);
    }
}
