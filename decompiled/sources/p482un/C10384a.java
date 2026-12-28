package p482un;

import bd.C1106b;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p265kk.C6365a;
import p321nd.C7539a;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p334o2.C7783n;
import p513vy.AbstractC10855c;
import p513vy.C10858d0;
import p513vy.C10884w;
import t00.C9699a;
import tn.C9811b;
import tn.InterfaceC9812c;
import vn.AbstractC10768f;
import vn.InterfaceC10765c;

/* JADX INFO: renamed from: un.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10384a implements InterfaceC10387d, InterfaceC10765c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9811b f41602a;

    public /* synthetic */ C10384a(C9811b c9811b) {
        this.f41602a = c9811b;
    }

    @Override // p482un.InterfaceC10387d
    /* JADX INFO: renamed from: a */
    public void mo15973a(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        C9811b c9811b = this.f41602a;
        if (c9811b.f40260f) {
            httpURLConnection.setChunkedStreamingMode(0);
        }
        httpURLConnection.setRequestProperty("Content-Type", c9811b.f40263i);
        C9699a c9699a = new C9699a((char) 0, 16);
        c9699a.f40026b = httpURLConnection.getOutputStream();
        String str = c9811b.f40264j;
        if (str != null) {
            c9699a.f40027c = str;
            C7539a c7539a = c9811b.f40265k;
            C7783n c7783n = C10388e.f41609f;
            c7539a.getClass();
            ((C1106b) c7783n.f32546a).m2768c(new C6365a(5, c9699a));
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter((OutputStream) c9699a.f40026b, StandardCharsets.UTF_8));
            bufferedWriter.write((String) c9699a.f40027c);
            bufferedWriter.flush();
        }
        httpURLConnection.getOutputStream().close();
    }

    @Override // vn.InterfaceC10765c
    /* JADX INFO: renamed from: b */
    public void mo15974b(C0179d c0179d) {
        C10858d0 c10858d0M20237c;
        C9811b c9811b = this.f41602a;
        final String str = c9811b.f40264j;
        String str2 = c9811b.f40263i;
        C1106b c1106b = AbstractC10768f.f42949a;
        if (str != null) {
            final int i11 = 0;
            c1106b.m2768c(new Supplier() { // from class: vn.d
                @Override // java.util.function.Supplier
                public final Object get() {
                    C7568f c7568f;
                    switch (i11) {
                        case 0:
                            return AbstractC0073a.m158j(str, "String: ");
                        case 1:
                            return "File: " + ((File) str).getAbsolutePath();
                        case 2:
                            Object obj = str;
                            StringBuilder sb2 = new StringBuilder("FileInputStream: ");
                            try {
                                c7568f = new C7568f(Long.valueOf(((FileInputStream) obj).getChannel().size()));
                                break;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                c7568f = new C7568f(0, AbstractC7563a.m16099a(th2));
                            }
                            sb2.append(c7568f.f31666d);
                            return sb2.toString();
                        default:
                            StringBuilder sb3 = new StringBuilder("EMPTY_BODY: content is null? ");
                            sb3.append(str == null);
                            return sb3.toString();
                    }
                }
            });
            Pattern pattern = C10884w.f43341d;
            c10858d0M20237c = AbstractC10855c.m20237c(str, AbstractC10855c.m20240f(str2));
        } else {
            final int i12 = 3;
            c1106b.m2768c(new Supplier() { // from class: vn.d
                @Override // java.util.function.Supplier
                public final Object get() {
                    C7568f c7568f;
                    switch (i12) {
                        case 0:
                            return AbstractC0073a.m158j(str, "String: ");
                        case 1:
                            return "File: " + ((File) str).getAbsolutePath();
                        case 2:
                            Object obj = str;
                            StringBuilder sb2 = new StringBuilder("FileInputStream: ");
                            try {
                                c7568f = new C7568f(Long.valueOf(((FileInputStream) obj).getChannel().size()));
                                break;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                c7568f = new C7568f(0, AbstractC7563a.m16099a(th2));
                            }
                            sb2.append(c7568f.f31666d);
                            return sb2.toString();
                        default:
                            StringBuilder sb3 = new StringBuilder("EMPTY_BODY: content is null? ");
                            sb3.append(str == null);
                            return sb3.toString();
                    }
                }
            });
            c10858d0M20237c = AbstractC10768f.f42950b;
        }
        c0179d.m414E(c10858d0M20237c);
    }

    public /* synthetic */ C10384a(C9811b c9811b, InterfaceC9812c interfaceC9812c) {
        this.f41602a = c9811b;
    }
}
