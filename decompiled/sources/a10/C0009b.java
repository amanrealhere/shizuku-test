package a10;

import android.content.Context;
import android.os.IInterface;
import android.view.ScrollFeedbackProvider;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.InterfaceC0308c0;
import androidx.core.widget.NestedScrollView;
import androidx.picker.widget.SeslNumberPicker;
import androidx.room.C0624a0;
import androidx.work.impl.WorkDatabase;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import b50.AbstractC1064d;
import ca.C1610h;
import ca.C1615m;
import ca.InterfaceC1607e;
import ca.InterfaceC1609g;
import com.google.android.gms.common.api.Status;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.sec.spac.core.data.local.C3367e0;
import com.sec.spac.core.data.local.C3369f0;
import com.sec.spac.core.data.local.C3371g0;
import com.sec.spac.core.data.local.C3373h0;
import com.sec.spac.core.data.local.p075db.dao.PolicyDao;
import com.sec.spac.core.data.local.p075db.model.PolicyModel;
import et.C4298b;
import f30.AbstractC4560d;
import java.lang.reflect.Array;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6489h0;
import lv.AbstractC6911i0;
import lv.C6892d1;
import lv.C6904g1;
import lv.C6916j1;
import lv.C6919k0;
import lv.C6926m0;
import lv.C6932o0;
import lv.C6938q0;
import lv.C6944s0;
import lv.C6945s1;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.C0076d;
import p012ab.RunnableC0209u;
import p015ak.C0270e;
import p021ay.C0875c0;
import p021ay.InterfaceC0898k;
import p040c0.C1270c0;
import p040c0.InterfaceC1268b0;
import p040c0.InterfaceC1303t;
import p083d4.AbstractC3898n0;
import p083d4.C3890k1;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p099dq.AbstractC4012c;
import p108e0.C4114h;
import p115e8.C4206c;
import p116e9.C4212d;
import p130ex.InterfaceC4354o;
import p137f3.C4543i;
import p183h3.C5302f;
import p192hc.C5395b;
import p192hc.C5403j;
import p192hc.C5404k;
import p192hc.C5405l;
import p192hc.C5406m;
import p192hc.C5409p;
import p192hc.C5410q;
import p200hv.C5479h;
import p201hw.C5483d;
import p225iw.C5885q;
import p225iw.C5890v;
import p228j.C5935e0;
import p228j.LayoutInflaterFactory2C5937f0;
import p238j9.C6120d;
import p274l1.C6521f;
import p278l5.C6605n0;
import p278l5.InterfaceC6612u;
import p294lw.EnumC6972f;
import p299m1.InterfaceC7062n;
import p305m7.BinderC7227p;
import p305m7.InterfaceC7214c;
import p305m7.InterfaceC7225n;
import p306m8.C7238b;
import p318n7.C7501g;
import p355os.C7978e;
import p355os.InterfaceC7980f;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9227u;
import p453t3.EnumC9711a;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p474u9.AbstractC10177l0;
import p488uv.AbstractC10426b0;
import p488uv.AbstractC10433f;
import p488uv.AbstractC10437h;
import p488uv.AbstractC10466y;
import p488uv.C10438h0;
import p488uv.C10439i;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p488uv.C10464w;
import p488uv.C10467z;
import p489uw.C10470c;
import p492v0.C10629d;
import p500v9.C10736h;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11304sd;
import p545x9.AbstractC11807m9;
import p564xv.C12122o;
import p622zv.EnumC13187c;
import r00.C8821d;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: a10.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0009b implements InterfaceC0008a, InterfaceC0308c0, InterfaceC1303t, InterfaceC1607e, InterfaceC3894m, InterfaceC7980f, InterfaceC9958v, InterfaceC1609g, InterfaceC6612u, InterfaceC9213n, InterfaceC7225n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32a;

    /* JADX INFO: renamed from: b */
    public Object f33b;

    public /* synthetic */ C0009b(int i11, Object obj) {
        this.f32a = i11;
        this.f33b = obj;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public boolean mo16A(MenuC9947k menuC9947k) {
        Window.Callback callback;
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) this.f33b;
        if (menuC9947k != menuC9947k.mo19213k() || !layoutInflaterFactory2C5937f0.f26667v2 || (callback = layoutInflaterFactory2C5937f0.f26635M.getCallback()) == null || layoutInflaterFactory2C5937f0.f26627G2) {
            return true;
        }
        callback.onMenuOpened(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public void m17B(float f11, float f12, float f13, float f14) {
        C7238b c7238b = (C7238b) this.f33b;
        InterfaceC7062n interfaceC7062nM15564q = c7238b.m15564q();
        long jM20561a = AbstractC11304sd.m20561a(C6521f.m14539d(c7238b.m15570w()) - (f13 + f11), C6521f.m14537b(c7238b.m15570w()) - (f14 + f12));
        if (C6521f.m14539d(jM20561a) < 0.0f || C6521f.m14537b(jM20561a) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        c7238b.m15550K(jM20561a);
        interfaceC7062nM15564q.mo15255m(f11, f12);
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: C */
    public Object mo18C(C10442j0 c10442j0, Object obj) {
        return mo36e(c10442j0, obj);
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: D */
    public Object mo19D(AbstractC10426b0 abstractC10426b0, Object obj) {
        return null;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: E */
    public Object mo20E(C10464w c10464w, Object obj) {
        return null;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: F */
    public Object mo21F(AbstractC10433f abstractC10433f, Object obj) {
        return null;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: G */
    public Object mo22G(C10439i c10439i, Object obj) {
        return mo36e(c10439i, obj);
    }

    /* JADX INFO: renamed from: H */
    public void m23H() {
        int i11;
        int i12 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f33b;
            if (i12 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i12];
            int[] iArr = (int[]) c0076d.f178b;
            int[] iArrM2660u = AbstractC1064d.m2660u(0, iArr.length, iArr);
            int i13 = 0;
            for (int i14 = 128; i14 > 0; i14 >>>= 1) {
                for (int i15 = 0; i15 < 256; i15 = i11 + i14) {
                    i13++;
                    int i16 = AbstractC4560d.f22454a[i13];
                    i11 = i15;
                    while (i11 < i15 + i14) {
                        int i17 = i11 + i14;
                        int iM11995a = AbstractC4560d.m11995a(((long) i16) * ((long) iArrM2660u[i17]));
                        iArrM2660u[i17] = iArrM2660u[i11] - iM11995a;
                        iArrM2660u[i11] = iArrM2660u[i11] + iM11995a;
                        i11++;
                    }
                }
            }
            c0076d.f178b = iArrM2660u;
            i12++;
        }
    }

    /* JADX INFO: renamed from: I */
    public void m24I(Runnable runnable) {
        ((NestedScrollView) this.f33b).post(runnable);
    }

    /* JADX INFO: renamed from: J */
    public void m25J(RunnableC0209u runnableC0209u, long j11) {
        ((NestedScrollView) this.f33b).postDelayed(runnableC0209u, j11);
    }

    /* JADX INFO: renamed from: K */
    public void m26K(C10736h definition) {
        AbstractC6405j.m14278f(definition, "definition");
        AbstractC2834b.m8509z(((C4298b) this.f33b).m11761a(definition));
    }

    /* JADX INFO: renamed from: L */
    public void m27L() {
        for (int i11 = 0; i11 < 256; i11++) {
            short[] sArr = (short[]) this.f33b;
            short s5 = sArr[i11];
            sArr[i11] = (short) (s5 - ((short) (((short) ((s5 * 20159) >> 26)) * 3329)));
        }
    }

    /* JADX INFO: renamed from: M */
    public void m28M(Runnable runnable) {
        ((NestedScrollView) this.f33b).removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: N */
    public InterfaceC9196f m29N(C12122o javaClass) {
        C5885q c5885q;
        AbstractC6405j.m14278f(javaClass, "javaClass");
        C10470c c10470cM21550c = javaClass.m21550c();
        if (c10470cM21550c == null || EnumC6972f.SOURCE != null) {
            Class<?> declaringClass = javaClass.f46058a.getDeclaringClass();
            C12122o c12122o = declaringClass != null ? new C12122o(declaringClass) : null;
            if (c12122o != null) {
                InterfaceC9196f interfaceC9196fM29N = m29N(c12122o);
                InterfaceC4354o interfaceC4354oMo13449q0 = interfaceC9196fM29N != null ? interfaceC9196fM29N.mo13449q0() : null;
                InterfaceC9203i interfaceC9203iMo11798e = interfaceC4354oMo13449q0 != null ? interfaceC4354oMo13449q0.mo11798e(javaClass.m21552e(), EnumC13187c.FROM_JAVA_LOADER) : null;
                if (interfaceC9203iMo11798e instanceof InterfaceC9196f) {
                    return (InterfaceC9196f) interfaceC9203iMo11798e;
                }
            } else if (c10470cM21550c != null && (c5885q = (C5885q) AbstractC7332o.m15722J(AbstractC7333p.m15779i(((C5483d) this.f33b).m13022c(c10470cM21550c.m19761b())))) != null) {
                C5890v c5890v = c5885q.f26459Q.f26392d;
                c5890v.getClass();
                return c5890v.m13479v(javaClass.m21552e(), javaClass);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public void m30O() {
        C10629d c10629d = (C10629d) this.f33b;
        int i11 = 0;
        int i12 = new C5479h(0, c10629d.f42457c - 1, 1).f25223b;
        if (i12 >= 0) {
            while (true) {
                ((C4114h) c10629d.f42455a[i11]).f21068b.resumeWith(Unit.f28134a);
                if (i11 == i12) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        c10629d.m19935h();
    }

    /* JADX INFO: renamed from: P */
    public void m31P(float f11, float f12) {
        ((C7238b) this.f33b).m15564q().mo15255m(f11, f12);
    }

    @Override // p355os.InterfaceC7980f
    /* JADX INFO: renamed from: a */
    public boolean mo32a(C7978e contentType) {
        AbstractC6405j.m14278f(contentType, "contentType");
        return contentType.m17051z((C7978e) this.f33b);
    }

    @Override // ca.InterfaceC1609g
    /* JADX INFO: renamed from: b */
    public C1615m mo33b(Object obj) {
        AtomicReference atomicReference = (AtomicReference) this.f33b;
        if (atomicReference.get() != null) {
            C6120d c6120d = (C6120d) atomicReference.get();
            C1615m c1615m = new C1615m();
            c1615m.m3463h(c6120d);
            return c1615m;
        }
        C4212d c4212d = new C4212d(Status.f6822e);
        C1615m c1615m2 = new C1615m();
        c1615m2.m3462g(c4212d);
        return c1615m2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public Object m34c(PolicyModel policyModel, AbstractC9529c abstractC9529c) {
        C3373h0 c3373h0;
        if (abstractC9529c instanceof C3373h0) {
            c3373h0 = (C3373h0) abstractC9529c;
            int i11 = c3373h0.f18970s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3373h0.f18970s = i11 - Integer.MIN_VALUE;
            } else {
                c3373h0 = new C3373h0(this, abstractC9529c);
            }
        } else {
            c3373h0 = new C3373h0(this, abstractC9529c);
        }
        Object objInsert = c3373h0.f18968e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3373h0.f18970s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            PolicyDao policyDao = (PolicyDao) this.f33b;
            c3373h0.f18970s = 1;
            objInsert = policyDao.insert(policyModel, c3373h0);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("PolicyLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public void mo35d(MenuC9947k menuC9947k, boolean z9) {
        C5935e0 c5935e0;
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) this.f33b;
        MenuC9947k menuC9947kMo19213k = menuC9947k.mo19213k();
        int i11 = 0;
        boolean z11 = menuC9947kMo19213k != menuC9947k;
        if (z11) {
            menuC9947k = menuC9947kMo19213k;
        }
        C5935e0[] c5935e0Arr = layoutInflaterFactory2C5937f0.f26622B2;
        int length = c5935e0Arr != null ? c5935e0Arr.length : 0;
        while (true) {
            if (i11 < length) {
                c5935e0 = c5935e0Arr[i11];
                if (c5935e0 != null && c5935e0.f26585h == menuC9947k) {
                    break;
                } else {
                    i11++;
                }
            } else {
                c5935e0 = null;
                break;
            }
        }
        if (c5935e0 != null) {
            if (!z11) {
                layoutInflaterFactory2C5937f0.m13603s(c5935e0, z9);
            } else {
                layoutInflaterFactory2C5937f0.m13601q(c5935e0.f26578a, c5935e0, menuC9947kMo19213k);
                layoutInflaterFactory2C5937f0.m13603s(c5935e0, true);
            }
        }
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: e */
    public Object mo36e(InterfaceC9227u interfaceC9227u, Object obj) {
        return new C6919k0((AbstractC6911i0) this.f33b, interfaceC9227u);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public Object m37f(AbstractC9529c abstractC9529c) {
        C3367e0 c3367e0;
        if (abstractC9529c instanceof C3367e0) {
            c3367e0 = (C3367e0) abstractC9529c;
            int i11 = c3367e0.f18947s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3367e0.f18947s = i11 - Integer.MIN_VALUE;
            } else {
                c3367e0 = new C3367e0(this, abstractC9529c);
            }
        } else {
            c3367e0 = new C3367e0(this, abstractC9529c);
        }
        Object objDeleteAll = c3367e0.f18945e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3367e0.f18947s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            PolicyDao policyDao = (PolicyDao) this.f33b;
            c3367e0.f18947s = 1;
            objDeleteAll = policyDao.deleteAll(c3367e0);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("PolicyLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: g */
    public void mo14g(long[] jArr) {
        long[] jArr2 = ((long[][]) this.f33b)[((int) (jArr[1] >>> 56)) & ScoverState.TYPE_NFC_SMART_COVER];
        long[] jArr3 = {jArr2[0], jArr2[1]};
        for (int i11 = 14; i11 >= 0; i11--) {
            long j11 = jArr3[0];
            long j12 = jArr3[1];
            long j13 = j12 >>> 56;
            long j14 = (j13 << 7) ^ ((((j11 << 8) ^ j13) ^ (j13 << 1)) ^ (j13 << 2));
            jArr3[0] = j14;
            long j15 = (j11 >>> 56) | (j12 << 8);
            jArr3[1] = j15;
            long[] jArr4 = ((long[][]) this.f33b)[((int) (jArr[i11 >>> 3] >>> ((i11 & 7) << 3))) & ScoverState.TYPE_NFC_SMART_COVER];
            jArr3[0] = jArr4[0] ^ j14;
            jArr3[1] = j15 ^ jArr4[1];
        }
        jArr[0] = jArr3[0];
        jArr[1] = jArr3[1];
    }

    @Override // p040c0.InterfaceC1303t
    public InterfaceC1268b0 get(int i11) {
        return (C1270c0) this.f33b;
    }

    @Override // androidx.core.widget.InterfaceC0308c0
    public Context getContext() {
        return ((NestedScrollView) this.f33b).mContext;
    }

    @Override // androidx.core.widget.InterfaceC0308c0
    public int getHeight() {
        return ((NestedScrollView) this.f33b).getHeight();
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: h */
    public Object mo38h(AbstractC10437h abstractC10437h, Object obj) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public Object m39i(AbstractC9529c abstractC9529c) {
        C3369f0 c3369f0;
        if (abstractC9529c instanceof C3369f0) {
            c3369f0 = (C3369f0) abstractC9529c;
            int i11 = c3369f0.f18955s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3369f0.f18955s = i11 - Integer.MIN_VALUE;
            } else {
                c3369f0 = new C3369f0(this, abstractC9529c);
            }
        } else {
            c3369f0 = new C3369f0(this, abstractC9529c);
        }
        Object all = c3369f0.f18953e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3369f0.f18955s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(all);
            PolicyDao policyDao = (PolicyDao) this.f33b;
            c3369f0.f18955s = 1;
            all = policyDao.getAll(c3369f0);
            if (all == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(all);
        }
        AbstractC4012c.m11451c("PolicyLocalDataSource", "getAll - size: " + ((List) all).size());
        return all;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: j */
    public Object mo40j(C10440i0 c10440i0, Object obj) {
        return mo36e(c10440i0, obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public Object m41k(AbstractC9529c abstractC9529c) {
        C3371g0 c3371g0;
        if (abstractC9529c instanceof C3371g0) {
            c3371g0 = (C3371g0) abstractC9529c;
            int i11 = c3371g0.f18963s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3371g0.f18963s = i11 - Integer.MIN_VALUE;
            } else {
                c3371g0 = new C3371g0(this, abstractC9529c);
            }
        } else {
            c3371g0 = new C3371g0(this, abstractC9529c);
        }
        Object pollingIntervalSeconds = c3371g0.f18961e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3371g0.f18963s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(pollingIntervalSeconds);
            PolicyDao policyDao = (PolicyDao) this.f33b;
            c3371g0.f18963s = 1;
            pollingIntervalSeconds = policyDao.getPollingIntervalSeconds(c3371g0);
            if (pollingIntervalSeconds == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(pollingIntervalSeconds);
        }
        AbstractC4012c.m11451c("PolicyLocalDataSource", "getPollingIntervalSeconds: " + ((Long) pollingIntervalSeconds));
        return pollingIntervalSeconds;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: l */
    public Object mo42l(Object obj, C10467z c10467z) {
        return null;
    }

    @Override // p305m7.InterfaceC7225n
    /* JADX INFO: renamed from: m */
    public void mo43m(IInterface iInterface, BinderC7227p binderC7227p) {
        InterfaceC7214c iListenableWorkerImpl = (InterfaceC7214c) iInterface;
        AbstractC6405j.m14278f(iListenableWorkerImpl, "iListenableWorkerImpl");
        RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = (RemoteListenableDelegatingWorker) this.f33b;
        String strM22535a = remoteListenableDelegatingWorker.f48227b.f3444b.m22535a("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        if (strM22535a == null) {
            throw new IllegalArgumentException("Need to specify a class name for the RemoteListenableWorker to delegate to.");
        }
        byte[] bArrM20385a = AbstractC11061fg.m20385a(new C7501g(strM22535a, remoteListenableDelegatingWorker.f3473f));
        AbstractC6405j.m14277e(bArrM20385a, "marshall(...)");
        iListenableWorkerImpl.mo15525k(binderC7227p, bArrM20385a);
    }

    /* JADX INFO: renamed from: n */
    public void m44n(CancellationException cancellationException) {
        C10629d c10629d = (C10629d) this.f33b;
        int i11 = c10629d.f42457c;
        InterfaceC0898k[] interfaceC0898kArr = new InterfaceC0898k[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            interfaceC0898kArr[i12] = ((C4114h) c10629d.f42455a[i12]).f21068b;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            interfaceC0898kArr[i13].mo2443w(cancellationException);
        }
        if (!c10629d.m19939l()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: o */
    public Object mo45o(AbstractC10466y abstractC10466y, Object obj) {
        return null;
    }

    @Override // ca.InterfaceC1607e
    public void onSuccess(Object obj) {
        ((C1610h) ((C4206c) this.f33b).f21320b).f6535a.m3464i();
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: p */
    public Object mo46p(C10438h0 descriptor, Object obj) {
        int i11;
        AbstractC6911i0 abstractC6911i0 = (AbstractC6911i0) this.f33b;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        List listMo16240h0 = descriptor.mo16240h0();
        AbstractC6405j.m14277e(listMo16240h0, "getContextReceiverParameters(...)");
        if (listMo16240h0.isEmpty()) {
            i11 = (descriptor.f41748m2 != null ? 1 : 0) + (descriptor.f41749n2 != null ? 1 : 0);
        } else {
            i11 = -1;
        }
        if (descriptor.f41754s) {
            if (i11 == -1) {
                return new C6944s0(abstractC6911i0, descriptor);
            }
            if (i11 == 0) {
                return new C6926m0(abstractC6911i0, descriptor);
            }
            if (i11 == 1) {
                return new C6932o0(abstractC6911i0, descriptor);
            }
            if (i11 == 2) {
                return new C6938q0(abstractC6911i0, descriptor);
            }
        } else {
            if (i11 == -1) {
                return new C6945s1(abstractC6911i0, descriptor);
            }
            if (i11 == 0) {
                return new C6892d1(abstractC6911i0, descriptor);
            }
            if (i11 == 1) {
                return new C6904g1(abstractC6911i0, descriptor);
            }
            if (i11 == 2) {
                return new C6916j1(abstractC6911i0, descriptor);
            }
        }
        throw new C0875c0("Unsupported property: " + descriptor);
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: q */
    public Object mo47q(C10462u c10462u, Object obj) {
        return null;
    }

    @Override // p432rv.InterfaceC9213n
    /* JADX INFO: renamed from: r */
    public Object mo48r(C10458r0 c10458r0, Object obj) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        int i11 = 0;
        switch (this.f32a) {
            case 12:
                AppBarLayout appBarLayout = (AppBarLayout) this.f33b;
                C3896m1 c3896m2 = appBarLayout.getFitsSystemWindows() ? c3896m1 : null;
                if (!Objects.equals(appBarLayout.f6894s, c3896m2)) {
                    AbstractC11807m9.m21114b("AppBarLayout", EnumC9711a.APPBAR_HEIGHT, new C0270e(9, appBarLayout, c3896m2));
                    appBarLayout.f6894s = c3896m2;
                    if (appBarLayout.f6895s2 != null && appBarLayout.getTopInset() > 0) {
                        i11 = 1;
                    }
                    appBarLayout.setWillNotDraw(i11 ^ 1);
                    appBarLayout.requestLayout();
                }
                break;
            default:
                C3890k1 c3890k1 = c3896m1.f20458a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f33b;
                if (!Objects.equals(coordinatorLayout.f1463j2, c3896m1)) {
                    coordinatorLayout.f1463j2 = c3896m1;
                    boolean z9 = c3896m1.m11312d() > 0;
                    coordinatorLayout.f1464k2 = z9;
                    coordinatorLayout.setWillNotDraw(!z9 && coordinatorLayout.getBackground() == null);
                    if (!c3890k1.mo11265k()) {
                        int childCount = coordinatorLayout.getChildCount();
                        while (i11 < childCount) {
                            View childAt = coordinatorLayout.getChildAt(i11);
                            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                            if (!childAt.getFitsSystemWindows() || ((C5302f) childAt.getLayoutParams()).f24552a == null || !c3890k1.mo11265k()) {
                                i11++;
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                break;
        }
        return c3896m1;
    }

    @Override // p278l5.InterfaceC6612u
    /* JADX INFO: renamed from: t */
    public void mo50t(SeslNumberPicker seslNumberPicker, int i11, int i12) {
        ((C6605n0) this.f33b).m14672e();
    }

    public String toString() {
        switch (this.f32a) {
            case 11:
                C0076d[] c0076dArr = (C0076d[]) this.f33b;
                String strM19441g = "\n[";
                for (int i11 = 0; i11 < c0076dArr.length; i11++) {
                    strM19441g = strM19441g + "Inner Matrix " + i11 + " " + c0076dArr[i11].toString();
                    if (i11 != c0076dArr.length - 1) {
                        strM19441g = AbstractC10177l0.m19441g(strM19441g, ",\n");
                    }
                }
                return AbstractC10177l0.m19441g(strM19441g, "]");
            default:
                return super.toString();
        }
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: u */
    public void mo15u(long[] jArr) {
        long[][] jArr2 = (long[][]) this.f33b;
        if (jArr2 == null) {
            this.f33b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 2);
        } else {
            long[] jArr3 = jArr2[1];
            if (((jArr[0] ^ jArr3[0]) | (jArr[1] ^ jArr3[1])) == 0) {
                return;
            }
        }
        long[] jArr4 = ((long[][]) this.f33b)[1];
        jArr4[0] = jArr[0];
        jArr4[1] = jArr[1];
        for (int i11 = 2; i11 < 256; i11 += 2) {
            long[][] jArr5 = (long[][]) this.f33b;
            long[] jArr6 = jArr5[i11 >> 1];
            long[] jArr7 = jArr5[i11];
            long j11 = jArr6[0];
            long j12 = jArr6[1];
            long j13 = ((j12 >> 63) & 135) ^ (j11 << 1);
            jArr7[0] = j13;
            long j14 = (j11 >>> 63) | (j12 << 1);
            jArr7[1] = j14;
            long[] jArr8 = jArr5[1];
            long[] jArr9 = jArr5[i11 + 1];
            jArr9[0] = jArr8[0] ^ j13;
            jArr9[1] = jArr8[1] ^ j14;
        }
    }

    /* JADX INFO: renamed from: v */
    public C5395b m51v(C5409p c5409p) {
        LinkedHashMap linkedHashMap = m55z(c5409p.f25056a).f25041h;
        if (linkedHashMap.containsKey(c5409p)) {
            throw new IllegalStateException("already declared: " + c5409p);
        }
        C5404k c5404k = new C5404k(c5409p, c5409p.f25058c.equals("<init>") ? 65537 : 1);
        linkedHashMap.put(c5409p, c5404k);
        return c5404k.f25033c;
    }

    /* JADX INFO: renamed from: w */
    public void m52w(C5406m c5406m, int i11) {
        LinkedHashMap linkedHashMap = m55z(c5406m.f25042a).f25040g;
        if (!linkedHashMap.containsKey(c5406m)) {
            linkedHashMap.put(c5406m, new C5403j(c5406m, i11));
        } else {
            throw new IllegalStateException("already declared: " + c5406m);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m53x(byte b9, C6489h0 c6489h0, byte[] bArr) {
        byte[] bArr2 = new byte[128];
        c6489h0.m14448k(32, 32, bArr);
        c6489h0.mo11226d(b9);
        c6489h0.mo12729h(0, 128, bArr2);
        for (int i11 = 0; i11 < 32; i11++) {
            int iM2621I = AbstractC1064d.m2621I(i11 * 4, bArr2);
            int i12 = (iM2621I & 1431655765) + ((iM2621I >>> 1) & 1431655765);
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = i13 * 4;
                ((short[]) this.f33b)[(i11 * 8) + i13] = (short) (((short) ((i12 >>> i14) & 3)) - ((short) ((i12 >>> (i14 + 2)) & 3)));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m54y(byte b9, C6489h0 c6489h0, byte[] bArr) {
        byte[] bArr2 = new byte[192];
        c6489h0.m14448k(32, 32, bArr);
        c6489h0.mo11226d(b9);
        c6489h0.mo12729h(0, 192, bArr2);
        for (int i11 = 0; i11 < 64; i11++) {
            int iM2624L = AbstractC1064d.m2624L(i11 * 3, bArr2);
            int i12 = (iM2624L & 2396745) + ((iM2624L >>> 1) & 2396745) + ((iM2624L >>> 2) & 2396745);
            for (int i13 = 0; i13 < 4; i13++) {
                int i14 = i13 * 6;
                ((short[]) this.f33b)[(i11 * 4) + i13] = (short) (((short) ((i12 >>> i14) & 7)) - ((short) ((i12 >>> (i14 + 3)) & 7)));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public C5405l m55z(C5410q c5410q) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f33b;
        C5405l c5405l = (C5405l) linkedHashMap.get(c5410q);
        if (c5405l != null) {
            return c5405l;
        }
        C5405l c5405l2 = new C5405l(c5410q);
        linkedHashMap.put(c5410q, c5405l2);
        return c5405l2;
    }

    public /* synthetic */ C0009b(int i11, boolean z9) {
        this.f32a = i11;
    }

    public C0009b(C4543i c4543i) {
        this.f32a = 11;
        int i11 = c4543i.f22291c;
        this.f33b = new C0076d[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            ((C0076d[]) this.f33b)[i12] = new C0076d(c4543i);
        }
    }

    public C0009b(PolicyDao policyDao) {
        this.f32a = 7;
        AbstractC6405j.m14278f(policyDao, "policyDao");
        this.f33b = policyDao;
    }

    public C0009b(String str, C0624a0 c0624a0) {
        this.f32a = 2;
        this.f33b = new C0624a0(2, c0624a0);
    }

    public C0009b(WorkDatabase workDatabase) {
        this.f32a = 18;
        AbstractC6405j.m14278f(workDatabase, "workDatabase");
        this.f33b = workDatabase;
    }

    public C0009b(int i11) {
        this.f32a = i11;
        switch (i11) {
            case 13:
                this.f33b = new short[256];
                break;
            case 16:
                this.f33b = new LinkedHashMap();
                break;
            case 22:
                this.f33b = new C8821d((short) 16);
                break;
            case 28:
                this.f33b = new C4298b();
                break;
            default:
                this.f33b = new C10629d(new C4114h[16]);
                break;
        }
    }

    public C0009b(ViewGroup viewGroup) {
        this.f32a = 9;
        this.f33b = ScrollFeedbackProvider.createProvider(viewGroup);
    }

    public C0009b(float f11) {
        this.f32a = 4;
        this.f33b = new C1270c0(f11, 0.01f);
    }
}
