package org.tensorflow.lite;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import mo.InterfaceC7289a;
import p392qc.C8565f;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import y10.C12242o;

/* JADX INFO: renamed from: org.tensorflow.lite.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7965d implements InterfaceC7289a {

    /* JADX INFO: renamed from: a */
    public int f33825a;

    /* JADX INFO: renamed from: b */
    public Object f33826b;

    /* JADX INFO: renamed from: c */
    public Comparable f33827c;

    /* JADX INFO: renamed from: d */
    public Object f33828d;

    /* JADX INFO: renamed from: e */
    public final Object f33829e;

    /* JADX INFO: renamed from: f */
    public Object f33830f;

    public C7965d(C12242o c12242o, Date date, CertPath certPath, int i11, X509Certificate x509Certificate, PublicKey publicKey) {
        this.f33826b = c12242o;
        this.f33827c = date;
        this.f33828d = certPath;
        this.f33825a = i11;
        this.f33829e = x509Certificate;
        this.f33830f = publicKey;
    }

    /* JADX INFO: renamed from: a */
    public static void m17032a(StringBuffer stringBuffer, Writer writer) throws IOException {
        int length = stringBuffer.length();
        if (length == 0 || stringBuffer.charAt(length - 1) == '\n') {
            return;
        }
        writer.write(10);
    }

    /* JADX INFO: renamed from: b */
    public Date m17033b() {
        return new Date(((Date) this.f33827c).getTime());
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() {
        try {
            Uri uri = (Uri) this.f33830f;
            if (uri != null) {
                int i11 = Integer.parseInt(uri.getLastPathSegment());
                AbstractC10217o7.m19475a("SendLog Result = " + i11);
                boolean z9 = true;
                if (this.f33825a == 1) {
                    if (i11 != 0) {
                        z9 = false;
                    }
                    AbstractC10227p7.m19491b((Context) this.f33828d).edit().putBoolean("sendCommonSuccess", z9).apply();
                    AbstractC10217o7.m19475a("Save Result = " + z9);
                    return 0;
                }
            }
            return 0;
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("failed to get send result" + e2.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17034d() throws IOException {
        int iIndexOf;
        StringBuffer stringBuffer = (StringBuffer) this.f33828d;
        StringBuffer stringBuffer2 = (StringBuffer) this.f33827c;
        Writer writer = (Writer) this.f33826b;
        while (true) {
            int iIndexOf2 = stringBuffer2.indexOf("\n");
            if (iIndexOf2 < 0 || (iIndexOf = stringBuffer.indexOf("\n")) < 0) {
                return;
            }
            if (iIndexOf2 != 0) {
                writer.write(stringBuffer2.substring(0, iIndexOf2));
            }
            if (iIndexOf != 0) {
                for (int i11 = this.f33825a - iIndexOf2; i11 > 0; i11--) {
                    writer.write(32);
                }
                writer.write(stringBuffer.substring(0, iIndexOf));
            }
            writer.write(10);
            stringBuffer2.delete(0, iIndexOf2 + 1);
            stringBuffer.delete(0, iIndexOf + 1);
        }
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        ContentValues contentValues = (ContentValues) this.f33829e;
        Context context = (Context) this.f33828d;
        try {
            int i11 = this.f33825a;
            if (i11 == 1) {
                this.f33830f = context.getContentResolver().insert((Uri) this.f33826b, contentValues);
            } else if (i11 == 2) {
                this.f33830f = context.getContentResolver().insert((Uri) this.f33827c, contentValues);
            }
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("failed to send log" + e2.getMessage());
        }
    }

    public C7965d(Context context, int i11, ContentValues contentValues) {
        this.f33826b = Uri.parse("content://com.sec.android.log.diagmonagent.sa/common");
        this.f33827c = Uri.parse("content://com.sec.android.log.diagmonagent.sa/log");
        this.f33830f = null;
        this.f33828d = context;
        this.f33825a = i11;
        this.f33829e = contentValues;
    }

    public C7965d(StringWriter stringWriter, int i11, int i12, String str) {
        if (stringWriter == null) {
            throw new NullPointerException("out == null");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("leftWidth < 1");
        }
        if (i12 >= 1) {
            StringWriter stringWriter2 = new StringWriter(1000);
            StringWriter stringWriter3 = new StringWriter(1000);
            this.f33826b = stringWriter;
            this.f33825a = i11;
            this.f33827c = stringWriter2.getBuffer();
            this.f33828d = stringWriter3.getBuffer();
            this.f33829e = new C8565f(stringWriter2, i11, "");
            this.f33830f = new C8565f(stringWriter3, i12, str);
            return;
        }
        throw new IllegalArgumentException("rightWidth < 1");
    }

    public C7965d() {
        this.f33826b = EnumC7966e.FROM_APPLICATION_ONLY;
        this.f33825a = -1;
        this.f33829e = new ArrayList();
        this.f33830f = new ArrayList();
    }
}
