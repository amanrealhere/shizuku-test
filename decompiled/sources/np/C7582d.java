package np;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import com.sec.spac.core.domain.model.Attestation;
import com.sec.spac.core.domain.model.AttestationBundle;
import com.sec.spac.core.domain.model.InclusionProofData;
import com.sec.spac.core.domain.model.TransparencyProof;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import jp.AbstractC6180a;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p035bp.C1187d;
import p099dq.AbstractC4012c;
import p321nd.C7539a;
import p376pp.C8243b;
import p401qp.C8604a;
import p403qr.C8642l;
import p461tq.C9833f0;
import p474u9.AbstractC10296w6;
import p522w9.AbstractC11267qe;
import p554xk.C12033a;
import p559xq.AbstractC12075o;
import p559xq.C12069i;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12345cd;
import p578y9.AbstractC12363dd;
import p593yq.C12832l;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: np.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7582d {

    /* JADX INFO: renamed from: a */
    public final C7539a f31719a;

    /* JADX INFO: renamed from: b */
    public final C8642l f31720b;

    public C7582d(C7539a c7539a, C8642l attestationLocalDataSource) {
        AbstractC6405j.m14278f(attestationLocalDataSource, "attestationLocalDataSource");
        this.f31719a = c7539a;
        this.f31720b = attestationLocalDataSource;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: a */
    public final Object m16102a(String str, AttestationModel attestationModel, long j11, C8604a c8604a, AbstractC9529c abstractC9529c) {
        C7579c c7579c;
        AttestationModel attestationModel2;
        Object obj;
        String str2;
        AttestationModel attestationModel3;
        C7582d c7582d = this;
        if (abstractC9529c instanceof C7579c) {
            c7579c = (C7579c) abstractC9529c;
            int i11 = c7579c.f31705M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7579c.f31705M = i11 - Integer.MIN_VALUE;
            } else {
                c7579c = new C7579c(c7582d, abstractC9529c);
            }
        } else {
            c7579c = new C7579c(c7582d, abstractC9529c);
        }
        C7579c c7579c2 = c7579c;
        Object objM17785E = c7579c2.f31703H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7579c2.f31705M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM17785E);
                try {
                    C8642l c8642l = c7582d.f31720b;
                    String keyId = attestationModel.getKeyId();
                    c8604a.getClass();
                    c7579c2.f31706e = c7582d;
                    c7579c2.f31707f = str;
                    c7579c2.f31708s = attestationModel;
                    c7579c2.f31705M = 1;
                    Object objM17792L = c8642l.m17792L(str, keyId, j11, 16, 600L, 1800L, c7579c2);
                    if (objM17792L != enumC9174a) {
                        attestationModel2 = attestationModel;
                        obj = objM17792L;
                        str2 = str;
                    }
                    return enumC9174a;
                } catch (Exception e2) {
                    e = e2;
                    attestationModel2 = attestationModel;
                    AbstractC4012c.m11452d("AttestationRepositoryImpl", "Reuse reservation failed for keyId=" + attestationModel2.getKeyId() + "; sending no hint", e);
                    return Boolean.FALSE;
                }
            }
            if (i12 == 1) {
                attestationModel2 = c7579c2.f31708s;
                String str3 = c7579c2.f31707f;
                C7582d c7582d2 = (C7582d) c7579c2.f31706e;
                try {
                    AbstractC11267qe.m20542b(objM17785E);
                    str2 = str3;
                    c7582d = c7582d2;
                    obj = objM17785E;
                } catch (Exception e11) {
                    e = e11;
                    AbstractC4012c.m11452d("AttestationRepositoryImpl", "Reuse reservation failed for keyId=" + attestationModel2.getKeyId() + "; sending no hint", e);
                    return Boolean.FALSE;
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                attestationModel3 = (AttestationModel) c7579c2.f31706e;
                AbstractC11267qe.m20542b(objM17785E);
            }
            int iIntValue = ((Number) objM17785E).intValue();
            AbstractC4012c.m11453e("AttestationRepositoryImpl", "Reuse budget spent before reservation: keyId=" + attestationModel3.getKeyId() + ", deleted=" + iIntValue);
            return Boolean.FALSE;
            if (((Number) obj).intValue() != 0) {
                return Boolean.TRUE;
            }
            C8642l c8642l2 = c7582d.f31720b;
            String keyId2 = attestationModel2.getKeyId();
            c7579c2.f31706e = attestationModel2;
            c7579c2.f31707f = null;
            c7579c2.f31708s = null;
            c7579c2.f31705M = 2;
            objM17785E = c8642l2.m17785E(str2, keyId2, c7579c2);
            if (objM17785E != enumC9174a) {
                attestationModel3 = attestationModel2;
                int iIntValue2 = ((Number) objM17785E).intValue();
                AbstractC4012c.m11453e("AttestationRepositoryImpl", "Reuse budget spent before reservation: keyId=" + attestationModel3.getKeyId() + ", deleted=" + iIntValue2);
                return Boolean.FALSE;
            }
            return enumC9174a;
        } catch (CancellationException e12) {
            throw e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0327  */
    /* JADX WARN: Code duplicated, block: B:103:0x032e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0331  */
    /* JADX WARN: Code duplicated, block: B:106:0x033a  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0159  */
    /* JADX WARN: Code duplicated, block: B:40:0x0171  */
    /* JADX WARN: Code duplicated, block: B:43:0x017e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0182  */
    /* JADX WARN: Code duplicated, block: B:46:0x0186  */
    /* JADX WARN: Code duplicated, block: B:48:0x018b  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fa A[LOOP:2: B:62:0x01f4->B:64:0x01fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0253  */
    /* JADX WARN: Code duplicated, block: B:70:0x025b  */
    /* JADX WARN: Code duplicated, block: B:72:0x027a  */
    /* JADX WARN: Code duplicated, block: B:73:0x027f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0293  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b1 A[PHI: r0 r1 r2 r4 r5 r6 r7 r10 r13
      0x02b1: PHI (r0v25 int) = (r0v17 int), (r0v26 int) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r1v30 java.lang.String) = (r1v26 java.lang.String), (r1v35 java.lang.String) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r2v30 java.lang.String) = (r2v26 java.lang.String), (r2v33 java.lang.String) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r4v41 java.lang.Object) = (r4v29 java.lang.Object), (r4v49 java.lang.Object) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r5v15 int) = (r5v10 int), (r5v19 int) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r6v30 ??) = (r6v37 ??), (r6v35 ??) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r7v8 java.lang.String) = (r7v3 java.lang.String), (r7v9 java.lang.String) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r10v16 np.b) = (r10v9 np.b), (r10v0 np.b) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x02b1: PHI (r13v14 java.lang.String) = (r13v11 java.lang.String), (r13v15 java.lang.String) binds: [B:78:0x02ad, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:83:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0304  */
    /* JADX WARN: Code duplicated, block: B:95:0x0319  */
    /* JADX WARN: Code duplicated, block: B:98:0x0324  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.sec.spac.core.data.local.db.model.AttestationModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, np.d] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r2v25, types: [com.sec.spac.core.data.local.db.model.AttestationModel] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, np.d] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object, np.d] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Object, np.d] */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.sec.spac.core.data.local.db.model.AttestationModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: b */
    public final Object m16103b(String str, AbstractC9529c abstractC9529c) {
        C7576b c7576b;
        List list;
        C8604a c8604a;
        String str2;
        String str3;
        String str4;
        int i11;
        Instant instant;
        int i12;
        String str5;
        Instant instant2;
        C8604a c8604a2;
        ?? r5;
        int i13;
        ?? r11;
        int i14;
        ?? r12;
        ?? r13;
        ?? r14;
        Instant instant3;
        String str6;
        ?? r1;
        ?? r15;
        ?? r16;
        String str7;
        int i15;
        ?? r17;
        int i16;
        ?? r18;
        ?? r19;
        List list2;
        ?? r20;
        ?? r21;
        List<AttestationModel> list3;
        ?? r22;
        String str8;
        String str9;
        String str10;
        int i17;
        Object objM16104c;
        ArrayList<Attestation> arrayList;
        ArrayList arrayList2;
        String str11;
        byte[] keyId;
        ?? r23;
        List list4;
        ArrayList arrayList3;
        List<Attestation> list5;
        C8642l c8642l;
        ArrayList arrayList4;
        List list6;
        TransparencyProof transparencyProof;
        String strM10231a;
        String strM19052d;
        InclusionProofData inclusionProofDataM10320d;
        C7582d c7582d = this;
        String str12 = str;
        if (abstractC9529c instanceof C7576b) {
            c7576b = (C7576b) abstractC9529c;
            int i18 = c7576b.f31687X;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                c7576b.f31687X = i18 - Integer.MIN_VALUE;
            } else {
                c7576b = new C7576b(c7582d, abstractC9529c);
            }
        } else {
            c7576b = new C7576b(c7582d, abstractC9529c);
        }
        C7576b c7576b2 = c7576b;
        Object objM16102a = c7576b2.f31685M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        switch (c7576b2.f31687X) {
            case 0:
                AbstractC11267qe.m20542b(objM16102a);
                try {
                    C12832l c12832l = C12832l.f47463a;
                    C1187d c1187dM21514f = C12832l.m22330z().m21514f();
                    list = c1187dM21514f != null ? c1187dM21514f.f5056h : null;
                    break;
                } catch (Exception unused) {
                }
                if (AbstractC12165o.m21648C(str12) || !(list == null || list.contains(str12))) {
                    throw new C8243b(AbstractC2834b.m8493j("Model '", str12, "' is not configured"), 2, (byte) 0);
                }
                Instant instant4 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).toInstant();
                C12069i c12069i = AbstractC12075o.f45965a;
                C8604a c8604a3 = new C8604a();
                long epochSecond = instant4.getEpochSecond();
                c7576b2.f31688e = c7582d;
                c7576b2.f31689f = str12;
                c7576b2.f31690s = instant4;
                c7576b2.f31683H = c8604a3;
                c7576b2.f31684L = 3;
                c7576b2.f31687X = 1;
                c8604a = c8604a3;
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                str4 = "bytes";
                i11 = 3;
                Object objM17803v = c7582d.f31720b.m17803v(epochSecond, 16, 600L, 1800L, c7576b2);
                c7576b2 = c7576b2;
                if (objM17803v != enumC9174a) {
                    instant = instant4;
                    i12 = 3;
                    str5 = str12;
                    instant2 = instant;
                    c8604a2 = c8604a;
                    r5 = c7582d;
                    i13 = i12;
                    r11 = str3;
                    if (r11 != 0) {
                        long epochSecond2 = instant2.getEpochSecond();
                        c7576b2.f31688e = r5;
                        c7576b2.f31689f = str5;
                        c7576b2.f31690s = instant2;
                        c7576b2.f31683H = r11;
                        c7576b2.f31684L = i13;
                        c7576b2.f31687X = i11;
                        objM16102a = r5.m16102a(str5, r11, epochSecond2, c8604a2, c7576b2);
                        if (objM16102a != enumC9174a) {
                            r13 = r5;
                            r14 = r11;
                            instant3 = instant2;
                            str6 = str5;
                            i14 = i13;
                            if (((Boolean) objM16102a).booleanValue()) {
                                instant2 = instant3;
                                str5 = str6;
                                r1 = r14;
                                r15 = r13;
                            } else {
                                instant2 = instant3;
                                str5 = str6;
                                r12 = r13;
                                r1 = str3;
                                r15 = r12;
                            }
                            if (r1 != 0) {
                                C8642l c8642l2 = r15.f31720b;
                                long epochSecond3 = instant2.getEpochSecond();
                                String nodeId = r1.getNodeId();
                                c7576b2.f31688e = r15;
                                c7576b2.f31689f = str5;
                                c7576b2.f31690s = r1;
                                c7576b2.f31683H = str3;
                                c7576b2.f31684L = i14;
                                c7576b2.f31687X = 4;
                                i16 = i14;
                                objM16102a = c8642l2.m17807z(str5, epochSecond3, nodeId, i16, c7576b2);
                                if (objM16102a != enumC9174a) {
                                    r18 = r1;
                                    str7 = str5;
                                    i15 = i16;
                                    r19 = r15;
                                    list2 = (List) objM16102a;
                                    r21 = r18;
                                    r20 = r19;
                                    list3 = list2;
                                    r22 = r21;
                                    str8 = str7;
                                    if (!list3.isEmpty()) {
                                        C13107k c13107k = AbstractC6180a.f27497a;
                                        arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                        for (AttestationModel model : list3) {
                                            AbstractC6405j.m14278f(model, "model");
                                            byte[] bArrM21878a = AbstractC12345cd.m21878a(model.getNodeId());
                                            String model2 = model.getModel();
                                            String data = model.getBundle();
                                            AbstractC6405j.m14278f(data, "data");
                                            Object objM22571d = AbstractC6180a.f27497a.m22571d(data, AttestationBundle.class);
                                            AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
                                            arrayList.add(new Attestation(bArrM21878a, model2, (AttestationBundle) objM22571d, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                        }
                                        arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                        for (Attestation attestationM10200a : arrayList) {
                                            if (r22 != 0) {
                                                keyId = attestationM10200a.getKeyId();
                                                str11 = str4;
                                                AbstractC6405j.m14278f(keyId, str11);
                                                if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                    attestationM10200a = Attestation.m10200a(attestationM10200a);
                                                }
                                            } else {
                                                str11 = str4;
                                            }
                                            arrayList2.add(attestationM10200a);
                                            str4 = str11;
                                        }
                                        AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                        return arrayList2;
                                    }
                                    str9 = str4;
                                    str10 = str2;
                                    i17 = 10;
                                    AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                    c7576b2.f31688e = r20;
                                    c7576b2.f31689f = str8;
                                    c7576b2.f31690s = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 6;
                                    objM16104c = r20.m16104c(str8, c7576b2);
                                    r23 = r20;
                                    if (objM16104c != enumC9174a) {
                                        list4 = (List) objM16104c;
                                        r23.getClass();
                                        if (list4.isEmpty()) {
                                            list5 = C7339v.f30921a;
                                        } else {
                                            arrayList3 = new ArrayList();
                                            for (Object obj : list4) {
                                                if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                    arrayList3.add(obj);
                                                }
                                            }
                                            list5 = arrayList3;
                                        }
                                        AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                        c8642l = r23.f31720b;
                                        C13107k c13107k2 = AbstractC6180a.f27497a;
                                        arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                        for (Attestation attestation : list5) {
                                            AbstractC6405j.m14278f(attestation, "attestation");
                                            transparencyProof = attestation.getBundle().getTransparencyProof();
                                            if (transparencyProof != null || (inclusionProofDataM10320d = transparencyProof.getInclusionProof()) == null) {
                                                strM10231a = str3;
                                            } else {
                                                strM10231a = inclusionProofDataM10320d.getCheckpoint();
                                            }
                                            if (strM10231a == null) {
                                                strM19052d = str3;
                                            } else {
                                                if (AbstractC12165o.m21648C(strM10231a)) {
                                                    strM10231a = str3;
                                                }
                                                if (strM10231a != null) {
                                                    C9833f0 c9833f0 = C9833f0.f40334a;
                                                    strM19052d = C9833f0.m19052d(strM10231a);
                                                } else {
                                                    strM19052d = str3;
                                                }
                                            }
                                            byte[] nodeId2 = attestation.getNodeId();
                                            AbstractC6405j.m14278f(nodeId2, str9);
                                            String strM15670D = AbstractC7329l.m15670D(nodeId2, "", new C12033a(2), 30);
                                            String model3 = attestation.getModel();
                                            AttestationBundle bundle = attestation.getBundle();
                                            AbstractC6405j.m14278f(bundle, "bundle");
                                            String strM22577j = AbstractC6180a.f27497a.m22577j(bundle);
                                            AbstractC6405j.m14277e(strM22577j, "toJson(...)");
                                            byte[] keyId2 = attestation.getKeyId();
                                            AbstractC6405j.m14278f(keyId2, str9);
                                            arrayList4.add(new AttestationModel(strM15670D, model3, strM22577j, AbstractC7329l.m15670D(keyId2, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                        }
                                        c7576b2.f31688e = list5;
                                        c7576b2.f31689f = str3;
                                        c7576b2.f31684L = i15;
                                        c7576b2.f31687X = 7;
                                        if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                            list6 = list5;
                                            return AbstractC7332o.m15755q0(list6, i15);
                                        }
                                    }
                                }
                            } else {
                                C8642l c8642l3 = r15.f31720b;
                                long epochSecond4 = instant2.getEpochSecond();
                                c7576b2.f31688e = r15;
                                c7576b2.f31689f = str5;
                                c7576b2.f31690s = r1;
                                c7576b2.f31683H = str3;
                                c7576b2.f31684L = i14;
                                c7576b2.f31687X = 5;
                                objM16102a = c8642l3.m17806y(str5, epochSecond4, i14, c7576b2);
                                if (objM16102a != enumC9174a) {
                                    r16 = r1;
                                    str7 = str5;
                                    i15 = i14;
                                    r17 = r15;
                                    list2 = (List) objM16102a;
                                    r21 = r16;
                                    r20 = r17;
                                    list3 = list2;
                                    r22 = r21;
                                    str8 = str7;
                                    if (!list3.isEmpty()) {
                                        C13107k c13107k3 = AbstractC6180a.f27497a;
                                        arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                        while (r3.hasNext()) {
                                            AbstractC6405j.m14278f(model, "model");
                                            byte[] bArrM21878a2 = AbstractC12345cd.m21878a(model.getNodeId());
                                            String model4 = model.getModel();
                                            String data2 = model.getBundle();
                                            AbstractC6405j.m14278f(data2, "data");
                                            Object objM22571d2 = AbstractC6180a.f27497a.m22571d(data2, AttestationBundle.class);
                                            AbstractC6405j.m14277e(objM22571d2, "fromJson(...)");
                                            arrayList.add(new Attestation(bArrM21878a2, model4, (AttestationBundle) objM22571d2, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                        }
                                        arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                        while (r0.hasNext()) {
                                            if (r22 != 0) {
                                                keyId = attestationM10200a.getKeyId();
                                                str11 = str4;
                                                AbstractC6405j.m14278f(keyId, str11);
                                                if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                    attestationM10200a = Attestation.m10200a(attestationM10200a);
                                                }
                                            } else {
                                                str11 = str4;
                                            }
                                            arrayList2.add(attestationM10200a);
                                            str4 = str11;
                                        }
                                        AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                        return arrayList2;
                                    }
                                    str9 = str4;
                                    str10 = str2;
                                    i17 = 10;
                                    AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                    c7576b2.f31688e = r20;
                                    c7576b2.f31689f = str8;
                                    c7576b2.f31690s = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 6;
                                    objM16104c = r20.m16104c(str8, c7576b2);
                                    r23 = r20;
                                    if (objM16104c != enumC9174a) {
                                        list4 = (List) objM16104c;
                                        r23.getClass();
                                        if (list4.isEmpty()) {
                                            list5 = C7339v.f30921a;
                                        } else {
                                            arrayList3 = new ArrayList();
                                            while (r4.hasNext()) {
                                                if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                    arrayList3.add(obj);
                                                }
                                            }
                                            list5 = arrayList3;
                                        }
                                        AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                        c8642l = r23.f31720b;
                                        C13107k c13107k4 = AbstractC6180a.f27497a;
                                        arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                        while (r5.hasNext()) {
                                            AbstractC6405j.m14278f(attestation, "attestation");
                                            transparencyProof = attestation.getBundle().getTransparencyProof();
                                            if (transparencyProof != null) {
                                                strM10231a = str3;
                                            } else {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a == null) {
                                                strM19052d = str3;
                                            } else {
                                                if (AbstractC12165o.m21648C(strM10231a)) {
                                                    strM10231a = str3;
                                                }
                                                if (strM10231a != null) {
                                                    C9833f0 c9833f1 = C9833f0.f40334a;
                                                    strM19052d = C9833f0.m19052d(strM10231a);
                                                } else {
                                                    strM19052d = str3;
                                                }
                                            }
                                            byte[] nodeId3 = attestation.getNodeId();
                                            AbstractC6405j.m14278f(nodeId3, str9);
                                            String strM15670D2 = AbstractC7329l.m15670D(nodeId3, "", new C12033a(2), 30);
                                            String model5 = attestation.getModel();
                                            AttestationBundle bundle2 = attestation.getBundle();
                                            AbstractC6405j.m14278f(bundle2, "bundle");
                                            String strM22577j2 = AbstractC6180a.f27497a.m22577j(bundle2);
                                            AbstractC6405j.m14277e(strM22577j2, "toJson(...)");
                                            byte[] keyId3 = attestation.getKeyId();
                                            AbstractC6405j.m14278f(keyId3, str9);
                                            arrayList4.add(new AttestationModel(strM15670D2, model5, strM22577j2, AbstractC7329l.m15670D(keyId3, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                        }
                                        c7576b2.f31688e = list5;
                                        c7576b2.f31689f = str3;
                                        c7576b2.f31684L = i15;
                                        c7576b2.f31687X = 7;
                                        if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                            list6 = list5;
                                            return AbstractC7332o.m15755q0(list6, i15);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i14 = i13;
                        r12 = r5;
                        r1 = str3;
                        r15 = r12;
                        if (r1 != 0) {
                            C8642l c8642l4 = r15.f31720b;
                            long epochSecond5 = instant2.getEpochSecond();
                            String nodeId4 = r1.getNodeId();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 4;
                            i16 = i14;
                            objM16102a = c8642l4.m17807z(str5, epochSecond5, nodeId4, i16, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r18 = r1;
                                str7 = str5;
                                i15 = i16;
                                r19 = r15;
                                list2 = (List) objM16102a;
                                r21 = r18;
                                r20 = r19;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k5 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a3 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model6 = model.getModel();
                                        String data3 = model.getBundle();
                                        AbstractC6405j.m14278f(data3, "data");
                                        Object objM22571d3 = AbstractC6180a.f27497a.m22571d(data3, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d3, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a3, model6, (AttestationBundle) objM22571d3, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k6 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f2 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId5 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId5, str9);
                                        String strM15670D3 = AbstractC7329l.m15670D(nodeId5, "", new C12033a(2), 30);
                                        String model7 = attestation.getModel();
                                        AttestationBundle bundle3 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle3, "bundle");
                                        String strM22577j3 = AbstractC6180a.f27497a.m22577j(bundle3);
                                        AbstractC6405j.m14277e(strM22577j3, "toJson(...)");
                                        byte[] keyId4 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId4, str9);
                                        arrayList4.add(new AttestationModel(strM15670D3, model7, strM22577j3, AbstractC7329l.m15670D(keyId4, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        } else {
                            C8642l c8642l5 = r15.f31720b;
                            long epochSecond6 = instant2.getEpochSecond();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 5;
                            objM16102a = c8642l5.m17806y(str5, epochSecond6, i14, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r16 = r1;
                                str7 = str5;
                                i15 = i14;
                                r17 = r15;
                                list2 = (List) objM16102a;
                                r21 = r16;
                                r20 = r17;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k7 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a4 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model8 = model.getModel();
                                        String data4 = model.getBundle();
                                        AbstractC6405j.m14278f(data4, "data");
                                        Object objM22571d4 = AbstractC6180a.f27497a.m22571d(data4, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d4, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a4, model8, (AttestationBundle) objM22571d4, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k8 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f3 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId6 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId6, str9);
                                        String strM15670D4 = AbstractC7329l.m15670D(nodeId6, "", new C12033a(2), 30);
                                        String model9 = attestation.getModel();
                                        AttestationBundle bundle4 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle4, "bundle");
                                        String strM22577j4 = AbstractC6180a.f27497a.m22577j(bundle4);
                                        AbstractC6405j.m14277e(strM22577j4, "toJson(...)");
                                        byte[] keyId5 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId5, str9);
                                        arrayList4.add(new AttestationModel(strM15670D4, model9, strM22577j4, AbstractC7329l.m15670D(keyId5, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 1:
                int i19 = c7576b2.f31684L;
                C8604a c8604a4 = (C8604a) c7576b2.f31683H;
                instant = (Instant) c7576b2.f31690s;
                String str13 = c7576b2.f31689f;
                C7582d c7582d2 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                c8604a = c8604a4;
                str4 = "bytes";
                i11 = 3;
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                str12 = str13;
                i12 = i19;
                c7582d = c7582d2;
                str5 = str12;
                instant2 = instant;
                c8604a2 = c8604a;
                r5 = c7582d;
                i13 = i12;
                r11 = str3;
                if (r11 != 0) {
                    long epochSecond7 = instant2.getEpochSecond();
                    c7576b2.f31688e = r5;
                    c7576b2.f31689f = str5;
                    c7576b2.f31690s = instant2;
                    c7576b2.f31683H = r11;
                    c7576b2.f31684L = i13;
                    c7576b2.f31687X = i11;
                    objM16102a = r5.m16102a(str5, r11, epochSecond7, c8604a2, c7576b2);
                    if (objM16102a != enumC9174a) {
                        r13 = r5;
                        r14 = r11;
                        instant3 = instant2;
                        str6 = str5;
                        i14 = i13;
                        if (((Boolean) objM16102a).booleanValue()) {
                            instant2 = instant3;
                            str5 = str6;
                            r1 = r14;
                            r15 = r13;
                        } else {
                            instant2 = instant3;
                            str5 = str6;
                            r12 = r13;
                            r1 = str3;
                            r15 = r12;
                        }
                        if (r1 != 0) {
                            C8642l c8642l6 = r15.f31720b;
                            long epochSecond8 = instant2.getEpochSecond();
                            String nodeId7 = r1.getNodeId();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 4;
                            i16 = i14;
                            objM16102a = c8642l6.m17807z(str5, epochSecond8, nodeId7, i16, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r18 = r1;
                                str7 = str5;
                                i15 = i16;
                                r19 = r15;
                                list2 = (List) objM16102a;
                                r21 = r18;
                                r20 = r19;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k9 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a5 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model10 = model.getModel();
                                        String data5 = model.getBundle();
                                        AbstractC6405j.m14278f(data5, "data");
                                        Object objM22571d5 = AbstractC6180a.f27497a.m22571d(data5, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d5, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a5, model10, (AttestationBundle) objM22571d5, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k10 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f4 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId8 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId8, str9);
                                        String strM15670D5 = AbstractC7329l.m15670D(nodeId8, "", new C12033a(2), 30);
                                        String model11 = attestation.getModel();
                                        AttestationBundle bundle5 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle5, "bundle");
                                        String strM22577j5 = AbstractC6180a.f27497a.m22577j(bundle5);
                                        AbstractC6405j.m14277e(strM22577j5, "toJson(...)");
                                        byte[] keyId6 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId6, str9);
                                        arrayList4.add(new AttestationModel(strM15670D5, model11, strM22577j5, AbstractC7329l.m15670D(keyId6, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        } else {
                            C8642l c8642l7 = r15.f31720b;
                            long epochSecond9 = instant2.getEpochSecond();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 5;
                            objM16102a = c8642l7.m17806y(str5, epochSecond9, i14, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r16 = r1;
                                str7 = str5;
                                i15 = i14;
                                r17 = r15;
                                list2 = (List) objM16102a;
                                r21 = r16;
                                r20 = r17;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k11 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a6 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model12 = model.getModel();
                                        String data6 = model.getBundle();
                                        AbstractC6405j.m14278f(data6, "data");
                                        Object objM22571d6 = AbstractC6180a.f27497a.m22571d(data6, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d6, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a6, model12, (AttestationBundle) objM22571d6, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k12 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f5 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId9 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId9, str9);
                                        String strM15670D6 = AbstractC7329l.m15670D(nodeId9, "", new C12033a(2), 30);
                                        String model13 = attestation.getModel();
                                        AttestationBundle bundle6 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle6, "bundle");
                                        String strM22577j6 = AbstractC6180a.f27497a.m22577j(bundle6);
                                        AbstractC6405j.m14277e(strM22577j6, "toJson(...)");
                                        byte[] keyId7 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId7, str9);
                                        arrayList4.add(new AttestationModel(strM15670D6, model13, strM22577j6, AbstractC7329l.m15670D(keyId7, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i14 = i13;
                    r12 = r5;
                    r1 = str3;
                    r15 = r12;
                    if (r1 != 0) {
                        C8642l c8642l8 = r15.f31720b;
                        long epochSecond10 = instant2.getEpochSecond();
                        String nodeId10 = r1.getNodeId();
                        c7576b2.f31688e = r15;
                        c7576b2.f31689f = str5;
                        c7576b2.f31690s = r1;
                        c7576b2.f31683H = str3;
                        c7576b2.f31684L = i14;
                        c7576b2.f31687X = 4;
                        i16 = i14;
                        objM16102a = c8642l8.m17807z(str5, epochSecond10, nodeId10, i16, c7576b2);
                        if (objM16102a != enumC9174a) {
                            r18 = r1;
                            str7 = str5;
                            i15 = i16;
                            r19 = r15;
                            list2 = (List) objM16102a;
                            r21 = r18;
                            r20 = r19;
                            list3 = list2;
                            r22 = r21;
                            str8 = str7;
                            if (!list3.isEmpty()) {
                                C13107k c13107k13 = AbstractC6180a.f27497a;
                                arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                while (r3.hasNext()) {
                                    AbstractC6405j.m14278f(model, "model");
                                    byte[] bArrM21878a7 = AbstractC12345cd.m21878a(model.getNodeId());
                                    String model14 = model.getModel();
                                    String data7 = model.getBundle();
                                    AbstractC6405j.m14278f(data7, "data");
                                    Object objM22571d7 = AbstractC6180a.f27497a.m22571d(data7, AttestationBundle.class);
                                    AbstractC6405j.m14277e(objM22571d7, "fromJson(...)");
                                    arrayList.add(new Attestation(bArrM21878a7, model14, (AttestationBundle) objM22571d7, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                }
                                arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                while (r0.hasNext()) {
                                    if (r22 != 0) {
                                        keyId = attestationM10200a.getKeyId();
                                        str11 = str4;
                                        AbstractC6405j.m14278f(keyId, str11);
                                        if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                            attestationM10200a = Attestation.m10200a(attestationM10200a);
                                        }
                                    } else {
                                        str11 = str4;
                                    }
                                    arrayList2.add(attestationM10200a);
                                    str4 = str11;
                                }
                                AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                return arrayList2;
                            }
                            str9 = str4;
                            str10 = str2;
                            i17 = 10;
                            AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                            c7576b2.f31688e = r20;
                            c7576b2.f31689f = str8;
                            c7576b2.f31690s = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 6;
                            objM16104c = r20.m16104c(str8, c7576b2);
                            r23 = r20;
                            if (objM16104c != enumC9174a) {
                                list4 = (List) objM16104c;
                                r23.getClass();
                                if (list4.isEmpty()) {
                                    list5 = C7339v.f30921a;
                                } else {
                                    arrayList3 = new ArrayList();
                                    while (r4.hasNext()) {
                                        if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    list5 = arrayList3;
                                }
                                AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                c8642l = r23.f31720b;
                                C13107k c13107k14 = AbstractC6180a.f27497a;
                                arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                while (r5.hasNext()) {
                                    AbstractC6405j.m14278f(attestation, "attestation");
                                    transparencyProof = attestation.getBundle().getTransparencyProof();
                                    if (transparencyProof != null) {
                                        strM10231a = str3;
                                    } else {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a == null) {
                                        strM19052d = str3;
                                    } else {
                                        if (AbstractC12165o.m21648C(strM10231a)) {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a != null) {
                                            C9833f0 c9833f6 = C9833f0.f40334a;
                                            strM19052d = C9833f0.m19052d(strM10231a);
                                        } else {
                                            strM19052d = str3;
                                        }
                                    }
                                    byte[] nodeId11 = attestation.getNodeId();
                                    AbstractC6405j.m14278f(nodeId11, str9);
                                    String strM15670D7 = AbstractC7329l.m15670D(nodeId11, "", new C12033a(2), 30);
                                    String model15 = attestation.getModel();
                                    AttestationBundle bundle7 = attestation.getBundle();
                                    AbstractC6405j.m14278f(bundle7, "bundle");
                                    String strM22577j7 = AbstractC6180a.f27497a.m22577j(bundle7);
                                    AbstractC6405j.m14277e(strM22577j7, "toJson(...)");
                                    byte[] keyId8 = attestation.getKeyId();
                                    AbstractC6405j.m14278f(keyId8, str9);
                                    arrayList4.add(new AttestationModel(strM15670D7, model15, strM22577j7, AbstractC7329l.m15670D(keyId8, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                }
                                c7576b2.f31688e = list5;
                                c7576b2.f31689f = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 7;
                                if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                    list6 = list5;
                                    return AbstractC7332o.m15755q0(list6, i15);
                                }
                            }
                        }
                    } else {
                        C8642l c8642l9 = r15.f31720b;
                        long epochSecond11 = instant2.getEpochSecond();
                        c7576b2.f31688e = r15;
                        c7576b2.f31689f = str5;
                        c7576b2.f31690s = r1;
                        c7576b2.f31683H = str3;
                        c7576b2.f31684L = i14;
                        c7576b2.f31687X = 5;
                        objM16102a = c8642l9.m17806y(str5, epochSecond11, i14, c7576b2);
                        if (objM16102a != enumC9174a) {
                            r16 = r1;
                            str7 = str5;
                            i15 = i14;
                            r17 = r15;
                            list2 = (List) objM16102a;
                            r21 = r16;
                            r20 = r17;
                            list3 = list2;
                            r22 = r21;
                            str8 = str7;
                            if (!list3.isEmpty()) {
                                C13107k c13107k15 = AbstractC6180a.f27497a;
                                arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                while (r3.hasNext()) {
                                    AbstractC6405j.m14278f(model, "model");
                                    byte[] bArrM21878a8 = AbstractC12345cd.m21878a(model.getNodeId());
                                    String model16 = model.getModel();
                                    String data8 = model.getBundle();
                                    AbstractC6405j.m14278f(data8, "data");
                                    Object objM22571d8 = AbstractC6180a.f27497a.m22571d(data8, AttestationBundle.class);
                                    AbstractC6405j.m14277e(objM22571d8, "fromJson(...)");
                                    arrayList.add(new Attestation(bArrM21878a8, model16, (AttestationBundle) objM22571d8, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                }
                                arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                while (r0.hasNext()) {
                                    if (r22 != 0) {
                                        keyId = attestationM10200a.getKeyId();
                                        str11 = str4;
                                        AbstractC6405j.m14278f(keyId, str11);
                                        if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                            attestationM10200a = Attestation.m10200a(attestationM10200a);
                                        }
                                    } else {
                                        str11 = str4;
                                    }
                                    arrayList2.add(attestationM10200a);
                                    str4 = str11;
                                }
                                AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                return arrayList2;
                            }
                            str9 = str4;
                            str10 = str2;
                            i17 = 10;
                            AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                            c7576b2.f31688e = r20;
                            c7576b2.f31689f = str8;
                            c7576b2.f31690s = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 6;
                            objM16104c = r20.m16104c(str8, c7576b2);
                            r23 = r20;
                            if (objM16104c != enumC9174a) {
                                list4 = (List) objM16104c;
                                r23.getClass();
                                if (list4.isEmpty()) {
                                    list5 = C7339v.f30921a;
                                } else {
                                    arrayList3 = new ArrayList();
                                    while (r4.hasNext()) {
                                        if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    list5 = arrayList3;
                                }
                                AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                c8642l = r23.f31720b;
                                C13107k c13107k16 = AbstractC6180a.f27497a;
                                arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                while (r5.hasNext()) {
                                    AbstractC6405j.m14278f(attestation, "attestation");
                                    transparencyProof = attestation.getBundle().getTransparencyProof();
                                    if (transparencyProof != null) {
                                        strM10231a = str3;
                                    } else {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a == null) {
                                        strM19052d = str3;
                                    } else {
                                        if (AbstractC12165o.m21648C(strM10231a)) {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a != null) {
                                            C9833f0 c9833f7 = C9833f0.f40334a;
                                            strM19052d = C9833f0.m19052d(strM10231a);
                                        } else {
                                            strM19052d = str3;
                                        }
                                    }
                                    byte[] nodeId12 = attestation.getNodeId();
                                    AbstractC6405j.m14278f(nodeId12, str9);
                                    String strM15670D8 = AbstractC7329l.m15670D(nodeId12, "", new C12033a(2), 30);
                                    String model17 = attestation.getModel();
                                    AttestationBundle bundle8 = attestation.getBundle();
                                    AbstractC6405j.m14278f(bundle8, "bundle");
                                    String strM22577j8 = AbstractC6180a.f27497a.m22577j(bundle8);
                                    AbstractC6405j.m14277e(strM22577j8, "toJson(...)");
                                    byte[] keyId9 = attestation.getKeyId();
                                    AbstractC6405j.m14278f(keyId9, str9);
                                    arrayList4.add(new AttestationModel(strM15670D8, model17, strM22577j8, AbstractC7329l.m15670D(keyId9, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                }
                                c7576b2.f31688e = list5;
                                c7576b2.f31689f = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 7;
                                if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                    list6 = list5;
                                    return AbstractC7332o.m15755q0(list6, i15);
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 2:
                i13 = c7576b2.f31684L;
                C8604a c8604a5 = (C8604a) c7576b2.f31683H;
                Instant instant5 = (Instant) c7576b2.f31690s;
                String str14 = c7576b2.f31689f;
                C7582d c7582d3 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                str4 = "bytes";
                i11 = 3;
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                str5 = str14;
                c8604a2 = c8604a5;
                r11 = (AttestationModel) objM16102a;
                instant2 = instant5;
                r5 = c7582d3;
                if (r11 != 0) {
                    long epochSecond12 = instant2.getEpochSecond();
                    c7576b2.f31688e = r5;
                    c7576b2.f31689f = str5;
                    c7576b2.f31690s = instant2;
                    c7576b2.f31683H = r11;
                    c7576b2.f31684L = i13;
                    c7576b2.f31687X = i11;
                    objM16102a = r5.m16102a(str5, r11, epochSecond12, c8604a2, c7576b2);
                    if (objM16102a != enumC9174a) {
                        r13 = r5;
                        r14 = r11;
                        instant3 = instant2;
                        str6 = str5;
                        i14 = i13;
                        if (((Boolean) objM16102a).booleanValue()) {
                            instant2 = instant3;
                            str5 = str6;
                            r1 = r14;
                            r15 = r13;
                        } else {
                            instant2 = instant3;
                            str5 = str6;
                            r12 = r13;
                            r1 = str3;
                            r15 = r12;
                        }
                        if (r1 != 0) {
                            C8642l c8642l10 = r15.f31720b;
                            long epochSecond13 = instant2.getEpochSecond();
                            String nodeId13 = r1.getNodeId();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 4;
                            i16 = i14;
                            objM16102a = c8642l10.m17807z(str5, epochSecond13, nodeId13, i16, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r18 = r1;
                                str7 = str5;
                                i15 = i16;
                                r19 = r15;
                                list2 = (List) objM16102a;
                                r21 = r18;
                                r20 = r19;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k17 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a9 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model18 = model.getModel();
                                        String data9 = model.getBundle();
                                        AbstractC6405j.m14278f(data9, "data");
                                        Object objM22571d9 = AbstractC6180a.f27497a.m22571d(data9, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d9, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a9, model18, (AttestationBundle) objM22571d9, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k18 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f8 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId14 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId14, str9);
                                        String strM15670D9 = AbstractC7329l.m15670D(nodeId14, "", new C12033a(2), 30);
                                        String model19 = attestation.getModel();
                                        AttestationBundle bundle9 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle9, "bundle");
                                        String strM22577j9 = AbstractC6180a.f27497a.m22577j(bundle9);
                                        AbstractC6405j.m14277e(strM22577j9, "toJson(...)");
                                        byte[] keyId10 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId10, str9);
                                        arrayList4.add(new AttestationModel(strM15670D9, model19, strM22577j9, AbstractC7329l.m15670D(keyId10, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        } else {
                            C8642l c8642l11 = r15.f31720b;
                            long epochSecond14 = instant2.getEpochSecond();
                            c7576b2.f31688e = r15;
                            c7576b2.f31689f = str5;
                            c7576b2.f31690s = r1;
                            c7576b2.f31683H = str3;
                            c7576b2.f31684L = i14;
                            c7576b2.f31687X = 5;
                            objM16102a = c8642l11.m17806y(str5, epochSecond14, i14, c7576b2);
                            if (objM16102a != enumC9174a) {
                                r16 = r1;
                                str7 = str5;
                                i15 = i14;
                                r17 = r15;
                                list2 = (List) objM16102a;
                                r21 = r16;
                                r20 = r17;
                                list3 = list2;
                                r22 = r21;
                                str8 = str7;
                                if (!list3.isEmpty()) {
                                    C13107k c13107k19 = AbstractC6180a.f27497a;
                                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                    while (r3.hasNext()) {
                                        AbstractC6405j.m14278f(model, "model");
                                        byte[] bArrM21878a10 = AbstractC12345cd.m21878a(model.getNodeId());
                                        String model110 = model.getModel();
                                        String data10 = model.getBundle();
                                        AbstractC6405j.m14278f(data10, "data");
                                        Object objM22571d10 = AbstractC6180a.f27497a.m22571d(data10, AttestationBundle.class);
                                        AbstractC6405j.m14277e(objM22571d10, "fromJson(...)");
                                        arrayList.add(new Attestation(bArrM21878a10, model110, (AttestationBundle) objM22571d10, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                    }
                                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                    while (r0.hasNext()) {
                                        if (r22 != 0) {
                                            keyId = attestationM10200a.getKeyId();
                                            str11 = str4;
                                            AbstractC6405j.m14278f(keyId, str11);
                                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                                            }
                                        } else {
                                            str11 = str4;
                                        }
                                        arrayList2.add(attestationM10200a);
                                        str4 = str11;
                                    }
                                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                    return arrayList2;
                                }
                                str9 = str4;
                                str10 = str2;
                                i17 = 10;
                                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                                c7576b2.f31688e = r20;
                                c7576b2.f31689f = str8;
                                c7576b2.f31690s = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 6;
                                objM16104c = r20.m16104c(str8, c7576b2);
                                r23 = r20;
                                if (objM16104c != enumC9174a) {
                                    list4 = (List) objM16104c;
                                    r23.getClass();
                                    if (list4.isEmpty()) {
                                        list5 = C7339v.f30921a;
                                    } else {
                                        arrayList3 = new ArrayList();
                                        while (r4.hasNext()) {
                                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        list5 = arrayList3;
                                    }
                                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                    c8642l = r23.f31720b;
                                    C13107k c13107k110 = AbstractC6180a.f27497a;
                                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                    while (r5.hasNext()) {
                                        AbstractC6405j.m14278f(attestation, "attestation");
                                        transparencyProof = attestation.getBundle().getTransparencyProof();
                                        if (transparencyProof != null) {
                                            strM10231a = str3;
                                        } else {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a == null) {
                                            strM19052d = str3;
                                        } else {
                                            if (AbstractC12165o.m21648C(strM10231a)) {
                                                strM10231a = str3;
                                            }
                                            if (strM10231a != null) {
                                                C9833f0 c9833f9 = C9833f0.f40334a;
                                                strM19052d = C9833f0.m19052d(strM10231a);
                                            } else {
                                                strM19052d = str3;
                                            }
                                        }
                                        byte[] nodeId15 = attestation.getNodeId();
                                        AbstractC6405j.m14278f(nodeId15, str9);
                                        String strM15670D10 = AbstractC7329l.m15670D(nodeId15, "", new C12033a(2), 30);
                                        String model111 = attestation.getModel();
                                        AttestationBundle bundle10 = attestation.getBundle();
                                        AbstractC6405j.m14278f(bundle10, "bundle");
                                        String strM22577j10 = AbstractC6180a.f27497a.m22577j(bundle10);
                                        AbstractC6405j.m14277e(strM22577j10, "toJson(...)");
                                        byte[] keyId11 = attestation.getKeyId();
                                        AbstractC6405j.m14278f(keyId11, str9);
                                        arrayList4.add(new AttestationModel(strM15670D10, model111, strM22577j10, AbstractC7329l.m15670D(keyId11, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                    }
                                    c7576b2.f31688e = list5;
                                    c7576b2.f31689f = str3;
                                    c7576b2.f31684L = i15;
                                    c7576b2.f31687X = 7;
                                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                        list6 = list5;
                                        return AbstractC7332o.m15755q0(list6, i15);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i14 = i13;
                    r12 = r5;
                    r1 = str3;
                    r15 = r12;
                    if (r1 != 0) {
                        C8642l c8642l12 = r15.f31720b;
                        long epochSecond15 = instant2.getEpochSecond();
                        String nodeId16 = r1.getNodeId();
                        c7576b2.f31688e = r15;
                        c7576b2.f31689f = str5;
                        c7576b2.f31690s = r1;
                        c7576b2.f31683H = str3;
                        c7576b2.f31684L = i14;
                        c7576b2.f31687X = 4;
                        i16 = i14;
                        objM16102a = c8642l12.m17807z(str5, epochSecond15, nodeId16, i16, c7576b2);
                        if (objM16102a != enumC9174a) {
                            r18 = r1;
                            str7 = str5;
                            i15 = i16;
                            r19 = r15;
                            list2 = (List) objM16102a;
                            r21 = r18;
                            r20 = r19;
                            list3 = list2;
                            r22 = r21;
                            str8 = str7;
                            if (!list3.isEmpty()) {
                                C13107k c13107k111 = AbstractC6180a.f27497a;
                                arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                while (r3.hasNext()) {
                                    AbstractC6405j.m14278f(model, "model");
                                    byte[] bArrM21878a11 = AbstractC12345cd.m21878a(model.getNodeId());
                                    String model112 = model.getModel();
                                    String data11 = model.getBundle();
                                    AbstractC6405j.m14278f(data11, "data");
                                    Object objM22571d11 = AbstractC6180a.f27497a.m22571d(data11, AttestationBundle.class);
                                    AbstractC6405j.m14277e(objM22571d11, "fromJson(...)");
                                    arrayList.add(new Attestation(bArrM21878a11, model112, (AttestationBundle) objM22571d11, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                }
                                arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                while (r0.hasNext()) {
                                    if (r22 != 0) {
                                        keyId = attestationM10200a.getKeyId();
                                        str11 = str4;
                                        AbstractC6405j.m14278f(keyId, str11);
                                        if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                            attestationM10200a = Attestation.m10200a(attestationM10200a);
                                        }
                                    } else {
                                        str11 = str4;
                                    }
                                    arrayList2.add(attestationM10200a);
                                    str4 = str11;
                                }
                                AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                return arrayList2;
                            }
                            str9 = str4;
                            str10 = str2;
                            i17 = 10;
                            AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                            c7576b2.f31688e = r20;
                            c7576b2.f31689f = str8;
                            c7576b2.f31690s = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 6;
                            objM16104c = r20.m16104c(str8, c7576b2);
                            r23 = r20;
                            if (objM16104c != enumC9174a) {
                                list4 = (List) objM16104c;
                                r23.getClass();
                                if (list4.isEmpty()) {
                                    list5 = C7339v.f30921a;
                                } else {
                                    arrayList3 = new ArrayList();
                                    while (r4.hasNext()) {
                                        if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    list5 = arrayList3;
                                }
                                AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                c8642l = r23.f31720b;
                                C13107k c13107k112 = AbstractC6180a.f27497a;
                                arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                while (r5.hasNext()) {
                                    AbstractC6405j.m14278f(attestation, "attestation");
                                    transparencyProof = attestation.getBundle().getTransparencyProof();
                                    if (transparencyProof != null) {
                                        strM10231a = str3;
                                    } else {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a == null) {
                                        strM19052d = str3;
                                    } else {
                                        if (AbstractC12165o.m21648C(strM10231a)) {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a != null) {
                                            C9833f0 c9833f10 = C9833f0.f40334a;
                                            strM19052d = C9833f0.m19052d(strM10231a);
                                        } else {
                                            strM19052d = str3;
                                        }
                                    }
                                    byte[] nodeId17 = attestation.getNodeId();
                                    AbstractC6405j.m14278f(nodeId17, str9);
                                    String strM15670D11 = AbstractC7329l.m15670D(nodeId17, "", new C12033a(2), 30);
                                    String model113 = attestation.getModel();
                                    AttestationBundle bundle11 = attestation.getBundle();
                                    AbstractC6405j.m14278f(bundle11, "bundle");
                                    String strM22577j11 = AbstractC6180a.f27497a.m22577j(bundle11);
                                    AbstractC6405j.m14277e(strM22577j11, "toJson(...)");
                                    byte[] keyId12 = attestation.getKeyId();
                                    AbstractC6405j.m14278f(keyId12, str9);
                                    arrayList4.add(new AttestationModel(strM15670D11, model113, strM22577j11, AbstractC7329l.m15670D(keyId12, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                }
                                c7576b2.f31688e = list5;
                                c7576b2.f31689f = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 7;
                                if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                    list6 = list5;
                                    return AbstractC7332o.m15755q0(list6, i15);
                                }
                            }
                        }
                    } else {
                        C8642l c8642l13 = r15.f31720b;
                        long epochSecond16 = instant2.getEpochSecond();
                        c7576b2.f31688e = r15;
                        c7576b2.f31689f = str5;
                        c7576b2.f31690s = r1;
                        c7576b2.f31683H = str3;
                        c7576b2.f31684L = i14;
                        c7576b2.f31687X = 5;
                        objM16102a = c8642l13.m17806y(str5, epochSecond16, i14, c7576b2);
                        if (objM16102a != enumC9174a) {
                            r16 = r1;
                            str7 = str5;
                            i15 = i14;
                            r17 = r15;
                            list2 = (List) objM16102a;
                            r21 = r16;
                            r20 = r17;
                            list3 = list2;
                            r22 = r21;
                            str8 = str7;
                            if (!list3.isEmpty()) {
                                C13107k c13107k113 = AbstractC6180a.f27497a;
                                arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                                while (r3.hasNext()) {
                                    AbstractC6405j.m14278f(model, "model");
                                    byte[] bArrM21878a12 = AbstractC12345cd.m21878a(model.getNodeId());
                                    String model114 = model.getModel();
                                    String data12 = model.getBundle();
                                    AbstractC6405j.m14278f(data12, "data");
                                    Object objM22571d12 = AbstractC6180a.f27497a.m22571d(data12, AttestationBundle.class);
                                    AbstractC6405j.m14277e(objM22571d12, "fromJson(...)");
                                    arrayList.add(new Attestation(bArrM21878a12, model114, (AttestationBundle) objM22571d12, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                                }
                                arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                                while (r0.hasNext()) {
                                    if (r22 != 0) {
                                        keyId = attestationM10200a.getKeyId();
                                        str11 = str4;
                                        AbstractC6405j.m14278f(keyId, str11);
                                        if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                            attestationM10200a = Attestation.m10200a(attestationM10200a);
                                        }
                                    } else {
                                        str11 = str4;
                                    }
                                    arrayList2.add(attestationM10200a);
                                    str4 = str11;
                                }
                                AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                                return arrayList2;
                            }
                            str9 = str4;
                            str10 = str2;
                            i17 = 10;
                            AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                            c7576b2.f31688e = r20;
                            c7576b2.f31689f = str8;
                            c7576b2.f31690s = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 6;
                            objM16104c = r20.m16104c(str8, c7576b2);
                            r23 = r20;
                            if (objM16104c != enumC9174a) {
                                list4 = (List) objM16104c;
                                r23.getClass();
                                if (list4.isEmpty()) {
                                    list5 = C7339v.f30921a;
                                } else {
                                    arrayList3 = new ArrayList();
                                    while (r4.hasNext()) {
                                        if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    list5 = arrayList3;
                                }
                                AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                                c8642l = r23.f31720b;
                                C13107k c13107k114 = AbstractC6180a.f27497a;
                                arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                                while (r5.hasNext()) {
                                    AbstractC6405j.m14278f(attestation, "attestation");
                                    transparencyProof = attestation.getBundle().getTransparencyProof();
                                    if (transparencyProof != null) {
                                        strM10231a = str3;
                                    } else {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a == null) {
                                        strM19052d = str3;
                                    } else {
                                        if (AbstractC12165o.m21648C(strM10231a)) {
                                            strM10231a = str3;
                                        }
                                        if (strM10231a != null) {
                                            C9833f0 c9833f11 = C9833f0.f40334a;
                                            strM19052d = C9833f0.m19052d(strM10231a);
                                        } else {
                                            strM19052d = str3;
                                        }
                                    }
                                    byte[] nodeId18 = attestation.getNodeId();
                                    AbstractC6405j.m14278f(nodeId18, str9);
                                    String strM15670D12 = AbstractC7329l.m15670D(nodeId18, "", new C12033a(2), 30);
                                    String model115 = attestation.getModel();
                                    AttestationBundle bundle12 = attestation.getBundle();
                                    AbstractC6405j.m14278f(bundle12, "bundle");
                                    String strM22577j12 = AbstractC6180a.f27497a.m22577j(bundle12);
                                    AbstractC6405j.m14277e(strM22577j12, "toJson(...)");
                                    byte[] keyId13 = attestation.getKeyId();
                                    AbstractC6405j.m14278f(keyId13, str9);
                                    arrayList4.add(new AttestationModel(strM15670D12, model115, strM22577j12, AbstractC7329l.m15670D(keyId13, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                                }
                                c7576b2.f31688e = list5;
                                c7576b2.f31689f = str3;
                                c7576b2.f31684L = i15;
                                c7576b2.f31687X = 7;
                                if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                    list6 = list5;
                                    return AbstractC7332o.m15755q0(list6, i15);
                                }
                            }
                        }
                    }
                }
                return enumC9174a;
            case 3:
                i13 = c7576b2.f31684L;
                AttestationModel attestationModel = (AttestationModel) c7576b2.f31683H;
                instant3 = (Instant) c7576b2.f31690s;
                str6 = c7576b2.f31689f;
                C7582d c7582d4 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                str4 = "bytes";
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                r14 = attestationModel;
                r13 = c7582d4;
                i14 = i13;
                if (((Boolean) objM16102a).booleanValue()) {
                    instant2 = instant3;
                    str5 = str6;
                    r1 = r14;
                    r15 = r13;
                } else {
                    instant2 = instant3;
                    str5 = str6;
                    r12 = r13;
                    r1 = str3;
                    r15 = r12;
                }
                if (r1 != 0) {
                    C8642l c8642l14 = r15.f31720b;
                    long epochSecond17 = instant2.getEpochSecond();
                    String nodeId19 = r1.getNodeId();
                    c7576b2.f31688e = r15;
                    c7576b2.f31689f = str5;
                    c7576b2.f31690s = r1;
                    c7576b2.f31683H = str3;
                    c7576b2.f31684L = i14;
                    c7576b2.f31687X = 4;
                    i16 = i14;
                    objM16102a = c8642l14.m17807z(str5, epochSecond17, nodeId19, i16, c7576b2);
                    if (objM16102a != enumC9174a) {
                        r18 = r1;
                        str7 = str5;
                        i15 = i16;
                        r19 = r15;
                        list2 = (List) objM16102a;
                        r21 = r18;
                        r20 = r19;
                        list3 = list2;
                        r22 = r21;
                        str8 = str7;
                        if (!list3.isEmpty()) {
                            C13107k c13107k115 = AbstractC6180a.f27497a;
                            arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                            while (r3.hasNext()) {
                                AbstractC6405j.m14278f(model, "model");
                                byte[] bArrM21878a13 = AbstractC12345cd.m21878a(model.getNodeId());
                                String model116 = model.getModel();
                                String data13 = model.getBundle();
                                AbstractC6405j.m14278f(data13, "data");
                                Object objM22571d13 = AbstractC6180a.f27497a.m22571d(data13, AttestationBundle.class);
                                AbstractC6405j.m14277e(objM22571d13, "fromJson(...)");
                                arrayList.add(new Attestation(bArrM21878a13, model116, (AttestationBundle) objM22571d13, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                            }
                            arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                            while (r0.hasNext()) {
                                if (r22 != 0) {
                                    keyId = attestationM10200a.getKeyId();
                                    str11 = str4;
                                    AbstractC6405j.m14278f(keyId, str11);
                                    if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                        attestationM10200a = Attestation.m10200a(attestationM10200a);
                                    }
                                } else {
                                    str11 = str4;
                                }
                                arrayList2.add(attestationM10200a);
                                str4 = str11;
                            }
                            AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                            return arrayList2;
                        }
                        str9 = str4;
                        str10 = str2;
                        i17 = 10;
                        AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                        c7576b2.f31688e = r20;
                        c7576b2.f31689f = str8;
                        c7576b2.f31690s = str3;
                        c7576b2.f31684L = i15;
                        c7576b2.f31687X = 6;
                        objM16104c = r20.m16104c(str8, c7576b2);
                        r23 = r20;
                        if (objM16104c != enumC9174a) {
                            list4 = (List) objM16104c;
                            r23.getClass();
                            if (list4.isEmpty()) {
                                list5 = C7339v.f30921a;
                            } else {
                                arrayList3 = new ArrayList();
                                while (r4.hasNext()) {
                                    if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                        arrayList3.add(obj);
                                    }
                                }
                                list5 = arrayList3;
                            }
                            AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                            c8642l = r23.f31720b;
                            C13107k c13107k116 = AbstractC6180a.f27497a;
                            arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                            while (r5.hasNext()) {
                                AbstractC6405j.m14278f(attestation, "attestation");
                                transparencyProof = attestation.getBundle().getTransparencyProof();
                                if (transparencyProof != null) {
                                    strM10231a = str3;
                                } else {
                                    strM10231a = str3;
                                }
                                if (strM10231a == null) {
                                    strM19052d = str3;
                                } else {
                                    if (AbstractC12165o.m21648C(strM10231a)) {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a != null) {
                                        C9833f0 c9833f12 = C9833f0.f40334a;
                                        strM19052d = C9833f0.m19052d(strM10231a);
                                    } else {
                                        strM19052d = str3;
                                    }
                                }
                                byte[] nodeId110 = attestation.getNodeId();
                                AbstractC6405j.m14278f(nodeId110, str9);
                                String strM15670D13 = AbstractC7329l.m15670D(nodeId110, "", new C12033a(2), 30);
                                String model117 = attestation.getModel();
                                AttestationBundle bundle13 = attestation.getBundle();
                                AbstractC6405j.m14278f(bundle13, "bundle");
                                String strM22577j13 = AbstractC6180a.f27497a.m22577j(bundle13);
                                AbstractC6405j.m14277e(strM22577j13, "toJson(...)");
                                byte[] keyId14 = attestation.getKeyId();
                                AbstractC6405j.m14278f(keyId14, str9);
                                arrayList4.add(new AttestationModel(strM15670D13, model117, strM22577j13, AbstractC7329l.m15670D(keyId14, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                            }
                            c7576b2.f31688e = list5;
                            c7576b2.f31689f = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 7;
                            if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                list6 = list5;
                                return AbstractC7332o.m15755q0(list6, i15);
                            }
                        }
                    }
                } else {
                    C8642l c8642l15 = r15.f31720b;
                    long epochSecond18 = instant2.getEpochSecond();
                    c7576b2.f31688e = r15;
                    c7576b2.f31689f = str5;
                    c7576b2.f31690s = r1;
                    c7576b2.f31683H = str3;
                    c7576b2.f31684L = i14;
                    c7576b2.f31687X = 5;
                    objM16102a = c8642l15.m17806y(str5, epochSecond18, i14, c7576b2);
                    if (objM16102a != enumC9174a) {
                        r16 = r1;
                        str7 = str5;
                        i15 = i14;
                        r17 = r15;
                        list2 = (List) objM16102a;
                        r21 = r16;
                        r20 = r17;
                        list3 = list2;
                        r22 = r21;
                        str8 = str7;
                        if (!list3.isEmpty()) {
                            C13107k c13107k117 = AbstractC6180a.f27497a;
                            arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                            while (r3.hasNext()) {
                                AbstractC6405j.m14278f(model, "model");
                                byte[] bArrM21878a14 = AbstractC12345cd.m21878a(model.getNodeId());
                                String model118 = model.getModel();
                                String data14 = model.getBundle();
                                AbstractC6405j.m14278f(data14, "data");
                                Object objM22571d14 = AbstractC6180a.f27497a.m22571d(data14, AttestationBundle.class);
                                AbstractC6405j.m14277e(objM22571d14, "fromJson(...)");
                                arrayList.add(new Attestation(bArrM21878a14, model118, (AttestationBundle) objM22571d14, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                            }
                            arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                            while (r0.hasNext()) {
                                if (r22 != 0) {
                                    keyId = attestationM10200a.getKeyId();
                                    str11 = str4;
                                    AbstractC6405j.m14278f(keyId, str11);
                                    if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                        attestationM10200a = Attestation.m10200a(attestationM10200a);
                                    }
                                } else {
                                    str11 = str4;
                                }
                                arrayList2.add(attestationM10200a);
                                str4 = str11;
                            }
                            AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                            return arrayList2;
                        }
                        str9 = str4;
                        str10 = str2;
                        i17 = 10;
                        AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                        c7576b2.f31688e = r20;
                        c7576b2.f31689f = str8;
                        c7576b2.f31690s = str3;
                        c7576b2.f31684L = i15;
                        c7576b2.f31687X = 6;
                        objM16104c = r20.m16104c(str8, c7576b2);
                        r23 = r20;
                        if (objM16104c != enumC9174a) {
                            list4 = (List) objM16104c;
                            r23.getClass();
                            if (list4.isEmpty()) {
                                list5 = C7339v.f30921a;
                            } else {
                                arrayList3 = new ArrayList();
                                while (r4.hasNext()) {
                                    if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                        arrayList3.add(obj);
                                    }
                                }
                                list5 = arrayList3;
                            }
                            AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                            c8642l = r23.f31720b;
                            C13107k c13107k118 = AbstractC6180a.f27497a;
                            arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                            while (r5.hasNext()) {
                                AbstractC6405j.m14278f(attestation, "attestation");
                                transparencyProof = attestation.getBundle().getTransparencyProof();
                                if (transparencyProof != null) {
                                    strM10231a = str3;
                                } else {
                                    strM10231a = str3;
                                }
                                if (strM10231a == null) {
                                    strM19052d = str3;
                                } else {
                                    if (AbstractC12165o.m21648C(strM10231a)) {
                                        strM10231a = str3;
                                    }
                                    if (strM10231a != null) {
                                        C9833f0 c9833f13 = C9833f0.f40334a;
                                        strM19052d = C9833f0.m19052d(strM10231a);
                                    } else {
                                        strM19052d = str3;
                                    }
                                }
                                byte[] nodeId111 = attestation.getNodeId();
                                AbstractC6405j.m14278f(nodeId111, str9);
                                String strM15670D14 = AbstractC7329l.m15670D(nodeId111, "", new C12033a(2), 30);
                                String model119 = attestation.getModel();
                                AttestationBundle bundle14 = attestation.getBundle();
                                AbstractC6405j.m14278f(bundle14, "bundle");
                                String strM22577j14 = AbstractC6180a.f27497a.m22577j(bundle14);
                                AbstractC6405j.m14277e(strM22577j14, "toJson(...)");
                                byte[] keyId15 = attestation.getKeyId();
                                AbstractC6405j.m14278f(keyId15, str9);
                                arrayList4.add(new AttestationModel(strM15670D14, model119, strM22577j14, AbstractC7329l.m15670D(keyId15, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                            }
                            c7576b2.f31688e = list5;
                            c7576b2.f31689f = str3;
                            c7576b2.f31684L = i15;
                            c7576b2.f31687X = 7;
                            if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                                list6 = list5;
                                return AbstractC7332o.m15755q0(list6, i15);
                            }
                        }
                    }
                }
                return enumC9174a;
            case 4:
                i15 = c7576b2.f31684L;
                AttestationModel attestationModel2 = (AttestationModel) c7576b2.f31690s;
                str7 = c7576b2.f31689f;
                C7582d c7582d5 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                str4 = "bytes";
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                r18 = attestationModel2;
                r19 = c7582d5;
                list2 = (List) objM16102a;
                r21 = r18;
                r20 = r19;
                list3 = list2;
                r22 = r21;
                str8 = str7;
                if (!list3.isEmpty()) {
                    C13107k c13107k119 = AbstractC6180a.f27497a;
                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                    while (r3.hasNext()) {
                        AbstractC6405j.m14278f(model, "model");
                        byte[] bArrM21878a15 = AbstractC12345cd.m21878a(model.getNodeId());
                        String model1110 = model.getModel();
                        String data15 = model.getBundle();
                        AbstractC6405j.m14278f(data15, "data");
                        Object objM22571d15 = AbstractC6180a.f27497a.m22571d(data15, AttestationBundle.class);
                        AbstractC6405j.m14277e(objM22571d15, "fromJson(...)");
                        arrayList.add(new Attestation(bArrM21878a15, model1110, (AttestationBundle) objM22571d15, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                    }
                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                    while (r0.hasNext()) {
                        if (r22 != 0) {
                            keyId = attestationM10200a.getKeyId();
                            str11 = str4;
                            AbstractC6405j.m14278f(keyId, str11);
                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                            }
                        } else {
                            str11 = str4;
                        }
                        arrayList2.add(attestationM10200a);
                        str4 = str11;
                    }
                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                    return arrayList2;
                }
                str9 = str4;
                str10 = str2;
                i17 = 10;
                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                c7576b2.f31688e = r20;
                c7576b2.f31689f = str8;
                c7576b2.f31690s = str3;
                c7576b2.f31684L = i15;
                c7576b2.f31687X = 6;
                objM16104c = r20.m16104c(str8, c7576b2);
                r23 = r20;
                if (objM16104c != enumC9174a) {
                    list4 = (List) objM16104c;
                    r23.getClass();
                    if (list4.isEmpty()) {
                        list5 = C7339v.f30921a;
                    } else {
                        arrayList3 = new ArrayList();
                        while (r4.hasNext()) {
                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                arrayList3.add(obj);
                            }
                        }
                        list5 = arrayList3;
                    }
                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                    c8642l = r23.f31720b;
                    C13107k c13107k1110 = AbstractC6180a.f27497a;
                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                    while (r5.hasNext()) {
                        AbstractC6405j.m14278f(attestation, "attestation");
                        transparencyProof = attestation.getBundle().getTransparencyProof();
                        if (transparencyProof != null) {
                            strM10231a = str3;
                        } else {
                            strM10231a = str3;
                        }
                        if (strM10231a == null) {
                            strM19052d = str3;
                        } else {
                            if (AbstractC12165o.m21648C(strM10231a)) {
                                strM10231a = str3;
                            }
                            if (strM10231a != null) {
                                C9833f0 c9833f14 = C9833f0.f40334a;
                                strM19052d = C9833f0.m19052d(strM10231a);
                            } else {
                                strM19052d = str3;
                            }
                        }
                        byte[] nodeId112 = attestation.getNodeId();
                        AbstractC6405j.m14278f(nodeId112, str9);
                        String strM15670D15 = AbstractC7329l.m15670D(nodeId112, "", new C12033a(2), 30);
                        String model1111 = attestation.getModel();
                        AttestationBundle bundle15 = attestation.getBundle();
                        AbstractC6405j.m14278f(bundle15, "bundle");
                        String strM22577j15 = AbstractC6180a.f27497a.m22577j(bundle15);
                        AbstractC6405j.m14277e(strM22577j15, "toJson(...)");
                        byte[] keyId16 = attestation.getKeyId();
                        AbstractC6405j.m14278f(keyId16, str9);
                        arrayList4.add(new AttestationModel(strM15670D15, model1111, strM22577j15, AbstractC7329l.m15670D(keyId16, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                    }
                    c7576b2.f31688e = list5;
                    c7576b2.f31689f = str3;
                    c7576b2.f31684L = i15;
                    c7576b2.f31687X = 7;
                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                        list6 = list5;
                        return AbstractC7332o.m15755q0(list6, i15);
                    }
                }
                return enumC9174a;
            case 5:
                i15 = c7576b2.f31684L;
                AttestationModel attestationModel3 = (AttestationModel) c7576b2.f31690s;
                str7 = c7576b2.f31689f;
                C7582d c7582d6 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                str4 = "bytes";
                str2 = "AttestationRepositoryImpl";
                str3 = null;
                r16 = attestationModel3;
                r17 = c7582d6;
                list2 = (List) objM16102a;
                r21 = r16;
                r20 = r17;
                list3 = list2;
                r22 = r21;
                str8 = str7;
                if (!list3.isEmpty()) {
                    C13107k c13107k1111 = AbstractC6180a.f27497a;
                    arrayList = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                    while (r3.hasNext()) {
                        AbstractC6405j.m14278f(model, "model");
                        byte[] bArrM21878a16 = AbstractC12345cd.m21878a(model.getNodeId());
                        String model1112 = model.getModel();
                        String data16 = model.getBundle();
                        AbstractC6405j.m14278f(data16, "data");
                        Object objM22571d16 = AbstractC6180a.f27497a.m22571d(data16, AttestationBundle.class);
                        AbstractC6405j.m14277e(objM22571d16, "fromJson(...)");
                        arrayList.add(new Attestation(bArrM21878a16, model1112, (AttestationBundle) objM22571d16, AbstractC12345cd.m21878a(model.getKeyId()), model.getExpiredAt(), false));
                    }
                    arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                    while (r0.hasNext()) {
                        if (r22 != 0) {
                            keyId = attestationM10200a.getKeyId();
                            str11 = str4;
                            AbstractC6405j.m14278f(keyId, str11);
                            if (AbstractC6405j.m14274b(AbstractC7329l.m15670D(keyId, "", new C12033a(2), 30), r22.getKeyId())) {
                                attestationM10200a = Attestation.m10200a(attestationM10200a);
                            }
                        } else {
                            str11 = str4;
                        }
                        arrayList2.add(attestationM10200a);
                        str4 = str11;
                    }
                    AbstractC4012c.m11453e(str2, AbstractC10296w6.m19555a("Found Local Attestations", str8, arrayList2));
                    return arrayList2;
                }
                str9 = str4;
                str10 = str2;
                i17 = 10;
                AbstractC4012c.m11453e(str10, "No Attestation Found in Local");
                c7576b2.f31688e = r20;
                c7576b2.f31689f = str8;
                c7576b2.f31690s = str3;
                c7576b2.f31684L = i15;
                c7576b2.f31687X = 6;
                objM16104c = r20.m16104c(str8, c7576b2);
                r23 = r20;
                if (objM16104c != enumC9174a) {
                    list4 = (List) objM16104c;
                    r23.getClass();
                    if (list4.isEmpty()) {
                        list5 = C7339v.f30921a;
                    } else {
                        arrayList3 = new ArrayList();
                        while (r4.hasNext()) {
                            if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                                arrayList3.add(obj);
                            }
                        }
                        list5 = arrayList3;
                    }
                    AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                    c8642l = r23.f31720b;
                    C13107k c13107k1112 = AbstractC6180a.f27497a;
                    arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                    while (r5.hasNext()) {
                        AbstractC6405j.m14278f(attestation, "attestation");
                        transparencyProof = attestation.getBundle().getTransparencyProof();
                        if (transparencyProof != null) {
                            strM10231a = str3;
                        } else {
                            strM10231a = str3;
                        }
                        if (strM10231a == null) {
                            strM19052d = str3;
                        } else {
                            if (AbstractC12165o.m21648C(strM10231a)) {
                                strM10231a = str3;
                            }
                            if (strM10231a != null) {
                                C9833f0 c9833f15 = C9833f0.f40334a;
                                strM19052d = C9833f0.m19052d(strM10231a);
                            } else {
                                strM19052d = str3;
                            }
                        }
                        byte[] nodeId113 = attestation.getNodeId();
                        AbstractC6405j.m14278f(nodeId113, str9);
                        String strM15670D16 = AbstractC7329l.m15670D(nodeId113, "", new C12033a(2), 30);
                        String model1113 = attestation.getModel();
                        AttestationBundle bundle16 = attestation.getBundle();
                        AbstractC6405j.m14278f(bundle16, "bundle");
                        String strM22577j16 = AbstractC6180a.f27497a.m22577j(bundle16);
                        AbstractC6405j.m14277e(strM22577j16, "toJson(...)");
                        byte[] keyId17 = attestation.getKeyId();
                        AbstractC6405j.m14278f(keyId17, str9);
                        arrayList4.add(new AttestationModel(strM15670D16, model1113, strM22577j16, AbstractC7329l.m15670D(keyId17, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                    }
                    c7576b2.f31688e = list5;
                    c7576b2.f31689f = str3;
                    c7576b2.f31684L = i15;
                    c7576b2.f31687X = 7;
                    if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                        list6 = list5;
                        return AbstractC7332o.m15755q0(list6, i15);
                    }
                }
                return enumC9174a;
            case 6:
                i15 = c7576b2.f31684L;
                str8 = c7576b2.f31689f;
                C7582d c7582d7 = (C7582d) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                r23 = c7582d7;
                str3 = null;
                objM16104c = objM16102a;
                str10 = "AttestationRepositoryImpl";
                str9 = "bytes";
                i17 = 10;
                list4 = (List) objM16104c;
                r23.getClass();
                if (list4.isEmpty()) {
                    list5 = C7339v.f30921a;
                } else {
                    arrayList3 = new ArrayList();
                    while (r4.hasNext()) {
                        if (AbstractC12363dd.m21888b(str8, ((Attestation) obj).getBundle())) {
                            arrayList3.add(obj);
                        }
                    }
                    list5 = arrayList3;
                }
                AbstractC4012c.m11453e(str10, AbstractC10296w6.m19555a("Verified Attestations", str8, list5));
                c8642l = r23.f31720b;
                C13107k c13107k1113 = AbstractC6180a.f27497a;
                arrayList4 = new ArrayList(AbstractC7333p.m15774d(list5, i17));
                while (r5.hasNext()) {
                    AbstractC6405j.m14278f(attestation, "attestation");
                    transparencyProof = attestation.getBundle().getTransparencyProof();
                    if (transparencyProof != null) {
                        strM10231a = str3;
                    } else {
                        strM10231a = str3;
                    }
                    if (strM10231a == null) {
                        strM19052d = str3;
                    } else {
                        if (AbstractC12165o.m21648C(strM10231a)) {
                            strM10231a = str3;
                        }
                        if (strM10231a != null) {
                            C9833f0 c9833f16 = C9833f0.f40334a;
                            strM19052d = C9833f0.m19052d(strM10231a);
                        } else {
                            strM19052d = str3;
                        }
                    }
                    byte[] nodeId114 = attestation.getNodeId();
                    AbstractC6405j.m14278f(nodeId114, str9);
                    String strM15670D17 = AbstractC7329l.m15670D(nodeId114, "", new C12033a(2), 30);
                    String model1114 = attestation.getModel();
                    AttestationBundle bundle17 = attestation.getBundle();
                    AbstractC6405j.m14278f(bundle17, "bundle");
                    String strM22577j17 = AbstractC6180a.f27497a.m22577j(bundle17);
                    AbstractC6405j.m14277e(strM22577j17, "toJson(...)");
                    byte[] keyId18 = attestation.getKeyId();
                    AbstractC6405j.m14278f(keyId18, str9);
                    arrayList4.add(new AttestationModel(strM15670D17, model1114, strM22577j17, AbstractC7329l.m15670D(keyId18, "", new C12033a(2), 30), attestation.getExpiredAt(), 0, null, null, strM19052d, 224, null));
                }
                c7576b2.f31688e = list5;
                c7576b2.f31689f = str3;
                c7576b2.f31684L = i15;
                c7576b2.f31687X = 7;
                if (c8642l.m17787G(arrayList4, c7576b2) != enumC9174a) {
                    list6 = list5;
                    return AbstractC7332o.m15755q0(list6, i15);
                }
                return enumC9174a;
            case 7:
                i15 = c7576b2.f31684L;
                list6 = (List) c7576b2.f31688e;
                AbstractC11267qe.m20542b(objM16102a);
                return AbstractC7332o.m15755q0(list6, i15);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m16104c(String str, AbstractC9529c abstractC9529c) {
        C7573a c7573a;
        if (abstractC9529c instanceof C7573a) {
            c7573a = (C7573a) abstractC9529c;
            int i11 = c7573a.f31672H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7573a.f31672H = i11 - Integer.MIN_VALUE;
            } else {
                c7573a = new C7573a(this, abstractC9529c);
            }
        } else {
            c7573a = new C7573a(this, abstractC9529c);
        }
        Object objM16073b = c7573a.f31674f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c7573a.f31672H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM16073b);
            if (str.length() == 0) {
                throw new C8243b("Invalid Model Name", 2, (byte) 0);
            }
            C12069i c12069i = AbstractC12075o.f45965a;
            c7573a.f31673e = str;
            c7573a.f31672H = 1;
            objM16073b = this.f31719a.m16073b(str, 10, c7573a);
            if (objM16073b == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c7573a.f31673e;
            AbstractC11267qe.m20542b(objM16073b);
        }
        List list = (List) objM16073b;
        if (list.isEmpty()) {
            throw new C8243b(880006, 6, "No attestation received from server", false);
        }
        AbstractC4012c.m11453e("AttestationRepositoryImpl", AbstractC10296w6.m19555a("Server Attestations", str, list));
        return objM16073b;
    }
}
