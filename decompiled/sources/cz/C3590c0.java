package cz;

import com.samsung.android.sivs.p073ai.sdkcommon.tts.TextToSpeechConst;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import nc.C7528h;
import nc.C7529i;
import nc.C7537q;
import nc.C7538r;
import nc.InterfaceC7525e;
import p199hs.InterfaceC5462g;
import p342oc.C7862j;
import p403qr.C8606a;
import p403qr.C8672v;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: cz.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3590c0 implements InterfaceC5462g, InterfaceC7525e {

    /* JADX INFO: renamed from: a */
    public int f19437a;

    /* JADX INFO: renamed from: b */
    public int f19438b;

    /* JADX INFO: renamed from: c */
    public Object f19439c;

    public C3590c0(InterfaceC5462g interfaceC5462g) {
        this.f19437a = TextToSpeechConst.MAX_SPEECH_INPUT;
        this.f19438b = 3000;
        this.f19439c = interfaceC5462g;
    }

    /* JADX INFO: renamed from: a */
    public C8606a m10822a() {
        return ((C8672v) ((List) this.f19439c).get(this.f19437a)).f36470b;
    }

    /* JADX INFO: renamed from: b */
    public void m10823b() {
        this.f19437a = 0;
        this.f19438b = 0;
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: d */
    public void mo2247d(C7529i c7529i) {
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: e */
    public void mo2249e(C7537q c7537q) {
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: h */
    public void mo2254h(C7528h c7528h) {
        if (c7528h.f31427a.f31440a == 3) {
            int i11 = ((C7862j) c7528h.f31418e).f32734a;
            boolean[] zArr = (boolean[]) this.f19439c;
            zArr[0] = zArr[0] && (this.f19437a - this.f19438b) + i11 == c7528h.f31429c.f31435a;
        }
    }

    @Override // nc.InterfaceC7525e
    /* JADX INFO: renamed from: l */
    public void mo2262l(C7538r c7538r) {
    }

    @Override // p199hs.InterfaceC5462g
    /* JADX INFO: renamed from: m */
    public void mo4964m(String message) {
        int i11;
        AbstractC6405j.m14278f(message, "message");
        InterfaceC5462g interfaceC5462g = (InterfaceC5462g) this.f19439c;
        int i12 = this.f19437a;
        while (message.length() > i12) {
            String strSubstring = message.substring(0, i12);
            AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            int iM21651F = AbstractC12165o.m21651F(strSubstring, '\n', 0, 6);
            if (iM21651F >= this.f19438b) {
                strSubstring = strSubstring.substring(0, iM21651F);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                i11 = iM21651F + 1;
            } else {
                i11 = i12;
            }
            interfaceC5462g.mo4964m(strSubstring);
            message = message.substring(i11);
            AbstractC6405j.m14277e(message, "this as java.lang.String).substring(startIndex)");
        }
        interfaceC5462g.mo4964m(message);
    }

    public C3590c0(int i11) {
        switch (i11) {
            case 4:
                this.f19439c = new C3590c0[256];
                this.f19437a = 0;
                this.f19438b = 0;
                break;
            default:
                this.f19439c = new C3590c0[256];
                this.f19437a = 0;
                this.f19438b = 0;
                break;
        }
    }

    public C3590c0(int i11, int i12, int i13) {
        switch (i13) {
            case 4:
                this.f19439c = null;
                this.f19437a = i11;
                int i14 = i12 & 7;
                this.f19438b = i14 == 0 ? 8 : i14;
                break;
            default:
                this.f19439c = null;
                this.f19437a = i11;
                int i15 = i12 & 7;
                this.f19438b = i15 == 0 ? 8 : i15;
                break;
        }
    }
}
