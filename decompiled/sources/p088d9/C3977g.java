package p088d9;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.protobuf.InterfaceC2000u6;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.smartcapture.R;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import g50.C5072b;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import md.C7249d;
import md.C7253h;
import mo.InterfaceC7289a;
import p004a3.AbstractC0073a;
import p005a4.ThreadFactoryC0102n;
import p012ab.RunnableC0209u;
import p193hd.C5414c;
import p214i8.C5662a;
import p263kd.C6359a;
import p271kx.C6455o;
import p303m5.InterfaceC7186q;
import p324nn.AbstractC7563a;
import p324nn.AbstractC7566d;
import p324nn.C7568f;
import p348on.C7886d;
import p457t9.AbstractC9779t;
import p457t9.C9774o;
import p457t9.C9778s;
import p511vw.InterfaceC10841r;
import p525wd.C11442b;
import p525wd.C11444d;
import p545x9.AbstractC11663a9;
import p556xn.AbstractC12036b;
import p576y7.InterfaceC12277b;
import p578y9.AbstractC12310ae;
import p578y9.AbstractC12400fe;
import p578y9.C12298a2;
import p578y9.C12412g8;
import p578y9.C12635sg;
import p578y9.InterfaceC12455ig;
import p610zc.C13107k;
import p610zc.C13113q;
import p611zd.AbstractC13124b;
import p621zt.InterfaceC13184b;
import sb.C9431b;
import sc.C9450q;
import sc.InterfaceC9435b;
import sn.AbstractC9460a;
import sn.AbstractC9469j;
import sn.C9465f;
import td.C9787b;
import td.C9789d;
import tn.C9811b;

