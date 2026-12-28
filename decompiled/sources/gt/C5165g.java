package gt;

import h00.EnumC5244j;
import h00.InterfaceC5238g;
import h00.InterfaceC5242i;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: gt.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5165g implements InterfaceC5242i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24160a;

    /* JADX INFO: renamed from: b */
    public final String f24161b;

    public C5165g(InterfaceC5238g interfaceC5238g, String str) {
        this.f24160a = 1;
        this.f24161b = str;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
    }

    @Override // h00.InterfaceC5242i
    /* JADX INFO: renamed from: a */
    public String mo2767a() {
        return this.f24161b;
    }

    public String toString() {
        switch (this.f24160a) {
            case 0:
                return AbstractC0073a.m167s(new StringBuilder("Phase('"), this.f24161b, "')");
            case 1:
            default:
                return super.toString();
            case 2:
                return this.f24161b;
        }
    }

    public /* synthetic */ C5165g(String str, int i11) {
        this.f24160a = i11;
        this.f24161b = str;
    }
}
