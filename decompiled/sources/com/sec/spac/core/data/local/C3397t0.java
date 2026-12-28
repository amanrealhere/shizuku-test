package com.sec.spac.core.data.local;

import com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3397t0 {

    /* JADX INFO: renamed from: a */
    public final TokenValidationPolicyDao f19059a;

    public C3397t0(TokenValidationPolicyDao tokenValidationPolicyDao) {
        AbstractC6405j.m14278f(tokenValidationPolicyDao, "tokenValidationPolicyDao");
        this.f19059a = tokenValidationPolicyDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10191a(TokenValidationPolicyModel tokenValidationPolicyModel, AbstractC9529c abstractC9529c) {
        C3395s0 c3395s0;
        if (abstractC9529c instanceof C3395s0) {
            c3395s0 = (C3395s0) abstractC9529c;
            int i11 = c3395s0.f19055s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3395s0.f19055s = i11 - Integer.MIN_VALUE;
            } else {
                c3395s0 = new C3395s0(this, abstractC9529c);
            }
        } else {
            c3395s0 = new C3395s0(this, abstractC9529c);
        }
        Object objInsert = c3395s0.f19053e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3395s0.f19055s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            c3395s0.f19055s = 1;
            objInsert = this.f19059a.insert(tokenValidationPolicyModel, c3395s0);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("TokenValidationPolicyLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m10192b(String str, AbstractC9529c abstractC9529c) {
        C3393r0 c3393r0;
        if (abstractC9529c instanceof C3393r0) {
            c3393r0 = (C3393r0) abstractC9529c;
            int i11 = c3393r0.f19046H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3393r0.f19046H = i11 - Integer.MIN_VALUE;
            } else {
                c3393r0 = new C3393r0(this, abstractC9529c);
            }
        } else {
            c3393r0 = new C3393r0(this, abstractC9529c);
        }
        Object byTokenName = c3393r0.f19048f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3393r0.f19046H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(byTokenName);
            c3393r0.f19047e = str;
            c3393r0.f19046H = 1;
            byTokenName = this.f19059a.getByTokenName(str, c3393r0);
            if (byTokenName == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3393r0.f19047e;
            AbstractC11267qe.m20542b(byTokenName);
        }
        AbstractC4012c.m11451c("TokenValidationPolicyLocalDataSource", "getByTokenName - tokenName: " + str);
        return byTokenName;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m10193c(AbstractC9529c abstractC9529c) {
        C3389p0 c3389p0;
        if (abstractC9529c instanceof C3389p0) {
            c3389p0 = (C3389p0) abstractC9529c;
            int i11 = c3389p0.f19036s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3389p0.f19036s = i11 - Integer.MIN_VALUE;
            } else {
                c3389p0 = new C3389p0(this, abstractC9529c);
            }
        } else {
            c3389p0 = new C3389p0(this, abstractC9529c);
        }
        Object objDeleteAll = c3389p0.f19034e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3389p0.f19036s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            c3389p0.f19036s = 1;
            objDeleteAll = this.f19059a.deleteAll(c3389p0);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("TokenValidationPolicyLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m10194d(AbstractC9529c abstractC9529c) {
        C3391q0 c3391q0;
        if (abstractC9529c instanceof C3391q0) {
            c3391q0 = (C3391q0) abstractC9529c;
            int i11 = c3391q0.f19042s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3391q0.f19042s = i11 - Integer.MIN_VALUE;
            } else {
                c3391q0 = new C3391q0(this, abstractC9529c);
            }
        } else {
            c3391q0 = new C3391q0(this, abstractC9529c);
        }
        Object all = c3391q0.f19040e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3391q0.f19042s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(all);
            c3391q0.f19042s = 1;
            all = this.f19059a.getAll(c3391q0);
            if (all == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(all);
        }
        AbstractC4012c.m11451c("TokenValidationPolicyLocalDataSource", "getAll - size: " + ((List) all).size());
        return all;
    }
}
