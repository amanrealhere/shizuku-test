package g10;

import ac.C0222h;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import bw.C1219i;
import bz.C1227a;
import c10.C1368m1;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3289b;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3290c;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import h00.C5231c0;
import h00.C5258q;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h00.InterfaceC5249l0;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6495k0;
import mu.AbstractC7329l;
import o00.C7737k0;
import o00.C7761z;
import p004a3.AbstractC0073a;
import p027b4.C0998f;
import p088d9.C3977g;
import p106dy.C4075x;
import p124en.C4275b;
import p143f9.C4678k;
import p201hw.C5480a;
import p201hw.InterfaceC5484e;
import p225iw.C5874f0;
import p240jc.C6127d;
import p271kx.C6450j;
import p271kx.C6452l;
import p294lw.InterfaceC6971e;
import p306m8.C7238b;
import p359ow.C8055d;
import p359ow.C8056e;
import p372pb.C8214b;
import p389q8.C8541b;
import p418r8.C8916a;
import p418r8.EnumC8918c;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9224s0;
import p463ty.AbstractC9913l;
import p463ty.C9905d;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p499v8.C10725d;
import p504vm.C10762a;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p522w9.AbstractC11358vd;
import p528wm.AbstractC11459a;
import p544x8.InterfaceC11651b;
import p545x9.AbstractC11938x8;
import p564xv.C12108c0;
import p566xx.AbstractC12165o;
import p577y8.InterfaceC12294a;
import p578y9.AbstractC12344cc;
import q00.AbstractC8471a;
import sc.C9434a;
import sc.C9441h;
import sc.InterfaceC9435b;
import zm.C13145b;

