package p461tq;

import androidx.datastore.preferences.protobuf.C0374l;
import androidx.room.C0651j0;
import androidx.room.C0656l;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import io.ktor.client.engine.cio.C5728p;
import java.io.File;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7323g0;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p079d0.C3625a;
import p086d7.C3951i;
import p097dn.C4005b;
import p099dq.AbstractC4012c;
import p126ep.C4288c;
import p126ep.EnumC4287b;
import p131ey.AbstractC4374e1;
import p233j4.C6054f;
import p233j4.InterfaceC6057g;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p302m4.C7151c;
import p302m4.C7154f;
import p402qq.C8605a;
import p429rq.C8969a;
import p429rq.C8970b;
import p429rq.C8971c;
import p447sq.C9481a;
import p522w9.AbstractC11079gf;
import p522w9.AbstractC11098hf;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11876s6;
import p545x9.AbstractC11888t6;
import p559xq.AbstractC12075o;
import p559xq.C12069i;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12161k;
import p566xx.C12163m;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.z0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9875z0 {

    /* JADX INFO: renamed from: a */
    public static volatile C7151c f40497a;

    /* JADX INFO: renamed from: b */
    public static final Object f40498b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C3951i f40499c;

    /* JADX INFO: renamed from: d */
    public static volatile String f40500d;

    /* JADX INFO: renamed from: e */
    public static volatile File f40501e;

    /* JADX INFO: renamed from: a */
    public static final PendingCheckpointBinding m19082a(PendingCheckpointBinding pendingCheckpointBinding) {
        Set setM10417e = pendingCheckpointBinding.getSourceTypes();
        Set setM15659g = (setM10417e == null || setM10417e.isEmpty()) ? AbstractC7325h0.m15659g("ATTESTATION") : pendingCheckpointBinding.getSourceTypes();
        C9833f0 c9833f0 = C9833f0.f40334a;
        String strM19052d = C9833f0.m19052d(pendingCheckpointBinding.getCheckpointNoteUtf8());
        return (AbstractC6405j.m14274b(setM15659g, pendingCheckpointBinding.getSourceTypes()) && AbstractC6405j.m14274b(strM19052d, pendingCheckpointBinding.getCheckpointDigest())) ? pendingCheckpointBinding : PendingCheckpointBinding.m10413a(pendingCheckpointBinding, strM19052d, setM15659g, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: b */
    public static final Object m19083b(InterfaceC6057g interfaceC6057g, String logPrefix, Throwable e2, long j11, AbstractC9529c abstractC9529c) {
        C9822b1 c9822b1;
        Throwable th2;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C9822b1) {
            c9822b1 = (C9822b1) abstractC9529c;
            int i11 = c9822b1.f40293f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9822b1.f40293f = i11 - Integer.MIN_VALUE;
            } else {
                c9822b1 = new C9822b1(abstractC9529c);
            }
        } else {
            c9822b1 = new C9822b1(abstractC9529c);
        }
        Object obj = c9822b1.f40292e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9822b1.f40293f;
        Continuation continuation = null;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    AbstractC11267qe.m20542b(obj);
                    th2 = null;
                } else {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                        return unit;
                    }
                    try {
                        AbstractC11267qe.m20542b(obj);
                        return unit;
                    } catch (Exception e11) {
                        e = e11;
                        th2 = null;
                    }
                }
                AbstractC6317a.m14177u("Failed to run consistency-disproof remediation hook: ", e.getMessage(), "TiledLogConsistencyFailureRecorder", th2);
                return unit;
            }
            AbstractC11267qe.m20542b(obj);
            AbstractC6405j.m14278f(e2, "e");
            if ((e2 instanceof C9845k0) || (e2 instanceof C9874z) || (!(e2 instanceof C8969a) && !(e2 instanceof C9843j0))) {
                C9844k c9844k = C9844k.f40375a;
                c9822b1.f40293f = 3;
                if (C9844k.m19060d(interfaceC6057g, logPrefix, j11, c9822b1) != enumC9174a) {
                    return unit;
                }
            } else {
                AbstractC6317a.m14177u("Consistency check confirmed fork/disproof: ", e2.getMessage(), "TiledLogConsistencyFailureRecorder", null);
                C9844k c9844k2 = C9844k.f40375a;
                c9822b1.f40293f = 1;
                AbstractC6405j.m14278f(logPrefix, "logPrefix");
                th2 = null;
                Object objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9840i(AbstractC11079gf.m20392a("tlog_consistency_proof_disproved_at_" + C9844k.m19063g(logPrefix)), j11, continuation, 0), c9822b1);
                if (objM20403a != enumC9174a) {
                    objM20403a = unit;
                }
                if (objM20403a != enumC9174a) {
                }
            }
            return enumC9174a;
            C3951i c3951i = f40499c;
            if (c3951i != null) {
                Set setM15659g = AbstractC7325h0.m15659g("CONSISTENCY_PROOF_DISPROVED");
                c9822b1.f40293f = 2;
                if (c3951i.invoke(th2, setM15659g, c9822b1) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return unit;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m19084c(C9847l0 c9847l0, InterfaceC6057g interfaceC6057g, C7154f c7154f, long j11, AbstractC9529c abstractC9529c) {
        C9861s0 c9861s0;
        C9847l0 c9847l1;
        String str;
        C9847l0 c9847l2;
        if (abstractC9529c instanceof C9861s0) {
            c9861s0 = (C9861s0) abstractC9529c;
            int i11 = c9861s0.f40439M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9861s0.f40439M = i11 - Integer.MIN_VALUE;
            } else {
                c9861s0 = new C9861s0(abstractC9529c);
            }
        } else {
            c9861s0 = new C9861s0(abstractC9529c);
        }
        Object obj = c9861s0.f40438L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9861s0.f40439M;
        Continuation continuation = null;
        int i13 = 1;
        if (i12 != 0) {
            if (i12 == 1) {
                j11 = c9861s0.f40437H;
                str = c9861s0.f40442s;
                interfaceC6057g = (InterfaceC6057g) c9861s0.f40441f;
                c9847l1 = c9861s0.f40440e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c9861s0.f40441f;
                c9847l2 = c9861s0.f40440e;
                AbstractC11267qe.m20542b(obj);
            }
            c9847l2.f40382f.m18985u0();
            return str;
        }
        AbstractC11267qe.m20542b(obj);
        String strM19072c = c9847l0.m19072c();
        c9847l0.m19073d(strM19072c);
        C9824c0 c9824c0 = new C9824c0(c7154f, strM19072c, continuation, i13);
        c9861s0.f40440e = c9847l0;
        c9861s0.f40441f = interfaceC6057g;
        c9861s0.f40442s = strM19072c;
        c9861s0.f40437H = j11;
        c9861s0.f40439M = 1;
        if (AbstractC11098hf.m20403a(interfaceC6057g, c9824c0, c9861s0) != enumC9174a) {
            c9847l1 = c9847l0;
            str = strM19072c;
        }
        return enumC9174a;
        C9844k c9844k = C9844k.f40375a;
        String strM19074e = c9847l1.m19074e();
        c9861s0.f40440e = c9847l1;
        c9861s0.f40441f = str;
        c9861s0.f40442s = null;
        c9861s0.f40439M = 2;
        if (C9844k.m19064h(interfaceC6057g, strM19074e, j11, c9861s0) != enumC9174a) {
            c9847l2 = c9847l1;
            c9847l2.f40382f.m18985u0();
            return str;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public static final Object m19085d(C9847l0 c9847l0, String str, C9481a c9481a, long j11, AbstractC9529c abstractC9529c) {
        C9849m0 c9849m0;
        String str2;
        C9481a c9481a2;
        long j12;
        C9847l0 c9847l1;
        C7151c c7151c;
        if (abstractC9529c instanceof C9849m0) {
            c9849m0 = (C9849m0) abstractC9529c;
            int i11 = c9849m0.f40389Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9849m0.f40389Q = i11 - Integer.MIN_VALUE;
            } else {
                c9849m0 = new C9849m0(abstractC9529c);
            }
        } else {
            c9849m0 = new C9849m0(abstractC9529c);
        }
        Object obj = c9849m0.f40388M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9849m0.f40389Q;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7151c c7151c2 = c9847l0.f40381e;
            if (c7151c2 == null) {
                throw new IllegalStateException("dataStore is null; pass initialDataStore to TiledLogClient or assign dataStore before this call");
            }
            c9849m0.f40390e = c9847l0;
            c9849m0.f40391f = str;
            c9849m0.f40392s = c9481a;
            c9849m0.f40386H = c7151c2;
            c9849m0.f40387L = j11;
            c9849m0.f40389Q = 1;
            Object objM19103v = m19103v(c9847l0, c7151c2, c9849m0);
            if (objM19103v != enumC9174a) {
                str2 = str;
                c9481a2 = c9481a;
                j12 = j11;
                c9847l1 = c9847l0;
                c7151c = c7151c2;
                obj = objM19103v;
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        long j13 = c9849m0.f40387L;
        C7151c c7151c3 = c9849m0.f40386H;
        C9481a c9481a3 = c9849m0.f40392s;
        String str3 = c9849m0.f40391f;
        C9847l0 c9847l2 = c9849m0.f40390e;
        AbstractC11267qe.m20542b(obj);
        c9481a2 = c9481a3;
        j12 = j13;
        str2 = str3;
        c9847l1 = c9847l2;
        c7151c = c7151c3;
        String str4 = (String) obj;
        if (str4 == null || !c9847l1.f40382f.m18986v0(str2, str4)) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            C5728p c5728p = new C5728p(c9847l1, c7151c, str2, j12, c9481a2, (Continuation) null);
            c9849m0.f40390e = null;
            c9849m0.f40391f = null;
            c9849m0.f40392s = null;
            c9849m0.f40386H = null;
            c9849m0.f40389Q = 2;
            if (AbstractC0878d0.m2355M(executorC6236e, c5728p, c9849m0) == enumC9174a) {
                return enumC9174a;
            }
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[PHI: r0 r1 r3 r5 r6 r7 r8 r17
      0x0060: PHI (r0v15 j4.g) = (r0v33 j4.g), (r0v34 j4.g) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r1v16 java.lang.Object) = (r1v14 java.lang.Object), (r1v1 java.lang.Object) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r3v10 long) = (r3v8 long), (r3v16 long) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v7 tq.q) = (r5v5 tq.q), (r5v12 tq.q) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r6v9 sq.a) = (r6v7 sq.a), (r6v12 sq.a) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r7v6 java.lang.String) = (r7v4 java.lang.String), (r7v13 java.lang.String) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r8v12 tq.l0) = (r8v10 tq.l0), (r8v15 tq.l0) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r17v2 kotlin.Unit) = (r17v1 kotlin.Unit), (r17v3 kotlin.Unit) binds: [B:58:0x0187, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f A[PHI: r0 r1 r3 r5 r6 r7 r8
      0x011f: PHI (r0v8 j4.g) = (r0v35 j4.g), (r0v36 j4.g) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v1 java.lang.Object) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r3v8 long) = (r3v6 long), (r3v9 long) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r5v5 tq.q) = (r5v3 tq.q), (r5v6 tq.q) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r6v7 sq.a) = (r6v5 sq.a), (r6v8 sq.a) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r7v4 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r8v10 tq.l0) = (r8v8 tq.l0), (r8v11 tq.l0) binds: [B:42:0x011b, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x018f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0208  */
    /* JADX WARN: Code duplicated, block: B:75:0x0215  */
    /* JADX WARN: Code duplicated, block: B:78:0x0231  */
    /* JADX WARN: Code duplicated, block: B:81:0x0258  */
    /* JADX WARN: Code duplicated, block: B:85:0x025e  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013e, code lost:
    
        if (m19085d(r8, r7, r6, r3, r10) == r2) goto L83;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19086e(C9847l0 c9847l0, String str, C9481a c9481a, long j11, EnumC9856q enumC9856q, AbstractC9529c abstractC9529c) throws C8969a, C9839h0 {
        C9859r0 c9859r0;
        String str2;
        C9481a c9481a2;
        EnumC9856q enumC9856q2;
        long j12;
        Object objM19103v;
        InterfaceC6057g interfaceC6057g;
        String str3;
        C9847l0 c9847l1;
        InterfaceC6057g interfaceC6057g2;
        String str4;
        C9481a c9481a3;
        long j13;
        InterfaceC6057g interfaceC6057g3;
        String str5;
        C9850n c9850nM19091j;
        String str6;
        C9850n c9850nM19091j2;
        String str7;
        Unit unit;
        InterfaceC6057g interfaceC6057g4;
        long j14;
        InterfaceC6057g interfaceC6057g5;
        EnumC9856q enumC9856q3;
        C9481a c9481a4;
        C4288c c4288c;
        EnumC4287b enumC4287bM11758c;
        C9847l0 c9847l2;
        String str8;
        Object objM19055b;
        String str9;
        C9481a c9481a5;
        C9847l0 c9847l3;
        long j15;
        Object objM19081a;
        C9847l0 c9847l4 = c9847l0;
        if (abstractC9529c instanceof C9859r0) {
            c9859r0 = (C9859r0) abstractC9529c;
            int i11 = c9859r0.f40430X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9859r0.f40430X = i11 - Integer.MIN_VALUE;
            } else {
                c9859r0 = new C9859r0(abstractC9529c);
            }
        } else {
            c9859r0 = new C9859r0(abstractC9529c);
        }
        C9859r0 c9859r1 = c9859r0;
        Object objM11846m = c9859r1.f40429Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9859r1.f40430X;
        Unit unit2 = Unit.f28134a;
        switch (i12) {
            case 0:
                AbstractC11267qe.m20542b(objM11846m);
                C7151c c7151c = c9847l4.f40381e;
                if (c7151c == null) {
                    throw new IllegalStateException("dataStore is null; pass initialDataStore to TiledLogClient or assign dataStore before this call");
                }
                c9859r1.f40431e = c9847l4;
                str2 = str;
                c9859r1.f40432f = str2;
                c9481a2 = c9481a;
                c9859r1.f40433s = c9481a2;
                enumC9856q2 = enumC9856q;
                c9859r1.f40426H = enumC9856q2;
                c9859r1.f40427L = c7151c;
                j12 = j11;
                c9859r1.f40428M = j12;
                c9859r1.f40430X = 1;
                objM19103v = m19103v(c9847l4, c7151c, c9859r1);
                interfaceC6057g = c7151c;
                if (objM19103v != enumC9174a) {
                    str3 = (String) objM19103v;
                    if (str3 != null || !c9847l4.f40382f.m18986v0(str2, str3)) {
                        c9859r1.f40431e = c9847l4;
                        c9859r1.f40432f = str2;
                        c9859r1.f40433s = c9481a2;
                        c9859r1.f40426H = enumC9856q2;
                        c9859r1.f40427L = interfaceC6057g;
                        c9859r1.f40428M = j12;
                        c9859r1.f40430X = 2;
                        if (m19100s(c9847l4, interfaceC6057g, str2, c9859r1) != enumC9174a) {
                            c9847l1 = c9847l4;
                            interfaceC6057g2 = interfaceC6057g;
                            long j16 = j12;
                            str4 = str2;
                            c9481a3 = c9481a2;
                            j13 = j16;
                            C9857q0 c9857q0 = new C9857q0(interfaceC6057g2.getData(), c9847l1, 0);
                            c9859r1.f40431e = c9847l1;
                            c9859r1.f40432f = str4;
                            c9859r1.f40433s = c9481a3;
                            c9859r1.f40426H = enumC9856q2;
                            c9859r1.f40427L = interfaceC6057g2;
                            c9859r1.f40428M = j13;
                            c9859r1.f40430X = 3;
                            objM11846m = AbstractC4374e1.m11846m(c9857q0, c9859r1);
                            interfaceC6057g3 = interfaceC6057g2;
                            if (objM11846m != enumC9174a) {
                                str5 = (String) objM11846m;
                                if (str5 != null) {
                                    c9859r1.f40431e = null;
                                    c9859r1.f40432f = null;
                                    c9859r1.f40433s = null;
                                    c9859r1.f40426H = null;
                                    c9859r1.f40427L = null;
                                    c9859r1.f40430X = 4;
                                    break;
                                } else {
                                    c9850nM19091j = m19091j(str5);
                                    str6 = c9850nM19091j.f40393a;
                                    c9850nM19091j2 = m19091j(str4);
                                    str7 = c9850nM19091j2.f40393a;
                                    if (str6.equals(str7)) {
                                        throw new C8969a(AbstractC0073a.m162n("binding origin mismatch: trusted=", str6, " inclusion=", str7));
                                    }
                                    unit = unit2;
                                    if (c9850nM19091j.f40394b != c9850nM19091j2.f40394b && Arrays.equals(c9850nM19091j.f40395c, c9850nM19091j2.f40395c)) {
                                        C9833f0 c9833f0 = C9833f0.f40334a;
                                        c9847l1.f40382f.m18988x0(str4, C9833f0.m19052d(str5));
                                        return unit;
                                    }
                                    c9859r1.f40431e = c9847l1;
                                    c9859r1.f40432f = str4;
                                    c9859r1.f40433s = c9481a3;
                                    c9859r1.f40426H = enumC9856q2;
                                    c9859r1.f40427L = interfaceC6057g3;
                                    c9859r1.f40428M = j13;
                                    c9859r1.f40430X = 5;
                                    objM11846m = AbstractC9837g1.m19058c(j13, c9859r1);
                                    interfaceC6057g4 = interfaceC6057g3;
                                    if (objM11846m != enumC9174a) {
                                        j14 = j13;
                                        interfaceC6057g5 = interfaceC6057g4;
                                        enumC9856q3 = enumC9856q2;
                                        c9481a4 = c9481a3;
                                        c4288c = (C4288c) objM11846m;
                                        if (c4288c != null) {
                                            enumC4287bM11758c = c4288c.m11758c();
                                        } else {
                                            enumC4287bM11758c = null;
                                        }
                                        if (enumC4287bM11758c != EnumC4287b.HEALTHY) {
                                            c9859r1.f40431e = null;
                                            c9859r1.f40432f = null;
                                            c9859r1.f40433s = null;
                                            c9859r1.f40426H = null;
                                            c9859r1.f40427L = null;
                                            c9859r1.f40430X = 6;
                                            if (m19085d(c9847l1, str4, c9481a4, j14, c9859r1) != enumC9174a) {
                                                return unit;
                                            }
                                        } else {
                                            c9847l2 = c9847l1;
                                            C9833f0 c9833f1 = C9833f0.f40334a;
                                            str8 = str4;
                                            PendingCheckpointBinding pendingCheckpointBinding = new PendingCheckpointBinding(C9833f0.m19052d(str4), str8, j14, AbstractC7325h0.m15659g(enumC9856q3.name()));
                                            TimeUnit timeUnit = TimeUnit.MINUTES;
                                            C12069i c12069i = AbstractC12075o.f45965a;
                                            long millis = timeUnit.toMillis(60L);
                                            c9859r1.f40431e = c9847l2;
                                            c9859r1.f40432f = str8;
                                            c9859r1.f40433s = c9481a4;
                                            c9859r1.f40426H = null;
                                            c9859r1.f40427L = null;
                                            c9859r1.f40428M = j14;
                                            c9859r1.f40430X = 7;
                                            objM19055b = c9833f1.m19055b(interfaceC6057g5, c9847l2.m19074e(), pendingCheckpointBinding, 8, j14 - millis, c9859r1);
                                            if (objM19055b != enumC9174a) {
                                                str9 = str8;
                                                c9481a5 = c9481a4;
                                                objM11846m = objM19055b;
                                                c9847l3 = c9847l2;
                                                j15 = j14;
                                                if (((Boolean) objM11846m).booleanValue()) {
                                                    c9859r1.f40431e = null;
                                                    c9859r1.f40432f = null;
                                                    c9859r1.f40433s = null;
                                                    c9859r1.f40430X = 9;
                                                    objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                                                    if (objM19081a != enumC9174a) {
                                                        objM19081a = unit;
                                                    }
                                                    if (objM19081a == enumC9174a) {
                                                        return unit;
                                                    }
                                                } else {
                                                    c9859r1.f40431e = null;
                                                    c9859r1.f40432f = null;
                                                    c9859r1.f40433s = null;
                                                    c9859r1.f40430X = 8;
                                                    if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                                                        return unit;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return unit2;
                }
                return enumC9174a;
            case 1:
                long j17 = c9859r1.f40428M;
                InterfaceC6057g interfaceC6057g6 = c9859r1.f40427L;
                enumC9856q2 = c9859r1.f40426H;
                C9481a c9481a6 = c9859r1.f40433s;
                String str10 = c9859r1.f40432f;
                C9847l0 c9847l5 = c9859r1.f40431e;
                AbstractC11267qe.m20542b(objM11846m);
                interfaceC6057g = interfaceC6057g6;
                c9847l4 = c9847l5;
                objM19103v = objM11846m;
                c9481a2 = c9481a6;
                str2 = str10;
                j12 = j17;
                str3 = (String) objM19103v;
                if (str3 != null) {
                    break;
                }
                c9859r1.f40431e = c9847l4;
                c9859r1.f40432f = str2;
                c9859r1.f40433s = c9481a2;
                c9859r1.f40426H = enumC9856q2;
                c9859r1.f40427L = interfaceC6057g;
                c9859r1.f40428M = j12;
                c9859r1.f40430X = 2;
                if (m19100s(c9847l4, interfaceC6057g, str2, c9859r1) != enumC9174a) {
                    c9847l1 = c9847l4;
                    interfaceC6057g2 = interfaceC6057g;
                    long j18 = j12;
                    str4 = str2;
                    c9481a3 = c9481a2;
                    j13 = j18;
                    C9857q0 c9857q1 = new C9857q0(interfaceC6057g2.getData(), c9847l1, 0);
                    c9859r1.f40431e = c9847l1;
                    c9859r1.f40432f = str4;
                    c9859r1.f40433s = c9481a3;
                    c9859r1.f40426H = enumC9856q2;
                    c9859r1.f40427L = interfaceC6057g2;
                    c9859r1.f40428M = j13;
                    c9859r1.f40430X = 3;
                    objM11846m = AbstractC4374e1.m11846m(c9857q1, c9859r1);
                    interfaceC6057g3 = interfaceC6057g2;
                    if (objM11846m != enumC9174a) {
                        str5 = (String) objM11846m;
                        if (str5 != null) {
                            c9859r1.f40431e = null;
                            c9859r1.f40432f = null;
                            c9859r1.f40433s = null;
                            c9859r1.f40426H = null;
                            c9859r1.f40427L = null;
                            c9859r1.f40430X = 4;
                        } else {
                            c9850nM19091j = m19091j(str5);
                            str6 = c9850nM19091j.f40393a;
                            c9850nM19091j2 = m19091j(str4);
                            str7 = c9850nM19091j2.f40393a;
                            if (str6.equals(str7)) {
                                throw new C8969a(AbstractC0073a.m162n("binding origin mismatch: trusted=", str6, " inclusion=", str7));
                            }
                            unit = unit2;
                            if (c9850nM19091j.f40394b != c9850nM19091j2.f40394b) {
                            }
                            c9859r1.f40431e = c9847l1;
                            c9859r1.f40432f = str4;
                            c9859r1.f40433s = c9481a3;
                            c9859r1.f40426H = enumC9856q2;
                            c9859r1.f40427L = interfaceC6057g3;
                            c9859r1.f40428M = j13;
                            c9859r1.f40430X = 5;
                            objM11846m = AbstractC9837g1.m19058c(j13, c9859r1);
                            interfaceC6057g4 = interfaceC6057g3;
                            if (objM11846m != enumC9174a) {
                                j14 = j13;
                                interfaceC6057g5 = interfaceC6057g4;
                                enumC9856q3 = enumC9856q2;
                                c9481a4 = c9481a3;
                                c4288c = (C4288c) objM11846m;
                                if (c4288c != null) {
                                    enumC4287bM11758c = c4288c.m11758c();
                                } else {
                                    enumC4287bM11758c = null;
                                }
                                if (enumC4287bM11758c != EnumC4287b.HEALTHY) {
                                    c9859r1.f40431e = null;
                                    c9859r1.f40432f = null;
                                    c9859r1.f40433s = null;
                                    c9859r1.f40426H = null;
                                    c9859r1.f40427L = null;
                                    c9859r1.f40430X = 6;
                                    if (m19085d(c9847l1, str4, c9481a4, j14, c9859r1) != enumC9174a) {
                                        return unit;
                                    }
                                } else {
                                    c9847l2 = c9847l1;
                                    C9833f0 c9833f2 = C9833f0.f40334a;
                                    str8 = str4;
                                    PendingCheckpointBinding pendingCheckpointBinding2 = new PendingCheckpointBinding(C9833f0.m19052d(str4), str8, j14, AbstractC7325h0.m15659g(enumC9856q3.name()));
                                    TimeUnit timeUnit2 = TimeUnit.MINUTES;
                                    C12069i c12069i2 = AbstractC12075o.f45965a;
                                    long millis2 = timeUnit2.toMillis(60L);
                                    c9859r1.f40431e = c9847l2;
                                    c9859r1.f40432f = str8;
                                    c9859r1.f40433s = c9481a4;
                                    c9859r1.f40426H = null;
                                    c9859r1.f40427L = null;
                                    c9859r1.f40428M = j14;
                                    c9859r1.f40430X = 7;
                                    objM19055b = c9833f2.m19055b(interfaceC6057g5, c9847l2.m19074e(), pendingCheckpointBinding2, 8, j14 - millis2, c9859r1);
                                    if (objM19055b != enumC9174a) {
                                        str9 = str8;
                                        c9481a5 = c9481a4;
                                        objM11846m = objM19055b;
                                        c9847l3 = c9847l2;
                                        j15 = j14;
                                        if (((Boolean) objM11846m).booleanValue()) {
                                            c9859r1.f40431e = null;
                                            c9859r1.f40432f = null;
                                            c9859r1.f40433s = null;
                                            c9859r1.f40430X = 8;
                                            if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                                                return unit;
                                            }
                                        } else {
                                            c9859r1.f40431e = null;
                                            c9859r1.f40432f = null;
                                            c9859r1.f40433s = null;
                                            c9859r1.f40430X = 9;
                                            objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                                            if (objM19081a != enumC9174a) {
                                                objM19081a = unit;
                                            }
                                            if (objM19081a == enumC9174a) {
                                                return unit;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return enumC9174a;
            case 2:
                j13 = c9859r1.f40428M;
                InterfaceC6057g interfaceC6057g7 = c9859r1.f40427L;
                enumC9856q2 = c9859r1.f40426H;
                c9481a3 = c9859r1.f40433s;
                str4 = c9859r1.f40432f;
                c9847l1 = c9859r1.f40431e;
                AbstractC11267qe.m20542b(objM11846m);
                interfaceC6057g2 = interfaceC6057g7;
                C9857q0 c9857q2 = new C9857q0(interfaceC6057g2.getData(), c9847l1, 0);
                c9859r1.f40431e = c9847l1;
                c9859r1.f40432f = str4;
                c9859r1.f40433s = c9481a3;
                c9859r1.f40426H = enumC9856q2;
                c9859r1.f40427L = interfaceC6057g2;
                c9859r1.f40428M = j13;
                c9859r1.f40430X = 3;
                objM11846m = AbstractC4374e1.m11846m(c9857q2, c9859r1);
                interfaceC6057g3 = interfaceC6057g2;
                if (objM11846m != enumC9174a) {
                    str5 = (String) objM11846m;
                    if (str5 != null) {
                        c9859r1.f40431e = null;
                        c9859r1.f40432f = null;
                        c9859r1.f40433s = null;
                        c9859r1.f40426H = null;
                        c9859r1.f40427L = null;
                        c9859r1.f40430X = 4;
                    } else {
                        c9850nM19091j = m19091j(str5);
                        str6 = c9850nM19091j.f40393a;
                        c9850nM19091j2 = m19091j(str4);
                        str7 = c9850nM19091j2.f40393a;
                        if (str6.equals(str7)) {
                            throw new C8969a(AbstractC0073a.m162n("binding origin mismatch: trusted=", str6, " inclusion=", str7));
                        }
                        unit = unit2;
                        if (c9850nM19091j.f40394b != c9850nM19091j2.f40394b) {
                        }
                        c9859r1.f40431e = c9847l1;
                        c9859r1.f40432f = str4;
                        c9859r1.f40433s = c9481a3;
                        c9859r1.f40426H = enumC9856q2;
                        c9859r1.f40427L = interfaceC6057g3;
                        c9859r1.f40428M = j13;
                        c9859r1.f40430X = 5;
                        objM11846m = AbstractC9837g1.m19058c(j13, c9859r1);
                        interfaceC6057g4 = interfaceC6057g3;
                        if (objM11846m != enumC9174a) {
                            j14 = j13;
                            interfaceC6057g5 = interfaceC6057g4;
                            enumC9856q3 = enumC9856q2;
                            c9481a4 = c9481a3;
                            c4288c = (C4288c) objM11846m;
                            if (c4288c != null) {
                                enumC4287bM11758c = c4288c.m11758c();
                            } else {
                                enumC4287bM11758c = null;
                            }
                            if (enumC4287bM11758c != EnumC4287b.HEALTHY) {
                                c9859r1.f40431e = null;
                                c9859r1.f40432f = null;
                                c9859r1.f40433s = null;
                                c9859r1.f40426H = null;
                                c9859r1.f40427L = null;
                                c9859r1.f40430X = 6;
                                if (m19085d(c9847l1, str4, c9481a4, j14, c9859r1) != enumC9174a) {
                                    return unit;
                                }
                            } else {
                                c9847l2 = c9847l1;
                                C9833f0 c9833f3 = C9833f0.f40334a;
                                str8 = str4;
                                PendingCheckpointBinding pendingCheckpointBinding3 = new PendingCheckpointBinding(C9833f0.m19052d(str4), str8, j14, AbstractC7325h0.m15659g(enumC9856q3.name()));
                                TimeUnit timeUnit3 = TimeUnit.MINUTES;
                                C12069i c12069i3 = AbstractC12075o.f45965a;
                                long millis3 = timeUnit3.toMillis(60L);
                                c9859r1.f40431e = c9847l2;
                                c9859r1.f40432f = str8;
                                c9859r1.f40433s = c9481a4;
                                c9859r1.f40426H = null;
                                c9859r1.f40427L = null;
                                c9859r1.f40428M = j14;
                                c9859r1.f40430X = 7;
                                objM19055b = c9833f3.m19055b(interfaceC6057g5, c9847l2.m19074e(), pendingCheckpointBinding3, 8, j14 - millis3, c9859r1);
                                if (objM19055b != enumC9174a) {
                                    str9 = str8;
                                    c9481a5 = c9481a4;
                                    objM11846m = objM19055b;
                                    c9847l3 = c9847l2;
                                    j15 = j14;
                                    if (((Boolean) objM11846m).booleanValue()) {
                                        c9859r1.f40431e = null;
                                        c9859r1.f40432f = null;
                                        c9859r1.f40433s = null;
                                        c9859r1.f40430X = 8;
                                        if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                                            return unit;
                                        }
                                    } else {
                                        c9859r1.f40431e = null;
                                        c9859r1.f40432f = null;
                                        c9859r1.f40433s = null;
                                        c9859r1.f40430X = 9;
                                        objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                                        if (objM19081a != enumC9174a) {
                                            objM19081a = unit;
                                        }
                                        if (objM19081a == enumC9174a) {
                                            return unit;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return enumC9174a;
            case 3:
                j13 = c9859r1.f40428M;
                InterfaceC6057g interfaceC6057g8 = c9859r1.f40427L;
                enumC9856q2 = c9859r1.f40426H;
                c9481a3 = c9859r1.f40433s;
                str4 = c9859r1.f40432f;
                c9847l1 = c9859r1.f40431e;
                AbstractC11267qe.m20542b(objM11846m);
                interfaceC6057g3 = interfaceC6057g8;
                str5 = (String) objM11846m;
                if (str5 != null) {
                    c9850nM19091j = m19091j(str5);
                    str6 = c9850nM19091j.f40393a;
                    c9850nM19091j2 = m19091j(str4);
                    str7 = c9850nM19091j2.f40393a;
                    if (str6.equals(str7)) {
                        throw new C8969a(AbstractC0073a.m162n("binding origin mismatch: trusted=", str6, " inclusion=", str7));
                    }
                    unit = unit2;
                    if (c9850nM19091j.f40394b != c9850nM19091j2.f40394b) {
                    }
                    c9859r1.f40431e = c9847l1;
                    c9859r1.f40432f = str4;
                    c9859r1.f40433s = c9481a3;
                    c9859r1.f40426H = enumC9856q2;
                    c9859r1.f40427L = interfaceC6057g3;
                    c9859r1.f40428M = j13;
                    c9859r1.f40430X = 5;
                    objM11846m = AbstractC9837g1.m19058c(j13, c9859r1);
                    interfaceC6057g4 = interfaceC6057g3;
                    if (objM11846m != enumC9174a) {
                        j14 = j13;
                        interfaceC6057g5 = interfaceC6057g4;
                        enumC9856q3 = enumC9856q2;
                        c9481a4 = c9481a3;
                        c4288c = (C4288c) objM11846m;
                        if (c4288c != null) {
                            enumC4287bM11758c = c4288c.m11758c();
                        } else {
                            enumC4287bM11758c = null;
                        }
                        if (enumC4287bM11758c != EnumC4287b.HEALTHY) {
                            c9859r1.f40431e = null;
                            c9859r1.f40432f = null;
                            c9859r1.f40433s = null;
                            c9859r1.f40426H = null;
                            c9859r1.f40427L = null;
                            c9859r1.f40430X = 6;
                            if (m19085d(c9847l1, str4, c9481a4, j14, c9859r1) != enumC9174a) {
                                return unit;
                            }
                        } else {
                            c9847l2 = c9847l1;
                            C9833f0 c9833f4 = C9833f0.f40334a;
                            str8 = str4;
                            PendingCheckpointBinding pendingCheckpointBinding4 = new PendingCheckpointBinding(C9833f0.m19052d(str4), str8, j14, AbstractC7325h0.m15659g(enumC9856q3.name()));
                            TimeUnit timeUnit4 = TimeUnit.MINUTES;
                            C12069i c12069i4 = AbstractC12075o.f45965a;
                            long millis4 = timeUnit4.toMillis(60L);
                            c9859r1.f40431e = c9847l2;
                            c9859r1.f40432f = str8;
                            c9859r1.f40433s = c9481a4;
                            c9859r1.f40426H = null;
                            c9859r1.f40427L = null;
                            c9859r1.f40428M = j14;
                            c9859r1.f40430X = 7;
                            objM19055b = c9833f4.m19055b(interfaceC6057g5, c9847l2.m19074e(), pendingCheckpointBinding4, 8, j14 - millis4, c9859r1);
                            if (objM19055b != enumC9174a) {
                                str9 = str8;
                                c9481a5 = c9481a4;
                                objM11846m = objM19055b;
                                c9847l3 = c9847l2;
                                j15 = j14;
                                if (((Boolean) objM11846m).booleanValue()) {
                                    c9859r1.f40431e = null;
                                    c9859r1.f40432f = null;
                                    c9859r1.f40433s = null;
                                    c9859r1.f40430X = 8;
                                    if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                                        return unit;
                                    }
                                } else {
                                    c9859r1.f40431e = null;
                                    c9859r1.f40432f = null;
                                    c9859r1.f40433s = null;
                                    c9859r1.f40430X = 9;
                                    objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                                    if (objM19081a != enumC9174a) {
                                        objM19081a = unit;
                                    }
                                    if (objM19081a == enumC9174a) {
                                        return unit;
                                    }
                                }
                            }
                        }
                    }
                    break;
                } else {
                    c9859r1.f40431e = null;
                    c9859r1.f40432f = null;
                    c9859r1.f40433s = null;
                    c9859r1.f40426H = null;
                    c9859r1.f40427L = null;
                    c9859r1.f40430X = 4;
                    break;
                }
                return enumC9174a;
            case 4:
                AbstractC11267qe.m20542b(objM11846m);
                return unit2;
            case 5:
                j13 = c9859r1.f40428M;
                InterfaceC6057g interfaceC6057g9 = c9859r1.f40427L;
                enumC9856q2 = c9859r1.f40426H;
                c9481a3 = c9859r1.f40433s;
                str4 = c9859r1.f40432f;
                c9847l1 = c9859r1.f40431e;
                AbstractC11267qe.m20542b(objM11846m);
                unit = unit2;
                interfaceC6057g4 = interfaceC6057g9;
                j14 = j13;
                interfaceC6057g5 = interfaceC6057g4;
                enumC9856q3 = enumC9856q2;
                c9481a4 = c9481a3;
                c4288c = (C4288c) objM11846m;
                if (c4288c != null) {
                    enumC4287bM11758c = c4288c.m11758c();
                } else {
                    enumC4287bM11758c = null;
                }
                if (enumC4287bM11758c != EnumC4287b.HEALTHY) {
                    c9859r1.f40431e = null;
                    c9859r1.f40432f = null;
                    c9859r1.f40433s = null;
                    c9859r1.f40426H = null;
                    c9859r1.f40427L = null;
                    c9859r1.f40430X = 6;
                    if (m19085d(c9847l1, str4, c9481a4, j14, c9859r1) != enumC9174a) {
                        return unit;
                    }
                } else {
                    c9847l2 = c9847l1;
                    C9833f0 c9833f5 = C9833f0.f40334a;
                    str8 = str4;
                    PendingCheckpointBinding pendingCheckpointBinding5 = new PendingCheckpointBinding(C9833f0.m19052d(str4), str8, j14, AbstractC7325h0.m15659g(enumC9856q3.name()));
                    TimeUnit timeUnit5 = TimeUnit.MINUTES;
                    C12069i c12069i5 = AbstractC12075o.f45965a;
                    long millis5 = timeUnit5.toMillis(60L);
                    c9859r1.f40431e = c9847l2;
                    c9859r1.f40432f = str8;
                    c9859r1.f40433s = c9481a4;
                    c9859r1.f40426H = null;
                    c9859r1.f40427L = null;
                    c9859r1.f40428M = j14;
                    c9859r1.f40430X = 7;
                    objM19055b = c9833f5.m19055b(interfaceC6057g5, c9847l2.m19074e(), pendingCheckpointBinding5, 8, j14 - millis5, c9859r1);
                    if (objM19055b != enumC9174a) {
                        str9 = str8;
                        c9481a5 = c9481a4;
                        objM11846m = objM19055b;
                        c9847l3 = c9847l2;
                        j15 = j14;
                        if (((Boolean) objM11846m).booleanValue()) {
                            c9859r1.f40431e = null;
                            c9859r1.f40432f = null;
                            c9859r1.f40433s = null;
                            c9859r1.f40430X = 8;
                            if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                                return unit;
                            }
                        } else {
                            c9859r1.f40431e = null;
                            c9859r1.f40432f = null;
                            c9859r1.f40433s = null;
                            c9859r1.f40430X = 9;
                            objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                            if (objM19081a != enumC9174a) {
                                objM19081a = unit;
                            }
                            if (objM19081a == enumC9174a) {
                                return unit;
                            }
                        }
                    }
                }
                return enumC9174a;
            case 6:
                AbstractC11267qe.m20542b(objM11846m);
                return unit2;
            case 7:
                j15 = c9859r1.f40428M;
                c9481a5 = c9859r1.f40433s;
                str9 = c9859r1.f40432f;
                c9847l3 = c9859r1.f40431e;
                AbstractC11267qe.m20542b(objM11846m);
                unit = unit2;
                if (((Boolean) objM11846m).booleanValue()) {
                    c9859r1.f40431e = null;
                    c9859r1.f40432f = null;
                    c9859r1.f40433s = null;
                    c9859r1.f40430X = 8;
                    if (m19085d(c9847l3, str9, c9481a5, j15, c9859r1) == enumC9174a) {
                        return unit;
                    }
                } else {
                    c9859r1.f40431e = null;
                    c9859r1.f40432f = null;
                    c9859r1.f40433s = null;
                    c9859r1.f40430X = 9;
                    objM19081a = AbstractC9837g1.f40347a.m19081a(j15, false, new C6054f(1, null, 2), c9859r1);
                    if (objM19081a != enumC9174a) {
                        objM19081a = unit;
                    }
                    if (objM19081a == enumC9174a) {
                        return unit;
                    }
                }
                return enumC9174a;
            case 8:
                AbstractC11267qe.m20542b(objM11846m);
                return unit2;
            case 9:
                AbstractC11267qe.m20542b(objM11846m);
                return unit2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:221:0x0696  */
    /* JADX WARN: Code duplicated, block: B:224:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:230:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:376:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0317  */
    /* JADX WARN: Code duplicated, block: B:82:0x031a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0147: MOVE (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:35:0x013a */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0145: MOVE (r7 I:??[long, double]) = (r13 I:??[long, double]), block:B:35:0x013a */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0146: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:35:0x013a */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x013d: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:35:0x013a */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x014e: MOVE (r22 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:35:0x013a */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0141: MOVE (r22 I:??[long, double]) = (r8 I:??[long, double]), block:B:35:0x013a */
    /* JADX WARN: Type inference failed for: r0v141 */
    /* JADX WARN: Type inference failed for: r0v83, types: [tq.f0] */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v99, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v28, types: [long] */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v39, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v29, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v16 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v38, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v10, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r32v11 */
    /* JADX WARN: Type inference failed for: r32v12 */
    /* JADX WARN: Type inference failed for: r32v13 */
    /* JADX WARN: Type inference failed for: r32v14 */
    /* JADX WARN: Type inference failed for: r32v15 */
    /* JADX WARN: Type inference failed for: r32v16 */
    /* JADX WARN: Type inference failed for: r32v18, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r32v22 */
    /* JADX WARN: Type inference failed for: r32v23 */
    /* JADX WARN: Type inference failed for: r32v24 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v27 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r5v14, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46, types: [int] */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v27, types: [tq.l0] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20, types: [j4.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v31, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v25, types: [j4.g] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x06dc -> B:228:0x06e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:230:0x06ea -> B:229:0x06e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public static final java.lang.Object m19087f(p461tq.C9847l0 r32, p447sq.C9481a r33, long r34, long r36, su.AbstractC9529c r38) {
        /*
            Method dump skipped, instruction units count: 2050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p461tq.AbstractC9875z0.m19087f(tq.l0, sq.a, long, long, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: g */
    public static Object m19088g(C9847l0 c9847l0, AbstractC9529c abstractC9529c) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C7151c c7151c = c9847l0.f40381e;
        if (c7151c == null) {
            throw new IllegalStateException("dataStore is null; pass initialDataStore to TiledLogClient or assign dataStore before this call");
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C3625a(c9847l0, c7151c, jCurrentTimeMillis, null), abstractC9529c);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        Unit unit = Unit.f28134a;
        if (objM2355M != enumC9174a) {
            objM2355M = unit;
        }
        return objM2355M == enumC9174a ? objM2355M : unit;
    }

    /* JADX INFO: renamed from: h */
    public static BigInteger m19089h(int i11) {
        if (i11 < 0 || i11 >= 65) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "tileLevel ", " out of range").toString());
        }
        BigInteger bigIntegerPow = BigInteger.valueOf(256L).pow(i11);
        AbstractC6405j.m14277e(bigIntegerPow, "pow(...)");
        return bigIntegerPow;
    }

    /* JADX INFO: renamed from: i */
    public static final C7154f m19090i(String logPrefix) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        String strM21670Y = AbstractC12165o.m21670Y(logPrefix, '/');
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrDigest = messageDigest.digest(AbstractC8471a.m17564y(charset, "UTF_8", strM21670Y, charset, "getBytes(...)"));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b9 : bArrDigest) {
            sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1)));
        }
        return AbstractC11079gf.m20393b("tlog_verified_checkpoint_" + sb2.toString());
    }

    /* JADX INFO: renamed from: j */
    public static C9850n m19091j(String noteUtf8) throws C9839h0 {
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        String str = (String) AbstractC9841i0.m19059a(noteUtf8).f28131a;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM17564y = AbstractC8471a.m17564y(charset, "UTF_8", str, charset, "getBytes(...)");
        List listM21660O = AbstractC12165o.m21660O(AbstractC12165o.m21670Y(str, '\n'), new char[]{'\n'});
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21660O, 10));
        Iterator it = listM21660O.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21670Y((String) it.next(), '\r'));
        }
        if (arrayList.size() < 3) {
            throw new C9839h0(AbstractC8471a.m17545f(arrayList.size(), "checkpoint body needs at least 3 lines, got "));
        }
        String str2 = (String) arrayList.get(0);
        if (AbstractC12165o.m21648C(str2)) {
            throw new C9839h0("empty origin");
        }
        Long lM21696q = AbstractC12172v.m21696q((String) arrayList.get(1));
        if (lM21696q == null) {
            throw new C9839h0(AbstractC0073a.m158j(arrayList.get(1), "invalid tree size: "));
        }
        long jLongValue = lM21696q.longValue();
        if (jLongValue < 0) {
            throw new C9839h0("negative tree size");
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(AbstractC12165o.m21669X((String) arrayList.get(2)).toString());
            if (bArrDecode.length == 32) {
                return new C9850n(str2, jLongValue, bArrDecode, bArrM17564y);
            }
            throw new C9839h0(AbstractC8471a.m17545f(bArrDecode.length, "root hash must be 32 bytes, got "));
        } catch (IllegalArgumentException e2) {
            throw new C9839h0(AbstractC2834b.m8492i("invalid root hash base64: ", e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX INFO: renamed from: k */
    public static C9850n m19092k(String noteUtf8, C9852o verifier, Set set) throws C9843j0, C9839h0 {
        boolean z9;
        C9850n c9850n;
        Iterator it;
        boolean zM19076b;
        Long l11;
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        AbstractC6405j.m14278f(verifier, "verifier");
        C9850n c9850nM19091j = m19091j(noteUtf8);
        String str = c9850nM19091j.f40393a;
        if (!set.contains(str)) {
            throw new C9843j0(AbstractC2834b.m8494k("checkpoint origin mismatch: expected one of \"", AbstractC7332o.m15727O(set, null, null, null, null, 63), "\", got \"", str, "\""));
        }
        Set setM15659g = AbstractC7325h0.m15659g(str);
        Pair pairM19059a = AbstractC9841i0.m19059a(noteUtf8);
        String str2 = (String) pairM19059a.f28131a;
        List list = (List) pairM19059a.f28132b;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM17564y = AbstractC8471a.m17564y(charset, "UTF_8", str2, charset, "getBytes(...)");
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String input = (String) it2.next();
            C12163m c12163m = C9852o.f40400d;
            c12163m.getClass();
            AbstractC6405j.m14278f(input, "input");
            Matcher matcher = c12163m.f46120a.matcher(input);
            AbstractC6405j.m14277e(matcher, "matcher(...)");
            C12161k c12161k = !matcher.matches() ? null : new C12161k(matcher, input);
            if (c12161k == null) {
                throw new C9843j0("malformed signature line (expected U+2014)");
            }
            String str3 = (String) ((C7323g0) c12161k.m21635a()).get(1);
            try {
                byte[] bArrDecode = Base64.getDecoder().decode((String) ((C7323g0) c12161k.m21635a()).get(2));
                if (bArrDecode.length < 5) {
                    throw new C9843j0(AbstractC2834b.m8492i("signature payload too short for ", str3));
                }
                byte[] bArrM15697n = AbstractC7329l.m15697n(0, 4, bArrDecode);
                byte[] bArrM15697n2 = AbstractC7329l.m15697n(4, bArrDecode.length, bArrDecode);
                C9854p c9854p = (C9854p) verifier.f40403c.get(new Pair(str3, C9852o.m19075a(bArrM15697n)));
                if (c9854p != null) {
                    byte[] bArr = c9854p.f40410d;
                    Instant instant = c9854p.f40411e;
                    if (instant != null) {
                        c9850n = c9850nM19091j;
                        it = it2;
                        if (Instant.now().isBefore(instant.minusSeconds(60L))) {
                            AbstractC4012c.m11454f("C2spSignedNoteVerifier", "Skipping signature from " + str3 + ": key not yet valid (validFrom=" + instant + ")", null);
                        }
                        c9850nM19091j = c9850n;
                        it2 = it;
                    } else {
                        c9850n = c9850nM19091j;
                        it = it2;
                    }
                    int i11 = c9854p.f40409c;
                    if (i11 == 1) {
                        zM19076b = C9852o.m19076b(bArr, bArrM17564y, bArrM15697n2);
                    } else if (i11 == 2) {
                        try {
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr));
                            Signature signature = Signature.getInstance("SHA256withECDSA");
                            signature.initVerify(publicKeyGeneratePublic);
                            signature.update(bArrM17564y);
                            zM19076b = signature.verify(bArrM15697n2);
                        } catch (Exception unused) {
                            zM19076b = false;
                        }
                    } else if (i11 == 4 && bArrM15697n2.length == 72) {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrM15697n2);
                        long j11 = byteBufferWrap.getLong();
                        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                        Long l12 = verifier.f40401a;
                        if ((l12 == null || j11 <= l12.longValue() + jCurrentTimeMillis) && ((l11 = verifier.f40402b) == null || j11 >= jCurrentTimeMillis - l11.longValue())) {
                            byte[] bArr2 = new byte[64];
                            byteBufferWrap.get(bArr2);
                            String str4 = "cosignature/v1\ntime " + String.valueOf(j11) + '\n' + str2;
                            Charset charset2 = StandardCharsets.UTF_8;
                            zM19076b = C9852o.m19076b(bArr, AbstractC8471a.m17564y(charset2, "UTF_8", str4, charset2, "getBytes(...)"), bArr2);
                        } else {
                            zM19076b = false;
                        }
                    } else {
                        zM19076b = false;
                    }
                    if (!zM19076b) {
                        throw new C9843j0(AbstractC2834b.m8492i("signature verification failed for trusted key ", str3));
                    }
                    hashSet.add(str3);
                    c9850nM19091j = c9850n;
                    it2 = it;
                }
            } catch (IllegalArgumentException unused2) {
                throw new C9843j0(AbstractC2834b.m8492i("invalid base64 on signature line for ", str3));
            }
        }
        C9850n c9850n2 = c9850nM19091j;
        if (hashSet.isEmpty()) {
            z9 = true;
        } else {
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                if (setM15659g.contains((String) it3.next())) {
                    z9 = false;
                }
            }
            z9 = true;
        }
        if (z9) {
            throw new C9843j0(AbstractC2834b.m8492i("missing valid signature from any of the required names: ", AbstractC7332o.m15727O(setM15659g, null, null, null, null, 63)));
        }
        return c9850n2;
    }

    /* JADX INFO: renamed from: l */
    public static void m19093l(String str) {
        Object objM20541a;
        f40500d = str;
        File file = f40501e;
        if (file == null) {
            return;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            AbstractC12102j.m21537g(file, str);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC6317a.m14177u("Failed to persist checkpoint integrity loss marker: ", thM14262a.getMessage(), "CheckpointStoreIntegrity", null);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m19094m(String oldNoteUtf8, String newNoteUtf8, C9852o signedNoteVerifier, String logPrefix, C0656l c0656l, C9481a hasher, LinkedHashSet linkedHashSet) throws C9843j0, C8969a, NoSuchAlgorithmException, C9839h0 {
        long j11;
        int i11;
        C8970b c8970b;
        byte[] bArrM18620a;
        int i12;
        byte[] bArrCopyOf;
        AbstractC6405j.m14278f(oldNoteUtf8, "oldNoteUtf8");
        AbstractC6405j.m14278f(newNoteUtf8, "newNoteUtf8");
        AbstractC6405j.m14278f(signedNoteVerifier, "signedNoteVerifier");
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        AbstractC6405j.m14278f(hasher, "hasher");
        C9850n c9850nM19092k = m19092k(oldNoteUtf8, signedNoteVerifier, linkedHashSet);
        C9850n c9850nM19092k2 = m19092k(newNoteUtf8, signedNoteVerifier, linkedHashSet);
        byte[] bArr = c9850nM19092k.f40395c;
        byte[] bArr2 = c9850nM19092k2.f40395c;
        String str = c9850nM19092k.f40393a;
        String str2 = c9850nM19092k2.f40393a;
        if (!str.equals(str2)) {
            throw new IllegalArgumentException(AbstractC0073a.m162n("origin mismatch: ", str, " vs ", str2).toString());
        }
        long j12 = c9850nM19092k.f40394b;
        long j13 = c9850nM19092k2.f40394b;
        if (j13 < j12) {
            StringBuilder sbM169u = AbstractC0073a.m169u(j13, "new tree size ", " < old ");
            sbM169u.append(j12);
            throw new C8969a(sbM169u.toString());
        }
        if (j12 == 0) {
            throw new C8969a("consistency from empty tree is not supported; anchor at size >= 1");
        }
        if (j12 == j13) {
            if (!Arrays.equals(bArr, bArr2)) {
                throw new C8969a("same size but different roots");
            }
            return;
        }
        if (j12 > j13) {
            StringBuilder sbM169u2 = AbstractC0073a.m169u(j12, "tree size ", " > ");
            sbM169u2.append(j13);
            throw new IllegalArgumentException(sbM169u2.toString().toString());
        }
        if (j12 == j13 || j12 == 0) {
            j11 = j12;
            i11 = 0;
            c8970b = new C8970b(new ArrayList(), 0, 0, new C8605a(0, 0L));
        } else {
            int iNumberOfTrailingZeros = j12 == 0 ? 64 : Long.numberOfTrailingZeros(j12);
            long j14 = (j12 - 1) >>> iNumberOfTrailingZeros;
            int iM21228a = AbstractC11876s6.m21228a(j14 ^ (j13 >>> iNumberOfTrailingZeros));
            int i13 = iM21228a - 1;
            int i14 = iNumberOfTrailingZeros + i13;
            long j15 = j14 >>> i13;
            if (i14 < 0 || i14 >= 64) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j15 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long j16 = j15 << i14;
            long j17 = j16 + (1 << i14);
            Pair pairM21260a = AbstractC11888t6.m21260a(0L, j16);
            int iBitCount = Long.bitCount(((Number) pairM21260a.f28132b).longValue()) + Long.bitCount(((Number) pairM21260a.f28131a).longValue());
            Pair pairM21260a2 = AbstractC11888t6.m21260a(j17, j13);
            int iBitCount2 = Long.bitCount(((Number) pairM21260a2.f28132b).longValue()) + Long.bitCount(((Number) pairM21260a2.f28131a).longValue());
            ArrayList arrayList = new ArrayList(iM21228a + iBitCount2 + iBitCount);
            C8605a c8605a = new C8605a(iNumberOfTrailingZeros, j14);
            arrayList.add(c8605a);
            while (true) {
                int i15 = c8605a.f36288a;
                if (i15 >= i14) {
                    break;
                }
                long j18 = j12;
                long j19 = c8605a.f36289b;
                arrayList.add(new C8605a(i15, j19 ^ 1));
                c8605a = new C8605a(i15 + 1, j19 >>> 1);
                j14 = j14;
                j12 = j18;
            }
            long j21 = j14;
            j11 = j12;
            int size = arrayList.size();
            AbstractC11888t6.m21261b(j17, j13, arrayList);
            AbstractC11888t6.m21262c(arrayList, arrayList.size() - iBitCount2, arrayList.size());
            int size2 = arrayList.size();
            AbstractC11888t6.m21261b(0L, j16, arrayList);
            AbstractC11888t6.m21262c(arrayList, arrayList.size() - iBitCount, arrayList.size());
            if (size >= size2) {
                size = 0;
                size2 = 0;
            }
            C8605a c8605a2 = new C8605a(i14, j15 ^ 1);
            C8970b c8970b2 = new C8970b(arrayList, size, size2, c8605a2);
            if (j21 == 0 && !arrayList.isEmpty()) {
                arrayList.remove(0);
                if (size < size2) {
                    size--;
                    size2--;
                }
                c8970b2 = new C8970b(arrayList, size, size2, c8605a2);
            }
            c8970b = c8970b2;
            i11 = 0;
        }
        ArrayList arrayList2 = c8970b.f37288a;
        if (arrayList2.isEmpty()) {
            StringBuilder sbM169u3 = AbstractC0073a.m169u(j11, "internal: empty proof plan for ", " -> ");
            sbM169u3.append(j13);
            throw new C8969a(sbM169u3.toString());
        }
        int i16 = i11;
        C4005b c4005b = new C4005b(logPrefix, j13, hasher, c0656l);
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(c4005b.m11442d((C8605a) it.next()));
        }
        C0651j0 c0651j0 = new C0651j0(2, hasher, C9481a.class, "hashChildren", "hashChildren([B[B)[B", 0, 5);
        if (arrayList3.size() != arrayList2.size()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(arrayList3.size(), arrayList2.size(), "got ", " hashes but expected ").toString());
        }
        int size3 = arrayList3.size();
        int i17 = i16;
        int i18 = i17;
        while (i17 < size3) {
            byte[] bArr3 = (byte[]) arrayList3.get(i17);
            int i19 = c8970b.f37290c;
            if (i17 < i19 && c8970b.f37289b <= i17) {
                while (true) {
                    i17++;
                    if (i17 >= i19) {
                        break;
                    } else {
                        bArr3 = (byte[]) c0651j0.invoke(arrayList3.get(i17), bArr3);
                    }
                }
                i17 = i19 - 1;
            }
            arrayList3.set(i18, bArr3);
            i17++;
            i18++;
        }
        List proof = arrayList3.subList(i16, i18);
        AbstractC6405j.m14278f(proof, "proof");
        if (j13 < j12) {
            throw new C8969a(AbstractC0073a.m157i(j11, ")", AbstractC0073a.m169u(j13, "size2 (", ") < size1 (")));
        }
        if (j12 == j13) {
            if (!proof.isEmpty()) {
                throw new IllegalArgumentException("size1=size2, but proof is not empty");
            }
            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        } else {
            if (r15 == 0) {
                throw new C8969a("consistency proof from empty tree is meaningless");
            }
            if (proof.isEmpty()) {
                throw new C8969a("empty proof");
            }
            long j22 = j11 - 1;
            int iM21228a2 = AbstractC11876s6.m21228a((j13 - 1) ^ j22);
            int iBitCount3 = Long.bitCount(j22 >>> iM21228a2);
            int iNumberOfTrailingZeros2 = j12 == 0 ? 64 : Long.numberOfTrailingZeros(j11);
            int i21 = iM21228a2 - iNumberOfTrailingZeros2;
            byte[] bArr4 = (byte[]) proof.get(i16);
            if (j11 == (1 << iNumberOfTrailingZeros2)) {
                bArrM18620a = bArr;
                i12 = i16;
            } else {
                bArrM18620a = bArr4;
                i12 = 1;
            }
            int i22 = i12 + i21 + iBitCount3;
            if (proof.size() != i22) {
                throw new IllegalArgumentException(AbstractC6317a.m14163g(proof.size(), i22, "wrong proof size ", ", want ").toString());
            }
            List listSubList = proof.subList(i12, proof.size());
            long j23 = j22 >>> iNumberOfTrailingZeros2;
            byte[] bArrM18620a2 = bArrM18620a;
            for (int i23 = i16; i23 < i21; i23++) {
                byte[] bArr5 = (byte[]) listSubList.get(i23);
                if (((j23 >>> i23) & 1) == 1) {
                    bArrM18620a2 = hasher.m18620a(bArr5, bArrM18620a2);
                }
            }
            int size4 = listSubList.size();
            for (int i24 = i21; i24 < size4; i24++) {
                bArrM18620a2 = hasher.m18620a((byte[]) listSubList.get(i24), bArrM18620a2);
            }
            if (!Arrays.equals(bArrM18620a2, bArr)) {
                throw new C8971c(bArr, bArrM18620a2);
            }
            while (i16 < i21) {
                byte[] bArr6 = (byte[]) listSubList.get(i16);
                bArrM18620a = ((j23 >>> i16) & 1) == 0 ? hasher.m18620a(bArrM18620a, bArr6) : hasher.m18620a(bArr6, bArrM18620a);
                i16++;
            }
            int size5 = listSubList.size();
            while (i21 < size5) {
                bArrM18620a = hasher.m18620a((byte[]) listSubList.get(i21), bArrM18620a);
                i21++;
            }
            bArrCopyOf = bArrM18620a;
        }
        if (!Arrays.equals(bArrCopyOf, bArr2)) {
            throw new C8971c(bArr2, bArrCopyOf);
        }
    }

    /* JADX INFO: renamed from: n */
    public static byte[][] m19095n(int i11, byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        if (1 > i11 || i11 >= 256) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "use full tile parser for width ").toString());
        }
        int i12 = i11 * 32;
        if (data.length != i12) {
            int length = data.length;
            StringBuilder sbM8502s = AbstractC2834b.m8502s("partial tile width=", " expects ", " bytes, got ", i11, i12);
            sbM8502s.append(length);
            throw new IllegalArgumentException(sbM8502s.toString().toString());
        }
        byte[][] bArr = new byte[i11][];
        int i13 = 0;
        while (i13 < i11) {
            int i14 = i13 + 1;
            bArr[i13] = AbstractC7329l.m15697n(i13 * 32, i14 * 32, data);
            i13 = i14;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: o */
    public static byte[][] m19096o(byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        if (data.length != 8192) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(data.length, "full tile must be 8192 bytes, got ").toString());
        }
        byte[][] bArr = new byte[256][];
        int i11 = 0;
        while (i11 < 256) {
            int i12 = i11 + 1;
            bArr[i11] = AbstractC7329l.m15697n(i11 * 32, i12 * 32, data);
            i11 = i12;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Object m19097p(C9847l0 c9847l0, AbstractC9529c abstractC9529c) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C12069i c12069i = AbstractC12075o.f45965a;
        return m19087f(c9847l0, C9481a.f38938a, jCurrentTimeMillis, timeUnit.toMillis(60L), abstractC9529c);
    }

    /* JADX INFO: renamed from: q */
    public static void m19098q() {
        Object objM20541a;
        f40500d = null;
        File file = f40501e;
        if (file == null) {
            return;
        }
        try {
            if (file.exists() && !file.delete()) {
                throw new IllegalStateException("delete returned false");
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC6317a.m14177u("Failed to clear checkpoint integrity loss marker: ", thM14262a.getMessage(), "CheckpointStoreIntegrity", null);
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m19099r(int i11, long j11, long j12) {
        long jLongValue = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException("tile index must be non-negative");
        }
        if (j12 < 0) {
            throw new IllegalArgumentException("tree size must be non-negative");
        }
        if (j12 != 0) {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(j12);
            BigInteger bigIntegerAdd = bigIntegerValueOf.divide(m19089h(i11 + 1)).multiply(BigInteger.valueOf(256L)).add(bigIntegerValueOf.divide(m19089h(i11)).remainder(BigInteger.valueOf(256L)));
            if (bigIntegerAdd.bitLength() > 63) {
                throw new ArithmeticException("BigInteger out of long range");
            }
            jLongValue = bigIntegerAdd.longValue();
        }
        try {
            long jMultiplyExact = Math.multiplyExact(j11, 256L);
            if (jMultiplyExact >= jLongValue) {
                return 0;
            }
            long j13 = jLongValue - jMultiplyExact;
            if (j13 >= 256) {
                return 256;
            }
            return (int) j13;
        } catch (ArithmeticException unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public static final Object m19100s(C9847l0 c9847l0, InterfaceC6057g interfaceC6057g, String str, AbstractC9529c abstractC9529c) throws C0374l, C8969a {
        C9867v0 c9867v0;
        String str2;
        if (abstractC9529c instanceof C9867v0) {
            c9867v0 = (C9867v0) abstractC9529c;
            int i11 = c9867v0.f40472s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9867v0.f40472s = i11 - Integer.MIN_VALUE;
            } else {
                c9867v0 = new C9867v0(abstractC9529c);
            }
        } else {
            c9867v0 = new C9867v0(abstractC9529c);
        }
        Object objM19079a = c9867v0.f40471f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9867v0.f40472s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19079a);
            C9833f0 c9833f0 = C9833f0.f40334a;
            String strM19052d = C9833f0.m19052d(str);
            C9868w c9868w = C9868w.f40473a;
            String strM19074e = c9847l0.m19074e();
            c9867v0.f40470e = strM19052d;
            c9867v0.f40472s = 1;
            objM19079a = c9868w.m19079a(interfaceC6057g, strM19074e, c9867v0);
            if (objM19079a == enumC9174a) {
                return enumC9174a;
            }
            str2 = strM19052d;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c9867v0.f40470e;
            AbstractC11267qe.m20542b(objM19079a);
        }
        Set set = (Set) objM19079a;
        if (set == null) {
            throw new C0374l("disproved-checkpoint record is unreadable; cannot confirm checkpoint is not blocklisted");
        }
        if (set.contains(str2)) {
            throw new C8969a(AbstractC2834b.m8493j("checkpoint was previously disproved (digest=", str2, ")"));
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: t */
    public static final Object m19101t(C9847l0 c9847l0, InterfaceC6057g interfaceC6057g, AbstractC9529c abstractC9529c) {
        C9863t0 c9863t0;
        Object objM20541a;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C9863t0) {
            c9863t0 = (C9863t0) abstractC9529c;
            int i11 = c9863t0.f40447f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9863t0.f40447f = i11 - Integer.MIN_VALUE;
            } else {
                c9863t0 = new C9863t0(abstractC9529c);
            }
        } else {
            c9863t0 = new C9863t0(abstractC9529c);
        }
        Object obj = c9863t0.f40446e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9863t0.f40447f;
        Continuation continuation = null;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            AbstractC11267qe.m20542b(obj);
            String str = f40500d;
            if (str == null) {
                File file = f40501e;
                if (file == null) {
                    str = null;
                } else {
                    try {
                        if (file.isFile()) {
                            String strM21535e = AbstractC12102j.m21535e(file);
                            boolean zM21648C = AbstractC12165o.m21648C(strM21535e);
                            objM20541a = strM21535e;
                            if (zM21648C) {
                                objM20541a = "checkpoint trust state was lost";
                            }
                        } else {
                            objM20541a = null;
                        }
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    boolean z9 = objM20541a instanceof C6864m;
                    Object obj2 = objM20541a;
                    if (z9) {
                        obj2 = null;
                    }
                    str = (String) obj2;
                }
            }
            if (str == null) {
                C9844k c9844k = C9844k.f40375a;
                String strM19074e = c9847l0.m19074e();
                c9863t0.f40447f = 1;
                Object objM20403a = AbstractC11098hf.m20403a(interfaceC6057g, new C9817a(C9844k.m19062f(strM19074e), continuation, 0), c9863t0);
                if (objM20403a != enumC9174a) {
                    objM20403a = unit;
                }
                if (objM20403a == enumC9174a) {
                    return enumC9174a;
                }
            }
            return unit;
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Failed to clear expired pending-binding escalation: ", e2.getMessage(), "TiledLogDeferredBinding", null);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final String m19102u(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrDigest = messageDigest.digest(AbstractC8471a.m17564y(charset, "UTF_8", str, charset, "getBytes(...)"));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b9 : bArrDigest) {
            sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1)));
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public static final Object m19103v(C9847l0 c9847l0, C7151c c7151c, AbstractC9529c abstractC9529c) {
        C9871x0 c9871x0;
        if (abstractC9529c instanceof C9871x0) {
            c9871x0 = (C9871x0) abstractC9529c;
            int i11 = c9871x0.f40488f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9871x0.f40488f = i11 - Integer.MIN_VALUE;
            } else {
                c9871x0 = new C9871x0(abstractC9529c);
            }
        } else {
            c9871x0 = new C9871x0(abstractC9529c);
        }
        Object objM11846m = c9871x0.f40487e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9871x0.f40488f;
        int i13 = 1;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11846m);
            C9857q0 c9857q0 = new C9857q0(c7151c.f30435a.getData(), c9847l0, i13);
            c9871x0.f40488f = 1;
            objM11846m = AbstractC4374e1.m11846m(c9857q0, c9871x0);
            if (objM11846m == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM11846m);
        }
        String str = (String) objM11846m;
        if (str == null) {
            return null;
        }
        C9833f0 c9833f0 = C9833f0.f40334a;
        return C9833f0.m19052d(str);
    }
}
