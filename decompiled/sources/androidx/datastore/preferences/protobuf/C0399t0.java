package androidx.datastore.preferences.protobuf;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.shaded.google.protobuf.C3495r0;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p004a3.AbstractC0073a;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0399t0 implements InterfaceC0352d1 {

    /* JADX INFO: renamed from: n */
    public static final int[] f1728n = new int[0];

    /* JADX INFO: renamed from: o */
    public static final Unsafe f1729o = AbstractC0391q1.m1180i();

    /* JADX INFO: renamed from: a */
    public final int[] f1730a;

    /* JADX INFO: renamed from: b */
    public final Object[] f1731b;

    /* JADX INFO: renamed from: c */
    public final int f1732c;

    /* JADX INFO: renamed from: d */
    public final int f1733d;

    /* JADX INFO: renamed from: e */
    public final AbstractC0340a f1734e;

    /* JADX INFO: renamed from: f */
    public final boolean f1735f;

    /* JADX INFO: renamed from: g */
    public final int[] f1736g;

    /* JADX INFO: renamed from: h */
    public final int f1737h;

    /* JADX INFO: renamed from: i */
    public final int f1738i;

    /* JADX INFO: renamed from: j */
    public final C0405v0 f1739j;

    /* JADX INFO: renamed from: k */
    public final C0363h0 f1740k;

    /* JADX INFO: renamed from: l */
    public final C0376l1 f1741l;

    /* JADX INFO: renamed from: m */
    public final C0387p0 f1742m;

    public C0399t0(int[] iArr, Object[] objArr, int i11, int i12, AbstractC0340a abstractC0340a, int[] iArr2, int i13, int i14, C0405v0 c0405v0, C0363h0 c0363h0, C0376l1 c0376l1, C0386p c0386p, C0387p0 c0387p0) {
        this.f1730a = iArr;
        this.f1731b = objArr;
        this.f1732c = i11;
        this.f1733d = i12;
        this.f1735f = abstractC0340a instanceof AbstractC0341a0;
        this.f1736g = iArr2;
        this.f1737h = i13;
        this.f1738i = i14;
        this.f1739j = c0405v0;
        this.f1740k = c0363h0;
        this.f1741l = c0376l1;
        this.f1734e = abstractC0340a;
        this.f1742m = c0387p0;
    }

    /* JADX INFO: renamed from: F */
    public static Field m1194F(String str, Class cls) {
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

    /* JADX INFO: renamed from: K */
    public static int m1195K(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: O */
    public static void m1196O(int i11, Object obj, C0375l0 c0375l0) throws IOException {
        if (!(obj instanceof String)) {
            c0375l0.m1112a(i11, (C0356f) obj);
        } else {
            ((C0377m) c0375l0.f1688a).m1121A(i11, (String) obj);
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m1197p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0341a0) {
            return ((AbstractC0341a0) obj).m893g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0362  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c3  */
    /* JADX INFO: renamed from: w */
    public static C0399t0 m1198w(C0349c1 c0349c1, C0405v0 c0405v0, C0363h0 c0363h0, C0376l1 c0376l1, C0386p c0386p, C0387p0 c0387p0) {
        int i11;
        int iCharAt;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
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
        Object[] objArr;
        int i27;
        int i28;
        int i29;
        int i31;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i32;
        int i33;
        Field fieldM1194F;
        int i34;
        char cCharAt9;
        int i35;
        Field fieldM1194F2;
        Field fieldM1194F3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        int i39;
        char cCharAt12;
        int i41;
        char cCharAt13;
        String str = c0349c1.f1623b;
        int length = str.length();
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
                i41 = i43 + 1;
                cCharAt13 = str.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            iCharAt2 = i44 | (cCharAt13 << i45);
            i43 = i41;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            i16 = 0;
            iCharAt = 0;
            i12 = 0;
            i15 = 0;
            i17 = 0;
            iArr = f1728n;
            i14 = 0;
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
            i14 = iCharAt3;
            i43 = i68;
            iArr = iArr2;
            i15 = iCharAt6;
            i16 = i71;
            i17 = iCharAt9;
        }
        Unsafe unsafe = f1729o;
        Object[] objArr2 = c0349c1.f1624c;
        Class<?> cls = c0349c1.f1622a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[iCharAt * 2];
        int i73 = i17 + i13;
        int i74 = i73;
        int i75 = i17;
        int i76 = 0;
        int i77 = 0;
        while (i43 < length) {
            int i78 = i43 + 1;
            int iCharAt10 = str.charAt(i43);
            int i79 = length;
            if (iCharAt10 >= 55296) {
                int i80 = iCharAt10 & 8191;
                int i81 = i78;
                int i82 = 13;
                while (true) {
                    i39 = i81 + 1;
                    cCharAt12 = str.charAt(i81);
                    objArr = objArr2;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i80 |= (cCharAt12 & 8191) << i82;
                    i82 += 13;
                    i81 = i39;
                    objArr2 = objArr;
                }
                iCharAt10 = i80 | (cCharAt12 << i82);
                i27 = i39;
            } else {
                objArr = objArr2;
                i27 = i78;
            }
            int i83 = i27 + 1;
            int iCharAt11 = str.charAt(i27);
            if (iCharAt11 >= 55296) {
                int i84 = iCharAt11 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i37 = i85 + 1;
                    cCharAt11 = str.charAt(i85);
                    i38 = i84;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i84 = i38 | ((cCharAt11 & 8191) << i86);
                    i86 += 13;
                    i85 = i37;
                }
                iCharAt11 = i38 | (cCharAt11 << i86);
                i28 = i37;
            } else {
                i28 = i83;
            }
            int i87 = iCharAt10;
            int i88 = iCharAt11 & ScoverState.TYPE_NFC_SMART_COVER;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                iArr[i77] = i76;
                i77++;
            }
            int i89 = i14;
            if (i88 >= 51) {
                int i90 = i28 + 1;
                int iCharAt12 = str.charAt(i28);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i91 = iCharAt12 & 8191;
                    int i92 = 13;
                    while (true) {
                        i36 = i90 + 1;
                        cCharAt10 = str.charAt(i90);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i91 |= (cCharAt10 & 8191) << i92;
                        i92 += 13;
                        i90 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i91 | (cCharAt10 << i92);
                    i90 = i36;
                }
                int i93 = i88 - 51;
                int i94 = iCharAt12;
                if (i93 == 9 || i93 == 17) {
                    objArr3[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i16];
                    i16++;
                } else if (i93 == 12 && (c0349c1.m904a().equals(EnumC0417z0.PROTO2) || (iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0)) {
                    objArr3[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i16];
                    i16++;
                }
                int i95 = i94 * 2;
                Object obj = objArr[i95];
                if (obj instanceof Field) {
                    fieldM1194F2 = (Field) obj;
                } else {
                    fieldM1194F2 = m1194F((String) obj, cls);
                    objArr[i95] = fieldM1194F2;
                }
                int i96 = i73;
                i31 = i16;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM1194F2);
                int i97 = i95 + 1;
                Object obj2 = objArr[i97];
                if (obj2 instanceof Field) {
                    fieldM1194F3 = (Field) obj2;
                } else {
                    fieldM1194F3 = m1194F((String) obj2, cls);
                    objArr[i97] = fieldM1194F3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM1194F3);
                str = str;
                iObjectFieldOffset = iObjectFieldOffset3;
                i76 = i76;
                i32 = i90;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i29 = i96;
                objArr3 = objArr3;
                i33 = 0;
            } else {
                int i98 = i73;
                int i99 = i16 + 1;
                Field fieldM1194F4 = m1194F((String) objArr[i16], cls);
                if (i88 == 9 || i88 == 17) {
                    i29 = i98;
                    objArr3[AbstractC0073a.m150b(i76, 3, 2, 1)] = fieldM1194F4.getType();
                } else {
                    if (i88 == 27 || i88 == 49) {
                        i29 = i98;
                        i35 = i16 + 2;
                        objArr3[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i99];
                    } else if (i88 == 12 || i88 == 30 || i88 == 44) {
                        i29 = i98;
                        if (c0349c1.m904a() == EnumC0417z0.PROTO2 || (iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                            i35 = i16 + 2;
                            objArr3[AbstractC0073a.m150b(i76, 3, 2, 1)] = objArr[i99];
                        }
                    } else {
                        if (i88 == 50) {
                            int i100 = i75 + 1;
                            iArr[i75] = i76;
                            int i101 = (i76 / 3) * 2;
                            int i102 = i16 + 2;
                            objArr3[i101] = objArr[i99];
                            if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                                i31 = i16 + 3;
                                objArr3[i101 + 1] = objArr[i102];
                                i29 = i98;
                                i75 = i100;
                            } else {
                                i31 = i102;
                                i75 = i100;
                                i29 = i98;
                            }
                        } else {
                            i29 = i98;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM1194F4);
                        if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 || i88 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i32 = i28;
                            i33 = 0;
                        } else {
                            i32 = i28 + 1;
                            int iCharAt13 = str.charAt(i28);
                            if (iCharAt13 >= 55296) {
                                int i103 = iCharAt13 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i34 = i32 + 1;
                                    cCharAt9 = str.charAt(i32);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt9 & 8191) << i104;
                                    i104 += 13;
                                    i32 = i34;
                                }
                                iCharAt13 = i103 | (cCharAt9 << i104);
                                i32 = i34;
                            }
                            int i105 = (iCharAt13 / 32) + (i89 * 2);
                            Object obj3 = objArr[i105];
                            if (obj3 instanceof Field) {
                                fieldM1194F = (Field) obj3;
                            } else {
                                fieldM1194F = m1194F((String) obj3, cls);
                                objArr[i105] = fieldM1194F;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM1194F);
                            i33 = iCharAt13 % 32;
                        }
                        if (i88 >= 18 && i88 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                    }
                    i31 = i35;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM1194F4);
                    if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i32 = i28;
                        i33 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i32 = i28;
                        i33 = 0;
                    }
                    if (i88 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                }
                i31 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM1194F4);
                if ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i32 = i28;
                    i33 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i32 = i28;
                    i33 = 0;
                }
                if (i88 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
            }
            int i106 = i76 + 1;
            iArr4[i76] = i87;
            int i107 = i76 + 2;
            int i108 = i76;
            iArr4[i106] = ((iCharAt11 & 512) != 0 ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? Integer.MIN_VALUE : 0) | (i88 << 20) | iObjectFieldOffset;
            i76 = i108 + 3;
            iArr4[i107] = (i33 << 20) | iObjectFieldOffset2;
            objArr3 = objArr3;
            i43 = i32;
            length = i79;
            iArr3 = iArr4;
            objArr2 = objArr;
            i73 = i29;
            i16 = i31;
            i14 = i89;
            str = str;
        }
        AbstractC0340a abstractC0340a = c0349c1.f1622a;
        c0349c1.m904a();
        return new C0399t0(iArr3, objArr3, i12, i15, abstractC0340a, iArr, i17, i73, c0405v0, c0363h0, c0376l1, c0386p, c0387p0);
    }

    /* JADX INFO: renamed from: x */
    public static long m1199x(int i11) {
        return i11 & 1048575;
    }

    /* JADX INFO: renamed from: y */
    public static int m1200y(long j11, Object obj) {
        return ((Integer) AbstractC0391q1.f1713c.m1167h(j11, obj)).intValue();
    }

    /* JADX INFO: renamed from: z */
    public static long m1201z(long j11, Object obj) {
        return ((Long) AbstractC0391q1.f1713c.m1167h(j11, obj)).longValue();
    }

    /* JADX INFO: renamed from: A */
    public final int m1202A(int i11) {
        if (i11 >= this.f1732c && i11 <= this.f1733d) {
            int[] iArr = this.f1730a;
            int length = (iArr.length / 3) - 1;
            int i12 = 0;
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
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    public final void m1203B(Object obj, long j11, C0371k c0371k, InterfaceC0352d1 interfaceC0352d1, C0383o c0383o) throws C0351d0 {
        int iMo990u;
        this.f1740k.getClass();
        InterfaceC0345b0 interfaceC0345b0M1008a = C0363h0.m1008a(j11, obj);
        AbstractC0365i abstractC0365i = (AbstractC0365i) c0371k.f1678e;
        int i11 = c0371k.f1675b;
        if ((i11 & 7) != 3) {
            throw C0354e0.m919b();
        }
        do {
            AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1.mo908d();
            c0371k.m1068h(abstractC0341a0Mo908d, interfaceC0352d1, c0383o);
            interfaceC0352d1.mo906b(abstractC0341a0Mo908d);
            ((C0346b1) interfaceC0345b0M1008a).add(abstractC0341a0Mo908d);
            if (abstractC0365i.mo972c() || c0371k.f1677d != 0) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == i11);
        c0371k.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: C */
    public final void m1204C(Object obj, int i11, C0371k c0371k, InterfaceC0352d1 interfaceC0352d1, C0383o c0383o) throws C0354e0 {
        int iMo990u;
        this.f1740k.getClass();
        InterfaceC0345b0 interfaceC0345b0M1008a = C0363h0.m1008a(i11 & 1048575, obj);
        AbstractC0365i abstractC0365i = (AbstractC0365i) c0371k.f1678e;
        int i12 = c0371k.f1675b;
        if ((i12 & 7) != 2) {
            throw C0354e0.m919b();
        }
        do {
            AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1.mo908d();
            c0371k.m1076l(abstractC0341a0Mo908d, interfaceC0352d1, c0383o);
            interfaceC0352d1.mo906b(abstractC0341a0Mo908d);
            ((C0346b1) interfaceC0345b0M1008a).add(abstractC0341a0Mo908d);
            if (abstractC0365i.mo972c() || c0371k.f1677d != 0) {
                return;
            } else {
                iMo990u = abstractC0365i.mo990u();
            }
        } while (iMo990u == i12);
        c0371k.f1677d = iMo990u;
    }

    /* JADX INFO: renamed from: D */
    public final void m1205D(int i11, C0371k c0371k, Object obj) throws C0351d0, C3495r0 {
        if ((536870912 & i11) != 0) {
            c0371k.m1036K0(2);
            AbstractC0391q1.m1186o(i11 & 1048575, obj, ((AbstractC0365i) c0371k.f1678e).mo989t());
        } else if (!this.f1735f) {
            AbstractC0391q1.m1186o(i11 & 1048575, obj, c0371k.m1090s());
        } else {
            c0371k.m1036K0(2);
            AbstractC0391q1.m1186o(i11 & 1048575, obj, ((AbstractC0365i) c0371k.f1678e).mo988s());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m1206E(int i11, C0371k c0371k, Object obj) throws C0351d0, C3495r0 {
        int i12 = 536870912 & i11;
        C0363h0 c0363h0 = this.f1740k;
        if (i12 != 0) {
            c0363h0.getClass();
            c0371k.m1097v0(C0363h0.m1008a(i11 & 1048575, obj), true);
        } else {
            c0363h0.getClass();
            c0371k.m1097v0(C0363h0.m1008a(i11 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m1207G(int i11, Object obj) {
        int i12 = this.f1730a[i11 + 2];
        long j11 = 1048575 & i12;
        if (j11 == 1048575) {
            return;
        }
        AbstractC0391q1.m1184m(obj, j11, (1 << (i12 >>> 20)) | AbstractC0391q1.f1713c.m1165f(j11, obj));
    }

    /* JADX INFO: renamed from: H */
    public final void m1208H(int i11, int i12, Object obj) {
        AbstractC0391q1.m1184m(obj, this.f1730a[i12 + 2] & 1048575, i11);
    }

    /* JADX INFO: renamed from: I */
    public final void m1209I(Object obj, int i11, AbstractC0340a abstractC0340a) {
        f1729o.putObject(obj, m1211L(i11) & 1048575, abstractC0340a);
        m1207G(i11, obj);
    }

    /* JADX INFO: renamed from: J */
    public final void m1210J(Object obj, int i11, int i12, AbstractC0340a abstractC0340a) {
        f1729o.putObject(obj, m1211L(i12) & 1048575, abstractC0340a);
        m1208H(i11, i12, obj);
    }

    /* JADX INFO: renamed from: L */
    public final int m1211L(int i11) {
        return this.f1730a[i11 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: M */
    public final void m1212M(Object obj, C0375l0 c0375l0) throws IOException {
        int i11;
        boolean z9;
        C0399t0 c0399t0 = this;
        int[] iArr = c0399t0.f1730a;
        int length = iArr.length;
        Unsafe unsafe = f1729o;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iM1211L = c0399t0.m1211L(i14);
            int i16 = iArr[i14];
            int iM1195K = m1195K(iM1211L);
            if (iM1195K <= 17) {
                int i17 = iArr[i14 + 2];
                int i18 = i17 & i12;
                if (i18 != i13) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj, i18);
                    i13 = i18;
                }
                i11 = 1 << (i17 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM1211L & i12;
            switch (iM1195K) {
                case 0:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        double dMo1151d = AbstractC0391q1.f1713c.mo1151d(j11, obj);
                        C0377m c0377m = (C0377m) c0375l0.f1688a;
                        c0377m.getClass();
                        c0377m.m1143v(i16, Double.doubleToRawLongBits(dMo1151d));
                    }
                    break;
                case 1:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        float fMo1152e = AbstractC0391q1.f1713c.mo1152e(j11, obj);
                        C0377m c0377m2 = (C0377m) c0375l0.f1688a;
                        c0377m2.getClass();
                        c0377m2.m1141t(i16, Float.floatToRawIntBits(fMo1152e));
                    }
                    c0399t0 = this;
                    break;
                case 2:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1126F(i16, unsafe.getLong(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 3:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1126F(i16, unsafe.getLong(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 4:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1145x(i16, unsafe.getInt(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 5:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1143v(i16, unsafe.getLong(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 6:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1141t(i16, unsafe.getInt(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 7:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1138q(i16, AbstractC0391q1.f1713c.mo1150c(j11, obj));
                    }
                    c0399t0 = this;
                    break;
                case 8:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        m1196O(i16, unsafe.getObject(obj, j11), c0375l0);
                    }
                    c0399t0 = this;
                    break;
                case 9:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1147z(i16, (AbstractC0340a) unsafe.getObject(obj, j11), c0399t0.m1217m(i14));
                    }
                    break;
                case 10:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        c0375l0.m1112a(i16, (C0356f) unsafe.getObject(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 11:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1124D(i16, unsafe.getInt(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 12:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1145x(i16, unsafe.getInt(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 13:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1141t(i16, unsafe.getInt(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 14:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        ((C0377m) c0375l0.f1688a).m1143v(i16, unsafe.getLong(obj, j11));
                    }
                    c0399t0 = this;
                    break;
                case 15:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        int i19 = unsafe.getInt(obj, j11);
                        ((C0377m) c0375l0.f1688a).m1124D(i16, (i19 >> 31) ^ (i19 << 1));
                    }
                    c0399t0 = this;
                    break;
                case 16:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        long j12 = unsafe.getLong(obj, j11);
                        ((C0377m) c0375l0.f1688a).m1126F(i16, (j12 >> 63) ^ (j12 << 1));
                    }
                    c0399t0 = this;
                    break;
                case 17:
                    if (c0399t0.m1219o(obj, i14, i13, i15, i11)) {
                        c0375l0.m1113b(i16, unsafe.getObject(obj, j11), c0399t0.m1217m(i14));
                    }
                    break;
                case 18:
                    AbstractC0355e1.m941o(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 19:
                    AbstractC0355e1.m945s(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 20:
                    AbstractC0355e1.m948v(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 21:
                    AbstractC0355e1.m926D(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 22:
                    AbstractC0355e1.m947u(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 23:
                    AbstractC0355e1.m944r(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 24:
                    AbstractC0355e1.m943q(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 25:
                    AbstractC0355e1.m939m(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 26:
                    AbstractC0355e1.m924B(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0);
                    break;
                case 27:
                    AbstractC0355e1.m949w(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, c0399t0.m1217m(i14));
                    break;
                case 28:
                    AbstractC0355e1.m940n(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0);
                    break;
                case 29:
                    z9 = false;
                    AbstractC0355e1.m925C(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 30:
                    z9 = false;
                    AbstractC0355e1.m942p(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 31:
                    z9 = false;
                    AbstractC0355e1.m950x(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 32:
                    z9 = false;
                    AbstractC0355e1.m951y(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 33:
                    z9 = false;
                    AbstractC0355e1.m952z(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 34:
                    z9 = false;
                    AbstractC0355e1.m923A(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, false);
                    break;
                case 35:
                    AbstractC0355e1.m941o(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    AbstractC0355e1.m945s(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 37:
                    AbstractC0355e1.m948v(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 38:
                    AbstractC0355e1.m926D(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 39:
                    AbstractC0355e1.m947u(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    AbstractC0355e1.m944r(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    AbstractC0355e1.m943q(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    AbstractC0355e1.m939m(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 43:
                    AbstractC0355e1.m925C(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 44:
                    AbstractC0355e1.m942p(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 45:
                    AbstractC0355e1.m950x(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 46:
                    AbstractC0355e1.m951y(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 47:
                    AbstractC0355e1.m952z(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 48:
                    AbstractC0355e1.m923A(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, true);
                    break;
                case 49:
                    AbstractC0355e1.m946t(iArr[i14], (List) unsafe.getObject(obj, j11), c0375l0, c0399t0.m1217m(i14));
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    c0399t0.m1213N(c0375l0, i16, unsafe.getObject(obj, j11), i14);
                    break;
                case 51:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        double dDoubleValue = ((Double) AbstractC0391q1.f1713c.m1167h(j11, obj)).doubleValue();
                        C0377m c0377m3 = (C0377m) c0375l0.f1688a;
                        c0377m3.getClass();
                        c0377m3.m1143v(i16, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        float fFloatValue = ((Float) AbstractC0391q1.f1713c.m1167h(j11, obj)).floatValue();
                        C0377m c0377m4 = (C0377m) c0375l0.f1688a;
                        c0377m4.getClass();
                        c0377m4.m1141t(i16, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1126F(i16, m1201z(j11, obj));
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1126F(i16, m1201z(j11, obj));
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1145x(i16, m1200y(j11, obj));
                    }
                    break;
                case 56:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1143v(i16, m1201z(j11, obj));
                    }
                    break;
                case 57:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1141t(i16, m1200y(j11, obj));
                    }
                    break;
                case 58:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1138q(i16, ((Boolean) AbstractC0391q1.f1713c.m1167h(j11, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        m1196O(i16, unsafe.getObject(obj, j11), c0375l0);
                    }
                    break;
                case 60:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1147z(i16, (AbstractC0340a) unsafe.getObject(obj, j11), c0399t0.m1217m(i14));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        c0375l0.m1112a(i16, (C0356f) unsafe.getObject(obj, j11));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1124D(i16, m1200y(j11, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1145x(i16, m1200y(j11, obj));
                    }
                    break;
                case 64:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1141t(i16, m1200y(j11, obj));
                    }
                    break;
                case 65:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        ((C0377m) c0375l0.f1688a).m1143v(i16, m1201z(j11, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        int iM1200y = m1200y(j11, obj);
                        ((C0377m) c0375l0.f1688a).m1124D(i16, (iM1200y >> 31) ^ (iM1200y << 1));
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        long jM1201z = m1201z(j11, obj);
                        ((C0377m) c0375l0.f1688a).m1126F(i16, (jM1201z << 1) ^ (jM1201z >> 63));
                    }
                    break;
                case 68:
                    if (c0399t0.m1220q(i16, i14, obj)) {
                        c0375l0.m1113b(i16, unsafe.getObject(obj, j11), c0399t0.m1217m(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
        c0399t0.f1741l.getClass();
        ((AbstractC0341a0) obj).unknownFields.m1111d(c0375l0);
    }

    /* JADX INFO: renamed from: N */
    public final void m1213N(C0375l0 c0375l0, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            Object obj2 = this.f1731b[(i12 / 3) * 2];
            this.f1742m.getClass();
            C0378m0 c0378m0 = ((C0381n0) obj2).f1700a;
            C0377m c0377m = (C0377m) c0375l0.f1688a;
            c0377m.getClass();
            for (Map.Entry entry : ((C0384o0) obj).entrySet()) {
                c0377m.m1123C(i11, 2);
                c0377m.m1125E(C0381n0.m1149a(c0378m0, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                C0395s.m1189b(c0377m, c0378m0.f1696a, 1, key);
                C0395s.m1189b(c0377m, c0378m0.f1697b, 2, value);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: a */
    public final void mo905a(Object obj, Object obj2) {
        Object obj3;
        if (!m1197p(obj)) {
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "Mutating immutable message: "));
        }
        obj2.getClass();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f1730a;
            if (i11 >= iArr.length) {
                AbstractC0355e1.m937k(this.f1741l, obj, obj2);
                return;
            }
            int iM1211L = m1211L(i11);
            long j11 = 1048575 & iM1211L;
            int i12 = iArr[i11];
            switch (m1195K(iM1211L)) {
                case 0:
                    if (!m1218n(i11, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC0388p1 abstractC0388p1 = AbstractC0391q1.f1713c;
                        obj3 = obj;
                        abstractC0388p1.mo1155l(obj3, j11, abstractC0388p1.mo1151d(j11, obj2));
                        m1207G(i11, obj3);
                    }
                    break;
                case 1:
                    if (m1218n(i11, obj2)) {
                        AbstractC0388p1 abstractC0388p2 = AbstractC0391q1.f1713c;
                        abstractC0388p2.mo1156m(obj, j11, abstractC0388p2.mo1152e(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1185n(obj, j11, AbstractC0391q1.f1713c.m1166g(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1185n(obj, j11, AbstractC0391q1.f1713c.m1166g(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1185n(obj, j11, AbstractC0391q1.f1713c.m1166g(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m1218n(i11, obj2)) {
                        AbstractC0388p1 abstractC0388p3 = AbstractC0391q1.f1713c;
                        abstractC0388p3.mo1153j(obj, j11, abstractC0388p3.mo1150c(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1186o(j11, obj, AbstractC0391q1.f1713c.m1167h(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m1222s(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1186o(j11, obj, AbstractC0391q1.f1713c.m1167h(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1185n(obj, j11, AbstractC0391q1.f1713c.m1166g(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1184m(obj, j11, AbstractC0391q1.f1713c.m1165f(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m1218n(i11, obj2)) {
                        AbstractC0391q1.m1185n(obj, j11, AbstractC0391q1.f1713c.m1166g(j11, obj2));
                        m1207G(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m1222s(i11, obj, obj2);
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
                    this.f1740k.getClass();
                    AbstractC0388p1 abstractC0388p4 = AbstractC0391q1.f1713c;
                    InterfaceC0345b0 interfaceC0345b0M900h = (InterfaceC0345b0) abstractC0388p4.m1167h(j11, obj);
                    InterfaceC0345b0 interfaceC0345b0 = (InterfaceC0345b0) abstractC0388p4.m1167h(j11, obj2);
                    C0346b1 c0346b1 = (C0346b1) interfaceC0345b0M900h;
                    int i13 = c0346b1.f1617c;
                    int i14 = ((C0346b1) interfaceC0345b0).f1617c;
                    if (i13 > 0 && i14 > 0) {
                        if (!((AbstractC0344b) interfaceC0345b0M900h).f1614a) {
                            interfaceC0345b0M900h = c0346b1.m900h(i14 + i13);
                        }
                        ((AbstractC0344b) interfaceC0345b0M900h).addAll(interfaceC0345b0);
                    }
                    if (i13 > 0) {
                        interfaceC0345b0 = interfaceC0345b0M900h;
                    }
                    AbstractC0391q1.m1186o(j11, obj, interfaceC0345b0);
                    obj3 = obj;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    Class cls = AbstractC0355e1.f1630a;
                    AbstractC0388p1 abstractC0388p5 = AbstractC0391q1.f1713c;
                    Object objM1167h = abstractC0388p5.m1167h(j11, obj);
                    Object objM1167h2 = abstractC0388p5.m1167h(j11, obj2);
                    this.f1742m.getClass();
                    AbstractC0391q1.m1186o(j11, obj, C0387p0.m1162a(objM1167h, objM1167h2));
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
                    if (m1220q(i12, i11, obj2)) {
                        AbstractC0391q1.m1186o(j11, obj, AbstractC0391q1.f1713c.m1167h(j11, obj2));
                        m1208H(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m1223t(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                case 64:
                case 65:
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m1220q(i12, i11, obj2)) {
                        AbstractC0391q1.m1186o(j11, obj, AbstractC0391q1.f1713c.m1167h(j11, obj2));
                        m1208H(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m1223t(i11, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: b */
    public final void mo906b(Object obj) {
        if (m1197p(obj)) {
            if (obj instanceof AbstractC0341a0) {
                AbstractC0341a0 abstractC0341a0 = (AbstractC0341a0) obj;
                abstractC0341a0.m896k(EnumC1814f0.EDITION_MAX_VALUE);
                abstractC0341a0.memoizedHashCode = 0;
                abstractC0341a0.m894h();
            }
            int[] iArr = this.f1730a;
            int length = iArr.length;
            for (int i11 = 0; i11 < length; i11 += 3) {
                int iM1211L = m1211L(i11);
                long j11 = 1048575 & iM1211L;
                int iM1195K = m1195K(iM1211L);
                if (iM1195K != 9) {
                    if (iM1195K != 60 && iM1195K != 68) {
                        switch (iM1195K) {
                            case 17:
                                if (m1218n(i11, obj)) {
                                    m1217m(i11).mo906b(f1729o.getObject(obj, j11));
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
                                this.f1740k.getClass();
                                AbstractC0344b abstractC0344b = (AbstractC0344b) ((InterfaceC0345b0) AbstractC0391q1.f1713c.m1167h(j11, obj));
                                if (abstractC0344b.f1614a) {
                                    abstractC0344b.f1614a = false;
                                }
                                break;
                            case MOCRLang.CYRILLIC /* 50 */:
                                Unsafe unsafe = f1729o;
                                Object object = unsafe.getObject(obj, j11);
                                if (object != null) {
                                    this.f1742m.getClass();
                                    ((C0384o0) object).f1705a = false;
                                    unsafe.putObject(obj, j11, object);
                                }
                                break;
                        }
                    } else if (m1220q(iArr[i11], i11, obj)) {
                        m1217m(i11).mo906b(f1729o.getObject(obj, j11));
                    }
                } else if (m1218n(i11, obj)) {
                    m1217m(i11).mo906b(f1729o.getObject(obj, j11));
                }
            }
            this.f1741l.getClass();
            C0373k1 c0373k1 = ((AbstractC0341a0) obj).unknownFields;
            if (c0373k1.f1685e) {
                c0373k1.f1685e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: c */
    public final boolean mo907c(Object obj) {
        int i11;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f1737h) {
            int i16 = this.f1736g[i15];
            int[] iArr = this.f1730a;
            int i17 = iArr[i16];
            int iM1211L = m1211L(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i21 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f1729o.getInt(obj, i19);
                }
                i12 = i14;
                i11 = i19;
            } else {
                int i22 = i14;
                i11 = i13;
                i12 = i22;
            }
            if ((268435456 & iM1211L) == 0 || m1219o(obj, i16, i11, i12, i21)) {
                int iM1195K = m1195K(iM1211L);
                if (iM1195K == 9 || iM1195K == 17) {
                    if (m1219o(obj, i16, i11, i12, i21)) {
                        if (!m1217m(i16).mo907c(AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i15++;
                    i13 = i11;
                    i14 = i12;
                } else {
                    if (iM1195K != 27) {
                        if (iM1195K == 60 || iM1195K == 68) {
                            if (m1220q(i17, i16, obj)) {
                                if (!m1217m(i16).mo907c(AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i15++;
                            i13 = i11;
                            i14 = i12;
                        } else if (iM1195K != 49) {
                            if (iM1195K != 50) {
                                continue;
                            } else {
                                Object objM1167h = AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj);
                                this.f1742m.getClass();
                                C0384o0 c0384o0 = (C0384o0) objM1167h;
                                if (c0384o0.isEmpty()) {
                                    continue;
                                } else {
                                    if (((C0381n0) this.f1731b[(i16 / 3) * 2]).f1700a.f1697b.m1231a() != EnumC0418z1.MESSAGE) {
                                        continue;
                                    } else {
                                        InterfaceC0352d1 interfaceC0352d1M897a = null;
                                        for (Object obj2 : c0384o0.values()) {
                                            if (interfaceC0352d1M897a == null) {
                                                interfaceC0352d1M897a = C0342a1.f1611c.m897a(obj2.getClass());
                                            }
                                            if (!interfaceC0352d1M897a.mo907c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i15++;
                            i13 = i11;
                            i14 = i12;
                        }
                    }
                    List list = (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC0352d1 interfaceC0352d1M1217m = m1217m(i16);
                        for (int i23 = 0; i23 < list.size(); i23++) {
                            if (interfaceC0352d1M1217m.mo907c(list.get(i23))) {
                            }
                        }
                    }
                    i15++;
                    i13 = i11;
                    i14 = i12;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: d */
    public final AbstractC0341a0 mo908d() {
        this.f1739j.getClass();
        return ((AbstractC0341a0) this.f1734e).m895i();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: e */
    public final void mo909e(Object obj, C0375l0 c0375l0) throws IOException {
        c0375l0.getClass();
        C0377m c0377m = (C0377m) c0375l0.f1688a;
        if (EnumC0343a2.ASCENDING != EnumC0343a2.DESCENDING) {
            m1212M(obj, c0375l0);
            return;
        }
        this.f1741l.getClass();
        ((AbstractC0341a0) obj).unknownFields.m1111d(c0375l0);
        int[] iArr = this.f1730a;
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iM1211L = m1211L(length);
            int i11 = iArr[length];
            switch (m1195K(iM1211L)) {
                case 0:
                    if (m1218n(length, obj)) {
                        double dMo1151d = AbstractC0391q1.f1713c.mo1151d(iM1211L & 1048575, obj);
                        c0377m.getClass();
                        c0377m.m1143v(i11, Double.doubleToRawLongBits(dMo1151d));
                    }
                    break;
                case 1:
                    if (m1218n(length, obj)) {
                        float fMo1152e = AbstractC0391q1.f1713c.mo1152e(iM1211L & 1048575, obj);
                        c0377m.getClass();
                        c0377m.m1141t(i11, Float.floatToRawIntBits(fMo1152e));
                    }
                    break;
                case 2:
                    if (m1218n(length, obj)) {
                        c0377m.m1126F(i11, AbstractC0391q1.f1713c.m1166g(iM1211L & 1048575, obj));
                    }
                    break;
                case 3:
                    if (m1218n(length, obj)) {
                        c0377m.m1126F(i11, AbstractC0391q1.f1713c.m1166g(iM1211L & 1048575, obj));
                    }
                    break;
                case 4:
                    if (m1218n(length, obj)) {
                        c0377m.m1145x(i11, AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj));
                    }
                    break;
                case 5:
                    if (m1218n(length, obj)) {
                        c0377m.m1143v(i11, AbstractC0391q1.f1713c.m1166g(iM1211L & 1048575, obj));
                    }
                    break;
                case 6:
                    if (m1218n(length, obj)) {
                        c0377m.m1141t(i11, AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj));
                    }
                    break;
                case 7:
                    if (m1218n(length, obj)) {
                        c0377m.m1138q(i11, AbstractC0391q1.f1713c.mo1150c(iM1211L & 1048575, obj));
                    }
                    break;
                case 8:
                    if (m1218n(length, obj)) {
                        m1196O(i11, AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0);
                    }
                    break;
                case 9:
                    if (m1218n(length, obj)) {
                        c0377m.m1147z(i11, (AbstractC0340a) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), m1217m(length));
                    }
                    break;
                case 10:
                    if (m1218n(length, obj)) {
                        c0375l0.m1112a(i11, (C0356f) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj));
                    }
                    break;
                case 11:
                    if (m1218n(length, obj)) {
                        c0377m.m1124D(i11, AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj));
                    }
                    break;
                case 12:
                    if (m1218n(length, obj)) {
                        c0377m.m1145x(i11, AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj));
                    }
                    break;
                case 13:
                    if (m1218n(length, obj)) {
                        c0377m.m1141t(i11, AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj));
                    }
                    break;
                case 14:
                    if (m1218n(length, obj)) {
                        c0377m.m1143v(i11, AbstractC0391q1.f1713c.m1166g(iM1211L & 1048575, obj));
                    }
                    break;
                case 15:
                    if (m1218n(length, obj)) {
                        int iM1165f = AbstractC0391q1.f1713c.m1165f(iM1211L & 1048575, obj);
                        c0377m.m1124D(i11, (iM1165f >> 31) ^ (iM1165f << 1));
                    }
                    break;
                case 16:
                    if (m1218n(length, obj)) {
                        long jM1166g = AbstractC0391q1.f1713c.m1166g(iM1211L & 1048575, obj);
                        c0377m.m1126F(i11, (jM1166g >> 63) ^ (jM1166g << 1));
                    }
                    break;
                case 17:
                    if (m1218n(length, obj)) {
                        c0375l0.m1113b(i11, AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), m1217m(length));
                    }
                    break;
                case 18:
                    AbstractC0355e1.m941o(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 19:
                    AbstractC0355e1.m945s(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 20:
                    AbstractC0355e1.m948v(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 21:
                    AbstractC0355e1.m926D(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 22:
                    AbstractC0355e1.m947u(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 23:
                    AbstractC0355e1.m944r(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 24:
                    AbstractC0355e1.m943q(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 25:
                    AbstractC0355e1.m939m(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 26:
                    AbstractC0355e1.m924B(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0);
                    break;
                case 27:
                    AbstractC0355e1.m949w(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, m1217m(length));
                    break;
                case 28:
                    AbstractC0355e1.m940n(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0);
                    break;
                case 29:
                    AbstractC0355e1.m925C(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 30:
                    AbstractC0355e1.m942p(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 31:
                    AbstractC0355e1.m950x(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 32:
                    AbstractC0355e1.m951y(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 33:
                    AbstractC0355e1.m952z(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 34:
                    AbstractC0355e1.m923A(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, false);
                    break;
                case 35:
                    AbstractC0355e1.m941o(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    AbstractC0355e1.m945s(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 37:
                    AbstractC0355e1.m948v(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 38:
                    AbstractC0355e1.m926D(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 39:
                    AbstractC0355e1.m947u(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    AbstractC0355e1.m944r(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    AbstractC0355e1.m943q(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    AbstractC0355e1.m939m(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 43:
                    AbstractC0355e1.m925C(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 44:
                    AbstractC0355e1.m942p(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 45:
                    AbstractC0355e1.m950x(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 46:
                    AbstractC0355e1.m951y(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 47:
                    AbstractC0355e1.m952z(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 48:
                    AbstractC0355e1.m923A(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, true);
                    break;
                case 49:
                    AbstractC0355e1.m946t(iArr[length], (List) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0, m1217m(length));
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    m1213N(c0375l0, i11, AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), length);
                    break;
                case 51:
                    if (m1220q(i11, length, obj)) {
                        double dDoubleValue = ((Double) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj)).doubleValue();
                        c0377m.getClass();
                        c0377m.m1143v(i11, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (m1220q(i11, length, obj)) {
                        float fFloatValue = ((Float) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj)).floatValue();
                        c0377m.getClass();
                        c0377m.m1141t(i11, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1126F(i11, m1201z(iM1211L & 1048575, obj));
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1126F(i11, m1201z(iM1211L & 1048575, obj));
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1145x(i11, m1200y(iM1211L & 1048575, obj));
                    }
                    break;
                case 56:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1143v(i11, m1201z(iM1211L & 1048575, obj));
                    }
                    break;
                case 57:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1141t(i11, m1200y(iM1211L & 1048575, obj));
                    }
                    break;
                case 58:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1138q(i11, ((Boolean) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (m1220q(i11, length, obj)) {
                        m1196O(i11, AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), c0375l0);
                    }
                    break;
                case 60:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1147z(i11, (AbstractC0340a) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), m1217m(length));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (m1220q(i11, length, obj)) {
                        c0375l0.m1112a(i11, (C0356f) AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1124D(i11, m1200y(iM1211L & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1145x(i11, m1200y(iM1211L & 1048575, obj));
                    }
                    break;
                case 64:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1141t(i11, m1200y(iM1211L & 1048575, obj));
                    }
                    break;
                case 65:
                    if (m1220q(i11, length, obj)) {
                        c0377m.m1143v(i11, m1201z(iM1211L & 1048575, obj));
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (m1220q(i11, length, obj)) {
                        int iM1200y = m1200y(iM1211L & 1048575, obj);
                        c0377m.m1124D(i11, (iM1200y >> 31) ^ (iM1200y << 1));
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m1220q(i11, length, obj)) {
                        long jM1201z = m1201z(iM1211L & 1048575, obj);
                        c0377m.m1126F(i11, (jM1201z >> 63) ^ (jM1201z << 1));
                    }
                    break;
                case 68:
                    if (m1220q(i11, length, obj)) {
                        c0375l0.m1113b(i11, AbstractC0391q1.f1713c.m1167h(iM1211L & 1048575, obj), m1217m(length));
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0390  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: f */
    public final int mo910f(AbstractC0341a0 abstractC0341a0) {
        int i11;
        int iM1118j;
        int iM1118j2;
        int iM1118j3;
        int iM1120l;
        int iM1118j4;
        int iM1120l2;
        int iM1118j5;
        int iM1118j6;
        int iM1116h;
        int iM1118j7;
        int iMo886a;
        int iM929c;
        int iM1118j8;
        int size;
        int iM935i;
        int iM1118j9;
        int iM1118j10;
        int size2;
        int iM1118j11;
        int iM1119k;
        int iM1120l3;
        int iMo886a2;
        int iM1118j12;
        int iM1119k2;
        C0399t0 c0399t0 = this;
        AbstractC0341a0 abstractC0341a1 = abstractC0341a0;
        Unsafe unsafe = f1729o;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iM1116h2 = 0;
        while (true) {
            int[] iArr = c0399t0.f1730a;
            if (i13 >= iArr.length) {
                c0399t0.f1741l.getClass();
                return abstractC0341a1.unknownFields.m1109b() + iM1116h2;
            }
            int iM1211L = c0399t0.m1211L(i13);
            int iM1195K = m1195K(iM1211L);
            int i15 = iArr[i13];
            int i16 = iArr[i13 + 2];
            int i17 = i16 & 1048575;
            if (iM1195K <= 17) {
                if (i17 != i12) {
                    i14 = i17 == 1048575 ? 0 : unsafe.getInt(abstractC0341a1, i17);
                    i12 = i17;
                }
                i11 = 1 << (i16 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM1211L & 1048575;
            if (iM1195K >= EnumC0404v.DOUBLE_LIST_PACKED.m1227a()) {
                EnumC0404v.SINT64_LIST_PACKED.m1227a();
            }
            switch (iM1195K) {
                case 0:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j = C0377m.m1118j(i15);
                        iM929c = iM1118j + 8;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 1:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j2 = C0377m.m1118j(i15);
                        iM1118j6 = iM1118j2 + 4;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 2:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        long j12 = unsafe.getLong(abstractC0341a1, j11);
                        iM1118j3 = C0377m.m1118j(i15);
                        iM1120l = C0377m.m1120l(j12);
                        iM1116h2 += iM1120l + iM1118j3;
                    }
                    c0399t0 = this;
                    break;
                case 3:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        long j13 = unsafe.getLong(abstractC0341a1, j11);
                        iM1118j3 = C0377m.m1118j(i15);
                        iM1120l = C0377m.m1120l(j13);
                        iM1116h2 += iM1120l + iM1118j3;
                    }
                    c0399t0 = this;
                    break;
                case 4:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        int i18 = unsafe.getInt(abstractC0341a1, j11);
                        iM1118j4 = C0377m.m1118j(i15);
                        iM1120l2 = C0377m.m1120l(i18);
                        iM1116h = iM1120l2 + iM1118j4;
                        iM1116h2 += iM1116h;
                    }
                    c0399t0 = this;
                    break;
                case 5:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j5 = C0377m.m1118j(i15);
                        iM1118j6 = iM1118j5 + 8;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 6:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j2 = C0377m.m1118j(i15);
                        iM1118j6 = iM1118j2 + 4;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 7:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j6 = C0377m.m1118j(i15) + 1;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 8:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        Object object = unsafe.getObject(abstractC0341a1, j11);
                        iM1116h2 = (object instanceof C0356f ? C0377m.m1116h(i15, (C0356f) object) : C0377m.m1117i((String) object) + C0377m.m1118j(i15)) + iM1116h2;
                    }
                    c0399t0 = this;
                    break;
                case 9:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        Object object2 = unsafe.getObject(abstractC0341a1, j11);
                        InterfaceC0352d1 interfaceC0352d1M1217m = c0399t0.m1217m(i13);
                        Class cls = AbstractC0355e1.f1630a;
                        int iM1118j13 = C0377m.m1118j(i15);
                        int iMo886a3 = ((AbstractC0340a) object2).mo886a(interfaceC0352d1M1217m);
                        iM1116h2 += C0377m.m1119k(iMo886a3) + iMo886a3 + iM1118j13;
                    }
                    break;
                case 10:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1116h = C0377m.m1116h(i15, (C0356f) unsafe.getObject(abstractC0341a1, j11));
                        iM1116h2 += iM1116h;
                    }
                    c0399t0 = this;
                    break;
                case 11:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        int i19 = unsafe.getInt(abstractC0341a1, j11);
                        iM1118j4 = C0377m.m1118j(i15);
                        iM1120l2 = C0377m.m1119k(i19);
                        iM1116h = iM1120l2 + iM1118j4;
                        iM1116h2 += iM1116h;
                    }
                    c0399t0 = this;
                    break;
                case 12:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        int i21 = unsafe.getInt(abstractC0341a1, j11);
                        iM1118j4 = C0377m.m1118j(i15);
                        iM1120l2 = C0377m.m1120l(i21);
                        iM1116h = iM1120l2 + iM1118j4;
                        iM1116h2 += iM1116h;
                    }
                    c0399t0 = this;
                    break;
                case 13:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j2 = C0377m.m1118j(i15);
                        iM1118j6 = iM1118j2 + 4;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 14:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        iM1118j5 = C0377m.m1118j(i15);
                        iM1118j6 = iM1118j5 + 8;
                        iM1116h2 += iM1118j6;
                    }
                    c0399t0 = this;
                    abstractC0341a1 = abstractC0341a0;
                    break;
                case 15:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        int i22 = unsafe.getInt(abstractC0341a1, j11);
                        iM1118j4 = C0377m.m1118j(i15);
                        iM1120l2 = C0377m.m1119k((i22 >> 31) ^ (i22 << 1));
                        iM1116h = iM1120l2 + iM1118j4;
                        iM1116h2 += iM1116h;
                    }
                    c0399t0 = this;
                    break;
                case 16:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        long j14 = unsafe.getLong(abstractC0341a1, j11);
                        iM1118j3 = C0377m.m1118j(i15);
                        iM1120l = C0377m.m1120l((j14 << 1) ^ (j14 >> 63));
                        iM1116h2 += iM1120l + iM1118j3;
                    }
                    c0399t0 = this;
                    break;
                case 17:
                    if (c0399t0.m1219o(abstractC0341a1, i13, i12, i14, i11)) {
                        AbstractC0340a abstractC0340a = (AbstractC0340a) unsafe.getObject(abstractC0341a1, j11);
                        InterfaceC0352d1 interfaceC0352d1M1217m2 = c0399t0.m1217m(i13);
                        iM1118j7 = C0377m.m1118j(i15) * 2;
                        iMo886a = abstractC0340a.mo886a(interfaceC0352d1M1217m2);
                        iM929c = iMo886a + iM1118j7;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 18:
                    iM929c = AbstractC0355e1.m929c(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 19:
                    iM929c = AbstractC0355e1.m928b(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls2 = AbstractC0355e1.f1630a;
                    if (list.size() == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM1118j8 = (C0377m.m1118j(i15) * list.size()) + AbstractC0355e1.m931e(list);
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls3 = AbstractC0355e1.f1630a;
                    size = list2.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m935i(list2);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls4 = AbstractC0355e1.f1630a;
                    size = list3.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m930d(list3);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 23:
                    iM929c = AbstractC0355e1.m929c(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 24:
                    iM929c = AbstractC0355e1.m928b(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls5 = AbstractC0355e1.f1630a;
                    int size3 = list4.size();
                    iM1116h2 += size3 == 0 ? 0 : (C0377m.m1118j(i15) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls6 = AbstractC0355e1.f1630a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM1118j8 = C0377m.m1118j(i15) * size4;
                        for (int i23 = 0; i23 < size4; i23++) {
                            Object obj = list5.get(i23);
                            if (obj instanceof C0356f) {
                                int size5 = ((C0356f) obj).size();
                                iM1118j8 = C0377m.m1119k(size5) + size5 + iM1118j8;
                            } else {
                                iM1118j8 = C0377m.m1117i((String) obj) + iM1118j8;
                            }
                        }
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC0341a1, j11);
                    InterfaceC0352d1 interfaceC0352d1M1217m3 = c0399t0.m1217m(i13);
                    Class cls7 = AbstractC0355e1.f1630a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iM1118j10 = 0;
                    } else {
                        iM1118j10 = C0377m.m1118j(i15) * size6;
                        for (int i24 = 0; i24 < size6; i24++) {
                            int iMo886a4 = ((AbstractC0340a) list6.get(i24)).mo886a(interfaceC0352d1M1217m3);
                            iM1118j10 += C0377m.m1119k(iMo886a4) + iMo886a4;
                        }
                    }
                    iM1116h2 += iM1118j10;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls8 = AbstractC0355e1.f1630a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM1118j8 = C0377m.m1118j(i15) * size7;
                        for (int i25 = 0; i25 < list7.size(); i25++) {
                            int size8 = ((C0356f) list7.get(i25)).size();
                            iM1118j8 += C0377m.m1119k(size8) + size8;
                        }
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls9 = AbstractC0355e1.f1630a;
                    size = list8.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m934h(list8);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls10 = AbstractC0355e1.f1630a;
                    size = list9.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m927a(list9);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 31:
                    iM929c = AbstractC0355e1.m928b(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 32:
                    iM929c = AbstractC0355e1.m929c(i15, (List) unsafe.getObject(abstractC0341a1, j11));
                    iM1116h2 += iM929c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls11 = AbstractC0355e1.f1630a;
                    size = list10.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m932f(list10);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls12 = AbstractC0355e1.f1630a;
                    size = list11.size();
                    if (size == 0) {
                        iM1118j8 = 0;
                    } else {
                        iM935i = AbstractC0355e1.m933g(list11);
                        iM1118j9 = C0377m.m1118j(i15);
                        iM1118j8 = (iM1118j9 * size) + iM935i;
                    }
                    iM1116h2 += iM1118j8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls13 = AbstractC0355e1.f1630a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    List list13 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls14 = AbstractC0355e1.f1630a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 37:
                    size2 = AbstractC0355e1.m931e((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 38:
                    size2 = AbstractC0355e1.m935i((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 39:
                    size2 = AbstractC0355e1.m930d((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    List list14 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls15 = AbstractC0355e1.f1630a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    List list15 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls16 = AbstractC0355e1.f1630a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls17 = AbstractC0355e1.f1630a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 43:
                    size2 = AbstractC0355e1.m934h((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 44:
                    size2 = AbstractC0355e1.m927a((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls18 = AbstractC0355e1.f1630a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC0341a1, j11);
                    Class cls19 = AbstractC0355e1.f1630a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 47:
                    size2 = AbstractC0355e1.m932f((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 48:
                    size2 = AbstractC0355e1.m933g((List) unsafe.getObject(abstractC0341a1, j11));
                    if (size2 > 0) {
                        iM1118j11 = C0377m.m1118j(i15);
                        iM1119k = C0377m.m1119k(size2);
                        iM1120l3 = iM1119k + iM1118j11;
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC0341a1, j11);
                    InterfaceC0352d1 interfaceC0352d1M1217m4 = c0399t0.m1217m(i13);
                    Class cls20 = AbstractC0355e1.f1630a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iMo886a2 = 0;
                    } else {
                        iMo886a2 = 0;
                        for (int i26 = 0; i26 < size9; i26++) {
                            iMo886a2 += ((AbstractC0340a) list19.get(i26)).mo886a(interfaceC0352d1M1217m4) + (C0377m.m1118j(i15) * 2);
                        }
                    }
                    iM1116h2 += iMo886a2;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    Object object3 = unsafe.getObject(abstractC0341a1, j11);
                    Object obj2 = c0399t0.f1731b[(i13 / 3) * 2];
                    c0399t0.f1742m.getClass();
                    C0384o0 c0384o0 = (C0384o0) object3;
                    C0381n0 c0381n0 = (C0381n0) obj2;
                    if (c0384o0.isEmpty()) {
                        iM1118j10 = 0;
                    } else {
                        iM1118j10 = 0;
                        for (Map.Entry entry : c0384o0.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c0381n0.getClass();
                            int iM1118j14 = C0377m.m1118j(i15);
                            int iM1149a = C0381n0.m1149a(c0381n0.f1700a, key, value);
                            iM1118j10 += C0377m.m1119k(iM1149a) + iM1149a + iM1118j14;
                        }
                    }
                    iM1116h2 += iM1118j10;
                    break;
                case 51:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j = C0377m.m1118j(i15);
                        iM929c = iM1118j + 8;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 52:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j12 = C0377m.m1118j(i15);
                        iM929c = iM1118j12 + 4;
                        iM1116h2 += iM929c;
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        long jM1201z = m1201z(j11, abstractC0341a1);
                        size2 = C0377m.m1118j(i15);
                        iM1120l3 = C0377m.m1120l(jM1201z);
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        long jM1201z2 = m1201z(j11, abstractC0341a1);
                        size2 = C0377m.m1118j(i15);
                        iM1120l3 = C0377m.m1120l(jM1201z2);
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        int iM1200y = m1200y(j11, abstractC0341a1);
                        iM1118j7 = C0377m.m1118j(i15);
                        iMo886a = C0377m.m1120l(iM1200y);
                        iM929c = iMo886a + iM1118j7;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 56:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j = C0377m.m1118j(i15);
                        iM929c = iM1118j + 8;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 57:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j12 = C0377m.m1118j(i15);
                        iM929c = iM1118j12 + 4;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 58:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM929c = C0377m.m1118j(i15) + 1;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 59:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        Object object4 = unsafe.getObject(abstractC0341a1, j11);
                        iM1116h2 = (object4 instanceof C0356f ? C0377m.m1116h(i15, (C0356f) object4) : C0377m.m1117i((String) object4) + C0377m.m1118j(i15)) + iM1116h2;
                    }
                    break;
                case 60:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        Object object5 = unsafe.getObject(abstractC0341a1, j11);
                        InterfaceC0352d1 interfaceC0352d1M1217m5 = c0399t0.m1217m(i13);
                        Class cls21 = AbstractC0355e1.f1630a;
                        int iM1118j15 = C0377m.m1118j(i15);
                        int iMo886a5 = ((AbstractC0340a) object5).mo886a(interfaceC0352d1M1217m5);
                        iM1119k2 = C0377m.m1119k(iMo886a5) + iMo886a5 + iM1118j15;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM929c = C0377m.m1116h(i15, (C0356f) unsafe.getObject(abstractC0341a1, j11));
                        iM1116h2 += iM929c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        int iM1200y2 = m1200y(j11, abstractC0341a1);
                        iM1118j7 = C0377m.m1118j(i15);
                        iMo886a = C0377m.m1119k(iM1200y2);
                        iM929c = iMo886a + iM1118j7;
                        iM1116h2 += iM929c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        int iM1200y3 = m1200y(j11, abstractC0341a1);
                        iM1118j7 = C0377m.m1118j(i15);
                        iMo886a = C0377m.m1120l(iM1200y3);
                        iM929c = iMo886a + iM1118j7;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 64:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j12 = C0377m.m1118j(i15);
                        iM929c = iM1118j12 + 4;
                        iM1116h2 += iM929c;
                    }
                    break;
                case 65:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM1118j = C0377m.m1118j(i15);
                        iM929c = iM1118j + 8;
                        iM1116h2 += iM929c;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        int iM1200y4 = m1200y(j11, abstractC0341a1);
                        iM1118j7 = C0377m.m1118j(i15);
                        iMo886a = C0377m.m1119k((iM1200y4 >> 31) ^ (iM1200y4 << 1));
                        iM929c = iMo886a + iM1118j7;
                        iM1116h2 += iM929c;
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        long jM1201z3 = m1201z(j11, abstractC0341a1);
                        size2 = C0377m.m1118j(i15);
                        iM1120l3 = C0377m.m1120l((jM1201z3 << 1) ^ (jM1201z3 >> 63));
                        iM1119k2 = iM1120l3 + size2;
                        iM1116h2 += iM1119k2;
                    }
                    break;
                case 68:
                    if (c0399t0.m1220q(i15, i13, abstractC0341a1)) {
                        iM929c = ((AbstractC0340a) unsafe.getObject(abstractC0341a1, j11)).mo886a(c0399t0.m1217m(i13)) + (C0377m.m1118j(i15) * 2);
                        iM1116h2 += iM929c;
                    }
                    break;
            }
            i13 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: g */
    public final int mo911g(AbstractC0341a0 abstractC0341a0) {
        int i11;
        int iM903b;
        int i12;
        int[] iArr = this.f1730a;
        int length = iArr.length;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14 += 3) {
            int iM1211L = m1211L(i14);
            int i15 = iArr[i14];
            long j11 = 1048575 & iM1211L;
            int i16 = 1237;
            int iHashCode = 37;
            switch (m1195K(iM1211L)) {
                case 0:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(Double.doubleToLongBits(AbstractC0391q1.f1713c.mo1151d(j11, abstractC0341a0)));
                    i13 = iM903b + i11;
                    break;
                case 1:
                    i11 = i13 * 53;
                    iM903b = Float.floatToIntBits(AbstractC0391q1.f1713c.mo1152e(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 2:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(AbstractC0391q1.f1713c.m1166g(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 3:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(AbstractC0391q1.f1713c.m1166g(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 4:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 5:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(AbstractC0391q1.f1713c.m1166g(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 6:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 7:
                    i12 = i13 * 53;
                    boolean zMo1150c = AbstractC0391q1.f1713c.mo1150c(j11, abstractC0341a0);
                    Charset charset = AbstractC0348c0.f1620a;
                    if (zMo1150c) {
                        i16 = 1231;
                    }
                    i13 = i16 + i12;
                    break;
                case 8:
                    i11 = i13 * 53;
                    iM903b = ((String) AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0)).hashCode();
                    i13 = iM903b + i11;
                    break;
                case 9:
                    Object objM1167h = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0);
                    if (objM1167h != null) {
                        iHashCode = objM1167h.hashCode();
                    }
                    i13 = (i13 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                    i13 = iM903b + i11;
                    break;
                case 11:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 12:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 13:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 14:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(AbstractC0391q1.f1713c.m1166g(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 15:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1165f(j11, abstractC0341a0);
                    i13 = iM903b + i11;
                    break;
                case 16:
                    i11 = i13 * 53;
                    iM903b = AbstractC0348c0.m903b(AbstractC0391q1.f1713c.m1166g(j11, abstractC0341a0));
                    i13 = iM903b + i11;
                    break;
                case 17:
                    Object objM1167h2 = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0);
                    if (objM1167h2 != null) {
                        iHashCode = objM1167h2.hashCode();
                    }
                    i13 = (i13 * 53) + iHashCode;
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
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                    i13 = iM903b + i11;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    i11 = i13 * 53;
                    iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                    i13 = iM903b + i11;
                    break;
                case 51:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(Double.doubleToLongBits(((Double) AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0)).doubleValue()));
                        i13 = iM903b + i11;
                    }
                    break;
                case 52:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = Float.floatToIntBits(((Float) AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0)).floatValue());
                        i13 = iM903b + i11;
                    }
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(m1201z(j11, abstractC0341a0));
                        i13 = iM903b + i11;
                    }
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(m1201z(j11, abstractC0341a0));
                        i13 = iM903b + i11;
                    }
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case 56:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(m1201z(j11, abstractC0341a0));
                        i13 = iM903b + i11;
                    }
                    break;
                case 57:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case 58:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i12 = i13 * 53;
                        boolean zBooleanValue = ((Boolean) AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0)).booleanValue();
                        Charset charset2 = AbstractC0348c0.f1620a;
                        if (zBooleanValue) {
                            i16 = 1231;
                        }
                        i13 = i16 + i12;
                    }
                    break;
                case 59:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = ((String) AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0)).hashCode();
                        i13 = iM903b + i11;
                    }
                    break;
                case 60:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                        i13 = iM903b + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                        i13 = iM903b + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case 64:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case 65:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(m1201z(j11, abstractC0341a0));
                        i13 = iM903b + i11;
                    }
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = m1200y(j11, abstractC0341a0);
                        i13 = iM903b + i11;
                    }
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0348c0.m903b(m1201z(j11, abstractC0341a0));
                        i13 = iM903b + i11;
                    }
                    break;
                case 68:
                    if (m1220q(i15, i14, abstractC0341a0)) {
                        i11 = i13 * 53;
                        iM903b = AbstractC0391q1.f1713c.m1167h(j11, abstractC0341a0).hashCode();
                        i13 = iM903b + i11;
                    }
                    break;
            }
        }
        this.f1741l.getClass();
        return abstractC0341a0.unknownFields.hashCode() + (i13 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: h */
    public final boolean mo912h(AbstractC0341a0 abstractC0341a0, AbstractC0341a0 abstractC0341a1) {
        int[] iArr = this.f1730a;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            boolean zM938l = true;
            if (i11 < length) {
                int iM1211L = m1211L(i11);
                long j11 = iM1211L & 1048575;
                switch (m1195K(iM1211L)) {
                    case 0:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p1 = AbstractC0391q1.f1713c;
                            if (Double.doubleToLongBits(abstractC0388p1.mo1151d(j11, abstractC0341a0)) != Double.doubleToLongBits(abstractC0388p1.mo1151d(j11, abstractC0341a1))) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p2 = AbstractC0391q1.f1713c;
                            if (Float.floatToIntBits(abstractC0388p2.mo1152e(j11, abstractC0341a0)) != Float.floatToIntBits(abstractC0388p2.mo1152e(j11, abstractC0341a1))) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p3 = AbstractC0391q1.f1713c;
                            if (abstractC0388p3.m1166g(j11, abstractC0341a0) != abstractC0388p3.m1166g(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p4 = AbstractC0391q1.f1713c;
                            if (abstractC0388p4.m1166g(j11, abstractC0341a0) != abstractC0388p4.m1166g(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p5 = AbstractC0391q1.f1713c;
                            if (abstractC0388p5.m1165f(j11, abstractC0341a0) != abstractC0388p5.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p6 = AbstractC0391q1.f1713c;
                            if (abstractC0388p6.m1166g(j11, abstractC0341a0) != abstractC0388p6.m1166g(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p7 = AbstractC0391q1.f1713c;
                            if (abstractC0388p7.m1165f(j11, abstractC0341a0) != abstractC0388p7.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p8 = AbstractC0391q1.f1713c;
                            if (abstractC0388p8.mo1150c(j11, abstractC0341a0) != abstractC0388p8.mo1150c(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p9 = AbstractC0391q1.f1713c;
                            if (!AbstractC0355e1.m938l(abstractC0388p9.m1167h(j11, abstractC0341a0), abstractC0388p9.m1167h(j11, abstractC0341a1))) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p10 = AbstractC0391q1.f1713c;
                            if (!AbstractC0355e1.m938l(abstractC0388p10.m1167h(j11, abstractC0341a0), abstractC0388p10.m1167h(j11, abstractC0341a1))) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p11 = AbstractC0391q1.f1713c;
                            if (!AbstractC0355e1.m938l(abstractC0388p11.m1167h(j11, abstractC0341a0), abstractC0388p11.m1167h(j11, abstractC0341a1))) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p12 = AbstractC0391q1.f1713c;
                            if (abstractC0388p12.m1165f(j11, abstractC0341a0) != abstractC0388p12.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p13 = AbstractC0391q1.f1713c;
                            if (abstractC0388p13.m1165f(j11, abstractC0341a0) != abstractC0388p13.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p14 = AbstractC0391q1.f1713c;
                            if (abstractC0388p14.m1165f(j11, abstractC0341a0) != abstractC0388p14.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p15 = AbstractC0391q1.f1713c;
                            if (abstractC0388p15.m1166g(j11, abstractC0341a0) != abstractC0388p15.m1166g(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p16 = AbstractC0391q1.f1713c;
                            if (abstractC0388p16.m1165f(j11, abstractC0341a0) != abstractC0388p16.m1165f(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p17 = AbstractC0391q1.f1713c;
                            if (abstractC0388p17.m1166g(j11, abstractC0341a0) != abstractC0388p17.m1166g(j11, abstractC0341a1)) {
                                zM938l = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m1214j(abstractC0341a0, abstractC0341a1, i11)) {
                            zM938l = false;
                        } else {
                            AbstractC0388p1 abstractC0388p18 = AbstractC0391q1.f1713c;
                            if (!AbstractC0355e1.m938l(abstractC0388p18.m1167h(j11, abstractC0341a0), abstractC0388p18.m1167h(j11, abstractC0341a1))) {
                                zM938l = false;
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
                        AbstractC0388p1 abstractC0388p19 = AbstractC0391q1.f1713c;
                        zM938l = AbstractC0355e1.m938l(abstractC0388p19.m1167h(j11, abstractC0341a0), abstractC0388p19.m1167h(j11, abstractC0341a1));
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        AbstractC0388p1 abstractC0388p20 = AbstractC0391q1.f1713c;
                        zM938l = AbstractC0355e1.m938l(abstractC0388p20.m1167h(j11, abstractC0341a0), abstractC0388p20.m1167h(j11, abstractC0341a1));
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
                        AbstractC0388p1 abstractC0388p21 = AbstractC0391q1.f1713c;
                        if (abstractC0388p21.m1165f(j12, abstractC0341a0) != abstractC0388p21.m1165f(j12, abstractC0341a1) || !AbstractC0355e1.m938l(abstractC0388p21.m1167h(j11, abstractC0341a0), abstractC0388p21.m1167h(j11, abstractC0341a1))) {
                            zM938l = false;
                        }
                        break;
                }
                if (zM938l) {
                    i11 += 3;
                }
            } else {
                this.f1741l.getClass();
                if (abstractC0341a0.unknownFields.equals(abstractC0341a1.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC0352d1
    /* JADX INFO: renamed from: i */
    public final void mo913i(java.lang.Object r19, androidx.datastore.preferences.protobuf.C0371k r20, androidx.datastore.preferences.protobuf.C0383o r21) {
        /*
            Method dump skipped, instruction units count: 1926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0399t0.mo913i(java.lang.Object, androidx.datastore.preferences.protobuf.k, androidx.datastore.preferences.protobuf.o):void");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1214j(AbstractC0341a0 abstractC0341a0, AbstractC0341a0 abstractC0341a1, int i11) {
        return m1218n(i11, abstractC0341a0) == m1218n(i11, abstractC0341a1);
    }

    /* JADX INFO: renamed from: k */
    public final void m1215k(int i11, Object obj, Object obj2) {
        int i12 = this.f1730a[i11];
        if (AbstractC0391q1.f1713c.m1167h(m1211L(i11) & 1048575, obj) == null) {
            return;
        }
        m1216l(i11);
    }

    /* JADX INFO: renamed from: l */
    public final void m1216l(int i11) {
        if (this.f1731b[AbstractC0073a.m150b(i11, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC0352d1 m1217m(int i11) {
        int i12 = (i11 / 3) * 2;
        Object[] objArr = this.f1731b;
        InterfaceC0352d1 interfaceC0352d1 = (InterfaceC0352d1) objArr[i12];
        if (interfaceC0352d1 != null) {
            return interfaceC0352d1;
        }
        InterfaceC0352d1 interfaceC0352d1M897a = C0342a1.f1611c.m897a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC0352d1M897a;
        return interfaceC0352d1M897a;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1218n(int i11, Object obj) {
        int i12 = this.f1730a[i11 + 2];
        long j11 = i12 & 1048575;
        if (j11 == 1048575) {
            int iM1211L = m1211L(i11);
            long j12 = iM1211L & 1048575;
            switch (m1195K(iM1211L)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC0391q1.f1713c.mo1151d(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC0391q1.f1713c.mo1152e(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC0391q1.f1713c.m1166g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC0391q1.f1713c.m1166g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC0391q1.f1713c.m1166g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC0391q1.f1713c.mo1150c(j12, obj);
                case 8:
                    Object objM1167h = AbstractC0391q1.f1713c.m1167h(j12, obj);
                    if (objM1167h instanceof String) {
                        return !((String) objM1167h).isEmpty();
                    }
                    if (objM1167h instanceof C0356f) {
                        return !C0356f.f1633c.equals(objM1167h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC0391q1.f1713c.m1167h(j12, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C0356f.f1633c.equals(AbstractC0391q1.f1713c.m1167h(j12, obj));
                case 11:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC0391q1.f1713c.m1166g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC0391q1.f1713c.m1165f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC0391q1.f1713c.m1166g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC0391q1.f1713c.m1167h(j12, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i12 >>> 20)) & AbstractC0391q1.f1713c.m1165f(j11, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1219o(Object obj, int i11, int i12, int i13, int i14) {
        if (i12 == 1048575) {
            return m1218n(i11, obj);
        }
        return (i13 & i14) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m1220q(int i11, int i12, Object obj) {
        return AbstractC0391q1.f1713c.m1165f((long) (this.f1730a[i12 + 2] & 1048575), obj) == i11;
    }

    /* JADX INFO: renamed from: r */
    public final void m1221r(Object obj, int i11, Object obj2, C0383o c0383o, C0371k c0371k) throws C0351d0, C3495r0 {
        long jM1211L = m1211L(i11) & 1048575;
        Object objM1167h = AbstractC0391q1.f1713c.m1167h(jM1211L, obj);
        C0387p0 c0387p0 = this.f1742m;
        if (objM1167h == null) {
            c0387p0.getClass();
            objM1167h = C0384o0.f1704b.m1160b();
            AbstractC0391q1.m1186o(jM1211L, obj, objM1167h);
        } else {
            c0387p0.getClass();
            if (!((C0384o0) objM1167h).f1705a) {
                C0384o0 c0384o0M1160b = C0384o0.f1704b.m1160b();
                C0387p0.m1162a(c0384o0M1160b, objM1167h);
                AbstractC0391q1.m1186o(jM1211L, obj, c0384o0M1160b);
                objM1167h = c0384o0M1160b;
            }
        }
        c0387p0.getClass();
        C0384o0 c0384o0 = (C0384o0) objM1167h;
        C0378m0 c0378m0 = ((C0381n0) obj2).f1700a;
        c0371k.m1036K0(2);
        AbstractC0365i abstractC0365i = (AbstractC0365i) c0371k.f1678e;
        int iMo974e = abstractC0365i.mo974e(abstractC0365i.mo991v());
        Object obj3 = c0378m0.f1698c;
        Object objM1027G = "";
        Object objM1027G2 = obj3;
        while (true) {
            try {
                int iM1058c = c0371k.m1058c();
                if (iM1058c == Integer.MAX_VALUE || abstractC0365i.mo972c()) {
                    break;
                }
                if (iM1058c == 1) {
                    objM1027G = c0371k.m1027G(c0378m0.f1696a, null, null);
                } else if (iM1058c != 2) {
                    try {
                        if (!c0371k.m1040M0()) {
                            throw new C0354e0("Unable to parse map entry.");
                        }
                    } catch (C0351d0 unused) {
                        if (!c0371k.m1040M0()) {
                            throw new C0354e0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM1027G2 = c0371k.m1027G(c0378m0.f1697b, obj3.getClass(), c0383o);
                }
            } catch (Throwable th2) {
                abstractC0365i.mo973d(iMo974e);
                throw th2;
            }
        }
        c0384o0.put(objM1027G, objM1027G2);
        abstractC0365i.mo973d(iMo974e);
    }

    /* JADX INFO: renamed from: s */
    public final void m1222s(int i11, Object obj, Object obj2) {
        if (m1218n(i11, obj2)) {
            long jM1211L = m1211L(i11) & 1048575;
            Unsafe unsafe = f1729o;
            Object object = unsafe.getObject(obj2, jM1211L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f1730a[i11] + " is present but null: " + obj2);
            }
            InterfaceC0352d1 interfaceC0352d1M1217m = m1217m(i11);
            if (!m1218n(i11, obj)) {
                if (m1197p(object)) {
                    AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1M1217m.mo908d();
                    interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d, object);
                    unsafe.putObject(obj, jM1211L, abstractC0341a0Mo908d);
                } else {
                    unsafe.putObject(obj, jM1211L, object);
                }
                m1207G(i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM1211L);
            if (!m1197p(object2)) {
                AbstractC0341a0 abstractC0341a0Mo908d2 = interfaceC0352d1M1217m.mo908d();
                interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d2, object2);
                unsafe.putObject(obj, jM1211L, abstractC0341a0Mo908d2);
                object2 = abstractC0341a0Mo908d2;
            }
            interfaceC0352d1M1217m.mo905a(object2, object);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m1223t(int i11, Object obj, Object obj2) {
        int[] iArr = this.f1730a;
        int i12 = iArr[i11];
        if (m1220q(i12, i11, obj2)) {
            long jM1211L = m1211L(i11) & 1048575;
            Unsafe unsafe = f1729o;
            Object object = unsafe.getObject(obj2, jM1211L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i11] + " is present but null: " + obj2);
            }
            InterfaceC0352d1 interfaceC0352d1M1217m = m1217m(i11);
            if (!m1220q(i12, i11, obj)) {
                if (m1197p(object)) {
                    AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1M1217m.mo908d();
                    interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d, object);
                    unsafe.putObject(obj, jM1211L, abstractC0341a0Mo908d);
                } else {
                    unsafe.putObject(obj, jM1211L, object);
                }
                m1208H(i12, i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM1211L);
            if (!m1197p(object2)) {
                AbstractC0341a0 abstractC0341a0Mo908d2 = interfaceC0352d1M1217m.mo908d();
                interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d2, object2);
                unsafe.putObject(obj, jM1211L, abstractC0341a0Mo908d2);
                object2 = abstractC0341a0Mo908d2;
            }
            interfaceC0352d1M1217m.mo905a(object2, object);
        }
    }

    /* JADX INFO: renamed from: u */
    public final Object m1224u(int i11, Object obj) {
        InterfaceC0352d1 interfaceC0352d1M1217m = m1217m(i11);
        long jM1211L = m1211L(i11) & 1048575;
        if (!m1218n(i11, obj)) {
            return interfaceC0352d1M1217m.mo908d();
        }
        Object object = f1729o.getObject(obj, jM1211L);
        if (m1197p(object)) {
            return object;
        }
        AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1M1217m.mo908d();
        if (object != null) {
            interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d, object);
        }
        return abstractC0341a0Mo908d;
    }

    /* JADX INFO: renamed from: v */
    public final Object m1225v(int i11, int i12, Object obj) {
        InterfaceC0352d1 interfaceC0352d1M1217m = m1217m(i12);
        if (!m1220q(i11, i12, obj)) {
            return interfaceC0352d1M1217m.mo908d();
        }
        Object object = f1729o.getObject(obj, m1211L(i12) & 1048575);
        if (m1197p(object)) {
            return object;
        }
        AbstractC0341a0 abstractC0341a0Mo908d = interfaceC0352d1M1217m.mo908d();
        if (object != null) {
            interfaceC0352d1M1217m.mo905a(abstractC0341a0Mo908d, object);
        }
        return abstractC0341a0Mo908d;
    }
}
