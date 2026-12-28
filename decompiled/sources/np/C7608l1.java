package np;

import android.content.Context;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0550m0;
import ar.C0759c;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.C3298b;
import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.tuf.TufBootstrapResult;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.domain.model.tuf.TufConfigurationFetchResult;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufMetadataUpdateResult;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import com.sec.spac.core.domain.model.tuf.TufTargetVerificationResult;
import com.sec.spac.core.domain.model.tuf.TufUpdateResult;
import com.sec.spac.core.infra.storage.C3417n;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p115e8.C4208e;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p292lp.C6803g0;
import p292lp.C6817n0;
import p292lp.C6819o0;
import p305m7.C7224m;
import p376pp.C8250i;
import p428rp.InterfaceC8968c;
import p461tq.C9848m;
import p507vq.C10782k;
import p507vq.C10783l;
import p507vq.C10785n;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11881t;
import p559xq.AbstractC12074n;
import p559xq.C12077q;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12476k1;
import p578y9.AbstractC12548o1;
import p578y9.AbstractC12629sa;
import p578y9.AbstractC12719xa;
import p593yq.C12832l;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7608l1 implements InterfaceC8968c {

    /* JADX INFO: renamed from: a */
    public final C6819o0 f31861a;

    /* JADX INFO: renamed from: b */
    public final C4208e f31862b;

    /* JADX INFO: renamed from: c */
    public final C3298b f31863c;

    /* JADX INFO: renamed from: d */
    public final C12077q f31864d;

    /* JADX INFO: renamed from: e */
    public final Context f31865e;

    /* JADX INFO: renamed from: f */
    public final C9848m f31866f;

    /* JADX INFO: renamed from: g */
    public final C10782k f31867g;

    /* JADX INFO: renamed from: h */
    public final C10785n f31868h;

    /* JADX INFO: renamed from: i */
    public final C10783l f31869i;

    /* JADX INFO: renamed from: j */
    public volatile TufConfiguration f31870j;

    /* JADX INFO: renamed from: k */
    public volatile TufSignedMetadata f31871k;

    /* JADX INFO: renamed from: l */
    public final AtomicBoolean f31872l;

    /* JADX INFO: renamed from: m */
    public volatile C7618q0 f31873m;

    public C7608l1(C6819o0 tufPolicyDataSource, C4208e tufRemoteDataSource, C3298b tufLocalDataSource, C12077q userManager, Context context, C9848m c9848m) {
        C10782k c10782k = new C10782k();
        C10785n c10785n = new C10785n();
        C10783l c10783l = new C10783l();
        AbstractC6405j.m14278f(tufPolicyDataSource, "tufPolicyDataSource");
        AbstractC6405j.m14278f(tufRemoteDataSource, "tufRemoteDataSource");
        AbstractC6405j.m14278f(tufLocalDataSource, "tufLocalDataSource");
        AbstractC6405j.m14278f(userManager, "userManager");
        this.f31861a = tufPolicyDataSource;
        this.f31862b = tufRemoteDataSource;
        this.f31863c = tufLocalDataSource;
        this.f31864d = userManager;
        this.f31865e = context;
        this.f31866f = c9848m;
        this.f31867g = c10782k;
        this.f31868h = c10785n;
        this.f31869i = c10783l;
        this.f31872l = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: j */
    public static List m16116j(TufConfiguration tufConfiguration) {
        List<String> tufEndpoints = tufConfiguration.getTufEndpoints();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tufEndpoints, 10));
        for (String strConcat : tufEndpoints) {
            if (!AbstractC12172v.m21686g(strConcat, "/", false)) {
                strConcat = strConcat.concat("/");
            }
            arrayList.add(strConcat);
        }
        return arrayList.isEmpty() ? AbstractC7333p.m15779i(tufConfiguration.getTufRepositoryUrl()) : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x010a -> B:40:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m16117a(com.sec.spac.core.domain.model.Policies r15, su.AbstractC9529c r16) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: np.C7608l1.m16117a(com.sec.spac.core.domain.model.Policies, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m16118b(TufMetadataBundle tufMetadataBundle, RekorConfig rekorConfig, DsseConfig dsseConfig, AbstractC9529c abstractC9529c) {
        C7584d1 c7584d1;
        if (abstractC9529c instanceof C7584d1) {
            c7584d1 = (C7584d1) abstractC9529c;
            int i11 = c7584d1.f31740s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7584d1.f31740s = i11 - Integer.MIN_VALUE;
            } else {
                c7584d1 = new C7584d1(this, abstractC9529c);
            }
        } else {
            c7584d1 = new C7584d1(this, abstractC9529c);
        }
        Object obj = c7584d1.f31738e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7584d1.f31740s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                TufConfiguration configuration = this.f31870j;
                if (configuration == null) {
                    configuration = tufMetadataBundle.getConfiguration();
                }
                TufConfiguration tufConfigurationM10333a = TufConfiguration.m10333a(configuration, rekorConfig, dsseConfig);
                this.f31870j = tufConfigurationM10333a;
                C3298b c3298b = this.f31863c;
                c7584d1.f31740s = 1;
                if (c3298b.m10063o(tufConfigurationM10333a, c7584d1) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to persist Rekor/DSSE config: ", e2.getMessage(), "TufUpdateRepositoryImpl", null);
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m16119c(TufMetadataBundle tufMetadataBundle, List list, boolean z9, AbstractC9529c abstractC9529c) {
        C7628v0 c7628v0;
        C7608l1 c7608l1;
        String str;
        if (abstractC9529c instanceof C7628v0) {
            c7628v0 = (C7628v0) abstractC9529c;
            int i11 = c7628v0.f31980L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7628v0.f31980L = i11 - Integer.MIN_VALUE;
            } else {
                c7628v0 = new C7628v0(this, abstractC9529c);
            }
        } else {
            c7628v0 = new C7628v0(this, abstractC9529c);
        }
        Object objM20133b = c7628v0.f31983s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7628v0.f31980L;
        Continuation continuation = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM20133b);
            if (list == null) {
                list = m16116j(tufMetadataBundle.getConfiguration());
            }
            C0550m0 c0550m0 = new C0550m0(tufMetadataBundle, this, list, continuation, 16);
            C7630w0 c7630w0 = new C7630w0(tufMetadataBundle, z9, this, null);
            c7628v0.f31981e = this;
            c7628v0.f31982f = z9;
            c7628v0.f31980L = 1;
            objM20133b = this.f31868h.m20133b(tufMetadataBundle, c0550m0, c7630w0, c7628v0);
            if (objM20133b != enumC9174a) {
                c7608l1 = this;
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = c7628v0.f31981e;
            AbstractC11267qe.m20542b(objM20133b);
            return obj;
        }
        z9 = c7628v0.f31982f;
        c7608l1 = (C7608l1) c7628v0.f31981e;
        AbstractC11267qe.m20542b(objM20133b);
        TufTargetVerificationResult tufTargetVerificationResult = (TufTargetVerificationResult) objM20133b;
        if ((tufTargetVerificationResult instanceof TufTargetVerificationResult.Success) && !z9) {
            Map targets = ((TufTargetVerificationResult.Success) tufTargetVerificationResult).getBundle().getTargets().getTargets();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : targets.entrySet()) {
                String fileName = (String) entry.getKey();
                String str2 = (String) ((TufTargetInfo) entry.getValue()).getHashes().get("sha256");
                if (str2 == null) {
                    str = null;
                } else {
                    AbstractC6405j.m14278f(fileName, "fileName");
                    str = str2 + "." + fileName;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Set setM15711A0 = AbstractC7332o.m15711A0(arrayList);
            C3298b c3298b = c7608l1.f31863c;
            c7628v0.f31981e = objM20133b;
            c7628v0.f31980L = 2;
            if (c3298b.m10060i(setM15711A0, c7628v0) == enumC9174a) {
                return enumC9174a;
            }
        }
        return objM20133b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m16120d(TufMetadataBundle tufMetadataBundle, AbstractC9529c abstractC9529c) throws Exception {
        C7620r0 c7620r0;
        if (abstractC9529c instanceof C7620r0) {
            c7620r0 = (C7620r0) abstractC9529c;
            int i11 = c7620r0.f31941s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7620r0.f31941s = i11 - Integer.MIN_VALUE;
            } else {
                c7620r0 = new C7620r0(this, abstractC9529c);
            }
        } else {
            c7620r0 = new C7620r0(this, abstractC9529c);
        }
        Object obj = c7620r0.f31939e;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7620r0.f31941s;
        Unit unit = Unit.f28134a;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            AbstractC11267qe.m20542b(obj);
            if (!tufMetadataBundle.getTargetFiles().isEmpty()) {
                RekorConfig rekorConfigM22231a = AbstractC12719xa.m22231a(tufMetadataBundle.getTargetFiles());
                DsseConfig dsseConfigM22155a = AbstractC12629sa.m22155a(tufMetadataBundle.getTargetFiles());
                AbstractC11881t.m21259a(rekorConfigM22231a, dsseConfigM22155a, tufMetadataBundle.getConfiguration().getPolicies().getTlogEndpoints(), this.f31865e, this.f31866f);
                c7620r0.f31941s = 1;
                if (m16118b(tufMetadataBundle, rekorConfigM22231a, dsseConfigM22155a, c7620r0) == obj2) {
                    return obj2;
                }
            }
            return unit;
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Failed to apply transparency configuration: ", e2.getMessage(), "TufUpdateRepositoryImpl", null);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m16121e(RekorConfig rekorConfig, DsseConfig dsseConfig, AbstractC9529c abstractC9529c) {
        C7581c1 c7581c1;
        if (abstractC9529c instanceof C7581c1) {
            c7581c1 = (C7581c1) abstractC9529c;
            int i11 = c7581c1.f31718s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7581c1.f31718s = i11 - Integer.MIN_VALUE;
            } else {
                c7581c1 = new C7581c1(this, abstractC9529c);
            }
        } else {
            c7581c1 = new C7581c1(this, abstractC9529c);
        }
        Object obj = c7581c1.f31716e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7581c1.f31718s;
        boolean z9 = true;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                TufConfiguration tufConfiguration = this.f31870j;
                if (tufConfiguration == null) {
                    return Boolean.FALSE;
                }
                TufConfiguration tufConfigurationM10333a = TufConfiguration.m10333a(tufConfiguration, rekorConfig, dsseConfig);
                this.f31870j = tufConfigurationM10333a;
                C3298b c3298b = this.f31863c;
                c7581c1.f31718s = 1;
                if (c3298b.m10063o(tufConfigurationM10333a, c7581c1) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Persisted Rekor/DSSE config to local storage");
        } catch (Exception e2) {
            AbstractC6317a.m14176t("Failed to persist Rekor/DSSE config: ", e2.getMessage(), "TufUpdateRepositoryImpl", e2);
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16122f(List list, AbstractC9529c abstractC9529c) {
        C7593g1 c7593g1;
        boolean zBooleanValue;
        if (abstractC9529c instanceof C7593g1) {
            c7593g1 = (C7593g1) abstractC9529c;
            int i11 = c7593g1.f31789L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7593g1.f31789L = i11 - Integer.MIN_VALUE;
            } else {
                c7593g1 = new C7593g1(this, abstractC9529c);
            }
        } else {
            c7593g1 = new C7593g1(this, abstractC9529c);
        }
        Object objM16127l = c7593g1.f31792s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7593g1.f31789L;
        if (i12 != 0) {
            if (i12 == 1) {
                list = c7593g1.f31791f;
                this = c7593g1.f31790e;
                AbstractC11267qe.m20542b(objM16127l);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objM16127l);
            }
            zBooleanValue = ((Boolean) objM16127l).booleanValue();
            C12832l c12832l = C12832l.f47463a;
            C12832l.m22318k();
            return Boolean.valueOf((zBooleanValue || AbstractC12548o1.f46868a == null || AbstractC12476k1.f46784a == null) ? false : true);
        }
        AbstractC11267qe.m20542b(objM16127l);
        if (AbstractC12548o1.f46868a != null && AbstractC12476k1.f46784a != null) {
            C12832l c12832l2 = C12832l.f47463a;
            C12832l.m22318k();
            return Boolean.TRUE;
        }
        c7593g1.f31790e = this;
        c7593g1.f31791f = list;
        c7593g1.f31789L = 1;
        objM16127l = m16127l(c7593g1);
        if (objM16127l != enumC9174a) {
        }
        return enumC9174a;
        if (((Boolean) objM16127l).booleanValue()) {
            zBooleanValue = true;
        } else {
            c7593g1.f31790e = null;
            c7593g1.f31791f = null;
            c7593g1.f31789L = 2;
            objM16127l = this.m16128m(list, c7593g1);
        }
        C12832l c12832l3 = C12832l.f47463a;
        C12832l.m22318k();
        return Boolean.valueOf((zBooleanValue || AbstractC12548o1.f46868a == null || AbstractC12476k1.f46784a == null) ? false : true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: g */
    public final Object m16123g(List list, boolean z9, AbstractC9529c abstractC9529c) {
        C7602j1 c7602j1;
        TufConfiguration tufConfiguration;
        TufSignedMetadata tufSignedMetadata;
        if (abstractC9529c instanceof C7602j1) {
            c7602j1 = (C7602j1) abstractC9529c;
            int i11 = c7602j1.f31835X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7602j1.f31835X = i11 - Integer.MIN_VALUE;
            } else {
                c7602j1 = new C7602j1(this, abstractC9529c);
            }
        } else {
            c7602j1 = new C7602j1(this, abstractC9529c);
        }
        C7602j1 c7602j2 = c7602j1;
        Object obj = c7602j2.f31833M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7602j2.f31835X;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            TufConfiguration tufConfiguration2 = this.f31870j;
            if (tufConfiguration2 == null) {
                return new TufMetadataUpdateResult.UnknownFailure(new IllegalStateException("Bootstrap not completed — call bootstrap() first"));
            }
            TufSignedMetadata tufSignedMetadata2 = this.f31871k;
            if (tufSignedMetadata2 == null) {
                return new TufMetadataUpdateResult.UnknownFailure(new IllegalStateException("Trusted root not loaded — call bootstrap() first"));
            }
            C3298b c3298b = this.f31863c;
            c7602j2.f31836e = this;
            c7602j2.f31837f = list;
            c7602j2.f31838s = tufConfiguration2;
            c7602j2.f31831H = tufSignedMetadata2;
            c7602j2.f31832L = z9;
            c7602j2.f31835X = 1;
            Object objM10052A = c3298b.m10052A(c7602j2);
            if (objM10052A != enumC9174a) {
                tufConfiguration = tufConfiguration2;
                obj = objM10052A;
                tufSignedMetadata = tufSignedMetadata2;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        z9 = c7602j2.f31832L;
        TufSignedMetadata tufSignedMetadata3 = c7602j2.f31831H;
        TufConfiguration tufConfiguration3 = c7602j2.f31838s;
        List list2 = c7602j2.f31837f;
        C7608l1 c7608l1 = c7602j2.f31836e;
        AbstractC11267qe.m20542b(obj);
        tufSignedMetadata = tufSignedMetadata3;
        this = c7608l1;
        tufConfiguration = tufConfiguration3;
        list = list2;
        TufSignedMetadata tufSignedMetadata4 = (TufSignedMetadata) obj;
        if (list == null) {
            this.getClass();
            list = m16116j(tufConfiguration);
        }
        C10782k c10782k = this.f31867g;
        Continuation continuation = null;
        C7224m c7224m = new C7224m(this, list, continuation, 1);
        C7605k1 c7605k1 = new C7605k1(z9, this, null);
        C6803g0 c6803g0 = new C6803g0(this, continuation, 2);
        C7616p0 c7616p0 = new C7616p0(this, continuation, 0);
        C7616p0 c7616p1 = new C7616p0(this, continuation, 1);
        c7602j2.f31836e = null;
        c7602j2.f31837f = null;
        c7602j2.f31838s = null;
        c7602j2.f31831H = null;
        c7602j2.f31835X = 2;
        Object objM20111b = c10782k.m20111b(tufConfiguration, tufSignedMetadata, tufSignedMetadata4, c7224m, c7605k1, c6803g0, c7616p0, c7616p1, c7602j2);
        return objM20111b == enumC9174a ? enumC9174a : objM20111b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[PHI: r8 r9 r10 r11 r13
      0x0081: PHI (r8v10 boolean) = (r8v8 boolean), (r8v12 boolean) binds: [B:35:0x00fc, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r9v10 boolean) = (r9v8 boolean), (r9v11 boolean) binds: [B:35:0x00fc, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r10v9 java.util.List) = (r10v6 java.util.List), (r10v13 java.util.List) binds: [B:35:0x00fc, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r11v9 np.l1) = (r11v6 np.l1), (r11v12 np.l1) binds: [B:35:0x00fc, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r13v10 java.lang.Object) = (r13v9 java.lang.Object), (r13v1 java.lang.Object) binds: [B:35:0x00fc, B:20:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a A[Catch: Exception -> 0x0049, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0049, blocks: (B:14:0x0044, B:61:0x017a), top: B:88:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:86:0x0208  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00df, code lost:
    
        if (r9.m10063o(r13, r0) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0127, code lost:
    
        if (r13 == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0167, code lost:
    
        if (r13 == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0189, code lost:
    
        if (r11.m16120d(r12, r0) == r1) goto L78;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16124h(Function1 function1, List list, boolean z9, boolean z11, AbstractC9529c abstractC9529c) {
        C7599i1 c7599i1;
        TufBootstrapResult tufBootstrapResult;
        boolean z12;
        C7608l1 c7608l1;
        boolean z13;
        C7608l1 c7608l2;
        List list2;
        TufMetadataUpdateResult tufMetadataUpdateResult;
        TufMetadataBundle bundle;
        List list3;
        C7608l1 c7608l3;
        TufTargetVerificationResult tufTargetVerificationResultM20130a;
        TufMetadataBundle bundle2;
        TufMetadataBundle tufMetadataBundle;
        String str;
        Object objM10394c;
        TufMetadataBundle tufMetadataBundle2;
        if (abstractC9529c instanceof C7599i1) {
            c7599i1 = (C7599i1) abstractC9529c;
            int i11 = c7599i1.f31818X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7599i1.f31818X = i11 - Integer.MIN_VALUE;
            } else {
                c7599i1 = new C7599i1(this, abstractC9529c);
            }
        } else {
            c7599i1 = new C7599i1(this, abstractC9529c);
        }
        Object objInvoke = c7599i1.f31816M;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        try {
            switch (c7599i1.f31818X) {
                case 0:
                    AbstractC11267qe.m20542b(objInvoke);
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 1: Bootstrap ===");
                    c7599i1.f31819e = this;
                    c7599i1.f31820f = list;
                    c7599i1.f31814H = z9;
                    c7599i1.f31815L = z11;
                    c7599i1.f31818X = 1;
                    objInvoke = function1.invoke(c7599i1);
                    if (objInvoke != obj) {
                        tufBootstrapResult = (TufBootstrapResult) objInvoke;
                        if (tufBootstrapResult instanceof TufBootstrapResult.Success) {
                            return new TufUpdateResult.BootstrapFailure(tufBootstrapResult);
                        }
                        if (z11) {
                            C3298b c3298b = this.f31863c;
                            TufConfiguration configuration = ((TufBootstrapResult.Success) tufBootstrapResult).getConfiguration();
                            c7599i1.f31819e = this;
                            c7599i1.f31820f = list;
                            c7599i1.f31814H = z9;
                            c7599i1.f31815L = z11;
                            c7599i1.f31818X = 2;
                        }
                        z12 = z9;
                        c7608l1 = this;
                        z13 = z11;
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 2: Download and validate metadata ===");
                        c7599i1.f31819e = c7608l1;
                        c7599i1.f31820f = list;
                        c7599i1.f31814H = z12;
                        c7599i1.f31815L = z13;
                        c7599i1.f31818X = 3;
                        objInvoke = c7608l1.m16123g(list, !z13, c7599i1);
                        if (objInvoke != obj) {
                            c7608l2 = c7608l1;
                            list2 = list;
                            tufMetadataUpdateResult = (TufMetadataUpdateResult) objInvoke;
                            if (!(tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Success)) {
                                bundle = ((TufMetadataUpdateResult.Success) tufMetadataUpdateResult).getBundle();
                                C7608l1 c7608l4 = c7608l2;
                                list3 = list2;
                                c7608l3 = c7608l4;
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 3: Download, validate, and use target files ===");
                                if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                    c7599i1.f31819e = c7608l3;
                                    c7599i1.f31820f = tufMetadataUpdateResult;
                                    c7599i1.f31821s = null;
                                    c7599i1.f31814H = z12;
                                    c7599i1.f31815L = z13;
                                    c7599i1.f31818X = 5;
                                    objInvoke = c7608l3.m16119c(bundle, list3, !z13, c7599i1);
                                } else {
                                    c7608l3.f31868h.getClass();
                                    tufTargetVerificationResultM20130a = C10785n.m20130a(bundle);
                                    if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                                        return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                                    }
                                    bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                                    if (z12) {
                                        c7599i1.f31819e = c7608l3;
                                        c7599i1.f31820f = tufMetadataUpdateResult;
                                        c7599i1.f31821s = bundle2;
                                        c7599i1.f31814H = z13;
                                        c7599i1.f31818X = 6;
                                    }
                                    tufMetadataBundle = bundle2;
                                    if (!z13) {
                                        c7608l3.f31872l.set(true);
                                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                                    }
                                    if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                        str = "TUF update completed successfully (metadata unchanged)";
                                    } else {
                                        str = "TUF update completed successfully";
                                    }
                                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                                    C12077q c12077q = c7608l3.f31864d;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    c7599i1.f31819e = tufMetadataBundle;
                                    c7599i1.f31820f = null;
                                    c7599i1.f31821s = null;
                                    c7599i1.f31818X = 7;
                                    objM10394c = c12077q.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis), c7599i1);
                                    if (objM10394c != obj) {
                                        objM10394c = Unit.f28134a;
                                    }
                                    if (objM10394c != obj) {
                                        tufMetadataBundle2 = tufMetadataBundle;
                                        return new TufUpdateResult.Success(tufMetadataBundle2);
                                    }
                                }
                            } else {
                                if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                    return new TufUpdateResult.MetadataUpdateFailure(tufMetadataUpdateResult);
                                }
                                c7599i1.f31819e = c7608l2;
                                c7599i1.f31820f = list2;
                                c7599i1.f31821s = tufMetadataUpdateResult;
                                c7599i1.f31814H = z12;
                                c7599i1.f31815L = z13;
                                c7599i1.f31818X = 4;
                                objInvoke = c7608l2.m16134s(c7599i1);
                            }
                        }
                        break;
                    }
                    return obj;
                case 1:
                    z11 = c7599i1.f31815L;
                    z9 = c7599i1.f31814H;
                    list = (List) c7599i1.f31820f;
                    this = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    tufBootstrapResult = (TufBootstrapResult) objInvoke;
                    if (tufBootstrapResult instanceof TufBootstrapResult.Success) {
                        return new TufUpdateResult.BootstrapFailure(tufBootstrapResult);
                    }
                    if (z11) {
                        C3298b c3298b2 = this.f31863c;
                        TufConfiguration configuration2 = ((TufBootstrapResult.Success) tufBootstrapResult).getConfiguration();
                        c7599i1.f31819e = this;
                        c7599i1.f31820f = list;
                        c7599i1.f31814H = z9;
                        c7599i1.f31815L = z11;
                        c7599i1.f31818X = 2;
                        break;
                    }
                    z12 = z9;
                    c7608l1 = this;
                    z13 = z11;
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 2: Download and validate metadata ===");
                    c7599i1.f31819e = c7608l1;
                    c7599i1.f31820f = list;
                    c7599i1.f31814H = z12;
                    c7599i1.f31815L = z13;
                    c7599i1.f31818X = 3;
                    objInvoke = c7608l1.m16123g(list, !z13, c7599i1);
                    if (objInvoke != obj) {
                        c7608l2 = c7608l1;
                        list2 = list;
                        tufMetadataUpdateResult = (TufMetadataUpdateResult) objInvoke;
                        if (!(tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Success)) {
                            bundle = ((TufMetadataUpdateResult.Success) tufMetadataUpdateResult).getBundle();
                            C7608l1 c7608l5 = c7608l2;
                            list3 = list2;
                            c7608l3 = c7608l5;
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 3: Download, validate, and use target files ===");
                            if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                c7599i1.f31819e = c7608l3;
                                c7599i1.f31820f = tufMetadataUpdateResult;
                                c7599i1.f31821s = null;
                                c7599i1.f31814H = z12;
                                c7599i1.f31815L = z13;
                                c7599i1.f31818X = 5;
                                objInvoke = c7608l3.m16119c(bundle, list3, !z13, c7599i1);
                            } else {
                                c7608l3.f31868h.getClass();
                                tufTargetVerificationResultM20130a = C10785n.m20130a(bundle);
                                if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                                    return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                                }
                                bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                                if (z12) {
                                    c7599i1.f31819e = c7608l3;
                                    c7599i1.f31820f = tufMetadataUpdateResult;
                                    c7599i1.f31821s = bundle2;
                                    c7599i1.f31814H = z13;
                                    c7599i1.f31818X = 6;
                                }
                                tufMetadataBundle = bundle2;
                                if (!z13) {
                                    c7608l3.f31872l.set(true);
                                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                                }
                                if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                    str = "TUF update completed successfully (metadata unchanged)";
                                } else {
                                    str = "TUF update completed successfully";
                                }
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                                C12077q c12077q2 = c7608l3.f31864d;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                c7599i1.f31819e = tufMetadataBundle;
                                c7599i1.f31820f = null;
                                c7599i1.f31821s = null;
                                c7599i1.f31818X = 7;
                                objM10394c = c12077q2.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis2), c7599i1);
                                if (objM10394c != obj) {
                                    objM10394c = Unit.f28134a;
                                }
                                if (objM10394c != obj) {
                                    tufMetadataBundle2 = tufMetadataBundle;
                                    return new TufUpdateResult.Success(tufMetadataBundle2);
                                }
                            }
                        } else {
                            if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                return new TufUpdateResult.MetadataUpdateFailure(tufMetadataUpdateResult);
                            }
                            c7599i1.f31819e = c7608l2;
                            c7599i1.f31820f = list2;
                            c7599i1.f31821s = tufMetadataUpdateResult;
                            c7599i1.f31814H = z12;
                            c7599i1.f31815L = z13;
                            c7599i1.f31818X = 4;
                            objInvoke = c7608l2.m16134s(c7599i1);
                        }
                        break;
                    }
                    return obj;
                case 2:
                    z13 = c7599i1.f31815L;
                    z12 = c7599i1.f31814H;
                    list = (List) c7599i1.f31820f;
                    c7608l1 = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 2: Download and validate metadata ===");
                    c7599i1.f31819e = c7608l1;
                    c7599i1.f31820f = list;
                    c7599i1.f31814H = z12;
                    c7599i1.f31815L = z13;
                    c7599i1.f31818X = 3;
                    objInvoke = c7608l1.m16123g(list, !z13, c7599i1);
                    if (objInvoke != obj) {
                        c7608l2 = c7608l1;
                        list2 = list;
                        tufMetadataUpdateResult = (TufMetadataUpdateResult) objInvoke;
                        if (!(tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Success)) {
                            bundle = ((TufMetadataUpdateResult.Success) tufMetadataUpdateResult).getBundle();
                            C7608l1 c7608l6 = c7608l2;
                            list3 = list2;
                            c7608l3 = c7608l6;
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 3: Download, validate, and use target files ===");
                            if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                c7599i1.f31819e = c7608l3;
                                c7599i1.f31820f = tufMetadataUpdateResult;
                                c7599i1.f31821s = null;
                                c7599i1.f31814H = z12;
                                c7599i1.f31815L = z13;
                                c7599i1.f31818X = 5;
                                objInvoke = c7608l3.m16119c(bundle, list3, !z13, c7599i1);
                            } else {
                                c7608l3.f31868h.getClass();
                                tufTargetVerificationResultM20130a = C10785n.m20130a(bundle);
                                if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                                    return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                                }
                                bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                                if (z12) {
                                    c7599i1.f31819e = c7608l3;
                                    c7599i1.f31820f = tufMetadataUpdateResult;
                                    c7599i1.f31821s = bundle2;
                                    c7599i1.f31814H = z13;
                                    c7599i1.f31818X = 6;
                                }
                                tufMetadataBundle = bundle2;
                                if (!z13) {
                                    c7608l3.f31872l.set(true);
                                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                                }
                                if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                    str = "TUF update completed successfully (metadata unchanged)";
                                } else {
                                    str = "TUF update completed successfully";
                                }
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                                C12077q c12077q3 = c7608l3.f31864d;
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                c7599i1.f31819e = tufMetadataBundle;
                                c7599i1.f31820f = null;
                                c7599i1.f31821s = null;
                                c7599i1.f31818X = 7;
                                objM10394c = c12077q3.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis3), c7599i1);
                                if (objM10394c != obj) {
                                    objM10394c = Unit.f28134a;
                                }
                                if (objM10394c != obj) {
                                    tufMetadataBundle2 = tufMetadataBundle;
                                    return new TufUpdateResult.Success(tufMetadataBundle2);
                                }
                            }
                        } else {
                            if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                return new TufUpdateResult.MetadataUpdateFailure(tufMetadataUpdateResult);
                            }
                            c7599i1.f31819e = c7608l2;
                            c7599i1.f31820f = list2;
                            c7599i1.f31821s = tufMetadataUpdateResult;
                            c7599i1.f31814H = z12;
                            c7599i1.f31815L = z13;
                            c7599i1.f31818X = 4;
                            objInvoke = c7608l2.m16134s(c7599i1);
                        }
                        break;
                    }
                    return obj;
                case 3:
                    z13 = c7599i1.f31815L;
                    z12 = c7599i1.f31814H;
                    list = (List) c7599i1.f31820f;
                    c7608l1 = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    c7608l2 = c7608l1;
                    list2 = list;
                    tufMetadataUpdateResult = (TufMetadataUpdateResult) objInvoke;
                    if (!(tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Success)) {
                        if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                            return new TufUpdateResult.MetadataUpdateFailure(tufMetadataUpdateResult);
                        }
                        c7599i1.f31819e = c7608l2;
                        c7599i1.f31820f = list2;
                        c7599i1.f31821s = tufMetadataUpdateResult;
                        c7599i1.f31814H = z12;
                        c7599i1.f31815L = z13;
                        c7599i1.f31818X = 4;
                        objInvoke = c7608l2.m16134s(c7599i1);
                        break;
                    } else {
                        bundle = ((TufMetadataUpdateResult.Success) tufMetadataUpdateResult).getBundle();
                        C7608l1 c7608l7 = c7608l2;
                        list3 = list2;
                        c7608l3 = c7608l7;
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 3: Download, validate, and use target files ===");
                        if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                            c7599i1.f31819e = c7608l3;
                            c7599i1.f31820f = tufMetadataUpdateResult;
                            c7599i1.f31821s = null;
                            c7599i1.f31814H = z12;
                            c7599i1.f31815L = z13;
                            c7599i1.f31818X = 5;
                            objInvoke = c7608l3.m16119c(bundle, list3, !z13, c7599i1);
                        } else {
                            c7608l3.f31868h.getClass();
                            tufTargetVerificationResultM20130a = C10785n.m20130a(bundle);
                            if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                                return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                            }
                            bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                            if (z12) {
                                c7599i1.f31819e = c7608l3;
                                c7599i1.f31820f = tufMetadataUpdateResult;
                                c7599i1.f31821s = bundle2;
                                c7599i1.f31814H = z13;
                                c7599i1.f31818X = 6;
                            }
                            tufMetadataBundle = bundle2;
                            if (!z13) {
                                c7608l3.f31872l.set(true);
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                            }
                            if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                                str = "TUF update completed successfully (metadata unchanged)";
                            } else {
                                str = "TUF update completed successfully";
                            }
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                            C12077q c12077q4 = c7608l3.f31864d;
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            c7599i1.f31819e = tufMetadataBundle;
                            c7599i1.f31820f = null;
                            c7599i1.f31821s = null;
                            c7599i1.f31818X = 7;
                            objM10394c = c12077q4.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis4), c7599i1);
                            if (objM10394c != obj) {
                                objM10394c = Unit.f28134a;
                            }
                            if (objM10394c != obj) {
                                tufMetadataBundle2 = tufMetadataBundle;
                                return new TufUpdateResult.Success(tufMetadataBundle2);
                            }
                        }
                        break;
                    }
                    return obj;
                case 4:
                    z13 = c7599i1.f31815L;
                    z12 = c7599i1.f31814H;
                    tufMetadataUpdateResult = (TufMetadataUpdateResult) c7599i1.f31821s;
                    list2 = (List) c7599i1.f31820f;
                    c7608l2 = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    bundle = (TufMetadataBundle) objInvoke;
                    if (bundle == null) {
                        return new TufUpdateResult.MetadataUpdateFailure(new TufMetadataUpdateResult.UnknownFailure(new IllegalStateException("TUF metadata unchanged but no valid local bundle is available")));
                    }
                    C7608l1 c7608l8 = c7608l2;
                    list3 = list2;
                    c7608l3 = c7608l8;
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "=== TUF Step 3: Download, validate, and use target files ===");
                    if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                        c7608l3.f31868h.getClass();
                        tufTargetVerificationResultM20130a = C10785n.m20130a(bundle);
                        if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                            return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                        }
                        bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                        if (z12) {
                            c7599i1.f31819e = c7608l3;
                            c7599i1.f31820f = tufMetadataUpdateResult;
                            c7599i1.f31821s = bundle2;
                            c7599i1.f31814H = z13;
                            c7599i1.f31818X = 6;
                        }
                        tufMetadataBundle = bundle2;
                        if (!z13) {
                            c7608l3.f31872l.set(true);
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                        }
                        if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                            str = "TUF update completed successfully (metadata unchanged)";
                        } else {
                            str = "TUF update completed successfully";
                        }
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                        C12077q c12077q5 = c7608l3.f31864d;
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        c7599i1.f31819e = tufMetadataBundle;
                        c7599i1.f31820f = null;
                        c7599i1.f31821s = null;
                        c7599i1.f31818X = 7;
                        objM10394c = c12077q5.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis5), c7599i1);
                        if (objM10394c != obj) {
                            objM10394c = Unit.f28134a;
                        }
                        if (objM10394c != obj) {
                            tufMetadataBundle2 = tufMetadataBundle;
                            return new TufUpdateResult.Success(tufMetadataBundle2);
                        }
                        break;
                    } else {
                        c7599i1.f31819e = c7608l3;
                        c7599i1.f31820f = tufMetadataUpdateResult;
                        c7599i1.f31821s = null;
                        c7599i1.f31814H = z12;
                        c7599i1.f31815L = z13;
                        c7599i1.f31818X = 5;
                        objInvoke = c7608l3.m16119c(bundle, list3, !z13, c7599i1);
                        break;
                    }
                    return obj;
                case 5:
                    z13 = c7599i1.f31815L;
                    z12 = c7599i1.f31814H;
                    tufMetadataUpdateResult = (TufMetadataUpdateResult) c7599i1.f31820f;
                    c7608l3 = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    tufTargetVerificationResultM20130a = (TufTargetVerificationResult) objInvoke;
                    if (tufTargetVerificationResultM20130a instanceof TufTargetVerificationResult.Success) {
                        return new TufUpdateResult.TargetVerificationFailure(tufTargetVerificationResultM20130a);
                    }
                    bundle2 = ((TufTargetVerificationResult.Success) tufTargetVerificationResultM20130a).getBundle();
                    if (z12) {
                        c7599i1.f31819e = c7608l3;
                        c7599i1.f31820f = tufMetadataUpdateResult;
                        c7599i1.f31821s = bundle2;
                        c7599i1.f31814H = z13;
                        c7599i1.f31818X = 6;
                        break;
                    }
                    tufMetadataBundle = bundle2;
                    if (!z13) {
                        c7608l3.f31872l.set(true);
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                    }
                    if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                        str = "TUF update completed successfully (metadata unchanged)";
                    } else {
                        str = "TUF update completed successfully";
                    }
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                    C12077q c12077q6 = c7608l3.f31864d;
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    c7599i1.f31819e = tufMetadataBundle;
                    c7599i1.f31820f = null;
                    c7599i1.f31821s = null;
                    c7599i1.f31818X = 7;
                    objM10394c = c12077q6.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis6), c7599i1);
                    if (objM10394c != obj) {
                        objM10394c = Unit.f28134a;
                    }
                    if (objM10394c != obj) {
                        tufMetadataBundle2 = tufMetadataBundle;
                        return new TufUpdateResult.Success(tufMetadataBundle2);
                    }
                    return obj;
                case 6:
                    z13 = c7599i1.f31814H;
                    tufMetadataBundle = (TufMetadataBundle) c7599i1.f31821s;
                    tufMetadataUpdateResult = (TufMetadataUpdateResult) c7599i1.f31820f;
                    c7608l3 = (C7608l1) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    if (!z13) {
                        c7608l3.f31872l.set(true);
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF updates staged, pending commit after policy transparency verification");
                    }
                    if (tufMetadataUpdateResult instanceof TufMetadataUpdateResult.Unchanged) {
                        str = "TUF update completed successfully (metadata unchanged)";
                    } else {
                        str = "TUF update completed successfully";
                    }
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", str);
                    C12077q c12077q7 = c7608l3.f31864d;
                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                    c7599i1.f31819e = tufMetadataBundle;
                    c7599i1.f31820f = null;
                    c7599i1.f31821s = null;
                    c7599i1.f31818X = 7;
                    objM10394c = c12077q7.f45976b.m10394c(new C0759c(17, jCurrentTimeMillis7), c7599i1);
                    if (objM10394c != obj) {
                        objM10394c = Unit.f28134a;
                    }
                    if (objM10394c != obj) {
                        tufMetadataBundle2 = tufMetadataBundle;
                        return new TufUpdateResult.Success(tufMetadataBundle2);
                    }
                    return obj;
                case 7:
                    tufMetadataBundle2 = (TufMetadataBundle) c7599i1.f31819e;
                    AbstractC11267qe.m20542b(objInvoke);
                    return new TufUpdateResult.Success(tufMetadataBundle2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e2) {
            AbstractC12548o1.f46868a = null;
            AbstractC12476k1.f46784a = null;
            AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to apply transparency configuration: " + e2.getMessage(), e2);
            return new TufUpdateResult.TargetVerificationFailure(new TufTargetVerificationResult.UnknownFailure(e2, AbstractC2834b.m8492i("Failed to apply transparency configuration: ", e2.getMessage())));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m16125i(AbstractC9529c abstractC9529c) {
        C7634y0 c7634y0;
        if (abstractC9529c instanceof C7634y0) {
            c7634y0 = (C7634y0) abstractC9529c;
            int i11 = c7634y0.f32036H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7634y0.f32036H = i11 - Integer.MIN_VALUE;
            } else {
                c7634y0 = new C7634y0(this, abstractC9529c);
            }
        } else {
            c7634y0 = new C7634y0(this, abstractC9529c);
        }
        Object objM10053B = c7634y0.f32038f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7634y0.f32036H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10053B);
            c7634y0.f32037e = this;
            c7634y0.f32036H = 1;
            objM10053B = this.f31863c.m10053B(c7634y0);
            if (objM10053B == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c7634y0.f32037e;
            AbstractC11267qe.m20542b(objM10053B);
        }
        TufSignedMetadata tufSignedMetadata = (TufSignedMetadata) objM10053B;
        if (tufSignedMetadata == null) {
            return Boolean.FALSE;
        }
        Instant expires = tufSignedMetadata.getExpires();
        if (expires != null && Instant.now().isAfter(expires)) {
            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF metadata expired at " + expires);
            return Boolean.FALSE;
        }
        C3417n c3417n = this.f31864d.f45976b;
        c3417n.m10403l();
        Long lValueOf = !c3417n.f19131h.containsKey("last_tuf_fetched_at") ? null : Long.valueOf(c3417n.m10392a(0L, "last_tuf_fetched_at"));
        if (lValueOf == null) {
            return Boolean.FALSE;
        }
        if (System.currentTimeMillis() - lValueOf.longValue() <= TimeUnit.HOURS.toMillis(AbstractC12074n.f45962d.f45952a)) {
            return Boolean.TRUE;
        }
        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "TUF metadata older than refresh interval");
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: k */
    public final TufBootstrapResult m16126k(Policies policies) throws C8250i {
        if (policies.getTufEndpoints().isEmpty()) {
            return new TufBootstrapResult.ConfigurationFetchFailure(new IllegalStateException("Policy response missing tuf_endpoint values"));
        }
        try {
            this.f31863c.getClass();
            TufSignedMetadata tufSignedMetadataM10042C = C3298b.m10042C();
            List tufEndpoints = policies.getTufEndpoints();
            if (tufEndpoints.isEmpty()) {
                throw new C8250i("No tuf_endpoint values in policy server response", 0);
            }
            String strConcat = (String) AbstractC7332o.m15720H(tufEndpoints);
            if (!AbstractC12172v.m21686g(strConcat, "/", false)) {
                strConcat = strConcat.concat("/");
            }
            TufConfiguration tufConfiguration = new TufConfiguration(strConcat, tufEndpoints, policies.getTlogEndpoints(), null, null, policies, policies.getRevocationList());
            this.f31870j = tufConfiguration;
            this.f31871k = tufSignedMetadataM10042C;
            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Bootstrap complete: TUF URL=" + tufConfiguration.getTufRepositoryUrl());
            return new TufBootstrapResult.Success(tufConfiguration, tufSignedMetadataM10042C);
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to load trusted root: " + e2.getMessage(), null);
            return new TufBootstrapResult.TrustedRootLoadFailure(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2 A[Catch: Exception -> 0x0032, TRY_ENTER, TryCatch #1 {Exception -> 0x0032, blocks: (B:14:0x002d, B:52:0x00a2, B:54:0x00bd), top: B:65:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #1 {Exception -> 0x0032, blocks: (B:14:0x002d, B:52:0x00a2, B:54:0x00bd), top: B:65:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r12 == r1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c9, code lost:
    
        if (r2.m16120d(r12, r0) == r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16127l(AbstractC9529c abstractC9529c) {
        C7587e1 c7587e1;
        ?? r11;
        TufConfiguration tufConfiguration;
        TufSignedMetadata tufSignedMetadata;
        Object objM20541a;
        Object objM16134s;
        C7608l1 c7608l1;
        TufSignedMetadata tufSignedMetadata2;
        TufMetadataBundle tufMetadataBundle;
        ?? r12;
        if (abstractC9529c instanceof C7587e1) {
            c7587e1 = (C7587e1) abstractC9529c;
            int i11 = c7587e1.f31752M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7587e1.f31752M = i11 - Integer.MIN_VALUE;
            } else {
                c7587e1 = new C7587e1(this, abstractC9529c);
            }
        } else {
            c7587e1 = new C7587e1(this, abstractC9529c);
        }
        Object objM10069x = c7587e1.f31750H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7587e1.f31752M;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    this = c7587e1.f31753e;
                    AbstractC11267qe.m20542b(objM10069x);
                } else if (i12 == 2) {
                    tufSignedMetadata2 = c7587e1.f31754f;
                    c7608l1 = c7587e1.f31753e;
                    AbstractC11267qe.m20542b(objM10069x);
                    tufMetadataBundle = (TufMetadataBundle) objM10069x;
                    if (tufMetadataBundle == null) {
                        return Boolean.FALSE;
                    }
                    C10783l c10783l = c7608l1.f31869i;
                    C7614o0 c7614o0 = new C7614o0(c7608l1, 0);
                    c10783l.getClass();
                    C10783l.m20118b(tufMetadataBundle, tufSignedMetadata2, c7614o0);
                    c7608l1.f31868h.getClass();
                    r12 = C10785n.m20130a(tufMetadataBundle) instanceof TufTargetVerificationResult.Success;
                    r11 = r12;
                    if (r12 != 0) {
                        c7587e1.f31753e = null;
                        c7587e1.f31754f = null;
                        c7587e1.f31755s = r12;
                        c7587e1.f31752M = 3;
                        r11 = r12;
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c7587e1.f31755s;
                    AbstractC11267qe.m20542b(objM10069x);
                    r11 = i13;
                }
                return Boolean.valueOf(r11 != 0);
            }
            AbstractC11267qe.m20542b(objM10069x);
            tufConfiguration = this.f31870j;
            if (tufConfiguration == null) {
                C3298b c3298b = this.f31863c;
                c7587e1.f31753e = this;
                c7587e1.f31752M = 1;
                objM10069x = c3298b.m10069x(c7587e1);
            } else {
                this.f31870j = tufConfiguration;
                tufSignedMetadata = this.f31871k;
                if (tufSignedMetadata == null) {
                    try {
                        this.f31863c.getClass();
                        objM20541a = C3298b.m10042C();
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    if (objM20541a instanceof C6864m) {
                        objM20541a = null;
                    }
                    tufSignedMetadata = (TufSignedMetadata) objM20541a;
                    if (tufSignedMetadata == null) {
                        return Boolean.FALSE;
                    }
                }
                this.f31871k = tufSignedMetadata;
                c7587e1.f31753e = this;
                c7587e1.f31754f = tufSignedMetadata;
                c7587e1.f31752M = 2;
                objM16134s = this.m16134s(c7587e1);
                if (objM16134s != enumC9174a) {
                    c7608l1 = this;
                    tufSignedMetadata2 = tufSignedMetadata;
                    objM10069x = objM16134s;
                    tufMetadataBundle = (TufMetadataBundle) objM10069x;
                    if (tufMetadataBundle == null) {
                        return Boolean.FALSE;
                    }
                    C10783l c10783l2 = c7608l1.f31869i;
                    C7614o0 c7614o1 = new C7614o0(c7608l1, 0);
                    c10783l2.getClass();
                    C10783l.m20118b(tufMetadataBundle, tufSignedMetadata2, c7614o1);
                    c7608l1.f31868h.getClass();
                    r12 = C10785n.m20130a(tufMetadataBundle) instanceof TufTargetVerificationResult.Success;
                    r11 = r12;
                    if (r12 != 0) {
                        c7587e1.f31753e = null;
                        c7587e1.f31754f = null;
                        c7587e1.f31755s = r12;
                        c7587e1.f31752M = 3;
                        r11 = r12;
                    }
                    return Boolean.valueOf(r11 != 0);
                }
            }
            return enumC9174a;
            tufConfiguration = (TufConfiguration) objM10069x;
            if (tufConfiguration == null) {
                return Boolean.FALSE;
            }
            this.f31870j = tufConfiguration;
            tufSignedMetadata = this.f31871k;
            if (tufSignedMetadata == null) {
                this.f31863c.getClass();
                objM20541a = C3298b.m10042C();
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                tufSignedMetadata = (TufSignedMetadata) objM20541a;
                if (tufSignedMetadata == null) {
                    return Boolean.FALSE;
                }
            }
            this.f31871k = tufSignedMetadata;
            c7587e1.f31753e = this;
            c7587e1.f31754f = tufSignedMetadata;
            c7587e1.f31752M = 2;
            objM16134s = this.m16134s(c7587e1);
            if (objM16134s != enumC9174a) {
                c7608l1 = this;
                tufSignedMetadata2 = tufSignedMetadata;
                objM10069x = objM16134s;
                tufMetadataBundle = (TufMetadataBundle) objM10069x;
                if (tufMetadataBundle == null) {
                    return Boolean.FALSE;
                }
                C10783l c10783l3 = c7608l1.f31869i;
                C7614o0 c7614o2 = new C7614o0(c7608l1, 0);
                c10783l3.getClass();
                C10783l.m20118b(tufMetadataBundle, tufSignedMetadata2, c7614o2);
                c7608l1.f31868h.getClass();
                r12 = C10785n.m20130a(tufMetadataBundle) instanceof TufTargetVerificationResult.Success;
                r11 = r12;
                if (r12 != 0) {
                    c7587e1.f31753e = null;
                    c7587e1.f31754f = null;
                    c7587e1.f31755s = r12;
                    c7587e1.f31752M = 3;
                    r11 = r12;
                }
                return Boolean.valueOf(r11 != 0);
            }
            return enumC9174a;
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Local TUF restore verification failed: ", e2.getMessage(), "TufUpdateRepositoryImpl", null);
            r11 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m16128m(List list, AbstractC9529c abstractC9529c) {
        C7596h1 c7596h1;
        TufConfiguration tufConfiguration;
        RekorConfig rekorConfig;
        DsseConfig dsseConfig;
        ArrayList arrayList;
        boolean zIsEmpty;
        Iterable tlogEndpoints;
        ArrayList arrayList2;
        if (abstractC9529c instanceof C7596h1) {
            c7596h1 = (C7596h1) abstractC9529c;
            int i11 = c7596h1.f31801L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7596h1.f31801L = i11 - Integer.MIN_VALUE;
            } else {
                c7596h1 = new C7596h1(this, abstractC9529c);
            }
        } else {
            c7596h1 = new C7596h1(this, abstractC9529c);
        }
        Object objM10069x = c7596h1.f31804s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7596h1.f31801L;
        boolean z9 = true;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10069x);
            if (AbstractC12548o1.f46868a != null && AbstractC12476k1.f46784a != null) {
                return Boolean.TRUE;
            }
            tufConfiguration = this.f31870j;
            if (tufConfiguration == null) {
                C3298b c3298b = this.f31863c;
                c7596h1.f31802e = this;
                c7596h1.f31803f = list;
                c7596h1.f31801L = 1;
                objM10069x = c3298b.m10069x(c7596h1);
                if (objM10069x == enumC9174a) {
                    return enumC9174a;
                }
            }
            this.f31870j = tufConfiguration;
            rekorConfig = tufConfiguration.getRekorConfig();
            if (rekorConfig == null && (dsseConfig = tufConfiguration.getDsseConfig()) != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!AbstractC12165o.m21648C((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                zIsEmpty = arrayList.isEmpty();
                tlogEndpoints = arrayList;
                if (zIsEmpty) {
                    tlogEndpoints = tufConfiguration.getTlogEndpoints();
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : tlogEndpoints) {
                    if (!AbstractC12165o.m21648C((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "Cannot restore transparency config: no tlog endpoints available", null);
                    return Boolean.FALSE;
                }
                try {
                    AbstractC11881t.m21259a(rekorConfig, dsseConfig, arrayList2, this.f31865e, this.f31866f);
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Restored transparency config from persisted Rekor and DSSE configuration");
                } catch (Exception e2) {
                    AbstractC2834b.m8480A("Failed to restore transparency config from persistence: ", e2.getMessage(), "TufUpdateRepositoryImpl", null);
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            }
            return Boolean.FALSE;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        list = c7596h1.f31803f;
        this = c7596h1.f31802e;
        AbstractC11267qe.m20542b(objM10069x);
        tufConfiguration = (TufConfiguration) objM10069x;
        if (tufConfiguration == null) {
            return Boolean.FALSE;
        }
        this.f31870j = tufConfiguration;
        rekorConfig = tufConfiguration.getRekorConfig();
        if (rekorConfig == null) {
            return Boolean.FALSE;
        }
        arrayList = new ArrayList();
        while (r7.hasNext()) {
            if (!AbstractC12165o.m21648C((String) obj)) {
                arrayList.add(obj);
            }
        }
        zIsEmpty = arrayList.isEmpty();
        tlogEndpoints = arrayList;
        if (zIsEmpty) {
            tlogEndpoints = tufConfiguration.getTlogEndpoints();
        }
        arrayList2 = new ArrayList();
        while (r8.hasNext()) {
            if (!AbstractC12165o.m21648C((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "Cannot restore transparency config: no tlog endpoints available", null);
            return Boolean.FALSE;
        }
        AbstractC11881t.m21259a(rekorConfig, dsseConfig, arrayList2, this.f31865e, this.f31866f);
        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Restored transparency config from persisted Rekor and DSSE configuration");
        return Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: n */
    public final Object m16129n(AbstractC9529c abstractC9529c) {
        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Clearing pending transparency config, in-memory cache, and staged updates after verification failure");
        this.f31873m = null;
        this.f31870j = null;
        this.f31871k = null;
        this.f31872l.set(false);
        Object objM10066r = this.f31863c.m10066r(abstractC9529c);
        return objM10066r == EnumC9174a.COROUTINE_SUSPENDED ? objM10066r : Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m16130o(AbstractC9529c abstractC9529c) {
        C7626u0 c7626u0;
        if (abstractC9529c instanceof C7626u0) {
            c7626u0 = (C7626u0) abstractC9529c;
            int i11 = c7626u0.f31972s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7626u0.f31972s = i11 - Integer.MIN_VALUE;
            } else {
                c7626u0 = new C7626u0(this, abstractC9529c);
            }
        } else {
            c7626u0 = new C7626u0(this, abstractC9529c);
        }
        Object obj = c7626u0.f31970e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7626u0.f31972s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Clearing local TUF state for config change / environment switch");
            this.f31873m = null;
            this.f31870j = null;
            this.f31871k = null;
            this.f31872l.set(false);
            C3298b c3298b = this.f31863c;
            c7626u0.f31972s = 1;
            if (c3298b.m10061j(c7626u0) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC12548o1.f46868a = null;
        AbstractC12476k1.f46784a = null;
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db A[Catch: Exception -> 0x0069, TRY_ENTER, TryCatch #0 {Exception -> 0x0069, blocks: (B:20:0x0064, B:46:0x00f5, B:47:0x00fa, B:41:0x00db, B:43:0x00e3), top: B:67:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[Catch: Exception -> 0x0069, TryCatch #0 {Exception -> 0x0069, blocks: (B:20:0x0064, B:46:0x00f5, B:47:0x00fa, B:41:0x00db, B:43:0x00e3), top: B:67:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0127, code lost:
    
        if (r2.m10068v(r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        if (r12.m10066r(r0) == r1) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, np.l1] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, np.l1] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.sec.spac.core.domain.model.tuf.TufConfiguration] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.sec.spac.core.domain.model.tuf.TufConfiguration] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, np.l1] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [np.l1] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.sec.spac.core.data.local.b] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, np.l1] */
    /* JADX WARN: Type inference failed for: r7v9, types: [np.l1] */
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
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16131p(AbstractC9529c abstractC9529c) {
        C7578b1 c7578b1;
        Exception exc;
        ?? r5;
        ?? r11;
        Exception e2;
        C7618q0 c7618q0;
        Object objM10069x;
        ?? r12;
        TufConfiguration tufConfiguration;
        TufConfiguration tufConfiguration2;
        ?? r13;
        TufConfiguration tufConfiguration3;
        TufConfiguration tufConfiguration4;
        boolean andSet;
        C3298b c3298b;
        ?? r14;
        TufConfiguration tufConfiguration5;
        ?? r15;
        TufConfiguration tufConfiguration6;
        if (abstractC9529c instanceof C7578b1) {
            c7578b1 = (C7578b1) abstractC9529c;
            int i11 = c7578b1.f31699M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7578b1.f31699M = i11 - Integer.MIN_VALUE;
            } else {
                c7578b1 = new C7578b1(this, abstractC9529c);
            }
        } else {
            c7578b1 = new C7578b1(this, abstractC9529c);
        }
        Object objM16121e = c7578b1.f31697H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r16 = c7578b1.f31699M;
        boolean z9 = true;
        try {
            switch (r16) {
                case 0:
                    AbstractC11267qe.m20542b(objM16121e);
                    c7618q0 = this.f31873m;
                    if (c7618q0 == null) {
                        AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "No pending transparency config to persist", null);
                        return Boolean.FALSE;
                    }
                    C3298b c3298b2 = this.f31863c;
                    c7578b1.f31700e = this;
                    c7578b1.f31701f = c7618q0;
                    c7578b1.f31699M = 1;
                    objM10069x = c3298b2.m10069x(c7578b1);
                    this = this;
                    if (objM10069x != enumC9174a) {
                        tufConfiguration = (TufConfiguration) objM10069x;
                        tufConfiguration2 = r12.f31870j;
                        RekorConfig rekorConfig = c7618q0.f31927a;
                        DsseConfig dsseConfig = c7618q0.f31928b;
                        c7578b1.f31700e = r12;
                        c7578b1.f31701f = tufConfiguration;
                        c7578b1.f31702s = tufConfiguration2;
                        c7578b1.f31699M = 2;
                        objM16121e = r12.m16121e(rekorConfig, dsseConfig, c7578b1);
                        if (objM16121e != enumC9174a) {
                            r13 = r12;
                            tufConfiguration3 = tufConfiguration2;
                            tufConfiguration4 = tufConfiguration;
                            if (!((Boolean) objM16121e).booleanValue()) {
                                AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to persist Rekor/DSSE config", null);
                                return Boolean.FALSE;
                            }
                            andSet = r13.f31872l.getAndSet(false);
                            r16 = tufConfiguration4;
                            r14 = r13;
                            this = tufConfiguration3;
                            if (andSet) {
                                c3298b = r13.f31863c;
                                c7578b1.f31700e = r13;
                                c7578b1.f31701f = tufConfiguration4;
                                c7578b1.f31702s = tufConfiguration3;
                                c7578b1.f31699M = 3;
                                tufConfiguration6 = tufConfiguration4;
                                r15 = r13;
                                tufConfiguration5 = tufConfiguration3;
                                if (c3298b.m10067t(c7578b1) == enumC9174a) {
                                }
                                AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Committed staged TUF updates after policy transparency verification");
                                r16 = tufConfiguration6;
                                r14 = r15;
                                this = tufConfiguration5;
                            }
                            r14.f31873m = null;
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Persisted applied transparency configuration to disk");
                            return Boolean.valueOf(z9);
                        }
                    }
                    return enumC9174a;
                case 1:
                    C7618q0 c7618q1 = (C7618q0) c7578b1.f31701f;
                    C7608l1 c7608l1 = (C7608l1) c7578b1.f31700e;
                    AbstractC11267qe.m20542b(objM16121e);
                    c7618q0 = c7618q1;
                    r12 = c7608l1;
                    objM10069x = objM16121e;
                    tufConfiguration = (TufConfiguration) objM10069x;
                    tufConfiguration2 = r12.f31870j;
                    RekorConfig rekorConfig2 = c7618q0.f31927a;
                    DsseConfig dsseConfig2 = c7618q0.f31928b;
                    c7578b1.f31700e = r12;
                    c7578b1.f31701f = tufConfiguration;
                    c7578b1.f31702s = tufConfiguration2;
                    c7578b1.f31699M = 2;
                    objM16121e = r12.m16121e(rekorConfig2, dsseConfig2, c7578b1);
                    if (objM16121e != enumC9174a) {
                        r13 = r12;
                        tufConfiguration3 = tufConfiguration2;
                        tufConfiguration4 = tufConfiguration;
                        if (!((Boolean) objM16121e).booleanValue()) {
                            AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to persist Rekor/DSSE config", null);
                            return Boolean.FALSE;
                        }
                        andSet = r13.f31872l.getAndSet(false);
                        r16 = tufConfiguration4;
                        r14 = r13;
                        this = tufConfiguration3;
                        if (andSet) {
                            c3298b = r13.f31863c;
                            c7578b1.f31700e = r13;
                            c7578b1.f31701f = tufConfiguration4;
                            c7578b1.f31702s = tufConfiguration3;
                            c7578b1.f31699M = 3;
                            tufConfiguration6 = tufConfiguration4;
                            r15 = r13;
                            tufConfiguration5 = tufConfiguration3;
                            if (c3298b.m10067t(c7578b1) == enumC9174a) {
                            }
                            AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Committed staged TUF updates after policy transparency verification");
                            r16 = tufConfiguration6;
                            r14 = r15;
                            this = tufConfiguration5;
                        }
                        r14.f31873m = null;
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Persisted applied transparency configuration to disk");
                        return Boolean.valueOf(z9);
                    }
                    return enumC9174a;
                case 2:
                    TufConfiguration tufConfiguration7 = (TufConfiguration) c7578b1.f31702s;
                    TufConfiguration tufConfiguration8 = (TufConfiguration) c7578b1.f31701f;
                    C7608l1 c7608l2 = (C7608l1) c7578b1.f31700e;
                    AbstractC11267qe.m20542b(objM16121e);
                    tufConfiguration4 = tufConfiguration8;
                    r13 = c7608l2;
                    tufConfiguration3 = tufConfiguration7;
                    if (!((Boolean) objM16121e).booleanValue()) {
                        AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to persist Rekor/DSSE config", null);
                        return Boolean.FALSE;
                    }
                    andSet = r13.f31872l.getAndSet(false);
                    r16 = tufConfiguration4;
                    r14 = r13;
                    this = tufConfiguration3;
                    if (andSet) {
                        c3298b = r13.f31863c;
                        c7578b1.f31700e = r13;
                        c7578b1.f31701f = tufConfiguration4;
                        c7578b1.f31702s = tufConfiguration3;
                        c7578b1.f31699M = 3;
                        tufConfiguration6 = tufConfiguration4;
                        r15 = r13;
                        tufConfiguration5 = tufConfiguration3;
                        if (c3298b.m10067t(c7578b1) == enumC9174a) {
                            return enumC9174a;
                        }
                        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Committed staged TUF updates after policy transparency verification");
                        r16 = tufConfiguration6;
                        r14 = r15;
                        this = tufConfiguration5;
                    }
                    r14.f31873m = null;
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Persisted applied transparency configuration to disk");
                    return Boolean.valueOf(z9);
                case 3:
                    TufConfiguration tufConfiguration9 = (TufConfiguration) c7578b1.f31702s;
                    TufConfiguration tufConfiguration10 = (TufConfiguration) c7578b1.f31701f;
                    C7608l1 c7608l3 = (C7608l1) c7578b1.f31700e;
                    AbstractC11267qe.m20542b(objM16121e);
                    tufConfiguration6 = tufConfiguration10;
                    r15 = c7608l3;
                    tufConfiguration5 = tufConfiguration9;
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Committed staged TUF updates after policy transparency verification");
                    r16 = tufConfiguration6;
                    r14 = r15;
                    this = tufConfiguration5;
                    r14.f31873m = null;
                    AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Persisted applied transparency configuration to disk");
                    return Boolean.valueOf(z9);
                case 4:
                    exc = (Exception) c7578b1.f31702s;
                    r11 = (TufConfiguration) c7578b1.f31701f;
                    r5 = (C7608l1) c7578b1.f31700e;
                    try {
                        AbstractC11267qe.m20542b(objM16121e);
                    } catch (Exception e11) {
                        e2 = e11;
                        AbstractC6317a.m14176t("Failed to rollback configuration on disk: ", e2.getMessage(), "TufUpdateRepositoryImpl", e2);
                    }
                    r5.f31870j = r11;
                    r5.f31873m = null;
                    r5.f31872l.set(false);
                    C3298b c3298b3 = r5.f31863c;
                    c7578b1.f31700e = exc;
                    c7578b1.f31701f = null;
                    c7578b1.f31702s = null;
                    c7578b1.f31699M = 6;
                    break;
                case 5:
                    exc = (Exception) c7578b1.f31702s;
                    r11 = (TufConfiguration) c7578b1.f31701f;
                    r5 = (C7608l1) c7578b1.f31700e;
                    AbstractC11267qe.m20542b(objM16121e);
                    r5.f31870j = r11;
                    r5.f31873m = null;
                    r5.f31872l.set(false);
                    C3298b c3298b4 = r5.f31863c;
                    c7578b1.f31700e = exc;
                    c7578b1.f31701f = null;
                    c7578b1.f31702s = null;
                    c7578b1.f31699M = 6;
                    break;
                case 6:
                    exc = (Exception) c7578b1.f31700e;
                    AbstractC11267qe.m20542b(objM16121e);
                    AbstractC12548o1.f46868a = null;
                    AbstractC12476k1.f46784a = null;
                    AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to commit staged TUF updates; rolled back configuration", exc);
                    z9 = false;
                    return Boolean.valueOf(z9);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e12) {
            ?? r17 = this;
            exc = e12;
            r5 = r14;
            try {
                if (r16 != 0) {
                    ?? r18 = r5.f31863c;
                    c7578b1.f31700e = r5;
                    c7578b1.f31701f = r17;
                    c7578b1.f31702s = exc;
                    c7578b1.f31699M = 4;
                    if (r18.m10063o(r16, c7578b1) != enumC9174a) {
                        r11 = r17;
                    }
                } else {
                    C3298b c3298b5 = r5.f31863c;
                    c7578b1.f31700e = r5;
                    c7578b1.f31701f = r17;
                    c7578b1.f31702s = exc;
                    c7578b1.f31699M = 5;
                }
            } catch (Exception e13) {
                r11 = r17;
                e2 = e13;
                AbstractC6317a.m14176t("Failed to rollback configuration on disk: ", e2.getMessage(), "TufUpdateRepositoryImpl", e2);
            }
            return enumC9174a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m16132q(AbstractC9529c abstractC9529c) {
        C7622s0 c7622s0;
        TufSignedMetadata tufSignedMetadataM10042C;
        if (abstractC9529c instanceof C7622s0) {
            c7622s0 = (C7622s0) abstractC9529c;
            int i11 = c7622s0.f31949L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7622s0.f31949L = i11 - Integer.MIN_VALUE;
            } else {
                c7622s0 = new C7622s0(this, abstractC9529c);
            }
        } else {
            c7622s0 = new C7622s0(this, abstractC9529c);
        }
        Object objM2355M = c7622s0.f31952s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7622s0.f31949L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            try {
                this.f31863c.getClass();
                tufSignedMetadataM10042C = C3298b.m10042C();
                C6819o0 c6819o0 = this.f31861a;
                c7622s0.f31950e = this;
                c7622s0.f31951f = tufSignedMetadataM10042C;
                c7622s0.f31949L = 1;
                c6819o0.getClass();
                C6237f c6237f = AbstractC0899k0.f3948a;
                objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new C6817n0(c6819o0, null), c7622s0);
                if (objM2355M == enumC9174a) {
                    return enumC9174a;
                }
            } catch (Exception e2) {
                AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to load trusted root: " + e2.getMessage(), null);
                return new TufBootstrapResult.TrustedRootLoadFailure(e2);
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TufSignedMetadata tufSignedMetadata = c7622s0.f31951f;
            C7608l1 c7608l1 = c7622s0.f31950e;
            AbstractC11267qe.m20542b(objM2355M);
            tufSignedMetadataM10042C = tufSignedMetadata;
            this = c7608l1;
        }
        TufConfigurationFetchResult tufConfigurationFetchResult = (TufConfigurationFetchResult) objM2355M;
        if (!(tufConfigurationFetchResult instanceof TufConfigurationFetchResult.Success)) {
            if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.NetworkFailure) {
                return new TufBootstrapResult.ConfigurationFetchFailure(((TufConfigurationFetchResult.NetworkFailure) tufConfigurationFetchResult).getCause());
            }
            if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.ParseFailure) {
                return new TufBootstrapResult.ConfigurationFetchFailure(((TufConfigurationFetchResult.ParseFailure) tufConfigurationFetchResult).getCause());
            }
            if (tufConfigurationFetchResult instanceof TufConfigurationFetchResult.UnknownFailure) {
                return new TufBootstrapResult.ConfigurationFetchFailure(((TufConfigurationFetchResult.UnknownFailure) tufConfigurationFetchResult).getCause());
            }
            throw new C0436e0(7);
        }
        TufConfigurationFetchResult.Success success = (TufConfigurationFetchResult.Success) tufConfigurationFetchResult;
        this.f31870j = success.getConfiguration();
        this.f31871k = tufSignedMetadataM10042C;
        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Bootstrap complete: TUF URL=" + success.getConfiguration().getTufRepositoryUrl());
        return new TufBootstrapResult.Success(success.getConfiguration(), tufSignedMetadataM10042C);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public final Object m16133r(AbstractC9529c abstractC9529c) {
        C7624t0 c7624t0;
        TufSignedMetadata tufSignedMetadataM10042C;
        Object objM10069x;
        if (abstractC9529c instanceof C7624t0) {
            c7624t0 = (C7624t0) abstractC9529c;
            int i11 = c7624t0.f31959L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7624t0.f31959L = i11 - Integer.MIN_VALUE;
            } else {
                c7624t0 = new C7624t0(this, abstractC9529c);
            }
        } else {
            c7624t0 = new C7624t0(this, abstractC9529c);
        }
        Object obj = c7624t0.f31962s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7624t0.f31959L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            try {
                this.f31863c.getClass();
                tufSignedMetadataM10042C = C3298b.m10042C();
                C3298b c3298b = this.f31863c;
                c7624t0.f31960e = this;
                c7624t0.f31961f = tufSignedMetadataM10042C;
                c7624t0.f31959L = 1;
                objM10069x = c3298b.m10069x(c7624t0);
                if (objM10069x == enumC9174a) {
                    return enumC9174a;
                }
            } catch (Exception e2) {
                AbstractC4012c.m11452d("TufUpdateRepositoryImpl", "Failed to load trusted root: " + e2.getMessage(), null);
                return new TufBootstrapResult.TrustedRootLoadFailure(e2);
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TufSignedMetadata tufSignedMetadata = c7624t0.f31961f;
            C7608l1 c7608l1 = c7624t0.f31960e;
            AbstractC11267qe.m20542b(obj);
            tufSignedMetadataM10042C = tufSignedMetadata;
            this = c7608l1;
            objM10069x = obj;
        }
        TufConfiguration tufConfiguration = (TufConfiguration) objM10069x;
        if (tufConfiguration == null) {
            return new TufBootstrapResult.ConfigurationFetchFailure(new IllegalStateException("No local TUF configuration available"));
        }
        this.f31870j = tufConfiguration;
        this.f31871k = tufSignedMetadataM10042C;
        AbstractC4012c.m11453e("TufUpdateRepositoryImpl", "Bootstrap from local complete: TUF URL=" + tufConfiguration.getTufRepositoryUrl());
        return new TufBootstrapResult.Success(tufConfiguration, tufSignedMetadataM10042C);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m16134s(AbstractC9529c abstractC9529c) {
        C7636z0 c7636z0;
        TufMetadataBundle tufMetadataBundle;
        List list;
        if (abstractC9529c instanceof C7636z0) {
            c7636z0 = (C7636z0) abstractC9529c;
            int i11 = c7636z0.f32045L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7636z0.f32045L = i11 - Integer.MIN_VALUE;
            } else {
                c7636z0 = new C7636z0(this, abstractC9529c);
            }
        } else {
            c7636z0 = new C7636z0(this, abstractC9529c);
        }
        Object objM10055d = c7636z0.f32048s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7636z0.f32045L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10055d);
            TufConfiguration tufConfiguration = this.f31870j;
            if (tufConfiguration == null) {
                AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "loadRestoredBundle failed: cachedConfiguration is null", null);
                return null;
            }
            C3298b c3298b = this.f31863c;
            c7636z0.f32046e = this;
            c7636z0.f32045L = 1;
            objM10055d = c3298b.m10055d(tufConfiguration, c7636z0);
            if (objM10055d != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c7636z0.f32046e;
            AbstractC11267qe.m20542b(objM10055d);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tufMetadataBundle = c7636z0.f32047f;
            AbstractC11267qe.m20542b(objM10055d);
        }
        list = (List) objM10055d;
        if (list == null) {
            return TufMetadataBundle.m10352b(tufMetadataBundle, list);
        }
        AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "loadRestoredBundle failed: loadPersistedTargets returned null", null);
        return null;
        TufMetadataBundle tufMetadataBundle2 = (TufMetadataBundle) objM10055d;
        if (tufMetadataBundle2 == null) {
            AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "loadRestoredBundle failed: loadMetadataBundle returned null", null);
            return null;
        }
        C3298b c3298b2 = this.f31863c;
        TufSignedMetadata targets = tufMetadataBundle2.getTargets();
        c7636z0.f32046e = this;
        c7636z0.f32047f = tufMetadataBundle2;
        c7636z0.f32045L = 2;
        Object objM10057f = c3298b2.m10057f(targets, c7636z0);
        if (objM10057f != enumC9174a) {
            objM10055d = objM10057f;
            tufMetadataBundle = tufMetadataBundle2;
            list = (List) objM10055d;
            if (list == null) {
                return TufMetadataBundle.m10352b(tufMetadataBundle, list);
            }
            AbstractC4012c.m11454f("TufUpdateRepositoryImpl", "loadRestoredBundle failed: loadPersistedTargets returned null", null);
            return null;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m16135t(AbstractC9529c abstractC9529c) {
        C7590f1 c7590f1;
        Object objM20541a;
        C7608l1 c7608l1;
        TufSignedMetadata tufSignedMetadata;
        TufMetadataBundle tufMetadataBundle;
        boolean z9;
        if (abstractC9529c instanceof C7590f1) {
            c7590f1 = (C7590f1) abstractC9529c;
            int i11 = c7590f1.f31771L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7590f1.f31771L = i11 - Integer.MIN_VALUE;
            } else {
                c7590f1 = new C7590f1(this, abstractC9529c);
            }
        } else {
            c7590f1 = new C7590f1(this, abstractC9529c);
        }
        Object objM10069x = c7590f1.f31774s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7590f1.f31771L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM10069x);
            C3298b c3298b = this.f31863c;
            c7590f1.f31772e = this;
            c7590f1.f31771L = 1;
            objM10069x = c3298b.m10069x(c7590f1);
            if (objM10069x != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = c7590f1.f31772e;
            AbstractC11267qe.m20542b(objM10069x);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tufSignedMetadata = c7590f1.f31773f;
            c7608l1 = c7590f1.f31772e;
            AbstractC11267qe.m20542b(objM10069x);
        }
        tufMetadataBundle = (TufMetadataBundle) objM10069x;
        if (tufMetadataBundle == null) {
            return Boolean.FALSE;
        }
        try {
            C10783l c10783l = c7608l1.f31869i;
            C7614o0 c7614o0 = new C7614o0(c7608l1, 1);
            c10783l.getClass();
            C10783l.m20118b(tufMetadataBundle, tufSignedMetadata, c7614o0);
            c7608l1.f31868h.getClass();
            z9 = C10785n.m20130a(tufMetadataBundle) instanceof TufTargetVerificationResult.Success;
        } catch (Exception e2) {
            AbstractC2834b.m8480A("Local TUF restore (no transparency apply) verification failed: ", e2.getMessage(), "TufUpdateRepositoryImpl", null);
            z9 = false;
        }
        return Boolean.valueOf(z9);
        TufConfiguration tufConfiguration = (TufConfiguration) objM10069x;
        if (tufConfiguration == null) {
            return Boolean.FALSE;
        }
        this.f31870j = tufConfiguration;
        TufSignedMetadata tufSignedMetadata2 = this.f31871k;
        if (tufSignedMetadata2 == null) {
            try {
                this.f31863c.getClass();
                objM20541a = C3298b.m10042C();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            tufSignedMetadata2 = (TufSignedMetadata) objM20541a;
            if (tufSignedMetadata2 == null) {
                return Boolean.FALSE;
            }
        }
        this.f31871k = tufSignedMetadata2;
        c7590f1.f31772e = this;
        c7590f1.f31773f = tufSignedMetadata2;
        c7590f1.f31771L = 2;
        Object objM16134s = this.m16134s(c7590f1);
        if (objM16134s != enumC9174a) {
            c7608l1 = this;
            tufSignedMetadata = tufSignedMetadata2;
            objM10069x = objM16134s;
            tufMetadataBundle = (TufMetadataBundle) objM10069x;
            if (tufMetadataBundle == null) {
                return Boolean.FALSE;
            }
            C10783l c10783l2 = c7608l1.f31869i;
            C7614o0 c7614o1 = new C7614o0(c7608l1, 1);
            c10783l2.getClass();
            C10783l.m20118b(tufMetadataBundle, tufSignedMetadata, c7614o1);
            c7608l1.f31868h.getClass();
            z9 = C10785n.m20130a(tufMetadataBundle) instanceof TufTargetVerificationResult.Success;
            return Boolean.valueOf(z9);
        }
        return enumC9174a;
    }
}
