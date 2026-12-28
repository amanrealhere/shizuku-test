package p206i0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.InterfaceC0037j0;
import p108e0.EnumC4118i0;
import p180h0.C5222v;
import p450t0.C9691x0;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: i0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5551d0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25442b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5557g0 f25443c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5551d0(C5557g0 c5557g0, int i11) {
        super(0);
        this.f25442b = i11;
        this.f25443c = c5557g0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long jM21909a;
        switch (this.f25442b) {
            case 0:
                C5557g0 c5557g0 = this.f25443c;
                C5222v c5222v = c5557g0.f25453V1.f24297a;
                if (c5222v.m12682c().f24357n == EnumC4118i0.Vertical) {
                    InterfaceC0037j0 interfaceC0037j0 = c5222v.m12682c().f24360q;
                    jM21909a = AbstractC12396fa.m21909a(interfaceC0037j0.getWidth(), interfaceC0037j0.getHeight()) & SeslTokenColorPrimitives.basic_token_gray_white;
                } else {
                    InterfaceC0037j0 interfaceC0037j1 = c5222v.m12682c().f24360q;
                    jM21909a = AbstractC12396fa.m21909a(interfaceC0037j1.getWidth(), interfaceC0037j1.getHeight()) >> 32;
                }
                int i11 = (int) jM21909a;
                C5222v c5222v2 = c5557g0.f25453V1.f24297a;
                return Float.valueOf(i11 - ((-c5222v2.m12682c().f24354k) + c5222v2.m12682c().f24358o));
            case 1:
                C5222v c5222v3 = this.f25443c.f25453V1.f24297a;
                return Float.valueOf((((C9691x0) c5222v3.f24399d.f23660d).m18965d() * 500) + ((C9691x0) c5222v3.f24399d.f23658b).m18965d());
            default:
                C5222v c5222v4 = this.f25443c.f25453V1.f24297a;
                int iM18965d = ((C9691x0) c5222v4.f24399d.f23660d).m18965d();
                int iM18965d2 = ((C9691x0) c5222v4.f24399d.f23658b).m18965d();
                return Float.valueOf(c5222v4.mo10868l() ? (iM18965d * 500) + iM18965d2 + 100 : (iM18965d * 500) + iM18965d2);
        }
    }
}
