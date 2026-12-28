package p097dn;

import ac.C0218d;
import ac.C0222h;
import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.C0656l;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3288a;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mo.InterfaceC7289a;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import org.json.JSONException;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p124en.AbstractC4274a;
import p172g9.AbstractC5116s;
import p402qq.C8605a;
import p447sq.C9481a;
import p461tq.AbstractC9875z0;
import p474u9.AbstractC10206n7;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p477ud.C10373a;
import p504vm.C10762a;
import p522w9.C11264qb;
import p522w9.C11303sc;
import p522w9.C11338ub;
import p522w9.EnumC11057fc;
import p522w9.EnumC11076gc;
import p522w9.EnumC11245pb;
import p522w9.InterfaceC11361vg;
import p555xm.AbstractC12034a;
import p566xx.AbstractC12165o;
import t00.C9699a;
import td.AbstractC9786a;
import td.C9790e;

/* JADX INFO: renamed from: dn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4005b implements InterfaceC7289a, InterfaceC11361vg {

    /* JADX INFO: renamed from: a */
    public final long f20779a;

    /* JADX INFO: renamed from: b */
    public final Object f20780b;

    /* JADX INFO: renamed from: c */
    public final Object f20781c;

    /* JADX INFO: renamed from: d */
    public final Object f20782d;

    /* JADX INFO: renamed from: e */
    public final Object f20783e;

    /* JADX INFO: renamed from: f */
    public Object f20784f;

    public /* synthetic */ C4005b(C9790e c9790e, long j11, EnumC11076gc enumC11076gc, C0218d c0218d, C0218d c0218d2, C10373a c10373a) {
        this.f20780b = c9790e;
        this.f20779a = j11;
        this.f20781c = enumC11076gc;
        this.f20782d = c0218d;
        this.f20783e = c0218d2;
        this.f20784f = c10373a;
    }

    @Override // p522w9.InterfaceC11361vg
    /* JADX INFO: renamed from: a */
    public C0222h mo11440a() {
        int allocationByteCount;
        EnumC11245pb enumC11245pb;
        C9790e c9790e = (C9790e) this.f20780b;
        long j11 = this.f20779a;
        EnumC11076gc enumC11076gc = (EnumC11076gc) this.f20781c;
        C0218d c0218d = (C0218d) this.f20782d;
        C0218d c0218d2 = (C0218d) this.f20783e;
        C10373a c10373a = (C10373a) this.f20784f;
        C0179d c0179d = new C0179d(17, false);
        C0179d c0179d2 = new C0179d(16, false);
        c0179d2.f523b = Long.valueOf(j11 & Long.MAX_VALUE);
        c0179d2.f524c = enumC11076gc;
        c0179d2.f525d = Boolean.valueOf(C9790e.f40185k);
        Boolean bool = Boolean.TRUE;
        c0179d2.f526e = bool;
        c0179d2.f527f = bool;
        c0179d.f523b = new C11338ub(c0179d2);
        c0179d.f524c = AbstractC9786a.m19028a(c9790e.f40186e);
        c0179d.f525d = c0218d.m518g();
        c0179d.f526e = c0218d2.m518g();
        int i11 = c10373a.f41547d;
        if (i11 == -1) {
            Bitmap bitmap = c10373a.f41544a;
            AbstractC5116s.m12595e(bitmap);
            allocationByteCount = bitmap.getAllocationByteCount();
        } else {
            if (i11 == 17 || i11 == 842094169) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            if (i11 == 35) {
                AbstractC5116s.m12595e(null);
                throw null;
            }
            allocationByteCount = 0;
        }
        C9699a c9699a = new C9699a((char) 0, 15);
        if (i11 == -1) {
            enumC11245pb = EnumC11245pb.BITMAP;
        } else if (i11 == 35) {
            enumC11245pb = EnumC11245pb.YUV_420_888;
        } else if (i11 == 842094169) {
            enumC11245pb = EnumC11245pb.YV12;
        } else if (i11 != 16) {
            enumC11245pb = i11 != 17 ? EnumC11245pb.UNKNOWN_FORMAT : EnumC11245pb.NV21;
        } else {
            enumC11245pb = EnumC11245pb.NV16;
        }
        c9699a.f40026b = enumC11245pb;
        c9699a.f40027c = Integer.valueOf(allocationByteCount & EnumC1814f0.EDITION_MAX_VALUE);
        c0179d.f527f = new C11264qb(c9699a);
        C10762a c10762a = new C10762a(10);
        c10762a.f42936d = c9790e.f40191j ? EnumC11057fc.TYPE_THICK : EnumC11057fc.TYPE_THIN;
        c10762a.f42937e = new C11303sc(c0179d);
        return new C0222h(c10762a, 0);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m11441b(int i11, long j11) {
        String strM15727O;
        Pair pair = new Pair(Integer.valueOf(i11), Long.valueOf(j11));
        HashMap map = (HashMap) this.f20784f;
        byte[] bArr = (byte[]) map.get(pair);
        if (bArr != null) {
            return bArr;
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("tile index must be non-negative");
        }
        if (j11 == 0) {
            strM15727O = "000";
        } else {
            ArrayList arrayList = new ArrayList();
            long j12 = j11;
            for (long j13 = 0; j12 > j13; j13 = 0) {
                long j14 = 1000;
                arrayList.add(AbstractC12165o.m21653H(String.valueOf(j12 % j14), 3, '0'));
                j12 /= j14;
            }
            Collections.reverse(arrayList);
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            int size = arrayList.size();
            int i12 = 0;
            int i13 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                int i14 = i13 + 1;
                if (i13 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                String strM8492i = (String) obj;
                if (i13 < AbstractC7333p.m15778h(arrayList)) {
                    strM8492i = AbstractC2834b.m8492i("x", strM8492i);
                }
                arrayList2.add(strM8492i);
                i13 = i14;
            }
            strM15727O = AbstractC7332o.m15727O(arrayList2, "/", null, null, null, 62);
        }
        long j15 = this.f20779a;
        int iM19099r = AbstractC9875z0.m19099r(i11, j11, j15);
        if (iM19099r <= 0) {
            throw new IllegalArgumentException(("tile (" + i11 + "," + j11 + ") not present for tree size " + j15).toString());
        }
        if (iM19099r != 256) {
            strM15727O = strM15727O + ".p/" + iM19099r;
        }
        byte[] bArr2 = (byte[]) ((C0656l) this.f20782d).invoke(AbstractC12165o.m21670Y((String) this.f20781c, '/') + "/tile/" + i11 + "/" + strM15727O);
        map.put(pair, bArr2);
        return bArr2;
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() throws Throwable {
        InputStream errorStream;
        C4004a c4004a = (C4004a) this.f20783e;
        BufferedReader bufferedReader = null;
        try {
            int responseCode = ((HttpsURLConnection) this.f20784f).getResponseCode();
            errorStream = responseCode >= 400 ? ((HttpsURLConnection) this.f20784f).getErrorStream() : ((HttpsURLConnection) this.f20784f).getInputStream();
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream));
                    try {
                        String string = new JSONObject(bufferedReader2.readLine()).getString("rc");
                        if (responseCode == 200 && string.equalsIgnoreCase("1000")) {
                            AbstractC10217o7.m19478d("Success : " + responseCode + " " + string);
                        } else {
                            AbstractC10217o7.m19478d("Fail : " + responseCode + " " + string);
                        }
                        if (c4004a != null) {
                            if (responseCode == 200 && string.equalsIgnoreCase("1000")) {
                                ((Application) c4004a.f20778c.f3519b).getSharedPreferences(AbstractC10227p7.m19490a("SATerms"), 0).edit().remove(c4004a.f20776a).apply();
                                c4004a.m11439b(true);
                            } else {
                                c4004a.m11438a(string, "", "");
                            }
                        }
                        m11443e(bufferedReader2, errorStream);
                        return 0;
                    } catch (Exception unused) {
                        bufferedReader = bufferedReader2;
                        if (c4004a != null) {
                            c4004a.m11438a("", "", "");
                        }
                        m11443e(bufferedReader, errorStream);
                        return 0;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        m11443e(bufferedReader, errorStream);
                        throw th;
                    }
                } catch (Exception unused2) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            errorStream = null;
        } catch (Throwable th4) {
            th = th4;
            errorStream = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public byte[] m11442d(C8605a id2) throws NoSuchAlgorithmException {
        byte[] bArrM18620a;
        int i11;
        long j11;
        long j12;
        int i12;
        int iM19099r;
        AbstractC6405j.m14278f(id2, "id");
        Pair pair = new Pair(Integer.valueOf(id2.f36288a), Long.valueOf(id2.f36289b));
        HashMap map = (HashMap) this.f20783e;
        byte[] bArr = (byte[]) map.get(pair);
        if (bArr != null) {
            return bArr;
        }
        int i13 = id2.f36288a;
        long j13 = id2.f36289b;
        long j14 = this.f20779a;
        if (i13 == 0) {
            long j15 = 256;
            long j16 = j13 / j15;
            int i14 = (int) (j13 % j15);
            int iM19099r2 = AbstractC9875z0.m19099r(0, j16, j14);
            if (i14 >= iM19099r2) {
                StringBuilder sbM169u = AbstractC0073a.m169u(j13, "leaf ", " out of tree ");
                sbM169u.append(j14);
                throw new IllegalArgumentException(sbM169u.toString().toString());
            }
            byte[] bArrM11441b = m11441b(0, j16);
            bArrM18620a = (iM19099r2 == 256 ? AbstractC9875z0.m19096o(bArrM11441b) : AbstractC9875z0.m19095n(iM19099r2, bArrM11441b))[i14];
        } else if (i13 < 8 || i13 % 8 != 0 || (i12 = (int) (j13 % j11)) >= (iM19099r = AbstractC9875z0.m19099r((i11 = i13 / 8), (j12 = j13 / (j11 = (long) 256)), j14))) {
            int i15 = i13 - 1;
            long j17 = j13 * ((long) 2);
            bArrM18620a = ((C9481a) this.f20780b).m18620a(m11442d(new C8605a(i15, j17)), m11442d(new C8605a(i15, j17 + 1)));
        } else {
            byte[] bArrM11441b2 = m11441b(i11, j12);
            bArrM18620a = (iM19099r == 256 ? AbstractC9875z0.m19096o(bArrM11441b2) : AbstractC9875z0.m19095n(iM19099r, bArrM11441b2))[i12];
        }
        map.put(pair, bArrM18620a);
        return bArrM18620a;
    }

    /* JADX INFO: renamed from: e */
    public void m11443e(BufferedReader bufferedReader, InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                AbstractC10217o7.m19478d("[Register Client] " + e2.getMessage());
                return;
            }
        }
        if (bufferedReader != null) {
            bufferedReader.close();
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) this.f20784f;
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: f */
    public String m11444f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, (String) this.f20781c);
            jSONObject.put(SpeechRecognitionConst.Value.METADATA_TYPE_LID, (String) this.f20782d);
            jSONObject.put("ts", String.valueOf(this.f20779a));
        } catch (JSONException e2) {
            AbstractC10217o7.m19482h("failed to make body" + e2.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: g */
    public void m11445g(URL url, String str) throws IOException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        this.f20784f = httpsURLConnection;
        httpsURLConnection.setSSLSocketFactory(((SSLContext) AbstractC12034a.f45834a.f32546a).getSocketFactory());
        ((HttpsURLConnection) this.f20784f).setRequestMethod(((EnumC3288a) this.f20780b).m9999a());
        ((HttpsURLConnection) this.f20784f).setConnectTimeout(3000);
        ((HttpsURLConnection) this.f20784f).setRequestProperty("Content-Type", "application/json");
        ((HttpsURLConnection) this.f20784f).setDoOutput(true);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(((HttpsURLConnection) this.f20784f).getOutputStream());
        bufferedOutputStream.write(str.getBytes());
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        String str = (String) this.f20781c;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(((EnumC3288a) this.f20780b).m10000b()).buildUpon();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            builderBuildUpon.appendQueryParameter(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, str).appendQueryParameter("ts", strValueOf).appendQueryParameter("hc", AbstractC10206n7.m19473a(str + strValueOf + AbstractC4274a.f21534a));
            URL url = new URL(builderBuildUpon.build().toString());
            String strM11444f = m11444f();
            if (TextUtils.isEmpty(strM11444f)) {
                Log.w("SamsungAnalytics605079", "[Register Client] body is empty");
            } else {
                m11445g(url, strM11444f);
            }
        } catch (Exception e2) {
            AbstractC10217o7.m19478d("[Register Client] " + e2.getMessage());
        }
    }

    public C4005b(String logPrefix, long j11, C9481a hasher, C0656l c0656l) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        AbstractC6405j.m14278f(hasher, "hasher");
        this.f20781c = logPrefix;
        this.f20779a = j11;
        this.f20780b = hasher;
        this.f20782d = c0656l;
        this.f20783e = new HashMap();
        this.f20784f = new HashMap();
    }

    public C4005b(String str, long j11, C4004a c4004a) {
        this.f20780b = EnumC3288a.DATA_DELETE;
        this.f20784f = null;
        this.f20781c = "414-399-1005648";
        this.f20782d = str;
        this.f20779a = j11;
        this.f20783e = c4004a;
    }
}
