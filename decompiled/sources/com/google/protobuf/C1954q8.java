package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10166k0;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.q8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1954q8 implements InterfaceC1835g9 {

    /* JADX INFO: renamed from: q */
    public static final int[] f8002q = new int[0];

    /* JADX INFO: renamed from: r */
    public static final Unsafe f8003r = AbstractC1896la.m4294j();

    /* JADX INFO: renamed from: a */
    public final int[] f8004a;

    /* JADX INFO: renamed from: b */
    public final Object[] f8005b;

    /* JADX INFO: renamed from: c */
    public final int f8006c;

    /* JADX INFO: renamed from: d */
    public final int f8007d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1870j8 f8008e;

    /* JADX INFO: renamed from: f */
    public final boolean f8009f;

    /* JADX INFO: renamed from: g */
    public final boolean f8010g;

    /* JADX INFO: renamed from: h */
    public final boolean f8011h;

    /* JADX INFO: renamed from: i */
    public final int[] f8012i;

    /* JADX INFO: renamed from: j */
    public final int f8013j;

    /* JADX INFO: renamed from: k */
    public final int f8014k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC1978s8 f8015l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC1917n7 f8016m;

    /* JADX INFO: renamed from: n */
    public final AbstractC2027w9 f8017n;

    /* JADX INFO: renamed from: o */
    public final AbstractC1807e5 f8018o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC1786c8 f8019p;

    public C1954q8(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC1870j8 interfaceC1870j8, boolean z9, int[] iArr2, int i13, int i14, InterfaceC1978s8 interfaceC1978s8, InterfaceC1917n7 interfaceC1917n7, AbstractC2027w9 abstractC2027w9, AbstractC1807e5 abstractC1807e5, InterfaceC1786c8 interfaceC1786c8) {
        this.f8004a = iArr;
        this.f8005b = objArr;
        this.f8006c = i11;
        this.f8007d = i12;
        this.f8010g = interfaceC1870j8 instanceof AbstractC1940p6;
        this.f8009f = abstractC1807e5 != null && abstractC1807e5.mo4014e(interfaceC1870j8);
        this.f8011h = z9;
        this.f8012i = iArr2;
        this.f8013j = i13;
        this.f8014k = i14;
        this.f8015l = interfaceC1978s8;
        this.f8016m = interfaceC1917n7;
        this.f8017n = abstractC2027w9;
        this.f8018o = abstractC1807e5;
        this.f8008e = interfaceC1870j8;
        this.f8019p = interfaceC1786c8;
    }

    /* JADX INFO: renamed from: A */
    public static C1954q8 m4506A(InterfaceC1834g8 interfaceC1834g8, InterfaceC1978s8 interfaceC1978s8, InterfaceC1917n7 interfaceC1917n7, AbstractC2027w9 abstractC2027w9, AbstractC1807e5 abstractC1807e5, InterfaceC1786c8 interfaceC1786c8) {
        if (interfaceC1834g8 instanceof C1775b9) {
            return m4507B((C1775b9) interfaceC1834g8, interfaceC1978s8, interfaceC1917n7, abstractC2027w9, abstractC1807e5, interfaceC1786c8);
        }
        ((AbstractC1919n9) interfaceC1834g8).getClass();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x034f  */
    /* JADX WARN: Code duplicated, block: B:181:0x039c  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a8  */
    /* JADX INFO: renamed from: B */
    public static C1954q8 m4507B(C1775b9 c1775b9, InterfaceC1978s8 interfaceC1978s8, InterfaceC1917n7 interfaceC1917n7, AbstractC2027w9 abstractC2027w9, AbstractC1807e5 abstractC1807e5, InterfaceC1786c8 interfaceC1786c8) {
        int i11;
        int iCharAt;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        char cCharAt;
        int i19;
        char cCharAt2;
        int i21;
        char cCharAt3;
        int i22;
        char cCharAt4;
        int i23;
        char cCharAt5;
        int i24;
        char cCharAt6;
        int i25;
        char cCharAt7;
        int i26;
        char cCharAt8;
        int i27;
        int i28;
        int i29;
        int i31;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i32;
        int i33;
        int i34;
        Field fieldM4510J;
        char cCharAt9;
        int i35;
        Field fieldM4510J2;
        Field fieldM4510J3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String str = c1775b9.f7462b;
        int length = str.length();
        int i41 = 55296;
        if (str.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i11 = i42 + 1;
                if (str.charAt(i42) < 55296) {
                    break;
                }
                i42 = i11;
            }
        } else {
            i11 = 1;
        }
        int i43 = i11 + 1;
        int iCharAt2 = str.charAt(i11);
        if (iCharAt2 >= 55296) {
            int i44 = iCharAt2 & 8191;
            int i45 = 13;
            while (true) {
                i39 = i43 + 1;
                cCharAt13 = str.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i39;
            }
            iCharAt2 = i44 | (cCharAt13 << i45);
            i43 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            i15 = 0;
            iCharAt = 0;
            i12 = 0;
            i14 = 0;
            i17 = 0;
            iArr = f8002q;
            i16 = 0;
        } else {
            int i46 = i43 + 1;
            int iCharAt3 = str.charAt(i43);
            if (iCharAt3 >= 55296) {
                int i47 = iCharAt3 & 8191;
                int i48 = 13;
                while (true) {
                    i26 = i46 + 1;
                    cCharAt8 = str.charAt(i46);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i26;
                }
                iCharAt3 = i47 | (cCharAt8 << i48);
                i46 = i26;
            }
            int i49 = i46 + 1;
            int iCharAt4 = str.charAt(i46);
            if (iCharAt4 >= 55296) {
                int i51 = iCharAt4 & 8191;
                int i52 = 13;
                while (true) {
                    i25 = i49 + 1;
                    cCharAt7 = str.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt7 & 8191) << i52;
                    i52 += 13;
                    i49 = i25;
                }
                iCharAt4 = i51 | (cCharAt7 << i52);
                i49 = i25;
            }
            int i53 = i49 + 1;
            int iCharAt5 = str.charAt(i49);
            if (iCharAt5 >= 55296) {
                int i54 = iCharAt5 & 8191;
                int i55 = 13;
                while (true) {
                    i24 = i53 + 1;
                    cCharAt6 = str.charAt(i53);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i24;
                }
                iCharAt5 = i54 | (cCharAt6 << i55);
                i53 = i24;
            }
            int i56 = i53 + 1;
            int iCharAt6 = str.charAt(i53);
            if (iCharAt6 >= 55296) {
                int i57 = iCharAt6 & 8191;
                int i58 = 13;
                while (true) {
                    i23 = i56 + 1;
                    cCharAt5 = str.charAt(i56);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i23;
                }
                iCharAt6 = i57 | (cCharAt5 << i58);
                i56 = i23;
            }
            int i59 = i56 + 1;
            iCharAt = str.charAt(i56);
            if (iCharAt >= 55296) {
                int i60 = iCharAt & 8191;
                int i61 = 13;
                while (true) {
                    i22 = i59 + 1;
                    cCharAt4 = str.charAt(i59);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i22;
                }
                iCharAt = i60 | (cCharAt4 << i61);
                i59 = i22;
            }
            int i62 = i59 + 1;
            int iCharAt7 = str.charAt(i59);
            if (iCharAt7 >= 55296) {
                int i63 = iCharAt7 & 8191;
                int i64 = 13;
                while (true) {
                    i21 = i62 + 1;
                    cCharAt3 = str.charAt(i62);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt3 & 8191) << i64;
                    i64 += 13;
                    i62 = i21;
                }
                iCharAt7 = i63 | (cCharAt3 << i64);
                i62 = i21;
            }
            int i65 = i62 + 1;
            int iCharAt8 = str.charAt(i62);
            if (iCharAt8 >= 55296) {
                int i66 = iCharAt8 & 8191;
                int i67 = 13;
                while (true) {
                    i19 = i65 + 1;
                    cCharAt2 = str.charAt(i65);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt2 & 8191) << i67;
                    i67 += 13;
                    i65 = i19;
                }
                iCharAt8 = i66 | (cCharAt2 << i67);
                i65 = i19;
            }
            int i68 = i65 + 1;
            int iCharAt9 = str.charAt(i65);
            if (iCharAt9 >= 55296) {
                int i69 = iCharAt9 & 8191;
                int i70 = 13;
                while (true) {
                    i18 = i68 + 1;
                    cCharAt = str.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i70;
                    i70 += 13;
                    i68 = i18;
                }
                iCharAt9 = i69 | (cCharAt << i70);
                i68 = i18;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i71 = (iCharAt3 * 2) + iCharAt4;
            int i72 = iCharAt7;
            i12 = iCharAt5;
            i13 = i72;
            i14 = iCharAt6;
            i15 = i71;
            iArr = iArr2;
            i16 = iCharAt3;
            i17 = iCharAt9;
            i43 = i68;
        }
        Unsafe unsafe = f8003r;
        Object[] objArr = c1775b9.f7463c;
        Class<?> cls = c1775b9.f7461a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i73 = i17 + i13;
        int i74 = i73;
        int i75 = i17;
        int i76 = 0;
        int i77 = 0;
        while (i43 < length) {
            int i78 = i43 + 1;
            int iCharAt10 = str.charAt(i43);
            if (iCharAt10 >= i41) {
                int i79 = iCharAt10 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i38 = i80 + 1;
                    cCharAt12 = str.charAt(i80);
                    i27 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i38;
                    length = i27;
                }
                iCharAt10 = i79 | (cCharAt12 << i81);
                i28 = i38;
            } else {
                i27 = length;
                i28 = i78;
            }
            int i82 = i28 + 1;
            int iCharAt11 = str.charAt(i28);
            int i83 = iCharAt10;
            char c11 = 55296;
            if (iCharAt11 >= 55296) {
                int i84 = iCharAt11 & 8191;
                int i85 = 13;
                while (true) {
                    i37 = i82 + 1;
                    cCharAt11 = str.charAt(i82);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i84 |= (cCharAt11 & 8191) << i85;
                    i85 += 13;
                    i82 = i37;
                    c11 = 55296;
                }
                iCharAt11 = i84 | (cCharAt11 << i85);
                i82 = i37;
            }
            int i86 = iCharAt11 & ScoverState.TYPE_NFC_SMART_COVER;
            int i87 = i16;
            if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                iArr[i77] = i76;
                i77++;
            }
            int[] iArr4 = iArr3;
            if (i86 >= 51) {
                int i88 = i82 + 1;
                int iCharAt12 = str.charAt(i82);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i89 = iCharAt12 & 8191;
                    int i90 = 13;
                    while (true) {
                        i36 = i88 + 1;
                        cCharAt10 = str.charAt(i88);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i89 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i88 = i36;
                        c12 = 55296;
                    }
                    iCharAt12 = i89 | (cCharAt10 << i90);
                    i88 = i36;
                }
                int i91 = i86 - 51;
                int i92 = iCharAt12;
                if (i91 == 9 || i91 == 17) {
                    objArr2[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i15];
                    i15++;
                } else if (i91 == 12 && (c1775b9.mo3945c().equals(EnumC2050y8.PROTO2) || (iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0)) {
                    objArr2[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i15];
                    i15++;
                }
                int i93 = i92 * 2;
                Object obj = objArr[i93];
                if (obj instanceof Field) {
                    fieldM4510J2 = (Field) obj;
                } else {
                    fieldM4510J2 = m4510J((String) obj, cls);
                    objArr[i93] = fieldM4510J2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM4510J2);
                int i94 = i93 + 1;
                Object obj2 = objArr[i94];
                if (obj2 instanceof Field) {
                    fieldM4510J3 = (Field) obj2;
                } else {
                    fieldM4510J3 = m4510J((String) obj2, cls);
                    objArr[i94] = fieldM4510J3;
                }
                i34 = iObjectFieldOffset3;
                i32 = i88;
                i29 = i73;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4510J3);
                i33 = 0;
            } else {
                int i95 = i15 + 1;
                Field fieldM4510J4 = m4510J((String) objArr[i15], cls);
                if (i86 == 9 || i86 == 17) {
                    i29 = i73;
                    objArr2[AbstractC0073a.m150b(i76, 3, 2, 1)] = fieldM4510J4.getType();
                } else {
                    if (i86 == 27 || i86 == 49) {
                        i29 = i73;
                        i35 = i15 + 2;
                        objArr2[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i95];
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        i29 = i73;
                        if (c1775b9.mo3945c() == EnumC2050y8.PROTO2 || (iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                            i35 = i15 + 2;
                            objArr2[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i95];
                        }
                    } else {
                        if (i86 == 50) {
                            int i96 = i75 + 1;
                            iArr[i75] = i76;
                            int i97 = (i76 / 3) * 2;
                            int i98 = i15 + 2;
                            objArr2[i97] = objArr[i95];
                            if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                                i31 = i15 + 3;
                                objArr2[i97 + 1] = objArr[i98];
                                i29 = i73;
                                i75 = i96;
                            } else {
                                i31 = i98;
                                i75 = i96;
                                i29 = i73;
                            }
                        } else {
                            i29 = i73;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4510J4);
                        if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 || i86 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i32 = i82;
                            i33 = 0;
                        } else {
                            int i99 = i82 + 1;
                            int iCharAt13 = str.charAt(i82);
                            if (iCharAt13 >= 55296) {
                                int i100 = iCharAt13 & 8191;
                                int i101 = 13;
                                while (true) {
                                    i32 = i99 + 1;
                                    cCharAt9 = str.charAt(i99);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i100 |= (cCharAt9 & 8191) << i101;
                                    i101 += 13;
                                    i99 = i32;
                                }
                                iCharAt13 = i100 | (cCharAt9 << i101);
                            } else {
                                i32 = i99;
                            }
                            int i102 = (iCharAt13 / 32) + (i87 * 2);
                            Object obj3 = objArr[i102];
                            if (obj3 instanceof Field) {
                                fieldM4510J = (Field) obj3;
                            } else {
                                fieldM4510J = m4510J((String) obj3, cls);
                                objArr[i102] = fieldM4510J;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM4510J);
                            i33 = iCharAt13 % 32;
                        }
                        if (i86 >= 18 && i86 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i15 = i31;
                        i34 = iObjectFieldOffset;
                    }
                    i31 = i35;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4510J4);
                    if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i32 = i82;
                        i33 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i32 = i82;
                        i33 = 0;
                    }
                    if (i86 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i15 = i31;
                    i34 = iObjectFieldOffset;
                }
                i31 = i95;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM4510J4);
                if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i32 = i82;
                    i33 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i32 = i82;
                    i33 = 0;
                }
                if (i86 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i15 = i31;
                i34 = iObjectFieldOffset;
            }
            int i103 = i76 + 1;
            iArr4[i76] = i83;
            int i104 = i76 + 2;
            String str2 = str;
            iArr4[i103] = ((iCharAt11 & 512) != 0 ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? Integer.MIN_VALUE : 0) | (i86 << 20) | i34;
            i76 += 3;
            iArr4[i104] = (i33 << 20) | iObjectFieldOffset2;
            str = str2;
            i16 = i87;
            length = i27;
            i73 = i29;
            i43 = i32;
            iArr3 = iArr4;
            i41 = 55296;
        }
        InterfaceC1870j8 interfaceC1870j8 = c1775b9.f7461a;
        c1775b9.mo3945c();
        return new C1954q8(iArr3, objArr2, i12, i14, interfaceC1870j8, false, iArr, i17, i73, interfaceC1978s8, interfaceC1917n7, abstractC2027w9, abstractC1807e5, interfaceC1786c8);
    }

    /* JADX INFO: renamed from: C */
    public static int m4508C(long j11, Object obj) {
        return ((Integer) AbstractC1896la.f7806c.m4235k(j11, obj)).intValue();
    }

    /* JADX INFO: renamed from: D */
    public static long m4509D(long j11, Object obj) {
        return ((Long) AbstractC1896la.f7806c.m4235k(j11, obj)).longValue();
    }

    /* JADX INFO: renamed from: J */
    public static Field m4510J(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Field ", str, " for ");
            sbM8501r.append(cls.getName());
            sbM8501r.append(" not found. Known fields are ");
            sbM8501r.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM8501r.toString());
        }
    }

    /* JADX INFO: renamed from: P */
    public static int m4511P(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: T */
    public static void m4512T(int i11, Object obj, C2001u7 c2001u7) {
        if (!(obj instanceof String)) {
            c2001u7.m4671m(i11, (ByteString) obj);
        } else {
            ((AbstractC1993u) c2001u7.f8139b).mo4576G(i11, (String) obj);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m4513l(Object obj) {
        if (!m4515t(obj)) {
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "Mutating immutable message: "));
        }
    }

    /* JADX INFO: renamed from: q */
    public static C1788ca m4514q(Object obj) {
        AbstractC1940p6 abstractC1940p6 = (AbstractC1940p6) obj;
        C1788ca c1788ca = abstractC1940p6.unknownFields;
        if (c1788ca != C1788ca.f7482f) {
            return c1788ca;
        }
        C1788ca c1788caM3973c = C1788ca.m3973c();
        abstractC1940p6.unknownFields = c1788caM3973c;
        return c1788caM3973c;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m4515t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1940p6) {
            return ((AbstractC1940p6) obj).m4462C();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final void m4516E(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, C1849i c1849i) {
        Unsafe unsafe = f8003r;
        Object objM4532o = m4532o(i13);
        Object object = unsafe.getObject(obj, j11);
        InterfaceC1786c8 interfaceC1786c8 = this.f8019p;
        if (interfaceC1786c8.mo3970g(object)) {
            Object objMo3968e = interfaceC1786c8.mo3968e(objM4532o);
            interfaceC1786c8.mo3964a(objMo3968e, object);
            unsafe.putObject(obj, j11, objMo3968e);
        }
        interfaceC1786c8.mo3966c(objM4532o);
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: F */
    public final int m4517F(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, com.google.protobuf.C1849i r35) throws com.google.protobuf.C1760a7 {
        /*
            Method dump skipped, instruction units count: 1556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1954q8.m4517F(java.lang.Object, byte[], int, int, int, com.google.protobuf.i):int");
    }

    /* JADX INFO: renamed from: G */
    public final int m4518G(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, C1849i c1849i) throws C1760a7 {
        Unsafe unsafe = f8003r;
        long j12 = this.f8004a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(Double.longBitsToDouble(AbstractC10166k0.m19421c(i11, bArr))));
                int i19 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i19;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(Float.intBitsToFloat(AbstractC10166k0.m19420b(i11, bArr))));
                int i21 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i21;
            case MOCRLang.RUSSIAN /* 53 */:
            case MOCRLang.SERBIAN /* 54 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM19427i = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, Long.valueOf(c1849i.f7623b));
                unsafe.putInt(obj, j12, i14);
                return iM19427i;
            case MOCRLang.UKRAINIAN /* 55 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM19425g = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, Integer.valueOf(c1849i.f7622a));
                unsafe.putInt(obj, j12, i14);
                return iM19425g;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC10166k0.m19421c(i11, bArr)));
                int i22 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i22;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC10166k0.m19420b(i11, bArr)));
                int i23 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i23;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM19427i2 = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, Boolean.valueOf(c1849i.f7623b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM19427i2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM19425g2 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                int i24 = c1849i.f7622a;
                if (i24 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0) {
                        if (!AbstractC1932oa.f7904a.m4315d(iM19425g2, iM19425g2 + i24, bArr)) {
                            throw C1760a7.m3913c();
                        }
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM19425g2, i24, AbstractC2048y6.f8318a));
                    iM19425g2 += i24;
                }
                unsafe.putInt(obj, j12, i14);
                return iM19425g2;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                Object objM4541z = m4541z(i14, i18, obj);
                int iM19429k = AbstractC10166k0.m19429k(objM4541z, m4533p(i18), bArr, i11, i12, c1849i);
                m4525O(obj, i14, objM4541z, i18);
                return iM19429k;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                if (i15 != 2) {
                    return i11;
                }
                int iM19419a = AbstractC10166k0.m19419a(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, c1849i.f7624c);
                unsafe.putInt(obj, j12, i14);
                return iM19419a;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM19425g3 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                int i25 = c1849i.f7622a;
                InterfaceC2012v6 interfaceC2012v6M4531n = m4531n(i18);
                if (interfaceC2012v6M4531n != null && !interfaceC2012v6M4531n.m4712a(i25)) {
                    m4514q(obj).m3976d(i13, Long.valueOf(i25));
                    return iM19425g3;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(i25));
                unsafe.putInt(obj, j12, i14);
                return iM19425g3;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM19425g4 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC1957r.m4542c(c1849i.f7622a)));
                unsafe.putInt(obj, j12, i14);
                return iM19425g4;
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM19427i3 = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC1957r.m4543d(c1849i.f7623b)));
                unsafe.putInt(obj, j12, i14);
                return iM19427i3;
            case 68:
                if (i15 == 3) {
                    Object objM4541z2 = m4541z(i14, i18, obj);
                    int iM19428j = AbstractC10166k0.m19428j(objM4541z2, m4533p(i18), bArr, i11, i12, (i13 & (-8)) | 4, c1849i);
                    m4525O(obj, i14, objM4541z2, i18);
                    return iM19428j;
                }
                break;
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: H */
    public final int m4519H(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, C1849i c1849i) throws C1760a7 {
        int iM19426h;
        Unsafe unsafe = f8003r;
        InterfaceC2036x6 interfaceC2036x6Mo4280c = (InterfaceC2036x6) unsafe.getObject(obj, j12);
        if (!((AbstractC1825g) interfaceC2036x6Mo4280c).f7586a) {
            int size = interfaceC2036x6Mo4280c.size();
            interfaceC2036x6Mo4280c = interfaceC2036x6Mo4280c.mo4280c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j12, interfaceC2036x6Mo4280c);
        }
        InterfaceC2036x6 interfaceC2036x6 = interfaceC2036x6Mo4280c;
        switch (i17) {
            case 18:
            case 35:
                if (i15 == 2) {
                    AbstractC1962r4 abstractC1962r4 = (AbstractC1962r4) interfaceC2036x6;
                    int iM19425g = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i18 = c1849i.f7622a + iM19425g;
                    while (iM19425g < i18) {
                        abstractC1962r4.m4556h(Double.longBitsToDouble(AbstractC10166k0.m19421c(iM19425g, bArr)));
                        iM19425g += 8;
                    }
                    if (iM19425g == i18) {
                        return iM19425g;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 1) {
                    AbstractC1962r4 abstractC1962r5 = (AbstractC1962r4) interfaceC2036x6;
                    abstractC1962r5.m4556h(Double.longBitsToDouble(AbstractC10166k0.m19421c(i11, bArr)));
                    int i19 = i11 + 8;
                    while (i19 < i12) {
                        int iM19425g2 = AbstractC10166k0.m19425g(bArr, i19, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return i19;
                        }
                        abstractC1962r5.m4556h(Double.longBitsToDouble(AbstractC10166k0.m19421c(iM19425g2, bArr)));
                        i19 = iM19425g2 + 8;
                    }
                    return i19;
                }
                return i11;
            case 19:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                if (i15 == 2) {
                    AbstractC1963r5 abstractC1963r5 = (AbstractC1963r5) interfaceC2036x6;
                    int iM19425g3 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i21 = c1849i.f7622a + iM19425g3;
                    while (iM19425g3 < i21) {
                        abstractC1963r5.m4558h(Float.intBitsToFloat(AbstractC10166k0.m19420b(iM19425g3, bArr)));
                        iM19425g3 += 4;
                    }
                    if (iM19425g3 == i21) {
                        return iM19425g3;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 5) {
                    AbstractC1963r5 abstractC1963r6 = (AbstractC1963r5) interfaceC2036x6;
                    abstractC1963r6.m4558h(Float.intBitsToFloat(AbstractC10166k0.m19420b(i11, bArr)));
                    int i22 = i11 + 4;
                    while (i22 < i12) {
                        int iM19425g4 = AbstractC10166k0.m19425g(bArr, i22, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return i22;
                        }
                        abstractC1963r6.m4558h(Float.intBitsToFloat(AbstractC10166k0.m19420b(iM19425g4, bArr)));
                        i22 = iM19425g4 + 4;
                    }
                    return i22;
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i15 == 2) {
                    AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) interfaceC2036x6;
                    int iM19425g5 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i23 = c1849i.f7622a + iM19425g5;
                    while (iM19425g5 < i23) {
                        iM19425g5 = AbstractC10166k0.m19427i(bArr, iM19425g5, c1849i);
                        abstractC1965r7.m4561h(c1849i.f7623b);
                    }
                    if (iM19425g5 == i23) {
                        return iM19425g5;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 0) {
                    AbstractC1965r7 abstractC1965r8 = (AbstractC1965r7) interfaceC2036x6;
                    int iM19427i = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                    abstractC1965r8.m4561h(c1849i.f7623b);
                    while (iM19427i < i12) {
                        int iM19425g6 = AbstractC10166k0.m19425g(bArr, iM19427i, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19427i;
                        }
                        iM19427i = AbstractC10166k0.m19427i(bArr, iM19425g6, c1849i);
                        abstractC1965r8.m4561h(c1849i.f7623b);
                    }
                    return iM19427i;
                }
                return i11;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i15 != 2) {
                    if (i15 == 0) {
                        return AbstractC10166k0.m19426h(i13, bArr, i11, i12, interfaceC2036x6, c1849i);
                    }
                    return i11;
                }
                C1976s6 c1976s6 = (C1976s6) interfaceC2036x6;
                int iM19425g7 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                int i24 = c1849i.f7622a + iM19425g7;
                while (iM19425g7 < i24) {
                    iM19425g7 = AbstractC10166k0.m19425g(bArr, iM19425g7, c1849i);
                    c1976s6.m4606h(c1849i.f7622a);
                }
                if (iM19425g7 == i24) {
                    return iM19425g7;
                }
                throw C1760a7.m3918h();
            case 23:
            case 32:
            case MOCRLang.KOREAN /* 40 */:
            case 46:
                if (i15 == 2) {
                    AbstractC1965r7 abstractC1965r9 = (AbstractC1965r7) interfaceC2036x6;
                    int iM19425g8 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i25 = c1849i.f7622a + iM19425g8;
                    while (iM19425g8 < i25) {
                        abstractC1965r9.m4561h(AbstractC10166k0.m19421c(iM19425g8, bArr));
                        iM19425g8 += 8;
                    }
                    if (iM19425g8 == i25) {
                        return iM19425g8;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 1) {
                    AbstractC1965r7 abstractC1965r10 = (AbstractC1965r7) interfaceC2036x6;
                    abstractC1965r10.m4561h(AbstractC10166k0.m19421c(i11, bArr));
                    int i26 = i11 + 8;
                    while (i26 < i12) {
                        int iM19425g9 = AbstractC10166k0.m19425g(bArr, i26, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return i26;
                        }
                        abstractC1965r10.m4561h(AbstractC10166k0.m19421c(iM19425g9, bArr));
                        i26 = iM19425g9 + 8;
                    }
                    return i26;
                }
                return i11;
            case 24:
            case 31:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case 45:
                if (i15 == 2) {
                    C1976s6 c1976s7 = (C1976s6) interfaceC2036x6;
                    int iM19425g10 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i27 = c1849i.f7622a + iM19425g10;
                    while (iM19425g10 < i27) {
                        c1976s7.m4606h(AbstractC10166k0.m19420b(iM19425g10, bArr));
                        iM19425g10 += 4;
                    }
                    if (iM19425g10 == i27) {
                        return iM19425g10;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 5) {
                    C1976s6 c1976s8 = (C1976s6) interfaceC2036x6;
                    c1976s8.m4606h(AbstractC10166k0.m19420b(i11, bArr));
                    int i28 = i11 + 4;
                    while (i28 < i12) {
                        int iM19425g11 = AbstractC10166k0.m19425g(bArr, i28, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return i28;
                        }
                        c1976s8.m4606h(AbstractC10166k0.m19420b(iM19425g11, bArr));
                        i28 = iM19425g11 + 4;
                    }
                    return i28;
                }
                return i11;
            case 25:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                if (i15 == 2) {
                    AbstractC1861j abstractC1861j = (AbstractC1861j) interfaceC2036x6;
                    int iM19425g12 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i29 = c1849i.f7622a + iM19425g12;
                    while (iM19425g12 < i29) {
                        iM19425g12 = AbstractC10166k0.m19427i(bArr, iM19425g12, c1849i);
                        abstractC1861j.m4154h(c1849i.f7623b != 0);
                    }
                    if (iM19425g12 == i29) {
                        return iM19425g12;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 0) {
                    AbstractC1861j abstractC1861j2 = (AbstractC1861j) interfaceC2036x6;
                    int iM19427i2 = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                    abstractC1861j2.m4154h(c1849i.f7623b != 0);
                    while (iM19427i2 < i12) {
                        int iM19425g13 = AbstractC10166k0.m19425g(bArr, iM19427i2, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19427i2;
                        }
                        iM19427i2 = AbstractC10166k0.m19427i(bArr, iM19425g13, c1849i);
                        abstractC1861j2.m4154h(c1849i.f7623b != 0);
                    }
                    return iM19427i2;
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    if ((j11 & 536870912) == 0) {
                        int iM19425g14 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                        int i31 = c1849i.f7622a;
                        if (i31 < 0) {
                            throw C1760a7.m3916f();
                        }
                        if (i31 == 0) {
                            interfaceC2036x6.add("");
                        } else {
                            interfaceC2036x6.add(new String(bArr, iM19425g14, i31, AbstractC2048y6.f8318a));
                            iM19425g14 += i31;
                        }
                        while (iM19425g14 < i12) {
                            int iM19425g15 = AbstractC10166k0.m19425g(bArr, iM19425g14, c1849i);
                            if (i13 != c1849i.f7622a) {
                                return iM19425g14;
                            }
                            iM19425g14 = AbstractC10166k0.m19425g(bArr, iM19425g15, c1849i);
                            int i32 = c1849i.f7622a;
                            if (i32 < 0) {
                                throw C1760a7.m3916f();
                            }
                            if (i32 == 0) {
                                interfaceC2036x6.add("");
                            } else {
                                interfaceC2036x6.add(new String(bArr, iM19425g14, i32, AbstractC2048y6.f8318a));
                                iM19425g14 += i32;
                            }
                        }
                        return iM19425g14;
                    }
                    int iM19425g16 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i33 = c1849i.f7622a;
                    if (i33 < 0) {
                        throw C1760a7.m3916f();
                    }
                    if (i33 == 0) {
                        interfaceC2036x6.add("");
                    } else {
                        int i34 = iM19425g16 + i33;
                        if (!AbstractC1932oa.f7904a.m4315d(iM19425g16, i34, bArr)) {
                            throw C1760a7.m3913c();
                        }
                        interfaceC2036x6.add(new String(bArr, iM19425g16, i33, AbstractC2048y6.f8318a));
                        iM19425g16 = i34;
                    }
                    while (iM19425g16 < i12) {
                        int iM19425g17 = AbstractC10166k0.m19425g(bArr, iM19425g16, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19425g16;
                        }
                        iM19425g16 = AbstractC10166k0.m19425g(bArr, iM19425g17, c1849i);
                        int i35 = c1849i.f7622a;
                        if (i35 < 0) {
                            throw C1760a7.m3916f();
                        }
                        if (i35 == 0) {
                            interfaceC2036x6.add("");
                        } else {
                            int i36 = iM19425g16 + i35;
                            if (!AbstractC1932oa.f7904a.m4315d(iM19425g16, i36, bArr)) {
                                throw C1760a7.m3913c();
                            }
                            interfaceC2036x6.add(new String(bArr, iM19425g16, i35, AbstractC2048y6.f8318a));
                            iM19425g16 = i36;
                        }
                    }
                    return iM19425g16;
                }
                return i11;
            case 27:
                if (i15 == 2) {
                    return AbstractC10166k0.m19422d(m4533p(i16), i13, bArr, i11, i12, interfaceC2036x6, c1849i);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    int iM19425g18 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i37 = c1849i.f7622a;
                    if (i37 < 0) {
                        throw C1760a7.m3916f();
                    }
                    if (i37 > bArr.length - iM19425g18) {
                        throw C1760a7.m3918h();
                    }
                    if (i37 == 0) {
                        interfaceC2036x6.add(ByteString.f7388b);
                    } else {
                        interfaceC2036x6.add(ByteString.m3832l(iM19425g18, i37, bArr));
                        iM19425g18 += i37;
                    }
                    while (iM19425g18 < i12) {
                        int iM19425g19 = AbstractC10166k0.m19425g(bArr, iM19425g18, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19425g18;
                        }
                        iM19425g18 = AbstractC10166k0.m19425g(bArr, iM19425g19, c1849i);
                        int i38 = c1849i.f7622a;
                        if (i38 < 0) {
                            throw C1760a7.m3916f();
                        }
                        if (i38 > bArr.length - iM19425g18) {
                            throw C1760a7.m3918h();
                        }
                        if (i38 == 0) {
                            interfaceC2036x6.add(ByteString.f7388b);
                        } else {
                            interfaceC2036x6.add(ByteString.m3832l(iM19425g18, i38, bArr));
                            iM19425g18 += i38;
                        }
                    }
                    return iM19425g18;
                }
                return i11;
            case 30:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iM19426h = AbstractC10166k0.m19426h(i13, bArr, i11, i12, interfaceC2036x6, c1849i);
                    }
                    return i11;
                }
                C1976s6 c1976s9 = (C1976s6) interfaceC2036x6;
                iM19426h = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                int i39 = c1849i.f7622a + iM19426h;
                while (iM19426h < i39) {
                    iM19426h = AbstractC10166k0.m19425g(bArr, iM19426h, c1849i);
                    c1976s9.m4606h(c1849i.f7622a);
                }
                if (iM19426h != i39) {
                    throw C1760a7.m3918h();
                }
                AbstractC1847h9.m4093j(obj, i14, interfaceC2036x6, m4531n(i16), null, this.f8017n);
                return iM19426h;
            case 33:
            case 47:
                if (i15 == 2) {
                    C1976s6 c1976s10 = (C1976s6) interfaceC2036x6;
                    int iM19425g20 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i41 = c1849i.f7622a + iM19425g20;
                    while (iM19425g20 < i41) {
                        iM19425g20 = AbstractC10166k0.m19425g(bArr, iM19425g20, c1849i);
                        c1976s10.m4606h(AbstractC1957r.m4542c(c1849i.f7622a));
                    }
                    if (iM19425g20 == i41) {
                        return iM19425g20;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 0) {
                    C1976s6 c1976s11 = (C1976s6) interfaceC2036x6;
                    int iM19425g21 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    c1976s11.m4606h(AbstractC1957r.m4542c(c1849i.f7622a));
                    while (iM19425g21 < i12) {
                        int iM19425g22 = AbstractC10166k0.m19425g(bArr, iM19425g21, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19425g21;
                        }
                        iM19425g21 = AbstractC10166k0.m19425g(bArr, iM19425g22, c1849i);
                        c1976s11.m4606h(AbstractC1957r.m4542c(c1849i.f7622a));
                    }
                    return iM19425g21;
                }
                return i11;
            case 34:
            case 48:
                if (i15 == 2) {
                    AbstractC1965r7 abstractC1965r11 = (AbstractC1965r7) interfaceC2036x6;
                    int iM19425g23 = AbstractC10166k0.m19425g(bArr, i11, c1849i);
                    int i42 = c1849i.f7622a + iM19425g23;
                    while (iM19425g23 < i42) {
                        iM19425g23 = AbstractC10166k0.m19427i(bArr, iM19425g23, c1849i);
                        abstractC1965r11.m4561h(AbstractC1957r.m4543d(c1849i.f7623b));
                    }
                    if (iM19425g23 == i42) {
                        return iM19425g23;
                    }
                    throw C1760a7.m3918h();
                }
                if (i15 == 0) {
                    AbstractC1965r7 abstractC1965r12 = (AbstractC1965r7) interfaceC2036x6;
                    int iM19427i3 = AbstractC10166k0.m19427i(bArr, i11, c1849i);
                    abstractC1965r12.m4561h(AbstractC1957r.m4543d(c1849i.f7623b));
                    while (iM19427i3 < i12) {
                        int iM19425g24 = AbstractC10166k0.m19425g(bArr, iM19427i3, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19427i3;
                        }
                        iM19427i3 = AbstractC10166k0.m19427i(bArr, iM19425g24, c1849i);
                        abstractC1965r12.m4561h(AbstractC1957r.m4543d(c1849i.f7623b));
                    }
                    return iM19427i3;
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i16);
                    int i43 = (i13 & (-8)) | 4;
                    Object objMo4054d = interfaceC1835g9M4533p.mo4054d();
                    int iM19428j = AbstractC10166k0.m19428j(objMo4054d, interfaceC1835g9M4533p, bArr, i11, i12, i43, c1849i);
                    int i44 = i43;
                    interfaceC1835g9M4533p.mo4052b(objMo4054d);
                    c1849i.f7624c = objMo4054d;
                    interfaceC2036x6.add(objMo4054d);
                    while (iM19428j < i12) {
                        int iM19425g25 = AbstractC10166k0.m19425g(bArr, iM19428j, c1849i);
                        if (i13 != c1849i.f7622a) {
                            return iM19428j;
                        }
                        Object objMo4054d2 = interfaceC1835g9M4533p.mo4054d();
                        int i45 = i44;
                        iM19428j = AbstractC10166k0.m19428j(objMo4054d2, interfaceC1835g9M4533p, bArr, iM19425g25, i12, i45, c1849i);
                        interfaceC1835g9M4533p.mo4052b(objMo4054d2);
                        c1849i.f7624c = objMo4054d2;
                        interfaceC2036x6.add(objMo4054d2);
                        i44 = i45;
                    }
                    return iM19428j;
                }
                return i11;
            default:
                return i11;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m4520I(int i11, C0371k c0371k, Object obj) {
        if ((536870912 & i11) != 0) {
            AbstractC1896la.m4300p(i11 & 1048575, obj, c0371k.m1103y0());
        } else if (this.f8010g) {
            AbstractC1896la.m4300p(i11 & 1048575, obj, c0371k.m1095u0());
        } else {
            AbstractC1896la.m4300p(i11 & 1048575, obj, c0371k.m1092t());
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m4521K(int i11, Object obj) {
        int i12 = this.f8004a[i11 + 2];
        long j11 = 1048575 & i12;
        if (j11 == 1048575) {
            return;
        }
        AbstractC1896la.m4298n(obj, j11, (1 << (i12 >>> 20)) | AbstractC1896la.f7806c.m4233i(j11, obj));
    }

    /* JADX INFO: renamed from: L */
    public final void m4522L(int i11, int i12, Object obj) {
        AbstractC1896la.m4298n(obj, this.f8004a[i12 + 2] & 1048575, i11);
    }

    /* JADX INFO: renamed from: M */
    public final int m4523M(int i11, int i12) {
        int[] iArr = this.f8004a;
        int length = (iArr.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int i15 = iArr[i14];
            if (i11 == i15) {
                return i14;
            }
            if (i11 < i15) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: N */
    public final void m4524N(int i11, Object obj, Object obj2) {
        f8003r.putObject(obj, m4526Q(i11) & 1048575, obj2);
        m4521K(i11, obj);
    }

    /* JADX INFO: renamed from: O */
    public final void m4525O(Object obj, int i11, Object obj2, int i12) {
        f8003r.putObject(obj, m4526Q(i12) & 1048575, obj2);
        m4522L(i11, i12, obj);
    }

    /* JADX INFO: renamed from: Q */
    public final int m4526Q(int i11) {
        return this.f8004a[i11 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final void m4527R(Object obj, C2001u7 c2001u7) {
        Map.Entry entry;
        Iterator it;
        char c11;
        int i11;
        int i12;
        Map.Entry entry2;
        int i13;
        boolean z9;
        C1954q8 c1954q8 = this;
        boolean z11 = c1954q8.f8009f;
        AbstractC1807e5 abstractC1807e5 = c1954q8.f8018o;
        if (z11) {
            C1915n5 c1915n5Mo4012c = abstractC1807e5.mo4012c(obj);
            if (c1915n5Mo4012c.f7865a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itM4348p = c1915n5Mo4012c.m4348p();
                entry = (Map.Entry) itM4348p.next();
                it = itM4348p;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = c1954q8.f8004a;
        int length = iArr.length;
        Unsafe unsafe = f8003r;
        int i14 = 0;
        int i15 = 1048575;
        int i16 = 0;
        while (i14 < length) {
            int iM4526Q = c1954q8.m4526Q(i14);
            int i17 = iArr[i14];
            int iM4511P = m4511P(iM4526Q);
            Iterator it2 = it;
            if (iM4511P <= 17) {
                int i18 = iArr[i14 + 2];
                c11 = 1;
                int i19 = i18 & 1048575;
                Map.Entry entry3 = entry;
                if (i19 != i15) {
                    i16 = i19 == 1048575 ? 0 : unsafe.getInt(obj, i19);
                    i15 = i19;
                }
                int i21 = i16;
                i13 = 1 << (i18 >>> 20);
                i11 = i15;
                i12 = i21;
                entry2 = entry3;
            } else {
                Map.Entry entry4 = entry;
                c11 = 1;
                i11 = i15;
                i12 = i16;
                entry2 = entry4;
                i13 = 0;
            }
            while (entry2 != null && abstractC1807e5.mo4010a(entry2) <= i17) {
                abstractC1807e5.mo4019j(c2001u7, entry2);
                entry2 = it2.hasNext() ? (Map.Entry) it2.next() : null;
            }
            int i22 = iM4526Q & 1048575;
            Map.Entry entry5 = entry2;
            int[] iArr2 = iArr;
            long j11 = i22;
            switch (iM4511P) {
                case 0:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        double dMo4147g = AbstractC1896la.f7806c.mo4147g(j11, obj);
                        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u.getClass();
                        abstractC1993u.mo4593x(i17, Double.doubleToRawLongBits(dMo4147g));
                    }
                    break;
                case 1:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        float fMo4148h = AbstractC1896la.f7806c.mo4148h(j11, obj);
                        AbstractC1993u abstractC1993u2 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u2.getClass();
                        abstractC1993u2.mo4591v(i17, Float.floatToRawIntBits(fMo4148h));
                    }
                    c1954q8 = this;
                    break;
                case 2:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4676r(i17, unsafe.getLong(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 3:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i17, unsafe.getLong(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 4:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4675q(i17, unsafe.getInt(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 5:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4673o(i17, unsafe.getLong(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 6:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4672n(i17, unsafe.getInt(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 7:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4587r(i17, AbstractC1896la.f7806c.mo4144d(j11, obj));
                    }
                    c1954q8 = this;
                    break;
                case 8:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        m4512T(i17, unsafe.getObject(obj, j11), c2001u7);
                    }
                    c1954q8 = this;
                    break;
                case 9:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4572C(i17, (InterfaceC1870j8) unsafe.getObject(obj, j11), c1954q8.m4533p(i14));
                    }
                    break;
                case 10:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4671m(i17, (ByteString) unsafe.getObject(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 11:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i17, unsafe.getInt(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 12:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4595z(i17, unsafe.getInt(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 13:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4591v(i17, unsafe.getInt(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 14:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4593x(i17, unsafe.getLong(obj, j11));
                    }
                    c1954q8 = this;
                    break;
                case 15:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        int i23 = unsafe.getInt(obj, j11);
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i17, (i23 >> 31) ^ (i23 << 1));
                    }
                    c1954q8 = this;
                    break;
                case 16:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        long j12 = unsafe.getLong(obj, j11);
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i17, (j12 << 1) ^ (j12 >> 63));
                    }
                    c1954q8 = this;
                    break;
                case 17:
                    if (c1954q8.m4535s(obj, i14, i11, i12, i13)) {
                        c2001u7.m4674p(i17, unsafe.getObject(obj, j11), c1954q8.m4533p(i14));
                    }
                    break;
                case 18:
                    AbstractC1847h9.m4100q(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 19:
                    AbstractC1847h9.m4104u(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 20:
                    AbstractC1847h9.m4107x(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 21:
                    AbstractC1847h9.m4083F(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 22:
                    AbstractC1847h9.m4106w(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 23:
                    AbstractC1847h9.m4103t(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 24:
                    AbstractC1847h9.m4102s(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 25:
                    AbstractC1847h9.m4098o(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 26:
                    AbstractC1847h9.m4081D(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7);
                    break;
                case 27:
                    AbstractC1847h9.m4108y(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c1954q8.m4533p(i14));
                    break;
                case 28:
                    AbstractC1847h9.m4099p(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7);
                    break;
                case 29:
                    z9 = false;
                    AbstractC1847h9.m4082E(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 30:
                    z9 = false;
                    AbstractC1847h9.m4101r(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 31:
                    z9 = false;
                    AbstractC1847h9.m4109z(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 32:
                    z9 = false;
                    AbstractC1847h9.m4078A(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 33:
                    z9 = false;
                    AbstractC1847h9.m4079B(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 34:
                    z9 = false;
                    AbstractC1847h9.m4080C(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, false);
                    break;
                case 35:
                    AbstractC1847h9.m4100q(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    AbstractC1847h9.m4104u(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 37:
                    AbstractC1847h9.m4107x(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 38:
                    AbstractC1847h9.m4083F(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 39:
                    AbstractC1847h9.m4106w(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    AbstractC1847h9.m4103t(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    AbstractC1847h9.m4102s(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    AbstractC1847h9.m4098o(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 43:
                    AbstractC1847h9.m4082E(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 44:
                    AbstractC1847h9.m4101r(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 45:
                    AbstractC1847h9.m4109z(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 46:
                    AbstractC1847h9.m4078A(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 47:
                    AbstractC1847h9.m4079B(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 48:
                    AbstractC1847h9.m4080C(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c11);
                    break;
                case 49:
                    AbstractC1847h9.m4105v(iArr2[i14], (List) unsafe.getObject(obj, j11), c2001u7, c1954q8.m4533p(i14));
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    c1954q8.m4528S(c2001u7, i17, unsafe.getObject(obj, j11), i14);
                    break;
                case 51:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        double dDoubleValue = ((Double) AbstractC1896la.f7806c.m4235k(j11, obj)).doubleValue();
                        AbstractC1993u abstractC1993u3 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u3.getClass();
                        abstractC1993u3.mo4593x(i17, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        float fFloatValue = ((Float) AbstractC1896la.f7806c.m4235k(j11, obj)).floatValue();
                        AbstractC1993u abstractC1993u4 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u4.getClass();
                        abstractC1993u4.mo4591v(i17, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4676r(i17, m4509D(j11, obj));
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i17, m4509D(j11, obj));
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4675q(i17, m4508C(j11, obj));
                    }
                    break;
                case 56:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4673o(i17, m4509D(j11, obj));
                    }
                    break;
                case 57:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4672n(i17, m4508C(j11, obj));
                    }
                    break;
                case 58:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4587r(i17, ((Boolean) AbstractC1896la.f7806c.m4235k(j11, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        m4512T(i17, unsafe.getObject(obj, j11), c2001u7);
                    }
                    break;
                case 60:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4572C(i17, (InterfaceC1870j8) unsafe.getObject(obj, j11), c1954q8.m4533p(i14));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4671m(i17, (ByteString) unsafe.getObject(obj, j11));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i17, m4508C(j11, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4595z(i17, m4508C(j11, obj));
                    }
                    break;
                case 64:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4591v(i17, m4508C(j11, obj));
                    }
                    break;
                case 65:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4593x(i17, m4509D(j11, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        int iM4508C = m4508C(j11, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i17, (iM4508C >> 31) ^ (iM4508C << 1));
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        long jM4509D = m4509D(j11, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i17, (jM4509D << c11) ^ (jM4509D >> 63));
                    }
                    break;
                case 68:
                    if (c1954q8.m4536u(i17, i14, obj)) {
                        c2001u7.m4674p(i17, unsafe.getObject(obj, j11), c1954q8.m4533p(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i16 = i12;
            iArr = iArr2;
            it = it2;
            i15 = i11;
            entry = entry5;
        }
        Iterator it3 = it;
        while (entry != null) {
            abstractC1807e5.mo4019j(c2001u7, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        ((C1800da) c1954q8.f8017n).getClass();
        ((AbstractC1940p6) obj).unknownFields.m3977e(c2001u7);
    }

    /* JADX INFO: renamed from: S */
    public final void m4528S(C2001u7 c2001u7, int i11, Object obj, int i12) {
        if (obj == null) {
            return;
        }
        this.f8019p.mo3966c(m4532o(i12));
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: a */
    public final void mo4051a(Object obj, Object obj2) {
        Object obj3;
        m4513l(obj);
        obj2.getClass();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f8004a;
            if (i11 >= iArr.length) {
                Object obj4 = obj;
                AbstractC1847h9.m4095l(this.f8017n, obj4, obj2);
                if (this.f8009f) {
                    AbstractC1847h9.m4094k(this.f8018o, obj4, obj2);
                    return;
                }
                return;
            }
            int iM4526Q = m4526Q(i11);
            long j11 = 1048575 & iM4526Q;
            int i12 = iArr[i11];
            switch (m4511P(iM4526Q)) {
                case 0:
                    if (!m4534r(i11, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
                        obj3 = obj;
                        abstractC1884ka.mo4151o(obj3, j11, abstractC1884ka.mo4147g(j11, obj2));
                        m4521K(i11, obj3);
                    }
                    break;
                case 1:
                    if (m4534r(i11, obj2)) {
                        AbstractC1884ka abstractC1884ka2 = AbstractC1896la.f7806c;
                        abstractC1884ka2.mo4152p(obj, j11, abstractC1884ka2.mo4148h(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4299o(obj, j11, AbstractC1896la.f7806c.m4234j(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4299o(obj, j11, AbstractC1896la.f7806c.m4234j(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4299o(obj, j11, AbstractC1896la.f7806c.m4234j(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m4534r(i11, obj2)) {
                        AbstractC1884ka abstractC1884ka3 = AbstractC1896la.f7806c;
                        abstractC1884ka3.mo4149m(obj, j11, abstractC1884ka3.mo4144d(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4300p(j11, obj, AbstractC1896la.f7806c.m4235k(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m4538w(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4300p(j11, obj, AbstractC1896la.f7806c.m4235k(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4299o(obj, j11, AbstractC1896la.f7806c.m4234j(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4298n(obj, j11, AbstractC1896la.f7806c.m4233i(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m4534r(i11, obj2)) {
                        AbstractC1896la.m4299o(obj, j11, AbstractC1896la.f7806c.m4234j(j11, obj2));
                        m4521K(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m4538w(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                case 37:
                case 38:
                case 39:
                case MOCRLang.KOREAN /* 40 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f8016m.mo4353b(j11, obj, obj2);
                    obj3 = obj;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    Class cls = AbstractC1847h9.f7619a;
                    AbstractC1884ka abstractC1884ka4 = AbstractC1896la.f7806c;
                    AbstractC1896la.m4300p(j11, obj, this.f8019p.mo3964a(abstractC1884ka4.m4235k(j11, obj), abstractC1884ka4.m4235k(j11, obj2)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case MOCRLang.RUSSIAN /* 53 */:
                case MOCRLang.SERBIAN /* 54 */:
                case MOCRLang.UKRAINIAN /* 55 */:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m4536u(i12, i11, obj2)) {
                        AbstractC1896la.m4300p(j11, obj, AbstractC1896la.f7806c.m4235k(j11, obj2));
                        m4522L(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m4539x(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                case 64:
                case 65:
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m4536u(i12, i11, obj2)) {
                        AbstractC1896la.m4300p(j11, obj, AbstractC1896la.f7806c.m4235k(j11, obj2));
                        m4522L(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m4539x(i11, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i11 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: b */
    public final void mo4052b(Object obj) {
        if (m4515t(obj)) {
            if (obj instanceof AbstractC1940p6) {
                AbstractC1940p6 abstractC1940p6 = (AbstractC1940p6) obj;
                abstractC1940p6.mo3956x(EnumC1814f0.EDITION_MAX_VALUE);
                abstractC1940p6.memoizedHashCode = 0;
                abstractC1940p6.m4464E();
            }
            int[] iArr = this.f8004a;
            int length = iArr.length;
            for (int i11 = 0; i11 < length; i11 += 3) {
                int iM4526Q = m4526Q(i11);
                long j11 = 1048575 & iM4526Q;
                int iM4511P = m4511P(iM4526Q);
                if (iM4511P != 9) {
                    if (iM4511P != 60 && iM4511P != 68) {
                        switch (iM4511P) {
                            case 17:
                                if (m4534r(i11, obj)) {
                                    m4533p(i11).mo4052b(f8003r.getObject(obj, j11));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                            case 37:
                            case 38:
                            case 39:
                            case MOCRLang.KOREAN /* 40 */:
                            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f8016m.mo4354c(j11, obj);
                                break;
                            case MOCRLang.CYRILLIC /* 50 */:
                                Unsafe unsafe = f8003r;
                                Object object = unsafe.getObject(obj, j11);
                                if (object != null) {
                                    unsafe.putObject(obj, j11, this.f8019p.mo3965b(object));
                                }
                                break;
                        }
                    } else if (m4536u(iArr[i11], i11, obj)) {
                        m4533p(i11).mo4052b(f8003r.getObject(obj, j11));
                    }
                } else if (m4534r(i11, obj)) {
                    m4533p(i11).mo4052b(f8003r.getObject(obj, j11));
                }
            }
            ((C1800da) this.f8017n).getClass();
            C1788ca c1788ca = ((AbstractC1940p6) obj).unknownFields;
            if (c1788ca.f7487e) {
                c1788ca.f7487e = false;
            }
            if (this.f8009f) {
                this.f8018o.mo4015f(obj);
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: c */
    public final boolean mo4053c(Object obj) {
        int i11;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f8013j) {
            int i16 = this.f8012i[i15];
            int[] iArr = this.f8004a;
            int i17 = iArr[i16];
            int iM4526Q = m4526Q(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i21 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f8003r.getInt(obj, i19);
                }
                i12 = i14;
                i11 = i19;
            } else {
                int i22 = i14;
                i11 = i13;
                i12 = i22;
            }
            if ((268435456 & iM4526Q) == 0 || m4535s(obj, i16, i11, i12, i21)) {
                int iM4511P = m4511P(iM4526Q);
                if (iM4511P == 9 || iM4511P == 17) {
                    if (!m4535s(obj, i16, i11, i12, i21)) {
                        continue;
                    } else if (!m4533p(i16).mo4053c(AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj))) {
                    }
                    i15++;
                    i13 = i11;
                    i14 = i12;
                } else {
                    if (iM4511P != 27) {
                        if (iM4511P == 60 || iM4511P == 68) {
                            if (!m4536u(i17, i16, obj)) {
                                continue;
                            } else if (!m4533p(i16).mo4053c(AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj))) {
                            }
                        } else if (iM4511P != 49) {
                            if (iM4511P != 50) {
                                continue;
                            } else {
                                Object objM4235k = AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj);
                                InterfaceC1786c8 interfaceC1786c8 = this.f8019p;
                                if (!interfaceC1786c8.mo3971h(objM4235k).isEmpty()) {
                                    interfaceC1786c8.mo3966c(m4532o(i16));
                                    throw null;
                                }
                            }
                        }
                        i15++;
                        i13 = i11;
                        i14 = i12;
                    }
                    List list = (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i16);
                        for (int i23 = 0; i23 < list.size(); i23++) {
                            if (interfaceC1835g9M4533p.mo4053c(list.get(i23))) {
                            }
                        }
                    }
                    i15++;
                    i13 = i11;
                    i14 = i12;
                }
            }
        }
        return !this.f8009f || this.f8018o.mo4012c(obj).m4347m();
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: d */
    public final Object mo4054d() {
        return this.f8015l.mo4609a(this.f8008e);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: e */
    public final void mo4055e(Object obj, C2001u7 c2001u7) {
        Iterator it;
        Map.Entry entry;
        c2001u7.getClass();
        if (EnumC1764ab.ASCENDING != EnumC1764ab.DESCENDING) {
            m4527R(obj, c2001u7);
            return;
        }
        AbstractC1807e5 abstractC1807e5 = this.f8018o;
        int[] iArr = this.f8004a;
        ((C1800da) this.f8017n).getClass();
        ((AbstractC1940p6) obj).unknownFields.m3977e(c2001u7);
        if (this.f8009f) {
            C1915n5 c1915n5Mo4012c = abstractC1807e5.mo4012c(obj);
            if (c1915n5Mo4012c.f7865a.isEmpty()) {
                it = null;
                entry = null;
            } else {
                C1871j9 c1871j9 = c1915n5Mo4012c.f7865a;
                if (c1871j9.isEmpty()) {
                    it = Collections.emptyIterator();
                } else if (c1915n5Mo4012c.f7867c) {
                    if (c1871j9.f7684f == null) {
                        c1871j9.f7684f = new C1895l9(c1871j9);
                    }
                    it = new C1869j7(c1871j9.f7684f.iterator());
                } else {
                    if (c1871j9.f7684f == null) {
                        c1871j9.f7684f = new C1895l9(c1871j9);
                    }
                    it = c1871j9.f7684f.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iM4526Q = m4526Q(length);
            int i11 = iArr[length];
            while (entry != null && abstractC1807e5.mo4010a(entry) > i11) {
                abstractC1807e5.mo4019j(c2001u7, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (m4511P(iM4526Q)) {
                case 0:
                    if (m4534r(length, obj)) {
                        double dMo4147g = AbstractC1896la.f7806c.mo4147g(iM4526Q & 1048575, obj);
                        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u.getClass();
                        abstractC1993u.mo4593x(i11, Double.doubleToRawLongBits(dMo4147g));
                    }
                    break;
                case 1:
                    if (m4534r(length, obj)) {
                        float fMo4148h = AbstractC1896la.f7806c.mo4148h(iM4526Q & 1048575, obj);
                        AbstractC1993u abstractC1993u2 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u2.getClass();
                        abstractC1993u2.mo4591v(i11, Float.floatToRawIntBits(fMo4148h));
                    }
                    break;
                case 2:
                    if (m4534r(length, obj)) {
                        c2001u7.m4676r(i11, AbstractC1896la.f7806c.m4234j(iM4526Q & 1048575, obj));
                    }
                    break;
                case 3:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i11, AbstractC1896la.f7806c.m4234j(iM4526Q & 1048575, obj));
                    }
                    break;
                case 4:
                    if (m4534r(length, obj)) {
                        c2001u7.m4675q(i11, AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj));
                    }
                    break;
                case 5:
                    if (m4534r(length, obj)) {
                        c2001u7.m4673o(i11, AbstractC1896la.f7806c.m4234j(iM4526Q & 1048575, obj));
                    }
                    break;
                case 6:
                    if (m4534r(length, obj)) {
                        c2001u7.m4672n(i11, AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj));
                    }
                    break;
                case 7:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4587r(i11, AbstractC1896la.f7806c.mo4144d(iM4526Q & 1048575, obj));
                    }
                    break;
                case 8:
                    if (m4534r(length, obj)) {
                        m4512T(i11, AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7);
                    }
                    break;
                case 9:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4572C(i11, (InterfaceC1870j8) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), m4533p(length));
                    }
                    break;
                case 10:
                    if (m4534r(length, obj)) {
                        c2001u7.m4671m(i11, (ByteString) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj));
                    }
                    break;
                case 11:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i11, AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj));
                    }
                    break;
                case 12:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4595z(i11, AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj));
                    }
                    break;
                case 13:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4591v(i11, AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj));
                    }
                    break;
                case 14:
                    if (m4534r(length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4593x(i11, AbstractC1896la.f7806c.m4234j(iM4526Q & 1048575, obj));
                    }
                    break;
                case 15:
                    if (m4534r(length, obj)) {
                        int iM4233i = AbstractC1896la.f7806c.m4233i(iM4526Q & 1048575, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i11, (iM4233i >> 31) ^ (iM4233i << 1));
                    }
                    break;
                case 16:
                    if (m4534r(length, obj)) {
                        long jM4234j = AbstractC1896la.f7806c.m4234j(iM4526Q & 1048575, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i11, (jM4234j << 1) ^ (jM4234j >> 63));
                    }
                    break;
                case 17:
                    if (m4534r(length, obj)) {
                        c2001u7.m4674p(i11, AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), m4533p(length));
                    }
                    break;
                case 18:
                    AbstractC1847h9.m4100q(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 19:
                    AbstractC1847h9.m4104u(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 20:
                    AbstractC1847h9.m4107x(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 21:
                    AbstractC1847h9.m4083F(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 22:
                    AbstractC1847h9.m4106w(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 23:
                    AbstractC1847h9.m4103t(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 24:
                    AbstractC1847h9.m4102s(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 25:
                    AbstractC1847h9.m4098o(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 26:
                    AbstractC1847h9.m4081D(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7);
                    break;
                case 27:
                    AbstractC1847h9.m4108y(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, m4533p(length));
                    break;
                case 28:
                    AbstractC1847h9.m4099p(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7);
                    break;
                case 29:
                    AbstractC1847h9.m4082E(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 30:
                    AbstractC1847h9.m4101r(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 31:
                    AbstractC1847h9.m4109z(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 32:
                    AbstractC1847h9.m4078A(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 33:
                    AbstractC1847h9.m4079B(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 34:
                    AbstractC1847h9.m4080C(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, false);
                    break;
                case 35:
                    AbstractC1847h9.m4100q(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    AbstractC1847h9.m4104u(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 37:
                    AbstractC1847h9.m4107x(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 38:
                    AbstractC1847h9.m4083F(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 39:
                    AbstractC1847h9.m4106w(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    AbstractC1847h9.m4103t(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    AbstractC1847h9.m4102s(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    AbstractC1847h9.m4098o(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 43:
                    AbstractC1847h9.m4082E(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 44:
                    AbstractC1847h9.m4101r(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 45:
                    AbstractC1847h9.m4109z(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 46:
                    AbstractC1847h9.m4078A(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 47:
                    AbstractC1847h9.m4079B(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 48:
                    AbstractC1847h9.m4080C(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, true);
                    break;
                case 49:
                    AbstractC1847h9.m4105v(iArr[length], (List) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7, m4533p(length));
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    m4528S(c2001u7, i11, AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), length);
                    break;
                case 51:
                    if (m4536u(i11, length, obj)) {
                        double dDoubleValue = ((Double) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj)).doubleValue();
                        AbstractC1993u abstractC1993u3 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u3.getClass();
                        abstractC1993u3.mo4593x(i11, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (m4536u(i11, length, obj)) {
                        float fFloatValue = ((Float) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj)).floatValue();
                        AbstractC1993u abstractC1993u4 = (AbstractC1993u) c2001u7.f8139b;
                        abstractC1993u4.getClass();
                        abstractC1993u4.mo4591v(i11, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4676r(i11, m4509D(iM4526Q & 1048575, obj));
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i11, m4509D(iM4526Q & 1048575, obj));
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4675q(i11, m4508C(iM4526Q & 1048575, obj));
                    }
                    break;
                case 56:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4673o(i11, m4509D(iM4526Q & 1048575, obj));
                    }
                    break;
                case 57:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4672n(i11, m4508C(iM4526Q & 1048575, obj));
                    }
                    break;
                case 58:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4587r(i11, ((Boolean) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m4536u(i11, length, obj)) {
                        m4512T(i11, AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), c2001u7);
                    }
                    break;
                case 60:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4572C(i11, (InterfaceC1870j8) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), m4533p(length));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4671m(i11, (ByteString) AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i11, m4508C(iM4526Q & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4595z(i11, m4508C(iM4526Q & 1048575, obj));
                    }
                    break;
                case 64:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4591v(i11, m4508C(iM4526Q & 1048575, obj));
                    }
                    break;
                case 65:
                    if (m4536u(i11, length, obj)) {
                        ((AbstractC1993u) c2001u7.f8139b).mo4593x(i11, m4509D(iM4526Q & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (m4536u(i11, length, obj)) {
                        int iM4508C = m4508C(iM4526Q & 1048575, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4579J(i11, (iM4508C >> 31) ^ (iM4508C << 1));
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m4536u(i11, length, obj)) {
                        long jM4509D = m4509D(iM4526Q & 1048575, obj);
                        ((AbstractC1993u) c2001u7.f8139b).mo4581L(i11, (jM4509D << 1) ^ (jM4509D >> 63));
                    }
                    break;
                case 68:
                    if (m4536u(i11, length, obj)) {
                        c2001u7.m4674p(i11, AbstractC1896la.f7806c.m4235k(iM4526Q & 1048575, obj), m4533p(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            abstractC1807e5.mo4019j(c2001u7, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: f */
    public final void mo4056f(Object obj, byte[] bArr, int i11, int i12, C1849i c1849i) throws C1760a7 {
        m4517F(obj, bArr, i11, i12, 0, c1849i);
    }

    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: g */
    public final int mo4057g(AbstractC1940p6 abstractC1940p6) {
        int i11;
        int iM4762c;
        int[] iArr = this.f8004a;
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM4526Q = m4526Q(i13);
            int i14 = iArr[i13];
            long j11 = 1048575 & iM4526Q;
            int iHashCode = 37;
            switch (m4511P(iM4526Q)) {
                case 0:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(Double.doubleToLongBits(AbstractC1896la.f7806c.mo4147g(j11, abstractC1940p6)));
                    i12 = iM4762c + i11;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iM4762c = Float.floatToIntBits(AbstractC1896la.f7806c.mo4148h(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(AbstractC1896la.f7806c.m4234j(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(AbstractC1896la.f7806c.m4234j(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(AbstractC1896la.f7806c.m4234j(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4761b(AbstractC1896la.f7806c.mo4144d(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iM4762c = ((String) AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6)).hashCode();
                    i12 = iM4762c + i11;
                    break;
                case 9:
                    Object objM4235k = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6);
                    if (objM4235k != null) {
                        iHashCode = objM4235k.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                    i12 = iM4762c + i11;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(AbstractC1896la.f7806c.m4234j(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4233i(j11, abstractC1940p6);
                    i12 = iM4762c + i11;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iM4762c = AbstractC2048y6.m4762c(AbstractC1896la.f7806c.m4234j(j11, abstractC1940p6));
                    i12 = iM4762c + i11;
                    break;
                case 17:
                    Object objM4235k2 = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6);
                    if (objM4235k2 != null) {
                        iHashCode = objM4235k2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                case 37:
                case 38:
                case 39:
                case MOCRLang.KOREAN /* 40 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                    i12 = iM4762c + i11;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    i11 = i12 * 53;
                    iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                    i12 = iM4762c + i11;
                    break;
                case 51:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(Double.doubleToLongBits(((Double) AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6)).doubleValue()));
                        i12 = iM4762c + i11;
                    }
                    break;
                case 52:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = Float.floatToIntBits(((Float) AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6)).floatValue());
                        i12 = iM4762c + i11;
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(m4509D(j11, abstractC1940p6));
                        i12 = iM4762c + i11;
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(m4509D(j11, abstractC1940p6));
                        i12 = iM4762c + i11;
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case 56:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(m4509D(j11, abstractC1940p6));
                        i12 = iM4762c + i11;
                    }
                    break;
                case 57:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case 58:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4761b(((Boolean) AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6)).booleanValue());
                        i12 = iM4762c + i11;
                    }
                    break;
                case 59:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = ((String) AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6)).hashCode();
                        i12 = iM4762c + i11;
                    }
                    break;
                case 60:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                        i12 = iM4762c + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                        i12 = iM4762c + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case 64:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case 65:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(m4509D(j11, abstractC1940p6));
                        i12 = iM4762c + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = m4508C(j11, abstractC1940p6);
                        i12 = iM4762c + i11;
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC2048y6.m4762c(m4509D(j11, abstractC1940p6));
                        i12 = iM4762c + i11;
                    }
                    break;
                case 68:
                    if (m4536u(i14, i13, abstractC1940p6)) {
                        i11 = i12 * 53;
                        iM4762c = AbstractC1896la.f7806c.m4235k(j11, abstractC1940p6).hashCode();
                        i12 = iM4762c + i11;
                    }
                    break;
            }
        }
        ((C1800da) this.f8017n).getClass();
        int iHashCode2 = abstractC1940p6.unknownFields.hashCode() + (i12 * 53);
        if (!this.f8009f) {
            return iHashCode2;
        }
        return this.f8018o.mo4012c(abstractC1940p6).f7865a.hashCode() + (iHashCode2 * 53);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: h */
    public final void mo4058h(java.lang.Object r21, androidx.datastore.preferences.protobuf.C0371k r22, com.google.protobuf.C1795d5 r23) {
        /*
            Method dump skipped, instruction units count: 2062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1954q8.mo4058h(java.lang.Object, androidx.datastore.preferences.protobuf.k, com.google.protobuf.d5):void");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: i */
    public final boolean mo4059i(AbstractC1940p6 abstractC1940p6, AbstractC1940p6 abstractC1940p7) {
        int[] iArr = this.f8004a;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            boolean zM4096m = true;
            if (i11 < length) {
                int iM4526Q = m4526Q(i11);
                long j11 = iM4526Q & 1048575;
                switch (m4511P(iM4526Q)) {
                    case 0:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka = AbstractC1896la.f7806c;
                            if (Double.doubleToLongBits(abstractC1884ka.mo4147g(j11, abstractC1940p6)) != Double.doubleToLongBits(abstractC1884ka.mo4147g(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka2 = AbstractC1896la.f7806c;
                            if (Float.floatToIntBits(abstractC1884ka2.mo4148h(j11, abstractC1940p6)) != Float.floatToIntBits(abstractC1884ka2.mo4148h(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka3 = AbstractC1896la.f7806c;
                            if (abstractC1884ka3.m4234j(j11, abstractC1940p6) != abstractC1884ka3.m4234j(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka4 = AbstractC1896la.f7806c;
                            if (abstractC1884ka4.m4234j(j11, abstractC1940p6) != abstractC1884ka4.m4234j(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka5 = AbstractC1896la.f7806c;
                            if (abstractC1884ka5.m4233i(j11, abstractC1940p6) != abstractC1884ka5.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka6 = AbstractC1896la.f7806c;
                            if (abstractC1884ka6.m4234j(j11, abstractC1940p6) != abstractC1884ka6.m4234j(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka7 = AbstractC1896la.f7806c;
                            if (abstractC1884ka7.m4233i(j11, abstractC1940p6) != abstractC1884ka7.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka8 = AbstractC1896la.f7806c;
                            if (abstractC1884ka8.mo4144d(j11, abstractC1940p6) != abstractC1884ka8.mo4144d(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka9 = AbstractC1896la.f7806c;
                            if (!AbstractC1847h9.m4096m(abstractC1884ka9.m4235k(j11, abstractC1940p6), abstractC1884ka9.m4235k(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka10 = AbstractC1896la.f7806c;
                            if (!AbstractC1847h9.m4096m(abstractC1884ka10.m4235k(j11, abstractC1940p6), abstractC1884ka10.m4235k(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka11 = AbstractC1896la.f7806c;
                            if (!AbstractC1847h9.m4096m(abstractC1884ka11.m4235k(j11, abstractC1940p6), abstractC1884ka11.m4235k(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka12 = AbstractC1896la.f7806c;
                            if (abstractC1884ka12.m4233i(j11, abstractC1940p6) != abstractC1884ka12.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka13 = AbstractC1896la.f7806c;
                            if (abstractC1884ka13.m4233i(j11, abstractC1940p6) != abstractC1884ka13.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka14 = AbstractC1896la.f7806c;
                            if (abstractC1884ka14.m4233i(j11, abstractC1940p6) != abstractC1884ka14.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka15 = AbstractC1896la.f7806c;
                            if (abstractC1884ka15.m4234j(j11, abstractC1940p6) != abstractC1884ka15.m4234j(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka16 = AbstractC1896la.f7806c;
                            if (abstractC1884ka16.m4233i(j11, abstractC1940p6) != abstractC1884ka16.m4233i(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka17 = AbstractC1896la.f7806c;
                            if (abstractC1884ka17.m4234j(j11, abstractC1940p6) != abstractC1884ka17.m4234j(j11, abstractC1940p7)) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m4529k(abstractC1940p6, abstractC1940p7, i11)) {
                            zM4096m = false;
                        } else {
                            AbstractC1884ka abstractC1884ka18 = AbstractC1896la.f7806c;
                            if (!AbstractC1847h9.m4096m(abstractC1884ka18.m4235k(j11, abstractC1940p6), abstractC1884ka18.m4235k(j11, abstractC1940p7))) {
                                zM4096m = false;
                            }
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    case 37:
                    case 38:
                    case 39:
                    case MOCRLang.KOREAN /* 40 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        AbstractC1884ka abstractC1884ka19 = AbstractC1896la.f7806c;
                        zM4096m = AbstractC1847h9.m4096m(abstractC1884ka19.m4235k(j11, abstractC1940p6), abstractC1884ka19.m4235k(j11, abstractC1940p7));
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        AbstractC1884ka abstractC1884ka20 = AbstractC1896la.f7806c;
                        zM4096m = AbstractC1847h9.m4096m(abstractC1884ka20.m4235k(j11, abstractC1940p6), abstractC1884ka20.m4235k(j11, abstractC1940p7));
                        break;
                    case 51:
                    case 52:
                    case MOCRLang.RUSSIAN /* 53 */:
                    case MOCRLang.SERBIAN /* 54 */:
                    case MOCRLang.UKRAINIAN /* 55 */:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    case 64:
                    case 65:
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    case 68:
                        long j12 = iArr[i11 + 2] & 1048575;
                        AbstractC1884ka abstractC1884ka21 = AbstractC1896la.f7806c;
                        if (abstractC1884ka21.m4233i(j12, abstractC1940p6) != abstractC1884ka21.m4233i(j12, abstractC1940p7) || !AbstractC1847h9.m4096m(abstractC1884ka21.m4235k(j11, abstractC1940p6), abstractC1884ka21.m4235k(j11, abstractC1940p7))) {
                            zM4096m = false;
                        }
                        break;
                }
                if (zM4096m) {
                    i11 += 3;
                }
            } else {
                C1800da c1800da = (C1800da) this.f8017n;
                c1800da.getClass();
                C1788ca c1788ca = abstractC1940p6.unknownFields;
                c1800da.getClass();
                if (c1788ca.equals(abstractC1940p7.unknownFields)) {
                    if (!this.f8009f) {
                        return true;
                    }
                    AbstractC1807e5 abstractC1807e5 = this.f8018o;
                    return abstractC1807e5.mo4012c(abstractC1940p6).equals(abstractC1807e5.mo4012c(abstractC1940p7));
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x03aa  */
    @Override // com.google.protobuf.InterfaceC1835g9
    /* JADX INFO: renamed from: j */
    public final int mo4060j(AbstractC1801e abstractC1801e) {
        int i11;
        int iM4644l;
        int iM4644l2;
        int iM4644l3;
        int iM4646n;
        int iM4638f;
        int iM4644l4;
        int iM4635c;
        int iM4644l5;
        int iMo3995j;
        int iM4645m;
        int iM4644l6;
        int iM4639g;
        int iM4644l7;
        int iM4645m2;
        int iM4644l8;
        int iMo3995j2;
        int iM4086c;
        int iM4644l9;
        int size;
        int iM4092i;
        int iM4644l10;
        int iM4644l11;
        int size2;
        int iM4644l12;
        int iM4645m3;
        int iMo3995j3;
        int iM4644l13;
        int iM4644l14;
        int iM4646n2;
        C1954q8 c1954q8 = this;
        AbstractC1801e abstractC1801e2 = abstractC1801e;
        Unsafe unsafe = f8003r;
        int i12 = 0;
        int i13 = 0;
        int iM4636d = 0;
        int i14 = 1048575;
        while (true) {
            int[] iArr = c1954q8.f8004a;
            if (i12 >= iArr.length) {
                ((C1800da) c1954q8.f8017n).getClass();
                int iM3975b = ((AbstractC1940p6) abstractC1801e2).unknownFields.m3975b() + iM4636d;
                return c1954q8.f8009f ? c1954q8.f8018o.mo4012c(abstractC1801e2).m4345k() + iM3975b : iM3975b;
            }
            int iM4526Q = c1954q8.m4526Q(i12);
            int iM4511P = m4511P(iM4526Q);
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & 1048575;
            if (iM4511P <= 17) {
                if (i17 != i14) {
                    i13 = i17 == 1048575 ? 0 : unsafe.getInt(abstractC1801e2, i17);
                    i14 = i17;
                }
                i11 = 1 << (i16 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM4526Q & 1048575;
            if (iM4511P < EnumC1951q5.DOUBLE_LIST_PACKED.m4489a() || iM4511P > EnumC1951q5.SINT64_LIST_PACKED.m4489a()) {
                i17 = 0;
            }
            boolean z9 = c1954q8.f8011h;
            switch (iM4511P) {
                case 0:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l + 8;
                        iM4636d += iM4086c;
                    }
                    break;
                case 1:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l2 = AbstractC1993u.m4644l(i15);
                        iM4635c = iM4644l2 + 4;
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 2:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        long j12 = unsafe.getLong(abstractC1801e2, j11);
                        iM4644l3 = AbstractC1993u.m4644l(i15);
                        iM4646n = AbstractC1993u.m4646n(j12);
                        iM4636d += iM4646n + iM4644l3;
                    }
                    c1954q8 = this;
                    break;
                case 3:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        long j13 = unsafe.getLong(abstractC1801e2, j11);
                        iM4644l3 = AbstractC1993u.m4644l(i15);
                        iM4646n = AbstractC1993u.m4646n(j13);
                        iM4636d += iM4646n + iM4644l3;
                    }
                    c1954q8 = this;
                    break;
                case 4:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4638f = AbstractC1993u.m4638f(i15, unsafe.getInt(abstractC1801e2, j11));
                        iM4636d += iM4638f;
                    }
                    c1954q8 = this;
                    break;
                case 5:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l4 = AbstractC1993u.m4644l(i15);
                        iM4635c = iM4644l4 + 8;
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 6:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l2 = AbstractC1993u.m4644l(i15);
                        iM4635c = iM4644l2 + 4;
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 7:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4635c = AbstractC1993u.m4635c(i15);
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 8:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        Object object = unsafe.getObject(abstractC1801e2, j11);
                        iM4636d = (object instanceof ByteString ? AbstractC1993u.m4636d(i15, (ByteString) object) : AbstractC1993u.m4643k((String) object) + AbstractC1993u.m4644l(i15)) + iM4636d;
                    }
                    c1954q8 = this;
                    break;
                case 9:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        Object object2 = unsafe.getObject(abstractC1801e2, j11);
                        InterfaceC1835g9 interfaceC1835g9M4533p = c1954q8.m4533p(i12);
                        Class cls = AbstractC1847h9.f7619a;
                        if (object2 instanceof C1881k7) {
                            iM4644l6 = AbstractC1993u.m4644l(i15);
                            iM4639g = AbstractC1993u.m4639g((C1881k7) object2);
                            iM4086c = iM4639g + iM4644l6;
                            iM4636d += iM4086c;
                        } else {
                            iM4644l5 = AbstractC1993u.m4644l(i15);
                            iMo3995j = ((AbstractC1801e) ((InterfaceC1870j8) object2)).mo3995j(interfaceC1835g9M4533p);
                            iM4645m = AbstractC1993u.m4645m(iMo3995j);
                            iM4086c = iM4645m + iMo3995j + iM4644l5;
                            iM4636d += iM4086c;
                        }
                    }
                    break;
                case 10:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4638f = AbstractC1993u.m4636d(i15, (ByteString) unsafe.getObject(abstractC1801e2, j11));
                        iM4636d += iM4638f;
                    }
                    c1954q8 = this;
                    break;
                case 11:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        int i18 = unsafe.getInt(abstractC1801e2, j11);
                        iM4644l7 = AbstractC1993u.m4644l(i15);
                        iM4645m2 = AbstractC1993u.m4645m(i18);
                        iM4638f = iM4645m2 + iM4644l7;
                        iM4636d += iM4638f;
                    }
                    c1954q8 = this;
                    break;
                case 12:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4638f = AbstractC1993u.m4637e(i15, unsafe.getInt(abstractC1801e2, j11));
                        iM4636d += iM4638f;
                    }
                    c1954q8 = this;
                    break;
                case 13:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l2 = AbstractC1993u.m4644l(i15);
                        iM4635c = iM4644l2 + 4;
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 14:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        iM4644l4 = AbstractC1993u.m4644l(i15);
                        iM4635c = iM4644l4 + 8;
                        iM4636d += iM4635c;
                    }
                    c1954q8 = this;
                    abstractC1801e2 = abstractC1801e;
                    break;
                case 15:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        int i19 = unsafe.getInt(abstractC1801e2, j11);
                        iM4644l7 = AbstractC1993u.m4644l(i15);
                        iM4645m2 = AbstractC1993u.m4641i(i19);
                        iM4638f = iM4645m2 + iM4644l7;
                        iM4636d += iM4638f;
                    }
                    c1954q8 = this;
                    break;
                case 16:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        long j14 = unsafe.getLong(abstractC1801e2, j11);
                        iM4644l3 = AbstractC1993u.m4644l(i15);
                        iM4646n = AbstractC1993u.m4642j(j14);
                        iM4636d += iM4646n + iM4644l3;
                    }
                    c1954q8 = this;
                    break;
                case 17:
                    if (c1954q8.m4535s(abstractC1801e2, i12, i14, i13, i11)) {
                        InterfaceC1870j8 interfaceC1870j8 = (InterfaceC1870j8) unsafe.getObject(abstractC1801e2, j11);
                        InterfaceC1835g9 interfaceC1835g9M4533p2 = c1954q8.m4533p(i12);
                        iM4644l8 = AbstractC1993u.m4644l(i15) * 2;
                        iMo3995j2 = ((AbstractC1801e) interfaceC1870j8).mo3995j(interfaceC1835g9M4533p2);
                        iM4086c = iMo3995j2 + iM4644l8;
                        iM4636d += iM4086c;
                    }
                    break;
                case 18:
                    iM4086c = AbstractC1847h9.m4086c(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 19:
                    iM4086c = AbstractC1847h9.m4085b(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls2 = AbstractC1847h9.f7619a;
                    if (list.size() == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4644l9 = (AbstractC1993u.m4644l(i15) * list.size()) + AbstractC1847h9.m4088e(list);
                    }
                    iM4636d += iM4644l9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls3 = AbstractC1847h9.f7619a;
                    size = list2.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4092i(list2);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls4 = AbstractC1847h9.f7619a;
                    size = list3.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4087d(list3);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 23:
                    iM4086c = AbstractC1847h9.m4086c(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 24:
                    iM4086c = AbstractC1847h9.m4085b(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls5 = AbstractC1847h9.f7619a;
                    int size3 = list4.size();
                    iM4636d += size3 == 0 ? 0 : AbstractC1993u.m4635c(i15) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls6 = AbstractC1847h9.f7619a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4644l9 = AbstractC1993u.m4644l(i15) * size4;
                        if (list5 instanceof InterfaceC1905m7) {
                            InterfaceC1905m7 interfaceC1905m7 = (InterfaceC1905m7) list5;
                            for (int i21 = 0; i21 < size4; i21++) {
                                Object objMo4064p = interfaceC1905m7.mo4064p(i21);
                                if (objMo4064p instanceof ByteString) {
                                    int size5 = ((ByteString) objMo4064p).size();
                                    iM4644l9 = AbstractC1993u.m4645m(size5) + size5 + iM4644l9;
                                } else {
                                    iM4644l9 = AbstractC1993u.m4643k((String) objMo4064p) + iM4644l9;
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size4; i22++) {
                                Object obj = list5.get(i22);
                                if (obj instanceof ByteString) {
                                    int size6 = ((ByteString) obj).size();
                                    iM4644l9 = AbstractC1993u.m4645m(size6) + size6 + iM4644l9;
                                } else {
                                    iM4644l9 = AbstractC1993u.m4643k((String) obj) + iM4644l9;
                                }
                            }
                        }
                    }
                    iM4636d += iM4644l9;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC1801e2, j11);
                    InterfaceC1835g9 interfaceC1835g9M4533p3 = c1954q8.m4533p(i12);
                    Class cls7 = AbstractC1847h9.f7619a;
                    int size7 = list6.size();
                    if (size7 == 0) {
                        iM4644l11 = 0;
                    } else {
                        iM4644l11 = AbstractC1993u.m4644l(i15) * size7;
                        for (int i23 = 0; i23 < size7; i23++) {
                            Object obj2 = list6.get(i23);
                            if (obj2 instanceof C1881k7) {
                                iM4644l11 = AbstractC1993u.m4639g((C1881k7) obj2) + iM4644l11;
                            } else {
                                int iMo3995j4 = ((AbstractC1801e) ((InterfaceC1870j8) obj2)).mo3995j(interfaceC1835g9M4533p3);
                                iM4644l11 = AbstractC1993u.m4645m(iMo3995j4) + iMo3995j4 + iM4644l11;
                            }
                        }
                    }
                    iM4636d += iM4644l11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls8 = AbstractC1847h9.f7619a;
                    int size8 = list7.size();
                    if (size8 == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4644l9 = AbstractC1993u.m4644l(i15) * size8;
                        for (int i24 = 0; i24 < list7.size(); i24++) {
                            int size9 = ((ByteString) list7.get(i24)).size();
                            iM4644l9 += AbstractC1993u.m4645m(size9) + size9;
                        }
                    }
                    iM4636d += iM4644l9;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls9 = AbstractC1847h9.f7619a;
                    size = list8.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4091h(list8);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls10 = AbstractC1847h9.f7619a;
                    size = list9.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4084a(list9);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 31:
                    iM4086c = AbstractC1847h9.m4085b(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 32:
                    iM4086c = AbstractC1847h9.m4086c(i15, (List) unsafe.getObject(abstractC1801e2, j11));
                    iM4636d += iM4086c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls11 = AbstractC1847h9.f7619a;
                    size = list10.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4089f(list10);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls12 = AbstractC1847h9.f7619a;
                    size = list11.size();
                    if (size == 0) {
                        iM4644l9 = 0;
                    } else {
                        iM4092i = AbstractC1847h9.m4090g(list11);
                        iM4644l10 = AbstractC1993u.m4644l(i15);
                        iM4644l9 = (iM4644l10 * size) + iM4092i;
                    }
                    iM4636d += iM4644l9;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls13 = AbstractC1847h9.f7619a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    List list13 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls14 = AbstractC1847h9.f7619a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 37:
                    size2 = AbstractC1847h9.m4088e((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 38:
                    size2 = AbstractC1847h9.m4092i((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 39:
                    size2 = AbstractC1847h9.m4087d((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    List list14 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls15 = AbstractC1847h9.f7619a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    List list15 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls16 = AbstractC1847h9.f7619a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls17 = AbstractC1847h9.f7619a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 43:
                    size2 = AbstractC1847h9.m4091h((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 44:
                    size2 = AbstractC1847h9.m4084a((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls18 = AbstractC1847h9.f7619a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC1801e2, j11);
                    Class cls19 = AbstractC1847h9.f7619a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 47:
                    size2 = AbstractC1847h9.m4089f((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 48:
                    size2 = AbstractC1847h9.m4090g((List) unsafe.getObject(abstractC1801e2, j11));
                    if (size2 > 0) {
                        if (z9) {
                            unsafe.putInt(abstractC1801e2, i17, size2);
                        }
                        iM4644l12 = AbstractC1993u.m4644l(i15);
                        iM4645m3 = AbstractC1993u.m4645m(size2);
                        iM4636d += iM4645m3 + iM4644l12 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC1801e2, j11);
                    InterfaceC1835g9 interfaceC1835g9M4533p4 = c1954q8.m4533p(i12);
                    Class cls20 = AbstractC1847h9.f7619a;
                    int size10 = list19.size();
                    if (size10 == 0) {
                        iMo3995j3 = 0;
                    } else {
                        iMo3995j3 = 0;
                        for (int i25 = 0; i25 < size10; i25++) {
                            iMo3995j3 += ((AbstractC1801e) ((InterfaceC1870j8) list19.get(i25))).mo3995j(interfaceC1835g9M4533p4) + (AbstractC1993u.m4644l(i15) * 2);
                        }
                    }
                    iM4636d += iMo3995j3;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    c1954q8.f8019p.mo3969f(i15, unsafe.getObject(abstractC1801e2, j11), c1954q8.m4532o(i12));
                    break;
                case 51:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l + 8;
                        iM4636d += iM4086c;
                    }
                    break;
                case 52:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l13 = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l13 + 4;
                        iM4636d += iM4086c;
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        long jM4509D = m4509D(j11, abstractC1801e2);
                        iM4644l14 = AbstractC1993u.m4644l(i15);
                        iM4646n2 = AbstractC1993u.m4646n(jM4509D);
                        iM4636d += iM4646n2 + iM4644l14;
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        long jM4509D2 = m4509D(j11, abstractC1801e2);
                        iM4644l14 = AbstractC1993u.m4644l(i15);
                        iM4646n2 = AbstractC1993u.m4646n(jM4509D2);
                        iM4636d += iM4646n2 + iM4644l14;
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4086c = AbstractC1993u.m4638f(i15, m4508C(j11, abstractC1801e2));
                        iM4636d += iM4086c;
                    }
                    break;
                case 56:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l + 8;
                        iM4636d += iM4086c;
                    }
                    break;
                case 57:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l13 = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l13 + 4;
                        iM4636d += iM4086c;
                    }
                    break;
                case 58:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4086c = AbstractC1993u.m4635c(i15);
                        iM4636d += iM4086c;
                    }
                    break;
                case 59:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        Object object3 = unsafe.getObject(abstractC1801e2, j11);
                        iM4636d = (object3 instanceof ByteString ? AbstractC1993u.m4636d(i15, (ByteString) object3) : AbstractC1993u.m4643k((String) object3) + AbstractC1993u.m4644l(i15)) + iM4636d;
                    }
                    break;
                case 60:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        Object object4 = unsafe.getObject(abstractC1801e2, j11);
                        InterfaceC1835g9 interfaceC1835g9M4533p5 = c1954q8.m4533p(i12);
                        Class cls21 = AbstractC1847h9.f7619a;
                        if (object4 instanceof C1881k7) {
                            iM4644l6 = AbstractC1993u.m4644l(i15);
                            iM4639g = AbstractC1993u.m4639g((C1881k7) object4);
                            iM4086c = iM4639g + iM4644l6;
                            iM4636d += iM4086c;
                        } else {
                            iM4644l5 = AbstractC1993u.m4644l(i15);
                            iMo3995j = ((AbstractC1801e) ((InterfaceC1870j8) object4)).mo3995j(interfaceC1835g9M4533p5);
                            iM4645m = AbstractC1993u.m4645m(iMo3995j);
                            iM4086c = iM4645m + iMo3995j + iM4644l5;
                            iM4636d += iM4086c;
                        }
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4086c = AbstractC1993u.m4636d(i15, (ByteString) unsafe.getObject(abstractC1801e2, j11));
                        iM4636d += iM4086c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        int iM4508C = m4508C(j11, abstractC1801e2);
                        iM4644l6 = AbstractC1993u.m4644l(i15);
                        iM4639g = AbstractC1993u.m4645m(iM4508C);
                        iM4086c = iM4639g + iM4644l6;
                        iM4636d += iM4086c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4086c = AbstractC1993u.m4637e(i15, m4508C(j11, abstractC1801e2));
                        iM4636d += iM4086c;
                    }
                    break;
                case 64:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l13 = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l13 + 4;
                        iM4636d += iM4086c;
                    }
                    break;
                case 65:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        iM4644l = AbstractC1993u.m4644l(i15);
                        iM4086c = iM4644l + 8;
                        iM4636d += iM4086c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        int iM4508C2 = m4508C(j11, abstractC1801e2);
                        iM4644l6 = AbstractC1993u.m4644l(i15);
                        iM4639g = AbstractC1993u.m4641i(iM4508C2);
                        iM4086c = iM4639g + iM4644l6;
                        iM4636d += iM4086c;
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        long jM4509D3 = m4509D(j11, abstractC1801e2);
                        iM4644l14 = AbstractC1993u.m4644l(i15);
                        iM4646n2 = AbstractC1993u.m4642j(jM4509D3);
                        iM4636d += iM4646n2 + iM4644l14;
                    }
                    break;
                case 68:
                    if (c1954q8.m4536u(i15, i12, abstractC1801e2)) {
                        InterfaceC1870j8 interfaceC1870j9 = (InterfaceC1870j8) unsafe.getObject(abstractC1801e2, j11);
                        InterfaceC1835g9 interfaceC1835g9M4533p6 = c1954q8.m4533p(i12);
                        iM4644l8 = AbstractC1993u.m4644l(i15) * 2;
                        iMo3995j2 = ((AbstractC1801e) interfaceC1870j9).mo3995j(interfaceC1835g9M4533p6);
                        iM4086c = iMo3995j2 + iM4644l8;
                        iM4636d += iM4086c;
                    }
                    break;
            }
            i12 += 3;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4529k(AbstractC1940p6 abstractC1940p6, AbstractC1940p6 abstractC1940p7, int i11) {
        return m4534r(i11, abstractC1940p6) == m4534r(i11, abstractC1940p7);
    }

    /* JADX INFO: renamed from: m */
    public final void m4530m(Object obj, int i11, Object obj2, AbstractC2027w9 abstractC2027w9, Object obj3) {
        int i12 = this.f8004a[i11];
        Object objM4235k = AbstractC1896la.f7806c.m4235k(m4526Q(i11) & 1048575, obj);
        if (objM4235k == null || m4531n(i11) == null) {
            return;
        }
        InterfaceC1786c8 interfaceC1786c8 = this.f8019p;
        interfaceC1786c8.mo3967d(objM4235k);
        interfaceC1786c8.mo3966c(m4532o(i11));
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC2012v6 m4531n(int i11) {
        return (InterfaceC2012v6) this.f8005b[AbstractC0073a.m150b(i11, 3, 2, 1)];
    }

    /* JADX INFO: renamed from: o */
    public final Object m4532o(int i11) {
        return this.f8005b[(i11 / 3) * 2];
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1835g9 m4533p(int i11) {
        int i12 = (i11 / 3) * 2;
        Object[] objArr = this.f8005b;
        InterfaceC1835g9 interfaceC1835g9 = (InterfaceC1835g9) objArr[i12];
        if (interfaceC1835g9 != null) {
            return interfaceC1835g9;
        }
        InterfaceC1835g9 interfaceC1835g9M4781a = C2062z8.f8351c.m4781a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC1835g9M4781a;
        return interfaceC1835g9M4781a;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m4534r(int i11, Object obj) {
        int i12 = this.f8004a[i11 + 2];
        long j11 = i12 & 1048575;
        if (j11 == 1048575) {
            int iM4526Q = m4526Q(i11);
            long j12 = iM4526Q & 1048575;
            switch (m4511P(iM4526Q)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC1896la.f7806c.mo4147g(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC1896la.f7806c.mo4148h(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC1896la.f7806c.m4234j(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC1896la.f7806c.m4234j(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC1896la.f7806c.m4234j(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC1896la.f7806c.mo4144d(j12, obj);
                case 8:
                    Object objM4235k = AbstractC1896la.f7806c.m4235k(j12, obj);
                    if (objM4235k instanceof String) {
                        return !((String) objM4235k).isEmpty();
                    }
                    if (objM4235k instanceof ByteString) {
                        return !ByteString.f7388b.equals(objM4235k);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC1896la.f7806c.m4235k(j12, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !ByteString.f7388b.equals(AbstractC1896la.f7806c.m4235k(j12, obj));
                case 11:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC1896la.f7806c.m4234j(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC1896la.f7806c.m4233i(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC1896la.f7806c.m4234j(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC1896la.f7806c.m4235k(j12, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i12 >>> 20)) & AbstractC1896la.f7806c.m4233i(j11, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m4535s(Object obj, int i11, int i12, int i13, int i14) {
        if (i12 == 1048575) {
            return m4534r(i11, obj);
        }
        return (i13 & i14) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m4536u(int i11, int i12, Object obj) {
        return AbstractC1896la.f7806c.m4233i((long) (this.f8004a[i12 + 2] & 1048575), obj) == i11;
    }

    /* JADX INFO: renamed from: v */
    public final void m4537v(Object obj, int i11, Object obj2, C1795d5 c1795d5, C0371k c0371k) {
        long jM4526Q = m4526Q(i11) & 1048575;
        Object objM4235k = AbstractC1896la.f7806c.m4235k(jM4526Q, obj);
        InterfaceC1786c8 interfaceC1786c8 = this.f8019p;
        if (objM4235k == null) {
            objM4235k = interfaceC1786c8.mo3968e(obj2);
            AbstractC1896la.m4300p(jM4526Q, obj, objM4235k);
        } else if (interfaceC1786c8.mo3970g(objM4235k)) {
            Object objMo3968e = interfaceC1786c8.mo3968e(obj2);
            interfaceC1786c8.mo3964a(objMo3968e, objM4235k);
            AbstractC1896la.m4300p(jM4526Q, obj, objMo3968e);
            objM4235k = objMo3968e;
        }
        interfaceC1786c8.mo3967d(objM4235k);
        interfaceC1786c8.mo3966c(obj2);
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public final void m4538w(int i11, Object obj, Object obj2) {
        if (m4534r(i11, obj2)) {
            long jM4526Q = m4526Q(i11) & 1048575;
            Unsafe unsafe = f8003r;
            Object object = unsafe.getObject(obj2, jM4526Q);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f8004a[i11] + " is present but null: " + obj2);
            }
            InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i11);
            if (!m4534r(i11, obj)) {
                if (m4515t(object)) {
                    Object objMo4054d = interfaceC1835g9M4533p.mo4054d();
                    interfaceC1835g9M4533p.mo4051a(objMo4054d, object);
                    unsafe.putObject(obj, jM4526Q, objMo4054d);
                } else {
                    unsafe.putObject(obj, jM4526Q, object);
                }
                m4521K(i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4526Q);
            if (!m4515t(object2)) {
                Object objMo4054d2 = interfaceC1835g9M4533p.mo4054d();
                interfaceC1835g9M4533p.mo4051a(objMo4054d2, object2);
                unsafe.putObject(obj, jM4526Q, objMo4054d2);
                object2 = objMo4054d2;
            }
            interfaceC1835g9M4533p.mo4051a(object2, object);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4539x(int i11, Object obj, Object obj2) {
        int[] iArr = this.f8004a;
        int i12 = iArr[i11];
        if (m4536u(i12, i11, obj2)) {
            long jM4526Q = m4526Q(i11) & 1048575;
            Unsafe unsafe = f8003r;
            Object object = unsafe.getObject(obj2, jM4526Q);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i11] + " is present but null: " + obj2);
            }
            InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i11);
            if (!m4536u(i12, i11, obj)) {
                if (m4515t(object)) {
                    Object objMo4054d = interfaceC1835g9M4533p.mo4054d();
                    interfaceC1835g9M4533p.mo4051a(objMo4054d, object);
                    unsafe.putObject(obj, jM4526Q, objMo4054d);
                } else {
                    unsafe.putObject(obj, jM4526Q, object);
                }
                m4522L(i12, i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM4526Q);
            if (!m4515t(object2)) {
                Object objMo4054d2 = interfaceC1835g9M4533p.mo4054d();
                interfaceC1835g9M4533p.mo4051a(objMo4054d2, object2);
                unsafe.putObject(obj, jM4526Q, objMo4054d2);
                object2 = objMo4054d2;
            }
            interfaceC1835g9M4533p.mo4051a(object2, object);
        }
    }

    /* JADX INFO: renamed from: y */
    public final Object m4540y(int i11, Object obj) {
        InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i11);
        long jM4526Q = m4526Q(i11) & 1048575;
        if (!m4534r(i11, obj)) {
            return interfaceC1835g9M4533p.mo4054d();
        }
        Object object = f8003r.getObject(obj, jM4526Q);
        if (m4515t(object)) {
            return object;
        }
        Object objMo4054d = interfaceC1835g9M4533p.mo4054d();
        if (object != null) {
            interfaceC1835g9M4533p.mo4051a(objMo4054d, object);
        }
        return objMo4054d;
    }

    /* JADX INFO: renamed from: z */
    public final Object m4541z(int i11, int i12, Object obj) {
        InterfaceC1835g9 interfaceC1835g9M4533p = m4533p(i12);
        if (!m4536u(i11, i12, obj)) {
            return interfaceC1835g9M4533p.mo4054d();
        }
        Object object = f8003r.getObject(obj, m4526Q(i12) & 1048575);
        if (m4515t(object)) {
            return object;
        }
        Object objMo4054d = interfaceC1835g9M4533p.mo4054d();
        if (object != null) {
            interfaceC1835g9M4533p.mo4051a(objMo4054d, object);
        }
        return objMo4054d;
    }
}
