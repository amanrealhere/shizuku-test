package p400qo;

import com.sec.spac.core.domain.model.AnonymousTokens;
import cr.C3526c;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import np.C7582d;
import np.C7586e0;
import np.C7629w;
import p099dq.AbstractC4012c;
import p195hi.C5422b;
import p20.C8114d;
import p203hy.C5518c;
import p376pp.AbstractC8244c;
import p376pp.C8242a;
import p376pp.C8243b;
import p376pp.C8247f;
import p376pp.C8249h;
import p428rp.InterfaceC8967b;
import p522w9.AbstractC11267qe;
import p557xo.C12050n;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: qo.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8603c {

    /* JADX INFO: renamed from: g */
    public static final Set f36281g = AbstractC7329l.m15683Q(new Integer[]{800001, 800012, 800013, 800003, 800101});

    /* JADX INFO: renamed from: a */
    public final C8114d f36282a;

    /* JADX INFO: renamed from: b */
    public final C7582d f36283b;

    /* JADX INFO: renamed from: c */
    public final C7629w f36284c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8967b f36285d;

    /* JADX INFO: renamed from: e */
    public final C5518c f36286e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f36287f;

    public C8603c(C8114d c8114d, C7582d c7582d, C7629w c7629w, InterfaceC8967b policyServiceRepository, C5518c c5518c) {
        AbstractC6405j.m14278f(policyServiceRepository, "policyServiceRepository");
        this.f36282a = c8114d;
        this.f36283b = c7582d;
        this.f36284c = c7629w;
        this.f36285d = policyServiceRepository;
        this.f36286e = c5518c;
        this.f36287f = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m17679a(Throwable th2, AbstractC9529c abstractC9529c) {
        C8602b c8602b;
        boolean zContains;
        if (abstractC9529c instanceof C8602b) {
            c8602b = (C8602b) abstractC9529c;
            int i11 = c8602b.f36277H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8602b.f36277H = i11 - Integer.MIN_VALUE;
            } else {
                c8602b = new C8602b(this, abstractC9529c);
            }
        } else {
            c8602b = new C8602b(this, abstractC9529c);
        }
        Object obj = c8602b.f36279f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8602b.f36277H;
        Unit unit = Unit.f28134a;
        boolean zContains2 = true;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    this = c8602b.f36278e;
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                        return unit;
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                AbstractC4012c.m11453e("ChatCompletionsUseCase", "Policy refreshed successfully, tokens cleared");
                return unit;
            }
            AbstractC11267qe.m20542b(obj);
            if (th2 instanceof C8247f) {
                zContains = true;
            } else if (th2 instanceof AbstractC8244c) {
                zContains = f36281g.contains(Integer.valueOf(((AbstractC8244c) th2).f34775a));
            } else {
                zContains = false;
            }
            if (!zContains) {
                if (!(th2 instanceof C8249h) && !(th2 instanceof C8242a)) {
                    zContains2 = th2 instanceof AbstractC8244c ? AbstractC7333p.m15780j(800007, 800010, 800300).contains(Integer.valueOf(((AbstractC8244c) th2).f34775a)) : false;
                }
                if (zContains2) {
                    AbstractC4012c.m11452d("ChatCompletionsUseCase", "Token-related error detected, clearing tokens", th2);
                    c8602b.f36277H = 3;
                    if (this.f36284c.m16153i(c8602b) == enumC9174a) {
                    }
                }
                return unit;
            }
            AbstractC4012c.m11452d("ChatCompletionsUseCase", "Policy-related error detected, invalidating and refetching policy", th2);
            InterfaceC8967b interfaceC8967b = this.f36285d;
            c8602b.f36278e = this;
            c8602b.f36277H = 1;
            if (((C7586e0) interfaceC8967b).m16114j(c8602b) == enumC9174a) {
            }
            return enumC9174a;
            C7629w c7629w = this.f36284c;
            c8602b.f36278e = null;
            c8602b.f36277H = 2;
            if (c7629w.m16153i(c8602b) == enumC9174a) {
                return enumC9174a;
            }
            AbstractC4012c.m11453e("ChatCompletionsUseCase", "Policy refreshed successfully, tokens cleared");
            return unit;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("ChatCompletionsUseCase", "Failed to refresh policy", e2);
            return unit;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        if (r13.m17679a(r12, r0) == r1) goto L50;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17680b(C12050n c12050n, AbstractC9529c abstractC9529c) throws Throwable {
        C8601a c8601a;
        Exception exc;
        List list;
        Object objM16158n;
        if (abstractC9529c instanceof C8601a) {
            c8601a = (C8601a) abstractC9529c;
            int i11 = c8601a.f36273M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8601a.f36273M = i11 - Integer.MIN_VALUE;
            } else {
                c8601a = new C8601a(this, abstractC9529c);
            }
        } else {
            c8601a = new C8601a(this, abstractC9529c);
        }
        Object objM16103b = c8601a.f36271H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8601a.f36273M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM16103b);
                String str = c12050n.f45889a;
                c8601a.f36274e = this;
                c8601a.f36275f = c12050n;
                c8601a.f36273M = 1;
                objM16103b = this.f36283b.m16103b(str, c8601a);
                if (objM16103b != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                c12050n = c8601a.f36275f;
                this = (C8603c) c8601a.f36274e;
                AbstractC11267qe.m20542b(objM16103b);
            } else if (i12 == 2) {
                List list2 = c8601a.f36276s;
                c12050n = c8601a.f36275f;
                C8603c c8603c = (C8603c) c8601a.f36274e;
                AbstractC11267qe.m20542b(objM16103b);
                list = list2;
                this = c8603c;
                objM16158n = objM16103b;
                AnonymousTokens anonymousTokens = (AnonymousTokens) objM16158n;
                C8114d c8114d = this.f36282a;
                C5422b c5422b = new C5422b(25, this);
                c8601a.f36274e = this;
                c8601a.f36275f = null;
                c8601a.f36276s = null;
                c8601a.f36273M = 3;
                objM16103b = c8114d.m17196m(c12050n, anonymousTokens, list, c5422b);
                if (objM16103b == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 3) {
                    if (i12 == 4) {
                        AbstractC8244c abstractC8244c = (AbstractC8244c) c8601a.f36274e;
                        AbstractC11267qe.m20542b(objM16103b);
                        throw abstractC8244c;
                    }
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) c8601a.f36274e;
                    AbstractC11267qe.m20542b(objM16103b);
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    throw new C8243b(2, exc, message);
                }
                this = (C8603c) c8601a.f36274e;
                AbstractC11267qe.m20542b(objM16103b);
            }
            return (C3526c) objM16103b;
            list = (List) objM16103b;
            C7629w c7629w = this.f36284c;
            c8601a.f36274e = this;
            c8601a.f36275f = c12050n;
            c8601a.f36276s = list;
            c8601a.f36273M = 2;
            objM16158n = c7629w.m16158n(c8601a);
            if (objM16158n != enumC9174a) {
                AnonymousTokens anonymousTokens2 = (AnonymousTokens) objM16158n;
                C8114d c8114d2 = this.f36282a;
                C5422b c5422b2 = new C5422b(25, this);
                c8601a.f36274e = this;
                c8601a.f36275f = null;
                c8601a.f36276s = null;
                c8601a.f36273M = 3;
                objM16103b = c8114d2.m17196m(c12050n, anonymousTokens2, list, c5422b2);
                if (objM16103b == enumC9174a) {
                }
                return (C3526c) objM16103b;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (AbstractC8244c e11) {
            C8603c c8603c2 = this;
            c8601a.f36274e = e11;
            c8601a.f36275f = null;
            c8601a.f36276s = null;
            c8601a.f36273M = 4;
            if (c8603c2.m17679a(e11, c8601a) != enumC9174a) {
                throw e11;
            }
        } catch (Exception e12) {
            C8603c c8603c3 = this;
            exc = e12;
            c8601a.f36274e = exc;
            c8601a.f36275f = null;
            c8601a.f36276s = null;
            c8601a.f36273M = 5;
        }
        return enumC9174a;
    }
}
