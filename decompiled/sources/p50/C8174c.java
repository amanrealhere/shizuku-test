package p50;

import java.util.Arrays;
import l50.InterfaceC6619b;
import o50.C7831m;
import o50.EnumC7827i;
import o50.InterfaceC7828j;
import o50.InterfaceC7830l;
import p036bq.C1192c;
import p522w9.AbstractC11135jf;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: p50.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8174c implements InterfaceC7830l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6619b f34545a;

    public C8174c(InterfaceC6619b interfaceC6619b) {
        this.f34545a = interfaceC6619b;
    }

    @Override // l50.InterfaceC6618a
    public final Object apply(Object obj) {
        C7831m c7831m = (C7831m) obj;
        AbstractC11135jf.m20433b(c7831m, "Op cannot apply on null image.");
        AbstractC8519b abstractC8519bApply = this.f34545a.apply(c7831m.m16562a());
        InterfaceC7828j interfaceC7828j = c7831m.f32641b;
        if (interfaceC7828j == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        EnumC7827i enumC7827iMo2883o = interfaceC7828j.mo2883o();
        C7831m c7831m2 = new C7831m(abstractC8519bApply.mo17624h());
        EnumC7827i enumC7827i = EnumC7827i.RGB;
        AbstractC11135jf.m20432a("Only ColorSpaceType.RGB and ColorSpaceType.GRAYSCALE are supported. Use `load(TensorBuffer, ImageProperties)` for other color space types.", enumC7827iMo2883o == enumC7827i || enumC7827iMo2883o == EnumC7827i.GRAYSCALE);
        AbstractC11135jf.m20432a("Only ColorSpaceType.RGB and ColorSpaceType.GRAYSCALE are supported. Use `create(TensorBuffer, ImageProperties)` for other color space types.", enumC7827iMo2883o == enumC7827i || enumC7827iMo2883o == EnumC7827i.GRAYSCALE);
        abstractC8519bApply.m17622b();
        int[] iArr = abstractC8519bApply.f36096b;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        enumC7827iMo2883o.m16560d("getHeight()");
        enumC7827iMo2883o.m16561e(iArrCopyOf);
        int i11 = enumC7827iMo2883o.mo16553h(iArrCopyOf)[1];
        abstractC8519bApply.m17622b();
        int[] iArr2 = abstractC8519bApply.f36096b;
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        enumC7827iMo2883o.m16560d("getWidth()");
        enumC7827iMo2883o.m16561e(iArrCopyOf2);
        c7831m2.f32641b = new C1192c(abstractC8519bApply, enumC7827iMo2883o, i11, enumC7827iMo2883o.mo16553h(iArrCopyOf2)[2]);
        return c7831m2;
    }
}
