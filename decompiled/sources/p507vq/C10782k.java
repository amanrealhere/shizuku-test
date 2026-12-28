package p507vq;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufMetadataUpdateResult;
import com.sec.spac.core.domain.model.tuf.TufRoleDelegation;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import np.C7605k1;
import np.C7616p0;
import p099dq.AbstractC4012c;
import p257k3.AbstractC6317a;
import p292lp.C6803g0;
import p305m7.C7224m;
import p376pp.C8250i;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12665ua;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: vq.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10782k {

    /* JADX INFO: renamed from: a */
    public final C10783l f43035a = new C10783l();

    /* JADX WARN: Code duplicated, block: B:20:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0160  */
    /* JADX WARN: Code duplicated, block: B:45:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a7 -> B:21:0x00b3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.io.Serializable m20110a(com.sec.spac.core.domain.model.tuf.TufSignedMetadata r18, kotlin.jvm.functions.Function2 r19, su.AbstractC9529c r20) throws p376pp.C8250i {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p507vq.C10782k.m20110a(com.sec.spac.core.domain.model.tuf.TufSignedMetadata, kotlin.jvm.functions.Function2, su.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x018e A[Catch: Exception -> 0x0051, c -> 0x02e5, TryCatch #2 {c -> 0x02e5, Exception -> 0x0051, blocks: (B:17:0x004c, B:67:0x026a, B:69:0x027a, B:70:0x027e, B:24:0x0078, B:63:0x024b, B:27:0x00a8, B:55:0x01e5, B:57:0x01f8, B:59:0x0205, B:30:0x00ce, B:47:0x0186, B:49:0x018e, B:51:0x019b, B:33:0x00f7, B:43:0x0144, B:39:0x0106), top: B:75:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x019b A[Catch: Exception -> 0x0051, c -> 0x02e5, TryCatch #2 {c -> 0x02e5, Exception -> 0x0051, blocks: (B:17:0x004c, B:67:0x026a, B:69:0x027a, B:70:0x027e, B:24:0x0078, B:63:0x024b, B:27:0x00a8, B:55:0x01e5, B:57:0x01f8, B:59:0x0205, B:30:0x00ce, B:47:0x0186, B:49:0x018e, B:51:0x019b, B:33:0x00f7, B:43:0x0144, B:39:0x0106), top: B:75:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01de  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f8 A[Catch: Exception -> 0x0051, c -> 0x02e5, TryCatch #2 {c -> 0x02e5, Exception -> 0x0051, blocks: (B:17:0x004c, B:67:0x026a, B:69:0x027a, B:70:0x027e, B:24:0x0078, B:63:0x024b, B:27:0x00a8, B:55:0x01e5, B:57:0x01f8, B:59:0x0205, B:30:0x00ce, B:47:0x0186, B:49:0x018e, B:51:0x019b, B:33:0x00f7, B:43:0x0144, B:39:0x0106), top: B:75:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0205 A[Catch: Exception -> 0x0051, c -> 0x02e5, TryCatch #2 {c -> 0x02e5, Exception -> 0x0051, blocks: (B:17:0x004c, B:67:0x026a, B:69:0x027a, B:70:0x027e, B:24:0x0078, B:63:0x024b, B:27:0x00a8, B:55:0x01e5, B:57:0x01f8, B:59:0x0205, B:30:0x00ce, B:47:0x0186, B:49:0x018e, B:51:0x019b, B:33:0x00f7, B:43:0x0144, B:39:0x0106), top: B:75:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0242  */
    /* JADX WARN: Code duplicated, block: B:62:0x0243  */
    /* JADX WARN: Code duplicated, block: B:66:0x0266  */
    /* JADX WARN: Code duplicated, block: B:69:0x027a A[Catch: Exception -> 0x0051, c -> 0x02e5, TryCatch #2 {c -> 0x02e5, Exception -> 0x0051, blocks: (B:17:0x004c, B:67:0x026a, B:69:0x027a, B:70:0x027e, B:24:0x0078, B:63:0x024b, B:27:0x00a8, B:55:0x01e5, B:57:0x01f8, B:59:0x0205, B:30:0x00ce, B:47:0x0186, B:49:0x018e, B:51:0x019b, B:33:0x00f7, B:43:0x0144, B:39:0x0106), top: B:75:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public final Object m20111b(TufConfiguration tufConfiguration, TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, C7224m c7224m, C7605k1 c7605k1, C6803g0 c6803g0, C7616p0 c7616p0, C7616p0 c7616p1, AbstractC9529c abstractC9529c) {
        C10780i c10780i;
        Function1 function1;
        Function3 function3;
        List list;
        TufConfiguration tufConfiguration2;
        Function2 function2;
        Function1 function4;
        C10782k c10782k;
        TufSignedMetadata tufSignedMetadata3;
        Function2 function5;
        TufSignedMetadata tufSignedMetadata4;
        Function2 function6;
        Function2 function7;
        List list2;
        TufConfiguration tufConfiguration3;
        Function3 function8;
        TufSignedMetadata tufSignedMetadata5;
        C10782k c10782k2;
        TufSignedMetadata tufSignedMetadata6;
        Pair pairM22178b;
        Function2 function9;
        Object objM20112c;
        C10782k c10782k3;
        TufSignedMetadata tufSignedMetadata7;
        TufSignedMetadata tufSignedMetadata8;
        Function2 function10;
        List list3;
        C10780i c10780i2;
        TufSignedMetadata tufSignedMetadata9;
        Function3 function11;
        Function2 function12;
        TufSignedMetadata snapshot;
        Pair pairM22179c;
        TufSignedMetadata tufSignedMetadata10;
        List list4;
        Object objM20116g;
        C10782k c10782k4;
        TufSignedMetadata tufSignedMetadata11;
        List list5;
        TufSignedMetadata tufSignedMetadata12;
        TufSignedMetadata tufSignedMetadata13;
        TufConfiguration tufConfiguration4;
        TufSignedMetadata tufSignedMetadata14;
        Object objM20115f;
        TufSignedMetadata tufSignedMetadata15;
        TufConfiguration tufConfiguration5;
        String localPath;
        if (abstractC9529c instanceof C10780i) {
            c10780i = (C10780i) abstractC9529c;
            int i11 = c10780i.f43024h2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10780i.f43024h2 = i11 - Integer.MIN_VALUE;
            } else {
                c10780i = new C10780i(this, abstractC9529c);
            }
        } else {
            c10780i = new C10780i(this, abstractC9529c);
        }
        C10780i c10780i3 = c10780i;
        Object objM20113d = c10780i3.f43021Z;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10780i3.f43024h2;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM20113d);
                TufSignedMetadata tufSignedMetadata16 = tufSignedMetadata2 == null ? tufSignedMetadata : tufSignedMetadata2;
                ArrayList arrayList = new ArrayList();
                c10780i3.f43022e = this;
                c10780i3.f43023f = tufConfiguration;
                c10780i3.f43025s = tufSignedMetadata;
                c10780i3.f43014H = c7224m;
                c10780i3.f43015L = c7605k1;
                c10780i3.f43016M = c6803g0;
                c10780i3.f43017Q = c7616p0;
                function1 = c7616p1;
                c10780i3.f43019X = function1;
                c10780i3.f43020Y = arrayList;
                c10780i3.f43024h2 = 1;
                Object objM20114e = m20114e(tufSignedMetadata, tufSignedMetadata16, c7224m, c7605k1, c10780i3);
                if (objM20114e != enumC9174a) {
                    function3 = c7605k1;
                    objM20113d = objM20114e;
                    list = arrayList;
                    tufConfiguration2 = tufConfiguration;
                    function2 = c6803g0;
                    function4 = c7616p0;
                    c10782k = this;
                    tufSignedMetadata3 = tufSignedMetadata;
                    function5 = c7224m;
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                list = (List) c10780i3.f43020Y;
                Function1 function13 = (Function1) c10780i3.f43019X;
                function4 = (Function1) c10780i3.f43017Q;
                function2 = (Function2) c10780i3.f43016M;
                function3 = (Function3) c10780i3.f43015L;
                function5 = (Function2) c10780i3.f43014H;
                tufSignedMetadata3 = (TufSignedMetadata) c10780i3.f43025s;
                tufConfiguration2 = (TufConfiguration) c10780i3.f43023f;
                c10782k = (C10782k) c10780i3.f43022e;
                AbstractC11267qe.m20542b(objM20113d);
                function1 = function13;
            } else {
                if (i12 == 2) {
                    tufSignedMetadata4 = (TufSignedMetadata) c10780i3.f43019X;
                    list2 = (List) c10780i3.f43017Q;
                    function7 = (Function2) c10780i3.f43016M;
                    function8 = (Function3) c10780i3.f43015L;
                    function6 = (Function2) c10780i3.f43014H;
                    tufSignedMetadata5 = (TufSignedMetadata) c10780i3.f43025s;
                    tufConfiguration3 = (TufConfiguration) c10780i3.f43023f;
                    c10782k2 = (C10782k) c10780i3.f43022e;
                    AbstractC11267qe.m20542b(objM20113d);
                    tufSignedMetadata6 = (TufSignedMetadata) objM20113d;
                    pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata6);
                    if (pairM22178b == null) {
                        return new TufMetadataUpdateResult.SnapshotVerificationFailure(new IllegalStateException("timestamp.json missing snapshot metadata reference"));
                    }
                    String str = (String) pairM22178b.f28131a;
                    TufFileMeta tufFileMeta = (TufFileMeta) pairM22178b.f28132b;
                    c10780i3.f43022e = c10782k2;
                    c10780i3.f43023f = tufConfiguration3;
                    c10780i3.f43025s = tufSignedMetadata5;
                    c10780i3.f43014H = function6;
                    c10780i3.f43015L = function8;
                    c10780i3.f43016M = function7;
                    c10780i3.f43017Q = list2;
                    c10780i3.f43019X = tufSignedMetadata4;
                    c10780i3.f43020Y = tufSignedMetadata6;
                    c10780i3.f43024h2 = 3;
                    TufSignedMetadata tufSignedMetadata17 = tufSignedMetadata4;
                    List list6 = list2;
                    function9 = function7;
                    C10780i c10780i4 = c10780i3;
                    Function2 function14 = function6;
                    TufSignedMetadata tufSignedMetadata18 = tufSignedMetadata5;
                    C10782k c10782k5 = c10782k2;
                    objM20112c = c10782k5.m20112c(tufSignedMetadata17, tufSignedMetadata18, str, tufFileMeta, function14, function9, list6, c10780i4);
                    c10782k3 = c10782k5;
                    tufSignedMetadata7 = tufSignedMetadata17;
                    tufSignedMetadata8 = tufSignedMetadata18;
                    function10 = function14;
                    list3 = list6;
                    c10780i2 = c10780i4;
                    if (objM20112c == enumC9174a) {
                        objM20113d = objM20112c;
                        tufSignedMetadata9 = tufSignedMetadata6;
                        function11 = function8;
                        function12 = function9;
                        snapshot = (TufSignedMetadata) objM20113d;
                        AbstractC6405j.m14278f(snapshot, "snapshot");
                        pairM22179c = AbstractC12665ua.m22179c(snapshot.getMeta(), TufMetadataRole.TARGETS);
                        if (pairM22179c == null) {
                            return new TufMetadataUpdateResult.TargetsVerificationFailure(new IllegalStateException("snapshot metadata missing targets reference"));
                        }
                        String str2 = (String) pairM22179c.f28131a;
                        TufFileMeta tufFileMeta2 = (TufFileMeta) pairM22179c.f28132b;
                        c10780i2.f43022e = c10782k3;
                        c10780i2.f43023f = tufConfiguration3;
                        c10780i2.f43025s = function11;
                        c10780i2.f43014H = list3;
                        c10780i2.f43015L = tufSignedMetadata7;
                        c10780i2.f43016M = tufSignedMetadata9;
                        c10780i2.f43017Q = snapshot;
                        c10780i2.f43019X = null;
                        c10780i2.f43020Y = null;
                        c10780i2.f43024h2 = 4;
                        tufSignedMetadata10 = tufSignedMetadata7;
                        list4 = list3;
                        C10780i c10780i5 = c10780i2;
                        C10782k c10782k6 = c10782k3;
                        objM20116g = c10782k6.m20116g(tufSignedMetadata10, tufSignedMetadata8, str2, tufFileMeta2, function10, function12, list4, c10780i5);
                        c10782k4 = c10782k6;
                        c10780i3 = c10780i5;
                        if (objM20116g != enumC9174a) {
                            tufSignedMetadata11 = tufSignedMetadata9;
                            list5 = list4;
                            tufSignedMetadata12 = tufSignedMetadata10;
                            tufSignedMetadata13 = snapshot;
                            objM20113d = objM20116g;
                            tufConfiguration4 = tufConfiguration3;
                            tufSignedMetadata14 = (TufSignedMetadata) objM20113d;
                            c10780i3.f43022e = tufConfiguration4;
                            c10780i3.f43023f = tufSignedMetadata12;
                            c10780i3.f43025s = tufSignedMetadata11;
                            c10780i3.f43014H = tufSignedMetadata13;
                            c10780i3.f43015L = tufSignedMetadata14;
                            c10780i3.f43016M = null;
                            c10780i3.f43017Q = null;
                            c10780i3.f43024h2 = 5;
                            objM20115f = c10782k4.m20115f(list5, function11, c10780i3);
                            if (objM20115f != enumC9174a) {
                                objM20113d = objM20115f;
                                tufSignedMetadata15 = tufSignedMetadata14;
                                tufConfiguration5 = tufConfiguration4;
                            }
                        }
                    }
                    return enumC9174a;
                }
                if (i12 == 3) {
                    tufSignedMetadata9 = (TufSignedMetadata) c10780i3.f43020Y;
                    tufSignedMetadata7 = (TufSignedMetadata) c10780i3.f43019X;
                    list3 = (List) c10780i3.f43017Q;
                    function12 = (Function2) c10780i3.f43016M;
                    function11 = (Function3) c10780i3.f43015L;
                    function10 = (Function2) c10780i3.f43014H;
                    tufSignedMetadata8 = (TufSignedMetadata) c10780i3.f43025s;
                    tufConfiguration3 = (TufConfiguration) c10780i3.f43023f;
                    c10782k3 = (C10782k) c10780i3.f43022e;
                    AbstractC11267qe.m20542b(objM20113d);
                    c10780i2 = c10780i3;
                    snapshot = (TufSignedMetadata) objM20113d;
                    AbstractC6405j.m14278f(snapshot, "snapshot");
                    pairM22179c = AbstractC12665ua.m22179c(snapshot.getMeta(), TufMetadataRole.TARGETS);
                    if (pairM22179c == null) {
                        return new TufMetadataUpdateResult.TargetsVerificationFailure(new IllegalStateException("snapshot metadata missing targets reference"));
                    }
                    String str3 = (String) pairM22179c.f28131a;
                    TufFileMeta tufFileMeta3 = (TufFileMeta) pairM22179c.f28132b;
                    c10780i2.f43022e = c10782k3;
                    c10780i2.f43023f = tufConfiguration3;
                    c10780i2.f43025s = function11;
                    c10780i2.f43014H = list3;
                    c10780i2.f43015L = tufSignedMetadata7;
                    c10780i2.f43016M = tufSignedMetadata9;
                    c10780i2.f43017Q = snapshot;
                    c10780i2.f43019X = null;
                    c10780i2.f43020Y = null;
                    c10780i2.f43024h2 = 4;
                    tufSignedMetadata10 = tufSignedMetadata7;
                    list4 = list3;
                    C10780i c10780i6 = c10780i2;
                    C10782k c10782k7 = c10782k3;
                    objM20116g = c10782k7.m20116g(tufSignedMetadata10, tufSignedMetadata8, str3, tufFileMeta3, function10, function12, list4, c10780i6);
                    c10782k4 = c10782k7;
                    c10780i3 = c10780i6;
                    if (objM20116g != enumC9174a) {
                        tufSignedMetadata11 = tufSignedMetadata9;
                        list5 = list4;
                        tufSignedMetadata12 = tufSignedMetadata10;
                        tufSignedMetadata13 = snapshot;
                        objM20113d = objM20116g;
                        tufConfiguration4 = tufConfiguration3;
                        tufSignedMetadata14 = (TufSignedMetadata) objM20113d;
                        c10780i3.f43022e = tufConfiguration4;
                        c10780i3.f43023f = tufSignedMetadata12;
                        c10780i3.f43025s = tufSignedMetadata11;
                        c10780i3.f43014H = tufSignedMetadata13;
                        c10780i3.f43015L = tufSignedMetadata14;
                        c10780i3.f43016M = null;
                        c10780i3.f43017Q = null;
                        c10780i3.f43024h2 = 5;
                        objM20115f = c10782k4.m20115f(list5, function11, c10780i3);
                        if (objM20115f != enumC9174a) {
                            objM20113d = objM20115f;
                            tufSignedMetadata15 = tufSignedMetadata14;
                            tufConfiguration5 = tufConfiguration4;
                        }
                    }
                    return enumC9174a;
                }
                if (i12 == 4) {
                    TufSignedMetadata tufSignedMetadata19 = (TufSignedMetadata) c10780i3.f43017Q;
                    TufSignedMetadata tufSignedMetadata20 = (TufSignedMetadata) c10780i3.f43016M;
                    TufSignedMetadata tufSignedMetadata21 = (TufSignedMetadata) c10780i3.f43015L;
                    List list7 = (List) c10780i3.f43014H;
                    function11 = (Function3) c10780i3.f43025s;
                    tufConfiguration4 = (TufConfiguration) c10780i3.f43023f;
                    c10782k4 = (C10782k) c10780i3.f43022e;
                    AbstractC11267qe.m20542b(objM20113d);
                    tufSignedMetadata13 = tufSignedMetadata19;
                    list5 = list7;
                    tufSignedMetadata12 = tufSignedMetadata21;
                    tufSignedMetadata11 = tufSignedMetadata20;
                    tufSignedMetadata14 = (TufSignedMetadata) objM20113d;
                    c10780i3.f43022e = tufConfiguration4;
                    c10780i3.f43023f = tufSignedMetadata12;
                    c10780i3.f43025s = tufSignedMetadata11;
                    c10780i3.f43014H = tufSignedMetadata13;
                    c10780i3.f43015L = tufSignedMetadata14;
                    c10780i3.f43016M = null;
                    c10780i3.f43017Q = null;
                    c10780i3.f43024h2 = 5;
                    objM20115f = c10782k4.m20115f(list5, function11, c10780i3);
                    if (objM20115f != enumC9174a) {
                        objM20113d = objM20115f;
                        tufSignedMetadata15 = tufSignedMetadata14;
                        tufConfiguration5 = tufConfiguration4;
                    }
                    return enumC9174a;
                }
                if (i12 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tufSignedMetadata15 = (TufSignedMetadata) c10780i3.f43015L;
                tufSignedMetadata13 = (TufSignedMetadata) c10780i3.f43014H;
                tufSignedMetadata11 = (TufSignedMetadata) c10780i3.f43025s;
                tufSignedMetadata12 = (TufSignedMetadata) c10780i3.f43023f;
                tufConfiguration5 = (TufConfiguration) c10780i3.f43022e;
                AbstractC11267qe.m20542b(objM20113d);
            }
            Map map = (Map) objM20113d;
            localPath = (String) map.get(tufSignedMetadata12.getFileName());
            if (localPath == null) {
                localPath = tufSignedMetadata12.getLocalPath();
            }
            TufMetadataBundle tufMetadataBundle = new TufMetadataBundle(tufConfiguration5, TufSignedMetadata.m10364a(tufSignedMetadata12, null, localPath, 3967), TufSignedMetadata.m10364a(tufSignedMetadata11, null, (String) map.get(TufMetadataRole.TIMESTAMP_FILE), 3967), TufSignedMetadata.m10364a(tufSignedMetadata13, null, (String) map.get(tufSignedMetadata13.getFileName()), 3967), TufSignedMetadata.m10364a(tufSignedMetadata15, null, (String) map.get(tufSignedMetadata15.getFileName()), 3967));
            AbstractC4012c.m11453e("TufMetadataUpdater", "TUF metadata chain validated successfully");
            return new TufMetadataUpdateResult.Success(tufMetadataBundle);
            TufSignedMetadata tufSignedMetadata22 = (TufSignedMetadata) objM20113d;
            c10780i3.f43022e = c10782k;
            c10780i3.f43023f = tufConfiguration2;
            c10780i3.f43025s = tufSignedMetadata3;
            c10780i3.f43014H = function5;
            c10780i3.f43015L = function3;
            c10780i3.f43016M = function2;
            c10780i3.f43017Q = list;
            c10780i3.f43019X = tufSignedMetadata22;
            c10780i3.f43020Y = null;
            c10780i3.f43024h2 = 2;
            List list8 = list;
            Function2 function15 = function2;
            C10782k c10782k8 = c10782k;
            Function2 function16 = function5;
            TufSignedMetadata tufSignedMetadata23 = tufSignedMetadata3;
            objM20113d = c10782k8.m20113d(tufSignedMetadata22, tufSignedMetadata23, function16, function15, function4, function1, list8, c10780i3);
            tufSignedMetadata4 = tufSignedMetadata22;
            function6 = function16;
            function7 = function15;
            list2 = list8;
            c10780i3 = c10780i3;
            if (objM20113d != enumC9174a) {
                tufConfiguration3 = tufConfiguration2;
                function8 = function3;
                tufSignedMetadata5 = tufSignedMetadata23;
                c10782k2 = c10782k8;
                tufSignedMetadata6 = (TufSignedMetadata) objM20113d;
                pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata6);
                if (pairM22178b == null) {
                    return new TufMetadataUpdateResult.SnapshotVerificationFailure(new IllegalStateException("timestamp.json missing snapshot metadata reference"));
                }
                String str4 = (String) pairM22178b.f28131a;
                TufFileMeta tufFileMeta4 = (TufFileMeta) pairM22178b.f28132b;
                c10780i3.f43022e = c10782k2;
                c10780i3.f43023f = tufConfiguration3;
                c10780i3.f43025s = tufSignedMetadata5;
                c10780i3.f43014H = function6;
                c10780i3.f43015L = function8;
                c10780i3.f43016M = function7;
                c10780i3.f43017Q = list2;
                c10780i3.f43019X = tufSignedMetadata4;
                c10780i3.f43020Y = tufSignedMetadata6;
                c10780i3.f43024h2 = 3;
                TufSignedMetadata tufSignedMetadata110 = tufSignedMetadata4;
                List list9 = list2;
                function9 = function7;
                C10780i c10780i7 = c10780i3;
                Function2 function17 = function6;
                TufSignedMetadata tufSignedMetadata111 = tufSignedMetadata5;
                C10782k c10782k9 = c10782k2;
                objM20112c = c10782k9.m20112c(tufSignedMetadata110, tufSignedMetadata111, str4, tufFileMeta4, function17, function9, list9, c10780i7);
                c10782k3 = c10782k9;
                tufSignedMetadata7 = tufSignedMetadata110;
                tufSignedMetadata8 = tufSignedMetadata111;
                function10 = function17;
                list3 = list9;
                c10780i2 = c10780i7;
                if (objM20112c == enumC9174a) {
                    objM20113d = objM20112c;
                    tufSignedMetadata9 = tufSignedMetadata6;
                    function11 = function8;
                    function12 = function9;
                    snapshot = (TufSignedMetadata) objM20113d;
                    AbstractC6405j.m14278f(snapshot, "snapshot");
                    pairM22179c = AbstractC12665ua.m22179c(snapshot.getMeta(), TufMetadataRole.TARGETS);
                    if (pairM22179c == null) {
                        return new TufMetadataUpdateResult.TargetsVerificationFailure(new IllegalStateException("snapshot metadata missing targets reference"));
                    }
                    String str5 = (String) pairM22179c.f28131a;
                    TufFileMeta tufFileMeta5 = (TufFileMeta) pairM22179c.f28132b;
                    c10780i2.f43022e = c10782k3;
                    c10780i2.f43023f = tufConfiguration3;
                    c10780i2.f43025s = function11;
                    c10780i2.f43014H = list3;
                    c10780i2.f43015L = tufSignedMetadata7;
                    c10780i2.f43016M = tufSignedMetadata9;
                    c10780i2.f43017Q = snapshot;
                    c10780i2.f43019X = null;
                    c10780i2.f43020Y = null;
                    c10780i2.f43024h2 = 4;
                    tufSignedMetadata10 = tufSignedMetadata7;
                    list4 = list3;
                    C10780i c10780i8 = c10780i2;
                    C10782k c10782k10 = c10782k3;
                    objM20116g = c10782k10.m20116g(tufSignedMetadata10, tufSignedMetadata8, str5, tufFileMeta5, function10, function12, list4, c10780i8);
                    c10782k4 = c10782k10;
                    c10780i3 = c10780i8;
                    if (objM20116g != enumC9174a) {
                        tufSignedMetadata11 = tufSignedMetadata9;
                        list5 = list4;
                        tufSignedMetadata12 = tufSignedMetadata10;
                        tufSignedMetadata13 = snapshot;
                        objM20113d = objM20116g;
                        tufConfiguration4 = tufConfiguration3;
                        tufSignedMetadata14 = (TufSignedMetadata) objM20113d;
                        c10780i3.f43022e = tufConfiguration4;
                        c10780i3.f43023f = tufSignedMetadata12;
                        c10780i3.f43025s = tufSignedMetadata11;
                        c10780i3.f43014H = tufSignedMetadata13;
                        c10780i3.f43015L = tufSignedMetadata14;
                        c10780i3.f43016M = null;
                        c10780i3.f43017Q = null;
                        c10780i3.f43024h2 = 5;
                        objM20115f = c10782k4.m20115f(list5, function11, c10780i3);
                        if (objM20115f != enumC9174a) {
                            objM20113d = objM20115f;
                            tufSignedMetadata15 = tufSignedMetadata14;
                            tufConfiguration5 = tufConfiguration4;
                            Map map2 = (Map) objM20113d;
                            localPath = (String) map2.get(tufSignedMetadata12.getFileName());
                            if (localPath == null) {
                                localPath = tufSignedMetadata12.getLocalPath();
                            }
                            TufMetadataBundle tufMetadataBundle2 = new TufMetadataBundle(tufConfiguration5, TufSignedMetadata.m10364a(tufSignedMetadata12, null, localPath, 3967), TufSignedMetadata.m10364a(tufSignedMetadata11, null, (String) map2.get(TufMetadataRole.TIMESTAMP_FILE), 3967), TufSignedMetadata.m10364a(tufSignedMetadata13, null, (String) map2.get(tufSignedMetadata13.getFileName()), 3967), TufSignedMetadata.m10364a(tufSignedMetadata15, null, (String) map2.get(tufSignedMetadata15.getFileName()), 3967));
                            AbstractC4012c.m11453e("TufMetadataUpdater", "TUF metadata chain validated successfully");
                            return new TufMetadataUpdateResult.Success(tufMetadataBundle2);
                        }
                    }
                }
            }
            return enumC9174a;
        } catch (C10774c unused) {
            AbstractC4012c.m11453e("TufMetadataUpdater", "TUF metadata unchanged — skipping update");
            return TufMetadataUpdateResult.Unchanged.INSTANCE;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("TufMetadataUpdater", "TUF metadata update failed: " + e2.getMessage(), null);
            return new TufMetadataUpdateResult.UnknownFailure(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m20112c(TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, String str, TufFileMeta tufFileMeta, Function2 function2, Function2 function3, List list, AbstractC9529c abstractC9529c) throws C8250i {
        C10775d c10775d;
        String str2;
        TufFileMeta tufFileMeta2;
        TufSignedMetadata tufSignedMetadata3;
        byte[] bArr;
        TufSignedMetadata tufSignedMetadata4;
        List list2;
        C10782k c10782k;
        TufSignedMetadata tufSignedMetadata5;
        Integer num;
        if (abstractC9529c instanceof C10775d) {
            c10775d = (C10775d) abstractC9529c;
            int i11 = c10775d.f42967V1;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10775d.f42967V1 = i11 - Integer.MIN_VALUE;
            } else {
                c10775d = new C10775d(this, abstractC9529c);
            }
        } else {
            c10775d = new C10775d(this, abstractC9529c);
        }
        Object objInvoke = c10775d.f42969Y;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10775d.f42967V1;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvoke);
            c10775d.f42971e = this;
            c10775d.f42972f = tufSignedMetadata;
            c10775d.f42973s = tufSignedMetadata2;
            c10775d.f42963H = str;
            c10775d.f42964L = tufFileMeta;
            c10775d.f42965M = function3;
            c10775d.f42966Q = list;
            c10775d.f42967V1 = 1;
            objInvoke = function2.invoke(str, c10775d);
            if (objInvoke != obj) {
            }
            return obj;
        }
        if (i12 == 1) {
            list = (List) c10775d.f42966Q;
            function3 = (Function2) c10775d.f42965M;
            tufFileMeta = c10775d.f42964L;
            str = c10775d.f42963H;
            tufSignedMetadata2 = c10775d.f42973s;
            tufSignedMetadata = c10775d.f42972f;
            this = c10775d.f42971e;
            AbstractC11267qe.m20542b(objInvoke);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tufSignedMetadata5 = c10775d.f42968X;
            bArr = (byte[]) c10775d.f42966Q;
            list2 = (List) c10775d.f42965M;
            tufFileMeta2 = c10775d.f42964L;
            str2 = c10775d.f42963H;
            tufSignedMetadata4 = c10775d.f42973s;
            tufSignedMetadata3 = c10775d.f42972f;
            c10782k = c10775d.f42971e;
            AbstractC11267qe.m20542b(objInvoke);
        }
        num = (Integer) objInvoke;
        if (num != null || tufSignedMetadata5.getVersion() >= num.intValue()) {
            c10782k.f43035a.getClass();
            C10783l.m20119c(tufSignedMetadata5, tufSignedMetadata4);
            c10782k.f43035a.getClass();
            C10783l.m20120d(tufSignedMetadata5, tufSignedMetadata3, tufFileMeta2);
            list2.add(new Pair(str2, bArr));
            return tufSignedMetadata5;
        }
        throw new C8250i("Snapshot rollback rejected: remote " + tufSignedMetadata5.getVersion() + " < local " + num, 0);
        byte[] bArr2 = (byte[]) objInvoke;
        if (bArr2 == null) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Failed to download ", str));
        }
        TufMetadataRole tufMetadataRole = TufMetadataRole.SNAPSHOT;
        TufSignedMetadata tufSignedMetadataM22177a = AbstractC12665ua.m22177a(tufMetadataRole, str, bArr2);
        if (tufSignedMetadataM22177a.getVersion() != tufFileMeta.getVersion()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(tufFileMeta.getVersion(), tufSignedMetadataM22177a.getVersion(), "Snapshot version mismatch: expected ", ", got ").toString());
        }
        c10775d.f42971e = this;
        c10775d.f42972f = tufSignedMetadata;
        c10775d.f42973s = tufSignedMetadata2;
        c10775d.f42963H = str;
        c10775d.f42964L = tufFileMeta;
        c10775d.f42965M = list;
        c10775d.f42966Q = bArr2;
        c10775d.f42968X = tufSignedMetadataM22177a;
        c10775d.f42967V1 = 2;
        objInvoke = function3.invoke(tufMetadataRole, c10775d);
        if (objInvoke != obj) {
            TufFileMeta tufFileMeta3 = tufFileMeta;
            str2 = str;
            tufFileMeta2 = tufFileMeta3;
            tufSignedMetadata3 = tufSignedMetadata;
            bArr = bArr2;
            tufSignedMetadata4 = tufSignedMetadata2;
            list2 = list;
            c10782k = this;
            tufSignedMetadata5 = tufSignedMetadataM22177a;
            num = (Integer) objInvoke;
            if (num != null) {
            }
            c10782k.f43035a.getClass();
            C10783l.m20119c(tufSignedMetadata5, tufSignedMetadata4);
            c10782k.f43035a.getClass();
            C10783l.m20120d(tufSignedMetadata5, tufSignedMetadata3, tufFileMeta2);
            list2.add(new Pair(str2, bArr));
            return tufSignedMetadata5;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0196  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x0202  */
    /* JADX WARN: Code duplicated, block: B:69:0x0218  */
    /* JADX WARN: Code duplicated, block: B:71:0x0220  */
    /* JADX WARN: Code duplicated, block: B:76:0x0241  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x025d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0262  */
    /* JADX WARN: Code duplicated, block: B:88:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r20v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: d */
    public final Object m20113d(TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, Function2 function2, Function2 function3, Function1 function1, Function1 function4, List list, AbstractC9529c abstractC9529c) throws C10774c, C8250i {
        C10777f c10777f;
        Function2 function5;
        Function1 function6;
        C10782k c10782k;
        String str;
        TufSignedMetadata root;
        Function1 function7;
        TufSignedMetadata tufSignedMetadata3;
        List list2;
        ?? r11;
        List list3;
        TufSignedMetadata tufSignedMetadata4;
        Function1 function8;
        String str2;
        C10782k c10782k2;
        Integer num;
        Object objInvoke;
        Integer num2;
        String str3;
        List list4;
        TufSignedMetadata tufSignedMetadata5;
        TufSignedMetadata tufSignedMetadata6;
        C10782k c10782k3;
        C10782k c10782k4;
        Integer num3;
        TufSignedMetadata tufSignedMetadata7;
        ?? r5;
        String str4;
        List list5;
        TufSignedMetadata tufSignedMetadata8;
        TufSignedMetadata tufSignedMetadata9;
        Instant expires;
        Map keys;
        TufRoleDelegation tufRoleDelegation;
        TufSignedMetadata tufSignedMetadata10;
        Pair pairM22178b;
        TufFileMeta tufFileMeta;
        Pair pairM22178b2;
        TufFileMeta tufFileMeta2;
        if (abstractC9529c instanceof C10777f) {
            c10777f = (C10777f) abstractC9529c;
            int i11 = c10777f.f42995h2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10777f.f42995h2 = i11 - Integer.MIN_VALUE;
            } else {
                c10777f = new C10777f(this, abstractC9529c);
            }
        } else {
            c10777f = new C10777f(this, abstractC9529c);
        }
        Object obj = c10777f.f42992Z;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10777f.f42995h2;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c10777f.f42993e = this;
            c10777f.f42994f = tufSignedMetadata;
            c10777f.f42996s = tufSignedMetadata2;
            function5 = function3;
            c10777f.f42985H = function5;
            function6 = function1;
            c10777f.f42986L = function6;
            c10777f.f42987M = function4;
            c10777f.f42988Q = list;
            c10777f.f42990X = TufMetadataRole.TIMESTAMP_FILE;
            c10777f.f42995h2 = 1;
            Object objInvoke2 = function2.invoke(TufMetadataRole.TIMESTAMP_FILE, c10777f);
            if (objInvoke2 != enumC9174a) {
                c10782k = this;
                str = TufMetadataRole.TIMESTAMP_FILE;
                root = tufSignedMetadata;
                obj = objInvoke2;
                function7 = function4;
                tufSignedMetadata3 = tufSignedMetadata2;
                list2 = list;
            }
            return enumC9174a;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    num3 = (Integer) c10777f.f42990X;
                    tufSignedMetadata7 = (TufSignedMetadata) c10777f.f42988Q;
                    byte[] bArr = (byte[]) c10777f.f42987M;
                    str4 = (String) c10777f.f42986L;
                    list5 = (List) c10777f.f42985H;
                    tufSignedMetadata8 = c10777f.f42996s;
                    tufSignedMetadata9 = c10777f.f42994f;
                    c10782k4 = c10777f.f42993e;
                    AbstractC11267qe.m20542b(obj);
                    r5 = bArr;
                    if (!((Boolean) obj).booleanValue()) {
                        throw new C10774c();
                    }
                    num = num3;
                    c10782k2 = c10782k4;
                    tufSignedMetadata3 = tufSignedMetadata8;
                    root = tufSignedMetadata9;
                    str2 = str4;
                    list3 = list5;
                    r11 = r5;
                    tufSignedMetadata4 = tufSignedMetadata7;
                    c10782k2.f43035a.getClass();
                    C10783l.m20119c(tufSignedMetadata4, tufSignedMetadata3);
                    c10782k2.f43035a.getClass();
                    AbstractC6405j.m14278f(root, "root");
                    expires = tufSignedMetadata4.getExpires();
                    if (expires != null) {
                        throw new C8250i(tufSignedMetadata4.getRole() + " metadata expired at " + expires, 0);
                    }
                    keys = root.getKeys();
                    tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
                    if (tufRoleDelegation == null) {
                        throw new C8250i("Root missing timestamp role delegation", 0);
                    }
                    C10783l.m20122f(tufSignedMetadata4, keys, tufRoleDelegation);
                    if (num == null) {
                    }
                    list3.add(new Pair(str2, r11));
                    return tufSignedMetadata4;
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c10782k2 = (C10782k) c10777f.f42991Y;
                num2 = (Integer) c10777f.f42990X;
                tufSignedMetadata4 = (TufSignedMetadata) c10777f.f42988Q;
                byte[] bArr2 = (byte[]) c10777f.f42987M;
                str3 = (String) c10777f.f42986L;
                list4 = (List) c10777f.f42985H;
                tufSignedMetadata5 = c10777f.f42996s;
                tufSignedMetadata6 = c10777f.f42994f;
                c10782k3 = c10777f.f42993e;
                AbstractC11267qe.m20542b(obj);
                r11 = bArr2;
                tufSignedMetadata10 = (TufSignedMetadata) obj;
                c10782k2.getClass();
                if (tufSignedMetadata10 != null) {
                    pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata10);
                    if (pairM22178b != null) {
                        throw new C8250i("Persisted timestamp missing snapshot metadata reference", 0);
                    }
                    tufFileMeta = (TufFileMeta) pairM22178b.f28132b;
                    pairM22178b2 = AbstractC12665ua.m22178b(tufSignedMetadata4);
                    if (pairM22178b2 != null) {
                        throw new C8250i("Timestamp missing snapshot metadata reference", 0);
                    }
                    tufFileMeta2 = (TufFileMeta) pairM22178b2.f28132b;
                    if (tufFileMeta.getVersion() > tufFileMeta2.getVersion()) {
                        throw new C8250i(AbstractC6317a.m14163g(tufFileMeta2.getVersion(), tufFileMeta.getVersion(), "Timestamp fast-forward rejected: snapshot version ", " < persisted "), 0);
                    }
                }
                c10782k2 = c10782k3;
                num = num2;
                tufSignedMetadata3 = tufSignedMetadata5;
                root = tufSignedMetadata6;
                list3 = list4;
                str2 = str3;
                c10782k2.f43035a.getClass();
                C10783l.m20119c(tufSignedMetadata4, tufSignedMetadata3);
                c10782k2.f43035a.getClass();
                AbstractC6405j.m14278f(root, "root");
                expires = tufSignedMetadata4.getExpires();
                if (expires != null && Instant.now().isAfter(expires)) {
                    throw new C8250i(tufSignedMetadata4.getRole() + " metadata expired at " + expires, 0);
                }
                keys = root.getKeys();
                tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
                if (tufRoleDelegation == null) {
                    throw new C8250i("Root missing timestamp role delegation", 0);
                }
                C10783l.m20122f(tufSignedMetadata4, keys, tufRoleDelegation);
                if (num == null && tufSignedMetadata4.getVersion() == num.intValue()) {
                    return tufSignedMetadata4;
                }
                list3.add(new Pair(str2, r11));
                return tufSignedMetadata4;
            }
            TufSignedMetadata tufSignedMetadata11 = (TufSignedMetadata) c10777f.f42991Y;
            byte[] bArr3 = (byte[]) c10777f.f42990X;
            str2 = (String) c10777f.f42988Q;
            list3 = (List) c10777f.f42987M;
            function8 = (Function1) c10777f.f42986L;
            function6 = (Function1) c10777f.f42985H;
            tufSignedMetadata3 = c10777f.f42996s;
            root = c10777f.f42994f;
            c10782k = c10777f.f42993e;
            AbstractC11267qe.m20542b(obj);
            r11 = bArr3;
            tufSignedMetadata4 = tufSignedMetadata11;
            c10782k2 = c10782k;
            num = (Integer) obj;
            if (num == null && tufSignedMetadata4.getVersion() < num.intValue()) {
                throw new C8250i("Timestamp rollback rejected: remote " + tufSignedMetadata4.getVersion() + " < local " + num, 0);
            }
            if (num != null || tufSignedMetadata4.getVersion() != num.intValue()) {
                if (num != null && tufSignedMetadata4.getVersion() > num.intValue()) {
                    c10777f.f42993e = c10782k2;
                    c10777f.f42994f = root;
                    c10777f.f42996s = tufSignedMetadata3;
                    c10777f.f42985H = list3;
                    c10777f.f42986L = str2;
                    c10777f.f42987M = r11;
                    c10777f.f42988Q = tufSignedMetadata4;
                    c10777f.f42990X = num;
                    c10777f.f42991Y = c10782k2;
                    c10777f.f42995h2 = 4;
                    objInvoke = function6.invoke(c10777f);
                    if (objInvoke != enumC9174a) {
                        num2 = num;
                        obj = objInvoke;
                        str3 = str2;
                        list4 = list3;
                        tufSignedMetadata5 = tufSignedMetadata3;
                        tufSignedMetadata6 = root;
                        c10782k3 = c10782k2;
                        r11 = r11;
                        tufSignedMetadata10 = (TufSignedMetadata) obj;
                        c10782k2.getClass();
                        if (tufSignedMetadata10 != null) {
                            pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata10);
                            if (pairM22178b != null) {
                                throw new C8250i("Persisted timestamp missing snapshot metadata reference", 0);
                            }
                            tufFileMeta = (TufFileMeta) pairM22178b.f28132b;
                            pairM22178b2 = AbstractC12665ua.m22178b(tufSignedMetadata4);
                            if (pairM22178b2 != null) {
                                throw new C8250i("Timestamp missing snapshot metadata reference", 0);
                            }
                            tufFileMeta2 = (TufFileMeta) pairM22178b2.f28132b;
                            if (tufFileMeta.getVersion() > tufFileMeta2.getVersion()) {
                                throw new C8250i(AbstractC6317a.m14163g(tufFileMeta2.getVersion(), tufFileMeta.getVersion(), "Timestamp fast-forward rejected: snapshot version ", " < persisted "), 0);
                            }
                        }
                        c10782k2 = c10782k3;
                        num = num2;
                        tufSignedMetadata3 = tufSignedMetadata5;
                        root = tufSignedMetadata6;
                        list3 = list4;
                        str2 = str3;
                    }
                }
                c10782k2.f43035a.getClass();
                C10783l.m20119c(tufSignedMetadata4, tufSignedMetadata3);
                c10782k2.f43035a.getClass();
                AbstractC6405j.m14278f(root, "root");
                expires = tufSignedMetadata4.getExpires();
                if (expires != null) {
                    throw new C8250i(tufSignedMetadata4.getRole() + " metadata expired at " + expires, 0);
                }
                keys = root.getKeys();
                tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
                if (tufRoleDelegation == null) {
                    throw new C8250i("Root missing timestamp role delegation", 0);
                }
                C10783l.m20122f(tufSignedMetadata4, keys, tufRoleDelegation);
                if (num == null) {
                }
                list3.add(new Pair(str2, r11));
                return tufSignedMetadata4;
            }
            c10777f.f42993e = c10782k2;
            c10777f.f42994f = root;
            c10777f.f42996s = tufSignedMetadata3;
            c10777f.f42985H = list3;
            c10777f.f42986L = str2;
            c10777f.f42987M = r11;
            c10777f.f42988Q = tufSignedMetadata4;
            c10777f.f42990X = num;
            c10777f.f42991Y = null;
            c10777f.f42995h2 = 3;
            Object objInvoke3 = function8.invoke(c10777f);
            if (objInvoke3 != enumC9174a) {
                c10782k4 = c10782k2;
                num3 = num;
                obj = objInvoke3;
                tufSignedMetadata7 = tufSignedMetadata4;
                r5 = r11;
                str4 = str2;
                list5 = list3;
                tufSignedMetadata8 = tufSignedMetadata3;
                tufSignedMetadata9 = root;
                if (!((Boolean) obj).booleanValue()) {
                    throw new C10774c();
                }
                num = num3;
                c10782k2 = c10782k4;
                tufSignedMetadata3 = tufSignedMetadata8;
                root = tufSignedMetadata9;
                str2 = str4;
                list3 = list5;
                r11 = r5;
                tufSignedMetadata4 = tufSignedMetadata7;
                c10782k2.f43035a.getClass();
                C10783l.m20119c(tufSignedMetadata4, tufSignedMetadata3);
                c10782k2.f43035a.getClass();
                AbstractC6405j.m14278f(root, "root");
                expires = tufSignedMetadata4.getExpires();
                if (expires != null) {
                    throw new C8250i(tufSignedMetadata4.getRole() + " metadata expired at " + expires, 0);
                }
                keys = root.getKeys();
                tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
                if (tufRoleDelegation == null) {
                    throw new C8250i("Root missing timestamp role delegation", 0);
                }
                C10783l.m20122f(tufSignedMetadata4, keys, tufRoleDelegation);
                if (num == null) {
                }
                list3.add(new Pair(str2, r11));
                return tufSignedMetadata4;
            }
            return enumC9174a;
        }
        str = (String) c10777f.f42990X;
        list2 = (List) c10777f.f42988Q;
        function7 = (Function1) c10777f.f42987M;
        Function1 function9 = (Function1) c10777f.f42986L;
        Function2 function10 = (Function2) c10777f.f42985H;
        tufSignedMetadata3 = c10777f.f42996s;
        root = c10777f.f42994f;
        c10782k = c10777f.f42993e;
        AbstractC11267qe.m20542b(obj);
        function6 = function9;
        function5 = function10;
        ?? r1 = (byte[]) obj;
        if (r1 == 0) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Failed to download ", str));
        }
        TufMetadataRole tufMetadataRole = TufMetadataRole.TIMESTAMP;
        TufSignedMetadata tufSignedMetadataM22177a = AbstractC12665ua.m22177a(tufMetadataRole, str, r1);
        c10777f.f42993e = c10782k;
        c10777f.f42994f = root;
        c10777f.f42996s = tufSignedMetadata3;
        c10777f.f42985H = function6;
        c10777f.f42986L = function7;
        c10777f.f42987M = list2;
        c10777f.f42988Q = str;
        c10777f.f42990X = r1;
        c10777f.f42991Y = tufSignedMetadataM22177a;
        c10777f.f42995h2 = 2;
        Object objInvoke4 = function5.invoke(tufMetadataRole, c10777f);
        if (objInvoke4 != enumC9174a) {
            r11 = r1;
            obj = objInvoke4;
            list3 = list2;
            tufSignedMetadata4 = tufSignedMetadataM22177a;
            function8 = function7;
            str2 = str;
            c10782k2 = c10782k;
            num = (Integer) obj;
            if (num == null) {
            }
            if (num != null) {
                if (num != null) {
                    c10777f.f42993e = c10782k2;
                    c10777f.f42994f = root;
                    c10777f.f42996s = tufSignedMetadata3;
                    c10777f.f42985H = list3;
                    c10777f.f42986L = str2;
                    c10777f.f42987M = r11;
                    c10777f.f42988Q = tufSignedMetadata4;
                    c10777f.f42990X = num;
                    c10777f.f42991Y = c10782k2;
                    c10777f.f42995h2 = 4;
                    objInvoke = function6.invoke(c10777f);
                    if (objInvoke != enumC9174a) {
                        num2 = num;
                        obj = objInvoke;
                        str3 = str2;
                        list4 = list3;
                        tufSignedMetadata5 = tufSignedMetadata3;
                        tufSignedMetadata6 = root;
                        c10782k3 = c10782k2;
                        r11 = r11;
                        tufSignedMetadata10 = (TufSignedMetadata) obj;
                        c10782k2.getClass();
                        if (tufSignedMetadata10 != null) {
                            pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata10);
                            if (pairM22178b != null) {
                                throw new C8250i("Persisted timestamp missing snapshot metadata reference", 0);
                            }
                            tufFileMeta = (TufFileMeta) pairM22178b.f28132b;
                            pairM22178b2 = AbstractC12665ua.m22178b(tufSignedMetadata4);
                            if (pairM22178b2 != null) {
                                throw new C8250i("Timestamp missing snapshot metadata reference", 0);
                            }
                            tufFileMeta2 = (TufFileMeta) pairM22178b2.f28132b;
                            if (tufFileMeta.getVersion() > tufFileMeta2.getVersion()) {
                                throw new C8250i(AbstractC6317a.m14163g(tufFileMeta2.getVersion(), tufFileMeta.getVersion(), "Timestamp fast-forward rejected: snapshot version ", " < persisted "), 0);
                            }
                        }
                        c10782k2 = c10782k3;
                        num = num2;
                        tufSignedMetadata3 = tufSignedMetadata5;
                        root = tufSignedMetadata6;
                        list3 = list4;
                        str2 = str3;
                    }
                }
            } else if (num != null) {
                c10777f.f42993e = c10782k2;
                c10777f.f42994f = root;
                c10777f.f42996s = tufSignedMetadata3;
                c10777f.f42985H = list3;
                c10777f.f42986L = str2;
                c10777f.f42987M = r11;
                c10777f.f42988Q = tufSignedMetadata4;
                c10777f.f42990X = num;
                c10777f.f42991Y = c10782k2;
                c10777f.f42995h2 = 4;
                objInvoke = function6.invoke(c10777f);
                if (objInvoke != enumC9174a) {
                    num2 = num;
                    obj = objInvoke;
                    str3 = str2;
                    list4 = list3;
                    tufSignedMetadata5 = tufSignedMetadata3;
                    tufSignedMetadata6 = root;
                    c10782k3 = c10782k2;
                    r11 = r11;
                    tufSignedMetadata10 = (TufSignedMetadata) obj;
                    c10782k2.getClass();
                    if (tufSignedMetadata10 != null) {
                        pairM22178b = AbstractC12665ua.m22178b(tufSignedMetadata10);
                        if (pairM22178b != null) {
                            throw new C8250i("Persisted timestamp missing snapshot metadata reference", 0);
                        }
                        tufFileMeta = (TufFileMeta) pairM22178b.f28132b;
                        pairM22178b2 = AbstractC12665ua.m22178b(tufSignedMetadata4);
                        if (pairM22178b2 != null) {
                            throw new C8250i("Timestamp missing snapshot metadata reference", 0);
                        }
                        tufFileMeta2 = (TufFileMeta) pairM22178b2.f28132b;
                        if (tufFileMeta.getVersion() > tufFileMeta2.getVersion()) {
                            throw new C8250i(AbstractC6317a.m14163g(tufFileMeta2.getVersion(), tufFileMeta.getVersion(), "Timestamp fast-forward rejected: snapshot version ", " < persisted "), 0);
                        }
                    }
                    c10782k2 = c10782k3;
                    num = num2;
                    tufSignedMetadata3 = tufSignedMetadata5;
                    root = tufSignedMetadata6;
                    list3 = list4;
                    str2 = str3;
                }
            }
            c10782k2.f43035a.getClass();
            C10783l.m20119c(tufSignedMetadata4, tufSignedMetadata3);
            c10782k2.f43035a.getClass();
            AbstractC6405j.m14278f(root, "root");
            expires = tufSignedMetadata4.getExpires();
            if (expires != null) {
                throw new C8250i(tufSignedMetadata4.getRole() + " metadata expired at " + expires, 0);
            }
            keys = root.getKeys();
            tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
            if (tufRoleDelegation == null) {
                throw new C8250i("Root missing timestamp role delegation", 0);
            }
            C10783l.m20122f(tufSignedMetadata4, keys, tufRoleDelegation);
            if (num == null) {
            }
            list3.add(new Pair(str2, r11));
            return tufSignedMetadata4;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r13 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e6, code lost:
    
        if (r13 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e8, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e6 -> B:34:0x00e9). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m20114e(TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, Function2 function2, Function3 function3, AbstractC9529c abstractC9529c) throws C8250i {
        C10781j c10781j;
        TufSignedMetadata tufSignedMetadata3;
        String str;
        int i11;
        int i12;
        Function3 function4;
        TufSignedMetadata tufSignedMetadata4;
        Map map;
        String strM10359a;
        TufSignedMetadata tufSignedMetadata5;
        byte[] rawBytes;
        if (abstractC9529c instanceof C10781j) {
            c10781j = (C10781j) abstractC9529c;
            int i13 = c10781j.f43031Y;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c10781j.f43031Y = i13 - Integer.MIN_VALUE;
            } else {
                c10781j = new C10781j(this, abstractC9529c);
            }
        } else {
            c10781j = new C10781j(this, abstractC9529c);
        }
        Object objM20110a = c10781j.f43029Q;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c10781j.f43031Y;
        if (i14 != 0) {
            if (i14 == 1) {
                function3 = (Function3) c10781j.f43026H;
                tufSignedMetadata2 = (TufSignedMetadata) c10781j.f43034s;
                tufSignedMetadata = c10781j.f43033f;
                this = (C10782k) c10781j.f43032e;
                AbstractC11267qe.m20542b(objM20110a);
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = c10781j.f43028M;
                i11 = c10781j.f43027L;
                str = (String) c10781j.f43026H;
                map = (Map) c10781j.f43034s;
                tufSignedMetadata4 = c10781j.f43033f;
                function4 = (Function3) c10781j.f43032e;
                AbstractC11267qe.m20542b(objM20110a);
            }
            String str2 = (String) objM20110a;
            if (i11 == tufSignedMetadata4.getVersion()) {
                str = str2;
            }
            if (i11 == i12) {
                tufSignedMetadata3 = tufSignedMetadata4;
                return TufSignedMetadata.m10364a(tufSignedMetadata3, null, str, 3967);
            }
            i11++;
            strM10359a = TufMetadataRole.ROOT.m10359a(new Integer(i11));
            tufSignedMetadata5 = (TufSignedMetadata) map.get(new Integer(i11));
            if (tufSignedMetadata5 != null || (rawBytes = tufSignedMetadata5.getRawBytes()) == null) {
                throw new IllegalStateException(AbstractC2834b.m8492i("Missing root bytes for ", strM10359a));
            }
            c10781j.f43032e = function4;
            c10781j.f43033f = tufSignedMetadata4;
            c10781j.f43034s = map;
            c10781j.f43026H = str;
            c10781j.f43027L = i11;
            c10781j.f43028M = i12;
            c10781j.f43031Y = 2;
            objM20110a = function4.invoke(strM10359a, rawBytes, c10781j);
        } else {
            AbstractC11267qe.m20542b(objM20110a);
            c10781j.f43032e = this;
            c10781j.f43033f = tufSignedMetadata;
            c10781j.f43034s = tufSignedMetadata2;
            c10781j.f43026H = function3;
            c10781j.f43031Y = 1;
            objM20110a = m20110a(tufSignedMetadata2, function2, c10781j);
        }
        Pair pair = (Pair) objM20110a;
        tufSignedMetadata3 = (TufSignedMetadata) pair.f28131a;
        Map map2 = (Map) pair.f28132b;
        if (tufSignedMetadata3.getVersion() < tufSignedMetadata2.getVersion()) {
            throw new C8250i(AbstractC6317a.m14163g(tufSignedMetadata3.getVersion(), tufSignedMetadata2.getVersion(), "Root rollback rejected: remote version ", " < local "), 0);
        }
        if (tufSignedMetadata3.getVersion() == tufSignedMetadata2.getVersion()) {
            return tufSignedMetadata2;
        }
        C10783l c10783l = this.f43035a;
        C9275a1 c9275a1 = new C9275a1(5, map2);
        c10783l.getClass();
        C10783l.m20121e(tufSignedMetadata, tufSignedMetadata2, tufSignedMetadata3, c9275a1);
        this.f43035a.getClass();
        C10783l.m20119c(tufSignedMetadata3, tufSignedMetadata);
        int version = tufSignedMetadata2.getVersion() + 1;
        int version2 = tufSignedMetadata3.getVersion();
        if (version <= version2) {
            i11 = version;
            i12 = version2;
            function4 = function3;
            str = null;
            tufSignedMetadata4 = tufSignedMetadata3;
            map = map2;
            strM10359a = TufMetadataRole.ROOT.m10359a(new Integer(i11));
            tufSignedMetadata5 = (TufSignedMetadata) map.get(new Integer(i11));
            if (tufSignedMetadata5 != null) {
            }
            throw new IllegalStateException(AbstractC2834b.m8492i("Missing root bytes for ", strM10359a));
        }
        str = null;
        return TufSignedMetadata.m10364a(tufSignedMetadata3, null, str, 3967);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0070 -> B:21:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m20115f(java.util.List r6, kotlin.jvm.functions.Function3 r7, su.AbstractC9529c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof p507vq.C10779h
            if (r0 == 0) goto L13
            r0 = r8
            vq.h r0 = (p507vq.C10779h) r0
            int r1 = r0.f43010X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43010X = r1
            goto L18
        L13:
            vq.h r0 = new vq.h
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.f43008M
            ru.a r8 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r1 = r0.f43010X
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.String r6 = r0.f43007L
            java.util.Map r7 = r0.f43006H
            java.util.Iterator r1 = r0.f43013s
            java.util.Map r3 = r0.f43012f
            kotlin.jvm.functions.Function3 r4 = r0.f43011e
            p522w9.AbstractC11267qe.m20542b(r5)
            goto L74
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            p522w9.AbstractC11267qe.m20542b(r5)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
            r1 = r7
            r7 = r5
            r5 = r1
            r1 = r6
        L49:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L7a
            java.lang.Object r6 = r1.next()
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r3 = r6.f28131a
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r6 = r6.f28132b
            byte[] r6 = (byte[]) r6
            r0.f43011e = r5
            r0.f43012f = r7
            r0.f43013s = r1
            r0.f43006H = r7
            r0.f43007L = r3
            r0.f43010X = r2
            java.lang.Object r6 = r5.invoke(r3, r6, r0)
            if (r6 != r8) goto L70
            return r8
        L70:
            r4 = r5
            r5 = r6
            r6 = r3
            r3 = r7
        L74:
            r7.put(r6, r5)
            r7 = r3
            r5 = r4
            goto L49
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p507vq.C10782k.m20115f(java.util.List, kotlin.jvm.functions.Function3, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m20116g(TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, String str, TufFileMeta tufFileMeta, Function2 function2, Function2 function3, List list, AbstractC9529c abstractC9529c) throws C8250i {
        C10776e c10776e;
        String str2;
        TufFileMeta tufFileMeta2;
        TufSignedMetadata tufSignedMetadata3;
        byte[] bArr;
        TufSignedMetadata tufSignedMetadata4;
        List list2;
        C10782k c10782k;
        TufSignedMetadata tufSignedMetadata5;
        Integer num;
        if (abstractC9529c instanceof C10776e) {
            c10776e = (C10776e) abstractC9529c;
            int i11 = c10776e.f42978V1;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10776e.f42978V1 = i11 - Integer.MIN_VALUE;
            } else {
                c10776e = new C10776e(this, abstractC9529c);
            }
        } else {
            c10776e = new C10776e(this, abstractC9529c);
        }
        Object objInvoke = c10776e.f42980Y;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10776e.f42978V1;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvoke);
            c10776e.f42982e = this;
            c10776e.f42983f = tufSignedMetadata;
            c10776e.f42984s = tufSignedMetadata2;
            c10776e.f42974H = str;
            c10776e.f42975L = tufFileMeta;
            c10776e.f42976M = function3;
            c10776e.f42977Q = list;
            c10776e.f42978V1 = 1;
            objInvoke = function2.invoke(str, c10776e);
            if (objInvoke != obj) {
            }
            return obj;
        }
        if (i12 == 1) {
            list = (List) c10776e.f42977Q;
            function3 = (Function2) c10776e.f42976M;
            tufFileMeta = c10776e.f42975L;
            str = c10776e.f42974H;
            tufSignedMetadata2 = c10776e.f42984s;
            tufSignedMetadata = c10776e.f42983f;
            this = c10776e.f42982e;
            AbstractC11267qe.m20542b(objInvoke);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tufSignedMetadata5 = c10776e.f42979X;
            bArr = (byte[]) c10776e.f42977Q;
            list2 = (List) c10776e.f42976M;
            tufFileMeta2 = c10776e.f42975L;
            str2 = c10776e.f42974H;
            tufSignedMetadata4 = c10776e.f42984s;
            tufSignedMetadata3 = c10776e.f42983f;
            c10782k = c10776e.f42982e;
            AbstractC11267qe.m20542b(objInvoke);
        }
        num = (Integer) objInvoke;
        if (num != null || tufSignedMetadata5.getVersion() >= num.intValue()) {
            c10782k.f43035a.getClass();
            C10783l.m20119c(tufSignedMetadata5, tufSignedMetadata4);
            c10782k.f43035a.getClass();
            C10783l.m20126j(tufSignedMetadata5, tufSignedMetadata3, tufFileMeta2);
            list2.add(new Pair(str2, bArr));
            return tufSignedMetadata5;
        }
        throw new C8250i("Targets rollback rejected: remote " + tufSignedMetadata5.getVersion() + " < local " + num, 0);
        byte[] bArr2 = (byte[]) objInvoke;
        if (bArr2 == null) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Failed to download ", str));
        }
        TufMetadataRole tufMetadataRole = TufMetadataRole.TARGETS;
        TufSignedMetadata tufSignedMetadataM22177a = AbstractC12665ua.m22177a(tufMetadataRole, str, bArr2);
        if (tufSignedMetadataM22177a.getVersion() != tufFileMeta.getVersion()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(tufFileMeta.getVersion(), tufSignedMetadataM22177a.getVersion(), "Targets version mismatch: expected ", ", got ").toString());
        }
        c10776e.f42982e = this;
        c10776e.f42983f = tufSignedMetadata;
        c10776e.f42984s = tufSignedMetadata2;
        c10776e.f42974H = str;
        c10776e.f42975L = tufFileMeta;
        c10776e.f42976M = list;
        c10776e.f42977Q = bArr2;
        c10776e.f42979X = tufSignedMetadataM22177a;
        c10776e.f42978V1 = 2;
        objInvoke = function3.invoke(tufMetadataRole, c10776e);
        if (objInvoke != obj) {
            TufFileMeta tufFileMeta3 = tufFileMeta;
            str2 = str;
            tufFileMeta2 = tufFileMeta3;
            tufSignedMetadata3 = tufSignedMetadata;
            bArr = bArr2;
            tufSignedMetadata4 = tufSignedMetadata2;
            list2 = list;
            c10782k = this;
            tufSignedMetadata5 = tufSignedMetadataM22177a;
            num = (Integer) objInvoke;
            if (num != null) {
            }
            c10782k.f43035a.getClass();
            C10783l.m20119c(tufSignedMetadata5, tufSignedMetadata4);
            c10782k.f43035a.getClass();
            C10783l.m20126j(tufSignedMetadata5, tufSignedMetadata3, tufFileMeta2);
            list2.add(new Pair(str2, bArr));
            return tufSignedMetadata5;
        }
        return obj;
    }
}
