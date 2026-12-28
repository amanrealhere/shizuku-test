package p153fq;

import androidx.fragment.app.C0468m0;
import ao.C0706l;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p099dq.AbstractC4012c;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.C8682y0;
import p403qr.EnumC8665s1;
import p474u9.AbstractC10306x6;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: fq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4832a extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f23177j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f23178k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C4833b f23179l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Metadata f23180m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C7480a f23181n;

    public C4832a(AbstractC8618d abstractC8618d, long j11, C4833b c4833b, Metadata metadata, C7480a c7480a) {
        this.f23178k = j11;
        this.f23179l = c4833b;
        this.f23180m = metadata;
        this.f23181n = c7480a;
        this.f23177j = abstractC8618d;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: A */
    public final void mo12318A(Object obj) {
        this.f23177j.mo12318A(obj);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: B */
    public final void mo12319B() {
        this.f23177j.mo12319B();
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f23177j, "delegate");
        return c0468m0M22073b.toString();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: y */
    public final void mo12320y(C8668t1 status, Metadata trailers) {
        String str;
        String string;
        String strM15727O;
        C0706l c0706lM2182v;
        String string2;
        Metadata metadata;
        trailers = trailers;
        AbstractC6405j.m14278f(status, "status");
        AbstractC6405j.m14278f(trailers, "trailers");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f23178k;
        String str2 = this.f23179l.f23182k;
        if (str2 == null && (str2 = (String) AbstractC4837f.f23190a.get()) == null) {
            str2 = (String) this.f23180m.m13226c(C4834c.f23184a);
        }
        C7480a c7480a = this.f23181n;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2834b.m8494k("API Call Ended | RequestID: ", str2, " | API: ", c7480a.f31295b, " | "));
        EnumC8665s1 enumC8665s1 = status.f36460a;
        sb2.append("Status: " + enumC8665s1 + " (" + enumC8665s1.name() + ") | ");
        String str3 = status.f36461b;
        String str4 = "getBytes(...)";
        if (str3 == null || AbstractC12165o.m21648C(str3)) {
            str = "N/A";
            string = str;
        } else {
            byte[] bytes = str3.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            int length = str3.length();
            str = "N/A";
            int length2 = bytes.length;
            boolean z9 = str3.length() == 0;
            String strM19561b = AbstractC10306x6.m19561b(bytes);
            StringBuilder sbM8502s = AbstractC2834b.m8502s("string(redacted=true,chars=", ",bytes=", ",empty=", length, length2);
            sbM8502s.append(z9);
            sbM8502s.append(",sha256=");
            sbM8502s.append(strM19561b);
            sbM8502s.append(")");
            string = sbM8502s.toString();
        }
        sb2.append("Message: " + string + " | ");
        C8676w0 c8676w0 = C4834c.f23184a;
        if (trailers.m13228e().isEmpty()) {
            strM15727O = "ErrorCode: N/A | ErrorMessage: N/A | ";
        } else {
            ArrayList arrayList = new ArrayList();
            Set setM13228e = trailers.m13228e();
            AbstractC6405j.m14277e(setM13228e, "keys(...)");
            Iterator it = setM13228e.iterator();
            while (it.hasNext()) {
                it = it;
                String str5 = (String) it.next();
                if (AbstractC6405j.m14274b(str5, "samsung.arcane.v1.errordetailproto-bin")) {
                    C8676w0 c8676w1 = C4834c.f23184a;
                    try {
                        byte[] bArr = (byte[]) trailers.m13226c(new C8682y0(str5, Metadata.f25845d));
                        c0706lM2182v = bArr != null ? C0706l.m2182v(bArr) : null;
                    } catch (Exception e2) {
                        AbstractC4012c.m11454f("LoggingInterceptor", "Failed to parse error details from trailer: " + str5, e2);
                    }
                    if (c0706lM2182v != null) {
                        String strM2183t = c0706lM2182v.m2183t();
                        String strM2184u = c0706lM2182v.m2184u();
                        if (strM2184u == null || AbstractC12165o.m21648C(strM2184u)) {
                            string2 = str;
                        } else {
                            byte[] bytes2 = strM2184u.getBytes(AbstractC12151a.f46090a);
                            AbstractC6405j.m14277e(bytes2, str4);
                            int length3 = strM2184u.length();
                            int length4 = bytes2.length;
                            boolean z11 = strM2184u.length() == 0;
                            String strM19561b2 = AbstractC10306x6.m19561b(bytes2);
                            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("string(redacted=true,chars=", ",bytes=", ",empty=", length3, length4);
                            sbM8502s2.append(z11);
                            sbM8502s2.append(",sha256=");
                            sbM8502s2.append(strM19561b2);
                            sbM8502s2.append(")");
                            string2 = sbM8502s2.toString();
                        }
                        arrayList.add(AbstractC2834b.m8494k("ErrorCode: ", strM2183t, " | ErrorMessage: ", string2, " | "));
                        str4 = str4;
                    } else {
                        arrayList.add("[Failed to parse error details] | ");
                    }
                }
            }
            strM15727O = arrayList.isEmpty() ? "No readable trailers | " : AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, null, null, null, 62);
        }
        sb2.append(strM15727O);
        sb2.append("Duration: " + jCurrentTimeMillis + "ms");
        String string3 = sb2.toString();
        if (status.m17839f()) {
            AbstractC4012c.m11453e("LoggingInterceptor", string3);
            metadata = trailers;
        } else {
            C8682y0 c8682y0 = C4834c.f23185b;
            metadata = trailers;
            for (int i11 = 0; i11 < metadata.f25849b; i11++) {
                if (Arrays.equals(c8682y0.f36300b, metadata.m13230g(i11))) {
                    AbstractC4012c.m11453e("LoggingInterceptor", string3);
                }
            }
            AbstractC4012c.m11452d("LoggingInterceptor", string3, null);
        }
        AbstractC4837f.f23190a.remove();
        this.f23177j.mo12320y(status, metadata);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: z */
    public final void mo12321z(Metadata metadata) {
        this.f23177j.mo12321z(metadata);
    }
}
