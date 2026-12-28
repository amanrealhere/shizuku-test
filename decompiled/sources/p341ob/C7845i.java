package p341ob;

import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import g10.C5031p;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;
import p004a3.AbstractC0073a;
import p372pb.C8214b;
import p475ub.AbstractC10365z;
import p475ub.C10358s;
import s00.C9387a;

/* JADX INFO: renamed from: ob.i */
/* JADX INFO: loaded from: classes.dex */
public final class C7845i {

    /* JADX INFO: renamed from: a */
    public BufferedInputStream f32698a;

    /* JADX INFO: renamed from: b */
    public final String f32699b;

    /* JADX INFO: renamed from: c */
    public final C7843g f32700c;

    /* JADX INFO: renamed from: d */
    public final C5031p f32701d;

    /* JADX INFO: renamed from: e */
    public final int f32702e;

    /* JADX INFO: renamed from: f */
    public final String f32703f;

    /* JADX INFO: renamed from: g */
    public final C7844h f32704g;

    /* JADX INFO: renamed from: h */
    public final int f32705h;

    /* JADX INFO: renamed from: i */
    public final boolean f32706i;

    /* JADX INFO: renamed from: j */
    public boolean f32707j;

    public C7845i(C7844h c7844h, C5031p c5031p) {
        StringBuilder sbM170v;
        this.f32704g = c7844h;
        C7842f c7842f = c7844h.f32681b;
        this.f32705h = c7844h.f32683d;
        boolean z9 = c7844h.f32684e;
        this.f32706i = z9;
        this.f32701d = c5031p;
        HttpURLConnection httpURLConnection = (HttpURLConnection) c5031p.f23747c;
        this.f32699b = httpURLConnection.getContentEncoding();
        int i11 = c5031p.f23746b;
        i11 = i11 < 0 ? 0 : i11;
        this.f32702e = i11;
        String str = (String) c5031p.f23748d;
        this.f32703f = str;
        Logger logger = AbstractC7848l.f32715a;
        boolean z11 = z9 && logger.isLoggable(Level.CONFIG);
        C7843g c7843g = null;
        if (z11) {
            sbM170v = AbstractC0073a.m170v("-------------- RESPONSE --------------");
            String str2 = AbstractC10365z.f41541a;
            sbM170v.append(str2);
            String headerField = httpURLConnection.getHeaderField(0);
            headerField = (headerField == null || !headerField.startsWith("HTTP/1.")) ? null : headerField;
            if (headerField != null) {
                sbM170v.append(headerField);
            } else {
                sbM170v.append(i11);
                if (str != null) {
                    sbM170v.append(' ');
                    sbM170v.append(str);
                }
            }
            sbM170v.append(str2);
        } else {
            sbM170v = null;
        }
        c7842f.m16575e(c5031p, z11 ? sbM170v : null);
        String headerField2 = httpURLConnection.getHeaderField("Content-Type");
        headerField2 = headerField2 == null ? c7842f.m16577i() : headerField2;
        if (headerField2 != null) {
            try {
                c7843g = new C7843g(headerField2);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.f32700c = c7843g;
        if (z11) {
            logger.config(sbM170v.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [pb.b] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.FilterInputStream] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: a */
    public final InputStream m16595a() throws IOException {
        if (!this.f32707j) {
            ?? M12483D = this.f32701d.m12483D();
            if (M12483D != 0) {
                try {
                    String str = this.f32699b;
                    ?? gZIPInputStream = M12483D;
                    if (str != null) {
                        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
                        if ("gzip".equals(lowerCase)) {
                            gZIPInputStream = new GZIPInputStream(new C7840d(new C7838b(M12483D)));
                        } else {
                            gZIPInputStream = M12483D;
                            if ("x-gzip".equals(lowerCase)) {
                                gZIPInputStream = new GZIPInputStream(new C7840d(new C7838b(M12483D)));
                            }
                        }
                    }
                    Logger logger = AbstractC7848l.f32715a;
                    M12483D = gZIPInputStream;
                    if (this.f32706i) {
                        M12483D = gZIPInputStream;
                        if (logger.isLoggable(Level.CONFIG)) {
                            M12483D = new C9387a((FilterInputStream) gZIPInputStream, logger, this.f32705h);
                        }
                    }
                    this.f32698a = new BufferedInputStream(M12483D);
                } catch (EOFException unused) {
                    M12483D.close();
                } catch (Throwable th2) {
                    M12483D.close();
                    throw th2;
                }
            }
            this.f32707j = true;
        }
        return this.f32698a;
    }

    /* JADX INFO: renamed from: b */
    public final Charset m16596b() {
        C7843g c7843g = this.f32700c;
        if (c7843g != null) {
            if (c7843g.m16589b() != null) {
                return c7843g.m16589b();
            }
            if ("application".equals(c7843g.f32675a) && OCRServiceConstant.KEY_PARAM_JSON.equals(c7843g.f32676b)) {
                return StandardCharsets.UTF_8;
            }
            if ("text".equals(c7843g.f32675a) && "csv".equals(c7843g.f32676b)) {
                return StandardCharsets.UTF_8;
            }
        }
        return StandardCharsets.ISO_8859_1;
    }

    /* JADX INFO: renamed from: c */
    public final void m16597c() {
        C8214b c8214bM12483D = this.f32701d.m12483D();
        if (c8214bM12483D != null) {
            c8214bM12483D.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m16598d() {
        C7844h c7844h = this.f32704g;
        if (!c7844h.f32688i.equals("HEAD")) {
            int i11 = this.f32702e;
            if (i11 / 100 != 1 && i11 != 204 && i11 != 304) {
                return c7844h.f32694o.m17586x(m16595a(), m16596b(), C10358s.class);
            }
        }
        m16597c();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final String m16599e() throws IOException {
        InputStream inputStreamM16595a = m16595a();
        if (inputStreamM16595a == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
            while (true) {
                int i11 = inputStreamM16595a.read(bArr);
                if (i11 == -1) {
                    inputStreamM16595a.close();
                    return byteArrayOutputStream.toString(m16596b().name());
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            inputStreamM16595a.close();
            throw th2;
        }
    }
}
