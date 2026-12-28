package aq;

import a10.C0009b;
import af.C0244b;
import ai.C0261d;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.collection.LongSparseArray;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.C0548l0;
import androidx.room.C0656l;
import androidx.room.ExecutorC0625a1;
import ao.C0714t;
import ao.C0715u;
import ar.C0758b;
import b50.AbstractC1062b;
import bw.C1219i;
import c10.C1379q0;
import c10.C1388t0;
import ca.ExecutorC1614l;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IFormat;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.core.domain.model.AnonymousTokens;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.WorkloadServiceType;
import com.sec.spac.core.infra.storage.C3404a;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import fo.C4764c;
import fo.C4767d;
import fo.C4773f;
import fo.C4814s1;
import fo.C4817t1;
import fo.C4818u;
import fo.C4830z;
import g10.InterfaceC5017b;
import h00.C5265x;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import io.grpc.Metadata;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import je.C6146a;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import mq.C7293b;
import mq.RunnableC7292a;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import my.C7414b;
import nc.AbstractC7526f;
import nc.C7521a;
import nc.C7522b;
import nc.C7527g;
import nc.C7528h;
import nc.C7529i;
import nc.C7531k;
import nc.C7532l;
import nc.C7533m;
import nc.C7534n;
import nc.C7536p;
import nc.C7537q;
import nc.C7538r;
import nc.InterfaceC7525e;
import np.C7612n0;
import nu.C7653c;
import nu.C7654d;
import okhttp3.Call;
import okhttp3.Response;
import p004a3.C0076d;
import p004a3.C0078f;
import p008a7.C0158t0;
import p008a7.RunnableC0127e;
import p008a7.RunnableC0139k;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0919r;
import p021ay.C0921r1;
import p021ay.C0934w;
import p021ay.C0940y;
import p023b0.AbstractC0958b;
import p023b0.C0961e;
import p023b0.C0962f;
import p040c0.AbstractC1301s;
import p040c0.InterfaceC1268b0;
import p040c0.InterfaceC1303t;
import p040c0.InterfaceC1312x0;
import p086d7.C3950h;
import p097dn.EnumC4006c;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p106dy.C4067p;
import p106dy.C4068q;
import p115e8.C4206c;
import p115e8.C4208e;
import p137f3.C4544j;
import p143f9.C4678k;
import p143f9.C4679l;
import p195hi.C5422b;
import p197ho.C5436f;
import p197ho.C5447q;
import p197ho.C5450t;
import p197ho.C5452v;
import p200hv.C5478g;
import p201hw.C5480a;
import p201hw.InterfaceC5484e;
import p202hx.C5490c0;
import p202hx.C5495f;
import p202hx.C5500k;
import p202hx.InterfaceC5496g;
import p223ip.AbstractC5824b;
import p233j4.C6048d;
import p233j4.C6061i;
import p233j4.C6067l;
import p233j4.C6086u0;
import p233j4.C6093y;
import p233j4.InterfaceC6062i0;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6133j;
import p240jc.AbstractC6137n;
import p240jc.AbstractC6139p;
import p240jc.AbstractC6140q;
import p240jc.AbstractC6142s;
import p240jc.C6124a;
import p240jc.C6125b;
import p240jc.C6126c;
import p240jc.C6127d;
import p240jc.C6128e;
import p240jc.C6129f;
import p240jc.C6131h;
import p240jc.C6132i;
import p240jc.C6135l;
import p240jc.C6138o;
import p240jc.C6141r;
import p240jc.C6143t;
import p240jc.C6144u;
import p240jc.C6145v;
import p240jc.EnumC6136m;
import p244jq.C6181a;
import p244jq.C6182b;
import p251jx.C6216i;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p261kb.RunnableC6343c;
import p266ko.C6384b;
import p266ko.C6385c;
import p266ko.C6388f;
import p266ko.C6390h;
import p266ko.C6391i;
import p271kx.C6445e;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.C6455o;
import p291ln.AbstractC6787x;
import p295lx.AbstractC7022x;
import p306m8.C7238b;
import p328nw.C7679r;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p328nw.InterfaceC7677p;
import p335o3.InterfaceMenuItemC7790a;
import p336o4.C7809p;
import p336o4.C7812s;
import p342oc.AbstractC7853a;
import p342oc.C7862j;
import p342oc.C7873u;
import p366p4.C8119a;
import p366p4.C8120b;
import p373pc.C8218c;
import p373pc.InterfaceC8219d;
import p376pp.C8243b;
import p376pp.C8245d;
import p392qc.AbstractC8564e;
import p392qc.C8566g;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.C8626f1;
import p403qr.C8633i;
import p403qr.C8642l;
import p403qr.C8668t1;
import p403qr.C8671u1;
import p403qr.C8676w0;
import p403qr.C8682y0;
import p407qw.C8724a;
import p417r7.C8914b;
import p430rr.AbstractC9027h5;
import p430rr.C9122v2;
import p430rr.InterfaceC9083p5;
import p432rv.C9188c0;
import p432rv.C9191d0;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p442s7.AbstractC9417d;
import p442s7.C9424k;
import p449t.AbstractC9604b;
import p449t.C9608f;
import p449t.InterfaceC9603a;
import p464u.MenuC9947k;
import p464u.MenuC9962z;
import p464u.MenuItemC9954r;
import p472u7.C10047a;
import p472u7.C10050d;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10193m5;
import p474u9.AbstractC10267t7;
import p474u9.AbstractC10306x6;
import p474u9.AbstractC10308x8;
import p474u9.AbstractC10326z6;
import p488uv.C10458r0;
import p489uw.C10469b;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p504vm.C10762a;
import p513vy.AbstractC10866h0;
import p513vy.InterfaceC10861f;
import p522w9.AbstractC11019dc;
import p522w9.AbstractC11132jc;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p522w9.AbstractC11400y1;
import p532wv.C11523a;
import p545x9.AbstractC11854q8;
import p545x9.AbstractC11878s8;
import p545x9.AbstractC11960z6;
import p557xo.AbstractC12055s;
import p557xo.C12050n;
import p557xo.C12053q;
import p557xo.C12054r;
import p578y9.AbstractC12417gd;
import p600z.C12935e;
import p600z.C12938f0;
import pw.C8309h0;
import pw.C8315k;
import pw.C8339w;
import q00.C8483m;
import r00.C8820c;
import ru.EnumC9174a;
import rw.C9246h;
import rw.InterfaceC9244f;
import su.AbstractC9529c;
import sv.InterfaceC9536b;
import tm.C9809a;
import x00.C11592b;
import zw.C13188a;
import zw.C13194f;
import zw.C13197i;
import zw.C13207s;
import zw.C13209u;
import zw.C13214z;

