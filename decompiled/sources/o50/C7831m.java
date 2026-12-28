package o50;

import org.tensorflow.lite.EnumC7962a;
import p522w9.AbstractC11135jf;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: o50.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C7831m {

    /* JADX INFO: renamed from: a */
    public final EnumC7962a f32640a;

    /* JADX INFO: renamed from: b */
    public InterfaceC7828j f32641b = null;

    public C7831m(EnumC7962a enumC7962a) {
        AbstractC11135jf.m20432a("Illegal data type for TensorImage: Only FLOAT32 and UINT8 are accepted", enumC7962a == EnumC7962a.UINT8 || enumC7962a == EnumC7962a.FLOAT32);
        this.f32640a = enumC7962a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC8519b m16562a() {
        InterfaceC7828j interfaceC7828j = this.f32641b;
        if (interfaceC7828j != null) {
            return interfaceC7828j.mo2878f(this.f32640a);
        }
        throw new IllegalStateException("No image has been loaded yet.");
    }
}
