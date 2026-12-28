package p498v7;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import md.C7247b;
import p008a7.C0157t;
import p009a8.C0173h;
import p115e8.AbstractC4207d;
import p115e8.C4204a;
import p115e8.C4206c;
import p115e8.C4208e;
import p115e8.EnumC4205b;
import p188h8.AbstractC5359b;

/* JADX INFO: renamed from: v7.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC10705j implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42712a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f42713b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f42714c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f42715d;

    public /* synthetic */ CallableC10705j(Context context, String str, int i11, String str2) {
        this.f42712a = i11;
        this.f42713b = context;
        this.f42714c = str;
        this.f42715d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [e8.a] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        C10703i c10703i;
        Exception exc;
        Throwable th2;
        ?? r5;
        C10688a0 c10688a0;
        boolean z9;
        C10703i c10703i2;
        Pair pair;
        C10688a0 c10688a0M20035f;
        C4206c c4206c;
        switch (this.f42712a) {
            case 0:
                Context context = this.f42713b;
                String str = this.f42714c;
                String str2 = this.f42715d;
                C4208e c4208e = AbstractC10693d.f42681b;
                if (c4208e == null) {
                    synchronized (C4208e.class) {
                        try {
                            c4208e = AbstractC10693d.f42681b;
                            if (c4208e == null) {
                                Context applicationContext = context.getApplicationContext();
                                C4206c c4206c2 = AbstractC10693d.f42682c;
                                if (c4206c2 == null) {
                                    synchronized (C4206c.class) {
                                        try {
                                            c4206c = AbstractC10693d.f42682c;
                                            if (c4206c == null) {
                                                c4206c = new C4206c(0, new C0157t(applicationContext, 3));
                                                AbstractC10693d.f42682c = c4206c;
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    c4206c2 = c4206c;
                                }
                                c4208e = new C4208e(0, c4206c2, new C7247b(4));
                                AbstractC10693d.f42681b = c4208e;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                C4208e c4208e2 = c4208e;
                Object obj = null;
                C4204a c4204a = null;
                if (str2 != null) {
                    try {
                        File fileM11608P = ((C4206c) c4208e2.f21324b).m11608P(str);
                        if (fileM11608P == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileM11608P);
                            EnumC4205b enumC4205b = fileM11608P.getAbsolutePath().endsWith(".zip") ? EnumC4205b.ZIP : fileM11608P.getAbsolutePath().endsWith(".gz") ? EnumC4205b.GZIP : EnumC4205b.JSON;
                            fileM11608P.getAbsolutePath();
                            AbstractC5359b.m12836a();
                            pair = new Pair(enumC4205b, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        c10703i = null;
                    } else {
                        EnumC4205b enumC4205b2 = (EnumC4205b) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int i11 = AbstractC4207d.f21321a[enumC4205b2.ordinal()];
                        if (i11 == 1) {
                            c10688a0M20035f = AbstractC10709n.m20035f(context, new ZipInputStream(inputStream), str2);
                        } else if (i11 != 2) {
                            c10688a0M20035f = AbstractC10709n.m20032c(inputStream, str2);
                        } else {
                            try {
                                c10688a0M20035f = AbstractC10709n.m20032c(new GZIPInputStream(inputStream), str2);
                            } catch (IOException e2) {
                                c10688a0M20035f = new C10688a0(e2);
                            }
                        }
                        c10703i = c10688a0M20035f.f42672a;
                        if (c10703i == null) {
                            c10703i = null;
                        }
                    }
                    break;
                } else {
                    c10703i = null;
                }
                if (c10703i == null) {
                    AbstractC5359b.m12836a();
                    AbstractC5359b.m12836a();
                    try {
                        try {
                            C4204a c4204aM15587C = C7247b.m15587C(str);
                            try {
                                HttpURLConnection httpURLConnection = (HttpURLConnection) c4204aM15587C.f21318b;
                                String str3 = null;
                                try {
                                    z9 = httpURLConnection.getResponseCode() / 100 == 2;
                                } catch (IOException unused2) {
                                }
                                if (z9) {
                                    InputStream inputStream2 = httpURLConnection.getInputStream();
                                    String contentType = httpURLConnection.getContentType();
                                    c10688a0 = c4208e2.m11662S(context, str, inputStream2, contentType, str2);
                                    C10703i c10703i3 = c10688a0.f42672a;
                                    AbstractC5359b.m12836a();
                                    str3 = contentType;
                                } else {
                                    c10688a0 = new C10688a0(new IllegalArgumentException(c4204aM15587C.m11593a()));
                                }
                                try {
                                    c4204aM15587C.close();
                                    obj = str3;
                                } catch (IOException e11) {
                                    AbstractC5359b.m12838c("LottieFetchResult close failed ", e11);
                                    obj = str3;
                                }
                                break;
                            } catch (Exception e12) {
                                exc = e12;
                                c4204a = c4204aM15587C;
                                C10688a0 c10688a1 = new C10688a0(exc);
                                if (c4204a != null) {
                                    try {
                                        c4204a.close();
                                    } catch (IOException e13) {
                                        AbstractC5359b.m12838c("LottieFetchResult close failed ", e13);
                                    }
                                }
                                c10688a0 = c10688a1;
                                obj = c4204a;
                                break;
                            } catch (Throwable th5) {
                                th2 = th5;
                                r5 = c4204aM15587C;
                                if (r5 == 0) {
                                    throw th2;
                                }
                                try {
                                    r5.close();
                                    throw th2;
                                } catch (IOException e14) {
                                    AbstractC5359b.m12838c("LottieFetchResult close failed ", e14);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            r5 = obj;
                        }
                    } catch (Exception e15) {
                        exc = e15;
                    }
                    break;
                } else {
                    c10688a0 = new C10688a0(c10703i);
                }
                if (str2 != null && (c10703i2 = c10688a0.f42672a) != null) {
                    C0173h.f499b.f500a.m17294l(str2, c10703i2);
                }
                return c10688a0;
            default:
                return AbstractC10709n.m20031b(this.f42713b, this.f42714c, this.f42715d);
        }
    }
}