/* JADX INFO: renamed from: d9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3977g implements InterfaceC3467k0, InterfaceC13184b, InterfaceC9435b, InterfaceC2000u6, InterfaceC7186q, InterfaceC10841r, InterfaceC12455ig, InterfaceC12277b {

    /* JADX INFO: renamed from: b */
    public static C3977g f20697b;

    /* JADX INFO: renamed from: c */
    public static C3977g f20698c;

    /* JADX INFO: renamed from: d */
    public static ExecutorService f20699d;

    /* JADX INFO: renamed from: e */
    public static C3977g f20700e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20701a;

    public /* synthetic */ C3977g(int i11) {
        this.f20701a = i11;
    }

    /* JADX INFO: renamed from: h */
    public static void m11414h(InterfaceC7289a interfaceC7289a) {
        f20699d.submit(new RunnableC0209u(29, interfaceC7289a));
    }

    /* JADX INFO: renamed from: i */
    public static C3977g m11415i() {
        if (f20700e == null) {
            C3977g c3977g = new C3977g(12);
            f20699d = Executors.newSingleThreadExecutor(new ThreadFactoryC0102n(1));
            f20700e = c3977g;
        }
        return f20700e;
    }

    /* JADX INFO: renamed from: j */
    public static void m11416j(C9811b c9811b, TreeMap treeMap, InputStream inputStream) throws C7886d {
        C7886d c7886d;
        C7568f c7568f;
        String string = null;
        if (inputStream != null) {
            try {
                c7568f = new C7568f((String) ((List) treeMap.get("Content-Encoding")).get(0));
            } catch (Throwable th2) {
                c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
            }
            String str = (String) c7568f.f31666d;
            if (!TextUtils.isEmpty(str) && "gzip".equals(str.toLowerCase(Locale.getDefault()).trim())) {
                try {
                    string = new C6455o((InputStream) new GZIPInputStream(inputStream)).toString();
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    AbstractC7563a.m16099a(th3);
                }
            } else if (TextUtils.isEmpty(str) || !"br".equals(str.toLowerCase(Locale.getDefault()).trim())) {
                string = new C6455o(inputStream).toString();
            } else {
                try {
                    string = new C6455o((InputStream) new C5072b(inputStream)).toString();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                    AbstractC7563a.m16099a(th4);
                }
            }
        }
        if (AbstractC12036b.m21477d(string)) {
            C13113q c13113q = new C13113q();
            c13113q.m22593y(Contract.HEADERS, treeMap.toString());
            string = c13113q.toString();
        }
        String str2 = c9811b.f40258d;
        StringBuilder sb2 = new StringBuilder("[SCSPSDK][");
        Object obj = AbstractC7566d.f31664b.f21324b;
        String strM167s = AbstractC0073a.m167s(sb2, str2, "]");
        Integer numValueOf = Integer.valueOf(c9811b.hashCode());
        String str3 = c9811b.f40255a;
        AbstractC12036b.m21477d(str3);
        Log.e(strM167s, String.format("[%s][%s][%s] %s", numValueOf, str3, AbstractC9469j.f38908a.f38924k2.get(), string));
        if (c9811b.f40259e) {
            return;
        }
        try {
            c7886d = (C7886d) new C13107k().m22571d(string, C7886d.class);
        } catch (Throwable unused) {
            c7886d = new C7886d(80000000, string);
        }
        c7886d.getClass();
        int i11 = c7886d.f32799a;
        if (i11 == 40100002 || i11 == 101000) {
            String str4 = "";
            int size = c9811b.f40261g.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (AbstractC12036b.m21475b("Authorization", (String) c9811b.f40261g.get(i12))) {
                    str4 = (String) c9811b.f40262h.get(i12);
                    break;
                }
            }
            AbstractC9460a abstractC9460aM20950a = AbstractC11663a9.m20950a(c9811b.f40257c);
            abstractC9460aM20950a.mo18605a();
            synchronized (AbstractC9460a.f38886c) {
                try {
                    if (abstractC9460aM20950a.f38888b) {
                        ((C9465f) abstractC9460aM20950a.f38887a.f22786d).m18616d(str4);
                    } else {
                        abstractC9460aM20950a.mo18606b();
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
        throw c7886d;
    }

    /* JADX INFO: renamed from: k */
    public static ByteArrayOutputStream m11417k(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C9431b c9431b = new C9431b(new C5414c(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8)));
        c9431b.m18592a(obj, false);
        c9431b.flush();
        return byteArrayOutputStream;
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractBinderC3981k m11418l(PackageInfo packageInfo, AbstractBinderC3981k... abstractBinderC3981kArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC3982l binderC3982l = new BinderC3982l(packageInfo.signatures[0].toByteArray());
            for (int i11 = 0; i11 < abstractBinderC3981kArr.length; i11++) {
                if (abstractBinderC3981kArr[i11].equals(binderC3982l)) {
                    return abstractBinderC3981kArr[i11];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    /* JADX INFO: renamed from: n */
    public static final boolean m11419n(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z9;
        AbstractBinderC3981k abstractBinderC3981kM11418l;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z9 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z9) {
                    abstractBinderC3981kM11418l = m11418l(packageInfo2, AbstractC3983m.f20712a);
                } else {
                    abstractBinderC3981kM11418l = m11418l(packageInfo2, AbstractC3983m.f20712a[0]);
                }
                if (abstractBinderC3981kM11418l != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z9 = true;
        if (packageInfo != null) {
            if (z9) {
                abstractBinderC3981kM11418l = m11418l(packageInfo2, AbstractC3983m.f20712a);
            } else {
                abstractBinderC3981kM11418l = m11418l(packageInfo2, AbstractC3983m.f20712a[0]);
            }
            if (abstractBinderC3981kM11418l != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: a */
    public boolean mo11420a(float f11) {
        throw new IllegalStateException("not implemented");
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: b */
    public C5662a mo11421b() {
        throw new IllegalStateException("not implemented");
    }

    @Override // p303m5.InterfaceC7186q
    /* JADX INFO: renamed from: c */
    public CharSequence mo11422c(Preference preference) {
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        ListPreference listPreference = (ListPreference) preference;
        int iM1631G = listPreference.m1631G(listPreference.f2535Y2);
        if (TextUtils.isEmpty((iM1631G < 0 || (charSequenceArr2 = listPreference.f2533W2) == null) ? null : charSequenceArr2[iM1631G])) {
            return listPreference.f2565a.getString(R.string.not_set);
        }
        int iM1631G2 = listPreference.m1631G(listPreference.f2535Y2);
        if (iM1631G2 < 0 || (charSequenceArr = listPreference.f2533W2) == null) {
            return null;
        }
        return charSequenceArr[iM1631G2];
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: d */
    public boolean mo11423d(float f11) {
        return false;
    }

    @Override // p621zt.InterfaceC13184b
    /* JADX INFO: renamed from: e */
    public void mo574e(Throwable th2) {
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: f */
    public float mo11424f() {
        return 1.0f;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: g */
    public float mo11425g() {
        return 0.0f;
    }

    @Override // p576y7.InterfaceC12277b
    public boolean isEmpty() {
        return true;
    }

    @Override // p578y9.InterfaceC12455ig
    /* JADX INFO: renamed from: m */
    public Object mo11426m(Object obj) {
        switch (this.f20701a) {
            case 20:
                return new C11444d((C12635sg) obj);
            default:
                C12412g8 c12412g8 = (C12412g8) obj;
                C12298a2 c12298a2 = c12412g8.f46702b;
                String str = c12412g8.f46707s;
                List listM22604e = AbstractC13124b.m22604e(c12298a2);
                String str2 = c12412g8.f46705e;
                if (AbstractC12400fe.m21917b(str2)) {
                    str2 = "";
                }
                String str3 = str2;
                Rect rectM22601b = AbstractC13124b.m22601b(listM22604e);
                if (AbstractC12400fe.m21917b(str)) {
                    str = "und";
                }
                String str4 = str;
                AbstractList abstractListM21842a = AbstractC12310ae.m21842a(Arrays.asList(c12412g8.f46701a), new C6359a(22));
                float f11 = c12412g8.f46706f;
                float f12 = c12412g8.f46702b.f46604e;
                return new C11442b(str3, rectM22601b, listM22604e, str4, abstractListM21842a, f11);
        }
    }

    public String toString() {
        switch (this.f20701a) {
            case 3:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        switch (this.f20701a) {
            case 9:
                synchronized (AbstractC9779t.class) {
                    byte b9 = (byte) (((byte) 1) | 2);
                    if (b9 != 3) {
                        StringBuilder sb2 = new StringBuilder();
                        if ((b9 & 1) == 0) {
                            sb2.append(" enableFirelog");
                        }
                        if ((b9 & 2) == 0) {
                            sb2.append(" firelogEventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                    }
                    C9774o c9774o = new C9774o();
                    synchronized (AbstractC9779t.class) {
                        try {
                            if (AbstractC9779t.f40174a == null) {
                                AbstractC9779t.f40174a = new C9778s(0);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return new C6359a(0);
                }
                return new C6359a(0);
            default:
                return new C9787b((C9789d) c9450q.mo18602a(C9789d.class), (C7249d) c9450q.mo18602a(C7249d.class), (C7253h) c9450q.mo18602a(C7253h.class));
        }
    }

    public /* synthetic */ C3977g(boolean z9) {
        this.f20701a = 6;
    }
}
