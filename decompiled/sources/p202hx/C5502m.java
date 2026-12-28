package p202hx;

import bw.C1219i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p251jx.InterfaceC6218k;
import p338o7.C7832a;
import p369p7.AbstractC8184d;
import p369p7.C8182b;
import p369p7.C8183c;
import p369p7.C8185e;
import p388q7.AbstractC8527e;
import p388q7.C8524b;
import p388q7.C8525c;
import p388q7.C8528f;
import p388q7.C8529g;
import p388q7.C8530h;
import p388q7.C8532j;
import p388q7.C8533k;
import p388q7.C8534l;
import p388q7.C8536n;
import p388q7.C8538p;
import p388q7.C8539q;
import p388q7.EnumC8531i;
import p388q7.EnumC8535m;
import p388q7.EnumC8537o;
import p432rv.InterfaceC9209l;
import q00.AbstractC8471a;
import rw.AbstractC9239a;
import rw.C9249k;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: hx.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5502m {

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int[] f25307j;

    /* JADX INFO: renamed from: a */
    public Object f25308a;

    /* JADX INFO: renamed from: b */
    public Object f25309b;

    /* JADX INFO: renamed from: c */
    public Object f25310c;

    /* JADX INFO: renamed from: d */
    public Object f25311d;

    /* JADX INFO: renamed from: e */
    public Object f25312e;

    /* JADX INFO: renamed from: f */
    public Object f25313f;

    /* JADX INFO: renamed from: g */
    public Object f25314g;

    /* JADX INFO: renamed from: h */
    public Object f25315h;

    /* JADX INFO: renamed from: i */
    public Object f25316i;

    public C5502m(ByteArrayInputStream byteArrayInputStream) {
        this.f25308a = byteArrayInputStream;
        this.f25309b = new C8182b(7, this, byteArrayInputStream);
        this.f25310c = new C8183c(7, this, byteArrayInputStream);
        this.f25311d = new C8182b(7, this, byteArrayInputStream);
        this.f25312e = new C8182b(7, this, byteArrayInputStream);
        this.f25313f = new C8182b(7, this, byteArrayInputStream);
        this.f25314g = new C8182b(7, this, byteArrayInputStream);
        this.f25315h = new C8182b(7, this, byteArrayInputStream);
        this.f25316i = new C8185e(this, byteArrayInputStream);
    }

    /* JADX INFO: renamed from: a */
    public C5502m m13033a(InterfaceC9209l interfaceC9209l, List typeParameterProtos, InterfaceC9244f nameResolver, C0178c c0178c, C9249k versionRequirementTable, AbstractC9239a metadataVersion) {
        AbstractC6405j.m14278f(typeParameterProtos, "typeParameterProtos");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        C5500k c5500k = (C5500k) this.f25308a;
        int i11 = metadataVersion.f38113b;
        return new C5502m(c5500k, nameResolver, interfaceC9209l, c0178c, ((i11 != 1 || metadataVersion.f38114c < 4) && i11 <= 1) ? (C9249k) this.f25312e : versionRequirementTable, metadataVersion, (InterfaceC6218k) this.f25314g, (C1219i) this.f25315h, typeParameterProtos);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC8527e m13034c() {
        EnumC8531i enumC8531i;
        EnumC8537o enumC8537o;
        EnumC8535m enumC8535m;
        float fPow;
        try {
            int i11 = ((ByteArrayInputStream) this.f25308a).read();
            if (i11 == -1) {
                return null;
            }
            int[] iArr = f25307j;
            if (iArr == null) {
                iArr = new int[EnumC8531i.values().length];
                try {
                    iArr[EnumC8531i.ARRAY.ordinal()] = 6;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC8531i.BYTE_STRING.ordinal()] = 4;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC8531i.INVALID.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC8531i.MAP.ordinal()] = 7;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC8531i.NEGATIVE_INTEGER.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC8531i.SPECIAL.ordinal()] = 9;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC8531i.TAG.ordinal()] = 8;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC8531i.UNICODE_STRING.ordinal()] = 5;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EnumC8531i.UNSIGNED_INTEGER.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                f25307j = iArr;
            }
            switch (i11 >> 5) {
                case 0:
                    enumC8531i = EnumC8531i.UNSIGNED_INTEGER;
                    break;
                case 1:
                    enumC8531i = EnumC8531i.NEGATIVE_INTEGER;
                    break;
                case 2:
                    enumC8531i = EnumC8531i.BYTE_STRING;
                    break;
                case 3:
                    enumC8531i = EnumC8531i.UNICODE_STRING;
                    break;
                case 4:
                    enumC8531i = EnumC8531i.ARRAY;
                    break;
                case 5:
                    enumC8531i = EnumC8531i.MAP;
                    break;
                case 6:
                    enumC8531i = EnumC8531i.TAG;
                    break;
                case 7:
                    enumC8531i = EnumC8531i.SPECIAL;
                    break;
                default:
                    enumC8531i = EnumC8531i.INVALID;
                    break;
            }
            long j11 = 0;
            switch (iArr[enumC8531i.ordinal()]) {
                case 2:
                    return new C8533k(EnumC8531i.UNSIGNED_INTEGER, ((C8182b) this.f25309b).m11022m(i11));
                case 3:
                    return new C8533k(EnumC8531i.NEGATIVE_INTEGER, C8183c.f34560d.subtract(((C8183c) this.f25310c).m11022m(i11)));
                case 4:
                    C8182b c8182b = (C8182b) this.f25311d;
                    C5502m c5502m = (C5502m) c8182b.f19915c;
                    long jM11021l = c8182b.m11021l(i11);
                    if (jM11021l != -1) {
                        return new C8525c(c8182b.m11016g(jM11021l));
                    }
                    c5502m.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        AbstractC8527e abstractC8527eM13034c = c5502m.m13034c();
                        if (abstractC8527eM13034c == null) {
                            throw new C7832a("Unexpected end of stream");
                        }
                        EnumC8531i enumC8531i2 = abstractC8527eM13034c.f36105a;
                        if (C8536n.f36118d.equals(abstractC8527eM13034c)) {
                            return new C8525c(byteArrayOutputStream.toByteArray());
                        }
                        if (enumC8531i2 != EnumC8531i.BYTE_STRING) {
                            throw new C7832a("Unexpected major type " + enumC8531i2);
                        }
                        byte[] bArr = ((C8525c) abstractC8527eM13034c).f36103d;
                        if (bArr == null) {
                            bArr = null;
                        }
                        if (bArr != null) {
                            byteArrayOutputStream.write(bArr, 0, bArr.length);
                        }
                    }
                    break;
                case 5:
                    C8182b c8182b2 = (C8182b) this.f25312e;
                    C5502m c5502m2 = (C5502m) c8182b2.f19915c;
                    long jM11021l2 = c8182b2.m11021l(i11);
                    if (jM11021l2 != -1) {
                        return new C8539q(new String(c8182b2.m11016g(jM11021l2), StandardCharsets.UTF_8));
                    }
                    c5502m2.getClass();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    while (true) {
                        AbstractC8527e abstractC8527eM13034c2 = c5502m2.m13034c();
                        if (abstractC8527eM13034c2 == null) {
                            throw new C7832a("Unexpected end of stream");
                        }
                        EnumC8531i enumC8531i3 = abstractC8527eM13034c2.f36105a;
                        if (C8536n.f36118d.equals(abstractC8527eM13034c2)) {
                            return new C8539q(new String(byteArrayOutputStream2.toByteArray(), StandardCharsets.UTF_8));
                        }
                        if (enumC8531i3 != EnumC8531i.UNICODE_STRING) {
                            throw new C7832a("Unexpected major type " + enumC8531i3);
                        }
                        byte[] bytes = ((C8539q) abstractC8527eM13034c2).toString().getBytes(StandardCharsets.UTF_8);
                        byteArrayOutputStream2.write(bytes, 0, bytes.length);
                    }
                    break;
                case 6:
                    C8182b c8182b3 = (C8182b) this.f25313f;
                    C5502m c5502m3 = (C5502m) c8182b3.f19915c;
                    long jM11021l3 = c8182b3.m11021l(i11);
                    if (jM11021l3 != -1) {
                        C8524b c8524b = new C8524b(Math.abs((int) jM11021l3));
                        while (j11 < jM11021l3) {
                            AbstractC8527e abstractC8527eM13034c3 = c5502m3.m13034c();
                            if (abstractC8527eM13034c3 == null) {
                                throw new C7832a("Unexpected end of stream");
                            }
                            c8524b.m17631a(abstractC8527eM13034c3);
                            j11++;
                        }
                        return c8524b;
                    }
                    C8524b c8524b2 = new C8524b();
                    c8524b2.f36104c = true;
                    c5502m3.getClass();
                    while (true) {
                        AbstractC8527e abstractC8527eM13034c4 = c5502m3.m13034c();
                        if (abstractC8527eM13034c4 == null) {
                            throw new C7832a("Unexpected end of stream");
                        }
                        C8536n c8536n = C8536n.f36118d;
                        if (c8536n.equals(abstractC8527eM13034c4)) {
                            c8524b2.m17631a(c8536n);
                            return c8524b2;
                        }
                        c8524b2.m17631a(abstractC8527eM13034c4);
                    }
                    break;
                case 7:
                    C8182b c8182b4 = (C8182b) this.f25314g;
                    C5502m c5502m4 = (C5502m) c8182b4.f19915c;
                    long jM11021l4 = c8182b4.m11021l(i11);
                    if (jM11021l4 != -1) {
                        C8532j c8532j = new C8532j(Math.abs((int) jM11021l4));
                        while (j11 < jM11021l4) {
                            AbstractC8527e abstractC8527eM13034c5 = c5502m4.m13034c();
                            AbstractC8527e abstractC8527eM13034c6 = c5502m4.m13034c();
                            if (abstractC8527eM13034c5 == null || abstractC8527eM13034c6 == null) {
                                throw new C7832a("Unexpected end of stream");
                            }
                            if (c8532j.f36109d.put(abstractC8527eM13034c5, abstractC8527eM13034c6) == null) {
                                c8532j.f36110e.add(abstractC8527eM13034c5);
                            }
                            j11++;
                        }
                        return c8532j;
                    }
                    C8532j c8532j2 = new C8532j();
                    c8532j2.f36104c = true;
                    c5502m4.getClass();
                    while (true) {
                        AbstractC8527e abstractC8527eM13034c7 = c5502m4.m13034c();
                        if (C8536n.f36118d.equals(abstractC8527eM13034c7)) {
                            return c8532j2;
                        }
                        AbstractC8527e abstractC8527eM13034c8 = c5502m4.m13034c();
                        if (abstractC8527eM13034c7 == null || abstractC8527eM13034c8 == null) {
                            throw new C7832a("Unexpected end of stream");
                        }
                        if (c8532j2.f36109d.put(abstractC8527eM13034c7, abstractC8527eM13034c8) == null) {
                            c8532j2.f36110e.add(abstractC8527eM13034c7);
                        }
                    }
                    break;
                case 8:
                    C8538p c8538p = new C8538p(((C8182b) this.f25315h).m11021l(i11));
                    AbstractC8527e abstractC8527eM13034c9 = m13034c();
                    if (abstractC8527eM13034c9 == null) {
                        throw new C7832a("Unexpected end of stream: tag without following data item.");
                    }
                    long j12 = c8538p.f36120c;
                    if (j12 == 30) {
                        if (!(abstractC8527eM13034c9 instanceof C8524b)) {
                            throw new C7832a("Error decoding RationalNumber: not an array");
                        }
                        ArrayList arrayList = ((C8524b) abstractC8527eM13034c9).f36102d;
                        if (arrayList.size() != 2) {
                            throw new C7832a("Error decoding RationalNumber: array size is not 2");
                        }
                        AbstractC8527e abstractC8527e = (AbstractC8527e) arrayList.get(0);
                        if (!(abstractC8527e instanceof C8533k)) {
                            throw new C7832a("Error decoding RationalNumber: first data item is not a number");
                        }
                        AbstractC8527e abstractC8527e2 = (AbstractC8527e) arrayList.get(1);
                        if (!(abstractC8527e2 instanceof C8533k)) {
                            throw new C7832a("Error decoding RationalNumber: second data item is not a number");
                        }
                        C8533k c8533k = (C8533k) abstractC8527e;
                        C8533k c8533k2 = (C8533k) abstractC8527e2;
                        C8530h c8530h = new C8530h();
                        c8530h.f36106b = new C8538p(30L);
                        if (c8533k2.f36111c.equals(BigInteger.ZERO)) {
                            throw new C7832a("Denominator is zero");
                        }
                        c8530h.m17631a(c8533k);
                        c8530h.m17631a(c8533k2);
                        return c8530h;
                    }
                    if (j12 == 38) {
                        if (!(abstractC8527eM13034c9 instanceof C8524b)) {
                            throw new C7832a("Error decoding LanguageTaggedString: not an array");
                        }
                        ArrayList arrayList2 = ((C8524b) abstractC8527eM13034c9).f36102d;
                        if (arrayList2.size() != 2) {
                            throw new C7832a("Error decoding LanguageTaggedString: array size is not 2");
                        }
                        AbstractC8527e abstractC8527e3 = (AbstractC8527e) arrayList2.get(0);
                        if (!(abstractC8527e3 instanceof C8539q)) {
                            throw new C7832a("Error decoding LanguageTaggedString: first data item is not an UnicodeString");
                        }
                        AbstractC8527e abstractC8527e4 = (AbstractC8527e) arrayList2.get(1);
                        if (!(abstractC8527e4 instanceof C8539q)) {
                            throw new C7832a("Error decoding LanguageTaggedString: second data item is not an UnicodeString");
                        }
                        C8530h c8530h2 = new C8530h();
                        c8530h2.f36106b = new C8538p(38L);
                        c8530h2.m17631a((C8539q) abstractC8527e3);
                        c8530h2.m17631a((C8539q) abstractC8527e4);
                        return c8530h2;
                    }
                    AbstractC8527e abstractC8527e5 = abstractC8527eM13034c9;
                    while (true) {
                        C8538p c8538p2 = abstractC8527e5.f36106b;
                        if (c8538p2 == null) {
                            abstractC8527e5.f36106b = c8538p;
                            return abstractC8527eM13034c9;
                        }
                        abstractC8527e5 = c8538p2;
                    }
                    break;
                case 9:
                    C8185e c8185e = (C8185e) this.f25316i;
                    c8185e.getClass();
                    int[] iArr2 = AbstractC8184d.f34562b;
                    int i12 = i11 & 31;
                    switch (i12) {
                        case 24:
                            enumC8537o = EnumC8537o.SIMPLE_VALUE_NEXT_BYTE;
                            break;
                        case 25:
                            enumC8537o = EnumC8537o.IEEE_754_HALF_PRECISION_FLOAT;
                            break;
                        case 26:
                            enumC8537o = EnumC8537o.IEEE_754_SINGLE_PRECISION_FLOAT;
                            break;
                        case 27:
                            enumC8537o = EnumC8537o.IEEE_754_DOUBLE_PRECISION_FLOAT;
                            break;
                        case 28:
                        case 29:
                        case 30:
                            enumC8537o = EnumC8537o.UNALLOCATED;
                            break;
                        case 31:
                            enumC8537o = EnumC8537o.BREAK;
                            break;
                        default:
                            enumC8537o = EnumC8537o.SIMPLE_VALUE;
                            break;
                    }
                    switch (iArr2[enumC8537o.ordinal()]) {
                        case 1:
                            return C8536n.f36118d;
                        case 2:
                            int[] iArr3 = AbstractC8184d.f34561a;
                            switch (i12) {
                                case 20:
                                    enumC8535m = EnumC8535m.FALSE;
                                    break;
                                case 21:
                                    enumC8535m = EnumC8535m.TRUE;
                                    break;
                                case 22:
                                    enumC8535m = EnumC8535m.NULL;
                                    break;
                                case 23:
                                    enumC8535m = EnumC8535m.UNDEFINED;
                                    break;
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                    enumC8535m = EnumC8535m.RESERVED;
                                    break;
                                default:
                                    enumC8535m = EnumC8535m.UNALLOCATED;
                                    break;
                            }
                            int i13 = iArr3[enumC8535m.ordinal()];
                            if (i13 == 1) {
                                return C8534l.f36112g;
                            }
                            if (i13 == 2) {
                                return C8534l.f36113h;
                            }
                            if (i13 == 3) {
                                return C8534l.f36114i;
                            }
                            if (i13 == 4) {
                                return C8534l.f36115j;
                            }
                            if (i13 == 5) {
                                return new C8534l(i12);
                            }
                            throw new C7832a("Not implemented");
                        case 3:
                            byte[] bArrM11027r = c8185e.f34563d.m11027r(2);
                            int i14 = (bArrM11027r[1] & 255) | ((bArrM11027r[0] & 255) << 8);
                            int i15 = (32768 & i14) >> 15;
                            int i16 = (i14 & 31744) >> 10;
                            int i17 = i14 & 1023;
                            if (i16 == 0) {
                                fPow = (float) ((((double) i17) / Math.pow(2.0d, 10.0d)) * Math.pow(2.0d, -14.0d) * ((double) (i15 != 0 ? -1 : 1)));
                            } else if (i16 != 31) {
                                fPow = (float) (((((double) i17) / Math.pow(2.0d, 10.0d)) + 1.0d) * Math.pow(2.0d, i16 - 15) * ((double) (i15 != 0 ? -1 : 1)));
                            } else if (i17 != 0) {
                                fPow = Float.NaN;
                            } else {
                                fPow = (i15 != 0 ? -1 : 1) * Float.POSITIVE_INFINITY;
                            }
                            return new C8529g(EnumC8537o.IEEE_754_HALF_PRECISION_FLOAT, fPow);
                        case 4:
                            byte[] bArrM11027r2 = c8185e.f34564e.m11027r(4);
                            return new C8529g(EnumC8537o.IEEE_754_SINGLE_PRECISION_FLOAT, Float.intBitsToFloat((bArrM11027r2[3] & 255) | ((((((bArrM11027r2[0] & 255) << 8) | (bArrM11027r2[1] & 255)) << 8) | (bArrM11027r2[2] & 255)) << 8)));
                        case 5:
                            byte[] bArrM11027r3 = c8185e.f34565f.m11027r(8);
                            return new C8528f(Double.longBitsToDouble((((((((((((((((long) (bArrM11027r3[0] & 255)) << 8) | ((long) (bArrM11027r3[1] & 255))) << 8) | ((long) (bArrM11027r3[2] & 255))) << 8) | ((long) (bArrM11027r3[3] & 255))) << 8) | ((long) (bArrM11027r3[4] & 255))) << 8) | ((long) (bArrM11027r3[5] & 255))) << 8) | ((long) (bArrM11027r3[6] & 255))) << 8) | ((long) (bArrM11027r3[7] & 255))));
                        case 6:
                            return new C8534l(c8185e.m11026q());
                        default:
                            throw new C7832a("Not implemented");
                    }
                default:
                    throw new C7832a(AbstractC8471a.m17545f(i11, "Not implemented major type "));
            }
        } catch (IOException e2) {
            throw new C7832a(e2);
        }
    }

    public C5502m(C5500k components, InterfaceC9244f nameResolver, InterfaceC9209l containingDeclaration, C0178c c0178c, C9249k versionRequirementTable, AbstractC9239a metadataVersion, InterfaceC6218k interfaceC6218k, C1219i c1219i, List typeParameters) {
        String strMo14043e;
        AbstractC6405j.m14278f(components, "components");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        AbstractC6405j.m14278f(typeParameters, "typeParameters");
        this.f25308a = components;
        this.f25309b = nameResolver;
        this.f25310c = containingDeclaration;
        this.f25311d = c0178c;
        this.f25312e = versionRequirementTable;
        this.f25313f = metadataVersion;
        this.f25314g = interfaceC6218k;
        this.f25315h = new C1219i(this, c1219i, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (interfaceC6218k == null || (strMo14043e = interfaceC6218k.mo14043e()) == null) ? "[container not found]" : strMo14043e);
        this.f25316i = new C5511v(this);
    }
}