/* JADX INFO: renamed from: g10.p */
/* JADX INFO: loaded from: classes2.dex */
public class C5031p implements InterfaceC5249l0, InterfaceC5484e, InterfaceC11651b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23745a;

    /* JADX INFO: renamed from: b */
    public int f23746b;

    /* JADX INFO: renamed from: c */
    public Object f23747c;

    /* JADX INFO: renamed from: d */
    public Object f23748d;

    /* JADX INFO: renamed from: e */
    public Object f23749e;

    /* JADX INFO: renamed from: f */
    public Object f23750f;

    public /* synthetic */ C5031p(int i11) {
        this.f23745a = i11;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m12478f(C5031p c5031p) {
        synchronized (c5031p) {
            boolean z9 = false;
            if (-1 == c5031p.f23746b) {
                AbstractC10217o7.m19475a("Tracker is not initialized, status : " + c5031p.f23746b);
                return false;
            }
            if (1 == c5031p.m12484E() && ((C4275b) c5031p.f23750f).m11735a()) {
                z9 = true;
            }
            return z9;
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m12479z(C5031p c5031p, String str, int i11, String str2, int i12) {
        if ((i12 & 2) != 0) {
            i11 = c5031p.f23746b;
        }
        if ((i12 & 4) != 0) {
            str2 = "";
        }
        c5031p.m12513y(i11, str, str2);
        throw null;
    }

    /* JADX INFO: renamed from: A */
    public void m12480A(byte b9, boolean z9) {
        String str = (String) this.f23750f;
        String strM19175q = AbstractC9913l.m19175q(b9);
        int i11 = z9 ? this.f23746b - 1 : this.f23746b;
        m12479z(this, AbstractC2834b.m8494k("Expected ", strM19175q, ", but had '", (this.f23746b == str.length() || i11 < 0) ? "EOF" : String.valueOf(str.charAt(i11)), "' instead"), i11, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public void m12481B() {
        if (((C6127d) this.f23748d) == null) {
            C0726b0 c0726b0 = (C0726b0) this.f23747c;
            c0726b0.m2233S();
            this.f23748d = (C6127d) c0726b0.f3521d;
        }
    }

    /* JADX INFO: renamed from: C */
    public int m12482C(CharSequence charSequence, int i11) {
        char cCharAt = charSequence.charAt(i11);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m12479z(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: D */
    public C8214b m12483D() {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f23747c;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream == null) {
            return null;
        }
        return new C8214b(this, errorStream);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:46:0x0114  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x0140  */
    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x015f A[EDGE_INSN: B:68:0x015f->B:69:0x0160 BREAK  A[LOOP:0: B:63:0x014e->B:67:0x015c]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0170  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX INFO: renamed from: E */
    public int m12484E() {
        int i11;
        boolean zBooleanValue;
        int i12;
        boolean z9;
        SharedPreferences sharedPreferencesM19491b;
        String strM20605b;
        String string;
        PackageInfo packageInfoM20606c;
        boolean z11;
        String[] strArr;
        boolean z12;
        Application application = (Application) this.f23747c;
        C4678k c4678k = (C4678k) this.f23748d;
        Context context = (Context) this.f23749e;
        if (this.f23746b == 0) {
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null && !userManager.isUserUnlocked()) {
                AbstractC10217o7.m19475a("current user is locked");
                this.f23746b = 0;
                return 0;
            }
            c4678k.getClass();
            if (AbstractC12344cc.f46649a == -1) {
                int iM20604a = AbstractC11358vd.m20604a(context);
                if (iM20604a >= 540000000) {
                    AbstractC12344cc.f46649a = iM20604a >= 600000000 ? 3 : 2;
                } else {
                    AbstractC12344cc.f46649a = -1;
                }
            }
            if (AbstractC12344cc.f46649a == 0) {
                SharedPreferences sharedPreferencesM19491b2 = AbstractC10227p7.m19491b(application);
                EnumC3290c.DLS.m10002a(sharedPreferencesM19491b2.getString("dom", ""));
                EnumC3289b.DLS_DIR.m10001a(sharedPreferencesM19491b2.getString("uri", ""));
                EnumC3289b.DLS_DIR_BAT.m10001a(sharedPreferencesM19491b2.getString("bat-uri", ""));
                if (AbstractC12344cc.m21875b(context)) {
                    AbstractC12344cc.m21876c(application, c4678k, C3977g.m11415i(), C10762a.m20086E(context), new C8056e(18, this));
                }
            }
            SharedPreferences sharedPreferencesM19491b3 = AbstractC10227p7.m19491b(context);
            int i13 = sharedPreferencesM19491b3.getInt("enable_device", 0);
            if (i13 == 0) {
                try {
                    Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
                    zBooleanValue = ((Boolean) cls.getMethod("getBoolean", String.class).invoke(cls.getMethod("getInstance", null).invoke(null, null), "SEC_FLOATING_FEATURE_CONTEXTSERVICE_ENABLE_SURVEY_MODE")).booleanValue();
                } catch (Exception e2) {
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.sec.android.log.diagmonagent.sa/check/diagnostic"), null, null, null);
                        if (cursorQuery != null) {
                            cursorQuery.moveToNext();
                            z12 = 1 == cursorQuery.getInt(0);
                            try {
                                cursorQuery.close();
                            } catch (Exception unused) {
                                AbstractC10217o7.m19475a("DMA is not supported");
                                AbstractC10217o7.m19479e(AbstractC11459a.class, e2);
                                zBooleanValue = z12;
                                if (zBooleanValue) {
                                    AbstractC10217o7.m19475a("cf feature is supported");
                                    sharedPreferencesM19491b3.edit().putInt("enable_device", 1).apply();
                                } else {
                                    AbstractC10217o7.m19475a("feature is not supported");
                                    sharedPreferencesM19491b3.edit().putInt("enable_device", 2).apply();
                                }
                                if (!zBooleanValue) {
                                    AbstractC10217o7.m19475a("Device is not enabled for logging");
                                    this.f23746b = -1;
                                    return -1;
                                }
                                i12 = AbstractC12344cc.f46649a;
                                if (-1 == i12) {
                                    AbstractC10217o7.m19475a("SenderType is None");
                                    this.f23746b = -1;
                                    return -1;
                                }
                                if (i12 == 2) {
                                    packageInfoM20606c = AbstractC11358vd.m20606c(context);
                                    if (packageInfoM20606c != null) {
                                        z11 = false;
                                        break;
                                    }
                                    z11 = false;
                                    break;
                                    if (!z11) {
                                        AbstractC10237q7.m19506i("SamsungAnalytics2 need to define 'com.sec.spp.permission.TOKEN_XXXX' permission in AndroidManifest");
                                        this.f23746b = -1;
                                        return -1;
                                    }
                                }
                                if (AbstractC10237q7.m19502e(context)) {
                                    if (710000000 <= AbstractC11358vd.m20604a(context)) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (z9) {
                                        sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
                                        strM20605b = AbstractC11358vd.m20605b(context);
                                        if (TextUtils.isEmpty(strM20605b)) {
                                            strM20605b = "None";
                                        }
                                        boolean z13 = sharedPreferencesM19491b.getBoolean("sendCommonSuccess", false);
                                        string = sharedPreferencesM19491b.getString("appVersion", "None");
                                        long j11 = sharedPreferencesM19491b.getLong("sendCommonTime", 0L);
                                        Long lValueOf = Long.valueOf(j11);
                                        StringBuilder sbM17555p = AbstractC8471a.m17555p("AppVersion = ", strM20605b, ", prefAppVersion = ", string, ", beforeSendCommonTime = ");
                                        sbM17555p.append(lValueOf);
                                        sbM17555p.append(", success = ");
                                        sbM17555p.append(z13);
                                        AbstractC10217o7.m19475a(sbM17555p.toString());
                                        if (strM20605b.equals(string)) {
                                            AbstractC10217o7.m19475a("send app common");
                                            sharedPreferencesM19491b.edit().putString("appVersion", strM20605b).putLong("sendCommonTime", System.currentTimeMillis()).apply();
                                            ((C13145b) AbstractC3294c.m10009b(application, 3, c4678k)).m22606g();
                                        } else {
                                            AbstractC10217o7.m19475a("send app common");
                                            sharedPreferencesM19491b.edit().putString("appVersion", strM20605b).putLong("sendCommonTime", System.currentTimeMillis()).apply();
                                            ((C13145b) AbstractC3294c.m10009b(application, 3, c4678k)).m22606g();
                                        }
                                    } else {
                                        sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
                                        strM20605b = AbstractC11358vd.m20605b(context);
                                        if (TextUtils.isEmpty(strM20605b)) {
                                            strM20605b = "None";
                                        }
                                        boolean z14 = sharedPreferencesM19491b.getBoolean("sendCommonSuccess", false);
                                        string = sharedPreferencesM19491b.getString("appVersion", "None");
                                        long j12 = sharedPreferencesM19491b.getLong("sendCommonTime", 0L);
                                        Long lValueOf2 = Long.valueOf(j12);
                                        StringBuilder sbM17555p2 = AbstractC8471a.m17555p("AppVersion = ", strM20605b, ", prefAppVersion = ", string, ", beforeSendCommonTime = ");
                                        sbM17555p2.append(lValueOf2);
                                        sbM17555p2.append(", success = ");
                                        sbM17555p2.append(z14);
                                        AbstractC10217o7.m19475a(sbM17555p2.toString());
                                        if (strM20605b.equals(string)) {
                                            AbstractC10217o7.m19475a("send app common");
                                            sharedPreferencesM19491b.edit().putString("appVersion", strM20605b).putLong("sendCommonTime", System.currentTimeMillis()).apply();
                                            ((C13145b) AbstractC3294c.m10009b(application, 3, c4678k)).m22606g();
                                        } else {
                                            AbstractC10217o7.m19475a("send app common");
                                            sharedPreferencesM19491b.edit().putString("appVersion", strM20605b).putLong("sendCommonTime", System.currentTimeMillis()).apply();
                                            ((C13145b) AbstractC3294c.m10009b(application, 3, c4678k)).m22606g();
                                        }
                                    }
                                }
                                i11 = 1;
                                this.f23746b = i11;
                                return i11;
                            }
                            zBooleanValue = z12;
                        } else {
                            zBooleanValue = false;
                        }
                    } catch (Exception unused2) {
                        z12 = false;
                    }
                }
                if (zBooleanValue) {
                    AbstractC10217o7.m19475a("feature is not supported");
                    sharedPreferencesM19491b3.edit().putInt("enable_device", 2).apply();
                } else {
                    AbstractC10217o7.m19475a("cf feature is supported");
                    sharedPreferencesM19491b3.edit().putInt("enable_device", 1).apply();
                }
            } else {
                zBooleanValue = i13 == 1;
            }
            if (!zBooleanValue) {
                AbstractC10217o7.m19475a("Device is not enabled for logging");
                this.f23746b = -1;
                return -1;
            }
            i12 = AbstractC12344cc.f46649a;
            if (-1 == i12) {
                AbstractC10217o7.m19475a("SenderType is None");
                this.f23746b = -1;
                return -1;
            }
            if (i12 == 2) {
                packageInfoM20606c = AbstractC11358vd.m20606c(context);
                if (packageInfoM20606c != null && (strArr = packageInfoM20606c.requestedPermissions) != null) {
                    int length = strArr.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= length) {
                            z11 = false;
                            break;
                        }
                        if (strArr[i14].startsWith("com.sec.spp.permission.TOKEN")) {
                            z11 = true;
                            break;
                        }
                        i14++;
                    }
                } else {
                    z11 = false;
                    break;
                }
                if (!z11) {
                    AbstractC10237q7.m19506i("SamsungAnalytics2 need to define 'com.sec.spp.permission.TOKEN_XXXX' permission in AndroidManifest");
                    this.f23746b = -1;
                    return -1;
                }
            }
            if (AbstractC10237q7.m19502e(context)) {
                if (710000000 <= AbstractC11358vd.m20604a(context)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((z9 || ((C8055d) c4678k.f22892b).m17122C()) && AbstractC12344cc.f46649a == 3) {
                    sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
                    strM20605b = AbstractC11358vd.m20605b(context);
                    if (TextUtils.isEmpty(strM20605b)) {
                        strM20605b = "None";
                    }
                    boolean z15 = sharedPreferencesM19491b.getBoolean("sendCommonSuccess", false);
                    string = sharedPreferencesM19491b.getString("appVersion", "None");
                    long j13 = sharedPreferencesM19491b.getLong("sendCommonTime", 0L);
                    Long lValueOf3 = Long.valueOf(j13);
                    StringBuilder sbM17555p3 = AbstractC8471a.m17555p("AppVersion = ", strM20605b, ", prefAppVersion = ", string, ", beforeSendCommonTime = ");
                    sbM17555p3.append(lValueOf3);
                    sbM17555p3.append(", success = ");
                    sbM17555p3.append(z15);
                    AbstractC10217o7.m19475a(sbM17555p3.toString());
                    if (strM20605b.equals(string) || ((z15 && AbstractC10237q7.m19499b(7, lValueOf3)) || (!z15 && System.currentTimeMillis() > (((long) 6) * 3600000) + j13))) {
                        AbstractC10217o7.m19475a("send app common");
                        sharedPreferencesM19491b.edit().putString("appVersion", strM20605b).putLong("sendCommonTime", System.currentTimeMillis()).apply();
                        ((C13145b) AbstractC3294c.m10009b(application, 3, c4678k)).m22606g();
                    }
                }
            }
            i11 = 1;
        } else {
            i11 = 1;
        }
        this.f23746b = i11;
        return i11;
    }

    /* JADX INFO: renamed from: F */
    public String m12485F(String keyToMatch, boolean z9) {
        AbstractC6405j.m14278f(keyToMatch, "keyToMatch");
        int i11 = this.f23746b;
        try {
            if (m12503o() == 6 && AbstractC6405j.m14274b(m12487H(z9), keyToMatch)) {
                this.f23748d = null;
                if (m12503o() == 5) {
                    return m12487H(z9);
                }
            }
            return null;
        } finally {
            this.f23746b = i11;
            this.f23748d = null;
        }
    }

    /* JADX INFO: renamed from: G */
    public byte m12486G() {
        String str = (String) this.f23750f;
        int i11 = this.f23746b;
        while (true) {
            int iM12488I = m12488I(i11);
            if (iM12488I == -1) {
                this.f23746b = iM12488I;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iM12488I);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f23746b = iM12488I;
                return AbstractC9913l.m19164f(cCharAt);
            }
            i11 = iM12488I + 1;
        }
    }

    /* JADX INFO: renamed from: H */
    public String m12487H(boolean z9) {
        String strM12507s;
        byte bM12486G = m12486G();
        if (z9) {
            if (bM12486G != 1 && bM12486G != 0) {
                return null;
            }
            strM12507s = m12508t();
        } else {
            if (bM12486G != 1) {
                return null;
            }
            strM12507s = m12507s();
        }
        this.f23748d = strM12507s;
        return strM12507s;
    }

    /* JADX INFO: renamed from: I */
    public int m12488I(int i11) {
        if (i11 < ((String) this.f23750f).length()) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: J */
    public void m12489J(int i11, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = (byte[]) this.f23748d;
        byte[] bArr4 = (byte[]) this.f23747c;
        int i12 = this.f23746b;
        if (i11 + i12 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        ((InterfaceC5232d) this.f23749e).mo11674q(bArr4, bArr3, 0, 0);
        for (int i13 = 0; i13 < i12; i13++) {
            bArr2[i13] = (byte) (bArr3[i13] ^ bArr[i11 + i13]);
        }
        System.arraycopy(bArr4, i12, bArr4, 0, bArr4.length - i12);
        System.arraycopy(bArr2, 0, bArr4, bArr4.length - i12, i12);
    }

    /* JADX INFO: renamed from: K */
    public void m12490K(long[] jArr) {
        C6495k0 c6495k0 = (C6495k0) this.f23749e;
        C7737k0 c7737k0 = c6495k0.f28441a;
        c7737k0.m16364c(true, c6495k0.f28443c, (long[]) ((C0998f) this.f23747c).f4149c);
        AbstractC1064d.m2626N(0, (byte[]) this.f23750f, (long[]) this.f23748d);
        c7737k0.m16365d((long[]) this.f23748d, jArr);
        for (int i11 = 0; i11 < jArr.length; i11++) {
            jArr[i11] = jArr[i11] ^ ((long[]) this.f23748d)[i11];
        }
    }

    /* JADX INFO: renamed from: L */
    public int m12491L() {
        char cCharAt;
        int i11 = this.f23746b;
        if (i11 == -1) {
            return i11;
        }
        String str = (String) this.f23750f;
        while (i11 < str.length() && ((cCharAt = str.charAt(i11)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i11++;
        }
        this.f23746b = i11;
        return i11;
    }

    /* JADX INFO: renamed from: M */
    public boolean m12492M() {
        int iM12491L = m12491L();
        String str = (String) this.f23750f;
        if (iM12491L >= str.length() || iM12491L == -1 || str.charAt(iM12491L) != ',') {
            return false;
        }
        this.f23746b++;
        return true;
    }

    /* JADX INFO: renamed from: N */
    public void m12493N(char c11) {
        int i11 = this.f23746b;
        if (i11 > 0 && c11 == '\"') {
            try {
                this.f23746b = i11 - 1;
                String strM12508t = m12508t();
                this.f23746b = i11;
                if (AbstractC6405j.m14274b(strM12508t, "null")) {
                    m12513y(this.f23746b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th2) {
                this.f23746b = i11;
                throw th2;
            }
        }
        m12480A(AbstractC9913l.m19164f(c11), true);
        throw null;
    }

    /* JADX INFO: renamed from: O */
    public void m12494O(byte[] bArr, int i11, int i12, long[] jArr) {
        C0998f c0998f = (C0998f) this.f23747c;
        int i13 = 0;
        while (i12 > i13) {
            if (this.f23746b == ((byte[]) this.f23750f).length) {
                m12490K(jArr);
                long[] jArr2 = (long[]) c0998f.f4149c;
                jArr2[1] = jArr2[1] & (-4611686018427387905L);
                this.f23746b = 0;
            }
            int iMin = Math.min(i12 - i13, ((byte[]) this.f23750f).length - this.f23746b);
            System.arraycopy(bArr, i11 + i13, (byte[]) this.f23750f, this.f23746b, iMin);
            i13 += iMin;
            this.f23746b += iMin;
            if (c0998f.f4148b) {
                long[] jArr3 = new long[3];
                long[] jArr4 = (long[]) c0998f.f4149c;
                jArr3[0] = jArr4[0] & SeslTokenColorPrimitives.basic_token_gray_white;
                jArr3[1] = (jArr4[0] >>> 32) & SeslTokenColorPrimitives.basic_token_gray_white;
                jArr3[2] = jArr4[1] & SeslTokenColorPrimitives.basic_token_gray_white;
                long j11 = iMin;
                for (int i14 = 0; i14 < 3; i14++) {
                    long j12 = j11 + jArr3[i14];
                    jArr3[i14] = j12;
                    j11 = j12 >>> 32;
                }
                long[] jArr5 = (long[]) c0998f.f4149c;
                jArr5[0] = ((jArr3[1] & SeslTokenColorPrimitives.basic_token_gray_white) << 32) | (jArr3[0] & SeslTokenColorPrimitives.basic_token_gray_white);
                jArr5[1] = (jArr3[2] & SeslTokenColorPrimitives.basic_token_gray_white) | (jArr5[1] & (-4294967296L));
            } else {
                long[] jArr6 = (long[]) c0998f.f4149c;
                long j13 = jArr6[0] + ((long) iMin);
                jArr6[0] = j13;
                if (j13 > 9223372034707292160L) {
                    c0998f.f4148b = true;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: a */
    public void mo1363a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1368m1 c1368m1 = (C1368m1) interfaceC5238g;
        this.f23749e = c1368m1;
        ((C7761z) this.f23748d).mo3107a(z9, c1368m1);
        this.f23750f = new byte[(((C1368m1) this.f23749e).f5571b.bitLength() + 7) / 8];
        this.f23747c.reset();
    }

    @Override // p201hw.InterfaceC5484e
    /* JADX INFO: renamed from: b */
    public InterfaceC9224s0 mo12495b(C12108c0 javaTypeParameter) {
        AbstractC6405j.m14278f(javaTypeParameter, "javaTypeParameter");
        C5874f0 c5874f0 = (C5874f0) ((C6450j) this.f23750f).invoke(javaTypeParameter);
        return c5874f0 != null ? c5874f0 : ((InterfaceC5484e) ((C0726b0) this.f23747c).f3520c).mo12495b(javaTypeParameter);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m12496c(int i11) {
        if (i11 < 0 || i11 >= 4) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 * 48;
        return AbstractC7329l.m15697n(i12 + 328, i12 + 376, (byte[]) this.f23750f);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: d */
    public void mo1366d(byte b9) {
        this.f23747c.mo11226d(b9);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: e */
    public void mo1367e(int i11, int i12, byte[] bArr) {
        this.f23747c.mo11227e(i11, i12, bArr);
    }

    @Override // p544x8.InterfaceC11651b
    public Object execute() {
        Boolean bool;
        C1219i c1219i = (C1219i) this.f23747c;
        C10725d c10725d = (C10725d) c1219i.f5122e;
        InterfaceC10941c interfaceC10941c = (InterfaceC10941c) c1219i.f5121d;
        C8916a c8916a = (C8916a) this.f23748d;
        Iterable iterable = (Iterable) this.f23749e;
        C8541b c8541b = (C8541b) this.f23750f;
        int i11 = this.f23746b;
        EnumC8918c enumC8918c = c8916a.f37110a;
        if (enumC8918c == EnumC8918c.TRANSIENT_ERROR) {
            C10945g c10945g = (C10945g) interfaceC10941c;
            c10945g.getClass();
            if (iterable.iterator().hasNext()) {
                String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C10945g.m20318j(iterable);
                SQLiteDatabase sQLiteDatabaseM20320a = c10945g.m20320a();
                sQLiteDatabaseM20320a.beginTransaction();
                try {
                    sQLiteDatabaseM20320a.compileStatement(str).execute();
                    sQLiteDatabaseM20320a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    sQLiteDatabaseM20320a.setTransactionSuccessful();
                    sQLiteDatabaseM20320a.endTransaction();
                } catch (Throwable th2) {
                    sQLiteDatabaseM20320a.endTransaction();
                    throw th2;
                }
            }
            c10725d.m20065g(c8541b, i11 + 1, false);
            return null;
        }
        C10945g c10945g2 = (C10945g) interfaceC10941c;
        c10945g2.getClass();
        if (iterable.iterator().hasNext()) {
            c10945g2.m20320a().compileStatement("DELETE FROM events WHERE _id in " + C10945g.m20318j(iterable)).execute();
        }
        if (enumC8918c == EnumC8918c.f37116OK) {
            long jMo12872a = ((InterfaceC12294a) c1219i.f5117H).mo12872a() + c8916a.f37111b;
            c10945g2.getClass();
            c10945g2.m20321e(new C1227a(jMo12872a, c8541b));
        }
        SQLiteDatabase sQLiteDatabaseM20320a2 = c10945g2.m20320a();
        sQLiteDatabaseM20320a2.beginTransaction();
        try {
            Long lM20317d = C10945g.m20317d(sQLiteDatabaseM20320a2, c8541b);
            if (lM20317d == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor cursorRawQuery = c10945g2.m20320a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM20317d.toString()});
                try {
                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    bool = boolValueOf;
                } catch (Throwable th3) {
                    cursorRawQuery.close();
                    throw th3;
                }
            }
            sQLiteDatabaseM20320a2.setTransactionSuccessful();
            sQLiteDatabaseM20320a2.endTransaction();
            if (!bool.booleanValue()) {
                return null;
            }
            c10725d.m20065g(c8541b, 1, true);
            return null;
        } catch (Throwable th4) {
            sQLiteDatabaseM20320a2.endTransaction();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m12497g(C9441h c9441h) {
        if (((HashSet) this.f23747c).contains(c9441h.f38853a)) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.f23748d).add(c9441h);
    }

    /* JADX INFO: renamed from: h */
    public int m12498h(CharSequence charSequence, int i11) {
        int i12 = i11 + 4;
        if (i12 < charSequence.length()) {
            ((StringBuilder) this.f23749e).append((char) (m12482C(charSequence, i11 + 3) + (m12482C(charSequence, i11) << 12) + (m12482C(charSequence, i11 + 1) << 8) + (m12482C(charSequence, i11 + 2) << 4)));
            return i12;
        }
        this.f23746b = i11;
        if (i12 < charSequence.length()) {
            return m12498h(charSequence, this.f23746b);
        }
        m12479z(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if ((r5.intValue() & 15) == 12) goto L9;
     */
    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo1371i(byte[] bArr) {
        int i11 = this.f23746b;
        try {
            this.f23750f = ((C7761z) this.f23748d).mo3111e(0, bArr.length, bArr);
            BigInteger bigInteger = new BigInteger(1, (byte[]) this.f23750f);
            if ((bigInteger.intValue() & 15) != 12) {
                bigInteger = ((C1368m1) this.f23749e).f5571b.subtract(bigInteger);
            }
            m12510v(i11);
            byte[] bArrM2605c = AbstractC1062b.m2605c(((byte[]) this.f23750f).length, bigInteger);
            boolean zM2657r = AbstractC1064d.m2657r((byte[]) this.f23750f, bArrM2605c);
            if (i11 == 15052 && !zM2657r) {
                byte[] bArr2 = (byte[]) this.f23750f;
                bArr2[bArr2.length - 2] = 64;
                zM2657r = AbstractC1064d.m2657r(bArr2, bArrM2605c);
            }
            byte[] bArr3 = (byte[]) this.f23750f;
            for (int i12 = 0; i12 != bArr3.length; i12++) {
                bArr3[i12] = 0;
            }
            for (int i13 = 0; i13 != bArrM2605c.length; i13++) {
                bArrM2605c[i13] = 0;
            }
            return zM2657r;
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public C9434a m12499j() {
        if (((InterfaceC9435b) this.f23749e) != null) {
            return new C9434a(new HashSet((HashSet) this.f23747c), new HashSet((HashSet) this.f23748d), this.f23746b, (InterfaceC9435b) this.f23749e, (HashSet) this.f23750f);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    @Override // h00.InterfaceC5249l0
    /* JADX INFO: renamed from: k */
    public byte[] mo1373k() {
        m12510v(this.f23746b);
        C7761z c7761z = (C7761z) this.f23748d;
        byte[] bArr = (byte[]) this.f23750f;
        BigInteger bigInteger = new BigInteger(1, c7761z.mo3111e(0, bArr.length, bArr));
        byte[] bArr2 = (byte[]) this.f23750f;
        for (int i11 = 0; i11 != bArr2.length; i11++) {
            bArr2[i11] = 0;
        }
        return AbstractC1062b.m2605c(AbstractC1062b.m2609g(((C1368m1) this.f23749e).f5571b), bigInteger.min(((C1368m1) this.f23749e).f5571b.subtract(bigInteger)));
    }

    /* JADX INFO: renamed from: l */
    public boolean m12500l() {
        int i11 = this.f23746b;
        if (i11 == -1) {
            return false;
        }
        String str = (String) this.f23750f;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f23746b = i11;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i11++;
        }
        this.f23746b = i11;
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m12501m(int i11, String str) {
        String str2 = (String) this.f23750f;
        if (str2.length() - i11 < str.length()) {
            m12479z(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i12 = 0; i12 < length; i12++) {
            if (str.charAt(i12) != (str2.charAt(i11 + i12) | ' ')) {
                m12479z(this, "Expected valid boolean literal prefix, but had '" + m12508t() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f23746b = str.length() + i11;
    }

    /* JADX INFO: renamed from: n */
    public String m12502n() {
        StringBuilder sb2 = (StringBuilder) this.f23749e;
        String str = (String) this.f23750f;
        m12505q('\"');
        int i11 = this.f23746b;
        int iM21679z = AbstractC12165o.m21679z(str, '\"', i11, 4);
        if (iM21679z == -1) {
            m12508t();
            m12480A((byte) 1, false);
            throw null;
        }
        int i12 = i11;
        while (i12 < iM21679z) {
            if (str.charAt(i12) == '\\') {
                int iM12488I = this.f23746b;
                char cCharAt = str.charAt(i12);
                boolean z9 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb2.append((CharSequence) str, iM12488I, i12);
                        int iM12488I2 = m12488I(i12 + 1);
                        if (iM12488I2 == -1) {
                            m12479z(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iM12498h = iM12488I2 + 1;
                        char cCharAt2 = str.charAt(iM12488I2);
                        if (cCharAt2 == 'u') {
                            iM12498h = m12498h(str, iM12498h);
                        } else {
                            char c11 = cCharAt2 < 'u' ? C9905d.f40576a[cCharAt2] : (char) 0;
                            if (c11 == 0) {
                                m12479z(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb2.append(c11);
                        }
                        iM12488I = m12488I(iM12498h);
                        if (iM12488I == -1) {
                            m12479z(this, "Unexpected EOF", iM12488I, null, 4);
                            throw null;
                        }
                    } else {
                        i12++;
                        if (i12 >= str.length()) {
                            sb2.append((CharSequence) str, iM12488I, i12);
                            iM12488I = m12488I(i12);
                            if (iM12488I == -1) {
                                m12479z(this, "Unexpected EOF", iM12488I, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i12);
                    }
                    i12 = iM12488I;
                    z9 = true;
                    cCharAt = str.charAt(i12);
                }
                String string = !z9 ? str.subSequence(iM12488I, i12).toString() : m12511w(iM12488I, i12);
                this.f23746b = i12 + 1;
                return string;
            }
            i12++;
        }
        this.f23746b = iM21679z + 1;
        String strSubstring = str.substring(i11, iM21679z);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: o */
    public byte m12503o() {
        String str = (String) this.f23750f;
        int i11 = this.f23746b;
        while (i11 != -1 && i11 < str.length()) {
            int i12 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f23746b = i12;
                return AbstractC9913l.m19164f(cCharAt);
            }
            i11 = i12;
        }
        this.f23746b = str.length();
        return (byte) 10;
    }

    /* JADX INFO: renamed from: p */
    public byte m12504p(byte b9) {
        byte bM12503o = m12503o();
        if (bM12503o == b9) {
            return bM12503o;
        }
        m12480A(b9, true);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public void m12505q(char c11) {
        int i11 = this.f23746b;
        if (i11 == -1) {
            m12493N(c11);
            throw null;
        }
        String str = (String) this.f23750f;
        while (i11 < str.length()) {
            int i12 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f23746b = i12;
                if (cCharAt == c11) {
                    return;
                }
                m12493N(c11);
                throw null;
            }
            i11 = i12;
        }
        this.f23746b = -1;
        m12493N(c11);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: r */
    public long m12506r() {
        boolean z9;
        boolean z11;
        long j11;
        double dPow;
        int iM12488I = m12488I(m12491L());
        String str = (String) this.f23750f;
        ?? r11 = 0;
        if (iM12488I >= str.length() || iM12488I == -1) {
            m12479z(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iM12488I) == '\"') {
            iM12488I++;
            if (iM12488I == str.length()) {
                m12479z(this, "EOF", 0, null, 6);
                throw null;
            }
            z9 = true;
        } else {
            z9 = false;
        }
        int i11 = iM12488I;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        long j12 = 0;
        long j13 = 0;
        while (true) {
            if (i11 == str.length()) {
                z11 = z9;
                break;
            }
            char cCharAt = str.charAt(i11);
            if ((cCharAt != 'e' && cCharAt != 'E') || z13) {
                if (cCharAt == '-' && z13) {
                    if (i11 == iM12488I) {
                        m12479z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i11++;
                    z12 = false;
                } else if (cCharAt != '+' || !z13) {
                    z11 = z9;
                    if (cCharAt != '-') {
                        if (AbstractC9913l.m19164f(cCharAt) != 0) {
                            break;
                        }
                        i11++;
                        int i12 = cCharAt - '0';
                        if (i12 < 0 || i12 >= 10) {
                            m12479z(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        if (z13) {
                            j12 = (j12 * ((long) 10)) + ((long) i12);
                        } else {
                            j13 = (j13 * ((long) 10)) - ((long) i12);
                            if (j13 > 0) {
                                m12479z(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        z9 = z11;
                    } else {
                        if (i11 != iM12488I) {
                            m12479z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i11++;
                        z9 = z11;
                        r11 = 0;
                        z14 = true;
                    }
                } else {
                    if (i11 == iM12488I) {
                        m12479z(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i11++;
                    r11 = 0;
                    z12 = true;
                }
                r11 = 0;
            } else {
                if (i11 == iM12488I) {
                    m12479z(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, r11, 6);
                    throw r11;
                }
                i11++;
                z12 = true;
                z13 = true;
            }
        }
        boolean z15 = i11 != iM12488I;
        if (iM12488I == i11 || (z14 && iM12488I == i11 - 1)) {
            m12479z(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z11) {
            if (!z15) {
                m12479z(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i11) != '\"') {
                m12479z(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i11++;
        }
        this.f23746b = i11;
        long j14 = j13;
        if (z13) {
            double d11 = j14;
            if (!z12) {
                dPow = Math.pow(10.0d, -j12);
            } else {
                if (!z12) {
                    throw new C0436e0(7);
                }
                dPow = Math.pow(10.0d, j12);
            }
            double d12 = d11 * dPow;
            if (d12 > 9.223372036854776E18d || d12 < -9.223372036854776E18d) {
                m12479z(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d12) != d12) {
                m12479z(this, "Can't convert " + d12 + " to Long", 0, null, 6);
                throw null;
            }
            j11 = (long) d12;
        } else {
            j11 = j14;
        }
        if (z14) {
            return j11;
        }
        if (j11 != Long.MIN_VALUE) {
            return -j11;
        }
        m12479z(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public String m12507s() {
        String str = (String) this.f23748d;
        if (str == null) {
            return m12502n();
        }
        AbstractC6405j.m14275c(str);
        this.f23748d = null;
        return str;
    }

    /* JADX INFO: renamed from: t */
    public String m12508t() {
        String str = (String) this.f23750f;
        String str2 = (String) this.f23748d;
        if (str2 != null) {
            AbstractC6405j.m14275c(str2);
            this.f23748d = null;
            return str2;
        }
        int iM12491L = m12491L();
        if (iM12491L >= str.length() || iM12491L == -1) {
            m12479z(this, "EOF", iM12491L, null, 4);
            throw null;
        }
        byte bM19164f = AbstractC9913l.m19164f(str.charAt(iM12491L));
        if (bM19164f == 1) {
            return m12507s();
        }
        if (bM19164f != 0) {
            m12479z(this, "Expected beginning of the string, but got " + str.charAt(iM12491L), 0, null, 6);
            throw null;
        }
        boolean z9 = false;
        while (AbstractC9913l.m19164f(str.charAt(iM12491L)) == 0) {
            iM12491L++;
            if (iM12491L >= str.length()) {
                ((StringBuilder) this.f23749e).append((CharSequence) str, this.f23746b, iM12491L);
                int iM12488I = m12488I(iM12491L);
                if (iM12488I == -1) {
                    this.f23746b = iM12491L;
                    return m12511w(0, 0);
                }
                iM12491L = iM12488I;
                z9 = true;
            }
        }
        String string = !z9 ? str.subSequence(this.f23746b, iM12491L).toString() : m12511w(this.f23746b, iM12491L);
        this.f23746b = iM12491L;
        return string;
    }

    public String toString() {
        switch (this.f23745a) {
            case 6:
                StringBuilder sb2 = new StringBuilder("JsonReader(source='");
                sb2.append(this.f23750f);
                sb2.append("', currentPosition=");
                return AbstractC0073a.m166r(sb2, this.f23746b, ')');
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public String m12509u() {
        String strM12508t = m12508t();
        if (!AbstractC6405j.m14274b(strM12508t, "null") || ((String) this.f23750f).charAt(this.f23746b - 1) == '\"') {
            return strM12508t;
        }
        m12479z(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    /* JADX INFO: renamed from: v */
    public void m12510v(int i11) {
        int length;
        ?? r1 = this.f23747c;
        int iMo11228i = r1.mo11228i();
        if (i11 == 188) {
            byte[] bArr = (byte[]) this.f23750f;
            length = (bArr.length - iMo11228i) - 1;
            r1.mo11225c(length, bArr);
            byte[] bArr2 = (byte[]) this.f23750f;
            bArr2[bArr2.length - 1] = -68;
        } else {
            byte[] bArr3 = (byte[]) this.f23750f;
            int length2 = (bArr3.length - iMo11228i) - 2;
            r1.mo11225c(length2, bArr3);
            byte[] bArr4 = (byte[]) this.f23750f;
            bArr4[bArr4.length - 2] = (byte) (i11 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i11;
            length = length2;
        }
        ((byte[]) this.f23750f)[0] = 107;
        for (int i12 = length - 2; i12 != 0; i12--) {
            ((byte[]) this.f23750f)[i12] = -69;
        }
        ((byte[]) this.f23750f)[length - 1] = -70;
    }

    /* JADX INFO: renamed from: w */
    public String m12511w(int i11, int i12) {
        StringBuilder sb2 = (StringBuilder) this.f23749e;
        sb2.append((CharSequence) this.f23750f, i11, i12);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        sb2.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: x */
    public void m12512x(long[] jArr) {
        int i11 = this.f23746b;
        while (true) {
            byte[] bArr = (byte[]) this.f23750f;
            if (i11 >= bArr.length) {
                long[] jArr2 = (long[]) ((C0998f) this.f23747c).f4149c;
                jArr2[1] = jArr2[1] | Long.MIN_VALUE;
                m12490K(jArr);
                return;
            }
            bArr[i11] = 0;
            i11++;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m12513y(int i11, String message, String hint) {
        AbstractC6405j.m14278f(message, "message");
        AbstractC6405j.m14278f(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbM8500q = AbstractC2834b.m8500q(message, " at path: ");
        sbM8500q.append(((C0222h) this.f23747c).m542o());
        sbM8500q.append(strConcat);
        throw AbstractC9913l.m19161c(i11, (String) this.f23750f, sbM8500q.toString());
    }

    public C5031p(C1219i c1219i, C8916a c8916a, Iterable iterable, C8541b c8541b, int i11) {
        this.f23745a = 9;
        this.f23747c = c1219i;
        this.f23748d = c8916a;
        this.f23749e = iterable;
        this.f23750f = c8541b;
        this.f23746b = i11;
    }

    public C5031p(C6495k0 c6495k0, int i11) {
        this.f23745a = 2;
        this.f23749e = c6495k0;
        C0998f c0998f = new C0998f(8);
        long[] jArr = {0, 0};
        c0998f.f4149c = jArr;
        c0998f.f4148b = false;
        jArr[1] = 4611686018427387904L;
        this.f23747c = c0998f;
        this.f23750f = new byte[i11];
        this.f23748d = new long[i11 / 8];
    }

    public C5031p(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, String str) {
        this.f23745a = 8;
        this.f23746b = i11;
        this.f23750f = bArr2;
        this.f23747c = bArr4;
        this.f23748d = bArr6;
        this.f23749e = bArr7;
    }

    public C5031p(HttpURLConnection httpURLConnection) throws IOException {
        this.f23745a = 4;
        ArrayList arrayList = new ArrayList();
        this.f23749e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f23750f = arrayList2;
        this.f23747c = httpURLConnection;
        int responseCode = httpURLConnection.getResponseCode();
        this.f23746b = responseCode == -1 ? 0 : responseCode;
        this.f23748d = httpURLConnection.getResponseMessage();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        arrayList.add(key);
                        arrayList2.add(str);
                    }
                }
            }
        }
    }

    public C5031p(C0726b0 c11, InterfaceC9211m interfaceC9211m, InterfaceC6971e typeParameterOwner, int i11) {
        this.f23745a = 1;
        AbstractC6405j.m14278f(c11, "c");
        AbstractC6405j.m14278f(typeParameterOwner, "typeParameterOwner");
        this.f23747c = c11;
        this.f23748d = interfaceC9211m;
        this.f23746b = i11;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i12));
            i12++;
        }
        this.f23749e = linkedHashMap;
        this.f23750f = ((C6452l) ((C5480a) ((C0726b0) this.f23747c).f3519b).f25230a).m14339c(new C4075x(6, this));
    }

    public C5031p(C0726b0 c0726b0) {
        this.f23745a = 3;
        this.f23747c = c0726b0;
        this.f23748d = null;
        this.f23750f = null;
        this.f23746b = 0;
        this.f23749e = null;
    }

    public C5031p(Application application, C4678k c4678k) {
        this.f23745a = 7;
        this.f23746b = 0;
        Trace.beginSection("Tracker Constructor");
        this.f23747c = application;
        this.f23748d = c4678k;
        Context applicationContext = application.getApplicationContext();
        this.f23749e = applicationContext;
        this.f23750f = new C4275b(applicationContext);
        c4678k.getClass();
        c4678k.f22892b = new C8055d(this);
        Trace.beginAsyncSection("Tracker Constructor SingleThreadExecutor", -757204973);
        C3977g c3977gM11415i = C3977g.m11415i();
        C7238b c7238b = new C7238b(this, c4678k, application);
        c3977gM11415i.getClass();
        C3977g.m11414h(c7238b);
        Trace.endAsyncSection("Tracker Constructor SingleThreadExecutor", -757204973);
        AbstractC10217o7.m19480f("Tracker start:6.05.079");
        Trace.endSection();
    }

    public C5031p(String source) {
        this.f23745a = 6;
        AbstractC6405j.m14278f(source, "source");
        C0222h c0222h = new C0222h((char) 0, 15);
        c0222h.f677c = new Object[8];
        int[] iArr = new int[8];
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = -1;
        }
        c0222h.f678d = iArr;
        c0222h.f676b = -1;
        this.f23747c = c0222h;
        this.f23749e = new StringBuilder();
        this.f23750f = source;
    }

    public C5031p(Class cls, Class[] clsArr) {
        this.f23745a = 5;
        HashSet hashSet = new HashSet();
        this.f23747c = hashSet;
        this.f23748d = new HashSet();
        this.f23746b = 0;
        this.f23750f = new HashSet();
        hashSet.add(cls);
        for (Class cls2 : clsArr) {
            AbstractC11938x8.m21325a(cls2, "Null interface");
        }
        Collections.addAll((HashSet) this.f23747c, clsArr);
    }
}
