package r50;

import aw.C0849s0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0179d;
import p031b8.C1080c;
import p499v8.C10725d;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10860e0;
import p513vy.C10853b;
import p513vy.C10880s;
import p513vy.C10881t;
import p513vy.C10882u;
import p513vy.C10884w;
import p513vy.C10885x;
import p513vy.C10886y;

/* JADX INFO: renamed from: r50.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8873l0 {

    /* JADX INFO: renamed from: l */
    public static final char[] f36967l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m */
    public static final Pattern f36968m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    public final String f36969a;

    /* JADX INFO: renamed from: b */
    public final C10882u f36970b;

    /* JADX INFO: renamed from: c */
    public String f36971c;

    /* JADX INFO: renamed from: d */
    public C10881t f36972d;

    /* JADX INFO: renamed from: e */
    public final C0179d f36973e = new C0179d(14);

    /* JADX INFO: renamed from: f */
    public final C1080c f36974f;

    /* JADX INFO: renamed from: g */
    public C10884w f36975g;

    /* JADX INFO: renamed from: h */
    public final boolean f36976h;

    /* JADX INFO: renamed from: i */
    public final C10725d f36977i;

    /* JADX INFO: renamed from: j */
    public final C0849s0 f36978j;

    /* JADX INFO: renamed from: k */
    public AbstractC10860e0 f36979k;

    public C8873l0(String str, C10882u c10882u, String str2, C10880s c10880s, C10884w c10884w, boolean z9, boolean z11, boolean z12) {
        this.f36969a = str;
        this.f36970b = c10882u;
        this.f36971c = str2;
        this.f36975g = c10884w;
        this.f36976h = z9;
        if (c10880s != null) {
            this.f36974f = c10880s.m20263j();
        } else {
            this.f36974f = new C1080c(2);
        }
        if (z11) {
            this.f36978j = new C0849s0(2);
            return;
        }
        if (z12) {
            C10725d c10725d = new C10725d(3);
            this.f36977i = c10725d;
            C10884w type = C10886y.f43351f;
            AbstractC6405j.m14278f(type, "type");
            if (type.f43344b.equals("multipart")) {
                c10725d.f42840c = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18141a(String name, String str, boolean z9) {
        C0849s0 c0849s0 = this.f36978j;
        if (z9) {
            c0849s0.getClass();
            AbstractC6405j.m14278f(name, "name");
            c0849s0.f3848a.add(C10853b.m20229b(name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            c0849s0.f3849b.add(C10853b.m20229b(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 83));
            return;
        }
        c0849s0.getClass();
        AbstractC6405j.m14278f(name, "name");
        c0849s0.f3848a.add(C10853b.m20229b(name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
        c0849s0.f3849b.add(C10853b.m20229b(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", 91));
    }

    /* JADX INFO: renamed from: b */
    public final void m18142b(String str, String str2, boolean z9) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = C10884w.f43341d;
                this.f36975g = AbstractC10855c.m20240f(str2);
                return;
            } catch (IllegalArgumentException e2) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("Malformed content type: ", str2), e2);
            }
        }
        C1080c c1080c = this.f36974f;
        if (z9) {
            c1080c.m2690d(str, str2);
        } else {
            c1080c.m2688b(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m18143c(C10880s c10880s, AbstractC10860e0 body) {
        C10725d c10725d = this.f36977i;
        c10725d.getClass();
        AbstractC6405j.m14278f(body, "body");
        if (c10880s.m20260e("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (c10880s.m20260e("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        ((ArrayList) c10725d.f42841d).add(new C10885x(c10880s, body));
    }

    /* JADX INFO: renamed from: d */
    public final void m18144d(String name, String str, boolean z9) {
        String str2 = this.f36971c;
        if (str2 != null) {
            C10882u c10882u = this.f36970b;
            C10881t c10881tM20275f = c10882u.m20275f(str2);
            this.f36972d = c10881tM20275f;
            if (c10881tM20275f == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + c10882u + ", Relative: " + this.f36971c);
            }
            this.f36971c = null;
        }
        if (z9) {
            C10881t c10881t = this.f36972d;
            c10881t.getClass();
            AbstractC6405j.m14278f(name, "encodedName");
            if (((ArrayList) c10881t.f43329i) == null) {
                c10881t.f43329i = new ArrayList();
            }
            ArrayList arrayList = (ArrayList) c10881t.f43329i;
            AbstractC6405j.m14275c(arrayList);
            arrayList.add(C10853b.m20229b(name, 0, 0, " \"'<>#&=", 211));
            ArrayList arrayList2 = (ArrayList) c10881t.f43329i;
            AbstractC6405j.m14275c(arrayList2);
            arrayList2.add(str != null ? C10853b.m20229b(str, 0, 0, " \"'<>#&=", 211) : null);
            return;
        }
        C10881t c10881t2 = this.f36972d;
        c10881t2.getClass();
        AbstractC6405j.m14278f(name, "name");
        if (((ArrayList) c10881t2.f43329i) == null) {
            c10881t2.f43329i = new ArrayList();
        }
        ArrayList arrayList3 = (ArrayList) c10881t2.f43329i;
        AbstractC6405j.m14275c(arrayList3);
        arrayList3.add(C10853b.m20229b(name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
        ArrayList arrayList4 = (ArrayList) c10881t2.f43329i;
        AbstractC6405j.m14275c(arrayList4);
        arrayList4.add(str != null ? C10853b.m20229b(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
    }
}