/* JADX INFO: renamed from: aq.b0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0726b0 implements InterfaceC1312x0, InterfaceC5017b, InterfaceC5496g, InterfaceC7525e, InterfaceC10861f, InterfaceC7677p, InterfaceC7675n, InterfaceC7676o, InterfaceC9603a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3518a;

    /* JADX INFO: renamed from: b */
    public Object f3519b;

    /* JADX INFO: renamed from: c */
    public Object f3520c;

    /* JADX INFO: renamed from: d */
    public Object f3521d;

    /* JADX INFO: renamed from: e */
    public Object f3522e;

    public /* synthetic */ C0726b0(int i11, Object obj) {
        this.f3518a = i11;
        this.f3519b = obj;
    }

    /* JADX INFO: renamed from: A */
    public static final void m2214A(C0726b0 c0726b0, String str, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3, C6146a c6146a, Function2 function2) {
        boolean z9;
        if (c6146a != null) {
            synchronized (c6146a.f27439b) {
                z9 = c6146a.f27438a;
            }
            if (z9 && atomicBoolean2.compareAndSet(false, true)) {
                try {
                    m2217I(c0726b0, str, atomicBoolean, "Request cancelled by caller", 800017);
                    if (function2 != null) {
                        function2.invoke("Request cancelled by caller", 800017);
                    }
                } finally {
                    m2216C(atomicBoolean3, c6146a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m2215B(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C6146a c6146a, Function0 function0) {
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                function0.invoke();
            } finally {
                m2216C(atomicBoolean2, c6146a);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m2216C(AtomicBoolean atomicBoolean, C6146a c6146a) {
        if (!atomicBoolean.compareAndSet(true, false) || c6146a == null) {
            return;
        }
        synchronized (c6146a.f27439b) {
            c6146a.f27440c = null;
        }
    }

    /* JADX INFO: renamed from: I */
    public static final void m2217I(C0726b0 c0726b0, String str, AtomicBoolean atomicBoolean, String str2, Integer num) {
        c0726b0.getClass();
        if (str != null && atomicBoolean.compareAndSet(false, true)) {
            Object objMo11473c = ((C4061j) c0726b0.f3522e).mo11473c(new C0730d0(str, str2, num));
            if (objMo11473c instanceof C4067p) {
                Throwable thM11509a = C4068q.m11509a(objMo11473c);
                AbstractC4012c.m11454f("Request", AbstractC2834b.m8492i("Failed to queue SPAC transparency report failure: ", thM11509a != null ? thM11509a.getMessage() : null), C4068q.m11509a(objMo11473c));
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static Metadata m2218q(C5450t c5450t) {
        Metadata metadata = new Metadata();
        int iM12997t = c5450t.m12997t();
        C8633i c8633i = Metadata.f25846e;
        BitSet bitSet = AbstractC8608a1.f36298d;
        metadata.m13231h(new C8676w0("grpc-status", c8633i), String.valueOf(iM12997t));
        String strM12996s = c5450t.m12996s();
        AbstractC6405j.m14275c(strM12996s);
        if (strM12996s.length() > 0) {
            metadata.m13231h(new C8676w0("grpc-message", c8633i), strM12996s);
        }
        Map mapM12998u = c5450t.m12998u();
        AbstractC6405j.m14277e(mapM12998u, "getOriginResponseTrailerMap(...)");
        for (Map.Entry entry : mapM12998u.entrySet()) {
            String str = (String) entry.getKey();
            C5452v c5452v = (C5452v) entry.getValue();
            AbstractC4012c.m11451c("OhttpResponseMessageBuilder", "Processing trailer - Key: " + str);
            if (c5452v.m13003w()) {
                metadata.m13231h(new C8676w0(str, Metadata.f25846e), c5452v.m13001u());
            } else if (c5452v.m13002v()) {
                metadata.m13231h(new C8682y0(str, Metadata.f25845d), c5452v.m13000s().m10584v());
            }
        }
        return metadata;
    }

    /* JADX INFO: renamed from: z */
    public static Pair m2219z(String str, ArrayList arrayList, C12050n chatParams, boolean z9, AnonymousTokens anonymousTokens, PublicMetadata publicMetadata) {
        int i11 = 0;
        if (!AbstractC6405j.m14274b(str, WorkloadServiceType.JIEUM.getValue())) {
            throw new C8245d(AbstractC2834b.m8492i("Unknown service type: ", str), 800300, 0);
        }
        byte[] ottSalt = anonymousTokens.getSalt();
        byte[] tgt = anonymousTokens.getTgt();
        AbstractC6405j.m14278f(chatParams, "chatParams");
        AbstractC6405j.m14278f(ottSalt, "ottSalt");
        AbstractC6405j.m14278f(tgt, "tgt");
        ArrayList arrayList2 = new ArrayList();
        C6390h c6390hM14250v = C6391i.m14250v();
        C6384b c6384bM14245v = C6385c.m14245v();
        C3454h c3454hM19538a = AbstractC10267t7.m19538a(ottSalt);
        c6384bM14245v.m10468c();
        C6385c.m14243t((C6385c) c6384bM14245v.f19181b, c3454hM19538a);
        C3454h c3454hM19538a2 = AbstractC10267t7.m19538a(tgt);
        c6384bM14245v.m10468c();
        C6385c.m14242s((C6385c) c6384bM14245v.f19181b, c3454hM19538a2);
        C0714t c0714tM2199y = C0715u.m2199y();
        c0714tM2199y.m2195i(publicMetadata.getTokenValidationPolicyId());
        c0714tM2199y.m2194g(publicMetadata.getExpiresAtSeconds());
        c0714tM2199y.m2193f(publicMetadata.getAppId());
        byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
        AbstractC6405j.m14277e(c3454hM10582h, "copyFrom(...)");
        c6384bM14245v.m10468c();
        C6385c.m14244u((C6385c) c6384bM14245v.f19181b, c3454hM10582h);
        C6385c c6385c = (C6385c) c6384bM14245v.m10466a();
        c6390hM14250v.m10468c();
        C6391i.m14247s((C6391i) c6390hM14250v.f19181b, c6385c);
        byte[] bArrM10433c2 = ((C6391i) c6390hM14250v.m10466a()).m10433c();
        int length = bArrM10433c2.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.put(bArrM10433c2);
        byte[] bArrArray = byteBufferAllocate.array();
        AbstractC6405j.m14277e(bArrArray, "array(...)");
        arrayList2.add(bArrArray);
        C4764c c4764cM12305w = C4830z.m12305w();
        String str2 = chatParams.f45889a;
        c4764cM12305w.m10468c();
        C4830z.m12301s((C4830z) c4764cM12305w.f19181b, str2);
        c4764cM12305w.m12213f(AbstractC6787x.m14980a(Double.valueOf(Double.parseDouble(String.format(Locale.ROOT, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(chatParams.f45893e.doubleValue())}, 1))))), "temperature");
        int iIntValue = chatParams.f45892d.intValue();
        if (iIntValue > 0) {
            c4764cM12305w.m12213f(AbstractC6787x.m14980a(Double.valueOf(iIntValue)), "max_tokens");
        }
        for (Map.Entry entry : chatParams.f45894f.entrySet()) {
            c4764cM12305w.m12213f(AbstractC6787x.m14980a(entry.getValue()), (String) entry.getKey());
        }
        c4764cM12305w.m10468c();
        C4830z.m12304v((C4830z) c4764cM12305w.f19181b, z9);
        for (AbstractC12055s abstractC12055s : chatParams.f45890b) {
            C4767d c4767dM12226u = C4773f.m12226u();
            String strM21479a = abstractC12055s.mo21478a().m21479a();
            c4767dM12226u.m10468c();
            C4773f.m12224s((C4773f) c4767dM12226u.f19181b, strM21479a);
            if (abstractC12055s instanceof C12053q) {
                AbstractC10193m5.m19467a(c4767dM12226u, ((C12053q) abstractC12055s).f45897a);
            } else {
                if (!(abstractC12055s instanceof C12054r)) {
                    throw new C0436e0(7);
                }
                AbstractC10193m5.m19467a(c4767dM12226u, ((C12054r) abstractC12055s).f45899a);
            }
            C4773f c4773f = (C4773f) c4767dM12226u.m10466a();
            c4764cM12305w.m10468c();
            C4830z.m12302t((C4830z) c4764cM12305w.f19181b, c4773f);
        }
        Iterator it = chatParams.f45895g.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            C4818u.m12270s();
            throw null;
        }
        C4814s1 c4814s1M12269t = C4817t1.m12269t();
        C4830z c4830z = (C4830z) c4764cM12305w.m10466a();
        c4814s1M12269t.m10468c();
        C4817t1.m12268s((C4817t1) c4814s1M12269t.f19181b, c4830z);
        byte[] bArrM10433c3 = ((C4817t1) c4814s1M12269t.m10466a()).m10433c();
        while (i11 < bArrM10433c3.length) {
            int iMin = Math.min(3145728 + i11, bArrM10433c3.length);
            byte[] bArrM15697n = AbstractC7329l.m15697n(i11, iMin, bArrM10433c3);
            C6390h c6390hM14250v2 = C6391i.m14250v();
            C3454h c3454hM19538a3 = AbstractC10267t7.m19538a(bArrM15697n);
            c6390hM14250v2.m10468c();
            C6391i.m14248t((C6391i) c6390hM14250v2.f19181b, c3454hM19538a3);
            byte[] bArrM10433c4 = ((C6391i) c6390hM14250v2.m10466a()).m10433c();
            int length2 = bArrM10433c4.length;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length2 + 4);
            byteBufferAllocate2.putInt(length2);
            byteBufferAllocate2.put(bArrM10433c4);
            byte[] bArrArray2 = byteBufferAllocate2.array();
            AbstractC6405j.m14277e(bArrArray2, "array(...)");
            arrayList2.add(bArrArray2);
            i11 = iMin;
        }
        C6390h c6390hM14250v3 = C6391i.m14250v();
        C6388f c6388f = (C6388f) C6388f.m14246s().m10466a();
        c6390hM14250v3.m10468c();
        C6391i.m14249u((C6391i) c6390hM14250v3.f19181b, c6388f);
        byte[] bArrM10433c5 = ((C6391i) c6390hM14250v3.m10466a()).m10433c();
        int length3 = bArrM10433c5.length;
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(length3 + 4);
        byteBufferAllocate3.putInt(length3);
        byteBufferAllocate3.put(bArrM10433c5);
        byte[] bArrArray3 = byteBufferAllocate3.array();
        AbstractC6405j.m14277e(bArrArray3, "array(...)");
        arrayList2.add(bArrArray3);
        return new Pair(arrayList2, new C0656l(1, C0723a.f3509a, C0723a.class, "parseJieumResponse", "parseJieumResponse([B)Lcom/sec/spac/api/chat/model/ChatCompletionChunk;", 0, 1));
    }

    /* JADX INFO: renamed from: D */
    public void m2220D(Response response) throws IOException {
        int i11 = response.f32778d;
        AbstractC4012c.m11453e("OhttpClient", "Received response with status: " + i11 + " " + response.f32777c);
        AbstractC10866h0 abstractC10866h0 = response.f32781s;
        if (abstractC10866h0 != null) {
            C6181a c6181a = (C6181a) this.f3520c;
            C6455o c6455o = (C6455o) this.f3521d;
            C0726b0 c0726b0 = (C0726b0) this.f3522e;
            try {
                if (response.m16616d()) {
                    try {
                        AbstractC4012c.m11451c("OhttpClient", "Processing response frames");
                        AbstractC11019dc.m20359a(abstractC10866h0.mo2500h(), new C0261d(27, c0726b0, c6455o));
                        AbstractC4012c.m11451c("OhttpClient", "All response frames processed successfully");
                    } catch (Exception e2) {
                        if (AbstractC11132jc.m20429a(e2)) {
                            AbstractC4012c.m11451c("OhttpClient", "Response stream closed with HTTP/2 NO_ERROR: " + e2.getMessage());
                        } else {
                            AbstractC4012c.m11452d("OhttpClient", "Error processing response: " + e2.getMessage(), e2);
                        }
                        c6455o.m14352g(e2);
                    }
                } else {
                    String strM19562c = AbstractC10306x6.m19562c(abstractC10866h0.m20248j());
                    AbstractC4012c.m11454f("OhttpClient", "Received error response: " + i11 + " " + strM19562c, null);
                    IOException iOException = new IOException("HTTP " + i11 + ": " + strM19562c);
                    c6181a.m13990j(iOException);
                    c6455o.m14352g(iOException);
                }
                abstractC10866h0.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(abstractC10866h0, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m2221E(byte[] messageBytes) {
        AbstractC6405j.m14278f(messageBytes, "messageBytes");
        try {
            C5436f c5436fM12969E = C5436f.m12969E(messageBytes);
            AbstractC6405j.m14275c(c5436fM12969E);
            C6455o c6455o = (C6455o) this.f3521d;
            AbstractC8618d abstractC8618d = (AbstractC8618d) c6455o.f28243c;
            C7293b c7293b = (C7293b) c6455o.f28242b;
            if (c5436fM12969E.m12973C()) {
                byte[] bArrM10584v = c5436fM12969E.m12979x().m10584v();
                C0009b c0009b = (C0009b) this.f3520c;
                C4679l c4679l = (C4679l) ((C8642l) this.f3519b).f36396b;
                c0009b.getClass();
                this.f3522e = new C4208e(c4679l, bArrM10584v);
                return;
            }
            int i11 = 2;
            if (c5436fM12969E.m12971A()) {
                byte[] bArrM10584v2 = c5436fM12969E.m12977v().m10584v();
                try {
                    C4208e c4208e = (C4208e) this.f3522e;
                    if (c4208e == null) {
                        throw new C8245d("Response opener not initialized", 800300, 0);
                    }
                    c7293b.f30850v.m4046h(false, new RunnableC0139k(c7293b, c4208e.m11651D(bArrM10584v2), abstractC8618d, c6455o, 6));
                    return;
                } catch (C5265x e2) {
                    throw new C8243b("Failed to decapsulate response chunk", 0, e2, 2);
                }
            }
            if (c5436fM12969E.m12981z()) {
                c7293b.f30850v.m4046h(false, new RunnableC0139k(c7293b, c5436fM12969E.m12976u().m10584v(), abstractC8618d, c6455o, 6));
                return;
            }
            if (c5436fM12969E.m12972B()) {
                byte[] bArrM10584v3 = c5436fM12969E.m12978w().m10584v();
                try {
                    C4208e c4208e2 = (C4208e) this.f3522e;
                    if (c4208e2 == null) {
                        throw new C8245d("Response opener not initialized", 800300, 0);
                    }
                    Map mapM12994s = C5447q.m12993t(c4208e2.m11651D(bArrM10584v3)).m12994s();
                    AbstractC6405j.m14277e(mapM12994s, "getOriginResponseHeaderMap(...)");
                    Metadata metadata = new Metadata();
                    for (Map.Entry entry : mapM12994s.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        C8633i c8633i = Metadata.f25846e;
                        BitSet bitSet = AbstractC8608a1.f36298d;
                        metadata.m13231h(new C8676w0(str, c8633i), str2);
                    }
                    c7293b.f30850v.m4046h(false, new RunnableC6343c(7, abstractC8618d, metadata));
                    return;
                } catch (C3499s0 e11) {
                    throw new C8245d(800009, "Failed to parse response header", e11);
                } catch (C5265x e12) {
                    throw new C8243b("Failed to decapsulate response header", 0, e12, 2);
                }
            }
            if (!c5436fM12969E.m12974D()) {
                AbstractC4012c.m11453e("OhttpResponseMessageBuilder", "Message Type Case: " + c5436fM12969E.m12975t());
                throw new C8245d("Unexpected response type", 800300, 0);
            }
            byte[] bArrM10584v4 = c5436fM12969E.m12980y().m10584v();
            try {
                C4208e c4208e3 = (C4208e) this.f3522e;
                if (c4208e3 == null) {
                    throw new C5265x("Error building response opener");
                }
                C5450t c5450tM12995v = C5450t.m12995v(c4208e3.m11651D(bArrM10584v4));
                AbstractC6405j.m14275c(c5450tM12995v);
                Metadata metadataM2218q = m2218q(c5450tM12995v);
                if (c7293b.f30846r.compareAndSet(false, true)) {
                    c7293b.f30850v.m4046h(true, new RunnableC0127e(metadataM2218q, abstractC8618d, c7293b, 11));
                }
                if (c7293b.f30846r.compareAndSet(false, true)) {
                    c7293b.f30850v.m4046h(true, new RunnableC7292a(abstractC8618d, c7293b, i11));
                }
            } catch (Exception e13) {
                try {
                    C5450t c5450tM12995v2 = C5450t.m12995v(c5436fM12969E.m12980y().m10584v());
                    AbstractC6405j.m14275c(c5450tM12995v2);
                    Metadata metadataM2218q2 = m2218q(c5450tM12995v2);
                    C8668t1 c8668t1M17835d = C8668t1.m17835d(c5450tM12995v2.m12997t());
                    c8668t1M17835d.getClass();
                    c6455o.m14352g(new C8671u1(c8668t1M17835d, metadataM2218q2));
                } catch (Exception unused) {
                    c6455o.m14352g(e13);
                }
            }
        } catch (C3499s0 e14) {
            throw new C8245d(800009, "Failed to parse response", e14);
        }
    }

    /* JADX INFO: renamed from: F */
    public byte[] m2222F(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
        try {
            int i11 = dataInputStream.readInt();
            if (i11 != 1) {
                throw new IOException("Unsupported DB key version: " + i11);
            }
            int i12 = dataInputStream.readInt();
            if (1 > i12 || i12 >= 17) {
                throw new IOException("Invalid IV length: " + i12);
            }
            byte[] bArr = new byte[i12];
            dataInputStream.readFully(bArr);
            int i13 = dataInputStream.readInt();
            if (1 > i13 || i13 >= 65) {
                throw new IOException("Invalid ciphertext length: " + i13);
            }
            byte[] bArr2 = new byte[i13];
            dataInputStream.readFully(bArr2);
            if (dataInputStream.read() != -1) {
                throw new IOException("Wrapped database key file contains trailing data");
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, (Key) ((Function0) this.f3520c).invoke(), new GCMParameterSpec(128, bArr));
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            AbstractC6405j.m14277e(bArrDoFinal, "doFinal(...)");
            dataInputStream.close();
            return bArrDoFinal;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(dataInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public void m2223G(AbstractC6130g abstractC6130g) {
        ((C4544j) ((C4679l) this.f3519b).f22897b).m11973a(abstractC6130g);
    }

    /* JADX INFO: renamed from: H */
    public byte[] m2224H() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        File fileM2225J = m2225J();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (Key) ((Function0) this.f3520c).invoke());
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] iv2 = cipher.getIV();
        File file = new File(fileM2225J.getParentFile(), AbstractC10177l0.m19441g(fileM2225J.getName(), ".tmp"));
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file), SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
        try {
            dataOutputStream.writeInt(1);
            dataOutputStream.writeInt(iv2.length);
            dataOutputStream.write(iv2);
            dataOutputStream.writeInt(bArrDoFinal.length);
            dataOutputStream.write(bArrDoFinal);
            dataOutputStream.close();
            file.setReadable(true, true);
            file.setWritable(true, true);
            file.setExecutable(false, false);
            if (file.renameTo(fileM2225J)) {
                return bArr;
            }
            file.delete();
            throw new IOException("Failed to persist wrapped DB key");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(dataOutputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public File m2225J() {
        return new File(((Context) this.f3521d).getNoBackupFilesDir(), "com.sec.spac.sdk.db.key");
    }

    /* JADX INFO: renamed from: K */
    public void m2226K(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C12938f0) this.f3520c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                m2226K(arrayList2.get(i11), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX INFO: renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m2227L(AbstractC9529c abstractC9529c) {
        C6061i c6061i;
        C6048d c6048d;
        C6093y c6093y = (C6093y) this.f3522e;
        if (abstractC9529c instanceof C6061i) {
            c6061i = (C6061i) abstractC9529c;
            int i11 = c6061i.f27036s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6061i.f27036s = i11 - Integer.MIN_VALUE;
            } else {
                c6061i = new C6061i(this, abstractC9529c);
            }
        } else {
            c6061i = new C6061i(this, abstractC9529c);
        }
        Object objM13870g = c6061i.f27034e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6061i.f27036s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13870g);
            List list = (List) this.f3521d;
            if (list == null || list.isEmpty()) {
                c6061i.f27036s = 1;
                objM13870g = C6093y.m13870g(c6093y, false, c6061i);
            } else {
                InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                C6067l c6067l = new C6067l(c6093y, this, null);
                c6061i.f27036s = 2;
                objM13870g = interfaceC6062i0M13871h.mo13853c(c6067l, c6061i);
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(objM13870g);
            c6048d = (C6048d) objM13870g;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13870g);
            c6048d = (C6048d) objM13870g;
        }
        c6093y.f27167h.m11671c0(c6048d);
        return Unit.f28134a;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: M */
    public InterfaceC7676o mo422M(C10473f c10473f) {
        return ((C1219i) this.f3519b).mo422M(c10473f);
    }

    /* JADX INFO: renamed from: N */
    public void m2228N(Runnable runnable) {
        ((ExecutorC0625a1) this.f3519b).execute(runnable);
    }

    /* JADX INFO: renamed from: O */
    public byte[] m2229O(int i11, byte[] bArr, byte[] bArr2) {
        C8483m c8483m = ((C8820c) this.f3520c).f36780a;
        if (i11 > 65536) {
            throw new IllegalArgumentException("Expand length cannot be larger than 2^16");
        }
        c8483m.mo535f(new C1379q0(bArr, true, null, bArr2));
        byte[] bArr3 = new byte[i11];
        c8483m.mo537h(i11, bArr3);
        return bArr3;
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: P */
    public void mo2230P(Object obj) {
        ((ArrayList) this.f3519b).add(C10762a.m20088v((C10762a) this.f3520c, (C10473f) this.f3521d, obj));
    }

    /* JADX INFO: renamed from: Q */
    public synchronized C9424k m2231Q(String str) {
        return (C9424k) ((HashMap) this.f3521d).get(str);
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: R */
    public void mo2232R(C13194f c13194f) {
        ((ArrayList) this.f3519b).add(new C13209u(new C13207s(c13194f)));
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:158:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:161:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x030b  */
    /* JADX WARN: Code duplicated, block: B:165:0x031b  */
    /* JADX WARN: Code duplicated, block: B:175:0x033c  */
    /* JADX WARN: Code duplicated, block: B:177:0x033f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0350  */
    /* JADX WARN: Code duplicated, block: B:189:0x036b  */
    /* JADX WARN: Code duplicated, block: B:305:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14, types: [int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v3, types: [pc.e] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v25, types: [nc.l, qc.e] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.util.BitSet] */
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
    /* JADX INFO: renamed from: S */
    public void m2233S() {
        int i11;
        C7532l c7532l;
        C6135l c6135l;
        C6144u c6144uM13907f;
        boolean z9;
        C6127d c6127d;
        int[] iArr;
        int i12;
        Object obj;
        C7531k c7531k;
        boolean z11;
        InterfaceC8219d interfaceC8219d;
        C7531k[] c7531kArr;
        int length;
        int i13;
        C7531k c7531k2;
        int i14;
        int i15;
        boolean z12;
        C7531k c7531kM16066d;
        C7531k c7531kM16066d2;
        int i16;
        boolean z13;
        if (((C6131h) this.f3522e) != null) {
            return;
        }
        C4544j c4544j = (C4544j) this.f3519b;
        if (c4544j.f22299c >= 0) {
            throw new UnsupportedOperationException("already processed");
        }
        int size = c4544j.f22298b.size();
        C6132i[] c6132iArr = new C6132i[size];
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            c6132iArr[i18] = ((AbstractC6130g) c4544j.f22298b.get(i18)).f27250b;
        }
        int i19 = c4544j.f22299c;
        if (i19 < 0) {
            i19 = 0;
        }
        while (true) {
            int size2 = c4544j.f22298b.size();
            int i21 = c4544j.f22299c;
            for (int i22 = i17; i22 < size2; i22++) {
                AbstractC6130g abstractC6130g = (AbstractC6130g) c4544j.f22298b.get(i22);
                C6132i c6132i = c6132iArr[i22];
                C6132i c6132iM11975c = c4544j.m11975c(abstractC6130g, c6132i);
                if (c6132iM11975c == null) {
                    ?? Mo14216f = c4544j.m11974b(abstractC6130g).f27257d.mo14216f(abstractC6130g);
                    boolean z14 = abstractC6130g.f27250b.f27258e;
                    ?? r11 = abstractC6130g.f27252d;
                    int length2 = r11.f36185b.length;
                    int iM16058c = (!z14 || Mo14216f.get(i17)) ? i17 : ((C7531k) r11.m17672d(i17)).m16058c();
                    int iM16058c2 = i17;
                    for (?? r12 = z14; r12 < length2; r12++) {
                        if (!Mo14216f.get(r12)) {
                            iM16058c2 += ((C7531k) r11.m17672d(r12)).m16058c();
                        }
                    }
                    int iMax = Math.max(iM16058c2, iM16058c);
                    if (iMax > i21) {
                        i21 = iMax;
                    }
                } else {
                    if (c6132i == c6132iM11975c) {
                    }
                }
                c6132iArr[i22] = c6132iM11975c;
            }
            if (i19 >= i21) {
                break;
            }
            C6132i[] c6132iArr2 = c6132iArr;
            int i23 = i17;
            int i24 = i21 - i19;
            int size3 = c4544j.f22298b.size();
            for (int i25 = i23; i25 < size3; i25++) {
                AbstractC6130g abstractC6130g2 = (AbstractC6130g) c4544j.f22298b.get(i25);
                if (!(abstractC6130g2 instanceof C6128e)) {
                    c4544j.f22298b.set(i25, abstractC6130g2.mo13911h(i24));
                }
            }
            i17 = i23;
            i19 = i21;
            c6132iArr = c6132iArr2;
        }
        c4544j.f22299c = i19;
        if (i19 == 0) {
            int size4 = c4544j.f22298b.size();
            for (int i26 = i17; i26 < size4; i26++) {
                AbstractC6130g abstractC6130g3 = (AbstractC6130g) c4544j.f22298b.get(i26);
                C6132i c6132i2 = abstractC6130g3.f27250b;
                C6132i c6132i3 = c6132iArr[i26];
                if (c6132i2 != c6132i3) {
                    c4544j.f22298b.set(i26, abstractC6130g3.mo13903g(c6132i3));
                }
            }
        } else {
            int size5 = c4544j.f22298b.size();
            ArrayList arrayList = new ArrayList(size5 * 2);
            int i27 = i17;
            while (i27 < size5) {
                AbstractC6130g abstractC6130gMo13902i = (AbstractC6130g) c4544j.f22298b.get(i27);
                C6132i c6132i4 = abstractC6130gMo13902i.f27250b;
                C7536p c7536p = abstractC6130gMo13902i.f27251c;
                C7532l c7532l2 = abstractC6130gMo13902i.f27252d;
                C6132i c6132iM11974b = c6132iArr[i27];
                if (c6132iM11974b != null) {
                    size5 = size5;
                    c6132iArr = c6132iArr;
                    i27 = i27;
                    c6135l = null;
                    c6144uM13907f = null;
                } else {
                    c6132iM11974b = c4544j.m11974b(abstractC6130gMo13902i);
                    BitSet bitSetMo14216f = c6132iM11974b.f27257d.mo14216f(abstractC6130gMo13902i);
                    boolean z15 = bitSetMo14216f.get(i17);
                    boolean z16 = c6132i4.f27258e;
                    if (z16) {
                        bitSetMo14216f.set(i17);
                    }
                    Object[] objArr = c7532l2.f36185b;
                    int length3 = objArr.length - bitSetMo14216f.cardinality();
                    if (length3 == 0) {
                        c7532l = C7532l.f31437c;
                        i11 = 0;
                    } else {
                        C7532l c7532l3 = new C7532l(length3);
                        int i28 = 0;
                        for (int i29 = 0; i29 < objArr.length; i29++) {
                            if (!bitSetMo14216f.get(i29)) {
                                c7532l3.m17673e(i28, c7532l2.m17672d(i29));
                                i28++;
                            }
                        }
                        if (c7532l2.f36196a) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                            c7532l3.f36196a = false;
                        }
                        c7532l = c7532l3;
                    }
                    if (z16) {
                        bitSetMo14216f.set(i11, z15);
                    }
                    c6135l = c7532l.f36185b.length == 0 ? null : new C6135l(c7536p, c7532l);
                    if (!z16 || bitSetMo14216f.get(i11)) {
                        c6144uM13907f = null;
                    } else {
                        C7531k c7531k3 = (C7531k) c7532l2.m17672d(i11);
                        c6144uM13907f = AbstractC6130g.m13907f(c7536p, c7531k3, c7531k3.f31435a == 0 ? c7531k3 : C7531k.m16056d(i11, c7531k3.f31436b));
                    }
                    abstractC6130gMo13902i = abstractC6130gMo13902i.mo13902i(c7532l2.m16064j(z16, bitSetMo14216f));
                }
                if (c6135l != null) {
                    arrayList.add(c6135l);
                }
                if (c6132iM11974b != c6132i4) {
                    abstractC6130gMo13902i = abstractC6130gMo13902i.mo13903g(c6132iM11974b);
                }
                arrayList.add(abstractC6130gMo13902i);
                if (c6144uM13907f != null) {
                    arrayList.add(c6144uM13907f);
                }
                i27++;
                size5 = size5;
                c6132iArr = c6132iArr;
                i17 = 0;
            }
            c4544j.f22298b = arrayList;
        }
        do {
            int size6 = c4544j.f22298b.size();
            int iMo13908b = 0;
            for (int i31 = 0; i31 < size6; i31++) {
                AbstractC6130g abstractC6130g4 = (AbstractC6130g) c4544j.f22298b.get(i31);
                if (iMo13908b < 0) {
                    abstractC6130g4.getClass();
                    throw new IllegalArgumentException("address < 0");
                }
                abstractC6130g4.f27249a = iMo13908b;
                iMo13908b += abstractC6130g4.mo13908b();
            }
            int size7 = c4544j.f22298b.size();
            int i32 = 0;
            z9 = false;
            while (i32 < size7) {
                AbstractC6130g abstractC6130g5 = (AbstractC6130g) c4544j.f22298b.get(i32);
                if (abstractC6130g5 instanceof C6145v) {
                    C6132i c6132i5 = abstractC6130g5.f27250b;
                    C6145v c6145v = (C6145v) abstractC6130g5;
                    if (c6132i5.f27257d.mo14214b(c6145v)) {
                        continue;
                    } else {
                        if (c6132i5.f27255b == 40) {
                            C6132i c6132iM11975c2 = c4544j.m11975c(abstractC6130g5, c6132i5);
                            if (c6132iM11975c2 == null) {
                                throw new UnsupportedOperationException("method too long");
                            }
                            c4544j.f22298b.set(i32, abstractC6130g5.mo13903g(c6132iM11975c2));
                        } else {
                            try {
                                int i33 = i32 + 1;
                                C6128e c6128e = (C6128e) c4544j.f22298b.get(i33);
                                c4544j.f22298b.set(i32, new C6145v(AbstractC6133j.f27283I, c6145v.f27251c, C7532l.f31437c, c6145v.f27436f));
                                c4544j.f22298b.add(i32, c6145v.m13923n(c6128e));
                                size7++;
                                i32 = i33;
                            } catch (ClassCastException unused) {
                                throw new IllegalStateException("unpaired TargetInsn");
                            } catch (IndexOutOfBoundsException unused2) {
                                throw new IllegalStateException("unpaired TargetInsn (dangling)");
                            }
                        }
                        z9 = true;
                    }
                }
                i32++;
            }
        } while (z9);
        ArrayList arrayList2 = c4544j.f22298b;
        int i34 = c4544j.f22299c + c4544j.f22297a;
        int size8 = arrayList2.size();
        C6131h c6131h = new C6131h(size8, i34);
        for (int i35 = 0; i35 < size8; i35++) {
            c6131h.m17673e(i35, (AbstractC6130g) arrayList2.get(i35));
        }
        c6131h.f36196a = false;
        this.f3522e = c6131h;
        int i36 = C6141r.f27426c;
        int i37 = C6138o.f27425c;
        int length4 = c6131h.f36185b.length;
        C8626f1 c8626f1 = new C8626f1();
        c8626f1.f36354b = new ArrayList(length4);
        c8626f1.f36353a = 0;
        C7531k c7531k4 = null;
        c8626f1.f36355c = null;
        c8626f1.f36356d = null;
        int i38 = 0;
        while (i38 < length4) {
            AbstractC6130g abstractC6130g6 = (AbstractC6130g) c6131h.m17672d(i38);
            if (abstractC6130g6 instanceof AbstractC6139p) {
                ?? r16 = c7531k4;
                abstractC6130g6.m13909c();
                throw r16;
            }
            if (abstractC6130g6 instanceof AbstractC6140q) {
                int iM13909c = abstractC6130g6.m13909c();
                int i39 = c7531k4.f31435a;
                C7531k c7531kM17724n = C8626f1.m17724n(c7531k4);
                c8626f1.m17728i(iM13909c, i39);
                C7531k c7531kM16066d3 = ((C7533m) c8626f1.f36355c).m16066d(i39);
                if (c7531kM16066d3 == null ? false : c7531kM17724n.f31436b.getType().equals(c7531kM16066d3.f31436b.getType())) {
                    z11 = c7531kM17724n.f31435a == c7531kM16066d3.f31435a;
                    interfaceC8219d = c7531kM17724n.f31436b;
                    if (z11) {
                        c7531kArr = ((C7533m) c8626f1.f36355c).f31438b;
                        length = c7531kArr.length;
                        i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                c7531k2 = null;
                                break;
                            }
                            c7531k2 = c7531kArr[i13];
                            if (c7531k2 != null && interfaceC8219d.getType().equals(c7531k2.f31436b.getType())) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        if (c7531k2 != null) {
                            c8626f1.m17729l(iM13909c, EnumC6136m.END_MOVED, c7531k2);
                        }
                        i14 = ((int[]) c8626f1.f36356d)[i39];
                        if (c7531kM16066d3 == null) {
                            C8626f1.m17723j(iM13909c, EnumC6136m.END_REPLACED, c7531kM16066d3);
                            throw null;
                        }
                        if (i14 >= 0) {
                            ((AbstractC6137n) ((ArrayList) c8626f1.f36354b).get(i14)).getClass();
                            if (iM13909c == 0) {
                                throw null;
                            }
                        }
                        if (i39 > 0 && (c7531kM16066d2 = ((C7533m) c8626f1.f36355c).m16066d(i39 - 1)) != null) {
                            i16 = c7531kM16066d2.f31436b.getType().f34721b;
                            if (i16 != 4 || i16 == 7) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                c8626f1.m17729l(iM13909c, EnumC6136m.END_CLOBBERED_BY_NEXT, c7531kM16066d2);
                            }
                        }
                        i15 = interfaceC8219d.getType().f34721b;
                        if (i15 != 4 || i15 == 7) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12 && (c7531kM16066d = ((C7533m) c8626f1.f36355c).m16066d(i39 + 1)) != null) {
                            c8626f1.m17729l(iM13909c, EnumC6136m.END_CLOBBERED_BY_PREV, c7531kM16066d);
                        }
                        C8626f1.m17723j(iM13909c, EnumC6136m.START, c7531kM17724n);
                        throw null;
                    }
                    c7531k = null;
                } else {
                    c7531kM17724n.getClass();
                }
                interfaceC8219d = c7531kM17724n.f31436b;
                if (z11) {
                    c7531kArr = ((C7533m) c8626f1.f36355c).f31438b;
                    length = c7531kArr.length;
                    i13 = 0;
                    while (true) {
                        if (i13 >= length) {
                            c7531k2 = null;
                            break;
                        }
                        c7531k2 = c7531kArr[i13];
                        if (c7531k2 != null) {
                            break;
                            break;
                        }
                        i13++;
                    }
                    if (c7531k2 != null) {
                        c8626f1.m17729l(iM13909c, EnumC6136m.END_MOVED, c7531k2);
                    }
                    i14 = ((int[]) c8626f1.f36356d)[i39];
                    if (c7531kM16066d3 == null) {
                        C8626f1.m17723j(iM13909c, EnumC6136m.END_REPLACED, c7531kM16066d3);
                        throw null;
                    }
                    if (i14 >= 0) {
                        ((AbstractC6137n) ((ArrayList) c8626f1.f36354b).get(i14)).getClass();
                        if (iM13909c == 0) {
                            throw null;
                        }
                    }
                    if (i39 > 0) {
                        i16 = c7531kM16066d2.f31436b.getType().f34721b;
                        if (i16 != 4) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            c8626f1.m17729l(iM13909c, EnumC6136m.END_CLOBBERED_BY_NEXT, c7531kM16066d2);
                        }
                    }
                    i15 = interfaceC8219d.getType().f34721b;
                    if (i15 != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        c8626f1.m17729l(iM13909c, EnumC6136m.END_CLOBBERED_BY_PREV, c7531kM16066d);
                    }
                    C8626f1.m17723j(iM13909c, EnumC6136m.START, c7531kM17724n);
                    throw null;
                }
                c7531k = null;
            } else {
                c7531k = c7531k4;
            }
            i38++;
            c7531k4 = c7531k;
        }
        c8626f1.m17728i(EnumC1814f0.EDITION_MAX_VALUE, 0);
        ArrayList<AbstractC6137n> arrayList3 = (ArrayList) c8626f1.f36354b;
        int size9 = arrayList3.size();
        int i41 = size9 - c8626f1.f36353a;
        if (i41 == 0) {
            int i42 = C6138o.f27425c;
        } else {
            AbstractC6137n[] abstractC6137nArr = new AbstractC6137n[i41];
            if (size9 == i41) {
                arrayList3.toArray(abstractC6137nArr);
            } else {
                for (AbstractC6137n abstractC6137n : arrayList3) {
                }
            }
            Arrays.sort(abstractC6137nArr);
            C6138o c6138o = new C6138o(i41);
            for (int i43 = 0; i43 < i41; i43++) {
                c6138o.m17673e(i43, abstractC6137nArr[i43]);
            }
            c6138o.f36196a = false;
        }
        C0076d c0076d = (C0076d) this.f3520c;
        C7238b c7238b = (C7238b) c0076d.f178b;
        int[] iArr2 = (int[]) c0076d.f179c;
        C0076d c0076d2 = (C0076d) c0076d.f180d;
        int length5 = iArr2.length;
        C7522b c7522b = (C7522b) c7238b.f30697b;
        ArrayList arrayList4 = new ArrayList(length5);
        C6125b c6125b = C6125b.f27241c;
        int i44 = 0;
        C7521a c7521a = null;
        C7521a c7521a2 = null;
        while (i44 < length5) {
            C7521a c7521aM16050h = c7522b.m16050h(iArr2[i44]);
            C7527g c7527g = c7521aM16050h.f31413b;
            if (((AbstractC8564e) c7527g.m16055g().f31427a.f31443d).f36185b.length != 0) {
                C8566g c8566g = c7521aM16050h.f31414c;
                int i45 = c8566g.f36194c;
                int i46 = c7521aM16050h.f31415d;
                ?? Mo16054d = c7527g.m16055g().mo16054d();
                int length6 = ((AbstractC8564e) Mo16054d).f36185b.length;
                if (length6 == 0) {
                    obj = C6125b.f27241c;
                    iArr = iArr2;
                    i12 = length5;
                } else {
                    if ((i46 == -1 && i45 != length6) || (i46 != -1 && (i45 != length6 + 1 || i46 != c8566g.m17676e(length6)))) {
                        throw new RuntimeException("shouldn't happen: weird successors list");
                    }
                    for (int i47 = 0; i47 < length6; i47++) {
                        if (Mo16054d.getType(i47).equals(C8218c.f34703k2)) {
                            length6 = i47 + 1;
                            break;
                        }
                    }
                    C6125b c6125b2 = new C6125b(length6);
                    int i48 = 0;
                    while (i48 < length6) {
                        c6125b2.m17673e(i48, new C6124a(new C7873u(Mo16054d.getType(i48)), ((C6128e[]) c0076d2.f178b)[c8566g.m17676e(i48)].m13909c()));
                        i48++;
                        iArr2 = iArr2;
                        length5 = length5;
                    }
                    iArr = iArr2;
                    i12 = length5;
                    c6125b2.f36196a = false;
                    obj = c6125b2;
                }
                if (c6125b.f36185b.length != 0) {
                    if (c6125b.equals(obj)) {
                        if (c7521a == null) {
                            throw new NullPointerException("start == null");
                        }
                        if (((C6128e[]) c0076d2.f180d)[c7521aM16050h.f31412a].m13909c() - ((C6128e[]) c0076d2.f179c)[c7521a.f31412a].m13909c() <= 65535) {
                            c7521a2 = c7521aM16050h;
                        }
                    }
                    if (c6125b.f36185b.length != 0) {
                        arrayList4.add(new C6126c(((C6128e[]) c0076d2.f179c)[c7521a.f31412a].m13909c(), ((C6128e[]) c0076d2.f180d)[c7521a2.f31412a].m13909c(), c6125b));
                    }
                    c7521a = c7521aM16050h;
                    c7521a2 = c7521a;
                    c6125b = obj;
                } else {
                    c7521a = c7521aM16050h;
                    c7521a2 = c7521a;
                    c6125b = obj;
                }
            } else {
                c7522b = c7522b;
                iArr = iArr2;
                i12 = length5;
            }
            i44++;
            c7522b = c7522b;
            iArr2 = iArr;
            length5 = i12;
        }
        if (c6125b.f36185b.length != 0) {
            arrayList4.add(new C6126c(((C6128e[]) c0076d2.f179c)[c7521a.f31412a].m13909c(), ((C6128e[]) c0076d2.f180d)[c7521a2.f31412a].m13909c(), c6125b));
        }
        int size10 = arrayList4.size();
        if (size10 == 0) {
            c6127d = C6127d.f27245c;
        } else {
            C6127d c6127d2 = new C6127d(size10);
            for (int i49 = 0; i49 < size10; i49++) {
                c6127d2.m17673e(i49, (C6126c) arrayList4.get(i49));
            }
            c6127d2.f36196a = false;
            c6127d = c6127d2;
        }
        this.f3521d = c6127d;
        this.f3519b = null;
        this.f3520c = null;
    }

    /* JADX INFO: renamed from: T */
    public C9608f m2234T(AbstractC9604b abstractC9604b) {
        ArrayList arrayList = (ArrayList) this.f3521d;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C9608f c9608f = (C9608f) arrayList.get(i11);
            if (c9608f != null && c9608f.f39687b == abstractC9604b) {
                return c9608f;
            }
        }
        C9608f c9608f2 = new C9608f((Context) this.f3520c, abstractC9604b);
        arrayList.add(c9608f2);
        return c9608f2;
    }

    /* JADX INFO: renamed from: U */
    public InterfaceC9196f m2235U(C10469b classId, List list) {
        AbstractC6405j.m14278f(classId, "classId");
        return (InterfaceC9196f) ((C6445e) this.f3522e).invoke(new C9191d0(classId, list));
    }

    /* JADX INFO: renamed from: V */
    public synchronized String m2236V(String str) {
        return (String) ((HashMap) this.f3519b).get(str);
    }

    /* JADX INFO: renamed from: W */
    public synchronized String m2237W(String str) {
        if (str != null) {
            try {
                if (!str.endsWith(":")) {
                    str = str.concat(":");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (String) ((HashMap) this.f3520c).get(str);
    }

    /* JADX INFO: renamed from: X */
    public C7531k m2238X() {
        int i11 = ((C7521a) this.f3520c).f31415d;
        if (i11 < 0) {
            return null;
        }
        AbstractC7526f abstractC7526f = (AbstractC7526f) ((C7522b) ((C6143t) this.f3522e).f27428a.f30697b).m16050h(i11).f31413b.m17672d(0);
        if (abstractC7526f.f31427a.f31440a != 56) {
            return null;
        }
        return abstractC7526f.f31429c;
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC1301s m2239Y(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2) {
        if (((AbstractC1301s) this.f3521d) == null) {
            this.f3521d = abstractC1301s.mo3025c();
        }
        AbstractC1301s abstractC1301s3 = (AbstractC1301s) this.f3521d;
        if (abstractC1301s3 == null) {
            AbstractC6405j.m14283k("velocityVector");
            throw null;
        }
        int iMo3024b = abstractC1301s3.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            AbstractC1301s abstractC1301s4 = (AbstractC1301s) this.f3521d;
            if (abstractC1301s4 == null) {
                AbstractC6405j.m14283k("velocityVector");
                throw null;
            }
            C9809a c9809a = (C9809a) this.f3519b;
            abstractC1301s.getClass();
            long j12 = j11 / 1000000;
            C0961e c0961eM2502a = ((C0962f) c9809a.f40245b).m2502a(abstractC1301s2.mo3023a(i11));
            long j13 = c0961eM2502a.f4038c;
            abstractC1301s4.mo3027e((((Math.signum(c0961eM2502a.f4036a) * AbstractC0958b.m2501a(j13 > 0 ? j12 / j13 : 1.0f).f4031b) * c0961eM2502a.f4037b) / j13) * 1000.0f, i11);
        }
        AbstractC1301s abstractC1301s5 = (AbstractC1301s) this.f3521d;
        if (abstractC1301s5 != null) {
            return abstractC1301s5;
        }
        AbstractC6405j.m14283k("velocityVector");
        throw null;
    }

    /* JADX INFO: renamed from: Z */
    public void m2240Z() throws C3404a {
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        c7654dM15775e.addAll(AbstractC5824b.m13395b((File) this.f3519b));
        c7654dM15775e.add(m2225J());
        c7654dM15775e.add(new File(m2225J().getParentFile(), AbstractC10177l0.m19441g(m2225J().getName(), ".tmp")));
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        ListIterator listIterator = c7654dM15773c.listIterator(0);
        while (true) {
            C7653c c7653c = (C7653c) listIterator;
            if (!c7653c.hasNext()) {
                break;
            }
            Object next = c7653c.next();
            File file = (File) next;
            if (file.exists() && !file.delete()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ListIterator listIterator2 = c7654dM15773c.listIterator(0);
        while (true) {
            C7653c c7653c2 = (C7653c) listIterator2;
            if (!c7653c2.hasNext()) {
                break;
            }
            Object next2 = c7653c2.next();
            if (((File) next2).exists()) {
                arrayList2.add(next2);
            }
        }
        if (arrayList2.isEmpty()) {
            if (!arrayList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                int size = arrayList.size();
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    arrayList3.add(((File) obj).getAbsolutePath());
                }
                AbstractC4012c.m11454f("DatabaseKeyStore", "Some storage artifact deletes reported failure but files are gone: " + arrayList3, null);
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                keyStore.deleteEntry("com.sec.spac.sdk.db.master_key.v1");
                return;
            } catch (Exception e2) {
                AbstractC4012c.m11454f("DatabaseKeyStore", "Failed to delete master key entry during storage reset", e2);
                return;
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            arrayList4.add(((File) obj2).getAbsolutePath());
        }
        AbstractC4012c.m11452d("DatabaseKeyStore", "Failed to delete storage artifacts: " + arrayList4, null);
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        int size3 = arrayList2.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList2.get(i13);
            i13++;
            arrayList5.add(((File) obj3).getName());
        }
        throw new C3404a("Failed to delete database storage artifacts: " + arrayList5, 0);
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public BigInteger mo2241a() {
        byte[] bArr = (byte[]) this.f3520c;
        byte[] bArr2 = (byte[]) this.f3521d;
        C11592b c11592b = (C11592b) this.f3519b;
        int iM2609g = AbstractC1062b.m2609g((BigInteger) this.f3522e);
        byte[] bArr3 = new byte[iM2609g];
        while (true) {
            int i11 = 0;
            while (i11 < iM2609g) {
                c11592b.mo311e(0, bArr2.length, bArr2);
                c11592b.mo309c(0, bArr2);
                int iMin = Math.min(iM2609g - i11, bArr2.length);
                System.arraycopy(bArr2, 0, bArr3, i11, iMin);
                i11 += iMin;
            }
            int i12 = iM2609g * 8;
            int iBitLength = ((BigInteger) this.f3522e).bitLength();
            BigInteger bigInteger = AbstractC1062b.f4799a;
            BigInteger bigInteger2 = new BigInteger(1, bArr3);
            if (i12 > iBitLength) {
                bigInteger2 = bigInteger2.shiftRight(i12 - iBitLength);
            }
            if (bigInteger2.signum() > 0 && bigInteger2.compareTo((BigInteger) this.f3522e) < 0) {
                return bigInteger2;
            }
            c11592b.mo311e(0, bArr2.length, bArr2);
            c11592b.mo310d((byte) 0);
            c11592b.mo309c(0, bArr);
            c11592b.mo307a(new C1388t0(bArr));
            c11592b.mo311e(0, bArr2.length, bArr2);
            c11592b.mo309c(0, bArr2);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m2242a0(InterfaceC9222r0 interfaceC9222r0) {
        if (((InterfaceC9222r0) this.f3520c).equals(interfaceC9222r0)) {
            return true;
        }
        C0726b0 c0726b0 = (C0726b0) this.f3519b;
        return c0726b0 != null ? c0726b0.m2242a0(interfaceC9222r0) : false;
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: b */
    public boolean mo2243b() {
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m2244b0(AbstractC9604b abstractC9604b, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f3519b).onActionItemClicked(m2234T(abstractC9604b), new MenuItemC9954r((Context) this.f3520c, (InterfaceMenuItemC7790a) menuItem));
    }

    @Override // p202hx.InterfaceC5496g
    /* JADX INFO: renamed from: c */
    public C5495f mo2245c(C10469b classId) {
        AbstractC6405j.m14278f(classId, "classId");
        C8315k c8315k = (C8315k) ((LinkedHashMap) this.f3522e).get(classId);
        if (c8315k == null) {
            return null;
        }
        C9246h c9246h = (C9246h) this.f3519b;
        C8724a c8724a = (C8724a) this.f3520c;
        ((C5490c0) this.f3521d).invoke(classId);
        return new C5495f(c9246h, c8315k, c8724a, InterfaceC9216o0.f38079L0);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m2246c0(AbstractC9604b abstractC9604b, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f3519b;
        C9608f c9608fM2234T = m2234T(abstractC9604b);
        C12938f0 c12938f0 = (C12938f0) this.f3522e;
        Menu menuC9962z = (Menu) c12938f0.get(menu);
        if (menuC9962z == null) {
            menuC9962z = new MenuC9962z((Context) this.f3520c, (MenuC9947k) menu);
            c12938f0.put(menu, menuC9962z);
        }
        return callback.onCreateActionMode(c9608fM2234T, menuC9962z);
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: d */
    public void mo2247d(C7529i c7529i) {
        AbstractC6130g c6144u;
        C7534n c7534n = c7529i.f31427a;
        C7531k c7531k = c7529i.f31429c;
        int i11 = c7534n.f31440a;
        if (i11 == 54 || i11 == 56) {
            return;
        }
        C7536p c7536p = c7529i.f31428b;
        C6132i c6132iM13919a = AbstractC6142s.m13919a(c7529i);
        int i12 = c7534n.f31444e;
        if (i12 == 1 || i12 == 2) {
            c6144u = new C6144u(c6132iM13919a, c7536p, C6143t.m13920a(c7529i, c7531k));
        } else {
            if (i12 == 3) {
                return;
            }
            if (i12 != 4) {
                if (i12 != 6) {
                    throw new RuntimeException("shouldn't happen");
                }
                c6144u = new C6144u(c6132iM13919a, c7536p, C6143t.m13920a(c7529i, c7531k));
            } else {
                c6144u = new C6145v(c6132iM13919a, c7536p, C6143t.m13920a(c7529i, c7531k), ((C6128e[]) ((C6143t) this.f3522e).f27429b.f178b)[((C7521a) this.f3520c).f31414c.m17676e(1)]);
            }
        }
        m2223G(c6144u);
    }

    /* JADX INFO: renamed from: d0 */
    public void m2248d0(C8668t1 c8668t1) {
        synchronized (this.f3519b) {
            try {
                if (((C8668t1) this.f3521d) != null) {
                    return;
                }
                this.f3521d = c8668t1;
                boolean zIsEmpty = ((HashSet) this.f3520c).isEmpty();
                if (zIsEmpty) {
                    ((C9122v2) this.f3522e).f37824N.mo18266a(c8668t1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: e */
    public void mo2249e(C7537q c7537q) {
        C7536p c7536p = c7537q.f31428b;
        C6132i c6132iM13919a = AbstractC6142s.m13919a(c7537q);
        C7534n c7534n = c7537q.f31427a;
        AbstractC7853a abstractC7853a = c7537q.f31418e;
        int i11 = c7534n.f31444e;
        int i12 = c7534n.f31440a;
        if (i11 != 6) {
            throw new RuntimeException("shouldn't happen");
        }
        m2223G((C6128e) this.f3521d);
        if (c7534n.f31445f) {
            m2223G(new C6129f(c6132iM13919a, c7536p, c7537q.f31430d, abstractC7853a));
            return;
        }
        C7531k c7531kM2238X = m2238X();
        C7532l c7532lM13920a = C6143t.m13920a(c7537q, c7531kM2238X);
        if ((c6132iM13919a.f27258e || i12 == 43) == (c7531kM2238X != null)) {
            m2223G((i12 != 41 || c6132iM13919a.f27254a == 35) ? new C6129f(c6132iM13919a, c7536p, c7532lM13920a, abstractC7853a) : new C6144u(c6132iM13919a, c7536p, c7532lM13920a));
        } else {
            throw new RuntimeException("Insn with result/move-result-pseudo mismatch " + c7537q);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public synchronized void m2250e0(String str, String str2, String str3, String str4, C10047a c10047a) {
        try {
            AbstractC11854q8.m21187c(str);
            AbstractC11854q8.m21186b(str2);
            AbstractC11854q8.m21187c(str3);
            AbstractC11854q8.m21186b(str4);
            C10047a c10047a2 = c10047a != null ? new C10047a(AbstractC11878s8.m21256i(new C10050d(c10047a.f41088a), null).f41088a) : new C10047a();
            if (((Pattern) this.f3522e).matcher(str2).find() || ((Pattern) this.f3522e).matcher(str4).find()) {
                throw new C8914b("Alias and actual property names must be simple", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            String strM2236V = m2236V(str);
            String strM2236V2 = m2236V(str3);
            if (strM2236V == null) {
                throw new C8914b("Alias namespace is not registered", 101);
            }
            if (strM2236V2 == null) {
                throw new C8914b("Actual namespace is not registered", 101);
            }
            String strConcat = strM2236V.concat(str2);
            if (((HashMap) this.f3521d).containsKey(strConcat)) {
                throw new C8914b("Alias is already existing", 4);
            }
            if (((HashMap) this.f3521d).containsKey(strM2236V2.concat(str4))) {
                throw new C8914b("Actual property is already an alias, use the base property", 4);
            }
            ((HashMap) this.f3521d).put(strConcat, new C9424k(str3, strM2236V2, str4, c10047a2));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: f */
    public long mo2251f(AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        C5478g c5478gM13016e = AbstractC11346v1.m20600g(0, abstractC1301s.mo3024b()).iterator();
        long jMax = 0;
        while (c5478gM13016e.f25227c) {
            int iNextInt = c5478gM13016e.nextInt();
            jMax = Math.max(jMax, ((InterfaceC1303t) this.f3519b).get(iNextInt).mo2995c(abstractC1301s.mo3023a(iNextInt), abstractC1301s2.mo3023a(iNextInt), abstractC1301s3.mo3023a(iNextInt)));
        }
        return jMax;
    }

    /* JADX INFO: renamed from: f0 */
    public synchronized String m2252f0(String str, String str2) {
        try {
            AbstractC11854q8.m21187c(str);
            if (str2 == null || str2.length() == 0) {
                throw new C8914b("Empty prefix", 4);
            }
            if (str2.charAt(str2.length() - 1) != ':') {
                str2 = str2.concat(":");
            }
            if (!AbstractC9417d.m18537d(str2.substring(0, str2.length() - 1))) {
                throw new C8914b("The prefix is a bad XML name", 201);
            }
            String str3 = (String) ((HashMap) this.f3519b).get(str);
            String str4 = (String) ((HashMap) this.f3520c).get(str2);
            if (str3 != null) {
                return str3;
            }
            if (str4 != null) {
                String str5 = str2;
                int i11 = 1;
                while (((HashMap) this.f3520c).containsKey(str5)) {
                    str5 = str2.substring(0, str2.length() - 1) + "_" + i11 + "_:";
                    i11++;
                }
                str2 = str5;
            }
            ((HashMap) this.f3520c).put(str2, str);
            ((HashMap) this.f3519b).put(str, str2);
            return str2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m2253g0() {
        C10047a c10047a = new C10047a();
        c10047a.m19314e(LvmCommonValues.INPUT_MAJOR_LENGTH, true);
        C10047a c10047a2 = new C10047a();
        c10047a2.m19314e(7680, true);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c10047a);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Authors", "http://purl.org/dc/elements/1.1/", "creator", null);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", null);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Format", "http://purl.org/dc/elements/1.1/", "format", null);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Locale", "http://purl.org/dc/elements/1.1/", "language", null);
        m2250e0("http://ns.adobe.com/xap/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", null);
        m2250e0("http://ns.adobe.com/xap/1.0/rights/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", null);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c10047a);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "BaseURL", "http://ns.adobe.com/xap/1.0/", "BaseURL", null);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "CreationDate", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "Creator", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "ModDate", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "Subject", "http://purl.org/dc/elements/1.1/", "description", c10047a2);
        m2250e0("http://ns.adobe.com/pdf/1.3/", "Title", "http://purl.org/dc/elements/1.1/", "title", c10047a2);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c10047a);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Caption", "http://purl.org/dc/elements/1.1/", "description", c10047a2);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", c10047a2);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Keywords", "http://purl.org/dc/elements/1.1/", "subject", null);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Marked", "http://ns.adobe.com/xap/1.0/rights/", "Marked", null);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", c10047a2);
        m2250e0("http://ns.adobe.com/photoshop/1.0/", "WebStatement", "http://ns.adobe.com/xap/1.0/rights/", "WebStatement", null);
        m2250e0("http://ns.adobe.com/tiff/1.0/", "Artist", "http://purl.org/dc/elements/1.1/", "creator", c10047a);
        m2250e0("http://ns.adobe.com/tiff/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", null);
        m2250e0("http://ns.adobe.com/tiff/1.0/", "DateTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        m2250e0("http://ns.adobe.com/exif/1.0/", "DateTimeDigitized", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        m2250e0("http://ns.adobe.com/tiff/1.0/", "ImageDescription", "http://purl.org/dc/elements/1.1/", "description", null);
        m2250e0("http://ns.adobe.com/tiff/1.0/", "Software", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        m2250e0("http://ns.adobe.com/png/1.0/", "Author", "http://purl.org/dc/elements/1.1/", "creator", c10047a);
        m2250e0("http://ns.adobe.com/png/1.0/", "Copyright", "http://purl.org/dc/elements/1.1/", "rights", c10047a2);
        m2250e0("http://ns.adobe.com/png/1.0/", "CreationTime", "http://ns.adobe.com/xap/1.0/", "CreateDate", null);
        m2250e0("http://ns.adobe.com/png/1.0/", "Description", "http://purl.org/dc/elements/1.1/", "description", c10047a2);
        m2250e0("http://ns.adobe.com/png/1.0/", "ModificationTime", "http://ns.adobe.com/xap/1.0/", "ModifyDate", null);
        m2250e0("http://ns.adobe.com/png/1.0/", "Software", "http://ns.adobe.com/xap/1.0/", "CreatorTool", null);
        m2250e0("http://ns.adobe.com/png/1.0/", "Title", "http://purl.org/dc/elements/1.1/", "title", c10047a2);
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: h */
    public void mo2254h(C7528h c7528h) {
        C7536p c7536p = c7528h.f31428b;
        AbstractC7853a abstractC7853a = c7528h.f31418e;
        C7531k c7531k = c7528h.f31429c;
        C6132i c6132iM13919a = AbstractC6142s.m13919a(c7528h);
        C7534n c7534n = c7528h.f31427a;
        int i11 = c7534n.f31440a;
        if (c7534n.f31444e != 1) {
            throw new RuntimeException("shouldn't happen");
        }
        if (i11 != 3) {
            m2223G(new C6129f(c6132iM13919a, c7536p, C6143t.m13920a(c7528h, c7531k), abstractC7853a));
            return;
        }
        C6143t c6143t = (C6143t) this.f3522e;
        if (c6143t.f27435h) {
            return;
        }
        m2223G(new C6144u(c6132iM13919a, c7536p, C7532l.m16062i(c7531k, C7531k.m16056d((c6143t.f27432e - c6143t.f27434g) + ((C7862j) abstractC7853a).f32734a, c7531k.f31436b.getType()))));
    }

    /* JADX INFO: renamed from: h0 */
    public void m2255h0() {
        m2252f0("http://www.w3.org/XML/1998/namespace", "xml");
        m2252f0("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "rdf");
        m2252f0("http://purl.org/dc/elements/1.1/", "dc");
        m2252f0("http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/", "Iptc4xmpCore");
        m2252f0("http://iptc.org/std/Iptc4xmpExt/2008-02-29/", "Iptc4xmpExt");
        m2252f0("http://ns.adobe.com/DICOM/", "DICOM");
        m2252f0("http://ns.useplus.org/ldf/xmp/1.0/", "plus");
        m2252f0("adobe:ns:meta/", "x");
        m2252f0("http://ns.adobe.com/iX/1.0/", "iX");
        m2252f0("http://ns.adobe.com/xap/1.0/", "xmp");
        m2252f0("http://ns.adobe.com/xap/1.0/rights/", "xmpRights");
        m2252f0("http://ns.adobe.com/xap/1.0/mm/", "xmpMM");
        m2252f0("http://ns.adobe.com/xap/1.0/bj/", "xmpBJ");
        m2252f0("http://ns.adobe.com/xmp/note/", "xmpNote");
        m2252f0("http://ns.adobe.com/pdf/1.3/", "pdf");
        m2252f0("http://ns.adobe.com/pdfx/1.3/", "pdfx");
        m2252f0("http://www.npes.org/pdfx/ns/id/", "pdfxid");
        m2252f0("http://www.aiim.org/pdfa/ns/schema#", "pdfaSchema");
        m2252f0("http://www.aiim.org/pdfa/ns/property#", "pdfaProperty");
        m2252f0("http://www.aiim.org/pdfa/ns/type#", "pdfaType");
        m2252f0("http://www.aiim.org/pdfa/ns/field#", "pdfaField");
        m2252f0("http://www.aiim.org/pdfa/ns/id/", "pdfaid");
        m2252f0("http://www.aiim.org/pdfa/ns/extension/", "pdfaExtension");
        m2252f0("http://ns.adobe.com/photoshop/1.0/", "photoshop");
        m2252f0("http://ns.adobe.com/album/1.0/", "album");
        m2252f0("http://ns.adobe.com/exif/1.0/", "exif");
        m2252f0("http://cipa.jp/exif/1.0/", "exifEX");
        m2252f0("http://ns.adobe.com/exif/1.0/aux/", "aux");
        m2252f0("http://ns.adobe.com/tiff/1.0/", "tiff");
        m2252f0("http://ns.adobe.com/png/1.0/", "png");
        m2252f0("http://ns.adobe.com/jpeg/1.0/", IFormat.FORMAT_JPEG);
        m2252f0("http://ns.adobe.com/jp2k/1.0/", "jp2k");
        m2252f0("http://ns.adobe.com/camera-raw-settings/1.0/", "crs");
        m2252f0("http://ns.adobe.com/StockPhoto/1.0/", "bmsp");
        m2252f0("http://ns.adobe.com/creatorAtom/1.0/", "creatorAtom");
        m2252f0("http://ns.adobe.com/asf/1.0/", "asf");
        m2252f0("http://ns.adobe.com/xmp/wav/1.0/", "wav");
        m2252f0("http://ns.adobe.com/bwf/bext/1.0/", "bext");
        m2252f0("http://ns.adobe.com/riff/info/", "riffinfo");
        m2252f0("http://ns.adobe.com/xmp/1.0/Script/", "xmpScript");
        m2252f0("http://ns.adobe.com/TransformXMP/", "txmp");
        m2252f0("http://ns.adobe.com/swf/1.0/", "swf");
        m2252f0("http://ns.adobe.com/ccv/1.0/", "ccv");
        m2252f0("http://ns.adobe.com/xmp/1.0/DynamicMedia/", "xmpDM");
        m2252f0("http://ns.adobe.com/xmp/transient/1.0/", "xmpx");
        m2252f0("http://ns.adobe.com/xap/1.0/t/", "xmpT");
        m2252f0("http://ns.adobe.com/xap/1.0/t/pg/", "xmpTPg");
        m2252f0("http://ns.adobe.com/xap/1.0/g/", "xmpG");
        m2252f0("http://ns.adobe.com/xap/1.0/g/img/", "xmpGImg");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/Font#", "stFnt");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/Dimensions#", "stDim");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/ResourceEvent#", "stEvt");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/ResourceRef#", "stRef");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/Version#", "stVer");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/Job#", "stJob");
        m2252f0("http://ns.adobe.com/xap/1.0/sType/ManifestItem#", "stMfs");
        m2252f0("http://ns.adobe.com/xmp/Identifier/qual/1.0/", "xmpidq");
    }

    @Override // p328nw.InterfaceC7677p
    /* JADX INFO: renamed from: i */
    public InterfaceC7675n mo2256i(C10469b c10469b, C11523a c11523a) {
        return ((C10762a) ((C6455o) this.f3521d).f28242b).m20093H(c10469b, c11523a, (ArrayList) this.f3520c);
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: i0 */
    public void mo2257i0(C10469b c10469b, C10473f c10473f) {
        ((ArrayList) this.f3519b).add(new C13197i(c10469b, c10473f));
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: j */
    public AbstractC1301s mo2258j(AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        if (((AbstractC1301s) this.f3522e) == null) {
            this.f3522e = abstractC1301s3.mo3025c();
        }
        AbstractC1301s abstractC1301s4 = (AbstractC1301s) this.f3522e;
        if (abstractC1301s4 == null) {
            AbstractC6405j.m14283k("endVelocityVector");
            throw null;
        }
        int iMo3024b = abstractC1301s4.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            AbstractC1301s abstractC1301s5 = (AbstractC1301s) this.f3522e;
            if (abstractC1301s5 == null) {
                AbstractC6405j.m14283k("endVelocityVector");
                throw null;
            }
            abstractC1301s5.mo3027e(((InterfaceC1303t) this.f3519b).get(i11).mo2996d(abstractC1301s.mo3023a(i11), abstractC1301s2.mo3023a(i11), abstractC1301s3.mo3023a(i11)), i11);
        }
        AbstractC1301s abstractC1301s6 = (AbstractC1301s) this.f3522e;
        if (abstractC1301s6 != null) {
            return abstractC1301s6;
        }
        AbstractC6405j.m14283k("endVelocityVector");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: j0 */
    public Object m2259j0(AbstractC9529c abstractC9529c) throws Throwable {
        C6086u0 c6086u0;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        C0919r c0919r = (C0919r) this.f3520c;
        if (abstractC9529c instanceof C6086u0) {
            c6086u0 = (C6086u0) abstractC9529c;
            int i11 = c6086u0.f27134H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6086u0.f27134H = i11 - Integer.MIN_VALUE;
            } else {
                c6086u0 = new C6086u0(this, abstractC9529c);
            }
        } else {
            c6086u0 = new C6086u0(this, abstractC9529c);
        }
        Object obj = c6086u0.f27136f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6086u0.f27134H;
        Unit unit = Unit.f28134a;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (c0919r.mo2411T()) {
                    return unit;
                }
                mutex = (C7414b) this.f3519b;
                c6086u0.f27135e = mutex;
                c6086u0.f27134H = 1;
                if (mutex.mo14314a(c6086u0) != obj2) {
                }
                return obj2;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = c6086u0.f27135e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    c0919r.m2418d0(unit);
                    mutex2.mo14315d(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.mo14315d(null);
                    throw th2;
                }
            }
            Mutex mutex3 = c6086u0.f27135e;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex3;
            if (c0919r.mo2411T()) {
                mutex.mo14315d(null);
                return unit;
            }
            c6086u0.f27135e = mutex;
            c6086u0.f27134H = 2;
            if (m2227L(c6086u0) != obj2) {
                mutex2 = mutex;
                c0919r.m2418d0(unit);
                mutex2.mo14315d(null);
                return unit;
            }
            return obj2;
        } catch (Throwable th4) {
            Mutex mutex4 = mutex;
            th2 = th4;
            mutex2 = mutex4;
            mutex2.mo14315d(null);
            throw th2;
        }
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: k */
    public void mo2260k(BigInteger bigInteger, SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }

    @Override // p328nw.InterfaceC7676o
    /* JADX INFO: renamed from: k0 */
    public InterfaceC7675n mo2261k0(C10469b c10469b) {
        ArrayList arrayList = new ArrayList();
        return new C0726b0(((C10762a) this.f3520c).m20092G(c10469b, InterfaceC9216o0.f38079L0, arrayList), this, arrayList);
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: l */
    public void mo2262l(C7538r c7538r) {
        C7536p c7536p = c7538r.f31428b;
        C6132i c6132iM13919a = AbstractC6142s.m13919a(c7538r);
        if (c7538r.f31427a.f31444e != 6) {
            throw new RuntimeException("shouldn't happen");
        }
        C7531k c7531kM2238X = m2238X();
        if (c6132iM13919a.f27258e == (c7531kM2238X != null)) {
            m2223G((C6128e) this.f3521d);
            m2223G(new C6144u(c6132iM13919a, c7536p, C6143t.m13920a(c7538r, c7531kM2238X)));
        } else {
            throw new RuntimeException("Insn with result/move-result-pseudo mismatch" + c7538r);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public C1219i m2263l0(int i11, C10469b c10469b, C11523a c11523a) {
        C7679r c7679r = new C7679r(((C7679r) this.f3519b).f32141a + '@' + i11);
        C6455o c6455o = (C6455o) this.f3522e;
        HashMap map = (HashMap) c6455o.f28243c;
        List arrayList = (List) map.get(c7679r);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(c7679r, arrayList);
        }
        return ((C10762a) c6455o.f28242b).m20093H(c10469b, c11523a, arrayList);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: m */
    public void mo440m() {
        switch (this.f3518a) {
            case 20:
                ArrayList arrayList = (ArrayList) this.f3520c;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((C6455o) this.f3521d).f28243c).put((C7679r) this.f3519b, arrayList);
                }
                break;
            case 21:
                ((C1219i) this.f3520c).mo440m();
                ((ArrayList) ((C0726b0) this.f3521d).f3519b).add(new C13188a((InterfaceC9536b) AbstractC7332o.m15749k0((ArrayList) this.f3522e)));
                break;
            default:
                C1219i c1219i = (C1219i) this.f3522e;
                C10473f c10473f = (C10473f) this.f3521d;
                ArrayList elements = (ArrayList) this.f3519b;
                c1219i.getClass();
                AbstractC6405j.m14278f(elements, "elements");
                if (c10473f != null) {
                    C10458r0 c10458r0M19566b = AbstractC10308x8.m19566b(c10473f, (InterfaceC9196f) c1219i.f5122e);
                    if (c10458r0M19566b != null) {
                        HashMap map = (HashMap) c1219i.f5120c;
                        List listM19783d = AbstractC10488k.m19783d(elements);
                        AbstractC7022x type = c10458r0M19566b.getType();
                        AbstractC6405j.m14277e(type, "getType(...)");
                        map.put(c10473f, new C13214z(listM19783d, type));
                        break;
                    } else if (((C10762a) c1219i.f5121d).m20091F((C10469b) c1219i.f5124s) && AbstractC6405j.m14274b(c10473f.m19776b(), "value")) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : elements) {
                            if (obj instanceof C13188a) {
                                arrayList2.add(obj);
                            }
                        }
                        List list = (List) c1219i.f5123f;
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            list.add((InterfaceC9536b) ((C13188a) it.next()).f48430a);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // g10.InterfaceC5017b
    /* JADX INFO: renamed from: n */
    public void mo2264n(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f3520c;
        byte[] bArr3 = (byte[]) this.f3521d;
        C11592b c11592b = (C11592b) this.f3519b;
        this.f3522e = bigInteger;
        int length = bArr.length * 8;
        int iBitLength = bigInteger.bitLength();
        BigInteger bigInteger3 = AbstractC1062b.f4799a;
        BigInteger bigInteger4 = new BigInteger(1, bArr);
        if (length > iBitLength) {
            bigInteger4 = bigInteger4.shiftRight(length - iBitLength);
        }
        if (bigInteger4.compareTo(bigInteger) >= 0) {
            bigInteger4 = bigInteger4.subtract(bigInteger);
        }
        int iM2609g = AbstractC1062b.m2609g(bigInteger);
        byte[] bArrM2605c = AbstractC1062b.m2605c(iM2609g, bigInteger2);
        byte[] bArrM2605c2 = AbstractC1062b.m2605c(iM2609g, bigInteger4);
        Arrays.fill(bArr2, (byte) 0);
        Arrays.fill(bArr3, (byte) 1);
        c11592b.mo307a(new C1388t0(bArr2));
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo310d((byte) 0);
        c11592b.mo311e(0, bArrM2605c.length, bArrM2605c);
        c11592b.mo311e(0, bArrM2605c2.length, bArrM2605c2);
        c11592b.mo309c(0, bArr2);
        c11592b.mo307a(new C1388t0(0, bArr2.length, bArr2));
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo309c(0, bArr3);
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo310d((byte) 1);
        c11592b.mo311e(0, bArrM2605c.length, bArrM2605c);
        c11592b.mo311e(0, bArrM2605c2.length, bArrM2605c2);
        c11592b.mo309c(0, bArr2);
        c11592b.mo307a(new C1388t0(0, bArr2.length, bArr2));
        c11592b.mo311e(0, bArr3.length, bArr3);
        c11592b.mo309c(0, bArr3);
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: o */
    public AbstractC1301s mo318o(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        if (((AbstractC1301s) this.f3520c) == null) {
            this.f3520c = abstractC1301s.mo3025c();
        }
        AbstractC1301s abstractC1301s4 = (AbstractC1301s) this.f3520c;
        if (abstractC1301s4 == null) {
            AbstractC6405j.m14283k("valueVector");
            throw null;
        }
        int iMo3024b = abstractC1301s4.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            AbstractC1301s abstractC1301s5 = (AbstractC1301s) this.f3520c;
            if (abstractC1301s5 == null) {
                AbstractC6405j.m14283k("valueVector");
                throw null;
            }
            abstractC1301s5.mo3027e(((InterfaceC1303t) this.f3519b).get(i11).mo2997e(j11, abstractC1301s.mo3023a(i11), abstractC1301s2.mo3023a(i11), abstractC1301s3.mo3023a(i11)), i11);
        }
        AbstractC1301s abstractC1301s6 = (AbstractC1301s) this.f3520c;
        if (abstractC1301s6 != null) {
            return abstractC1301s6;
        }
        AbstractC6405j.m14283k("valueVector");
        throw null;
    }

    @Override // p513vy.InterfaceC10861f
    public void onFailure(Call call, IOException iOException) {
        ((C6182b) this.f3519b).f27514e.remove(call);
        AbstractC4012c.m11452d("OhttpClient", "OHTTP call failed: " + iOException.getMessage(), iOException);
        ((C6181a) this.f3520c).m13990j(iOException);
        C6455o c6455o = (C6455o) this.f3521d;
        c6455o.m14352g(iOException);
        C7293b c7293b = (C7293b) c6455o.f28242b;
        if (c7293b.f30846r.compareAndSet(false, true)) {
            c7293b.f30850v.m4046h(true, new RunnableC7292a((AbstractC8618d) c6455o.f28243c, c7293b, 2));
        }
    }

    @Override // p513vy.InterfaceC10861f
    public void onResponse(Call call, Response response) {
        ConcurrentHashMap concurrentHashMap = ((C6182b) this.f3519b).f27514e;
        CompletableFuture completableFuture = ((C6181a) this.f3520c).f27505e;
        try {
            m2220D(response);
        } finally {
            if (completableFuture.complete(null)) {
                AbstractC4012c.m11451c("OhttpClient", "Request stream finished after response completed");
            }
            concurrentHashMap.remove(call);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r5.mo2387x(r0) == r1) goto L22;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m2265r(AbstractC9529c abstractC9529c) {
        C0754x c0754x;
        C0919r c0919r;
        if (abstractC9529c instanceof C0754x) {
            c0754x = (C0754x) abstractC9529c;
            int i11 = c0754x.f3658H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0754x.f3658H = i11 - Integer.MIN_VALUE;
            } else {
                c0754x = new C0754x(this, abstractC9529c);
            }
        } else {
            c0754x = new C0754x(this, abstractC9529c);
        }
        Object obj = c0754x.f3660f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0754x.f3658H;
        if (i12 != 0) {
            if (i12 == 1) {
                c0919r = c0754x.f3659e;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
        AbstractC11267qe.m20542b(obj);
        C0919r c0919rM2360b = AbstractC0878d0.m2360b();
        C4061j c4061j = (C4061j) this.f3522e;
        C0728c0 c0728c0 = new C0728c0(c0919rM2360b);
        c0754x.f3659e = c0919rM2360b;
        c0754x.f3658H = 1;
        if (c4061j.mo11474k(c0728c0, c0754x) != enumC9174a) {
            c0919r = c0919rM2360b;
        }
        return enumC9174a;
        c0754x.f3659e = null;
        c0754x.f3658H = 2;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: s */
    public void mo446s(C10473f c10473f, C10469b c10469b, C10473f c10473f2) {
        ((C1219i) this.f3519b).mo446s(c10473f, c10469b, c10473f2);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14841. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t */
    public java.lang.Object m2266t(p557xo.C12050n r33, java.lang.String r34, java.lang.String r35, boolean r36, com.sec.spac.core.domain.model.AnonymousTokens r37, java.util.List r38, p349oo.C7887a r39, p349oo.C7887a r40, p233j4.C6078q0 r41, je.C6146a r42, su.AbstractC9529c r43) {
        /*
            Method dump skipped, instruction units count: 1484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.C0726b0.m2266t(xo.n, java.lang.String, java.lang.String, boolean, com.sec.spac.core.domain.model.AnonymousTokens, java.util.List, oo.a, oo.a, j4.q0, je.a, su.c):java.lang.Object");
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: v */
    public AbstractC1301s mo325v(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        if (((AbstractC1301s) this.f3521d) == null) {
            this.f3521d = abstractC1301s3.mo3025c();
        }
        AbstractC1301s abstractC1301s4 = (AbstractC1301s) this.f3521d;
        if (abstractC1301s4 == null) {
            AbstractC6405j.m14283k("velocityVector");
            throw null;
        }
        int iMo3024b = abstractC1301s4.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            AbstractC1301s abstractC1301s5 = (AbstractC1301s) this.f3521d;
            if (abstractC1301s5 == null) {
                AbstractC6405j.m14283k("velocityVector");
                throw null;
            }
            abstractC1301s5.mo3027e(((InterfaceC1303t) this.f3519b).get(i11).mo2994b(j11, abstractC1301s.mo3023a(i11), abstractC1301s2.mo3023a(i11), abstractC1301s3.mo3023a(i11)), i11);
        }
        AbstractC1301s abstractC1301s6 = (AbstractC1301s) this.f3521d;
        if (abstractC1301s6 != null) {
            return abstractC1301s6;
        }
        AbstractC6405j.m14283k("velocityVector");
        throw null;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: w */
    public void mo450w(C10473f c10473f, C13194f c13194f) {
        ((C1219i) this.f3519b).mo450w(c10473f, c13194f);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: x */
    public InterfaceC7675n mo451x(C10469b c10469b, C10473f c10473f) {
        return ((C1219i) this.f3519b).mo451x(c10469b, c10473f);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: y */
    public void mo452y(C10473f c10473f, Object obj) {
        ((C1219i) this.f3519b).mo452y(c10473f, obj);
    }

    public C0726b0(InterfaceC5263v interfaceC5263v) {
        this.f3518a = 6;
        C11592b c11592b = new C11592b((InterfaceC5264w) interfaceC5263v);
        this.f3519b = c11592b;
        int i11 = c11592b.f44851b;
        this.f3521d = new byte[i11];
        this.f3520c = new byte[i11];
    }

    public /* synthetic */ C0726b0(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f3518a = i11;
        this.f3519b = obj;
        this.f3520c = obj2;
        this.f3521d = obj3;
        this.f3522e = obj4;
    }

    public C0726b0(C4679l attestationKeyPolicyHandler, C8642l attestationLocalDataSource, C7612n0 spacTransparencyReportRepository) {
        this.f3518a = 0;
        AbstractC6405j.m14278f(attestationKeyPolicyHandler, "attestationKeyPolicyHandler");
        AbstractC6405j.m14278f(attestationLocalDataSource, "attestationLocalDataSource");
        AbstractC6405j.m14278f(spacTransparencyReportRepository, "spacTransparencyReportRepository");
        this.f3519b = attestationKeyPolicyHandler;
        this.f3520c = attestationLocalDataSource;
        this.f3521d = spacTransparencyReportRepository;
        this.f3522e = AbstractC10326z6.m19579a(EnumC1814f0.EDITION_MAX_VALUE, 6, null);
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e)), null, null, new C0548l0(this, (Continuation) null, 2), 3);
    }

    public C0726b0(C8642l c8642l, C0009b hpkeFactory, C6455o c6455o) {
        this.f3518a = 15;
        AbstractC6405j.m14278f(hpkeFactory, "hpkeFactory");
        this.f3519b = c8642l;
        this.f3520c = hpkeFactory;
        this.f3521d = c6455o;
    }

    public C0726b0(Context context, File file) {
        this.f3518a = 4;
        C0244b c0244b = new C0244b(22);
        this.f3519b = file;
        this.f3520c = c0244b;
        this.f3521d = context.getApplicationContext();
        this.f3522e = new Object();
    }

    public C0726b0(C6452l c6452l, InterfaceC9182a0 module) {
        this.f3518a = 27;
        AbstractC6405j.m14278f(module, "module");
        this.f3519b = c6452l;
        this.f3520c = module;
        this.f3521d = c6452l.m14338b(new C9188c0(this, 0));
        this.f3522e = c6452l.m14338b(new C9188c0(this, 1));
    }

    public C0726b0(C8309h0 c8309h0, C9246h c9246h, C8724a c8724a, C5490c0 c5490c0) {
        this.f3518a = 9;
        this.f3519b = c9246h;
        this.f3520c = c8724a;
        this.f3521d = c5490c0;
        List list = c8309h0.f35045s;
        AbstractC6405j.m14277e(list, "getClass_List(...)");
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (Object obj : list) {
            linkedHashMap.put(AbstractC11400y1.m20675a((C9246h) this.f3519b, ((C8315k) obj).f35135e), obj);
        }
        this.f3522e = linkedHashMap;
    }

    public C0726b0(CoroutineScope coroutineScope, C5422b c5422b, C0934w c0934w, C0548l0 c0548l0) {
        this.f3518a = 11;
        this.f3519b = coroutineScope;
        this.f3520c = c0548l0;
        this.f3522e = AbstractC10326z6.m19579a(EnumC1814f0.EDITION_MAX_VALUE, 6, null);
        this.f3521d = new C4206c((byte) 0, 18);
        Job job = (Job) coroutineScope.mo1514d().mo2090U(C0940y.f3999b);
        if (job != null) {
            job.mo2405J(new C0758b(c5422b, this, c0934w, 6));
        }
    }

    public C0726b0(Application application, C4678k c4678k, EnumC4006c enumC4006c) {
        this.f3518a = 5;
        this.f3519b = application;
        this.f3520c = c4678k;
        c4678k.getClass();
        this.f3521d = null;
        this.f3522e = enumC4006c;
    }

    public C0726b0(InterfaceC9083p5 interfaceC9083p5) {
        this.f3518a = 25;
        this.f3520c = AbstractC9027h5.m18327b();
        this.f3521d = AbstractC9027h5.m18327b();
        this.f3522e = AbstractC9027h5.m18327b();
        this.f3519b = interfaceC9083p5;
    }

    public C0726b0(int i11) {
        this.f3518a = i11;
        switch (i11) {
            case 18:
                this.f3519b = new C12935e(0);
                this.f3520c = new SparseArray();
                this.f3521d = new LongSparseArray();
                this.f3522e = new C12935e(0);
                break;
            case 28:
                break;
            default:
                this.f3519b = new C0078f(10);
                this.f3520c = new C12938f0(0);
                this.f3521d = new ArrayList();
                this.f3522e = new HashSet();
                break;
        }
    }

    public C0726b0(ExecutorService executorService) {
        this.f3518a = 17;
        this.f3521d = new Handler(Looper.getMainLooper());
        this.f3522e = new ExecutorC1614l(1, this);
        ExecutorC0625a1 executorC0625a1 = new ExecutorC0625a1(executorService, 1);
        this.f3519b = executorC0625a1;
        this.f3520c = AbstractC0878d0.m2376r(executorC0625a1);
    }

    public C0726b0(Typeface typeface, C8120b c8120b) {
        int i11;
        int i12;
        int i13;
        int i14;
        this.f3518a = 23;
        this.f3522e = typeface;
        this.f3519b = c8120b;
        this.f3521d = new C7809p(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
        int iM11258a = c8120b.m11258a(6);
        if (iM11258a != 0) {
            int i15 = iM11258a + c8120b.f20440a;
            i11 = ((ByteBuffer) c8120b.f20443d).getInt(((ByteBuffer) c8120b.f20443d).getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        this.f3520c = new char[i11 * 2];
        int iM11258a2 = c8120b.m11258a(6);
        if (iM11258a2 != 0) {
            int i16 = iM11258a2 + c8120b.f20440a;
            i12 = ((ByteBuffer) c8120b.f20443d).getInt(((ByteBuffer) c8120b.f20443d).getInt(i16) + i16);
        } else {
            i12 = 0;
        }
        for (int i17 = 0; i17 < i12; i17++) {
            C7812s c7812s = new C7812s(this, i17);
            C8119a c8119aM16550b = c7812s.m16550b();
            int iM11258a3 = c8119aM16550b.m11258a(4);
            Character.toChars(iM11258a3 != 0 ? ((ByteBuffer) c8119aM16550b.f20443d).getInt(iM11258a3 + c8119aM16550b.f20440a) : 0, (char[]) this.f3520c, i17 * 2);
            C8119a c8119aM16550b2 = c7812s.m16550b();
            int iM11258a4 = c8119aM16550b2.m11258a(16);
            if (iM11258a4 != 0) {
                int i18 = iM11258a4 + c8119aM16550b2.f20440a;
                i13 = ((ByteBuffer) c8119aM16550b2.f20443d).getInt(((ByteBuffer) c8119aM16550b2.f20443d).getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            if (i13 > 0) {
                C7809p c7809p = (C7809p) this.f3521d;
                C8119a c8119aM16550b3 = c7812s.m16550b();
                int iM11258a5 = c8119aM16550b3.m11258a(16);
                if (iM11258a5 != 0) {
                    int i19 = iM11258a5 + c8119aM16550b3.f20440a;
                    i14 = ((ByteBuffer) c8119aM16550b3.f20443d).getInt(((ByteBuffer) c8119aM16550b3.f20443d).getInt(i19) + i19);
                } else {
                    i14 = 0;
                }
                c7809p.m16543a(c7812s, 0, i14 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public C0726b0(C4544j c4544j, C0076d c0076d) {
        this.f3518a = 12;
        if (c4544j != null) {
            this.f3519b = c4544j;
            this.f3520c = c0076d;
            this.f3521d = null;
            this.f3522e = null;
            return;
        }
        throw new NullPointerException("unprocessedInsns == null");
    }

    public C0726b0(C6455o c6455o, C7679r c7679r) {
        this.f3518a = 20;
        this.f3522e = c6455o;
        this.f3518a = 20;
        this.f3521d = c6455o;
        this.f3519b = c7679r;
        this.f3520c = new ArrayList();
    }

    public C0726b0(C5480a c5480a, InterfaceC5484e typeParameterResolver, Lazy lazy) {
        this.f3518a = 8;
        AbstractC6405j.m14278f(typeParameterResolver, "typeParameterResolver");
        this.f3519b = c5480a;
        this.f3520c = typeParameterResolver;
        this.f3521d = lazy;
        this.f3522e = new C0076d(this, typeParameterResolver);
    }

    public C0726b0(Context context, ActionMode.Callback callback) {
        this.f3518a = 29;
        this.f3520c = context;
        this.f3519b = callback;
        this.f3521d = new ArrayList();
        this.f3522e = new C12938f0(0);
    }

    public C0726b0(C10762a c10762a, C10473f c10473f, C1219i c1219i) {
        this.f3518a = 22;
        this.f3520c = c10762a;
        this.f3521d = c10473f;
        this.f3522e = c1219i;
        this.f3519b = new ArrayList();
    }

    public C0726b0(C1219i c1219i, C0726b0 c0726b0, ArrayList arrayList) {
        this.f3518a = 21;
        this.f3520c = c1219i;
        this.f3521d = c0726b0;
        this.f3522e = arrayList;
        this.f3519b = c1219i;
    }

    public C0726b0(C6216i c6216i) {
        this.f3518a = 16;
        this.f3522e = c6216i;
        List list = c6216i.f27586e.f35141l2;
        AbstractC6405j.m14277e(list, "getEnumEntryList(...)");
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a < 16 ? 16 : iM15647a);
        for (Object obj : list) {
            linkedHashMap.put(AbstractC11400y1.m20676b((InterfaceC9244f) c6216i.f27583X.f25309b, ((C8339w) obj).f35315d), obj);
        }
        this.f3519b = linkedHashMap;
        C6216i c6216i2 = (C6216i) this.f3522e;
        this.f3520c = ((C5500k) c6216i2.f27583X.f25308a).f25281a.m14339c(new C0158t0(5, this, c6216i2));
        C6452l c6452l = ((C5500k) ((C6216i) this.f3522e).f27583X.f25308a).f25281a;
        C3950h c3950h = new C3950h(9, this);
        c6452l.getClass();
        this.f3521d = new C6449i(c6452l, c3950h);
    }

    public C0726b0(C6093y c6093y, List list) {
        this.f3518a = 10;
        this.f3522e = c6093y;
        this.f3519b = new C7414b();
        this.f3520c = AbstractC0878d0.m2360b();
        this.f3521d = AbstractC7332o.m15762v0(list);
    }

    public C0726b0(C6143t c6143t, C4679l c4679l) {
        this.f3518a = 13;
        this.f3522e = c6143t;
        this.f3519b = c4679l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0726b0(InterfaceC1268b0 interfaceC1268b0) {
        this(2, new C8642l(5, interfaceC1268b0));
        this.f3518a = 2;
    }

    public C0726b0(C9122v2 c9122v2) {
        this.f3518a = 26;
        this.f3522e = c9122v2;
        this.f3519b = new Object();
        this.f3520c = new HashSet();
    }
}
