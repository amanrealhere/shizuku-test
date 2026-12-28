package p355os;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import p027b4.C0998f;
import p334o2.C7774e;
import p522w9.AbstractC11096hd;
import p545x9.AbstractC11666b0;
import p545x9.AbstractC11702e0;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: os.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7973b0 {

    /* JADX INFO: renamed from: k */
    public static final C7983g0 f33848k;

    /* JADX INFO: renamed from: a */
    public C7977d0 f33849a;

    /* JADX INFO: renamed from: b */
    public String f33850b;

    /* JADX INFO: renamed from: c */
    public int f33851c;

    /* JADX INFO: renamed from: d */
    public boolean f33852d;

    /* JADX INFO: renamed from: e */
    public String f33853e;

    /* JADX INFO: renamed from: f */
    public String f33854f;

    /* JADX INFO: renamed from: g */
    public String f33855g;

    /* JADX INFO: renamed from: h */
    public List f33856h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8002z f33857i;

    /* JADX INFO: renamed from: j */
    public C0998f f33858j;

    static {
        C7973b0 c7973b0 = new C7973b0();
        AbstractC7975c0.m17048b(c7973b0, "http://localhost");
        f33848k = c7973b0.m17046b();
    }

    public C7973b0() {
        C7977d0 protocol = C7977d0.f33863c;
        InterfaceC8001y.f33927b.getClass();
        AbstractC6405j.m14278f(protocol, "protocol");
        this.f33849a = protocol;
        this.f33850b = "";
        this.f33851c = 0;
        this.f33852d = false;
        this.f33853e = null;
        this.f33854f = null;
        Set set = AbstractC7972b.f33844a;
        Charset charset = AbstractC12151a.f46090a;
        AbstractC6405j.m14278f(charset, "charset");
        StringBuilder sb2 = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        AbstractC6405j.m14277e(charsetEncoderNewEncoder, "charset.newEncoder()");
        AbstractC7972b.m17044g(AbstractC11096hd.m20400b(charsetEncoderNewEncoder, "", 0, 0), new C7774e(1, sb2));
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        this.f33855g = string;
        C7339v<String> c7339v = C7339v.f30921a;
        this.f33856h = new ArrayList(AbstractC7333p.m15774d(c7339v, 10));
        C7990n c7990n = new C7990n(1);
        for (String name : C7341x.f30923a) {
            AbstractC6405j.m14278f(name, "name");
            String strM17043f = AbstractC7972b.m17043f(name, false);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c7339v, 10));
            for (String str : c7339v) {
                AbstractC6405j.m14278f(str, "<this>");
                arrayList.add(AbstractC7972b.m17043f(str, true));
            }
            c7990n.mo2546I(strM17043f, arrayList);
        }
        this.f33857i = c7990n;
        this.f33858j = new C0998f(c7990n);
    }

    /* JADX INFO: renamed from: a */
    public final void m17045a() {
        if (this.f33850b.length() <= 0 && !AbstractC6405j.m14274b(this.f33849a.f33865a, "file")) {
            C7983g0 c7983g0 = f33848k;
            this.f33850b = c7983g0.f33875b;
            C7977d0 c7977d0 = this.f33849a;
            C7977d0 c7977d1 = C7977d0.f33863c;
            if (AbstractC6405j.m14274b(c7977d0, C7977d0.f33863c)) {
                this.f33849a = c7983g0.f33874a;
            }
            if (this.f33851c == 0) {
                this.f33851c = c7983g0.f33876c;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7983g0 m17046b() {
        m17045a();
        C7977d0 c7977d0 = this.f33849a;
        String str = this.f33850b;
        int i11 = this.f33851c;
        List list = this.f33856h;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7972b.m17041d((String) it.next()));
        }
        InterfaceC8001y interfaceC8001yM20981a = AbstractC11702e0.m20981a((InterfaceC8002z) this.f33858j.f4149c);
        String strM17042e = AbstractC7972b.m17042e(this.f33855g, 0, 0, 15);
        String str2 = this.f33853e;
        String strM17041d = str2 != null ? AbstractC7972b.m17041d(str2) : null;
        String str3 = this.f33854f;
        String strM17041d2 = str3 != null ? AbstractC7972b.m17041d(str3) : null;
        boolean z9 = this.f33852d;
        m17045a();
        StringBuilder sb2 = new StringBuilder(256);
        AbstractC11666b0.m20953a(this, sb2);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "appendTo(StringBuilder(256)).toString()");
        return new C7983g0(c7977d0, str, i11, arrayList, interfaceC8001yM20981a, strM17042e, strM17041d, strM17041d2, z9, string);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(256);
        AbstractC11666b0.m20953a(this, sb2);
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "appendTo(StringBuilder(256)).toString()");
        return string;
    }
}
