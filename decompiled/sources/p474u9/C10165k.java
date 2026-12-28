package p474u9;

import p476uc.C10367b;
import p476uc.C10368c;
import p476uc.InterfaceC10370e;
import p476uc.InterfaceC10372g;
import p522w9.C11253q0;
import p545x9.C11713f;
import p578y9.C12404g0;

/* JADX INFO: renamed from: u9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10165k implements InterfaceC10372g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41228a;

    /* JADX INFO: renamed from: b */
    public boolean f41229b = false;

    /* JADX INFO: renamed from: c */
    public boolean f41230c = false;

    /* JADX INFO: renamed from: d */
    public C10368c f41231d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC10370e f41232e;

    public /* synthetic */ C10165k(InterfaceC10370e interfaceC10370e, int i11) {
        this.f41228a = i11;
        this.f41232e = interfaceC10370e;
    }

    @Override // p476uc.InterfaceC10372g
    /* JADX INFO: renamed from: c */
    public final InterfaceC10372g mo19417c(String str) {
        switch (this.f41228a) {
            case 0:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C10154j) this.f41232e).m19401c(this.f41231d, str, this.f41230c);
                return this;
            case 1:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C11253q0) this.f41232e).m20532c(this.f41231d, str, this.f41230c);
                return this;
            case 2:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C11713f) this.f41232e).m20988c(this.f41231d, str, this.f41230c);
                return this;
            default:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C12404g0) this.f41232e).m21920c(this.f41231d, str, this.f41230c);
                return this;
        }
    }

    @Override // p476uc.InterfaceC10372g
    /* JADX INFO: renamed from: d */
    public final InterfaceC10372g mo19418d(boolean z9) {
        switch (this.f41228a) {
            case 0:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C10154j) this.f41232e).m19402d(this.f41231d, z9 ? 1 : 0, this.f41230c);
                return this;
            case 1:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C11253q0) this.f41232e).m20533d(this.f41231d, z9 ? 1 : 0, this.f41230c);
                return this;
            case 2:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C11713f) this.f41232e).m20989d(this.f41231d, z9 ? 1 : 0, this.f41230c);
                return this;
            default:
                if (this.f41229b) {
                    throw new C10367b("Cannot encode a second value in the ValueEncoderContext");
                }
                this.f41229b = true;
                ((C12404g0) this.f41232e).m21921d(this.f41231d, z9 ? 1 : 0, this.f41230c);
                return this;
        }
    }
}
