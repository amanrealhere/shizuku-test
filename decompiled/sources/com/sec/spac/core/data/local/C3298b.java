package com.sec.spac.core.data.local;

import android.content.Context;
import cg.C1700b;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.ServiceConfiguration;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.C6866o;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import np.C7578b1;
import np.C7602j1;
import np.C7626u0;
import np.C7628v0;
import np.C7636z0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p099dq.AbstractC4012c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p292lp.C6803g0;
import p460tp.AbstractC9816a;
import p474u9.AbstractC10177l0;
import p507vq.AbstractC10772a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import p578y9.AbstractC12665ua;
import p578y9.AbstractC12737ya;
import p610zc.C13107k;
import p610zc.C13108l;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3298b {

    /* JADX INFO: renamed from: a */
    public final Context f18810a;

    /* JADX INFO: renamed from: b */
    public final C13107k f18811b;

    /* JADX INFO: renamed from: c */
    public final C6866o f18812c;

    /* JADX INFO: renamed from: d */
    public final C6866o f18813d;

    /* JADX INFO: renamed from: e */
    public final C6866o f18814e;

    /* JADX INFO: renamed from: f */
    public final C6866o f18815f;

    /* JADX INFO: renamed from: g */
    public final C6866o f18816g;

    /* JADX INFO: renamed from: h */
    public final C6866o f18817h;

    /* JADX INFO: renamed from: i */
    public final C6866o f18818i;

    public C3298b(Context context) {
        C13108l c13108l = new C13108l();
        c13108l.m22583c(Instant.class, TufLocalDataSource$Companion.InstantTypeAdapter.INSTANCE);
        c13108l.m22583c(RekorConfig.class, TufLocalDataSource$Companion.RekorConfigTypeAdapter.INSTANCE);
        c13108l.m22583c(DsseConfig.class, TufLocalDataSource$Companion.DsseConfigTypeAdapter.INSTANCE);
        C13107k c13107k = new C13107k(c13108l);
        AbstractC6405j.m14278f(context, "context");
        this.f18810a = context;
        this.f18811b = c13107k;
        final int i11 = 0;
        this.f18812c = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i12 = 1;
        this.f18813d = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i13 = 2;
        this.f18814e = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i14 = 3;
        this.f18815f = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i15 = 4;
        this.f18816g = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i16 = 5;
        this.f18817h = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
        final int i17 = 6;
        this.f18818i = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.sec.spac.core.data.local.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C3298b f18805b;

            {
                this.f18805b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        File file = new File(this.f18805b.f18810a.getNoBackupFilesDir(), "com.sec.spac.sdk/tuf");
                        file.mkdirs();
                        return file;
                    case 1:
                        File file2 = new File(this.f18805b.m10070y(), "metadata");
                        file2.mkdirs();
                        return file2;
                    case 2:
                        File file3 = new File(this.f18805b.m10070y(), "targets");
                        file3.mkdirs();
                        return file3;
                    case 3:
                        return new File(this.f18805b.m10070y(), "configuration.json");
                    case 4:
                        File file4 = new File(this.f18805b.m10070y(), "staging");
                        file4.mkdirs();
                        return file4;
                    case 5:
                        File file5 = new File((File) this.f18805b.f18816g.getValue(), "metadata");
                        file5.mkdirs();
                        return file5;
                    default:
                        File file6 = new File((File) this.f18805b.f18816g.getValue(), "targets");
                        file6.mkdirs();
                        return file6;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX INFO: renamed from: C */
    public static TufSignedMetadata m10042C() {
        Object objM20541a;
        String strM21665T;
        String strM21667V;
        C12163m c12163m = AbstractC9816a.f40270a;
        String str = AbstractC12737ya.f47171a;
        String str2 = "spac_ppd";
        if (str != null && !AbstractC12165o.m21648C(str)) {
            String string = AbstractC12165o.m21669X(str).toString();
            try {
                objM20541a = new URI(AbstractC12165o.m21672s(string, "://", false) ? string : "//".concat(string)).getHost();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            String str3 = (String) objM20541a;
            if (str3 == null) {
                String strM21667V2 = AbstractC12165o.m21667V(AbstractC12165o.m21667V(AbstractC12165o.m21667V(AbstractC12165o.m21664S(string, "://", string), '/'), '?'), '#');
                strM21665T = AbstractC12165o.m21665T('@', strM21667V2, strM21667V2);
                if (AbstractC12172v.m21694o(strM21665T, "[", false)) {
                    strM21667V = AbstractC12165o.m21667V(AbstractC12165o.m21663R('[', strM21665T, strM21665T), ']');
                } else {
                    strM21667V = AbstractC12165o.m21667V(strM21665T, ':');
                }
                str3 = strM21667V;
            } else {
                if (AbstractC12165o.m21648C(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    String strM21667V3 = AbstractC12165o.m21667V(AbstractC12165o.m21667V(AbstractC12165o.m21667V(AbstractC12165o.m21664S(string, "://", string), '/'), '?'), '#');
                    strM21665T = AbstractC12165o.m21665T('@', strM21667V3, strM21667V3);
                    if (AbstractC12172v.m21694o(strM21665T, "[", false)) {
                        strM21667V = AbstractC12165o.m21667V(AbstractC12165o.m21663R('[', strM21665T, strM21665T), ']');
                    } else {
                        strM21667V = AbstractC12165o.m21667V(strM21665T, ':');
                    }
                    str3 = strM21667V;
                }
            }
            String lowerCase = str3.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (AbstractC9816a.f40272c.m21640a(lowerCase)) {
                str2 = "ppd";
            } else if (AbstractC9816a.f40274e.m21640a(lowerCase)) {
                str2 = "pentest_prd";
            } else if (AbstractC9816a.f40271b.m21640a(lowerCase)) {
                str2 = "stg";
            } else if (AbstractC9816a.f40270a.m21640a(lowerCase)) {
                str2 = "dev";
            } else if (!AbstractC9816a.f40273d.m21640a(lowerCase) && AbstractC9816a.f40275f.m21642d(lowerCase)) {
                str2 = "prd";
            }
        }
        AbstractC4012c.m11453e("TufTrustedRootReader", "Using TUF trusted root for environment: ".concat(str2));
        byte[] bArrM20109a = AbstractC10772a.m20109a(str2);
        TufMetadataRole tufMetadataRole = TufMetadataRole.ROOT;
        TufSignedMetadata tufSignedMetadataM22177a = AbstractC12665ua.m22177a(tufMetadataRole, "pending.root.json", bArrM20109a);
        return TufSignedMetadata.m10364a(tufSignedMetadataM22177a, tufMetadataRole.m10359a(Integer.valueOf(tufSignedMetadataM22177a.getVersion())), null, 4093);
    }

    /* JADX INFO: renamed from: a */
    public static final Policies m10043a(C3298b c3298b, Policies policies) {
        c3298b.getClass();
        List<ServiceConfiguration> configurations = policies.getConfigurations();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(configurations, 10));
        for (ServiceConfiguration serviceConfigurationM10290a : configurations) {
            List endpointAddresses = serviceConfigurationM10290a.getEndpointAddresses();
            if (endpointAddresses == null || endpointAddresses.isEmpty()) {
                serviceConfigurationM10290a = ServiceConfiguration.m10290a(serviceConfigurationM10290a, null, null, AbstractC7333p.m15779i(serviceConfigurationM10290a.getEndpointAddress()), 63);
            }
            arrayList.add(serviceConfigurationM10290a);
        }
        return Policies.m10239a(policies, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m10044c(C3298b c3298b, String str) {
        Object objM20541a;
        Integer num;
        File[] fileArrListFiles = c3298b.m10062n().listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (File file : fileArrListFiles) {
            String name = file.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            if (AbstractC12172v.m21686g(name, str, true)) {
                arrayList.add(file);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            File file2 = (File) obj;
            try {
                TufMetadataRole.Companion companion = TufMetadataRole.INSTANCE;
                String name2 = file2.getName();
                AbstractC6405j.m14277e(name2, "getName(...)");
                companion.getClass();
                TufMetadataRole tufMetadataRoleM10360a = TufMetadataRole.Companion.m10360a(name2);
                if (tufMetadataRoleM10360a == null) {
                    num = null;
                } else {
                    String name3 = file2.getName();
                    AbstractC6405j.m14277e(name3, "getName(...)");
                    objM20541a = Integer.valueOf(AbstractC12665ua.m22177a(tufMetadataRoleM10360a, name3, AbstractC12102j.m21534d(file2)).getVersion());
                    if (objM20541a instanceof C6864m) {
                        objM20541a = null;
                    }
                    num = (Integer) objM20541a;
                }
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (num != null) {
                arrayList2.add(num);
            }
        }
        return (Integer) AbstractC7332o.m15731S(arrayList2);
    }

    /* JADX INFO: renamed from: k */
    public static final String m10045k(C3298b c3298b, String str, String str2) {
        c3298b.getClass();
        return AbstractC10177l0.m19442h(m10049u(str), ".", m10049u(str2));
    }

    /* JADX INFO: renamed from: l */
    public static final void m10046l(C3298b c3298b, TufMetadataRole tufMetadataRole, int i11) {
        String str;
        c3298b.getClass();
        int i12 = TufLocalDataSource$WhenMappings.$EnumSwitchMapping$0[tufMetadataRole.ordinal()];
        if (i12 == 2) {
            str = ".snapshot.json";
        } else if (i12 != 3) {
            return;
        } else {
            str = ".targets.json";
        }
        File[] fileArrListFiles = c3298b.m10062n().listFiles();
        if (fileArrListFiles != null) {
            C11557e c11557e = new C11557e(AbstractC11564l.m20811d(AbstractC7329l.m15687d(fileArrListFiles), new C1700b(str, 2)));
            while (c11557e.hasNext()) {
                File file = (File) c11557e.next();
                String name = file.getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                Integer numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21667V(name, '.'));
                if (numM21695p != null && numM21695p.intValue() < i11 && !file.delete()) {
                    AbstractC2834b.m8480A("Failed to prune obsolete metadata: ", file.getName(), "TufLocalDataSource", null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m10047m(File file, byte[] bArr) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp-" + System.nanoTime());
        try {
            AbstractC12102j.m21536f(file2, bArr);
            if (file.exists() && !file.delete()) {
                throw new IOException("Failed to replace " + file.getAbsolutePath());
            }
            if (file2.renameTo(file)) {
                file2.delete();
                return;
            }
            throw new IOException("Failed to atomically persist " + file.getAbsolutePath());
        } catch (Throwable th2) {
            file2.delete();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Pair m10048s(C3298b c3298b, String str) {
        Integer numM21695p;
        c3298b.getClass();
        TufMetadataRole.INSTANCE.getClass();
        TufMetadataRole tufMetadataRoleM10360a = TufMetadataRole.Companion.m10360a(str);
        if (tufMetadataRoleM10360a == null || tufMetadataRoleM10360a == TufMetadataRole.TIMESTAMP || (numM21695p = AbstractC12172v.m21695p(AbstractC12165o.m21667V(str, '.'))) == null) {
            return null;
        }
        return new Pair(tufMetadataRoleM10360a, numM21695p);
    }

    /* JADX INFO: renamed from: u */
    public static String m10049u(String str) {
        CharSequence charSequenceSubSequence = "";
        String strM21691l = AbstractC12172v.m21691l(str, "..", "", false);
        char[] cArr = {'/'};
        int length = strM21691l.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = strM21691l.charAt(i11);
            int i12 = 0;
            while (true) {
                if (i12 >= 1) {
                    i12 = -1;
                    break;
                }
                if (cCharAt == cArr[i12]) {
                    break;
                }
                i12++;
            }
            if (!(i12 >= 0)) {
                charSequenceSubSequence = strM21691l.subSequence(i11, strM21691l.length());
                break;
            }
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: w */
    public static final File m10050w(C3298b c3298b) {
        return (File) c3298b.f18817h.getValue();
    }

    /* JADX INFO: renamed from: z */
    public static final File m10051z(C3298b c3298b) {
        return (File) c3298b.f18818i.getValue();
    }

    /* JADX INFO: renamed from: A */
    public final Object m10052A(C7602j1 c7602j1) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadPersistedRoot$2(this, null), c7602j1);
    }

    /* JADX INFO: renamed from: B */
    public final Object m10053B(AbstractC9529c abstractC9529c) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadPersistedTimestamp$2(this, null), abstractC9529c);
    }

    /* JADX INFO: renamed from: b */
    public final TufSignedMetadata m10054b(TufMetadataRole tufMetadataRole, String str) {
        File file = new File(m10062n(), m10049u(str));
        if (file.exists()) {
            return TufSignedMetadata.m10364a(AbstractC12665ua.m22177a(tufMetadataRole, str, AbstractC12102j.m21534d(file)), null, file.getAbsolutePath(), 3967);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Object m10055d(TufConfiguration tufConfiguration, C7636z0 c7636z0) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadMetadataBundle$2(this, tufConfiguration, null), c7636z0);
    }

    /* JADX INFO: renamed from: e */
    public final Object m10056e(TufMetadataRole tufMetadataRole, C6803g0 c6803g0) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadPersistedRoleVersion$2(tufMetadataRole, this, null), c6803g0);
    }

    /* JADX INFO: renamed from: f */
    public final Object m10057f(TufSignedMetadata tufSignedMetadata, C7636z0 c7636z0) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadPersistedTargets$2(tufSignedMetadata, this, null), c7636z0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m10058g(String str, String str2, byte[] bArr, AbstractC9529c abstractC9529c) throws Throwable {
        TufLocalDataSource$persistTarget$1 tufLocalDataSource$persistTarget$1;
        if (abstractC9529c instanceof TufLocalDataSource$persistTarget$1) {
            tufLocalDataSource$persistTarget$1 = (TufLocalDataSource$persistTarget$1) abstractC9529c;
            int i11 = tufLocalDataSource$persistTarget$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tufLocalDataSource$persistTarget$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tufLocalDataSource$persistTarget$1 = new TufLocalDataSource$persistTarget$1(this, abstractC9529c);
            }
        } else {
            tufLocalDataSource$persistTarget$1 = new TufLocalDataSource$persistTarget$1(this, abstractC9529c);
        }
        Object objM2355M = tufLocalDataSource$persistTarget$1.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = tufLocalDataSource$persistTarget$1.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            TufLocalDataSource$persistTarget$2 tufLocalDataSource$persistTarget$2 = new TufLocalDataSource$persistTarget$2(this, str2, str, bArr, null);
            tufLocalDataSource$persistTarget$1.label = 1;
            objM2355M = AbstractC0878d0.m2355M(executorC6236e, tufLocalDataSource$persistTarget$2, tufLocalDataSource$persistTarget$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m10059h(String str, byte[] bArr, AbstractC9529c abstractC9529c) {
        TufLocalDataSource$persistMetadata$1 tufLocalDataSource$persistMetadata$1;
        if (abstractC9529c instanceof TufLocalDataSource$persistMetadata$1) {
            tufLocalDataSource$persistMetadata$1 = (TufLocalDataSource$persistMetadata$1) abstractC9529c;
            int i11 = tufLocalDataSource$persistMetadata$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tufLocalDataSource$persistMetadata$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tufLocalDataSource$persistMetadata$1 = new TufLocalDataSource$persistMetadata$1(this, abstractC9529c);
            }
        } else {
            tufLocalDataSource$persistMetadata$1 = new TufLocalDataSource$persistMetadata$1(this, abstractC9529c);
        }
        Object objM2355M = tufLocalDataSource$persistMetadata$1.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = tufLocalDataSource$persistMetadata$1.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            TufLocalDataSource$persistMetadata$2 tufLocalDataSource$persistMetadata$2 = new TufLocalDataSource$persistMetadata$2(this, str, bArr, null);
            tufLocalDataSource$persistMetadata$1.label = 1;
            objM2355M = AbstractC0878d0.m2355M(executorC6236e, tufLocalDataSource$persistMetadata$2, tufLocalDataSource$persistMetadata$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX INFO: renamed from: i */
    public final Object m10060i(Set set, C7628v0 c7628v0) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$pruneTargetsExcept$2(this, set, null), c7628v0);
    }

    /* JADX INFO: renamed from: j */
    public final Object m10061j(C7626u0 c7626u0) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$clear$2(this, null), c7626u0);
    }

    /* JADX INFO: renamed from: n */
    public final File m10062n() {
        return (File) this.f18813d.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final Object m10063o(TufConfiguration tufConfiguration, AbstractC9529c abstractC9529c) throws Throwable {
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$persistConfiguration$2(this, tufConfiguration, null), abstractC9529c);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m10064p(String str, String str2, byte[] bArr, AbstractC9529c abstractC9529c) throws Throwable {
        TufLocalDataSource$stageTarget$1 tufLocalDataSource$stageTarget$1;
        if (abstractC9529c instanceof TufLocalDataSource$stageTarget$1) {
            tufLocalDataSource$stageTarget$1 = (TufLocalDataSource$stageTarget$1) abstractC9529c;
            int i11 = tufLocalDataSource$stageTarget$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tufLocalDataSource$stageTarget$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tufLocalDataSource$stageTarget$1 = new TufLocalDataSource$stageTarget$1(this, abstractC9529c);
            }
        } else {
            tufLocalDataSource$stageTarget$1 = new TufLocalDataSource$stageTarget$1(this, abstractC9529c);
        }
        Object objM2355M = tufLocalDataSource$stageTarget$1.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = tufLocalDataSource$stageTarget$1.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            TufLocalDataSource$stageTarget$2 tufLocalDataSource$stageTarget$2 = new TufLocalDataSource$stageTarget$2(this, str2, str, bArr, null);
            tufLocalDataSource$stageTarget$1.label = 1;
            objM2355M = AbstractC0878d0.m2355M(executorC6236e, tufLocalDataSource$stageTarget$2, tufLocalDataSource$stageTarget$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m10065q(String str, byte[] bArr, AbstractC9529c abstractC9529c) {
        TufLocalDataSource$stageMetadata$1 tufLocalDataSource$stageMetadata$1;
        if (abstractC9529c instanceof TufLocalDataSource$stageMetadata$1) {
            tufLocalDataSource$stageMetadata$1 = (TufLocalDataSource$stageMetadata$1) abstractC9529c;
            int i11 = tufLocalDataSource$stageMetadata$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                tufLocalDataSource$stageMetadata$1.label = i11 - Integer.MIN_VALUE;
            } else {
                tufLocalDataSource$stageMetadata$1 = new TufLocalDataSource$stageMetadata$1(this, abstractC9529c);
            }
        } else {
            tufLocalDataSource$stageMetadata$1 = new TufLocalDataSource$stageMetadata$1(this, abstractC9529c);
        }
        Object objM2355M = tufLocalDataSource$stageMetadata$1.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = tufLocalDataSource$stageMetadata$1.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2355M);
            C6237f c6237f = AbstractC0899k0.f3948a;
            ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
            TufLocalDataSource$stageMetadata$2 tufLocalDataSource$stageMetadata$2 = new TufLocalDataSource$stageMetadata$2(this, str, bArr, null);
            tufLocalDataSource$stageMetadata$1.label = 1;
            objM2355M = AbstractC0878d0.m2355M(executorC6236e, tufLocalDataSource$stageMetadata$2, tufLocalDataSource$stageMetadata$1);
            if (objM2355M == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM2355M);
        }
        AbstractC6405j.m14277e(objM2355M, "withContext(...)");
        return objM2355M;
    }

    /* JADX INFO: renamed from: r */
    public final Object m10066r(AbstractC9529c abstractC9529c) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$clearStagedUpdates$2(this, null), abstractC9529c);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }

    /* JADX INFO: renamed from: t */
    public final Object m10067t(C7578b1 c7578b1) throws Throwable {
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$commitStagedUpdates$2(this, null), c7578b1);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }

    /* JADX INFO: renamed from: v */
    public final Object m10068v(AbstractC9529c abstractC9529c) throws Throwable {
        C6237f c6237f = AbstractC0899k0.f3948a;
        Object objM2355M = AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$deletePersistedConfiguration$2(this, null), abstractC9529c);
        return objM2355M == EnumC9174a.COROUTINE_SUSPENDED ? objM2355M : Unit.f28134a;
    }

    /* JADX INFO: renamed from: x */
    public final Object m10069x(AbstractC9529c abstractC9529c) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(ExecutorC6236e.f27668c, new TufLocalDataSource$loadPersistedConfiguration$2(this, null), abstractC9529c);
    }

    /* JADX INFO: renamed from: y */
    public final File m10070y() {
        return (File) this.f18812c.getValue();
    }
}
