package p262kc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.BitSet;
import nc.C7531k;
import nc.C7532l;
import p240jc.AbstractC6130g;
import p240jc.AbstractC6134k;
import p240jc.C6129f;
import p240jc.C6144u;
import p240jc.C6145v;
import p342oc.AbstractC7853a;
import p342oc.AbstractC7865m;
import p342oc.AbstractC7866n;
import p342oc.C7860h;
import p342oc.C7869q;
import p342oc.C7872t;
import p342oc.C7873u;
import p373pc.C8218c;
import p392qc.C8561b;
import p522w9.AbstractC11374wb;

/* JADX INFO: renamed from: kc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6357a extends AbstractC11374wb {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28060a;

    /* JADX INFO: renamed from: b */
    public static final C6357a f28035b = new C6357a(0);

    /* JADX INFO: renamed from: c */
    public static final C6357a f28036c = new C6357a(1);

    /* JADX INFO: renamed from: d */
    public static final C6357a f28037d = new C6357a(2);

    /* JADX INFO: renamed from: e */
    public static final C6357a f28038e = new C6357a(3);

    /* JADX INFO: renamed from: f */
    public static final C6357a f28039f = new C6357a(4);

    /* JADX INFO: renamed from: g */
    public static final C6357a f28040g = new C6357a(5);

    /* JADX INFO: renamed from: h */
    public static final C6357a f28041h = new C6357a(6);

    /* JADX INFO: renamed from: i */
    public static final C6357a f28042i = new C6357a(7);

    /* JADX INFO: renamed from: j */
    public static final C6357a f28043j = new C6357a(8);

    /* JADX INFO: renamed from: k */
    public static final C6357a f28044k = new C6357a(9);

    /* JADX INFO: renamed from: l */
    public static final C6357a f28045l = new C6357a(10);

    /* JADX INFO: renamed from: m */
    public static final C6357a f28046m = new C6357a(11);

    /* JADX INFO: renamed from: n */
    public static final C6357a f28047n = new C6357a(12);

    /* JADX INFO: renamed from: o */
    public static final C6357a f28048o = new C6357a(13);

    /* JADX INFO: renamed from: p */
    public static final C6357a f28049p = new C6357a(14);

    /* JADX INFO: renamed from: q */
    public static final C6357a f28050q = new C6357a(15);

    /* JADX INFO: renamed from: r */
    public static final C6357a f28051r = new C6357a(16);

    /* JADX INFO: renamed from: s */
    public static final C6357a f28052s = new C6357a(17);

    /* JADX INFO: renamed from: t */
    public static final C6357a f28053t = new C6357a(18);

    /* JADX INFO: renamed from: u */
    public static final C6357a f28054u = new C6357a(19);

    /* JADX INFO: renamed from: v */
    public static final C6357a f28055v = new C6357a(20);

    /* JADX INFO: renamed from: w */
    public static final C6357a f28056w = new C6357a(21);

    /* JADX INFO: renamed from: x */
    public static final C6357a f28057x = new C6357a(22);

    /* JADX INFO: renamed from: y */
    public static final C6357a f28058y = new C6357a(23);

    /* JADX INFO: renamed from: z */
    public static final C6357a f28059z = new C6357a(24);

    /* JADX INFO: renamed from: A */
    public static final C6357a f28033A = new C6357a(25);

    /* JADX INFO: renamed from: B */
    public static final C6357a f28034B = new C6357a(26);

    public /* synthetic */ C6357a(int i11) {
        this.f28060a = i11;
    }

    /* JADX INFO: renamed from: w */
    public static C7532l m14212w(C7532l c7532l) {
        int iM14213x = m14213x(c7532l);
        int length = c7532l.f36185b.length;
        if (iM14213x == length) {
            return c7532l;
        }
        C7532l c7532l2 = new C7532l(iM14213x);
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            C7531k c7531k = (C7531k) c7532l.m17672d(i12);
            c7532l2.m17673e(i11, c7531k);
            if (c7531k.m16058c() == 2) {
                c7532l2.m17673e(i11 + 1, C7531k.m16056d(c7531k.f31435a + 1, C8218c.f34695V1));
                i11 += 2;
            } else {
                i11++;
            }
        }
        c7532l2.f36196a = false;
        return c7532l2;
    }

    /* JADX INFO: renamed from: x */
    public static int m14213x(C7532l c7532l) {
        int length = c7532l.f36185b.length;
        if (length > 5) {
            return -1;
        }
        int iM16058c = 0;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = (C7531k) c7532l.m17672d(i11);
            iM16058c += c7531k.m16058c();
            if (!AbstractC11374wb.m20630t((c7531k.m16058c() + c7531k.f31435a) - 1)) {
                return -1;
            }
        }
        if (iM16058c <= 5) {
            return iM16058c;
        }
        return -1;
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: b */
    public boolean mo14214b(C6145v c6145v) {
        switch (this.f28060a) {
            case 0:
                int iM13921l = c6145v.m13921l();
                return iM13921l != 0 && ((byte) iM13921l) == iM13921l;
            case 5:
                int iM13921l2 = c6145v.m13921l();
                return iM13921l2 != 0 && ((short) iM13921l2) == iM13921l2;
            case 9:
                int iM13921l3 = c6145v.m13921l();
                return iM13921l3 != 0 && ((short) iM13921l3) == iM13921l3;
            case 13:
                int iM13921l4 = c6145v.m13921l();
                return iM13921l4 != 0 && ((short) iM13921l4) == iM13921l4;
            case 18:
                return true;
            default:
                return super.mo14214b(c6145v);
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: d */
    public final int mo14215d() {
        switch (this.f28060a) {
            case 0:
                return 1;
            case 1:
                return 1;
            case 2:
                return 1;
            case 3:
                return 1;
            case 4:
                return 1;
            case 5:
                return 2;
            case 6:
                return 2;
            case 7:
                return 2;
            case 8:
                return 2;
            case 9:
                return 2;
            case 10:
                return 2;
            case 11:
                return 2;
            case 12:
                return 2;
            case 13:
                return 2;
            case 14:
                return 2;
            case 15:
                return 2;
            case 16:
                return 3;
            case 17:
                return 3;
            case 18:
                return 3;
            case 19:
                return 3;
            case 20:
                return 3;
            case 21:
                return 3;
            case 22:
                return 4;
            case 23:
                return 5;
            case 24:
                return 5;
            case 25:
                return 5;
            default:
                throw new RuntimeException("unsupported");
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: f */
    public BitSet mo14216f(AbstractC6130g abstractC6130g) {
        switch (this.f28060a) {
            case 2:
                C7532l c7532l = abstractC6130g.f27252d;
                BitSet bitSet = new BitSet(1);
                bitSet.set(0, AbstractC11374wb.m20630t(((C7531k) c7532l.m17672d(0)).f31435a));
                return bitSet;
            case 3:
                C7532l c7532l2 = abstractC6130g.f27252d;
                BitSet bitSet2 = new BitSet(1);
                bitSet2.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l2.m17672d(0)).f31435a));
                return bitSet2;
            case 4:
                C7532l c7532l3 = abstractC6130g.f27252d;
                BitSet bitSet3 = new BitSet(2);
                bitSet3.set(0, AbstractC11374wb.m20630t(((C7531k) c7532l3.m17672d(0)).f31435a));
                bitSet3.set(1, AbstractC11374wb.m20630t(((C7531k) c7532l3.m17672d(1)).f31435a));
                return bitSet3;
            case 5:
            case 21:
            default:
                return super.mo14216f(abstractC6130g);
            case 6:
                C7532l c7532l4 = abstractC6130g.f27252d;
                int length = c7532l4.f36185b.length;
                BitSet bitSet4 = new BitSet(length);
                boolean zM20629s = AbstractC11374wb.m20629s(((C7531k) c7532l4.m17672d(0)).f31435a);
                if (length == 1) {
                    bitSet4.set(0, zM20629s);
                } else if (((C7531k) c7532l4.m17672d(0)).f31435a == ((C7531k) c7532l4.m17672d(1)).f31435a) {
                    bitSet4.set(0, zM20629s);
                    bitSet4.set(1, zM20629s);
                }
                return bitSet4;
            case 7:
                C7532l c7532l5 = abstractC6130g.f27252d;
                BitSet bitSet5 = new BitSet(1);
                bitSet5.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l5.m17672d(0)).f31435a));
                return bitSet5;
            case 8:
                C7532l c7532l6 = abstractC6130g.f27252d;
                BitSet bitSet6 = new BitSet(1);
                bitSet6.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l6.m17672d(0)).f31435a));
                return bitSet6;
            case 9:
                C7532l c7532l7 = abstractC6130g.f27252d;
                BitSet bitSet7 = new BitSet(1);
                bitSet7.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l7.m17672d(0)).f31435a));
                return bitSet7;
            case 10:
                C7532l c7532l8 = abstractC6130g.f27252d;
                BitSet bitSet8 = new BitSet(2);
                bitSet8.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l8.m17672d(0)).f31435a));
                bitSet8.set(1, AbstractC11374wb.m20629s(((C7531k) c7532l8.m17672d(1)).f31435a));
                return bitSet8;
            case 11:
                C7532l c7532l9 = abstractC6130g.f27252d;
                BitSet bitSet9 = new BitSet(2);
                bitSet9.set(0, AbstractC11374wb.m20630t(((C7531k) c7532l9.m17672d(0)).f31435a));
                bitSet9.set(1, AbstractC11374wb.m20630t(((C7531k) c7532l9.m17672d(1)).f31435a));
                return bitSet9;
            case 12:
                C7532l c7532l10 = abstractC6130g.f27252d;
                BitSet bitSet10 = new BitSet(2);
                bitSet10.set(0, AbstractC11374wb.m20630t(((C7531k) c7532l10.m17672d(0)).f31435a));
                bitSet10.set(1, AbstractC11374wb.m20630t(((C7531k) c7532l10.m17672d(1)).f31435a));
                return bitSet10;
            case 13:
                C7532l c7532l11 = abstractC6130g.f27252d;
                BitSet bitSet11 = new BitSet(2);
                bitSet11.set(0, AbstractC11374wb.m20630t(((C7531k) c7532l11.m17672d(0)).f31435a));
                bitSet11.set(1, AbstractC11374wb.m20630t(((C7531k) c7532l11.m17672d(1)).f31435a));
                return bitSet11;
            case 14:
                C7532l c7532l12 = abstractC6130g.f27252d;
                BitSet bitSet12 = new BitSet(2);
                bitSet12.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l12.m17672d(0)).f31435a));
                bitSet12.set(1, AbstractC11374wb.m20631u(((C7531k) c7532l12.m17672d(1)).f31435a));
                return bitSet12;
            case 15:
                C7532l c7532l13 = abstractC6130g.f27252d;
                BitSet bitSet13 = new BitSet(3);
                bitSet13.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(0)).f31435a));
                bitSet13.set(1, AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(1)).f31435a));
                bitSet13.set(2, AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(2)).f31435a));
                return bitSet13;
            case 16:
                C7532l c7532l14 = abstractC6130g.f27252d;
                int length2 = c7532l14.f36185b.length;
                BitSet bitSet14 = new BitSet(length2);
                boolean zM20629s2 = AbstractC11374wb.m20629s(((C7531k) c7532l14.m17672d(0)).f31435a);
                if (length2 == 1) {
                    bitSet14.set(0, zM20629s2);
                } else if (((C7531k) c7532l14.m17672d(0)).f31435a == ((C7531k) c7532l14.m17672d(1)).f31435a) {
                    bitSet14.set(0, zM20629s2);
                    bitSet14.set(1, zM20629s2);
                }
                return bitSet14;
            case 17:
                C7532l c7532l15 = abstractC6130g.f27252d;
                BitSet bitSet15 = new BitSet(1);
                bitSet15.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l15.m17672d(0)).f31435a));
                return bitSet15;
            case 18:
                C7532l c7532l16 = abstractC6130g.f27252d;
                BitSet bitSet16 = new BitSet(1);
                bitSet16.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l16.m17672d(0)).f31435a));
                return bitSet16;
            case 19:
                C7532l c7532l17 = abstractC6130g.f27252d;
                BitSet bitSet17 = new BitSet(2);
                bitSet17.set(0, AbstractC11374wb.m20631u(((C7531k) c7532l17.m17672d(0)).f31435a));
                bitSet17.set(1, AbstractC11374wb.m20631u(((C7531k) c7532l17.m17672d(1)).f31435a));
                return bitSet17;
            case 20:
                C7532l c7532l18 = abstractC6130g.f27252d;
                int length3 = c7532l18.f36185b.length;
                BitSet bitSet18 = new BitSet(length3);
                for (int i11 = 0; i11 < length3; i11++) {
                    C7531k c7531k = (C7531k) c7532l18.m17672d(i11);
                    bitSet18.set(i11, AbstractC11374wb.m20630t((c7531k.m16058c() + c7531k.f31435a) - 1));
                }
                return bitSet18;
            case 22:
                C7532l c7532l19 = abstractC6130g.f27252d;
                int length4 = c7532l19.f36185b.length;
                BitSet bitSet19 = new BitSet(length4);
                boolean zM20629s3 = AbstractC11374wb.m20629s(((C7531k) c7532l19.m17672d(0)).f31435a);
                if (length4 == 1) {
                    bitSet19.set(0, zM20629s3);
                } else if (((C7531k) c7532l19.m17672d(0)).f31435a == ((C7531k) c7532l19.m17672d(1)).f31435a) {
                    bitSet19.set(0, zM20629s3);
                    bitSet19.set(1, zM20629s3);
                }
                return bitSet19;
            case 23:
                C7532l c7532l20 = abstractC6130g.f27252d;
                BitSet bitSet20 = new BitSet(1);
                bitSet20.set(0, AbstractC11374wb.m20629s(((C7531k) c7532l20.m17672d(0)).f31435a));
                return bitSet20;
            case 24:
                C7532l c7532l21 = abstractC6130g.f27252d;
                BitSet bitSet21 = new BitSet(2);
                bitSet21.set(0, AbstractC11374wb.m20631u(((C7531k) c7532l21.m17672d(0)).f31435a));
                bitSet21.set(1, AbstractC11374wb.m20631u(((C7531k) c7532l21.m17672d(1)).f31435a));
                return bitSet21;
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: i */
    public final String mo14217i(AbstractC6134k abstractC6134k) {
        switch (this.f28060a) {
            case 0:
                return AbstractC11374wb.m20618c(abstractC6134k);
            case 1:
                return "";
            case 2:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 3:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e();
            case 4:
                C7532l c7532l = abstractC6134k.f27252d;
                int length = c7532l.f36185b.length;
                return ((C7531k) c7532l.m17672d(length - 2)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l.m17672d(length - 1)).m16059e();
            case 5:
                return AbstractC11374wb.m20618c(abstractC6134k);
            case 6:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 7:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 8:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 9:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20618c(abstractC6134k);
            case 10:
                C7532l c7532l2 = abstractC6134k.f27252d;
                return ((C7531k) c7532l2.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l2.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 11:
                C7532l c7532l3 = abstractC6134k.f27252d;
                return ((C7531k) c7532l3.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l3.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 12:
                C7532l c7532l4 = abstractC6134k.f27252d;
                return ((C7531k) c7532l4.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l4.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 13:
                C7532l c7532l5 = abstractC6134k.f27252d;
                return ((C7531k) c7532l5.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l5.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20618c(abstractC6134k);
            case 14:
                C7532l c7532l6 = abstractC6134k.f27252d;
                return ((C7531k) c7532l6.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l6.m17672d(1)).m16059e();
            case 15:
                C7532l c7532l7 = abstractC6134k.f27252d;
                return ((C7531k) c7532l7.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l7.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l7.m17672d(2)).m16059e();
            case 16:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 17:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 18:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20618c(abstractC6134k);
            case 19:
                C7532l c7532l8 = abstractC6134k.f27252d;
                return ((C7531k) c7532l8.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l8.m17672d(1)).m16059e();
            case 20:
                C7532l c7532lM14212w = m14212w(abstractC6134k.f27252d);
                StringBuilder sb2 = new StringBuilder();
                int length2 = c7532lM14212w.f36185b.length;
                StringBuffer stringBuffer = new StringBuffer((length2 * 5) + 2);
                stringBuffer.append('{');
                for (int i11 = 0; i11 < length2; i11++) {
                    if (i11 != 0) {
                        stringBuffer.append(ArcCommonLog.TAG_COMMA);
                    }
                    stringBuffer.append(((C7531k) c7532lM14212w.m17672d(i11)).m16059e());
                }
                stringBuffer.append('}');
                sb2.append(stringBuffer.toString());
                sb2.append(ArcCommonLog.TAG_COMMA);
                sb2.append(AbstractC11374wb.m20621h(abstractC6134k));
                return sb2.toString();
            case 21:
                return AbstractC11374wb.m20628r(abstractC6134k.f27252d) + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 22:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 23:
                return ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20624n((AbstractC7866n) ((C6129f) abstractC6134k).f27246f);
            case 24:
                C7532l c7532l9 = abstractC6134k.f27252d;
                return ((C7531k) c7532l9.m17672d(0)).m16059e() + ArcCommonLog.TAG_COMMA + ((C7531k) c7532l9.m17672d(1)).m16059e() + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            case 25:
                return AbstractC11374wb.m20628r(abstractC6134k.f27252d) + ArcCommonLog.TAG_COMMA + AbstractC11374wb.m20621h(abstractC6134k);
            default:
                throw new RuntimeException("unsupported");
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: j */
    public final String mo14218j(AbstractC6134k abstractC6134k) {
        switch (this.f28060a) {
            case 0:
                return AbstractC11374wb.m20617a(abstractC6134k);
            case 1:
                return "";
            case 2:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 4);
            case 3:
                return "";
            case 4:
                return "";
            case 5:
                return AbstractC11374wb.m20617a(abstractC6134k);
            case 6:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 7:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, ((C7531k) abstractC6134k.f27252d.m17672d(0)).m16058c() == 1 ? 32 : 64);
            case 8:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 16);
            case 9:
                return AbstractC11374wb.m20617a(abstractC6134k);
            case 10:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 8);
            case 11:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 12:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 16);
            case 13:
                return AbstractC11374wb.m20617a(abstractC6134k);
            case 14:
                return "";
            case 15:
                return "";
            case 16:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 17:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 32);
            case 18:
                return AbstractC11374wb.m20617a(abstractC6134k);
            case 19:
                return "";
            case 20:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 21:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 22:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 23:
                return AbstractC11374wb.m20623m((AbstractC7866n) ((C6129f) abstractC6134k).f27246f, 64);
            case 24:
                return AbstractC11374wb.m20620g(abstractC6134k);
            case 25:
                return AbstractC11374wb.m20620g(abstractC6134k);
            default:
                throw new RuntimeException("unsupported");
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: k */
    public final boolean mo14219k(AbstractC6130g abstractC6130g) {
        int iMo16610g;
        C7531k c7531k;
        C7531k c7531k2;
        C7531k c7531k3;
        C7531k c7531k4;
        C7531k c7531k5;
        switch (this.f28060a) {
            case 0:
                if (!(abstractC6130g instanceof C6145v) || abstractC6130g.f27252d.f36185b.length != 0) {
                    return false;
                }
                C6145v c6145v = (C6145v) abstractC6130g;
                if (c6145v.m13922m()) {
                    return mo14214b(c6145v);
                }
                return true;
            case 1:
                return (abstractC6130g instanceof C6144u) && abstractC6130g.f27252d.f36185b.length == 0;
            case 2:
                C7532l c7532l = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l.f36185b.length != 1 || !AbstractC11374wb.m20630t(((C7531k) c7532l.m17672d(0)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a = ((C6129f) abstractC6130g).f27246f;
                if (!(abstractC7853a instanceof AbstractC7866n)) {
                    return false;
                }
                AbstractC7866n abstractC7866n = (AbstractC7866n) abstractC7853a;
                return abstractC7866n.mo16609f() && (iMo16610g = abstractC7866n.mo16610g()) >= -8 && iMo16610g <= 7;
            case 3:
                C7532l c7532l2 = abstractC6130g.f27252d;
                return (abstractC6130g instanceof C6144u) && c7532l2.f36185b.length == 1 && AbstractC11374wb.m20629s(((C7531k) c7532l2.m17672d(0)).f31435a);
            case 4:
                if (!(abstractC6130g instanceof C6144u)) {
                    return false;
                }
                C7532l c7532l3 = abstractC6130g.f27252d;
                int length = c7532l3.f36185b.length;
                if (length == 2) {
                    c7531k = (C7531k) c7532l3.m17672d(0);
                    c7531k2 = (C7531k) c7532l3.m17672d(1);
                } else {
                    if (length != 3) {
                        return false;
                    }
                    c7531k = (C7531k) c7532l3.m17672d(1);
                    c7531k2 = (C7531k) c7532l3.m17672d(2);
                    if (c7531k.f31435a != ((C7531k) c7532l3.m17672d(0)).f31435a) {
                        return false;
                    }
                }
                return AbstractC11374wb.m20630t(c7531k.f31435a) && AbstractC11374wb.m20630t(c7531k2.f31435a);
            case 5:
                if (!(abstractC6130g instanceof C6145v) || abstractC6130g.f27252d.f36185b.length != 0) {
                    return false;
                }
                C6145v c6145v2 = (C6145v) abstractC6130g;
                if (c6145v2.m13922m()) {
                    return mo14214b(c6145v2);
                }
                return true;
            case 6:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C7532l c7532l4 = abstractC6130g.f27252d;
                int length2 = c7532l4.f36185b.length;
                if (length2 == 1) {
                    c7531k3 = (C7531k) c7532l4.m17672d(0);
                } else {
                    if (length2 != 2) {
                        return false;
                    }
                    c7531k3 = (C7531k) c7532l4.m17672d(0);
                    if (c7531k3.f31435a != ((C7531k) c7532l4.m17672d(1)).f31435a) {
                        return false;
                    }
                }
                if (!AbstractC11374wb.m20629s(c7531k3.f31435a)) {
                    return false;
                }
                C6129f c6129f = (C6129f) abstractC6130g;
                int iM13904l = c6129f.m13904l();
                AbstractC7853a abstractC7853a2 = c6129f.f27246f;
                if (AbstractC11374wb.m20631u(iM13904l)) {
                    return (abstractC7853a2 instanceof C7873u) || (abstractC7853a2 instanceof C7860h) || (abstractC7853a2 instanceof C7872t);
                }
                return false;
            case 7:
                C7532l c7532l5 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l5.f36185b.length != 1 || !AbstractC11374wb.m20629s(((C7531k) c7532l5.m17672d(0)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a3 = ((C6129f) abstractC6130g).f27246f;
                if (!(abstractC7853a3 instanceof AbstractC7866n)) {
                    return false;
                }
                AbstractC7866n abstractC7866n2 = (AbstractC7866n) abstractC7853a3;
                if (((C7531k) c7532l5.m17672d(0)).m16058c() == 1) {
                    if ((abstractC7866n2.mo16610g() & 65535) != 0) {
                        return false;
                    }
                } else if ((abstractC7866n2.mo16611h() & 281474976710655L) != 0) {
                    return false;
                }
                return true;
            case 8:
                C7532l c7532l6 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l6.f36185b.length != 1 || !AbstractC11374wb.m20629s(((C7531k) c7532l6.m17672d(0)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a4 = ((C6129f) abstractC6130g).f27246f;
                if (!(abstractC7853a4 instanceof AbstractC7866n)) {
                    return false;
                }
                AbstractC7866n abstractC7866n3 = (AbstractC7866n) abstractC7853a4;
                if (!abstractC7866n3.mo16609f()) {
                    return false;
                }
                int iMo16610g2 = abstractC7866n3.mo16610g();
                return ((short) iMo16610g2) == iMo16610g2;
            case 9:
                C7532l c7532l7 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6145v) || c7532l7.f36185b.length != 1 || !AbstractC11374wb.m20629s(((C7531k) c7532l7.m17672d(0)).f31435a)) {
                    return false;
                }
                C6145v c6145v3 = (C6145v) abstractC6130g;
                if (c6145v3.m13922m()) {
                    return mo14214b(c6145v3);
                }
                return true;
            case 10:
                C7532l c7532l8 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l8.f36185b.length != 2 || !AbstractC11374wb.m20629s(((C7531k) c7532l8.m17672d(0)).f31435a) || !AbstractC11374wb.m20629s(((C7531k) c7532l8.m17672d(1)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a5 = ((C6129f) abstractC6130g).f27246f;
                if (!(abstractC7853a5 instanceof AbstractC7866n)) {
                    return false;
                }
                AbstractC7866n abstractC7866n4 = (AbstractC7866n) abstractC7853a5;
                if (!abstractC7866n4.mo16609f()) {
                    return false;
                }
                int iMo16610g3 = abstractC7866n4.mo16610g();
                return ((byte) iMo16610g3) == iMo16610g3;
            case 11:
                C7532l c7532l9 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l9.f36185b.length != 2 || !AbstractC11374wb.m20630t(((C7531k) c7532l9.m17672d(0)).f31435a) || !AbstractC11374wb.m20630t(((C7531k) c7532l9.m17672d(1)).f31435a)) {
                    return false;
                }
                C6129f c6129f2 = (C6129f) abstractC6130g;
                if (!AbstractC11374wb.m20631u(c6129f2.m13904l())) {
                    return false;
                }
                AbstractC7853a abstractC7853a6 = c6129f2.f27246f;
                return (abstractC7853a6 instanceof C7873u) || (abstractC7853a6 instanceof C7860h);
            case 12:
                C7532l c7532l10 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l10.f36185b.length != 2 || !AbstractC11374wb.m20630t(((C7531k) c7532l10.m17672d(0)).f31435a) || !AbstractC11374wb.m20630t(((C7531k) c7532l10.m17672d(1)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a7 = ((C6129f) abstractC6130g).f27246f;
                if (!(abstractC7853a7 instanceof AbstractC7866n)) {
                    return false;
                }
                AbstractC7866n abstractC7866n5 = (AbstractC7866n) abstractC7853a7;
                if (!abstractC7866n5.mo16609f()) {
                    return false;
                }
                int iMo16610g4 = abstractC7866n5.mo16610g();
                return ((short) iMo16610g4) == iMo16610g4;
            case 13:
                C7532l c7532l11 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6145v) || c7532l11.f36185b.length != 2 || !AbstractC11374wb.m20630t(((C7531k) c7532l11.m17672d(0)).f31435a) || !AbstractC11374wb.m20630t(((C7531k) c7532l11.m17672d(1)).f31435a)) {
                    return false;
                }
                C6145v c6145v4 = (C6145v) abstractC6130g;
                if (c6145v4.m13922m()) {
                    return mo14214b(c6145v4);
                }
                return true;
            case 14:
                C7532l c7532l12 = abstractC6130g.f27252d;
                return (abstractC6130g instanceof C6144u) && c7532l12.f36185b.length == 2 && AbstractC11374wb.m20629s(((C7531k) c7532l12.m17672d(0)).f31435a) && AbstractC11374wb.m20631u(((C7531k) c7532l12.m17672d(1)).f31435a);
            case 15:
                C7532l c7532l13 = abstractC6130g.f27252d;
                return (abstractC6130g instanceof C6144u) && c7532l13.f36185b.length == 3 && AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(0)).f31435a) && AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(1)).f31435a) && AbstractC11374wb.m20629s(((C7531k) c7532l13.m17672d(2)).f31435a);
            case 16:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C7532l c7532l14 = abstractC6130g.f27252d;
                int length3 = c7532l14.f36185b.length;
                if (length3 == 1) {
                    c7531k4 = (C7531k) c7532l14.m17672d(0);
                } else {
                    if (length3 != 2) {
                        return false;
                    }
                    c7531k4 = (C7531k) c7532l14.m17672d(0);
                    if (c7531k4.f31435a != ((C7531k) c7532l14.m17672d(1)).f31435a) {
                        return false;
                    }
                }
                if (!AbstractC11374wb.m20629s(c7531k4.f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a8 = ((C6129f) abstractC6130g).f27246f;
                return (abstractC7853a8 instanceof C7873u) || (abstractC7853a8 instanceof C7860h) || (abstractC7853a8 instanceof C7872t);
            case 17:
                C7532l c7532l15 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l15.f36185b.length != 1 || !AbstractC11374wb.m20629s(((C7531k) c7532l15.m17672d(0)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a9 = ((C6129f) abstractC6130g).f27246f;
                if (abstractC7853a9 instanceof AbstractC7866n) {
                    return ((AbstractC7866n) abstractC7853a9).mo16609f();
                }
                return false;
            case 18:
                C7532l c7532l16 = abstractC6130g.f27252d;
                return (abstractC6130g instanceof C6145v) && c7532l16.f36185b.length == 1 && AbstractC11374wb.m20629s(((C7531k) c7532l16.m17672d(0)).f31435a);
            case 19:
                C7532l c7532l17 = abstractC6130g.f27252d;
                return (abstractC6130g instanceof C6144u) && c7532l17.f36185b.length == 2 && AbstractC11374wb.m20631u(((C7531k) c7532l17.m17672d(0)).f31435a) && AbstractC11374wb.m20631u(((C7531k) c7532l17.m17672d(1)).f31435a);
            case 20:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C6129f c6129f3 = (C6129f) abstractC6130g;
                if (!AbstractC11374wb.m20631u(c6129f3.m13904l())) {
                    return false;
                }
                AbstractC7853a abstractC7853a10 = c6129f3.f27246f;
                return ((abstractC7853a10 instanceof C7869q) || (abstractC7853a10 instanceof C7873u)) && m14213x(c6129f3.f27252d) >= 0;
            case 21:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C6129f c6129f4 = (C6129f) abstractC6130g;
                int iM13904l2 = c6129f4.m13904l();
                AbstractC7853a abstractC7853a11 = c6129f4.f27246f;
                if (!AbstractC11374wb.m20631u(iM13904l2)) {
                    return false;
                }
                if (!(abstractC7853a11 instanceof C7869q) && !(abstractC7853a11 instanceof C7873u)) {
                    return false;
                }
                C7532l c7532l18 = c6129f4.f27252d;
                Object[] objArr = c7532l18.f36185b;
                int length4 = objArr.length;
                return objArr.length == 0 || (AbstractC11374wb.m20622l(c7532l18) && AbstractC11374wb.m20631u(((C7531k) c7532l18.m17672d(0)).f31435a) && AbstractC11374wb.m20629s(c7532l18.m16063g()));
            case 22:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C7532l c7532l19 = abstractC6130g.f27252d;
                int length5 = c7532l19.f36185b.length;
                if (length5 == 1) {
                    c7531k5 = (C7531k) c7532l19.m17672d(0);
                } else {
                    if (length5 != 2) {
                        return false;
                    }
                    c7531k5 = (C7531k) c7532l19.m17672d(0);
                    if (c7531k5.f31435a != ((C7531k) c7532l19.m17672d(1)).f31435a) {
                        return false;
                    }
                }
                if (!AbstractC11374wb.m20631u(c7531k5.f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a12 = ((C6129f) abstractC6130g).f27246f;
                return (abstractC7853a12 instanceof C7873u) || (abstractC7853a12 instanceof C7860h);
            case 23:
                C7532l c7532l20 = abstractC6130g.f27252d;
                if ((abstractC6130g instanceof C6129f) && c7532l20.f36185b.length == 1 && AbstractC11374wb.m20629s(((C7531k) c7532l20.m17672d(0)).f31435a)) {
                    return ((C6129f) abstractC6130g).f27246f instanceof AbstractC7865m;
                }
                return false;
            case 24:
                C7532l c7532l21 = abstractC6130g.f27252d;
                if (!(abstractC6130g instanceof C6129f) || c7532l21.f36185b.length != 2 || !AbstractC11374wb.m20631u(((C7531k) c7532l21.m17672d(0)).f31435a) || !AbstractC11374wb.m20631u(((C7531k) c7532l21.m17672d(1)).f31435a)) {
                    return false;
                }
                AbstractC7853a abstractC7853a13 = ((C6129f) abstractC6130g).f27246f;
                return (abstractC7853a13 instanceof C7873u) || (abstractC7853a13 instanceof C7860h);
            case 25:
                if (!(abstractC6130g instanceof C6129f)) {
                    return false;
                }
                C6129f c6129f5 = (C6129f) abstractC6130g;
                AbstractC7853a abstractC7853a14 = c6129f5.f27246f;
                if (!(abstractC7853a14 instanceof C7869q) && !(abstractC7853a14 instanceof C7873u)) {
                    return false;
                }
                C7532l c7532l22 = c6129f5.f27252d;
                Object[] objArr2 = c7532l22.f36185b;
                int length6 = objArr2.length;
                return objArr2.length == 0 || (AbstractC11374wb.m20622l(c7532l22) && AbstractC11374wb.m20631u(((C7531k) c7532l22.m17672d(0)).f31435a) && AbstractC11374wb.m20631u(c7532l22.m16063g()));
            default:
                return true;
        }
    }

    @Override // p522w9.AbstractC11374wb
    /* JADX INFO: renamed from: v */
    public final void mo14220v(C8561b c8561b, AbstractC6134k abstractC6134k) {
        switch (this.f28060a) {
            case 0:
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C6145v) abstractC6134k).m13921l() & ScoverState.TYPE_NFC_SMART_COVER));
                return;
            case 1:
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, 0));
                return;
            case 2:
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(((C7531k) abstractC6134k.f27252d.m17672d(0)).f31435a, ((AbstractC7866n) ((C6129f) abstractC6134k).f27246f).mo16610g() & 15)));
                return;
            case 3:
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) abstractC6134k.f27252d.m17672d(0)).f31435a));
                return;
            case 4:
                C7532l c7532l = abstractC6134k.f27252d;
                int length = c7532l.f36185b.length;
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(((C7531k) c7532l.m17672d(length - 2)).f31435a, ((C7531k) c7532l.m17672d(length - 1)).f31435a)));
                return;
            case 5:
                int iM13921l = ((C6145v) abstractC6134k).m13921l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, 0));
                c8561b.m17667k((short) iM13921l);
                return;
            case 6:
                C7532l c7532l2 = abstractC6134k.f27252d;
                int iM13904l = ((C6129f) abstractC6134k).m13904l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l2.m17672d(0)).f31435a));
                c8561b.m17667k((short) iM13904l);
                return;
            case 7:
                C7532l c7532l3 = abstractC6134k.f27252d;
                AbstractC7866n abstractC7866n = (AbstractC7866n) ((C6129f) abstractC6134k).f27246f;
                short sMo16610g = (short) (((C7531k) c7532l3.m17672d(0)).m16058c() == 1 ? abstractC7866n.mo16610g() >>> 16 : (int) (abstractC7866n.mo16611h() >>> 48));
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l3.m17672d(0)).f31435a));
                c8561b.m17667k(sMo16610g);
                return;
            case 8:
                C7532l c7532l4 = abstractC6134k.f27252d;
                int iMo16610g = ((AbstractC7866n) ((C6129f) abstractC6134k).f27246f).mo16610g();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l4.m17672d(0)).f31435a));
                c8561b.m17667k((short) iMo16610g);
                return;
            case 9:
                C7532l c7532l5 = abstractC6134k.f27252d;
                int iM13921l2 = ((C6145v) abstractC6134k).m13921l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l5.m17672d(0)).f31435a));
                c8561b.m17667k((short) iM13921l2);
                return;
            case 10:
                C7532l c7532l6 = abstractC6134k.f27252d;
                int iMo16610g2 = ((AbstractC7866n) ((C6129f) abstractC6134k).f27246f).mo16610g();
                short sM20626p = AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l6.m17672d(0)).f31435a);
                short sM20619e = AbstractC11374wb.m20619e(((C7531k) c7532l6.m17672d(1)).f31435a, iMo16610g2 & ScoverState.TYPE_NFC_SMART_COVER);
                c8561b.m17667k(sM20626p);
                c8561b.m17667k(sM20619e);
                return;
            case 11:
                C7532l c7532l7 = abstractC6134k.f27252d;
                int iM13904l2 = ((C6129f) abstractC6134k).m13904l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(((C7531k) c7532l7.m17672d(0)).f31435a, ((C7531k) c7532l7.m17672d(1)).f31435a)));
                c8561b.m17667k((short) iM13904l2);
                return;
            case 12:
                C7532l c7532l8 = abstractC6134k.f27252d;
                int iMo16610g3 = ((AbstractC7866n) ((C6129f) abstractC6134k).f27246f).mo16610g();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(((C7531k) c7532l8.m17672d(0)).f31435a, ((C7531k) c7532l8.m17672d(1)).f31435a)));
                c8561b.m17667k((short) iMo16610g3);
                return;
            case 13:
                C7532l c7532l9 = abstractC6134k.f27252d;
                int iM13921l3 = ((C6145v) abstractC6134k).m13921l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(((C7531k) c7532l9.m17672d(0)).f31435a, ((C7531k) c7532l9.m17672d(1)).f31435a)));
                c8561b.m17667k((short) iM13921l3);
                return;
            case 14:
                C7532l c7532l10 = abstractC6134k.f27252d;
                short sM20626p2 = AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l10.m17672d(0)).f31435a);
                short s5 = (short) ((C7531k) c7532l10.m17672d(1)).f31435a;
                c8561b.m17667k(sM20626p2);
                c8561b.m17667k(s5);
                return;
            case 15:
                C7532l c7532l11 = abstractC6134k.f27252d;
                short sM20626p3 = AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l11.m17672d(0)).f31435a);
                short sM20619e2 = AbstractC11374wb.m20619e(((C7531k) c7532l11.m17672d(1)).f31435a, ((C7531k) c7532l11.m17672d(2)).f31435a);
                c8561b.m17667k(sM20626p3);
                c8561b.m17667k(sM20619e2);
                return;
            case 16:
                C7532l c7532l12 = abstractC6134k.f27252d;
                int iM13904l3 = ((C6129f) abstractC6134k).m13904l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l12.m17672d(0)).f31435a));
                c8561b.m17667k((short) iM13904l3);
                c8561b.m17667k((short) (iM13904l3 >> 16));
                return;
            case 17:
                C7532l c7532l13 = abstractC6134k.f27252d;
                int iMo16610g4 = ((AbstractC7866n) ((C6129f) abstractC6134k).f27246f).mo16610g();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l13.m17672d(0)).f31435a));
                c8561b.m17667k((short) iMo16610g4);
                c8561b.m17667k((short) (iMo16610g4 >> 16));
                return;
            case 18:
                C7532l c7532l14 = abstractC6134k.f27252d;
                int iM13921l4 = ((C6145v) abstractC6134k).m13921l();
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l14.m17672d(0)).f31435a));
                c8561b.m17667k((short) iM13921l4);
                c8561b.m17667k((short) (iM13921l4 >> 16));
                return;
            case 19:
                C7532l c7532l15 = abstractC6134k.f27252d;
                short sM20626p4 = AbstractC11374wb.m20626p(abstractC6134k, 0);
                short s6 = (short) ((C7531k) c7532l15.m17672d(0)).f31435a;
                short s11 = (short) ((C7531k) c7532l15.m17672d(1)).f31435a;
                c8561b.m17667k(sM20626p4);
                c8561b.m17667k(s6);
                c8561b.m17667k(s11);
                return;
            case 20:
                int iM13904l4 = ((C6129f) abstractC6134k).m13904l();
                C7532l c7532lM14212w = m14212w(abstractC6134k.f27252d);
                int length2 = c7532lM14212w.f36185b.length;
                int i11 = length2 > 0 ? ((C7531k) c7532lM14212w.m17672d(0)).f31435a : 0;
                int i12 = length2 > 1 ? ((C7531k) c7532lM14212w.m17672d(1)).f31435a : 0;
                int i13 = length2 > 2 ? ((C7531k) c7532lM14212w.m17672d(2)).f31435a : 0;
                int i14 = length2 > 3 ? ((C7531k) c7532lM14212w.m17672d(3)).f31435a : 0;
                short sM20626p5 = AbstractC11374wb.m20626p(abstractC6134k, AbstractC11374wb.m20625o(length2 > 4 ? ((C7531k) c7532lM14212w.m17672d(4)).f31435a : 0, length2));
                short s12 = (short) iM13904l4;
                if ((i11 & 15) != i11) {
                    throw new IllegalArgumentException("n0 out of range 0..15");
                }
                if ((i12 & 15) != i12) {
                    throw new IllegalArgumentException("n1 out of range 0..15");
                }
                if ((i13 & 15) != i13) {
                    throw new IllegalArgumentException("n2 out of range 0..15");
                }
                if ((i14 & 15) != i14) {
                    throw new IllegalArgumentException("n3 out of range 0..15");
                }
                c8561b.m17667k(sM20626p5);
                c8561b.m17667k(s12);
                c8561b.m17667k((short) ((i12 << 4) | i11 | (i13 << 8) | (i14 << 12)));
                return;
            case 21:
                C7532l c7532l16 = abstractC6134k.f27252d;
                int iM13904l5 = ((C6129f) abstractC6134k).m13904l();
                int i15 = c7532l16.f36185b.length != 0 ? ((C7531k) c7532l16.m17672d(0)).f31435a : 0;
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, c7532l16.m16063g()));
                c8561b.m17667k((short) iM13904l5);
                c8561b.m17667k((short) i15);
                return;
            case 22:
                C7532l c7532l17 = abstractC6134k.f27252d;
                int iM13904l6 = ((C6129f) abstractC6134k).m13904l();
                short sM20627q = AbstractC11374wb.m20627q(abstractC6134k);
                short s13 = (short) ((C7531k) c7532l17.m17672d(0)).f31435a;
                c8561b.m17667k(sM20627q);
                c8561b.m17667k((short) iM13904l6);
                c8561b.m17667k((short) (iM13904l6 >> 16));
                c8561b.m17667k(s13);
                return;
            case 23:
                C7532l c7532l18 = abstractC6134k.f27252d;
                long j11 = ((AbstractC7865m) ((C6129f) abstractC6134k).f27246f).f32735a;
                c8561b.m17667k(AbstractC11374wb.m20626p(abstractC6134k, ((C7531k) c7532l18.m17672d(0)).f31435a));
                c8561b.m17667k((short) j11);
                c8561b.m17667k((short) (j11 >> 16));
                c8561b.m17667k((short) (j11 >> 32));
                c8561b.m17667k((short) (j11 >> 48));
                return;
            case 24:
                C7532l c7532l19 = abstractC6134k.f27252d;
                int iM13904l7 = ((C6129f) abstractC6134k).m13904l();
                short sM20627q2 = AbstractC11374wb.m20627q(abstractC6134k);
                short s14 = (short) ((C7531k) c7532l19.m17672d(0)).f31435a;
                short s15 = (short) ((C7531k) c7532l19.m17672d(1)).f31435a;
                c8561b.m17667k(sM20627q2);
                c8561b.m17667k((short) iM13904l7);
                c8561b.m17667k((short) (iM13904l7 >> 16));
                c8561b.m17667k(s14);
                c8561b.m17667k(s15);
                return;
            case 25:
                C7532l c7532l20 = abstractC6134k.f27252d;
                int iM13904l8 = ((C6129f) abstractC6134k).m13904l();
                int i16 = c7532l20.f36185b.length != 0 ? ((C7531k) c7532l20.m17672d(0)).f31435a : 0;
                int iM16063g = c7532l20.m16063g();
                c8561b.m17667k(AbstractC11374wb.m20627q(abstractC6134k));
                c8561b.m17667k((short) iM13904l8);
                c8561b.m17667k((short) (iM13904l8 >> 16));
                c8561b.m17667k((short) iM16063g);
                c8561b.m17667k((short) i16);
                return;
            default:
                throw new RuntimeException("unsupported");
        }
    }
}
