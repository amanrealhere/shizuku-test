package bd;

import android.text.TextUtils;
import android.util.Log;
import h00.InterfaceC5242i;
import java.util.function.Supplier;
import java.util.logging.Logger;
import p004a3.AbstractC0073a;
import p324nn.AbstractC7566d;
import p336o4.C7812s;
import p336o4.InterfaceC7806m;
import p403qr.C8657q;
import p610zc.C13111o;

/* JADX INFO: renamed from: bd.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1106b implements InterfaceC1119o, InterfaceC5242i, InterfaceC7806m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4933a;

    /* JADX INFO: renamed from: b */
    public final String f4934b;

    public /* synthetic */ C1106b(String str, int i11) {
        this.f4933a = i11;
        this.f4934b = str;
    }

    @Override // h00.InterfaceC5242i
    /* JADX INFO: renamed from: a */
    public String mo2767a() {
        return this.f4934b;
    }

    @Override // bd.InterfaceC1119o
    /* JADX INFO: renamed from: b */
    public Object mo571b() {
        throw new C13111o(this.f4934b);
    }

    /* JADX INFO: renamed from: c */
    public void m2768c(Supplier supplier) {
        if (AbstractC7566d.f31663a) {
            Log.d(this.f4934b, (String) supplier.get());
        }
    }

    @Override // p336o4.InterfaceC7806m
    /* JADX INFO: renamed from: d */
    public boolean mo2769d(CharSequence charSequence, int i11, int i12, C7812s c7812s) {
        if (!TextUtils.equals(charSequence.subSequence(i11, i12), this.f4934b)) {
            return true;
        }
        c7812s.f32625c = (c7812s.f32625c & 3) | 4;
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m2770e(String str) {
        if (str != null) {
            Log.i(this.f4934b, str);
        }
    }

    @Override // p336o4.InterfaceC7806m
    public Object getResult() {
        return this;
    }

    public String toString() {
        switch (this.f4933a) {
            case 4:
                return this.f4934b;
            case 5:
                return this.f4934b;
            default:
                return super.toString();
        }
    }

    public C1106b(String str) {
        this.f4933a = 2;
        StringBuilder sb2 = new StringBuilder("[SCSPSDK][");
        Object obj = AbstractC7566d.f31664b.f21324b;
        this.f4934b = AbstractC0073a.m167s(sb2, str, "]");
    }

    public C1106b() {
        this.f4933a = 4;
        Logger logger = C8657q.f36422c;
        this.f4934b = "opencensus-trace-span-key";
    }
}
