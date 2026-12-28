package p299m1;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p312n1.AbstractC7440c;
import p312n1.C7442e;
import p312n1.C7454q;
import p312n1.C7455r;
import p312n1.C7456s;
import p312n1.C7457t;
import p312n1.InterfaceC7447j;

/* JADX INFO: renamed from: m1.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7067s {
    /* JADX INFO: renamed from: a */
    public static final ColorSpace m15315a(AbstractC7440c abstractC7440c) {
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31144c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31156o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31157p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31154m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31149h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31148g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31159r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31158q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31150i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31151j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31146e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31147f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31145d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31152k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31155n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (AbstractC6405j.m14274b(abstractC7440c, C7442e.f31153l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC7440c instanceof C7455r)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C7455r c7455r = (C7455r) abstractC7440c;
        float[] fArrM15986a = c7455r.f31190d.m15986a();
        C7456s c7456s = c7455r.f31193g;
        ColorSpace.Rgb.TransferParameters transferParameters = c7456s != null ? new ColorSpace.Rgb.TransferParameters(c7456s.f31205b, c7456s.f31206c, c7456s.f31207d, c7456s.f31208e, c7456s.f31209f, c7456s.f31210g, c7456s.f31204a) : null;
        if (transferParameters != null) {
            return new ColorSpace.Rgb(abstractC7440c.f31138a, c7455r.f31194h, fArrM15986a, transferParameters);
        }
        String str = abstractC7440c.f31138a;
        float[] fArr = c7455r.f31194h;
        final C7454q c7454q = c7455r.f31198l;
        final int i11 = 0;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: m1.q
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                int i12 = i11;
                Function1 function1 = c7454q;
                switch (i12) {
                    case 0:
                        break;
                }
                return ((Number) function1.invoke(Double.valueOf(d11))).doubleValue();
            }
        };
        final C7454q c7454q2 = c7455r.f31201o;
        final int i12 = 1;
        return new ColorSpace.Rgb(str, fArr, fArrM15986a, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: m1.q
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                int i13 = i12;
                Function1 function1 = c7454q2;
                switch (i13) {
                    case 0:
                        break;
                }
                return ((Number) function1.invoke(Double.valueOf(d11))).doubleValue();
            }
        }, c7455r.f31191e, c7455r.f31192f);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC7440c m15316b(final ColorSpace colorSpace) {
        C7457t c7457t;
        int id2 = colorSpace.getId();
        if (id2 == ColorSpace.Named.SRGB.ordinal()) {
            return C7442e.f31144c;
        }
        if (id2 == ColorSpace.Named.ACES.ordinal()) {
            return C7442e.f31156o;
        }
        if (id2 == ColorSpace.Named.ACESCG.ordinal()) {
            return C7442e.f31157p;
        }
        if (id2 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C7442e.f31154m;
        }
        if (id2 == ColorSpace.Named.BT2020.ordinal()) {
            return C7442e.f31149h;
        }
        if (id2 == ColorSpace.Named.BT709.ordinal()) {
            return C7442e.f31148g;
        }
        if (id2 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C7442e.f31159r;
        }
        if (id2 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C7442e.f31158q;
        }
        if (id2 == ColorSpace.Named.DCI_P3.ordinal()) {
            return C7442e.f31150i;
        }
        if (id2 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C7442e.f31151j;
        }
        if (id2 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C7442e.f31146e;
        }
        if (id2 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C7442e.f31147f;
        }
        if (id2 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C7442e.f31145d;
        }
        if (id2 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C7442e.f31152k;
        }
        if (id2 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C7442e.f31155n;
        }
        if (id2 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C7442e.f31153l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return C7442e.f31144c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f11 = rgb.getWhitePoint()[0];
            float f12 = rgb.getWhitePoint()[1];
            float f13 = f11 + f12 + rgb.getWhitePoint()[2];
            c7457t = new C7457t(f11 / f13, f12 / f13);
        } else {
            c7457t = new C7457t(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        C7457t c7457t2 = c7457t;
        C7456s c7456s = transferParameters != null ? new C7456s(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i11 = 0;
        InterfaceC7447j interfaceC7447j = new InterfaceC7447j() { // from class: m1.r
            @Override // p312n1.InterfaceC7447j
            /* JADX INFO: renamed from: g */
            public final double mo15314g(double d11) {
                int i12 = i11;
                ColorSpace colorSpace2 = colorSpace;
                switch (i12) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace2).getOetf().applyAsDouble(d11);
                    default:
                        return ((ColorSpace.Rgb) colorSpace2).getEotf().applyAsDouble(d11);
                }
            }
        };
        final int i12 = 1;
        return new C7455r(name, primaries, c7457t2, transform, interfaceC7447j, new InterfaceC7447j() { // from class: m1.r
            @Override // p312n1.InterfaceC7447j
            /* JADX INFO: renamed from: g */
            public final double mo15314g(double d11) {
                int i13 = i12;
                ColorSpace colorSpace2 = colorSpace;
                switch (i13) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace2).getOetf().applyAsDouble(d11);
                    default:
                        return ((ColorSpace.Rgb) colorSpace2).getEotf().applyAsDouble(d11);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), c7456s, rgb.getId());
    }
}
