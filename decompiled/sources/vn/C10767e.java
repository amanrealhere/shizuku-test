package vn;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.regex.Pattern;
import p227iz.AbstractC5901b;
import p227iz.C5903d;
import p227iz.InterfaceC5907h;
import p513vy.AbstractC10855c;
import p513vy.AbstractC10860e0;
import p513vy.C10884w;
import tn.C9811b;

/* JADX INFO: renamed from: vn.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10767e extends AbstractC10860e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f42945a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f42946b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FileInputStream f42947c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f42948d;

    public C10767e(C9811b c9811b, String str, long j11, FileInputStream fileInputStream, boolean z9) {
        this.f42945a = str;
        this.f42946b = j11;
        this.f42947c = fileInputStream;
        this.f42948d = z9;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: a */
    public final long mo18140a() {
        return this.f42946b;
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: d */
    public final C10884w mo13987d() {
        Pattern pattern = C10884w.f43341d;
        return AbstractC10855c.m20240f(this.f42945a);
    }

    @Override // p513vy.AbstractC10860e0
    /* JADX INFO: renamed from: e */
    public final void mo13988e(InterfaceC5907h interfaceC5907h) throws IOException {
        FileInputStream fileInputStream = this.f42947c;
        C5903d c5903dM13498h = AbstractC5901b.m13498h(fileInputStream);
        long j11 = this.f42946b;
        while (j11 > 0) {
            long jMo2962O = c5903dM13498h.mo2962O(interfaceC5907h.mo13525b(), 32768L);
            if (jMo2962O == -1) {
                break;
            }
            interfaceC5907h.flush();
            j11 -= jMo2962O;
        }
        if (this.f42948d) {
            fileInputStream.close();
        }
    }
}
