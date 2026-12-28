package p233j4;

import androidx.lifecycle.C0548l0;
import androidx.room.C0663n0;
import aq.C0726b0;
import ar.C0757a;
import io.ktor.client.engine.cio.C5732t;
import io.ktor.utils.p222io.jvm.javaio.C5778a;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import my.C7414b;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p021ay.C0919r;
import p021ay.C0934w;
import p086d7.C3952j;
import p115e8.C4208e;
import p131ey.InterfaceC4387j;
import p195hi.C5422b;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6093y implements InterfaceC6057g {

    /* JADX INFO: renamed from: a */
    public final C6043b0 f27160a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6045c f27161b;

    /* JADX INFO: renamed from: c */
    public final CoroutineScope f27162c;

    /* JADX INFO: renamed from: d */
    public final C3952j f27163d;

    /* JADX INFO: renamed from: f */
    public int f27165f;

    /* JADX INFO: renamed from: g */
    public C0915p1 f27166g;

    /* JADX INFO: renamed from: i */
    public final C0726b0 f27168i;

    /* JADX INFO: renamed from: j */
    public final C6866o f27169j;

    /* JADX INFO: renamed from: k */
    public final C6866o f27170k;

    /* JADX INFO: renamed from: l */
    public final C0726b0 f27171l;

    /* JADX INFO: renamed from: e */
    public final C7414b f27164e = new C7414b();

    /* JADX INFO: renamed from: h */
    public final C4208e f27167h = new C4208e(21);

    public C6093y(C6043b0 c6043b0, List list, InterfaceC6045c interfaceC6045c, CoroutineScope coroutineScope) {
        this.f27160a = c6043b0;
        this.f27161b = interfaceC6045c;
        this.f27162c = coroutineScope;
        Continuation continuation = null;
        this.f27163d = new C3952j(new C0154r0(this, continuation, 26));
        this.f27168i = new C0726b0(this, list);
        final int i11 = 0;
        this.f27169j = AbstractC11248pe.m20529b(new Function0(this) { // from class: j4.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6093y f27032b;

            {
                this.f27032b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws IOException {
                int i12 = i11;
                C6093y c6093y = this.f27032b;
                switch (i12) {
                    case 0:
                        C6043b0 c6043b1 = c6093y.f27160a;
                        File canonicalFile = ((File) c6043b1.f26994c.invoke()).getCanonicalFile();
                        synchronized (C6043b0.f26991e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = C6043b0.f26990d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            AbstractC6405j.m14275c(absolutePath);
                            linkedHashSet.add(absolutePath);
                        }
                        return new C6052e0(canonicalFile, c6043b1.f26992a, (InterfaceC6062i0) c6043b1.f26993b.invoke(canonicalFile), new C0757a(canonicalFile, 1));
                    default:
                        return ((C6052e0) c6093y.f27169j.getValue()).f27019c;
                }
            }
        });
        final int i12 = 1;
        this.f27170k = AbstractC11248pe.m20529b(new Function0(this) { // from class: j4.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6093y f27032b;

            {
                this.f27032b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws IOException {
                int i13 = i12;
                C6093y c6093y = this.f27032b;
                switch (i13) {
                    case 0:
                        C6043b0 c6043b1 = c6093y.f27160a;
                        File canonicalFile = ((File) c6043b1.f26994c.invoke()).getCanonicalFile();
                        synchronized (C6043b0.f26991e) {
                            String absolutePath = canonicalFile.getAbsolutePath();
                            LinkedHashSet linkedHashSet = C6043b0.f26990d;
                            if (linkedHashSet.contains(absolutePath)) {
                                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                            }
                            AbstractC6405j.m14275c(absolutePath);
                            linkedHashSet.add(absolutePath);
                        }
                        return new C6052e0(canonicalFile, c6043b1.f26992a, (InterfaceC6062i0) c6043b1.f26993b.invoke(canonicalFile), new C0757a(canonicalFile, 1));
                    default:
                        return ((C6052e0) c6093y.f27169j.getValue()).f27019c;
                }
            }
        });
        this.f27171l = new C0726b0(coroutineScope, new C5422b(4, this), new C0934w(7), new C0548l0(this, continuation, 27));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m13865b(C6093y c6093y, AbstractC9529c abstractC9529c) {
        C6075p c6075p;
        C7414b c7414b;
        if (abstractC9529c instanceof C6075p) {
            c6075p = (C6075p) abstractC9529c;
            int i11 = c6075p.f27092H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6075p.f27092H = i11 - Integer.MIN_VALUE;
            } else {
                c6075p = new C6075p(c6093y, abstractC9529c);
            }
        } else {
            c6075p = new C6075p(c6093y, abstractC9529c);
        }
        Object obj = c6075p.f27094f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6075p.f27092H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7414b c7414b2 = c6093y.f27164e;
            c6075p.f27093e = c7414b2;
            c6075p.f27092H = 1;
            if (c7414b2.mo14314a(c6075p) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7414b = c6075p.f27093e;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            int i13 = c6093y.f27165f - 1;
            c6093y.f27165f = i13;
            if (i13 == 0) {
                C0915p1 c0915p1 = c6093y.f27166g;
                if (c0915p1 != null) {
                    c0915p1.mo2419e(null);
                }
                c6093y.f27166g = null;
            }
            return Unit.f28134a;
        } finally {
            c7414b.mo14315d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m13866c(C6093y c6093y, C6064j0 c6064j0, AbstractC9529c abstractC9529c) {
        C6077q c6077q;
        C0919r c0919r;
        if (abstractC9529c instanceof C6077q) {
            c6077q = (C6077q) abstractC9529c;
            int i11 = c6077q.f27105H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6077q.f27105H = i11 - Integer.MIN_VALUE;
            } else {
                c6077q = new C6077q(c6093y, abstractC9529c);
            }
        } else {
            c6077q = new C6077q(c6093y, abstractC9529c);
        }
        Object objM20541a = c6077q.f27107f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6077q.f27105H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM20541a);
            C0919r c0919r2 = c6064j0.f27046b;
            try {
                CoroutineContext coroutineContextMo2091j = c6064j0.f27048d.mo2091j(c6077q.getContext());
                C0548l0 c0548l0 = new C0548l0(c6093y, c6064j0, null, 25);
                c6077q.f27106e = c0919r2;
                c6077q.f27105H = 1;
                Object objM2355M = AbstractC0878d0.m2355M(coroutineContextMo2091j, c0548l0, c6077q);
                if (objM2355M == enumC9174a) {
                    return enumC9174a;
                }
                objM20541a = objM2355M;
                c0919r = c0919r2;
            } catch (Throwable th2) {
                th = th2;
                c0919r = c0919r2;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0919r = c6077q.f27106e;
            try {
                AbstractC11267qe.m20542b(objM20541a);
            } catch (Throwable th3) {
                th = th3;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            c0919r.m14306M(objM20541a);
        } else {
            c0919r.mo2465L(thM14262a);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m13867d(C6093y c6093y, AbstractC9529c abstractC9529c) {
        C6079r c6079r;
        C7414b c7414b;
        if (abstractC9529c instanceof C6079r) {
            c6079r = (C6079r) abstractC9529c;
            int i11 = c6079r.f27111H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6079r.f27111H = i11 - Integer.MIN_VALUE;
            } else {
                c6079r = new C6079r(c6093y, abstractC9529c);
            }
        } else {
            c6079r = new C6079r(c6093y, abstractC9529c);
        }
        Object obj = c6079r.f27113f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6079r.f27111H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7414b c7414b2 = c6093y.f27164e;
            c6079r.f27112e = c7414b2;
            c6079r.f27111H = 1;
            if (c7414b2.mo14314a(c6079r) == enumC9174a) {
                return enumC9174a;
            }
            c7414b = c7414b2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7414b = c6079r.f27112e;
            AbstractC11267qe.m20542b(obj);
        }
        Continuation continuation = null;
        try {
            int i13 = c6093y.f27165f + 1;
            c6093y.f27165f = i13;
            if (i13 == 1) {
                c6093y.f27166g = AbstractC0878d0.m2345C(c6093y.f27162c, null, null, new C6069m(c6093y, continuation, 1), 3);
            }
            return Unit.f28134a;
        } finally {
            c7414b.mo14315d(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r2.m2259j0(r0) == r1) goto L26;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13868e(C6093y c6093y, AbstractC9529c abstractC9529c) throws Throwable {
        C6081s c6081s;
        int iIntValue;
        int i11;
        Throwable th2;
        if (abstractC9529c instanceof C6081s) {
            c6081s = (C6081s) abstractC9529c;
            int i12 = c6081s.f27118H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6081s.f27118H = i12 - Integer.MIN_VALUE;
            } else {
                c6081s = new C6081s(c6093y, abstractC9529c);
            }
        } else {
            c6081s = new C6081s(c6093y, abstractC9529c);
        }
        Object objMo13854d = c6081s.f27120f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c6081s.f27118H;
        try {
            if (i13 == 0) {
                AbstractC11267qe.m20542b(objMo13854d);
                InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                c6081s.f27118H = 1;
                objMo13854d = interfaceC6062i0M13871h.mo13854d(c6081s);
                if (objMo13854d != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i13 != 1) {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = c6081s.f27119e;
                try {
                    AbstractC11267qe.m20542b(objMo13854d);
                    return Unit.f28134a;
                } catch (Throwable th3) {
                    th2 = th3;
                    c6093y.f27167h.m11671c0(new C6084t0(th2, i11));
                    throw th2;
                }
            }
            AbstractC11267qe.m20542b(objMo13854d);
            C0726b0 c0726b0 = c6093y.f27168i;
            c6081s.f27119e = iIntValue;
            c6081s.f27118H = 2;
        } catch (Throwable th4) {
            i11 = iIntValue;
            th2 = th4;
            c6093y.f27167h.m11671c0(new C6084t0(th2, i11));
            throw th2;
        }
        iIntValue = ((Number) objMo13854d).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        if (r10 == r2) goto L38;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13869f(C6093y c6093y, boolean z9, Continuation continuation) {
        C6083t c6083t;
        AbstractC6047c1 abstractC6047c1M11663T;
        Pair pair;
        AbstractC6047c1 abstractC6047c1;
        C4208e c4208e = c6093y.f27167h;
        if (continuation instanceof C6083t) {
            c6083t = (C6083t) continuation;
            int i11 = c6083t.f27123L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6083t.f27123L = i11 - Integer.MIN_VALUE;
            } else {
                c6083t = new C6083t(c6093y, continuation);
            }
        } else {
            c6083t = new C6083t(c6093y, continuation);
        }
        Object objMo13854d = c6083t.f27126s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6083t.f27123L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMo13854d);
            abstractC6047c1M11663T = c4208e.m11663T();
            if (abstractC6047c1M11663T instanceof C6050d1) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
            c6083t.f27125f = abstractC6047c1M11663T;
            c6083t.f27124e = z9;
            c6083t.f27123L = 1;
            objMo13854d = interfaceC6062i0M13871h.mo13854d(c6083t);
            if (objMo13854d != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                AbstractC11267qe.m20542b(objMo13854d);
                pair = (Pair) objMo13854d;
                abstractC6047c1 = (AbstractC6047c1) pair.f28131a;
                if (((Boolean) pair.f28132b).booleanValue()) {
                    c4208e.m11671c0(abstractC6047c1);
                }
                return abstractC6047c1;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objMo13854d);
            pair = (Pair) objMo13854d;
            abstractC6047c1 = (AbstractC6047c1) pair.f28131a;
            if (((Boolean) pair.f28132b).booleanValue()) {
                c4208e.m11671c0(abstractC6047c1);
            }
            return abstractC6047c1;
        }
        z9 = c6083t.f27124e;
        abstractC6047c1M11663T = c6083t.f27125f;
        AbstractC11267qe.m20542b(objMo13854d);
        int iIntValue = ((Number) objMo13854d).intValue();
        boolean z11 = abstractC6047c1M11663T instanceof C6048d;
        int i13 = z11 ? ((C6048d) abstractC6047c1M11663T).f27003a : -1;
        if (z11 && iIntValue == i13) {
            return abstractC6047c1M11663T;
        }
        Continuation continuation2 = null;
        if (z9) {
            InterfaceC6062i0 interfaceC6062i0M13871h2 = c6093y.m13871h();
            C0663n0 c0663n0 = new C0663n0(c6093y, continuation2, 4);
            c6083t.f27125f = null;
            c6083t.f27123L = 2;
            objMo13854d = interfaceC6062i0M13871h2.mo13853c(c0663n0, c6083t);
        } else {
            InterfaceC6062i0 interfaceC6062i0M13871h3 = c6093y.m13871h();
            C6085u c6085u = new C6085u(c6093y, i13, continuation2, 0);
            c6083t.f27125f = null;
            c6083t.f27123L = 3;
            objMo13854d = interfaceC6062i0M13871h3.mo13852b(c6085u, c6083t);
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008a A[Catch: b -> 0x0058, TryCatch #0 {b -> 0x0058, blocks: (B:19:0x0053, B:54:0x00e4, B:24:0x005d, B:51:0x00c8, B:32:0x0072, B:40:0x008a, B:42:0x0090, B:36:0x007b, B:48:0x00b7), top: B:78:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0144, TryCatch #1 {all -> 0x0144, blocks: (B:61:0x010a, B:63:0x011a, B:64:0x011f), top: B:79:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x011f A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {all -> 0x0144, blocks: (B:61:0x010a, B:63:0x011a, B:64:0x011f), top: B:79:0x010a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:70:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m13870g(C6093y c6093y, boolean z9, AbstractC9529c abstractC9529c) {
        C6087v c6087v;
        C6415t c6415t;
        C6042b c6042b;
        C6415t c6415t2;
        C6413r c6413r;
        C6042b c6042b2;
        C6089w c6089w;
        Object objMo13853c;
        C6413r c6413r2;
        C6415t c6415t3;
        int iHashCode;
        Object objMo13854d;
        boolean z11;
        int i11;
        Object obj;
        if (abstractC9529c instanceof C6087v) {
            c6087v = (C6087v) abstractC9529c;
            int i12 = c6087v.f27142X;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6087v.f27142X = i12 - Integer.MIN_VALUE;
            } else {
                c6087v = new C6087v(c6093y, abstractC9529c);
            }
        } else {
            c6087v = new C6087v(c6093y, abstractC9529c);
        }
        Object objMo13854d2 = c6087v.f27140M;
        Object c6048d = EnumC9174a.COROUTINE_SUSPENDED;
        Continuation continuation = null;
        try {
            switch (c6087v.f27142X) {
                case 0:
                    AbstractC11267qe.m20542b(objMo13854d2);
                    if (z9) {
                        c6087v.f27143e = z9;
                        c6087v.f27142X = 1;
                        objMo13854d2 = c6093y.m13872i(c6087v);
                        if (objMo13854d2 != c6048d) {
                            if (objMo13854d2 != null) {
                                iHashCode = objMo13854d2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                            c6087v.f27144f = objMo13854d2;
                            c6087v.f27143e = z9;
                            c6087v.f27139L = iHashCode;
                            c6087v.f27142X = 2;
                            objMo13854d = interfaceC6062i0M13871h.mo13854d(c6087v);
                            if (objMo13854d != c6048d) {
                                int i13 = iHashCode;
                                z11 = z9;
                                i11 = i13;
                                obj = objMo13854d2;
                                objMo13854d2 = objMo13854d;
                                return new C6048d(i11, ((Number) objMo13854d2).intValue(), obj);
                            }
                        }
                    } else {
                        InterfaceC6062i0 interfaceC6062i0M13871h2 = c6093y.m13871h();
                        c6087v.f27143e = z9;
                        c6087v.f27142X = 3;
                        objMo13854d2 = interfaceC6062i0M13871h2.mo13854d(c6087v);
                        if (objMo13854d2 != c6048d) {
                            int iIntValue = ((Number) objMo13854d2).intValue();
                            InterfaceC6062i0 interfaceC6062i0M13871h3 = c6093y.m13871h();
                            Function2 c6085u = new C6085u(c6093y, iIntValue, continuation, 1);
                            c6087v.f27143e = z9;
                            c6087v.f27142X = 4;
                            objMo13854d2 = interfaceC6062i0M13871h3.mo13852b(c6085u, c6087v);
                            if (objMo13854d2 == c6048d) {
                            }
                            return (C6048d) objMo13854d2;
                        }
                    }
                    return c6048d;
                case 1:
                    z9 = c6087v.f27143e;
                    AbstractC11267qe.m20542b(objMo13854d2);
                    if (objMo13854d2 != null) {
                        iHashCode = objMo13854d2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC6062i0 interfaceC6062i0M13871h4 = c6093y.m13871h();
                    c6087v.f27144f = objMo13854d2;
                    c6087v.f27143e = z9;
                    c6087v.f27139L = iHashCode;
                    c6087v.f27142X = 2;
                    objMo13854d = interfaceC6062i0M13871h4.mo13854d(c6087v);
                    if (objMo13854d != c6048d) {
                        int i14 = iHashCode;
                        z11 = z9;
                        i11 = i14;
                        obj = objMo13854d2;
                        objMo13854d2 = objMo13854d;
                        return new C6048d(i11, ((Number) objMo13854d2).intValue(), obj);
                    }
                    return c6048d;
                case 2:
                    i11 = c6087v.f27139L;
                    z11 = c6087v.f27143e;
                    obj = c6087v.f27144f;
                    try {
                        AbstractC11267qe.m20542b(objMo13854d2);
                        return new C6048d(i11, ((Number) objMo13854d2).intValue(), obj);
                    } catch (C6042b e2) {
                        e = e2;
                        z9 = z11;
                        c6415t = new C6415t();
                        InterfaceC6045c interfaceC6045c = c6093y.f27161b;
                        c6087v.f27144f = e;
                        c6087v.f27145s = c6415t;
                        c6087v.f27138H = c6415t;
                        c6087v.f27143e = z9;
                        c6087v.f27142X = 5;
                        Object objMo13856q = interfaceC6045c.mo13856q(e);
                        if (objMo13856q != c6048d) {
                            c6042b = e;
                            objMo13854d2 = objMo13856q;
                            c6415t2 = c6415t;
                            c6415t2.f28155a = objMo13854d2;
                            c6413r = new C6413r();
                            try {
                                c6089w = new C6089w(c6415t, c6093y, c6413r, (Continuation) null);
                                c6087v.f27144f = c6042b;
                                c6087v.f27145s = c6415t;
                                c6087v.f27138H = c6413r;
                                c6087v.f27142X = 6;
                                if (z9) {
                                    objMo13853c = c6089w.invoke(c6087v);
                                } else {
                                    objMo13853c = c6093y.m13871h().mo13853c(new C5778a(c6089w, continuation, 1), c6087v);
                                }
                                if (objMo13853c != c6048d) {
                                    c6413r2 = c6413r;
                                    c6415t3 = c6415t;
                                    Object obj2 = c6415t3.f28155a;
                                    c6048d = new C6048d(obj2 != null ? obj2.hashCode() : 0, c6413r2.f28153a, obj2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c6042b2 = c6042b;
                                AbstractC11229oe.m20518a(c6042b2, th);
                                throw c6042b2;
                            }
                        }
                        return c6048d;
                    }
                case 3:
                    z9 = c6087v.f27143e;
                    AbstractC11267qe.m20542b(objMo13854d2);
                    int iIntValue2 = ((Number) objMo13854d2).intValue();
                    InterfaceC6062i0 interfaceC6062i0M13871h5 = c6093y.m13871h();
                    Function2 c6085u2 = new C6085u(c6093y, iIntValue2, continuation, 1);
                    c6087v.f27143e = z9;
                    c6087v.f27142X = 4;
                    objMo13854d2 = interfaceC6062i0M13871h5.mo13852b(c6085u2, c6087v);
                    if (objMo13854d2 == c6048d) {
                        return c6048d;
                    }
                    return (C6048d) objMo13854d2;
                case 4:
                    boolean z12 = c6087v.f27143e;
                    AbstractC11267qe.m20542b(objMo13854d2);
                    return (C6048d) objMo13854d2;
                case 5:
                    z9 = c6087v.f27143e;
                    C6415t c6415t4 = (C6415t) c6087v.f27138H;
                    C6415t c6415t5 = c6087v.f27145s;
                    c6042b = (C6042b) c6087v.f27144f;
                    AbstractC11267qe.m20542b(objMo13854d2);
                    c6415t2 = c6415t4;
                    c6415t = c6415t5;
                    c6415t2.f28155a = objMo13854d2;
                    c6413r = new C6413r();
                    c6089w = new C6089w(c6415t, c6093y, c6413r, (Continuation) null);
                    c6087v.f27144f = c6042b;
                    c6087v.f27145s = c6415t;
                    c6087v.f27138H = c6413r;
                    c6087v.f27142X = 6;
                    if (z9) {
                        objMo13853c = c6089w.invoke(c6087v);
                    } else {
                        objMo13853c = c6093y.m13871h().mo13853c(new C5778a(c6089w, continuation, 1), c6087v);
                    }
                    if (objMo13853c != c6048d) {
                        c6413r2 = c6413r;
                        c6415t3 = c6415t;
                        Object obj3 = c6415t3.f28155a;
                        c6048d = new C6048d(obj3 != null ? obj3.hashCode() : 0, c6413r2.f28153a, obj3);
                    }
                    return c6048d;
                case 6:
                    c6413r2 = (C6413r) c6087v.f27138H;
                    c6415t3 = c6087v.f27145s;
                    c6042b2 = (C6042b) c6087v.f27144f;
                    try {
                        AbstractC11267qe.m20542b(objMo13854d2);
                        Object obj4 = c6415t3.f28155a;
                        c6048d = new C6048d(obj4 != null ? obj4.hashCode() : 0, c6413r2.f28153a, obj4);
                        return c6048d;
                    } catch (Throwable th3) {
                        th = th3;
                        AbstractC11229oe.m20518a(c6042b2, th);
                        throw c6042b2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C6042b e11) {
            e = e11;
        }
    }

    @Override // p233j4.InterfaceC6057g
    /* JADX INFO: renamed from: a */
    public final Object mo13861a(Function2 function2, Continuation continuation) {
        C6056f1 c6056f1 = (C6056f1) continuation.getContext().mo2090U(C6053e1.f27023a);
        if (c6056f1 != null) {
            c6056f1.m13860b(this);
        }
        return AbstractC0878d0.m2355M(new C6056f1(c6056f1, this), new C0154r0(this, function2, (Continuation) null), continuation);
    }

    @Override // p233j4.InterfaceC6057g
    public final InterfaceC4387j getData() {
        return this.f27163d;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC6062i0 m13871h() {
        return (InterfaceC6062i0) this.f27170k.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final Object m13872i(AbstractC9529c abstractC9529c) {
        return ((C6052e0) this.f27169j.getValue()).m13857a(new C6071n(3, (Continuation) null), abstractC9529c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m13873j(Object obj, boolean z9, AbstractC9529c abstractC9529c) {
        C6091x c6091x;
        C6413r c6413r;
        if (abstractC9529c instanceof C6091x) {
            c6091x = (C6091x) abstractC9529c;
            int i11 = c6091x.f27154H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6091x.f27154H = i11 - Integer.MIN_VALUE;
            } else {
                c6091x = new C6091x(this, abstractC9529c);
            }
        } else {
            c6091x = new C6091x(this, abstractC9529c);
        }
        Object obj2 = c6091x.f27156f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6091x.f27154H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj2);
            C6413r c6413r2 = new C6413r();
            C6052e0 c6052e0 = (C6052e0) this.f27169j.getValue();
            C5732t c5732t = new C5732t(c6413r2, this, obj, z9, null);
            c6091x.f27155e = c6413r2;
            c6091x.f27154H = 1;
            if (c6052e0.m13858b(c5732t, c6091x) == enumC9174a) {
                return enumC9174a;
            }
            c6413r = c6413r2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6413r = c6091x.f27155e;
            AbstractC11267qe.m20542b(obj2);
        }
        return new Integer(c6413r.f28153a);
    }
}
