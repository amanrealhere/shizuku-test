package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.fragment.app.C0436e0;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.sec.spac.core.domain.model.CredentialRefreshResult;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import np.C7629w;
import p099dq.AbstractC4012c;
import p100dr.AbstractC4019g;
import p100dr.C4020h;
import p100dr.C4021i;
import p100dr.C4035w;
import p213i7.C5652f;
import p257k3.AbstractC6317a;
import p292lp.C6815m0;
import p359ow.C8055d;
import p428rp.InterfaceC8966a;
import p522w9.AbstractC11267qe;
import p559xq.AbstractC12074n;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13032e;
import p606z6.C13061t;
import p606z6.C13062u;
import p606z6.EnumC13067z;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/internal/worker/FptRefreshWorker;", "Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "dr/w", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class FptRefreshWorker extends BaseCoroutineWorker {

    /* JADX INFO: renamed from: h */
    public static final C4035w f19150h = new C4035w(1);

    /* JADX INFO: renamed from: i */
    public static final C13032e f19151i;

    static {
        EnumC13067z enumC13067z = EnumC13067z.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC13067z networkType = EnumC13067z.CONNECTED;
        AbstractC6405j.m14278f(networkType, "networkType");
        f19151i = new C13032e(new C5652f(null), networkType, false, false, false, false, -1L, -1L, AbstractC7332o.m15711A0(linkedHashSet));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FptRefreshWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams, "FptRefreshWorker");
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: g */
    public final Object mo10428g(Exception exc, Continuation continuation) {
        C4021i c4021i;
        if (continuation instanceof C4021i) {
            c4021i = (C4021i) continuation;
            int i11 = c4021i.f20837s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4021i.f20837s = i11 - Integer.MIN_VALUE;
            } else {
                c4021i = new C4021i(this, (AbstractC9529c) continuation);
            }
        } else {
            c4021i = new C4021i(this, (AbstractC9529c) continuation);
        }
        Object obj = c4021i.f20835e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4021i.f20837s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC6317a.m14176t("Failed with exception: ", exc.getMessage(), "FptRefreshWorker", exc);
            Context context = this.f48226a;
            AbstractC6405j.m14277e(context, "getApplicationContext(...)");
            c4021i.f20837s = 1;
            if (f19150h.m11463b(context, true, true, c4021i) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return new C13061t();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc A[PHI: r12
      0x00bc: PHI (r12v15 'this' com.sec.spac.internal.worker.FptRefreshWorker) = 
      (r12v1 'this' com.sec.spac.internal.worker.FptRefreshWorker)
      (r12v18 'this' com.sec.spac.internal.worker.FptRefreshWorker)
     binds: [B:32:0x00a0, B:39:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8 A[PHI: r2 r8 r12 r13
      0x00e8: PHI (r2v6 com.sec.spac.internal.worker.FptRefreshWorker) = (r2v5 com.sec.spac.internal.worker.FptRefreshWorker), (r2v7 com.sec.spac.internal.worker.FptRefreshWorker) binds: [B:48:0x00e4, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v2 java.lang.String) binds: [B:48:0x00e4, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r12v22 int) = (r12v17 int), (r12v28 int) binds: [B:48:0x00e4, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r13v28 java.lang.Object) = (r13v24 java.lang.Object), (r13v1 java.lang.Object) binds: [B:48:0x00e4, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b0, code lost:
    
        if (r13 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0115, code lost:
    
        if (r6.m11463b(r12, true, true, r0) == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013a, code lost:
    
        if (r6.m11463b(r12, true, true, r0) == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015e, code lost:
    
        if (r6.m11463b(r12, true, false, r0) == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (r6.m11463b(r12, false, false, r0) == r1) goto L73;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00e8, please report this as an issue */
    @Override // com.sec.spac.internal.worker.BaseCoroutineWorker
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10429h(AbstractC9529c abstractC9529c) {
        C4020h c4020h;
        int i11;
        C6815m0 c6815m0;
        FptRefreshWorker fptRefreshWorker;
        int i12;
        C6815m0 c6815m1;
        if (abstractC9529c instanceof C4020h) {
            c4020h = (C4020h) abstractC9529c;
            int i13 = c4020h.f20831M;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c4020h.f20831M = i13 - Integer.MIN_VALUE;
            } else {
                c4020h = new C4020h(this, abstractC9529c);
            }
        } else {
            c4020h = new C4020h(this, abstractC9529c);
        }
        Object objM16146b = c4020h.f20829H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c4020h.f20831M;
        C4035w c4035w = f19150h;
        String str = "FptRefreshWorker";
        switch (i14) {
            case 0:
                AbstractC11267qe.m20542b(objM16146b);
                AbstractC4012c.m11453e("FptRefreshWorker", "Starting FPT refresh");
                C12832l c12832l = C12832l.f47463a;
                C8055d c8055dM22328x = C12832l.m22328x();
                c4020h.f20832e = this;
                c4020h.f20831M = 1;
                objM16146b = ((C7629w) ((InterfaceC8966a) c8055dM22328x.f34114a)).m16146b(c4020h);
                if (objM16146b != enumC9174a) {
                    i11 = AbstractC4019g.f20828a[((CredentialRefreshResult) objM16146b).ordinal()];
                    if (i11 == 1) {
                        AbstractC4012c.m11453e("FptRefreshWorker", "FPT refreshed. Scheduling next cycle.");
                        Context context = this.f48226a;
                        AbstractC6405j.m14277e(context, "getApplicationContext(...)");
                        c4020h.f20832e = null;
                        c4020h.f20831M = 2;
                    } else if (i11 != 2) {
                        AbstractC4012c.m11453e("FptRefreshWorker", "FPT not due yet; rescheduling with remaining delay (no delay-0 spin)");
                        Context context2 = this.f48226a;
                        AbstractC6405j.m14277e(context2, "getApplicationContext(...)");
                        c4020h.f20832e = null;
                        c4020h.f20831M = 3;
                    } else {
                        if (i11 != 3) {
                            AbstractC4012c.m11453e("FptRefreshWorker", "FPT refresh skipped; local TTL bound by LTT. Not rescheduling FPT worker (LTT refresh will re-arm).");
                            return AbstractC13064w.m22545b();
                        }
                        if (i11 != 4) {
                            AbstractC4012c.m11453e("FptRefreshWorker", "FPT refresh already in progress; scheduling follow-up");
                            Context context3 = this.f48226a;
                            AbstractC6405j.m14277e(context3, "getApplicationContext(...)");
                            c4020h.f20832e = null;
                            c4020h.f20831M = 4;
                        } else {
                            if (i11 == 5) {
                                throw new C0436e0(7);
                            }
                            if (this.f48227b.f3447e < AbstractC12074n.f45960b.f45954c) {
                                C12832l c12832l2 = C12832l.f47463a;
                                c4020h.f20832e = this;
                                c4020h.f20831M = 5;
                                c6815m0 = C12832l.f47476n;
                                if (c6815m0 != null) {
                                    AbstractC6405j.m14283k("tgsDataSource");
                                    throw null;
                                }
                                objM16146b = c6815m0.m15014x(c4020h);
                            } else {
                                fptRefreshWorker = this;
                                i12 = fptRefreshWorker.f48227b.f3447e;
                                C12832l c12832l3 = C12832l.f47463a;
                                c4020h.f20832e = fptRefreshWorker;
                                c4020h.f20833f = "FptRefreshWorker";
                                c4020h.f20834s = i12;
                                c4020h.f20831M = 6;
                                c6815m1 = C12832l.f47476n;
                                if (c6815m1 == null) {
                                    AbstractC6405j.m14283k("tgsDataSource");
                                    throw null;
                                }
                                objM16146b = c6815m1.m15014x(c4020h);
                                if (objM16146b != enumC9174a) {
                                    AbstractC4012c.m11454f(str, "FPT refresh failed (attempt=" + i12 + ", prereqs=" + objM16146b + "). Rescheduling.", null);
                                    Context context4 = fptRefreshWorker.f48226a;
                                    AbstractC6405j.m14277e(context4, "getApplicationContext(...)");
                                    c4020h.f20832e = null;
                                    c4020h.f20833f = null;
                                    c4020h.f20831M = 7;
                                }
                            }
                        }
                    }
                    break;
                }
                return enumC9174a;
            case 1:
                this = c4020h.f20832e;
                AbstractC11267qe.m20542b(objM16146b);
                i11 = AbstractC4019g.f20828a[((CredentialRefreshResult) objM16146b).ordinal()];
                if (i11 == 1) {
                    if (i11 != 2) {
                        AbstractC4012c.m11453e("FptRefreshWorker", "FPT not due yet; rescheduling with remaining delay (no delay-0 spin)");
                        Context context5 = this.f48226a;
                        AbstractC6405j.m14277e(context5, "getApplicationContext(...)");
                        c4020h.f20832e = null;
                        c4020h.f20831M = 3;
                    } else {
                        if (i11 != 3) {
                            AbstractC4012c.m11453e("FptRefreshWorker", "FPT refresh skipped; local TTL bound by LTT. Not rescheduling FPT worker (LTT refresh will re-arm).");
                            return AbstractC13064w.m22545b();
                        }
                        if (i11 != 4) {
                            AbstractC4012c.m11453e("FptRefreshWorker", "FPT refresh already in progress; scheduling follow-up");
                            Context context6 = this.f48226a;
                            AbstractC6405j.m14277e(context6, "getApplicationContext(...)");
                            c4020h.f20832e = null;
                            c4020h.f20831M = 4;
                        } else {
                            if (i11 == 5) {
                                throw new C0436e0(7);
                            }
                            if (this.f48227b.f3447e < AbstractC12074n.f45960b.f45954c) {
                                C12832l c12832l4 = C12832l.f47463a;
                                c4020h.f20832e = this;
                                c4020h.f20831M = 5;
                                c6815m0 = C12832l.f47476n;
                                if (c6815m0 != null) {
                                    AbstractC6405j.m14283k("tgsDataSource");
                                    throw null;
                                }
                                objM16146b = c6815m0.m15014x(c4020h);
                            } else {
                                fptRefreshWorker = this;
                                i12 = fptRefreshWorker.f48227b.f3447e;
                                C12832l c12832l5 = C12832l.f47463a;
                                c4020h.f20832e = fptRefreshWorker;
                                c4020h.f20833f = "FptRefreshWorker";
                                c4020h.f20834s = i12;
                                c4020h.f20831M = 6;
                                c6815m1 = C12832l.f47476n;
                                if (c6815m1 == null) {
                                    AbstractC6405j.m14283k("tgsDataSource");
                                    throw null;
                                }
                                objM16146b = c6815m1.m15014x(c4020h);
                                if (objM16146b != enumC9174a) {
                                    AbstractC4012c.m11454f(str, "FPT refresh failed (attempt=" + i12 + ", prereqs=" + objM16146b + "). Rescheduling.", null);
                                    Context context7 = fptRefreshWorker.f48226a;
                                    AbstractC6405j.m14277e(context7, "getApplicationContext(...)");
                                    c4020h.f20832e = null;
                                    c4020h.f20833f = null;
                                    c4020h.f20831M = 7;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    AbstractC4012c.m11453e("FptRefreshWorker", "FPT refreshed. Scheduling next cycle.");
                    Context context8 = this.f48226a;
                    AbstractC6405j.m14277e(context8, "getApplicationContext(...)");
                    c4020h.f20832e = null;
                    c4020h.f20831M = 2;
                    break;
                }
                return enumC9174a;
            case 2:
                AbstractC11267qe.m20542b(objM16146b);
                return AbstractC13064w.m22545b();
            case 3:
                AbstractC11267qe.m20542b(objM16146b);
                return AbstractC13064w.m22545b();
            case 4:
                AbstractC11267qe.m20542b(objM16146b);
                return AbstractC13064w.m22545b();
            case 5:
                this = c4020h.f20832e;
                AbstractC11267qe.m20542b(objM16146b);
                if (((Boolean) objM16146b).booleanValue()) {
                    AbstractC4012c.m11454f("FptRefreshWorker", "FPT refresh failed, retrying", null);
                    return new C13062u();
                }
                fptRefreshWorker = this;
                i12 = fptRefreshWorker.f48227b.f3447e;
                C12832l c12832l6 = C12832l.f47463a;
                c4020h.f20832e = fptRefreshWorker;
                c4020h.f20833f = "FptRefreshWorker";
                c4020h.f20834s = i12;
                c4020h.f20831M = 6;
                c6815m1 = C12832l.f47476n;
                if (c6815m1 == null) {
                    AbstractC6405j.m14283k("tgsDataSource");
                    throw null;
                }
                objM16146b = c6815m1.m15014x(c4020h);
                if (objM16146b != enumC9174a) {
                    AbstractC4012c.m11454f(str, "FPT refresh failed (attempt=" + i12 + ", prereqs=" + objM16146b + "). Rescheduling.", null);
                    Context context9 = fptRefreshWorker.f48226a;
                    AbstractC6405j.m14277e(context9, "getApplicationContext(...)");
                    c4020h.f20832e = null;
                    c4020h.f20833f = null;
                    c4020h.f20831M = 7;
                    break;
                }
                return enumC9174a;
            case 6:
                i12 = c4020h.f20834s;
                str = c4020h.f20833f;
                fptRefreshWorker = c4020h.f20832e;
                AbstractC11267qe.m20542b(objM16146b);
                AbstractC4012c.m11454f(str, "FPT refresh failed (attempt=" + i12 + ", prereqs=" + objM16146b + "). Rescheduling.", null);
                Context context10 = fptRefreshWorker.f48226a;
                AbstractC6405j.m14277e(context10, "getApplicationContext(...)");
                c4020h.f20832e = null;
                c4020h.f20833f = null;
                c4020h.f20831M = 7;
                break;
            case 7:
                AbstractC11267qe.m20542b(objM16146b);
                return new C13061t();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
