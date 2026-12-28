package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0351d0;
import androidx.datastore.preferences.protobuf.C0371k;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p004a3.AbstractC0073a;
import p004a3.C0076d;
import p115e8.C4206c;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3444e1 implements InterfaceC3480n1 {

    /* JADX INFO: renamed from: k */
    public static final int[] f19182k = new int[0];

    /* JADX INFO: renamed from: l */
    public static final Unsafe f19183l = AbstractC3449f2.m10542k();

    /* JADX INFO: renamed from: a */
    public final int[] f19184a;

    /* JADX INFO: renamed from: b */
    public final Object[] f19185b;

    /* JADX INFO: renamed from: c */
    public final int f19186c;

    /* JADX INFO: renamed from: d */
    public final int f19187d;

    /* JADX INFO: renamed from: e */
    public final AbstractC3426a f19188e;

    /* JADX INFO: renamed from: f */
    public final boolean f19189f;

    /* JADX INFO: renamed from: g */
    public final int[] f19190g;

    /* JADX INFO: renamed from: h */
    public final int f19191h;

    /* JADX INFO: renamed from: i */
    public final int f19192i;

    /* JADX INFO: renamed from: j */
    public final C3439d0 f19193j;

    public C3444e1(int[] iArr, Object[] objArr, int i11, int i12, AbstractC3426a abstractC3426a, int[] iArr2, int i13, int i14, C3439d0 c3439d0, C3439d0 c3439d1) {
        this.f19184a = iArr;
        this.f19185b = objArr;
        this.f19186c = i11;
        this.f19187d = i12;
        this.f19189f = abstractC3426a instanceof AbstractC3455h0;
        this.f19190g = iArr2;
        this.f19191h = i13;
        this.f19192i = i14;
        this.f19193j = c3439d0;
        this.f19188e = abstractC3426a;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0354  */
    /* JADX WARN: Code duplicated, block: B:180:0x03a8  */
    /* JADX INFO: renamed from: A */
    public static C3444e1 m10469A(C3476m1 c3476m1, C3439d0 c3439d0, C3439d0 c3439d1) {
        int i11;
        int iCharAt;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        char cCharAt;
        int i19;
        int i21;
        char cCharAt2;
        int i22;
        char cCharAt3;
        int i23;
        char cCharAt4;
        int i24;
        char cCharAt5;
        int i25;
        char cCharAt6;
        int i26;
        char cCharAt7;
        Object[] objArr;
        int i27;
        int i28;
        int i29;
        int i31;
        int iObjectFieldOffset;
        int i32;
        int iObjectFieldOffset2;
        int i33;
        int iObjectFieldOffset3;
        int i34;
        Field fieldM10473M;
        int i35;
        char cCharAt8;
        int i36;
        Field fieldM10473M2;
        Field fieldM10473M3;
        int i37;
        char cCharAt9;
        int i38;
        char cCharAt10;
        int i39;
        int i41;
        char cCharAt11;
        int i42;
        char cCharAt12;
        String str = c3476m1.f19248b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i43 = 1;
            while (true) {
                i11 = i43 + 1;
                if (str.charAt(i43) < 55296) {
                    break;
                }
                i43 = i11;
            }
        } else {
            i11 = 1;
        }
        int i44 = i11 + 1;
        int iCharAt2 = str.charAt(i11);
        if (iCharAt2 >= 55296) {
            int i45 = iCharAt2 & 8191;
            int i46 = 13;
            while (true) {
                i42 = i44 + 1;
                cCharAt12 = str.charAt(i44);
                if (cCharAt12 < 55296) {
                    break;
                }
                i45 |= (cCharAt12 & 8191) << i46;
                i46 += 13;
                i44 = i42;
            }
            iCharAt2 = i45 | (cCharAt12 << i46);
            i44 = i42;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            i16 = 0;
            iCharAt = 0;
            i12 = 0;
            i15 = 0;
            i17 = 0;
            iArr = f19182k;
            i14 = 0;
        } else {
            int i47 = i44 + 1;
            int iCharAt3 = str.charAt(i44);
            if (iCharAt3 >= 55296) {
                int i48 = iCharAt3 & 8191;
                int i49 = 13;
                while (true) {
                    i26 = i47 + 1;
                    cCharAt7 = str.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i26;
                }
                iCharAt3 = i48 | (cCharAt7 << i49);
                i47 = i26;
            }
            int i51 = i47 + 1;
            int iCharAt4 = str.charAt(i47);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = 13;
                while (true) {
                    i25 = i51 + 1;
                    cCharAt6 = str.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i25;
                }
                iCharAt4 = i52 | (cCharAt6 << i53);
                i51 = i25;
            }
            int i54 = i51 + 1;
            int iCharAt5 = str.charAt(i51);
            if (iCharAt5 >= 55296) {
                int i55 = iCharAt5 & 8191;
                int i56 = 13;
                while (true) {
                    i24 = i54 + 1;
                    cCharAt5 = str.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i24;
                }
                iCharAt5 = i55 | (cCharAt5 << i56);
                i54 = i24;
            }
            int i57 = i54 + 1;
            int iCharAt6 = str.charAt(i54);
            if (iCharAt6 >= 55296) {
                int i58 = iCharAt6 & 8191;
                int i59 = 13;
                while (true) {
                    i23 = i57 + 1;
                    cCharAt4 = str.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i23;
                }
                iCharAt6 = i58 | (cCharAt4 << i59);
                i57 = i23;
            }
            int i60 = i57 + 1;
            iCharAt = str.charAt(i57);
            if (iCharAt >= 55296) {
                int i61 = iCharAt & 8191;
                int i62 = 13;
                while (true) {
                    i22 = i60 + 1;
                    cCharAt3 = str.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i22;
                }
                iCharAt = i61 | (cCharAt3 << i62);
                i60 = i22;
            }
            int i63 = i60 + 1;
            int iCharAt7 = str.charAt(i60);
            if (iCharAt7 >= 55296) {
                int i64 = iCharAt7 & 8191;
                int i65 = 13;
                while (true) {
                    i21 = i63 + 1;
                    cCharAt2 = str.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i21;
                }
                iCharAt7 = i64 | (cCharAt2 << i65);
                i63 = i21;
            }
            int i66 = i63 + 1;
            if (str.charAt(i63) >= 55296) {
                while (true) {
                    i19 = i66 + 1;
                    if (str.charAt(i66) < 55296) {
                        break;
                    }
                    i66 = i19;
                }
                i66 = i19;
            }
            int i67 = i66 + 1;
            int iCharAt8 = str.charAt(i66);
            if (iCharAt8 >= 55296) {
                int i68 = iCharAt8 & 8191;
                int i69 = 13;
                while (true) {
                    i18 = i67 + 1;
                    cCharAt = str.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i18;
                }
                iCharAt8 = i68 | (cCharAt << i69);
                i67 = i18;
            }
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i70 = (iCharAt3 * 2) + iCharAt4;
            int i71 = iCharAt7;
            i12 = iCharAt5;
            i13 = i71;
            i14 = iCharAt3;
            i44 = i67;
            i15 = iCharAt6;
            i16 = i70;
            i17 = iCharAt8;
        }
        Unsafe unsafe = f19183l;
        Object[] objArr2 = c3476m1.f19249c;
        Class<?> cls = c3476m1.f19247a.getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[iCharAt * 2];
        int i72 = i17 + i13;
        int i73 = i72;
        int i74 = i17;
        int i75 = 0;
        int i76 = 0;
        while (i44 < length) {
            int i77 = i44 + 1;
            int iCharAt9 = str.charAt(i44);
            int i78 = length;
            if (iCharAt9 >= 55296) {
                int i79 = iCharAt9 & 8191;
                int i80 = i77;
                int i81 = 13;
                while (true) {
                    i41 = i80 + 1;
                    cCharAt11 = str.charAt(i80);
                    objArr = objArr2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i41;
                    objArr2 = objArr;
                }
                iCharAt9 = i79 | (cCharAt11 << i81);
                i27 = i41;
            } else {
                objArr = objArr2;
                i27 = i77;
            }
            int i82 = i27 + 1;
            int iCharAt10 = str.charAt(i27);
            if (iCharAt10 >= 55296) {
                int i83 = iCharAt10 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i38 = i84 + 1;
                    cCharAt10 = str.charAt(i84);
                    i39 = i83;
                    if (cCharAt10 < 55296) {
                        break;
                    }
                    i83 = i39 | ((cCharAt10 & 8191) << i85);
                    i85 += 13;
                    i84 = i38;
                }
                iCharAt10 = i39 | (cCharAt10 << i85);
                i28 = i38;
            } else {
                i28 = i82;
            }
            int i86 = iCharAt9;
            int i87 = iCharAt10 & ScoverState.TYPE_NFC_SMART_COVER;
            int[] iArr3 = iArr2;
            if ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
                iArr[i76] = i75;
                i76++;
            }
            int i88 = i14;
            if (i87 >= 51) {
                int i89 = i28 + 1;
                int iCharAt11 = str.charAt(i28);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i90 = iCharAt11 & 8191;
                    int i91 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt9 = str.charAt(i89);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i90 |= (cCharAt9 & 8191) << i91;
                        i91 += 13;
                        i89 = i37;
                        c11 = 55296;
                    }
                    iCharAt11 = i90 | (cCharAt9 << i91);
                    i89 = i37;
                }
                int i92 = i87 - 51;
                int i93 = iCharAt11;
                if (i92 == 9 || i92 == 17) {
                    objArr3[AbstractC0073a.m150b(i75, 3, 2, 1)] = objArr[i16];
                    i16++;
                } else if (i92 == 12 && (c3476m1.m10644a().equals(EnumC3464j1.PROTO2) || (iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0)) {
                    objArr3[AbstractC0073a.m150b(i75, 3, 2, 1)] = objArr[i16];
                    i16++;
                }
                int i94 = i93 * 2;
                Object obj = objArr[i94];
                if (obj instanceof Field) {
                    fieldM10473M2 = (Field) obj;
                } else {
                    fieldM10473M2 = m10473M((String) obj, cls);
                    objArr[i94] = fieldM10473M2;
                    iArr[i73] = i75;
                    i73++;
                }
                int i95 = i72;
                i33 = i16;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM10473M2);
                int i96 = i94 + 1;
                Object obj2 = objArr[i96];
                if (obj2 instanceof Field) {
                    fieldM10473M3 = (Field) obj2;
                } else {
                    fieldM10473M3 = m10473M((String) obj2, cls);
                    objArr[i96] = fieldM10473M3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM10473M3);
                i32 = i89;
                i34 = 0;
                i29 = i95;
                objArr3 = objArr3;
            } else {
                int i97 = i72;
                int i98 = i16 + 1;
                Field fieldM10473M4 = m10473M((String) objArr[i16], cls);
                if (i87 == 9 || i87 == 17) {
                    i29 = i97;
                    objArr3[AbstractC0073a.m150b(i75, 3, 2, 1)] = fieldM10473M4.getType();
                } else {
                    if (i87 == 27 || i87 == 49) {
                        i29 = i97;
                        i36 = i16 + 2;
                        objArr3[AbstractC0073a.m150b(i75, 3, 2, 1)] = objArr[i98];
                    } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                        i29 = i97;
                        if (c3476m1.m10644a() == EnumC3464j1.PROTO2 || (iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                            i36 = i16 + 2;
                            objArr3[AbstractC0073a.m150b(i75, 3, 2, 1)] = objArr[i98];
                        }
                    } else {
                        if (i87 == 50) {
                            int i99 = i74 + 1;
                            iArr[i74] = i75;
                            int i100 = (i75 / 3) * 2;
                            int i101 = i16 + 2;
                            objArr3[i100] = objArr[i98];
                            if ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
                                i31 = i16 + 3;
                                objArr3[i100 + 1] = objArr[i101];
                                i29 = i97;
                                i74 = i99;
                            } else {
                                i31 = i101;
                                i74 = i99;
                                i29 = i97;
                            }
                        } else {
                            i29 = i97;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM10473M4);
                        if ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 || i87 > 17) {
                            i32 = i28;
                            iObjectFieldOffset2 = 1048575;
                            i33 = i31;
                            iObjectFieldOffset3 = iObjectFieldOffset;
                            i34 = 0;
                        } else {
                            i32 = i28 + 1;
                            int iCharAt12 = str.charAt(i28);
                            if (iCharAt12 >= 55296) {
                                int i102 = iCharAt12 & 8191;
                                int i103 = 13;
                                while (true) {
                                    i35 = i32 + 1;
                                    cCharAt8 = str.charAt(i32);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i102 |= (cCharAt8 & 8191) << i103;
                                    i103 += 13;
                                    i32 = i35;
                                }
                                iCharAt12 = i102 | (cCharAt8 << i103);
                                i32 = i35;
                            }
                            int i104 = (iCharAt12 / 32) + (i88 * 2);
                            Object obj3 = objArr[i104];
                            if (obj3 instanceof Field) {
                                fieldM10473M = (Field) obj3;
                            } else {
                                fieldM10473M = m10473M((String) obj3, cls);
                                objArr[i104] = fieldM10473M;
                            }
                            int i105 = iCharAt12;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM10473M);
                            i34 = i105 % 32;
                            i33 = i31;
                            iObjectFieldOffset3 = iObjectFieldOffset;
                        }
                    }
                    i31 = i36;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM10473M4);
                    if ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i32 = i28;
                        iObjectFieldOffset2 = 1048575;
                        i33 = i31;
                        iObjectFieldOffset3 = iObjectFieldOffset;
                        i34 = 0;
                    } else {
                        i32 = i28;
                        iObjectFieldOffset2 = 1048575;
                        i33 = i31;
                        iObjectFieldOffset3 = iObjectFieldOffset;
                        i34 = 0;
                    }
                }
                i31 = i98;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM10473M4);
                if ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                    i32 = i28;
                    iObjectFieldOffset2 = 1048575;
                    i33 = i31;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                    i34 = 0;
                } else {
                    i32 = i28;
                    iObjectFieldOffset2 = 1048575;
                    i33 = i31;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                    i34 = 0;
                }
            }
            int i106 = i75 + 1;
            iArr3[i75] = i86;
            int i107 = i75 + 2;
            iArr3[i106] = ((iCharAt10 & 512) != 0 ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? Integer.MIN_VALUE : 0) | (i87 << 20) | iObjectFieldOffset3;
            i75 += 3;
            iArr3[i107] = (i34 << 20) | iObjectFieldOffset2;
            objArr3 = objArr3;
            i44 = i32;
            length = i78;
            iArr2 = iArr3;
            objArr2 = objArr;
            i72 = i29;
            i16 = i33;
            i14 = i88;
            str = str;
        }
        return new C3444e1(iArr2, objArr3, i12, i15, c3476m1.f19247a, iArr, i17, i72, c3439d0, c3439d1);
    }

    /* JADX INFO: renamed from: B */
    public static long m10470B(int i11) {
        return i11 & 1048575;
    }

    /* JADX INFO: renamed from: C */
    public static int m10471C(long j11, Object obj) {
        return ((Integer) AbstractC3449f2.f19203c.m10519h(j11, obj)).intValue();
    }

    /* JADX INFO: renamed from: D */
    public static long m10472D(long j11, Object obj) {
        return ((Long) AbstractC3449f2.f19203c.m10519h(j11, obj)).longValue();
    }

    /* JADX INFO: renamed from: M */
    public static Field m10473M(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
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
            throw new RuntimeException(sbM8501r.toString(), e2);
        }
    }

    /* JADX INFO: renamed from: S */
    public static int m10474S(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: l */
    public static void m10475l(Object obj) {
        if (!m10477t(obj)) {
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "Mutating immutable message: "));
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m10476m(byte[] bArr, int i11, int i12, EnumC3501s2 enumC3501s2, Class cls, C3438d c3438d) throws C3499s0 {
        switch (AbstractC3440d1.f19179a[enumC3501s2.ordinal()]) {
            case 1:
                int iM10555k = C3453g2.m10555k(bArr, i11, c3438d);
                c3438d.f19175c = Boolean.valueOf(c3438d.f19174b != 0);
                return iM10555k;
            case 2:
                return C3453g2.m10546a(bArr, i11, c3438d);
            case 3:
                c3438d.f19175c = Double.valueOf(Double.longBitsToDouble(C3453g2.m10548c(i11, bArr)));
                return i11 + 8;
            case 4:
            case 5:
                c3438d.f19175c = Integer.valueOf(C3453g2.m10547b(i11, bArr));
                return i11 + 4;
            case 6:
            case 7:
                c3438d.f19175c = Long.valueOf(C3453g2.m10548c(i11, bArr));
                return i11 + 8;
            case 8:
                c3438d.f19175c = Float.valueOf(Float.intBitsToFloat(C3453g2.m10547b(i11, bArr)));
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                int iM10553i = C3453g2.m10553i(bArr, i11, c3438d);
                c3438d.f19175c = Integer.valueOf(c3438d.f19173a);
                return iM10553i;
            case 12:
            case 13:
                int iM10555k2 = C3453g2.m10555k(bArr, i11, c3438d);
                c3438d.f19175c = Long.valueOf(c3438d.f19174b);
                return iM10555k2;
            case 14:
                InterfaceC3480n1 interfaceC3480n1M10638a = C3468k1.f19234c.m10638a(cls);
                AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10638a.mo10495d();
                int iM10561s = C3453g2.m10561s(abstractC3455h0Mo10495d, interfaceC3480n1M10638a, bArr, i11, i12, c3438d);
                interfaceC3480n1M10638a.mo10493b(abstractC3455h0Mo10495d);
                c3438d.f19175c = abstractC3455h0Mo10495d;
                return iM10561s;
            case 15:
                int iM10553i2 = C3453g2.m10553i(bArr, i11, c3438d);
                c3438d.f19175c = Integer.valueOf(AbstractC3474m.m10640b(c3438d.f19173a));
                return iM10553i2;
            case 16:
                int iM10555k3 = C3453g2.m10555k(bArr, i11, c3438d);
                c3438d.f19175c = Long.valueOf(AbstractC3474m.m10641c(c3438d.f19174b));
                return iM10555k3;
            case 17:
                int iM10553i3 = C3453g2.m10553i(bArr, i11, c3438d);
                int i13 = c3438d.f19173a;
                if (i13 < 0) {
                    throw C3499s0.m10735e();
                }
                String strM10564g = "";
                if (i13 == 0) {
                    c3438d.f19175c = "";
                    return iM10553i3;
                }
                if (i13 == 0) {
                    C3453g2 c3453g2 = AbstractC3465j2.f19225a;
                } else {
                    strM10564g = AbstractC3465j2.f19225a.m10564g(iM10553i3, i13, bArr);
                }
                c3438d.f19175c = strM10564g;
                return iM10553i3 + i13;
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m10477t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC3455h0) {
            return ((AbstractC3455h0) obj).m10576k();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final int m10478E(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, C3438d c3438d) throws C3499s0 {
        byte[] bArr2;
        C3438d c3438d2;
        int i14;
        Unsafe unsafe = f19183l;
        Object objM10505p = m10505p(i13);
        Object object = unsafe.getObject(obj, j11);
        if (!((C3432b1) object).f19167a) {
            C3432b1 c3432b1M10444c = C3432b1.f19166b.m10444c();
            C3453g2.m10559q(c3432b1M10444c, object);
            unsafe.putObject(obj, j11, c3432b1M10444c);
            object = c3432b1M10444c;
        }
        C0076d c0076d = ((C3428a1) objM10505p).f19156a;
        C3432b1 c3432b1 = (C3432b1) object;
        int iM10553i = C3453g2.m10553i(bArr, i11, c3438d);
        int i15 = c3438d.f19173a;
        if (i15 < 0 || i15 > i12 - iM10553i) {
            throw C3499s0.m10737g();
        }
        int i16 = i15 + iM10553i;
        Object obj2 = c0076d.f180d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (iM10553i < i16) {
            int iM10552h = iM10553i + 1;
            int i17 = bArr[iM10553i];
            if (i17 < 0) {
                iM10552h = C3453g2.m10552h(i17, bArr, iM10552h, c3438d);
                i17 = c3438d.f19173a;
            }
            int i18 = iM10552h;
            int i19 = i17 >>> 3;
            int i21 = i17 & 7;
            if (i19 == 1) {
                bArr2 = bArr;
                int i22 = i12;
                c3438d2 = c3438d;
                if (i21 == ((EnumC3501s2) c0076d.f178b).m10739b()) {
                    i14 = i22;
                    iM10553i = m10476m(bArr2, i18, i14, (EnumC3501s2) c0076d.f178b, null, c3438d2);
                    obj3 = c3438d2.f19175c;
                } else {
                    i14 = i22;
                }
                bArr = bArr2;
                i12 = i14;
                c3438d = c3438d2;
            } else if (i19 == 2 && i21 == ((EnumC3501s2) c0076d.f179c).m10739b()) {
                byte[] bArr3 = bArr;
                int i23 = i12;
                C3438d c3438d3 = c3438d;
                iM10553i = m10476m(bArr3, i18, i23, (EnumC3501s2) c0076d.f179c, obj2.getClass(), c3438d3);
                obj4 = c3438d3.f19175c;
                i12 = i23;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i14 = i12;
                c3438d2 = c3438d;
            }
            iM10553i = C3453g2.m10563u(i17, bArr2, i18, i14, c3438d2);
            bArr = bArr2;
            i12 = i14;
            c3438d = c3438d2;
        }
        if (iM10553i != i16) {
            throw C3499s0.m10736f();
        }
        c3432b1.put(obj3, obj4);
        return i16;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: F */
    public final int m10479F(java.lang.Object r29, byte[] r30, int r31, int r32, int r33, com.sec.spac.shaded.google.protobuf.C3438d r34) throws com.sec.spac.shaded.google.protobuf.C3499s0 {
        /*
            Method dump skipped, instruction units count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sec.spac.shaded.google.protobuf.C3444e1.m10479F(java.lang.Object, byte[], int, int, int, com.sec.spac.shaded.google.protobuf.d):int");
    }

    /* JADX INFO: renamed from: G */
    public final int m10480G(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, C3438d c3438d) throws C3499s0 {
        int i19;
        Unsafe unsafe = f19183l;
        long j12 = this.f19184a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(Double.longBitsToDouble(C3453g2.m10548c(i11, bArr))));
                int i21 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i21;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(Float.intBitsToFloat(C3453g2.m10547b(i11, bArr))));
                int i22 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i22;
            case MOCRLang.RUSSIAN /* 53 */:
            case MOCRLang.SERBIAN /* 54 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM10555k = C3453g2.m10555k(bArr, i11, c3438d);
                unsafe.putObject(obj, j11, Long.valueOf(c3438d.f19174b));
                unsafe.putInt(obj, j12, i14);
                return iM10555k;
            case MOCRLang.UKRAINIAN /* 55 */:
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM10553i = C3453g2.m10553i(bArr, i11, c3438d);
                unsafe.putObject(obj, j11, Integer.valueOf(c3438d.f19173a));
                unsafe.putInt(obj, j12, i14);
                return iM10553i;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(C3453g2.m10548c(i11, bArr)));
                int i23 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i23;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(C3453g2.m10547b(i11, bArr)));
                int i24 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i24;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM10555k2 = C3453g2.m10555k(bArr, i11, c3438d);
                unsafe.putObject(obj, j11, Boolean.valueOf(c3438d.f19174b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM10555k2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM10553i2 = C3453g2.m10553i(bArr, i11, c3438d);
                int i25 = c3438d.f19173a;
                if (i25 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 && !AbstractC3465j2.m10624b(iM10553i2, iM10553i2 + i25, bArr)) {
                        throw C3499s0.m10732b();
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM10553i2, i25, StandardCharsets.UTF_8));
                    iM10553i2 += i25;
                }
                unsafe.putInt(obj, j12, i14);
                return iM10553i2;
            case 60:
                i19 = i11;
                if (i15 == 2) {
                    Object objM10514z = m10514z(i14, i18, obj);
                    int iM10561s = C3453g2.m10561s(objM10514z, m10506q(i18), bArr, i19, i12, c3438d);
                    m10490R(obj, i14, objM10514z, i18);
                    return iM10561s;
                }
                return i19;
            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                i19 = i11;
                if (i15 == 2) {
                    int iM10546a = C3453g2.m10546a(bArr, i19, c3438d);
                    unsafe.putObject(obj, j11, c3438d.f19175c);
                    unsafe.putInt(obj, j12, i14);
                    return iM10546a;
                }
                return i19;
            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                i19 = i11;
                if (i15 == 0) {
                    int iM10553i3 = C3453g2.m10553i(bArr, i19, c3438d);
                    int i26 = c3438d.f19173a;
                    m10504o(i18);
                    unsafe.putObject(obj, j11, Integer.valueOf(i26));
                    unsafe.putInt(obj, j12, i14);
                    return iM10553i3;
                }
                return i19;
            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                i19 = i11;
                if (i15 == 0) {
                    int iM10553i4 = C3453g2.m10553i(bArr, i19, c3438d);
                    unsafe.putObject(obj, j11, Integer.valueOf(AbstractC3474m.m10640b(c3438d.f19173a)));
                    unsafe.putInt(obj, j12, i14);
                    return iM10553i4;
                }
                return i19;
            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                i19 = i11;
                if (i15 == 0) {
                    int iM10555k3 = C3453g2.m10555k(bArr, i19, c3438d);
                    unsafe.putObject(obj, j11, Long.valueOf(AbstractC3474m.m10641c(c3438d.f19174b)));
                    unsafe.putInt(obj, j12, i14);
                    return iM10555k3;
                }
                return i19;
            case 68:
                if (i15 == 3) {
                    Object objM10514z2 = m10514z(i14, i18, obj);
                    int iM10560r = C3453g2.m10560r(objM10514z2, m10506q(i18), bArr, i11, i12, (i13 & (-8)) | 4, c3438d);
                    m10490R(obj, i14, objM10514z2, i18);
                    return iM10560r;
                }
            default:
                return i11;
        }
    }

    /* JADX INFO: renamed from: H */
    public final int m10481H(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, long j11, int i16, long j12, C3438d c3438d) throws C3499s0 {
        int i17;
        int iM10554j;
        Unsafe unsafe = f19183l;
        InterfaceC3483o0 interfaceC3483o0Mo10585c = (InterfaceC3483o0) unsafe.getObject(obj, j12);
        if (!((AbstractC3430b) interfaceC3483o0Mo10585c).f19164a) {
            interfaceC3483o0Mo10585c = interfaceC3483o0Mo10585c.mo10585c(interfaceC3483o0Mo10585c.size() * 2);
            unsafe.putObject(obj, j12, interfaceC3483o0Mo10585c);
        }
        InterfaceC3483o0 interfaceC3483o0 = interfaceC3483o0Mo10585c;
        switch (i16) {
            case 18:
            case 35:
                if (i14 != 2) {
                    if (i14 != 1) {
                        return i11;
                    }
                    AbstractC3494r abstractC3494r = (AbstractC3494r) interfaceC3483o0;
                    abstractC3494r.m10724f(Double.longBitsToDouble(C3453g2.m10548c(i11, bArr)));
                    int i18 = i11 + 8;
                    while (i18 < i12) {
                        int iM10553i = C3453g2.m10553i(bArr, i18, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return i18;
                        }
                        abstractC3494r.m10724f(Double.longBitsToDouble(C3453g2.m10548c(iM10553i, bArr)));
                        i18 = iM10553i + 8;
                    }
                    return i18;
                }
                AbstractC3494r abstractC3494r2 = (AbstractC3494r) interfaceC3483o0;
                int iM10553i2 = C3453g2.m10553i(bArr, i11, c3438d);
                int i19 = c3438d.f19173a;
                if (i19 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i19 > bArr.length - iM10553i2) {
                    throw C3499s0.m10737g();
                }
                int i21 = iM10553i2 + i19;
                abstractC3494r2.getClass();
                int i22 = (i19 / 8) + 0;
                double[] dArr = abstractC3494r2.f19267b;
                if (i22 > dArr.length) {
                    if (dArr.length == 0) {
                        abstractC3494r2.f19267b = new double[Math.max(i22, 10)];
                    } else {
                        int length = dArr.length;
                        while (length < i22) {
                            length = AbstractC2834b.m8486c(length, 3, 2, 1, 10);
                        }
                        abstractC3494r2.f19267b = Arrays.copyOf(abstractC3494r2.f19267b, length);
                    }
                }
                while (iM10553i2 < i21) {
                    abstractC3494r2.m10724f(Double.longBitsToDouble(C3453g2.m10548c(iM10553i2, bArr)));
                    iM10553i2 += 8;
                }
                if (iM10553i2 == i21) {
                    return iM10553i2;
                }
                throw C3499s0.m10737g();
            case 19:
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                if (i14 != 2) {
                    if (i14 != 5) {
                        return i11;
                    }
                    AbstractC3435c0 abstractC3435c0 = (AbstractC3435c0) interfaceC3483o0;
                    abstractC3435c0.m10447f(Float.intBitsToFloat(C3453g2.m10547b(i11, bArr)));
                    int i23 = i11 + 4;
                    while (i23 < i12) {
                        int iM10553i3 = C3453g2.m10553i(bArr, i23, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return i23;
                        }
                        abstractC3435c0.m10447f(Float.intBitsToFloat(C3453g2.m10547b(iM10553i3, bArr)));
                        i23 = iM10553i3 + 4;
                    }
                    return i23;
                }
                AbstractC3435c0 abstractC3435c1 = (AbstractC3435c0) interfaceC3483o0;
                int iM10553i4 = C3453g2.m10553i(bArr, i11, c3438d);
                int i24 = c3438d.f19173a;
                if (i24 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i24 > bArr.length - iM10553i4) {
                    throw C3499s0.m10737g();
                }
                int i25 = iM10553i4 + i24;
                abstractC3435c1.getClass();
                int i26 = (i24 / 4) + 0;
                float[] fArr = abstractC3435c1.f19170b;
                if (i26 > fArr.length) {
                    if (fArr.length == 0) {
                        abstractC3435c1.f19170b = new float[Math.max(i26, 10)];
                    } else {
                        int length2 = fArr.length;
                        while (length2 < i26) {
                            length2 = AbstractC2834b.m8486c(length2, 3, 2, 1, 10);
                        }
                        abstractC3435c1.f19170b = Arrays.copyOf(abstractC3435c1.f19170b, length2);
                    }
                }
                while (iM10553i4 < i25) {
                    abstractC3435c1.m10447f(Float.intBitsToFloat(C3453g2.m10547b(iM10553i4, bArr)));
                    iM10553i4 += 4;
                }
                if (iM10553i4 == i25) {
                    return iM10553i4;
                }
                throw C3499s0.m10737g();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 != 2) {
                    if (i14 != 0) {
                        return i11;
                    }
                    AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) interfaceC3483o0;
                    int iM10555k = C3453g2.m10555k(bArr, i11, c3438d);
                    abstractC3519y0.m10756f(c3438d.f19174b);
                    while (iM10555k < i12) {
                        int iM10553i5 = C3453g2.m10553i(bArr, iM10555k, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10555k;
                        }
                        iM10555k = C3453g2.m10555k(bArr, iM10553i5, c3438d);
                        abstractC3519y0.m10756f(c3438d.f19174b);
                    }
                    return iM10555k;
                }
                AbstractC3519y0 abstractC3519y1 = (AbstractC3519y0) interfaceC3483o0;
                int iM10553i6 = C3453g2.m10553i(bArr, i11, c3438d);
                int i27 = c3438d.f19173a;
                if (i27 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i27 > bArr.length - iM10553i6) {
                    throw C3499s0.m10737g();
                }
                int i28 = i27 + iM10553i6;
                while (iM10553i6 < i28) {
                    iM10553i6 = C3453g2.m10555k(bArr, iM10553i6, c3438d);
                    abstractC3519y1.m10756f(c3438d.f19174b);
                }
                if (iM10553i6 == i28) {
                    return iM10553i6;
                }
                throw C3499s0.m10737g();
            case 22:
            case 29:
            case 39:
            case 43:
                i17 = i11;
                if (i14 == 2) {
                    return C3453g2.m10550e(bArr, i17, interfaceC3483o0, c3438d);
                }
                if (i14 == 0) {
                    return C3453g2.m10554j(i13, bArr, i17, i12, interfaceC3483o0, c3438d);
                }
                break;
            case 23:
            case 32:
            case MOCRLang.KOREAN /* 40 */:
            case 46:
                i17 = i11;
                if (i14 == 2) {
                    AbstractC3519y0 abstractC3519y2 = (AbstractC3519y0) interfaceC3483o0;
                    int iM10553i7 = C3453g2.m10553i(bArr, i17, c3438d);
                    int i29 = c3438d.f19173a;
                    if (i29 < 0) {
                        throw C3499s0.m10735e();
                    }
                    if (i29 > bArr.length - iM10553i7) {
                        throw C3499s0.m10737g();
                    }
                    int i31 = iM10553i7 + i29;
                    abstractC3519y2.getClass();
                    int i32 = (i29 / 8) + 0;
                    long[] jArr = abstractC3519y2.f19288b;
                    if (i32 > jArr.length) {
                        if (jArr.length == 0) {
                            abstractC3519y2.f19288b = new long[Math.max(i32, 10)];
                        } else {
                            int length3 = jArr.length;
                            while (length3 < i32) {
                                length3 = AbstractC2834b.m8486c(length3, 3, 2, 1, 10);
                            }
                            abstractC3519y2.f19288b = Arrays.copyOf(abstractC3519y2.f19288b, length3);
                        }
                    }
                    while (iM10553i7 < i31) {
                        abstractC3519y2.m10756f(C3453g2.m10548c(iM10553i7, bArr));
                        iM10553i7 += 8;
                    }
                    if (iM10553i7 == i31) {
                        return iM10553i7;
                    }
                    throw C3499s0.m10737g();
                }
                if (i14 == 1) {
                    AbstractC3519y0 abstractC3519y3 = (AbstractC3519y0) interfaceC3483o0;
                    abstractC3519y3.m10756f(C3453g2.m10548c(i17, bArr));
                    int i33 = i17 + 8;
                    while (i33 < i12) {
                        int iM10553i8 = C3453g2.m10553i(bArr, i33, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return i33;
                        }
                        abstractC3519y3.m10756f(C3453g2.m10548c(iM10553i8, bArr));
                        i33 = iM10553i8 + 8;
                    }
                    return i33;
                }
                break;
            case 24:
            case 31:
            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
            case 45:
                i17 = i11;
                if (i14 == 2) {
                    C3459i0 c3459i0 = (C3459i0) interfaceC3483o0;
                    int iM10553i9 = C3453g2.m10553i(bArr, i17, c3438d);
                    int i34 = c3438d.f19173a;
                    if (i34 < 0) {
                        throw C3499s0.m10735e();
                    }
                    if (i34 > bArr.length - iM10553i9) {
                        throw C3499s0.m10737g();
                    }
                    int i35 = iM10553i9 + i34;
                    int i36 = (i34 / 4) + c3459i0.f19216c;
                    int[] iArr = c3459i0.f19215b;
                    if (i36 > iArr.length) {
                        if (iArr.length == 0) {
                            c3459i0.f19215b = new int[Math.max(i36, 10)];
                        } else {
                            int length4 = iArr.length;
                            while (length4 < i36) {
                                length4 = AbstractC2834b.m8486c(length4, 3, 2, 1, 10);
                            }
                            c3459i0.f19215b = Arrays.copyOf(c3459i0.f19215b, length4);
                        }
                    }
                    while (iM10553i9 < i35) {
                        c3459i0.m10586f(C3453g2.m10547b(iM10553i9, bArr));
                        iM10553i9 += 4;
                    }
                    if (iM10553i9 == i35) {
                        return iM10553i9;
                    }
                    throw C3499s0.m10737g();
                }
                if (i14 == 5) {
                    C3459i0 c3459i1 = (C3459i0) interfaceC3483o0;
                    c3459i1.m10586f(C3453g2.m10547b(i17, bArr));
                    int i37 = i17 + 4;
                    while (i37 < i12) {
                        int iM10553i10 = C3453g2.m10553i(bArr, i37, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return i37;
                        }
                        c3459i1.m10586f(C3453g2.m10547b(iM10553i10, bArr));
                        i37 = iM10553i10 + 4;
                    }
                    return i37;
                }
                break;
            case 25:
            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                i17 = i11;
                if (i14 == 2) {
                    AbstractC3442e abstractC3442e = (AbstractC3442e) interfaceC3483o0;
                    int iM10553i11 = C3453g2.m10553i(bArr, i17, c3438d);
                    int i38 = c3438d.f19173a;
                    if (i38 < 0) {
                        throw C3499s0.m10735e();
                    }
                    if (i38 > bArr.length - iM10553i11) {
                        throw C3499s0.m10737g();
                    }
                    int i39 = i38 + iM10553i11;
                    while (iM10553i11 < i39) {
                        iM10553i11 = C3453g2.m10555k(bArr, iM10553i11, c3438d);
                        abstractC3442e.m10462f(c3438d.f19174b != 0);
                    }
                    if (iM10553i11 == i39) {
                        return iM10553i11;
                    }
                    throw C3499s0.m10737g();
                }
                if (i14 == 0) {
                    AbstractC3442e abstractC3442e2 = (AbstractC3442e) interfaceC3483o0;
                    int iM10555k2 = C3453g2.m10555k(bArr, i17, c3438d);
                    abstractC3442e2.m10462f(c3438d.f19174b != 0);
                    while (iM10555k2 < i12) {
                        int iM10553i12 = C3453g2.m10553i(bArr, iM10555k2, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10555k2;
                        }
                        iM10555k2 = C3453g2.m10555k(bArr, iM10553i12, c3438d);
                        abstractC3442e2.m10462f(c3438d.f19174b != 0);
                    }
                    return iM10555k2;
                }
                break;
            case 26:
                i17 = i11;
                if (i14 == 2) {
                    if ((j11 & 536870912) == 0) {
                        int iM10553i13 = C3453g2.m10553i(bArr, i17, c3438d);
                        int i41 = c3438d.f19173a;
                        if (i41 < 0) {
                            throw C3499s0.m10735e();
                        }
                        if (i41 == 0) {
                            interfaceC3483o0.add("");
                        } else {
                            interfaceC3483o0.add(new String(bArr, iM10553i13, i41, StandardCharsets.UTF_8));
                            iM10553i13 += i41;
                        }
                        while (iM10553i13 < i12) {
                            int iM10553i14 = C3453g2.m10553i(bArr, iM10553i13, c3438d);
                            if (i13 != c3438d.f19173a) {
                                return iM10553i13;
                            }
                            iM10553i13 = C3453g2.m10553i(bArr, iM10553i14, c3438d);
                            int i42 = c3438d.f19173a;
                            if (i42 < 0) {
                                throw C3499s0.m10735e();
                            }
                            if (i42 == 0) {
                                interfaceC3483o0.add("");
                            } else {
                                interfaceC3483o0.add(new String(bArr, iM10553i13, i42, StandardCharsets.UTF_8));
                                iM10553i13 += i42;
                            }
                        }
                        return iM10553i13;
                    }
                    int iM10553i15 = C3453g2.m10553i(bArr, i17, c3438d);
                    int i43 = c3438d.f19173a;
                    if (i43 < 0) {
                        throw C3499s0.m10735e();
                    }
                    if (i43 == 0) {
                        interfaceC3483o0.add("");
                    } else {
                        int i44 = iM10553i15 + i43;
                        if (!AbstractC3465j2.m10624b(iM10553i15, i44, bArr)) {
                            throw C3499s0.m10732b();
                        }
                        interfaceC3483o0.add(new String(bArr, iM10553i15, i43, StandardCharsets.UTF_8));
                        iM10553i15 = i44;
                    }
                    while (iM10553i15 < i12) {
                        int iM10553i16 = C3453g2.m10553i(bArr, iM10553i15, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10553i15;
                        }
                        iM10553i15 = C3453g2.m10553i(bArr, iM10553i16, c3438d);
                        int i45 = c3438d.f19173a;
                        if (i45 < 0) {
                            throw C3499s0.m10735e();
                        }
                        if (i45 == 0) {
                            interfaceC3483o0.add("");
                        } else {
                            int i46 = iM10553i15 + i45;
                            if (!AbstractC3465j2.m10624b(iM10553i15, i46, bArr)) {
                                throw C3499s0.m10732b();
                            }
                            interfaceC3483o0.add(new String(bArr, iM10553i15, i45, StandardCharsets.UTF_8));
                            iM10553i15 = i46;
                        }
                    }
                    return iM10553i15;
                }
                break;
            case 27:
                return i14 == 2 ? C3453g2.m10549d(m10506q(i15), i13, bArr, i11, i12, interfaceC3483o0, c3438d) : i11;
            case 28:
                if (i14 != 2) {
                    return i11;
                }
                int iM10553i17 = C3453g2.m10553i(bArr, i11, c3438d);
                int i47 = c3438d.f19173a;
                if (i47 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i47 > bArr.length - iM10553i17) {
                    throw C3499s0.m10737g();
                }
                if (i47 == 0) {
                    interfaceC3483o0.add(AbstractC3458i.f19210b);
                } else {
                    interfaceC3483o0.add(AbstractC3458i.m10582h(iM10553i17, i47, bArr));
                    iM10553i17 += i47;
                }
                while (iM10553i17 < i12) {
                    int iM10553i18 = C3453g2.m10553i(bArr, iM10553i17, c3438d);
                    if (i13 != c3438d.f19173a) {
                        return iM10553i17;
                    }
                    iM10553i17 = C3453g2.m10553i(bArr, iM10553i18, c3438d);
                    int i48 = c3438d.f19173a;
                    if (i48 < 0) {
                        throw C3499s0.m10735e();
                    }
                    if (i48 > bArr.length - iM10553i17) {
                        throw C3499s0.m10737g();
                    }
                    if (i48 == 0) {
                        interfaceC3483o0.add(AbstractC3458i.f19210b);
                    } else {
                        interfaceC3483o0.add(AbstractC3458i.m10582h(iM10553i17, i48, bArr));
                        iM10553i17 += i48;
                    }
                }
                return iM10553i17;
            case 30:
            case 44:
                if (i14 == 2) {
                    iM10554j = C3453g2.m10550e(bArr, i11, interfaceC3483o0, c3438d);
                } else {
                    if (i14 != 0) {
                        return i11;
                    }
                    iM10554j = C3453g2.m10554j(i13, bArr, i11, i12, interfaceC3483o0, c3438d);
                }
                m10504o(i15);
                Class cls = AbstractC3484o1.f19257a;
                return iM10554j;
            case 33:
            case 47:
                if (i14 != 2) {
                    if (i14 != 0) {
                        return i11;
                    }
                    C3459i0 c3459i2 = (C3459i0) interfaceC3483o0;
                    int iM10553i19 = C3453g2.m10553i(bArr, i11, c3438d);
                    c3459i2.m10586f(AbstractC3474m.m10640b(c3438d.f19173a));
                    while (iM10553i19 < i12) {
                        int iM10553i20 = C3453g2.m10553i(bArr, iM10553i19, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10553i19;
                        }
                        iM10553i19 = C3453g2.m10553i(bArr, iM10553i20, c3438d);
                        c3459i2.m10586f(AbstractC3474m.m10640b(c3438d.f19173a));
                    }
                    return iM10553i19;
                }
                C3459i0 c3459i3 = (C3459i0) interfaceC3483o0;
                int iM10553i21 = C3453g2.m10553i(bArr, i11, c3438d);
                int i49 = c3438d.f19173a;
                if (i49 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i49 > bArr.length - iM10553i21) {
                    throw C3499s0.m10737g();
                }
                int i51 = i49 + iM10553i21;
                while (iM10553i21 < i51) {
                    iM10553i21 = C3453g2.m10553i(bArr, iM10553i21, c3438d);
                    c3459i3.m10586f(AbstractC3474m.m10640b(c3438d.f19173a));
                }
                if (iM10553i21 == i51) {
                    return iM10553i21;
                }
                throw C3499s0.m10737g();
            case 34:
            case 48:
                if (i14 != 2) {
                    if (i14 != 0) {
                        return i11;
                    }
                    AbstractC3519y0 abstractC3519y4 = (AbstractC3519y0) interfaceC3483o0;
                    int iM10555k3 = C3453g2.m10555k(bArr, i11, c3438d);
                    abstractC3519y4.m10756f(AbstractC3474m.m10641c(c3438d.f19174b));
                    while (iM10555k3 < i12) {
                        int iM10553i22 = C3453g2.m10553i(bArr, iM10555k3, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10555k3;
                        }
                        iM10555k3 = C3453g2.m10555k(bArr, iM10553i22, c3438d);
                        abstractC3519y4.m10756f(AbstractC3474m.m10641c(c3438d.f19174b));
                    }
                    return iM10555k3;
                }
                AbstractC3519y0 abstractC3519y5 = (AbstractC3519y0) interfaceC3483o0;
                int iM10553i23 = C3453g2.m10553i(bArr, i11, c3438d);
                int i52 = c3438d.f19173a;
                if (i52 < 0) {
                    throw C3499s0.m10735e();
                }
                if (i52 > bArr.length - iM10553i23) {
                    throw C3499s0.m10737g();
                }
                int i53 = i52 + iM10553i23;
                while (iM10553i23 < i53) {
                    iM10553i23 = C3453g2.m10555k(bArr, iM10553i23, c3438d);
                    abstractC3519y5.m10756f(AbstractC3474m.m10641c(c3438d.f19174b));
                }
                if (iM10553i23 == i53) {
                    return iM10553i23;
                }
                throw C3499s0.m10737g();
            case 49:
                if (i14 == 3) {
                    InterfaceC3480n1 interfaceC3480n1M10506q = m10506q(i15);
                    int i54 = (i13 & (-8)) | 4;
                    AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10506q.mo10495d();
                    int iM10560r = C3453g2.m10560r(abstractC3455h0Mo10495d, interfaceC3480n1M10506q, bArr, i11, i12, i54, c3438d);
                    interfaceC3480n1M10506q.mo10493b(abstractC3455h0Mo10495d);
                    c3438d.f19175c = abstractC3455h0Mo10495d;
                    interfaceC3483o0.add(abstractC3455h0Mo10495d);
                    while (iM10560r < i12) {
                        int iM10553i24 = C3453g2.m10553i(bArr, iM10560r, c3438d);
                        if (i13 != c3438d.f19173a) {
                            return iM10560r;
                        }
                        AbstractC3455h0 abstractC3455h0Mo10495d2 = interfaceC3480n1M10506q.mo10495d();
                        iM10560r = C3453g2.m10560r(abstractC3455h0Mo10495d2, interfaceC3480n1M10506q, bArr, iM10553i24, i12, i54, c3438d);
                        interfaceC3480n1M10506q.mo10493b(abstractC3455h0Mo10495d2);
                        c3438d.f19175c = abstractC3455h0Mo10495d2;
                        interfaceC3483o0.add(abstractC3455h0Mo10495d2);
                    }
                    return iM10560r;
                }
            default:
                return i11;
        }
        return i17;
    }

    /* JADX INFO: renamed from: I */
    public final void m10482I(Object obj, long j11, C0371k c0371k, InterfaceC3480n1 interfaceC3480n1, C3512w c3512w) throws C3499s0 {
        int iMo10620x;
        InterfaceC3483o0 interfaceC3483o0M10562t = C3453g2.m10562t(j11, obj);
        AbstractC3474m abstractC3474m = (AbstractC3474m) c0371k.f1678e;
        int i11 = c0371k.f1675b;
        if ((i11 & 7) != 3) {
            throw C3499s0.m10733c();
        }
        do {
            AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1.mo10495d();
            c0371k.m1072j(abstractC3455h0Mo10495d, interfaceC3480n1, c3512w);
            interfaceC3480n1.mo10493b(abstractC3455h0Mo10495d);
            interfaceC3483o0M10562t.add(abstractC3455h0Mo10495d);
            if (abstractC3474m.mo10602e() || c0371k.f1677d != 0) {
                return;
            } else {
                iMo10620x = abstractC3474m.mo10620x();
            }
        } while (iMo10620x == i11);
        c0371k.f1677d = iMo10620x;
    }

    /* JADX INFO: renamed from: J */
    public final void m10483J(Object obj, int i11, C0371k c0371k, InterfaceC3480n1 interfaceC3480n1, C3512w c3512w) throws C3499s0 {
        int iMo10620x;
        InterfaceC3483o0 interfaceC3483o0M10562t = C3453g2.m10562t(1048575 & i11, obj);
        AbstractC3474m abstractC3474m = (AbstractC3474m) c0371k.f1678e;
        int i12 = c0371k.f1675b;
        if ((i12 & 7) != 2) {
            throw C3499s0.m10733c();
        }
        do {
            AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1.mo10495d();
            c0371k.m1080n(abstractC3455h0Mo10495d, interfaceC3480n1, c3512w);
            interfaceC3480n1.mo10493b(abstractC3455h0Mo10495d);
            interfaceC3483o0M10562t.add(abstractC3455h0Mo10495d);
            if (abstractC3474m.mo10602e() || c0371k.f1677d != 0) {
                return;
            } else {
                iMo10620x = abstractC3474m.mo10620x();
            }
        } while (iMo10620x == i12);
        c0371k.f1677d = iMo10620x;
    }

    /* JADX INFO: renamed from: K */
    public final void m10484K(int i11, C0371k c0371k, Object obj) throws C0351d0, C3495r0 {
        AbstractC3474m abstractC3474m = (AbstractC3474m) c0371k.f1678e;
        if ((536870912 & i11) != 0) {
            c0371k.m1036K0(2);
            AbstractC3449f2.m10545n(i11 & 1048575, obj, abstractC3474m.mo10619w());
        } else if (!this.f19189f) {
            AbstractC3449f2.m10545n(i11 & 1048575, obj, c0371k.m1094u());
        } else {
            c0371k.m1036K0(2);
            AbstractC3449f2.m10545n(i11 & 1048575, obj, abstractC3474m.mo10618v());
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m10485L(int i11, C0371k c0371k, Object obj) throws C0351d0, C3495r0 {
        if ((536870912 & i11) != 0) {
            c0371k.m1099w0(C3453g2.m10562t(i11 & 1048575, obj), true);
        } else {
            c0371k.m1099w0(C3453g2.m10562t(i11 & 1048575, obj), false);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m10486N(int i11, Object obj) {
        int i12 = this.f19184a[i11 + 2];
        long j11 = 1048575 & i12;
        if (j11 == 1048575) {
            return;
        }
        AbstractC3449f2.m10543l(obj, j11, (1 << (i12 >>> 20)) | AbstractC3449f2.f19203c.m10517f(j11, obj));
    }

    /* JADX INFO: renamed from: O */
    public final void m10487O(int i11, int i12, Object obj) {
        AbstractC3449f2.m10543l(obj, this.f19184a[i12 + 2] & 1048575, i11);
    }

    /* JADX INFO: renamed from: P */
    public final int m10488P(int i11, int i12) {
        int[] iArr = this.f19184a;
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

    /* JADX INFO: renamed from: Q */
    public final void m10489Q(int i11, Object obj, Object obj2) {
        f19183l.putObject(obj, m10491T(i11) & 1048575, obj2);
        m10486N(i11, obj);
    }

    /* JADX INFO: renamed from: R */
    public final void m10490R(Object obj, int i11, Object obj2, int i12) {
        f19183l.putObject(obj, m10491T(i12) & 1048575, obj2);
        m10487O(i11, i12, obj);
    }

    /* JADX INFO: renamed from: T */
    public final int m10491T(int i11) {
        return this.f19184a[i11 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: a */
    public final void mo10492a(Object obj, Object obj2) {
        Object obj3;
        m10475l(obj);
        byte[] bArr = AbstractC3487p0.f19263a;
        obj2.getClass();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f19184a;
            if (i11 >= iArr.length) {
                AbstractC3484o1.m10691k(this.f19193j, obj, obj2);
                return;
            }
            int iM10491T = m10491T(i11);
            long j11 = 1048575 & iM10491T;
            int i12 = iArr[i11];
            switch (m10474S(iM10491T)) {
                case 0:
                    if (!m10507r(i11, obj2)) {
                        obj3 = obj;
                    } else {
                        AbstractC3445e2 abstractC3445e2 = AbstractC3449f2.f19203c;
                        obj3 = obj;
                        abstractC3445e2.mo10456k(obj3, j11, abstractC3445e2.mo10453d(j11, obj2));
                        m10486N(i11, obj3);
                    }
                    break;
                case 1:
                    if (m10507r(i11, obj2)) {
                        AbstractC3445e2 abstractC3445e3 = AbstractC3449f2.f19203c;
                        abstractC3445e3.mo10457l(obj, j11, abstractC3445e3.mo10454e(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10544m(obj, j11, AbstractC3449f2.f19203c.m10518g(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10544m(obj, j11, AbstractC3449f2.f19203c.m10518g(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10544m(obj, j11, AbstractC3449f2.f19203c.m10518g(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m10507r(i11, obj2)) {
                        AbstractC3445e2 abstractC3445e4 = AbstractC3449f2.f19203c;
                        abstractC3445e4.mo10455j(obj, j11, abstractC3445e4.mo10452c(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10545n(j11, obj, AbstractC3449f2.f19203c.m10519h(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m10511w(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10545n(j11, obj, AbstractC3449f2.f19203c.m10519h(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10544m(obj, j11, AbstractC3449f2.f19203c.m10518g(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10543l(obj, j11, AbstractC3449f2.f19203c.m10517f(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m10507r(i11, obj2)) {
                        AbstractC3449f2.m10544m(obj, j11, AbstractC3449f2.f19203c.m10518g(j11, obj2));
                        m10486N(i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m10511w(i11, obj, obj2);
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
                    AbstractC3445e2 abstractC3445e5 = AbstractC3449f2.f19203c;
                    InterfaceC3483o0 interfaceC3483o0Mo10585c = (InterfaceC3483o0) abstractC3445e5.m10519h(j11, obj);
                    InterfaceC3483o0 interfaceC3483o0 = (InterfaceC3483o0) abstractC3445e5.m10519h(j11, obj2);
                    int size = interfaceC3483o0Mo10585c.size();
                    int size2 = interfaceC3483o0.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC3430b) interfaceC3483o0Mo10585c).f19164a) {
                            interfaceC3483o0Mo10585c = interfaceC3483o0Mo10585c.mo10585c(size2 + size);
                        }
                        interfaceC3483o0Mo10585c.addAll(interfaceC3483o0);
                    }
                    if (size > 0) {
                        interfaceC3483o0 = interfaceC3483o0Mo10585c;
                    }
                    AbstractC3449f2.m10545n(j11, obj, interfaceC3483o0);
                    obj3 = obj;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    Class cls = AbstractC3484o1.f19257a;
                    AbstractC3445e2 abstractC3445e6 = AbstractC3449f2.f19203c;
                    AbstractC3449f2.m10545n(j11, obj, C3453g2.m10559q(abstractC3445e6.m10519h(j11, obj), abstractC3445e6.m10519h(j11, obj2)));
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
                    if (m10509u(i12, i11, obj2)) {
                        AbstractC3449f2.m10545n(j11, obj, AbstractC3449f2.f19203c.m10519h(j11, obj2));
                        m10487O(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    m10512x(i11, obj, obj2);
                    obj3 = obj;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                case 64:
                case 65:
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (m10509u(i12, i11, obj2)) {
                        AbstractC3449f2.m10545n(j11, obj, AbstractC3449f2.f19203c.m10519h(j11, obj2));
                        m10487O(i12, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    m10512x(i11, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[SYNTHETIC] */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: b */
    public final void mo10493b(Object obj) {
        if (m10477t(obj)) {
            if (obj instanceof AbstractC3455h0) {
                AbstractC3455h0 abstractC3455h0 = (AbstractC3455h0) obj;
                abstractC3455h0.m10579r(EnumC1814f0.EDITION_MAX_VALUE);
                abstractC3455h0.memoizedHashCode = 0;
                abstractC3455h0.m10577l();
            }
            int[] iArr = this.f19184a;
            int length = iArr.length;
            for (int i11 = 0; i11 < length; i11 += 3) {
                int iM10491T = m10491T(i11);
                long j11 = 1048575 & iM10491T;
                int iM10474S = m10474S(iM10491T);
                if (iM10474S != 9) {
                    if (iM10474S != 60 && iM10474S != 68) {
                        switch (iM10474S) {
                            case 17:
                                if (m10507r(i11, obj)) {
                                    m10506q(i11).mo10493b(f19183l.getObject(obj, j11));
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
                                AbstractC3430b abstractC3430b = (AbstractC3430b) ((InterfaceC3483o0) AbstractC3449f2.f19203c.m10519h(j11, obj));
                                if (abstractC3430b.f19164a) {
                                    abstractC3430b.f19164a = false;
                                }
                                break;
                            case MOCRLang.CYRILLIC /* 50 */:
                                Unsafe unsafe = f19183l;
                                Object object = unsafe.getObject(obj, j11);
                                if (object != null) {
                                    ((C3432b1) object).f19167a = false;
                                    unsafe.putObject(obj, j11, object);
                                }
                                break;
                        }
                    } else if (m10509u(iArr[i11], i11, obj)) {
                        m10506q(i11).mo10493b(f19183l.getObject(obj, j11));
                    }
                } else if (m10507r(i11, obj)) {
                    m10506q(i11).mo10493b(f19183l.getObject(obj, j11));
                }
            }
            this.f19193j.getClass();
            C3429a2 c3429a2 = ((AbstractC3455h0) obj).unknownFields;
            if (c3429a2.f19163e) {
                c3429a2.f19163e = false;
            }
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: c */
    public final boolean mo10494c(Object obj) {
        int i11;
        int i12;
        C3444e1 c3444e1;
        Object obj2;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.f19191h) {
            int i16 = this.f19190g[i14];
            int iM10491T = this.m10491T(i16);
            int[] iArr = this.f19184a;
            int i17 = iArr[i16 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i13) {
                if (i18 != 1048575) {
                    i15 = f19183l.getInt(obj, i18);
                }
                i12 = i15;
                i11 = i18;
            } else {
                i11 = i13;
                i12 = i15;
            }
            if ((268435456 & iM10491T) != 0) {
                c3444e1 = this;
                obj2 = obj;
                if (!c3444e1.m10508s(obj2, i16, i11, i12, i19)) {
                }
                return false;
            }
            c3444e1 = this;
            obj2 = obj;
            int iM10474S = m10474S(iM10491T);
            if (iM10474S == 9 || iM10474S == 17) {
                if (c3444e1.m10508s(obj2, i16, i11, i12, i19)) {
                    if (!c3444e1.m10506q(i16).mo10494c(AbstractC3449f2.f19203c.m10519h(iM10491T & 1048575, obj2))) {
                        return false;
                    }
                } else {
                    continue;
                }
                i14++;
                this = c3444e1;
                obj = obj2;
                i13 = i11;
                i15 = i12;
            } else {
                if (iM10474S != 27) {
                    if (iM10474S == 60 || iM10474S == 68) {
                        if (c3444e1.m10509u(iArr[i16], i16, obj2)) {
                            if (!c3444e1.m10506q(i16).mo10494c(AbstractC3449f2.f19203c.m10519h(iM10491T & 1048575, obj2))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                        i14++;
                        this = c3444e1;
                        obj = obj2;
                        i13 = i11;
                        i15 = i12;
                    } else if (iM10474S != 49) {
                        if (iM10474S != 50) {
                            continue;
                        } else {
                            C3432b1 c3432b1 = (C3432b1) AbstractC3449f2.f19203c.m10519h(iM10491T & 1048575, obj2);
                            if (!c3432b1.isEmpty() && ((EnumC3501s2) ((C3428a1) c3444e1.m10505p(i16)).f19156a.f179c).m10738a() == EnumC3505t2.MESSAGE) {
                                InterfaceC3480n1 interfaceC3480n1M10638a = null;
                                for (Object obj3 : c3432b1.values()) {
                                    if (interfaceC3480n1M10638a == null) {
                                        interfaceC3480n1M10638a = C3468k1.f19234c.m10638a(((AbstractC3455h0) obj3).getClass());
                                    }
                                    if (!interfaceC3480n1M10638a.mo10494c(obj3)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        i14++;
                        this = c3444e1;
                        obj = obj2;
                        i13 = i11;
                        i15 = i12;
                    }
                }
                List list = (List) AbstractC3449f2.f19203c.m10519h(iM10491T & 1048575, obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    InterfaceC3480n1 interfaceC3480n1M10506q = c3444e1.m10506q(i16);
                    for (int i21 = 0; i21 < list.size(); i21++) {
                        if (!interfaceC3480n1M10506q.mo10494c(list.get(i21))) {
                            return false;
                        }
                    }
                }
                i14++;
                this = c3444e1;
                obj = obj2;
                i13 = i11;
                i15 = i12;
            }
        }
        return true;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: d */
    public final AbstractC3455h0 mo10495d() {
        return ((AbstractC3455h0) this.f19188e).m10578m();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: e */
    public final boolean mo10496e(AbstractC3455h0 abstractC3455h0, AbstractC3455h0 abstractC3455h1) {
        int[] iArr = this.f19184a;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            boolean zM10692l = true;
            if (i11 < length) {
                int iM10491T = m10491T(i11);
                int iM10474S = m10474S(iM10491T);
                if (iM10474S <= 50 || iM10474S >= 69) {
                    long j11 = iM10491T & 1048575;
                    switch (iM10474S) {
                        case 0:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e2 = AbstractC3449f2.f19203c;
                                if (Double.doubleToLongBits(abstractC3445e2.mo10453d(j11, abstractC3455h0)) != Double.doubleToLongBits(abstractC3445e2.mo10453d(j11, abstractC3455h1))) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 1:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e3 = AbstractC3449f2.f19203c;
                                if (Float.floatToIntBits(abstractC3445e3.mo10454e(j11, abstractC3455h0)) != Float.floatToIntBits(abstractC3445e3.mo10454e(j11, abstractC3455h1))) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 2:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e4 = AbstractC3449f2.f19203c;
                                if (abstractC3445e4.m10518g(j11, abstractC3455h0) != abstractC3445e4.m10518g(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 3:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e5 = AbstractC3449f2.f19203c;
                                if (abstractC3445e5.m10518g(j11, abstractC3455h0) != abstractC3445e5.m10518g(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 4:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e6 = AbstractC3449f2.f19203c;
                                if (abstractC3445e6.m10517f(j11, abstractC3455h0) != abstractC3445e6.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 5:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e7 = AbstractC3449f2.f19203c;
                                if (abstractC3445e7.m10518g(j11, abstractC3455h0) != abstractC3445e7.m10518g(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 6:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e8 = AbstractC3449f2.f19203c;
                                if (abstractC3445e8.m10517f(j11, abstractC3455h0) != abstractC3445e8.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 7:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e9 = AbstractC3449f2.f19203c;
                                if (abstractC3445e9.mo10452c(j11, abstractC3455h0) != abstractC3445e9.mo10452c(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 8:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e10 = AbstractC3449f2.f19203c;
                                if (!AbstractC3484o1.m10692l(abstractC3445e10.m10519h(j11, abstractC3455h0), abstractC3445e10.m10519h(j11, abstractC3455h1))) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 9:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e11 = AbstractC3449f2.f19203c;
                                if (!AbstractC3484o1.m10692l(abstractC3445e11.m10519h(j11, abstractC3455h0), abstractC3445e11.m10519h(j11, abstractC3455h1))) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 10:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e12 = AbstractC3449f2.f19203c;
                                if (!AbstractC3484o1.m10692l(abstractC3445e12.m10519h(j11, abstractC3455h0), abstractC3445e12.m10519h(j11, abstractC3455h1))) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 11:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e13 = AbstractC3449f2.f19203c;
                                if (abstractC3445e13.m10517f(j11, abstractC3455h0) != abstractC3445e13.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 12:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e14 = AbstractC3449f2.f19203c;
                                if (abstractC3445e14.m10517f(j11, abstractC3455h0) != abstractC3445e14.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 13:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e15 = AbstractC3449f2.f19203c;
                                if (abstractC3445e15.m10517f(j11, abstractC3455h0) != abstractC3445e15.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 14:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e16 = AbstractC3449f2.f19203c;
                                if (abstractC3445e16.m10518g(j11, abstractC3455h0) != abstractC3445e16.m10518g(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 15:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e17 = AbstractC3449f2.f19203c;
                                if (abstractC3445e17.m10517f(j11, abstractC3455h0) != abstractC3445e17.m10517f(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 16:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e18 = AbstractC3449f2.f19203c;
                                if (abstractC3445e18.m10518g(j11, abstractC3455h0) != abstractC3445e18.m10518g(j11, abstractC3455h1)) {
                                    zM10692l = false;
                                }
                            }
                            break;
                        case 17:
                            if (!m10502k(abstractC3455h0, abstractC3455h1, i11)) {
                                zM10692l = false;
                            } else {
                                AbstractC3445e2 abstractC3445e19 = AbstractC3449f2.f19203c;
                                if (!AbstractC3484o1.m10692l(abstractC3445e19.m10519h(j11, abstractC3455h0), abstractC3445e19.m10519h(j11, abstractC3455h1))) {
                                    zM10692l = false;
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
                            AbstractC3445e2 abstractC3445e20 = AbstractC3449f2.f19203c;
                            zM10692l = AbstractC3484o1.m10692l(abstractC3445e20.m10519h(j11, abstractC3455h0), abstractC3445e20.m10519h(j11, abstractC3455h1));
                            break;
                        case MOCRLang.CYRILLIC /* 50 */:
                            AbstractC3445e2 abstractC3445e21 = AbstractC3449f2.f19203c;
                            zM10692l = AbstractC3484o1.m10692l(abstractC3445e21.m10519h(j11, abstractC3455h0), abstractC3445e21.m10519h(j11, abstractC3455h1));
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
                            long j12 = 1048575 & iArr[i11 + 2];
                            AbstractC3445e2 abstractC3445e22 = AbstractC3449f2.f19203c;
                            if (abstractC3445e22.m10517f(j12, abstractC3455h0) != abstractC3445e22.m10517f(j12, abstractC3455h1) || !AbstractC3484o1.m10692l(abstractC3445e22.m10519h(j11, abstractC3455h0), abstractC3445e22.m10519h(j11, abstractC3455h1))) {
                                zM10692l = false;
                            }
                            break;
                    }
                    if (!zM10692l) {
                    }
                }
                i11 += 3;
            } else {
                int i12 = this.f19192i;
                while (true) {
                    int[] iArr2 = this.f19190g;
                    if (i12 < iArr2.length) {
                        int i13 = iArr2[i12];
                        long j13 = iArr[i13 + 2] & 1048575;
                        AbstractC3445e2 abstractC3445e23 = AbstractC3449f2.f19203c;
                        if (abstractC3445e23.m10517f(j13, abstractC3455h0) == abstractC3445e23.m10517f(j13, abstractC3455h1)) {
                            if (!m10509u(0, i13, abstractC3455h0)) {
                                long jM10491T = m10491T(i13) & 1048575;
                                if (!AbstractC3484o1.m10692l(abstractC3445e23.m10519h(jM10491T, abstractC3455h0), abstractC3445e23.m10519h(jM10491T, abstractC3455h1))) {
                                }
                            }
                            i12++;
                        }
                    } else {
                        this.f19193j.getClass();
                        if (abstractC3455h0.unknownFields.equals(abstractC3455h1.unknownFields)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: f */
    public final void mo10497f(Object obj, byte[] bArr, int i11, int i12, C3438d c3438d) throws C3499s0 {
        m10479F(obj, bArr, i11, i12, 0, c3438d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:134:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:135:0x0409  */
    /* JADX WARN: Code duplicated, block: B:137:0x0412  */
    /* JADX WARN: Code duplicated, block: B:139:0x041a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0426  */
    /* JADX WARN: Code duplicated, block: B:142:0x042a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0437  */
    /* JADX WARN: Code duplicated, block: B:145:0x043f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0443  */
    /* JADX WARN: Code duplicated, block: B:148:0x044e  */
    /* JADX WARN: Code duplicated, block: B:149:0x045b  */
    /* JADX WARN: Code duplicated, block: B:151:0x045f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0472  */
    /* JADX WARN: Code duplicated, block: B:155:0x047c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0484  */
    /* JADX WARN: Code duplicated, block: B:157:0x048a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0491  */
    /* JADX WARN: Code duplicated, block: B:159:0x049d  */
    /* JADX WARN: Code duplicated, block: B:160:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:292:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x046d A[SYNTHETIC] */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: g */
    public final void mo10498g(Object obj, C4206c c4206c) {
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z9;
        int iM10722g;
        int iMo10432b;
        int iMo10566n;
        int iM10721f;
        int i14;
        EnumC3501s2 enumC3501s2;
        int iM10720e;
        int iM10722g2;
        int iMo10432b2;
        int iM10721f2;
        C3444e1 c3444e1 = this;
        int[] iArr2 = c3444e1.f19184a;
        int length = iArr2.length;
        Unsafe unsafe = f19183l;
        int i15 = 1048575;
        int i16 = 1048575;
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            int iM10491T = c3444e1.m10491T(i17);
            int i19 = iArr2[i17];
            int iM10474S = m10474S(iM10491T);
            if (iM10474S <= 17) {
                int i21 = iArr2[i17 + 2];
                int i22 = i21 & i15;
                if (i22 != i16) {
                    i18 = i22 == i15 ? 0 : unsafe.getInt(obj, i22);
                    i16 = i22;
                }
                i11 = 1 << (i21 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM10491T & i15;
            int i23 = 1;
            switch (iM10474S) {
                case 0:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        double dMo10453d = AbstractC3449f2.f19203c.mo10453d(j11, obj);
                        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q.getClass();
                        abstractC3490q.mo10670p(i19, Double.doubleToRawLongBits(dMo10453d));
                    }
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 1:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        float fMo10454e = AbstractC3449f2.f19203c.mo10454e(j11, obj);
                        AbstractC3490q abstractC3490q2 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q2.getClass();
                        abstractC3490q2.mo10668n(i19, Float.floatToRawIntBits(fMo10454e));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 2:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, unsafe.getLong(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 3:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, unsafe.getLong(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 4:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10672r(i19, unsafe.getInt(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 5:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10670p(i19, unsafe.getLong(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 6:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10668n(i19, unsafe.getInt(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 7:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10664j(i19, AbstractC3449f2.f19203c.mo10452c(j11, obj));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 8:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        Object object = unsafe.getObject(obj, j11);
                        AbstractC3490q abstractC3490q3 = (AbstractC3490q) c4206c.f21320b;
                        if (object instanceof String) {
                            abstractC3490q3.mo10676v(i19, (String) object);
                        } else {
                            abstractC3490q3.mo10666l(i19, (AbstractC3458i) object);
                        }
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 9:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        c4206c.m11624d0(i19, unsafe.getObject(obj, j11), c3444e1.m10506q(i17));
                    }
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 10:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10666l(i19, (AbstractC3458i) unsafe.getObject(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 11:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10679y(i19, unsafe.getInt(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 12:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10672r(i19, unsafe.getInt(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 13:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10668n(i19, unsafe.getInt(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 14:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10670p(i19, unsafe.getLong(obj, j11));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 15:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        int i24 = unsafe.getInt(obj, j11);
                        ((AbstractC3490q) c4206c.f21320b).mo10679y(i19, (i24 >> 31) ^ (i24 << 1));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 16:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        long j12 = unsafe.getLong(obj, j11);
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, (j12 >> 63) ^ (j12 << 1));
                    }
                    c3444e1 = this;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 17:
                    iArr = iArr2;
                    length = length;
                    if (c3444e1.m10508s(obj, i17, i16, i18, i11)) {
                        Object object2 = unsafe.getObject(obj, j11);
                        AbstractC3490q abstractC3490q4 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q4.mo10678x(i19, 3);
                        c3444e1.m10506q(i17).mo10498g((AbstractC3426a) object2, c4206c);
                        abstractC3490q4.mo10678x(i19, 4);
                    }
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 18:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10694n(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 19:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10698r(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 20:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10700t(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 21:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10706z(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 22:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10699s(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 23:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10697q(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 24:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10696p(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 25:
                    i16 = i16;
                    i18 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10693m(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 26:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    int i25 = iArr[i17];
                    List list = (List) unsafe.getObject(obj, j11);
                    Class cls = AbstractC3484o1.f19257a;
                    if (list != null && !list.isEmpty()) {
                        for (int i26 = 0; i26 < list.size(); i26++) {
                            ((AbstractC3490q) c4206c.f21320b).mo10676v(i25, (String) list.get(i26));
                        }
                    }
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 27:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    int i27 = iArr[i17];
                    List list2 = (List) unsafe.getObject(obj, j11);
                    InterfaceC3480n1 interfaceC3480n1M10506q = c3444e1.m10506q(i17);
                    Class cls2 = AbstractC3484o1.f19257a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i28 = 0; i28 < list2.size(); i28++) {
                            c4206c.m11624d0(i27, list2.get(i28), interfaceC3480n1M10506q);
                        }
                    }
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 28:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    int i29 = iArr[i17];
                    List list3 = (List) unsafe.getObject(obj, j11);
                    Class cls3 = AbstractC3484o1.f19257a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i31 = 0; i31 < list3.size(); i31++) {
                            ((AbstractC3490q) c4206c.f21320b).mo10666l(i29, (AbstractC3458i) list3.get(i31));
                        }
                    }
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 29:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10705y(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 30:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10695o(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 31:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10701u(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 32:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10702v(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 33:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10703w(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 34:
                    iArr = iArr2;
                    z9 = false;
                    AbstractC3484o1.m10704x(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, false);
                    i16 = i16;
                    i18 = i18;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 35:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10694n(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10698r(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 37:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10700t(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 38:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10706z(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 39:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10699s(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10697q(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10696p(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10693m(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 43:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10705y(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 44:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10695o(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 45:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10701u(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 46:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10702v(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 47:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10703w(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 48:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    AbstractC3484o1.m10704x(iArr[i17], (List) unsafe.getObject(obj, j11), c4206c, true);
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 49:
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    int i32 = iArr[i17];
                    List list4 = (List) unsafe.getObject(obj, j11);
                    InterfaceC3480n1 interfaceC3480n1M10506q2 = c3444e1.m10506q(i17);
                    Class cls4 = AbstractC3484o1.f19257a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i33 = 0; i33 < list4.size(); i33++) {
                            AbstractC3426a abstractC3426a = (AbstractC3426a) list4.get(i33);
                            AbstractC3490q abstractC3490q5 = (AbstractC3490q) c4206c.f21320b;
                            abstractC3490q5.mo10678x(i32, 3);
                            interfaceC3480n1M10506q2.mo10498g(abstractC3426a, c4206c);
                            abstractC3490q5.mo10678x(i32, 4);
                        }
                    }
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    Object object3 = unsafe.getObject(obj, j11);
                    if (object3 != null) {
                        C0076d c0076d = ((C3428a1) c3444e1.m10505p(i17)).f19156a;
                        AbstractC3490q abstractC3490q6 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q6.getClass();
                        Iterator it = ((C3432b1) object3).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            abstractC3490q6.mo10678x(i19, 2);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i34 = i16;
                            EnumC3501s2 enumC3501s3 = (EnumC3501s2) c0076d.f178b;
                            int i35 = C3518y.f19285c;
                            int iM10720e2 = AbstractC3490q.m10720e(i23);
                            int i36 = i18;
                            EnumC3501s2 enumC3501s4 = EnumC3501s2.GROUP;
                            if (enumC3501s3 == enumC3501s4) {
                                iM10720e2 *= 2;
                            }
                            int[] iArr3 = AbstractC3515x.f19284b;
                            switch (iArr3[enumC3501s3.ordinal()]) {
                                case 1:
                                    ((Double) key).getClass();
                                    iM10722g = 8;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key2);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value2);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key3);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value3);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key4);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value4);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key5);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value5);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key6);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value6);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key7);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value7);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key8);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value8);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key9);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value9);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key10);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value10);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj2 = null;
                                                obj2.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key12);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value12);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key13);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value13);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key14);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value14);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key15);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value15);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key16);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value16);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key17);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value17);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key18);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value18);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key19);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value19);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    ((Float) key).getClass();
                                    iM10722g = 4;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj3 = null;
                                                obj3.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10722g(((Long) key).longValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj4 = null;
                                                obj4.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10722g(((Long) key).longValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj5 = null;
                                                obj5.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10722g(((Integer) key).intValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj6 = null;
                                                obj6.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Long) key).getClass();
                                    iM10722g = 8;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj7 = null;
                                                obj7.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    ((Integer) key).getClass();
                                    iM10722g = 4;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj8 = null;
                                                obj8.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    ((Boolean) key).getClass();
                                    iM10722g = i23;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj9 = null;
                                                obj9.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    iMo10432b = ((AbstractC3455h0) ((AbstractC3426a) key)).mo10432b(null);
                                    iM10722g = iMo10432b;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj10 = null;
                                                obj10.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    if (key instanceof AbstractC3491q0) {
                                        Object obj11 = null;
                                        obj11.getClass();
                                        throw null;
                                    }
                                    int iMo10432b3 = ((AbstractC3455h0) ((AbstractC3426a) key)).mo10432b(null);
                                    iMo10432b = iMo10432b3 + AbstractC3490q.m10721f(iMo10432b3);
                                    iM10722g = iMo10432b;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj12 = null;
                                                obj12.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    if (key instanceof AbstractC3458i) {
                                        iMo10566n = ((AbstractC3458i) key).size();
                                        iM10721f = AbstractC3490q.m10721f(iMo10566n);
                                    } else {
                                        iMo10566n = AbstractC3465j2.f19225a.mo10566n((String) key);
                                        iM10721f = AbstractC3490q.m10721f(iMo10566n);
                                    }
                                    iM10722g = iMo10566n + iM10721f;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj13 = null;
                                                obj13.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    if (key instanceof AbstractC3458i) {
                                        iMo10566n = ((AbstractC3458i) key).size();
                                        iM10721f = AbstractC3490q.m10721f(iMo10566n);
                                    } else {
                                        iMo10566n = ((byte[]) key).length;
                                        iM10721f = AbstractC3490q.m10721f(iMo10566n);
                                    }
                                    iM10722g = iMo10566n + iM10721f;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj14 = null;
                                                obj14.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10721f(((Integer) key).intValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj15 = null;
                                                obj15.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iM10722g = 4;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj16 = null;
                                                obj16.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iM10722g = 8;
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj17 = null;
                                                obj17.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10718c(((Integer) key).intValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj18 = null;
                                                obj18.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    it = it;
                                    iArr2 = iArr2;
                                    length = length;
                                    iM10722g = AbstractC3490q.m10719d(((Long) key).longValue());
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj19 = null;
                                                obj19.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 18:
                                    it = it;
                                    if (key instanceof InterfaceC3463j0) {
                                        iArr2 = iArr2;
                                        length = length;
                                        iM10722g = AbstractC3490q.m10722g(((InterfaceC3463j0) key).mo2163a());
                                    } else {
                                        iArr2 = iArr2;
                                        length = length;
                                        iM10722g = AbstractC3490q.m10722g(((Integer) key).intValue());
                                    }
                                    i14 = iM10722g + iM10720e2;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e = AbstractC3490q.m10720e(2);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e *= 2;
                                    }
                                    switch (iArr3[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key1111111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value1111111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 3:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 4:
                                            iM10722g2 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 5:
                                            iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g2 = i23;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 9:
                                            iM10722g2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111116);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111116);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj110 = null;
                                                obj110.getClass();
                                                throw null;
                                            }
                                            iMo10432b2 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111117);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111117);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111118);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111118);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b2 = ((AbstractC3458i) value).size();
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            } else {
                                                iMo10432b2 = ((byte[]) value).length;
                                                iM10721f2 = AbstractC3490q.m10721f(iMo10432b2);
                                            }
                                            iM10722g2 = iMo10432b2 + iM10721f2;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key11111111111111111111111111111119);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value11111111111111111111111111111119);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 13:
                                            iM10722g2 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111110);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111110);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g2 = 4;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111111);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111111);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g2 = 8;
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111112);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111112);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 16:
                                            iM10722g2 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111113);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111113);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 17:
                                            iM10722g2 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111114);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111114);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g2 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g2 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            abstractC3490q6.mo10680z(iM10722g2 + iM10720e + i14);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f178b, i23, key111111111111111111111111111111115);
                                            C3518y.m10754b(abstractC3490q6, (EnumC3501s2) c0076d.f179c, 2, value111111111111111111111111111111115);
                                            i16 = i34;
                                            i18 = i36;
                                            it = it;
                                            iArr2 = iArr2;
                                            length = length;
                                            i23 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i12 = i16;
                    i13 = i18;
                    iArr = iArr2;
                    length = length;
                    i16 = i12;
                    i18 = i13;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 51:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        double dDoubleValue = ((Double) AbstractC3449f2.f19203c.m10519h(j11, obj)).doubleValue();
                        AbstractC3490q abstractC3490q7 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q7.getClass();
                        abstractC3490q7.mo10670p(i19, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 52:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        float fFloatValue = ((Float) AbstractC3449f2.f19203c.m10519h(j11, obj)).floatValue();
                        AbstractC3490q abstractC3490q8 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q8.getClass();
                        abstractC3490q8.mo10668n(i19, Float.floatToRawIntBits(fFloatValue));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, m10472D(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, m10472D(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10672r(i19, m10471C(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 56:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10670p(i19, m10472D(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 57:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10668n(i19, m10471C(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 58:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10664j(i19, ((Boolean) AbstractC3449f2.f19203c.m10519h(j11, obj)).booleanValue());
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 59:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        Object object4 = unsafe.getObject(obj, j11);
                        AbstractC3490q abstractC3490q9 = (AbstractC3490q) c4206c.f21320b;
                        if (object4 instanceof String) {
                            abstractC3490q9.mo10676v(i19, (String) object4);
                        } else {
                            abstractC3490q9.mo10666l(i19, (AbstractC3458i) object4);
                        }
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 60:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        c4206c.m11624d0(i19, unsafe.getObject(obj, j11), c3444e1.m10506q(i17));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10666l(i19, (AbstractC3458i) unsafe.getObject(obj, j11));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10679y(i19, m10471C(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10672r(i19, m10471C(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 64:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10668n(i19, m10471C(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 65:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        ((AbstractC3490q) c4206c.f21320b).mo10670p(i19, m10472D(j11, obj));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        int iM10471C = m10471C(j11, obj);
                        ((AbstractC3490q) c4206c.f21320b).mo10679y(i19, (iM10471C >> 31) ^ (iM10471C << 1));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        long jM10472D = m10472D(j11, obj);
                        ((AbstractC3490q) c4206c.f21320b).mo10659A(i19, (jM10472D >> 63) ^ (jM10472D << 1));
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                case 68:
                    if (c3444e1.m10509u(i19, i17, obj)) {
                        Object object5 = unsafe.getObject(obj, j11);
                        AbstractC3490q abstractC3490q10 = (AbstractC3490q) c4206c.f21320b;
                        abstractC3490q10.mo10678x(i19, 3);
                        c3444e1.m10506q(i17).mo10498g((AbstractC3426a) object5, c4206c);
                        abstractC3490q10.mo10678x(i19, 4);
                    }
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
                default:
                    iArr = iArr2;
                    length = length;
                    i17 += 3;
                    iArr2 = iArr;
                    length = length;
                    i15 = 1048575;
                    break;
            }
        }
        c3444e1.f19193j.getClass();
        ((AbstractC3455h0) obj).unknownFields.m10439e(c4206c);
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0358  */
    /* JADX WARN: Code duplicated, block: B:139:0x0369  */
    /* JADX WARN: Code duplicated, block: B:141:0x036d  */
    /* JADX WARN: Code duplicated, block: B:142:0x037a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0387  */
    /* JADX WARN: Code duplicated, block: B:144:0x0393  */
    /* JADX WARN: Code duplicated, block: B:145:0x039f  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:157:0x03da  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x0409  */
    /* JADX WARN: Code duplicated, block: B:165:0x0413  */
    /* JADX WARN: Code duplicated, block: B:166:0x041b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0421  */
    /* JADX WARN: Code duplicated, block: B:168:0x0428  */
    /* JADX WARN: Code duplicated, block: B:169:0x0434  */
    /* JADX WARN: Code duplicated, block: B:170:0x043f  */
    /* JADX WARN: Code duplicated, block: B:171:0x044a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0451  */
    /* JADX WARN: Code duplicated, block: B:229:0x0631 A[PHI: r10 r23
      0x0631: PHI (r10v24 int) = 
      (r10v8 int)
      (r10v9 int)
      (r10v10 int)
      (r10v14 int)
      (r10v16 int)
      (r10v17 int)
      (r10v18 int)
      (r10v21 int)
      (r10v25 int)
     binds: [B:289:0x07dd, B:285:0x07c0, B:281:0x07a3, B:263:0x0725, B:249:0x06be, B:245:0x06a3, B:241:0x0688, B:234:0x064f, B:228:0x062f] A[DONT_GENERATE, DONT_INLINE]
      0x0631: PHI (r23v19 int) = 
      (r23v2 int)
      (r23v3 int)
      (r23v4 int)
      (r23v8 int)
      (r23v10 int)
      (r23v11 int)
      (r23v12 int)
      (r23v16 int)
      (r23v20 int)
     binds: [B:289:0x07dd, B:285:0x07c0, B:281:0x07a3, B:263:0x0725, B:249:0x06be, B:245:0x06a3, B:241:0x0688, B:234:0x064f, B:228:0x062f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:365:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0404 A[SYNTHETIC] */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: h */
    public final int mo10499h(AbstractC3455h0 abstractC3455h0) {
        int i11;
        int iM10720e;
        int iM10720e2;
        int iM10720e3;
        int iM10722g;
        int iM10720e4;
        int iM10722g2;
        int iM10720e5;
        int iM10720e6;
        int iM10717b;
        int iMo10432b;
        int iM10683c;
        int i12;
        int iM10720e7;
        int size;
        int iM10689i;
        int iM10720e8;
        int iMo10566n;
        int iM10721f;
        int iM10720e9;
        int size2;
        int iM10720e10;
        int iM10721f2;
        int iMo10432b2;
        int iM10721f3;
        int iM10722g3;
        int iMo10432b3;
        int iMo10566n2;
        int iM10721f4;
        int i13;
        EnumC3501s2 enumC3501s2;
        int iM10720e11;
        int iM10722g4;
        int iMo10432b4;
        int iM10721f5;
        int iM10720e12;
        int iM10720e13;
        int iM10722g5;
        int iM10720e14;
        int iM10722g6;
        int iM10721f6;
        C3444e1 c3444e1 = this;
        AbstractC3455h0 abstractC3455h1 = abstractC3455h0;
        Unsafe unsafe = f19183l;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int iM10721f7 = 0;
        while (true) {
            int[] iArr = c3444e1.f19184a;
            if (i16 >= iArr.length) {
                c3444e1.f19193j.getClass();
                return abstractC3455h1.unknownFields.m10437b() + iM10721f7;
            }
            int iM10491T = c3444e1.m10491T(i16);
            int iM10474S = m10474S(iM10491T);
            int i18 = iArr[i16];
            int i19 = iArr[i16 + 2];
            int i21 = i19 & i14;
            int i22 = 1;
            if (iM10474S <= 17) {
                if (i21 != i15) {
                    i17 = i21 == i14 ? 0 : unsafe.getInt(abstractC3455h1, i21);
                    i15 = i21;
                }
                i11 = 1 << (i19 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM10491T & i14;
            if (iM10474S >= EnumC3431b0.DOUBLE_LIST_PACKED.m10441a()) {
                EnumC3431b0.SINT64_LIST_PACKED.m10441a();
            }
            int i23 = 2;
            switch (iM10474S) {
                case 0:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e + 8;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 1:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e2 = AbstractC3490q.m10720e(i18);
                        iM10720e6 = iM10720e2 + 4;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 2:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        long j12 = unsafe.getLong(abstractC3455h1, j11);
                        iM10720e3 = AbstractC3490q.m10720e(i18);
                        iM10722g = AbstractC3490q.m10722g(j12);
                        iM10721f7 += iM10722g + iM10720e3;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 3:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        long j13 = unsafe.getLong(abstractC3455h1, j11);
                        iM10720e3 = AbstractC3490q.m10720e(i18);
                        iM10722g = AbstractC3490q.m10722g(j13);
                        iM10721f7 += iM10722g + iM10720e3;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 4:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        int i24 = unsafe.getInt(abstractC3455h1, j11);
                        iM10720e4 = AbstractC3490q.m10720e(i18);
                        iM10722g2 = AbstractC3490q.m10722g(i24);
                        iM10717b = iM10722g2 + iM10720e4;
                        iM10721f7 += iM10717b;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 5:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e5 = AbstractC3490q.m10720e(i18);
                        iM10720e6 = iM10720e5 + 8;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 6:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e2 = AbstractC3490q.m10720e(i18);
                        iM10720e6 = iM10720e2 + 4;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 7:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e6 = AbstractC3490q.m10720e(i18) + 1;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 8:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        Object object = unsafe.getObject(abstractC3455h1, j11);
                        if (object instanceof AbstractC3458i) {
                            iM10721f7 = AbstractC3490q.m10717b(i18, (AbstractC3458i) object) + iM10721f7;
                        } else {
                            int iM10720e15 = AbstractC3490q.m10720e(i18);
                            int iMo10566n3 = AbstractC3465j2.f19225a.mo10566n((String) object);
                            iM10721f7 = AbstractC3490q.m10721f(iMo10566n3) + iMo10566n3 + iM10720e15 + iM10721f7;
                        }
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 9:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        Object object2 = unsafe.getObject(abstractC3455h1, j11);
                        InterfaceC3480n1 interfaceC3480n1M10506q = c3444e1.m10506q(i16);
                        Class cls = AbstractC3484o1.f19257a;
                        int iM10720e16 = AbstractC3490q.m10720e(i18);
                        int iMo10432b5 = ((AbstractC3426a) object2).mo10432b(interfaceC3480n1M10506q);
                        iM10721f7 += AbstractC3490q.m10721f(iMo10432b5) + iMo10432b5 + iM10720e16;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 10:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10717b = AbstractC3490q.m10717b(i18, (AbstractC3458i) unsafe.getObject(abstractC3455h1, j11));
                        iM10721f7 += iM10717b;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 11:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        int i25 = unsafe.getInt(abstractC3455h1, j11);
                        iM10720e4 = AbstractC3490q.m10720e(i18);
                        iM10722g2 = AbstractC3490q.m10721f(i25);
                        iM10717b = iM10722g2 + iM10720e4;
                        iM10721f7 += iM10717b;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 12:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        int i26 = unsafe.getInt(abstractC3455h1, j11);
                        iM10720e4 = AbstractC3490q.m10720e(i18);
                        iM10722g2 = AbstractC3490q.m10722g(i26);
                        iM10717b = iM10722g2 + iM10720e4;
                        iM10721f7 += iM10717b;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 13:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e2 = AbstractC3490q.m10720e(i18);
                        iM10720e6 = iM10720e2 + 4;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 14:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        iM10720e5 = AbstractC3490q.m10720e(i18);
                        iM10720e6 = iM10720e5 + 8;
                        iM10721f7 += iM10720e6;
                    }
                    c3444e1 = this;
                    abstractC3455h1 = abstractC3455h0;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 15:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        int i27 = unsafe.getInt(abstractC3455h1, j11);
                        iM10720e4 = AbstractC3490q.m10720e(i18);
                        iM10722g2 = AbstractC3490q.m10718c(i27);
                        iM10717b = iM10722g2 + iM10720e4;
                        iM10721f7 += iM10717b;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 16:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        long j14 = unsafe.getLong(abstractC3455h1, j11);
                        iM10720e3 = AbstractC3490q.m10720e(i18);
                        iM10722g = AbstractC3490q.m10719d(j14);
                        iM10721f7 += iM10722g + iM10720e3;
                    }
                    c3444e1 = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 17:
                    if (c3444e1.m10508s(abstractC3455h1, i16, i15, i17, i11)) {
                        AbstractC3426a abstractC3426a = (AbstractC3426a) unsafe.getObject(abstractC3455h1, j11);
                        InterfaceC3480n1 interfaceC3480n1M10506q2 = c3444e1.m10506q(i16);
                        Class cls2 = AbstractC3484o1.f19257a;
                        iMo10432b = abstractC3426a.mo10432b(interfaceC3480n1M10506q2) + (AbstractC3490q.m10720e(i18) * 2);
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 18:
                    iM10683c = AbstractC3484o1.m10683c(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 19:
                    iM10683c = AbstractC3484o1.m10682b(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 20:
                    i15 = i15;
                    i12 = i17;
                    List list = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls3 = AbstractC3484o1.f19257a;
                    if (list.size() == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10720e7 = (AbstractC3490q.m10720e(i18) * list.size()) + AbstractC3484o1.m10685e(list);
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 21:
                    i15 = i15;
                    i12 = i17;
                    List list2 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls4 = AbstractC3484o1.f19257a;
                    size = list2.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10689i(list2);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 22:
                    i15 = i15;
                    i12 = i17;
                    List list3 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls5 = AbstractC3484o1.f19257a;
                    size = list3.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10684d(list3);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 23:
                    iM10683c = AbstractC3484o1.m10683c(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 24:
                    iM10683c = AbstractC3484o1.m10682b(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 25:
                    i15 = i15;
                    i12 = i17;
                    List list4 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls6 = AbstractC3484o1.f19257a;
                    int size3 = list4.size();
                    iM10721f7 += size3 == 0 ? 0 : (AbstractC3490q.m10720e(i18) + 1) * size3;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 26:
                    i15 = i15;
                    i12 = i17;
                    List list5 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls7 = AbstractC3484o1.f19257a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10720e7 = AbstractC3490q.m10720e(i18) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            Object obj = list5.get(i28);
                            if (obj instanceof AbstractC3458i) {
                                iMo10566n = ((AbstractC3458i) obj).size();
                                iM10721f = AbstractC3490q.m10721f(iMo10566n);
                            } else {
                                iMo10566n = AbstractC3465j2.f19225a.mo10566n((String) obj);
                                iM10721f = AbstractC3490q.m10721f(iMo10566n);
                            }
                            iM10720e7 = iM10721f + iMo10566n + iM10720e7;
                        }
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 27:
                    i15 = i15;
                    i12 = i17;
                    List list6 = (List) unsafe.getObject(abstractC3455h1, j11);
                    InterfaceC3480n1 interfaceC3480n1M10506q3 = c3444e1.m10506q(i16);
                    Class cls8 = AbstractC3484o1.f19257a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iM10720e9 = 0;
                    } else {
                        iM10720e9 = AbstractC3490q.m10720e(i18) * size5;
                        for (int i29 = 0; i29 < size5; i29++) {
                            int iMo10432b6 = ((AbstractC3426a) list6.get(i29)).mo10432b(interfaceC3480n1M10506q3);
                            iM10720e9 += AbstractC3490q.m10721f(iMo10432b6) + iMo10432b6;
                        }
                    }
                    iM10721f7 += iM10720e9;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 28:
                    i15 = i15;
                    i12 = i17;
                    List list7 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls9 = AbstractC3484o1.f19257a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10720e7 = AbstractC3490q.m10720e(i18) * size6;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int size7 = ((AbstractC3458i) list7.get(i31)).size();
                            iM10720e7 += AbstractC3490q.m10721f(size7) + size7;
                        }
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 29:
                    i15 = i15;
                    i12 = i17;
                    List list8 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls10 = AbstractC3484o1.f19257a;
                    size = list8.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10688h(list8);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 30:
                    i15 = i15;
                    i12 = i17;
                    List list9 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls11 = AbstractC3484o1.f19257a;
                    size = list9.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10681a(list9);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 31:
                    iM10683c = AbstractC3484o1.m10682b(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 32:
                    iM10683c = AbstractC3484o1.m10683c(i18, (List) unsafe.getObject(abstractC3455h1, j11));
                    iM10721f7 += iM10683c;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 33:
                    i15 = i15;
                    i12 = i17;
                    List list10 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls12 = AbstractC3484o1.f19257a;
                    size = list10.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10686f(list10);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 34:
                    i15 = i15;
                    i12 = i17;
                    List list11 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls13 = AbstractC3484o1.f19257a;
                    size = list11.size();
                    if (size == 0) {
                        iM10720e7 = 0;
                    } else {
                        iM10689i = AbstractC3484o1.m10687g(list11);
                        iM10720e8 = AbstractC3490q.m10720e(i18);
                        iM10720e7 = (iM10720e8 * size) + iM10689i;
                    }
                    iM10721f7 += iM10720e7;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 35:
                    i15 = i15;
                    i12 = i17;
                    List list12 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls14 = AbstractC3484o1.f19257a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    i15 = i15;
                    i12 = i17;
                    List list13 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls15 = AbstractC3484o1.f19257a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 37:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10685e((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 38:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10689i((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 39:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10684d((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MOCRLang.KOREAN /* 40 */:
                    i15 = i15;
                    i12 = i17;
                    List list14 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls16 = AbstractC3484o1.f19257a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                    i15 = i15;
                    i12 = i17;
                    List list15 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls17 = AbstractC3484o1.f19257a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                    i15 = i15;
                    i12 = i17;
                    List list16 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls18 = AbstractC3484o1.f19257a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 43:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10688h((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 44:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10681a((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 45:
                    i15 = i15;
                    i12 = i17;
                    List list17 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls19 = AbstractC3484o1.f19257a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 46:
                    i15 = i15;
                    i12 = i17;
                    List list18 = (List) unsafe.getObject(abstractC3455h1, j11);
                    Class cls20 = AbstractC3484o1.f19257a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 47:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10686f((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 48:
                    i15 = i15;
                    i12 = i17;
                    size2 = AbstractC3484o1.m10687g((List) unsafe.getObject(abstractC3455h1, j11));
                    if (size2 > 0) {
                        iM10720e10 = AbstractC3490q.m10720e(i18);
                        iM10721f2 = AbstractC3490q.m10721f(size2);
                        iM10721f7 += iM10721f2 + iM10720e10 + size2;
                    }
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 49:
                    i15 = i15;
                    i12 = i17;
                    List list19 = (List) unsafe.getObject(abstractC3455h1, j11);
                    InterfaceC3480n1 interfaceC3480n1M10506q4 = c3444e1.m10506q(i16);
                    Class cls21 = AbstractC3484o1.f19257a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iMo10432b2 = 0;
                    } else {
                        iMo10432b2 = 0;
                        for (int i32 = 0; i32 < size8; i32++) {
                            iMo10432b2 += ((AbstractC3426a) list19.get(i32)).mo10432b(interfaceC3480n1M10506q4) + (AbstractC3490q.m10720e(i18) * 2);
                        }
                    }
                    iM10721f7 += iMo10432b2;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MOCRLang.CYRILLIC /* 50 */:
                    C3432b1 c3432b1 = (C3432b1) unsafe.getObject(abstractC3455h1, j11);
                    C3428a1 c3428a1 = (C3428a1) c3444e1.m10505p(i16);
                    if (c3432b1.isEmpty()) {
                        iM10721f3 = 0;
                    } else {
                        Iterator it = c3432b1.entrySet().iterator();
                        iM10721f3 = 0;
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            c3428a1.getClass();
                            int iM10720e17 = AbstractC3490q.m10720e(i18);
                            C0076d c0076d = c3428a1.f19156a;
                            int i33 = i23;
                            EnumC3501s2 enumC3501s3 = (EnumC3501s2) c0076d.f178b;
                            int i34 = C3518y.f19285c;
                            int iM10720e18 = AbstractC3490q.m10720e(i22);
                            int i35 = i22;
                            EnumC3501s2 enumC3501s4 = EnumC3501s2.GROUP;
                            if (enumC3501s3 == enumC3501s4) {
                                iM10720e18 *= 2;
                            }
                            int[] iArr2 = AbstractC3515x.f19284b;
                            int i36 = i15;
                            switch (iArr2[enumC3501s3.ordinal()]) {
                                case 1:
                                    ((Double) key).getClass();
                                    iM10722g3 = 8;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i37 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i37) + i37 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i38 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i38) + i38 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i39 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i39) + i39 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i310 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i310) + i310 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311) + i311 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i312 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i312) + i312 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i313 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i313) + i313 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i314 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i314) + i314 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i315 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i315) + i315 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj2 = null;
                                                obj2.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i316 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i316) + i316 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i317 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i317) + i317 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i318 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i318) + i318 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i319 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i319) + i319 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3110) + i3110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111) + i3111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3112) + i3112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3113) + i3113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i3114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3114) + i3114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    ((Float) key).getClass();
                                    iM10722g3 = 4;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i3115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3115) + i3115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3116) + i3116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3117) + i3117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3118) + i3118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3119) + i3119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31110) + i31110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111) + i31111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31112) + i31112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31113) + i31113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj3 = null;
                                                obj3.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31114) + i31114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31115) + i31115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31116) + i31116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31117) + i31117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31118) + i31118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31119) + i31119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311110) + i311110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111) + i311111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311112) + i311112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10722g(((Long) key).longValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311113) + i311113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i311114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311114) + i311114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311115) + i311115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311116) + i311116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311117) + i311117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311118) + i311118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311119) + i311119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111110) + i3111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111) + i3111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj4 = null;
                                                obj4.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111112) + i3111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111113) + i3111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111114) + i3111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i3111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111115) + i3111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111116) + i3111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111117) + i3111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111118) + i3111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111119) + i3111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111110) + i31111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10722g(((Long) key).longValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111) + i31111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111112) + i31111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111113) + i31111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111114) + i31111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i31111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111115) + i31111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111116) + i31111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111117) + i31111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111118) + i31111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111119) + i31111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj5 = null;
                                                obj5.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111110) + i311111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111) + i311111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111112) + i311111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111113) + i311111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111114) + i311111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111115) + i311111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111116) + i311111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111117) + i311111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111118) + i311111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10722g(((Integer) key).intValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111119) + i311111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111110) + i3111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111) + i3111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111112) + i3111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111113) + i3111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111114) + i3111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111115) + i3111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111116) + i3111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111117) + i3111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj6 = null;
                                                obj6.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111118) + i3111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111119) + i3111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111110) + i31111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111) + i31111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111112) + i31111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111113) + i31111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i31111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111114) + i31111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i31111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111115) + i31111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111116) + i31111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Long) key).getClass();
                                    iM10722g3 = 8;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111117) + i31111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111118) + i31111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111119) + i31111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111110) + i311111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111) + i311111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111112) + i311111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111113) + i311111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i311111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111114) + i311111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i311111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111115) + i311111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj7 = null;
                                                obj7.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111116) + i311111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111117) + i311111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111118) + i311111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111119) + i311111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111110) + i3111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111) + i3111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111112) + i3111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111113) + i3111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i3111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111114) + i3111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    ((Integer) key).getClass();
                                    iM10722g3 = 4;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111115) + i3111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111116) + i3111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111117) + i3111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111118) + i3111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111119) + i3111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111110) + i31111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111) + i31111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111112) + i31111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111113) + i31111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj8 = null;
                                                obj8.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111114) + i31111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111115) + i31111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111116) + i31111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111117) + i31111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111118) + i31111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111119) + i31111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111110) + i311111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111) + i311111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111112) + i311111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    i17 = i17;
                                    it = it;
                                    ((Boolean) key).getClass();
                                    iM10722g3 = i35;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111113) + i311111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111114) + i311111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111115) + i311111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111116) + i311111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111117) + i311111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111118) + i311111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111119) + i311111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111110) + i3111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111) + i3111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj9 = null;
                                                obj9.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111112) + i3111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111113) + i3111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111114) + i3111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i3111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111115) + i3111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111116) + i3111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111117) + i3111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111118) + i3111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111119) + i3111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111110) + i31111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    iMo10432b3 = ((AbstractC3455h0) ((AbstractC3426a) key)).mo10432b(null);
                                    iM10722g3 = iMo10432b3;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111) + i31111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111112) + i31111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111113) + i31111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111114) + i31111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i31111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111115) + i31111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111116) + i31111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111117) + i31111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111118) + i31111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111119) + i31111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj10 = null;
                                                obj10.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111110) + i311111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111) + i311111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111112) + i311111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111113) + i311111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111114) + i311111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111115) + i311111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111116) + i311111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111117) + i311111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111118) + i311111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    if (key instanceof AbstractC3491q0) {
                                        Object obj11 = null;
                                        obj11.getClass();
                                        throw null;
                                    }
                                    int iMo10432b7 = ((AbstractC3455h0) ((AbstractC3426a) key)).mo10432b(null);
                                    iMo10432b3 = iMo10432b7 + AbstractC3490q.m10721f(iMo10432b7);
                                    iM10722g3 = iMo10432b3;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111119) + i311111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111110) + i3111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111) + i3111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111112) + i3111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111113) + i3111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111114) + i3111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111115) + i3111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111116) + i3111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111117) + i3111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj12 = null;
                                                obj12.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111118) + i3111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111119) + i3111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111110) + i31111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111) + i31111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111112) + i31111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111113) + i31111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i31111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111114) + i31111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i31111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111115) + i31111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111116) + i31111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    i17 = i17;
                                    it = it;
                                    if (key instanceof AbstractC3458i) {
                                        iMo10566n2 = ((AbstractC3458i) key).size();
                                        iM10721f4 = AbstractC3490q.m10721f(iMo10566n2);
                                    } else {
                                        iMo10566n2 = AbstractC3465j2.f19225a.mo10566n((String) key);
                                        iM10721f4 = AbstractC3490q.m10721f(iMo10566n2);
                                    }
                                    iM10722g3 = iMo10566n2 + iM10721f4;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111117) + i31111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111118) + i31111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111119) + i31111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111110) + i311111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111) + i311111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111112) + i311111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111113) + i311111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i311111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111114) + i311111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i311111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111115) + i311111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj13 = null;
                                                obj13.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111116) + i311111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111117) + i311111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111118) + i311111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111119) + i311111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111110) + i3111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111) + i3111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111112) + i3111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111113) + i3111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i3111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111114) + i3111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    i17 = i17;
                                    it = it;
                                    if (key instanceof AbstractC3458i) {
                                        iMo10566n2 = ((AbstractC3458i) key).size();
                                        iM10721f4 = AbstractC3490q.m10721f(iMo10566n2);
                                    } else {
                                        iMo10566n2 = ((byte[]) key).length;
                                        iM10721f4 = AbstractC3490q.m10721f(iMo10566n2);
                                    }
                                    iM10722g3 = iMo10566n2 + iM10721f4;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111115) + i3111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111116) + i3111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111117) + i3111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111118) + i3111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111119) + i3111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111110) + i31111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111) + i31111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111112) + i31111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111113) + i31111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj14 = null;
                                                obj14.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111114) + i31111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111115) + i31111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111116) + i31111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111117) + i31111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111118) + i31111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111119) + i31111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111110) + i311111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111) + i311111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111112) + i311111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10721f(((Integer) key).intValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111113) + i311111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111114) + i311111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111115) + i311111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111116) + i311111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111117) + i311111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111118) + i311111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111119) + i311111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111110) + i3111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111) + i3111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj15 = null;
                                                obj15.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111112) + i3111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111113) + i3111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111114) + i3111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i3111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111115) + i3111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111116) + i3111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111117) + i3111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111118) + i3111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111119) + i3111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111110) + i31111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iM10722g3 = 4;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111) + i31111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111112) + i31111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111113) + i31111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111114) + i31111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i31111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111115) + i31111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111116) + i31111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111117) + i31111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111118) + i31111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111119) + i31111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj16 = null;
                                                obj16.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111110) + i311111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111) + i311111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111112) + i311111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111113) + i311111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111114) + i311111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111115) + i311111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111116) + i311111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111117) + i311111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111118) + i311111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iM10722g3 = 8;
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111119) + i311111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111110) + i3111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111) + i3111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111112) + i3111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111113) + i3111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111114) + i3111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111115) + i3111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111116) + i3111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111117) + i3111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj17 = null;
                                                obj17.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111118) + i3111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111119) + i3111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111110) + i31111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111) + i31111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111112) + i31111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111113) + i31111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i31111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111114) + i31111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i31111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111115) + i31111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111116) + i31111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10718c(((Integer) key).intValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111117) + i31111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111118) + i31111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i31111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111119) + i31111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111110) + i311111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111) + i311111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111112) + i311111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111113) + i311111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i311111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111114) + i311111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i311111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111115) + i311111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj18 = null;
                                                obj18.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111116) + i311111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111117) + i311111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i311111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111118) + i311111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i311111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111119) + i311111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111110) + i3111111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111) + i3111111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111112) + i3111111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111113) + i3111111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i3111111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111114) + i3111111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    i17 = i17;
                                    it = it;
                                    iM10722g3 = AbstractC3490q.m10719d(((Long) key).longValue());
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111115) + i3111111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111116) + i3111111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111117) + i3111111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i3111111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111118) + i3111111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i3111111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111119) + i3111111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111110) + i31111111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111111) + i31111111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i31111111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111112) + i31111111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i31111111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111113) + i31111111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj19 = null;
                                                obj19.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111114) + i31111111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111115) + i31111111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i31111111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111116) + i31111111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i31111111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111117) + i31111111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i31111111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111118) + i31111111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i31111111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111119) + i31111111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i311111111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111110) + i311111111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i311111111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111111) + i311111111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i311111111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111112) + i311111111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 18:
                                    if (key instanceof InterfaceC3463j0) {
                                        i17 = i17;
                                        it = it;
                                        iM10722g3 = AbstractC3490q.m10722g(((InterfaceC3463j0) key).mo2163a());
                                    } else {
                                        i17 = i17;
                                        it = it;
                                        iM10722g3 = AbstractC3490q.m10722g(((Integer) key).intValue());
                                    }
                                    i13 = iM10722g3 + iM10720e18;
                                    enumC3501s2 = (EnumC3501s2) c0076d.f179c;
                                    iM10720e11 = AbstractC3490q.m10720e(i33);
                                    if (enumC3501s2 == enumC3501s4) {
                                        iM10720e11 *= 2;
                                    }
                                    switch (iArr2[enumC3501s2.ordinal()]) {
                                        case 1:
                                            ((Double) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111113) + i311111111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 2:
                                            ((Float) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111114) + i311111111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 3:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111115) + i311111111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 4:
                                            iM10722g4 = AbstractC3490q.m10722g(((Long) value).longValue());
                                            int i311111111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111116) + i311111111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 5:
                                            iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            int i311111111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111117) + i311111111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i311111111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111118) + i311111111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i311111111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i311111111111111111111111111111119) + i311111111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 8:
                                            ((Boolean) value).getClass();
                                            iM10722g4 = i35;
                                            int i3111111111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111110) + i3111111111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 9:
                                            iM10722g4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            int i3111111111111111111111111111111111 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111111) + i3111111111111111111111111111111111 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 10:
                                            if (!(value instanceof AbstractC3491q0)) {
                                                Object obj110 = null;
                                                obj110.getClass();
                                                throw null;
                                            }
                                            iMo10432b4 = ((AbstractC3455h0) ((AbstractC3426a) value)).mo10432b(null);
                                            iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111111111111112 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111112) + i3111111111111111111111111111111112 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                            break;
                                        case 11:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = AbstractC3465j2.f19225a.mo10566n((String) value);
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111111111111113 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111113) + i3111111111111111111111111111111113 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 12:
                                            if (value instanceof AbstractC3458i) {
                                                iMo10432b4 = ((AbstractC3458i) value).size();
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            } else {
                                                iMo10432b4 = ((byte[]) value).length;
                                                iM10721f5 = AbstractC3490q.m10721f(iMo10432b4);
                                            }
                                            iM10722g4 = iMo10432b4 + iM10721f5;
                                            int i3111111111111111111111111111111114 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111114) + i3111111111111111111111111111111114 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 13:
                                            iM10722g4 = AbstractC3490q.m10721f(((Integer) value).intValue());
                                            int i3111111111111111111111111111111115 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111115) + i3111111111111111111111111111111115 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iM10722g4 = 4;
                                            int i3111111111111111111111111111111116 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111116) + i3111111111111111111111111111111116 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iM10722g4 = 8;
                                            int i3111111111111111111111111111111117 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111117) + i3111111111111111111111111111111117 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 16:
                                            iM10722g4 = AbstractC3490q.m10718c(((Integer) value).intValue());
                                            int i3111111111111111111111111111111118 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111118) + i3111111111111111111111111111111118 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 17:
                                            iM10722g4 = AbstractC3490q.m10719d(((Long) value).longValue());
                                            int i3111111111111111111111111111111119 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i3111111111111111111111111111111119) + i3111111111111111111111111111111119 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        case 18:
                                            if (value instanceof InterfaceC3463j0) {
                                                iM10722g4 = AbstractC3490q.m10722g(((InterfaceC3463j0) value).mo2163a());
                                            } else {
                                                iM10722g4 = AbstractC3490q.m10722g(((Integer) value).intValue());
                                            }
                                            int i31111111111111111111111111111111110 = iM10722g4 + iM10720e11 + i13;
                                            iM10721f3 += AbstractC3490q.m10721f(i31111111111111111111111111111111110) + i31111111111111111111111111111111110 + iM10720e17;
                                            i17 = i17;
                                            i23 = i33;
                                            i22 = i35;
                                            i15 = i36;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i15 = i15;
                    i12 = i17;
                    iM10721f7 += iM10721f3;
                    i17 = i12;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 51:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e + 8;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 52:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e12 = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e12 + 4;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MOCRLang.RUSSIAN /* 53 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        long jM10472D = m10472D(j11, abstractC3455h1);
                        iM10720e13 = AbstractC3490q.m10720e(i18);
                        iM10722g5 = AbstractC3490q.m10722g(jM10472D);
                        iM10721f6 = iM10722g5 + iM10720e13;
                        iM10721f7 += iM10721f6;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MOCRLang.SERBIAN /* 54 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        long jM10472D2 = m10472D(j11, abstractC3455h1);
                        iM10720e13 = AbstractC3490q.m10720e(i18);
                        iM10722g5 = AbstractC3490q.m10722g(jM10472D2);
                        iM10721f6 = iM10722g5 + iM10720e13;
                        iM10721f7 += iM10721f6;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MOCRLang.UKRAINIAN /* 55 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        int iM10471C = m10471C(j11, abstractC3455h1);
                        iM10720e14 = AbstractC3490q.m10720e(i18);
                        iM10722g6 = AbstractC3490q.m10722g(iM10471C);
                        iMo10432b = iM10722g6 + iM10720e14;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 56:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e + 8;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 57:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e12 = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e12 + 4;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 58:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iMo10432b = AbstractC3490q.m10720e(i18) + 1;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 59:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        Object object3 = unsafe.getObject(abstractC3455h1, j11);
                        if (object3 instanceof AbstractC3458i) {
                            iM10721f7 = AbstractC3490q.m10717b(i18, (AbstractC3458i) object3) + iM10721f7;
                        } else {
                            int iM10720e19 = AbstractC3490q.m10720e(i18);
                            int iMo10566n4 = AbstractC3465j2.f19225a.mo10566n((String) object3);
                            iM10721f7 = AbstractC3490q.m10721f(iMo10566n4) + iMo10566n4 + iM10720e19 + iM10721f7;
                        }
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 60:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        Object object4 = unsafe.getObject(abstractC3455h1, j11);
                        InterfaceC3480n1 interfaceC3480n1M10506q5 = c3444e1.m10506q(i16);
                        Class cls22 = AbstractC3484o1.f19257a;
                        int iM10720e20 = AbstractC3490q.m10720e(i18);
                        int iMo10432b8 = ((AbstractC3426a) object4).mo10432b(interfaceC3480n1M10506q5);
                        iM10721f6 = AbstractC3490q.m10721f(iMo10432b8) + iMo10432b8 + iM10720e20;
                        iM10721f7 += iM10721f6;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iMo10432b = AbstractC3490q.m10717b(i18, (AbstractC3458i) unsafe.getObject(abstractC3455h1, j11));
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        int iM10471C2 = m10471C(j11, abstractC3455h1);
                        iM10720e14 = AbstractC3490q.m10720e(i18);
                        iM10722g6 = AbstractC3490q.m10721f(iM10471C2);
                        iMo10432b = iM10722g6 + iM10720e14;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        int iM10471C3 = m10471C(j11, abstractC3455h1);
                        iM10720e14 = AbstractC3490q.m10720e(i18);
                        iM10722g6 = AbstractC3490q.m10722g(iM10471C3);
                        iMo10432b = iM10722g6 + iM10720e14;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 64:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e12 = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e12 + 4;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 65:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        iM10720e = AbstractC3490q.m10720e(i18);
                        iMo10432b = iM10720e + 8;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        int iM10471C4 = m10471C(j11, abstractC3455h1);
                        iM10720e14 = AbstractC3490q.m10720e(i18);
                        iM10722g6 = AbstractC3490q.m10718c(iM10471C4);
                        iMo10432b = iM10722g6 + iM10720e14;
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        long jM10472D3 = m10472D(j11, abstractC3455h1);
                        iM10720e13 = AbstractC3490q.m10720e(i18);
                        iM10722g5 = AbstractC3490q.m10719d(jM10472D3);
                        iM10721f6 = iM10722g5 + iM10720e13;
                        iM10721f7 += iM10721f6;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 68:
                    if (c3444e1.m10509u(i18, i16, abstractC3455h1)) {
                        AbstractC3426a abstractC3426a2 = (AbstractC3426a) unsafe.getObject(abstractC3455h1, j11);
                        InterfaceC3480n1 interfaceC3480n1M10506q6 = c3444e1.m10506q(i16);
                        Class cls23 = AbstractC3484o1.f19257a;
                        iMo10432b = abstractC3426a2.mo10432b(interfaceC3480n1M10506q6) + (AbstractC3490q.m10720e(i18) * 2);
                        iM10721f7 += iMo10432b;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                default:
                    i16 += 3;
                    i14 = 1048575;
                    break;
            }
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: i */
    public final int mo10500i(AbstractC3455h0 abstractC3455h0) {
        int i11;
        int iM10715a;
        int length = this.f19184a.length;
        int iHashCode = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM10491T = m10491T(i12);
            int iM10474S = m10474S(iM10491T);
            if (iM10474S <= 50 || iM10474S >= 69) {
                long j11 = 1048575 & iM10491T;
                int iHashCode2 = 37;
                switch (iM10474S) {
                    case 0:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(Double.doubleToLongBits(AbstractC3449f2.f19203c.mo10453d(j11, abstractC3455h0)));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 1:
                        i11 = iHashCode * 53;
                        iM10715a = Float.floatToIntBits(AbstractC3449f2.f19203c.mo10454e(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 2:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(AbstractC3449f2.f19203c.m10518g(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 3:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(AbstractC3449f2.f19203c.m10518g(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 4:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 5:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(AbstractC3449f2.f19203c.m10518g(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 6:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 7:
                        i11 = iHashCode * 53;
                        boolean zMo10452c = AbstractC3449f2.f19203c.mo10452c(j11, abstractC3455h0);
                        byte[] bArr = AbstractC3487p0.f19263a;
                        iM10715a = zMo10452c ? 1231 : 1237;
                        iHashCode = i11 + iM10715a;
                        break;
                    case 8:
                        i11 = iHashCode * 53;
                        iM10715a = ((String) AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0)).hashCode();
                        iHashCode = i11 + iM10715a;
                        break;
                    case 9:
                        Object objM10519h = AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0);
                        if (objM10519h != null) {
                            iHashCode2 = objM10519h.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0).hashCode();
                        iHashCode = i11 + iM10715a;
                        break;
                    case 11:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 12:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 13:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 14:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(AbstractC3449f2.f19203c.m10518g(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 15:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10517f(j11, abstractC3455h0);
                        iHashCode = i11 + iM10715a;
                        break;
                    case 16:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3487p0.m10715a(AbstractC3449f2.f19203c.m10518g(j11, abstractC3455h0));
                        iHashCode = i11 + iM10715a;
                        break;
                    case 17:
                        Object objM10519h2 = AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0);
                        if (objM10519h2 != null) {
                            iHashCode2 = objM10519h2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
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
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0).hashCode();
                        iHashCode = i11 + iM10715a;
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        i11 = iHashCode * 53;
                        iM10715a = AbstractC3449f2.f19203c.m10519h(j11, abstractC3455h0).hashCode();
                        iHashCode = i11 + iM10715a;
                        break;
                }
            }
        }
        int i13 = this.f19192i;
        while (true) {
            int[] iArr = this.f19190g;
            if (i13 >= iArr.length) {
                this.f19193j.getClass();
                return abstractC3455h0.unknownFields.hashCode() + (iHashCode * 53);
            }
            int i14 = iArr[i13];
            if (!m10509u(0, i14, abstractC3455h0)) {
                iHashCode = AbstractC3449f2.f19203c.m10519h(m10491T(i14) & 1048575, abstractC3455h0).hashCode() + (iHashCode * 53);
            }
            i13++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x065a A[Catch: all -> 0x0476, TryCatch #5 {all -> 0x0476, blocks: (B:142:0x0655, B:144:0x065a, B:145:0x065f, B:102:0x03d4, B:104:0x03db, B:105:0x03eb, B:106:0x03fb, B:107:0x040b, B:108:0x041b, B:109:0x042b, B:110:0x043b, B:111:0x044c, B:112:0x045d, B:115:0x0479, B:116:0x0495, B:117:0x04b1, B:118:0x04cd, B:119:0x04ea, B:120:0x0509, B:121:0x0525, B:122:0x053a, B:123:0x0554, B:124:0x0561, B:125:0x057f, B:126:0x059c, B:127:0x05b8, B:128:0x05d4, B:129:0x05f0, B:130:0x060c, B:131:0x062b, B:132:0x063f, B:136:0x064a), top: B:167:0x0655 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0667 A[LOOP:2: B:147:0x0665->B:148:0x0667, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x067f A[LOOP:3: B:155:0x067d->B:156:0x067f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0689  */
    /* JADX WARN: Code duplicated, block: B:188:0x0665 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: j */
    public final void mo10501j(Object obj, C0371k c0371k, C3512w c3512w) throws Throwable {
        C0371k c0371k2;
        C0371k c0371k3;
        C3444e1 c3444e1 = this;
        Object obj2 = obj;
        C0371k c0371k4 = c0371k;
        C3512w c3512w2 = c3512w;
        byte[] bArr = AbstractC3487p0.f19263a;
        c3512w2.getClass();
        m10475l(obj2);
        C3439d0 c3439d0 = c3444e1.f19193j;
        int[] iArr = c3444e1.f19190g;
        int i11 = c3444e1.f19192i;
        int i12 = c3444e1.f19191h;
        C3429a2 c3429a2M10459a = null;
        while (true) {
            try {
                int iM1058c = c0371k4.m1058c();
                int iM10488P = (iM1058c < c3444e1.f19186c || iM1058c > c3444e1.f19187d) ? -1 : c3444e1.m10488P(iM1058c, 0);
                if (iM10488P >= 0) {
                    int iM10491T = c3444e1.m10491T(iM10488P);
                    try {
                        switch (m10474S(iM10491T)) {
                            case 0:
                                int i13 = iM10488P;
                                C0371k c0371k5 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B = m10470B(iM10491T);
                                c0371k5.m1036K0(1);
                                try {
                                    Object obj3 = obj2;
                                    c0371k2 = c0371k;
                                    try {
                                        AbstractC3449f2.f19203c.mo10456k(obj3, jM10470B, ((AbstractC3474m) c0371k5.f1678e).mo10607k());
                                        obj2 = obj3;
                                        try {
                                            c3444e1.m10486N(i13, obj2);
                                            break;
                                        } catch (C3495r0 unused) {
                                            try {
                                                c3439d0.getClass();
                                                if (c3429a2M10459a == null) {
                                                    c3429a2M10459a = C3439d0.m10459a(obj2);
                                                }
                                                if (!C3439d0.m10460b(0, c0371k2, c3429a2M10459a)) {
                                                    while (i12 < i11) {
                                                        c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                                        i12++;
                                                    }
                                                    if (c3429a2M10459a == null) {
                                                        return;
                                                    }
                                                    ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                while (i12 < i11) {
                                                    c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                                    i12++;
                                                }
                                                if (c3429a2M10459a != null) {
                                                    c3439d0.getClass();
                                                    ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (C3495r0 unused2) {
                                        obj2 = obj3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj3;
                                        while (i12 < i11) {
                                            c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                            i12++;
                                        }
                                        if (c3429a2M10459a != null) {
                                            c3439d0.getClass();
                                            ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                        }
                                        throw th;
                                    }
                                } catch (C3495r0 unused3) {
                                    c0371k2 = c0371k;
                                }
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 1:
                                int i14 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B2 = m10470B(iM10491T);
                                c0371k3.m1036K0(5);
                                AbstractC3449f2.f19203c.mo10457l(obj2, jM10470B2, ((AbstractC3474m) c0371k3.f1678e).mo10611o());
                                c3444e1.m10486N(i14, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 2:
                                int i15 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B3 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10544m(obj2, jM10470B3, ((AbstractC3474m) c0371k3.f1678e).mo10613q());
                                c3444e1.m10486N(i15, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 3:
                                int i16 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B4 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10544m(obj2, jM10470B4, ((AbstractC3474m) c0371k3.f1678e).mo10622z());
                                c3444e1.m10486N(i16, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 4:
                                int i17 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B5 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10543l(obj2, jM10470B5, ((AbstractC3474m) c0371k3.f1678e).mo10612p());
                                c3444e1.m10486N(i17, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 5:
                                int i18 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B6 = m10470B(iM10491T);
                                c0371k3.m1036K0(1);
                                AbstractC3449f2.m10544m(obj2, jM10470B6, ((AbstractC3474m) c0371k3.f1678e).mo10610n());
                                c3444e1.m10486N(i18, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 6:
                                int i19 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B7 = m10470B(iM10491T);
                                c0371k3.m1036K0(5);
                                AbstractC3449f2.m10543l(obj2, jM10470B7, ((AbstractC3474m) c0371k3.f1678e).mo10609m());
                                c3444e1.m10486N(i19, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 7:
                                int i21 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B8 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.f19203c.mo10455j(obj2, jM10470B8, ((AbstractC3474m) c0371k3.f1678e).mo10605i());
                                c3444e1.m10486N(i21, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 8:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c3444e1.m10484K(iM10491T, c0371k3, obj2);
                                c3444e1.m10486N(iM10488P, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 9:
                                c3444e1 = c3444e1;
                                int i22 = iM10488P;
                                c0371k3 = c0371k4;
                                AbstractC3426a abstractC3426a = (AbstractC3426a) c3444e1.m10513y(i22, obj2);
                                InterfaceC3480n1 interfaceC3480n1M10506q = c3444e1.m10506q(i22);
                                c0371k3.m1036K0(2);
                                c0371k3.m1080n(abstractC3426a, interfaceC3480n1M10506q, c3512w2);
                                c3444e1.m10489Q(i22, obj2, abstractC3426a);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 10:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                AbstractC3449f2.m10545n(m10470B(iM10491T), obj2, c0371k3.m1094u());
                                c3444e1.m10486N(iM10488P, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 11:
                                int i23 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B9 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10543l(obj2, jM10470B9, ((AbstractC3474m) c0371k3.f1678e).mo10621y());
                                c3444e1.m10486N(i23, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 12:
                                int i24 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1036K0(0);
                                int iMo10608l = ((AbstractC3474m) c0371k3.f1678e).mo10608l();
                                c3444e1.m10504o(i24);
                                AbstractC3449f2.m10543l(obj2, m10470B(iM10491T), iMo10608l);
                                c3444e1.m10486N(i24, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 13:
                                int i25 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B10 = m10470B(iM10491T);
                                c0371k3.m1036K0(5);
                                AbstractC3449f2.m10543l(obj2, jM10470B10, ((AbstractC3474m) c0371k3.f1678e).mo10614r());
                                c3444e1.m10486N(i25, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 14:
                                int i26 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B11 = m10470B(iM10491T);
                                c0371k3.m1036K0(1);
                                AbstractC3449f2.m10544m(obj2, jM10470B11, ((AbstractC3474m) c0371k3.f1678e).mo10615s());
                                c3444e1.m10486N(i26, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 15:
                                int i27 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B12 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10543l(obj2, jM10470B12, ((AbstractC3474m) c0371k3.f1678e).mo10616t());
                                c3444e1.m10486N(i27, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 16:
                                int i28 = iM10488P;
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                long jM10470B13 = m10470B(iM10491T);
                                c0371k3.m1036K0(0);
                                AbstractC3449f2.m10544m(obj2, jM10470B13, ((AbstractC3474m) c0371k3.f1678e).mo10617u());
                                c3444e1.m10486N(i28, obj2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 17:
                                c3444e1 = c3444e1;
                                int i29 = iM10488P;
                                c0371k3 = c0371k4;
                                AbstractC3426a abstractC3426a2 = (AbstractC3426a) c3444e1.m10513y(i29, obj2);
                                InterfaceC3480n1 interfaceC3480n1M10506q2 = c3444e1.m10506q(i29);
                                c0371k3.m1036K0(3);
                                c0371k3.m1072j(abstractC3426a2, interfaceC3480n1M10506q2, c3512w2);
                                c3444e1.m10489Q(i29, obj2, abstractC3426a2);
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 18:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1015A(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 19:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1046S(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 20:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1057b0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 21:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1026F0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 22:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1051X(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 23:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1042O(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 24:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1035K(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 25:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                c0371k3.m1086q(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c0371k2 = c0371k3;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 26:
                                c0371k3 = c0371k4;
                                c3444e1 = c3444e1;
                                try {
                                    c3444e1.m10485L(iM10491T, c0371k3, obj2);
                                    c0371k2 = c0371k3;
                                } catch (C3495r0 unused4) {
                                    c0371k2 = c0371k3;
                                    c3439d0.getClass();
                                    if (c3429a2M10459a == null) {
                                        c3429a2M10459a = C3439d0.m10459a(obj2);
                                    }
                                    if (!C3439d0.m10460b(0, c0371k2, c3429a2M10459a)) {
                                        while (i12 < i11) {
                                            c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                            i12++;
                                        }
                                        if (c3429a2M10459a == null) {
                                            return;
                                        }
                                        ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                    }
                                }
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 27:
                                try {
                                    try {
                                        c3444e1.m10483J(obj2, iM10491T, c0371k4, c3444e1.m10506q(iM10488P), c3512w);
                                        c3444e1 = c3444e1;
                                        c0371k3 = c0371k4;
                                        c0371k2 = c0371k3;
                                    } catch (C3495r0 unused5) {
                                        c0371k2 = c0371k4;
                                        c3439d0.getClass();
                                        if (c3429a2M10459a == null) {
                                            c3429a2M10459a = C3439d0.m10459a(obj2);
                                        }
                                        if (!C3439d0.m10460b(0, c0371k2, c3429a2M10459a)) {
                                            while (i12 < i11) {
                                                c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                                i12++;
                                            }
                                            if (c3429a2M10459a == null) {
                                                return;
                                            }
                                            ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                        }
                                    }
                                } catch (C3495r0 unused6) {
                                }
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 28:
                                c0371k4.m1098w(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 29:
                                c0371k4.m1018B0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 30:
                                int i31 = iM10488P;
                                InterfaceC3483o0 interfaceC3483o0M10562t = C3453g2.m10562t(m10470B(iM10491T), obj2);
                                c0371k4.m1023E(interfaceC3483o0M10562t);
                                c3444e1.m10504o(i31);
                                AbstractC3484o1.m10690j(obj2, iM1058c, interfaceC3483o0M10562t, c3429a2M10459a, c3439d0);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 31:
                                c0371k4.m1067g0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 32:
                                c0371k4.m1075k0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 33:
                                c0371k4.m1083o0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 34:
                                c0371k4.m1091s0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 35:
                                c0371k4.m1015A(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                                c0371k4.m1046S(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 37:
                                c0371k4.m1057b0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 38:
                                c0371k4.m1026F0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 39:
                                c0371k4.m1051X(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case MOCRLang.KOREAN /* 40 */:
                                c0371k4.m1042O(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                                c0371k4.m1035K(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                                c0371k4.m1086q(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 43:
                                c0371k4.m1018B0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 44:
                                int i32 = iM10488P;
                                InterfaceC3483o0 interfaceC3483o0M10562t2 = C3453g2.m10562t(m10470B(iM10491T), obj2);
                                c0371k4.m1023E(interfaceC3483o0M10562t2);
                                c3444e1.m10504o(i32);
                                AbstractC3484o1.m10690j(obj2, iM1058c, interfaceC3483o0M10562t2, c3429a2M10459a, c3439d0);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 45:
                                c0371k4.m1067g0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 46:
                                c0371k4.m1075k0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 47:
                                c0371k4.m1083o0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 48:
                                c0371k4.m1091s0(C3453g2.m10562t(m10470B(iM10491T), obj2));
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 49:
                                obj2 = obj;
                                try {
                                    c3444e1.m10482I(obj2, m10470B(iM10491T), c0371k, c3444e1.m10506q(iM10488P), c3512w);
                                    c0371k4 = c0371k;
                                    c3444e1 = c3444e1;
                                    c0371k2 = c0371k4;
                                } catch (C3495r0 unused7) {
                                    c3444e1 = c3444e1;
                                    c0371k2 = c0371k;
                                    c3439d0.getClass();
                                    if (c3429a2M10459a == null) {
                                        c3429a2M10459a = C3439d0.m10459a(obj2);
                                    }
                                    if (!C3439d0.m10460b(0, c0371k2, c3429a2M10459a)) {
                                        while (i12 < i11) {
                                            c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                            i12++;
                                        }
                                        if (c3429a2M10459a == null) {
                                            return;
                                        }
                                        ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                    }
                                }
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case MOCRLang.CYRILLIC /* 50 */:
                                try {
                                    c3444e1.m10510v(obj2, iM10488P, c3444e1.m10505p(iM10488P), c3512w2, c0371k);
                                    obj2 = obj;
                                    c0371k2 = c0371k;
                                    c3444e1 = c3444e1;
                                } catch (C3495r0 unused8) {
                                    obj2 = obj;
                                    c0371k2 = c0371k;
                                    c3444e1 = c3444e1;
                                    c3439d0.getClass();
                                    if (c3429a2M10459a == null) {
                                        c3429a2M10459a = C3439d0.m10459a(obj2);
                                    }
                                    if (!C3439d0.m10460b(0, c0371k2, c3429a2M10459a)) {
                                        while (i12 < i11) {
                                            c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                            i12++;
                                        }
                                        if (c3429a2M10459a == null) {
                                            return;
                                        }
                                        ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    c3444e1 = c3444e1;
                                    while (i12 < i11) {
                                        c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                        i12++;
                                    }
                                    if (c3429a2M10459a != null) {
                                        c3439d0.getClass();
                                        ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
                                    }
                                    throw th;
                                }
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 51:
                                long jM10470B14 = m10470B(iM10491T);
                                c0371k4.m1036K0(1);
                                AbstractC3449f2.m10545n(jM10470B14, obj2, Double.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10607k()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 52:
                                long jM10470B15 = m10470B(iM10491T);
                                c0371k4.m1036K0(5);
                                AbstractC3449f2.m10545n(jM10470B15, obj2, Float.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10611o()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case MOCRLang.RUSSIAN /* 53 */:
                                long jM10470B16 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B16, obj2, Long.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10613q()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case MOCRLang.SERBIAN /* 54 */:
                                long jM10470B17 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B17, obj2, Long.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10622z()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case MOCRLang.UKRAINIAN /* 55 */:
                                long jM10470B18 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B18, obj2, Integer.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10612p()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 56:
                                long jM10470B19 = m10470B(iM10491T);
                                c0371k4.m1036K0(1);
                                AbstractC3449f2.m10545n(jM10470B19, obj2, Long.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10610n()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 57:
                                long jM10470B20 = m10470B(iM10491T);
                                c0371k4.m1036K0(5);
                                AbstractC3449f2.m10545n(jM10470B20, obj2, Integer.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10609m()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 58:
                                long jM10470B21 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B21, obj2, Boolean.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10605i()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 59:
                                c3444e1.m10484K(iM10491T, c0371k4, obj2);
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 60:
                                AbstractC3426a abstractC3426a3 = (AbstractC3426a) c3444e1.m10514z(iM1058c, iM10488P, obj2);
                                InterfaceC3480n1 interfaceC3480n1M10506q3 = c3444e1.m10506q(iM10488P);
                                c0371k4.m1036K0(2);
                                c0371k4.m1080n(abstractC3426a3, interfaceC3480n1M10506q3, c3512w2);
                                c3444e1.m10490R(obj2, iM1058c, abstractC3426a3, iM10488P);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                                AbstractC3449f2.m10545n(m10470B(iM10491T), obj2, c0371k4.m1094u());
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                                long jM10470B22 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B22, obj2, Integer.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10621y()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                                c0371k4.m1036K0(0);
                                int iMo10608l2 = ((AbstractC3474m) c0371k4.f1678e).mo10608l();
                                c3444e1.m10504o(iM10488P);
                                AbstractC3449f2.m10545n(m10470B(iM10491T), obj2, Integer.valueOf(iMo10608l2));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 64:
                                long jM10470B23 = m10470B(iM10491T);
                                c0371k4.m1036K0(5);
                                AbstractC3449f2.m10545n(jM10470B23, obj2, Integer.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10614r()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 65:
                                long jM10470B24 = m10470B(iM10491T);
                                c0371k4.m1036K0(1);
                                AbstractC3449f2.m10545n(jM10470B24, obj2, Long.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10615s()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                long jM10470B25 = m10470B(iM10491T);
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(jM10470B25, obj2, Integer.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10616t()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                                c0371k4.m1036K0(0);
                                AbstractC3449f2.m10545n(iM10491T & 1048575, obj2, Long.valueOf(((AbstractC3474m) c0371k4.f1678e).mo10617u()));
                                c3444e1.m10487O(iM1058c, iM10488P, obj2);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            case 68:
                                AbstractC3426a abstractC3426a4 = (AbstractC3426a) c3444e1.m10514z(iM1058c, iM10488P, obj2);
                                InterfaceC3480n1 interfaceC3480n1M10506q4 = c3444e1.m10506q(iM10488P);
                                c0371k4.m1036K0(3);
                                c0371k4.m1072j(abstractC3426a4, interfaceC3480n1M10506q4, c3512w2);
                                c3444e1.m10490R(obj2, iM1058c, abstractC3426a4, iM10488P);
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                            default:
                                if (c3429a2M10459a == null) {
                                    c3439d0.getClass();
                                    c3429a2M10459a = C3439d0.m10459a(obj2);
                                }
                                c3439d0.getClass();
                                if (!C3439d0.m10460b(0, c0371k4, c3429a2M10459a)) {
                                    while (i12 < i11) {
                                        c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                                        i12++;
                                    }
                                    if (c3429a2M10459a == null) {
                                        return;
                                    }
                                }
                                c3444e1 = c3444e1;
                                c0371k2 = c0371k4;
                                c3512w2 = c3512w;
                                c3444e1 = c3444e1;
                                c0371k4 = c0371k2;
                                break;
                        }
                    } catch (C3495r0 unused9) {
                    }
                } else if (iM1058c == Integer.MAX_VALUE) {
                    while (i12 < i11) {
                        c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                        i12++;
                    }
                    if (c3429a2M10459a == null) {
                        return;
                    } else {
                        c3439d0.getClass();
                    }
                } else {
                    c3439d0.getClass();
                    if (c3429a2M10459a == null) {
                        c3429a2M10459a = C3439d0.m10459a(obj2);
                    }
                    if (!C3439d0.m10460b(0, c0371k4, c3429a2M10459a)) {
                        while (i12 < i11) {
                            c3444e1.m10503n(iArr[i12], obj2, c3429a2M10459a);
                            i12++;
                        }
                        if (c3429a2M10459a == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        ((AbstractC3455h0) obj2).unknownFields = c3429a2M10459a;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10502k(AbstractC3455h0 abstractC3455h0, AbstractC3455h0 abstractC3455h1, int i11) {
        return m10507r(i11, abstractC3455h0) == m10507r(i11, abstractC3455h1);
    }

    /* JADX INFO: renamed from: n */
    public final void m10503n(int i11, Object obj, Object obj2) {
        int i12 = this.f19184a[i11];
        if (AbstractC3449f2.f19203c.m10519h(m10491T(i11) & 1048575, obj) == null) {
            return;
        }
        m10504o(i11);
    }

    /* JADX INFO: renamed from: o */
    public final void m10504o(int i11) {
        if (this.f19185b[AbstractC0073a.m150b(i11, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: p */
    public final Object m10505p(int i11) {
        return this.f19185b[(i11 / 3) * 2];
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC3480n1 m10506q(int i11) {
        int i12 = (i11 / 3) * 2;
        Object[] objArr = this.f19185b;
        InterfaceC3480n1 interfaceC3480n1 = (InterfaceC3480n1) objArr[i12];
        if (interfaceC3480n1 != null) {
            return interfaceC3480n1;
        }
        InterfaceC3480n1 interfaceC3480n1M10638a = C3468k1.f19234c.m10638a((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC3480n1M10638a;
        return interfaceC3480n1M10638a;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m10507r(int i11, Object obj) {
        int i12 = this.f19184a[i11 + 2];
        long j11 = i12 & 1048575;
        if (j11 == 1048575) {
            int iM10491T = m10491T(i11);
            long j12 = iM10491T & 1048575;
            switch (m10474S(iM10491T)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC3449f2.f19203c.mo10453d(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC3449f2.f19203c.mo10454e(j12, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC3449f2.f19203c.m10518g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC3449f2.f19203c.m10518g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC3449f2.f19203c.m10518g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC3449f2.f19203c.mo10452c(j12, obj);
                case 8:
                    Object objM10519h = AbstractC3449f2.f19203c.m10519h(j12, obj);
                    if (objM10519h instanceof String) {
                        return !((String) objM10519h).isEmpty();
                    }
                    if (objM10519h instanceof AbstractC3458i) {
                        return !AbstractC3458i.f19210b.equals(objM10519h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC3449f2.f19203c.m10519h(j12, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC3458i.f19210b.equals(AbstractC3449f2.f19203c.m10519h(j12, obj));
                case 11:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC3449f2.f19203c.m10518g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC3449f2.f19203c.m10517f(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC3449f2.f19203c.m10518g(j12, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC3449f2.f19203c.m10519h(j12, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i12 >>> 20)) & AbstractC3449f2.f19203c.m10517f(j11, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m10508s(Object obj, int i11, int i12, int i13, int i14) {
        if (i12 == 1048575) {
            return m10507r(i11, obj);
        }
        return (i13 & i14) != 0;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m10509u(int i11, int i12, Object obj) {
        return AbstractC3449f2.f19203c.m10517f((long) (this.f19184a[i12 + 2] & 1048575), obj) == i11;
    }

    /* JADX INFO: renamed from: v */
    public final void m10510v(Object obj, int i11, Object obj2, C3512w c3512w, C0371k c0371k) throws C0351d0, C3495r0 {
        long jM10491T = m10491T(i11) & 1048575;
        Object objM10519h = AbstractC3449f2.f19203c.m10519h(jM10491T, obj);
        if (objM10519h == null) {
            objM10519h = C3432b1.f19166b.m10444c();
            AbstractC3449f2.m10545n(jM10491T, obj, objM10519h);
        } else if (!((C3432b1) objM10519h).f19167a) {
            C3432b1 c3432b1M10444c = C3432b1.f19166b.m10444c();
            C3453g2.m10559q(c3432b1M10444c, objM10519h);
            AbstractC3449f2.m10545n(jM10491T, obj, c3432b1M10444c);
            objM10519h = c3432b1M10444c;
        }
        C3432b1 c3432b1 = (C3432b1) objM10519h;
        C0076d c0076d = ((C3428a1) obj2).f19156a;
        c0371k.m1036K0(2);
        AbstractC3474m abstractC3474m = (AbstractC3474m) c0371k.f1678e;
        int iMo10604h = abstractC3474m.mo10604h(abstractC3474m.mo10621y());
        Object obj3 = c0076d.f180d;
        Object objM1029H = "";
        Object objM1029H2 = obj3;
        while (true) {
            try {
                int iM1058c = c0371k.m1058c();
                if (iM1058c == Integer.MAX_VALUE || abstractC3474m.mo10602e()) {
                    break;
                }
                if (iM1058c == 1) {
                    objM1029H = c0371k.m1029H((EnumC3501s2) c0076d.f178b, null, null);
                } else if (iM1058c != 2) {
                    try {
                        if (!c0371k.m1040M0()) {
                            throw new C3499s0("Unable to parse map entry.");
                        }
                    } catch (C3495r0 e2) {
                        if (!c0371k.m1040M0()) {
                            throw new C3499s0("Unable to parse map entry.", e2);
                        }
                    }
                } else {
                    objM1029H2 = c0371k.m1029H((EnumC3501s2) c0076d.f179c, obj3.getClass(), c3512w);
                }
            } catch (Throwable th2) {
                abstractC3474m.mo10603g(iMo10604h);
                throw th2;
            }
        }
        c3432b1.put(objM1029H, objM1029H2);
        abstractC3474m.mo10603g(iMo10604h);
    }

    /* JADX INFO: renamed from: w */
    public final void m10511w(int i11, Object obj, Object obj2) {
        if (m10507r(i11, obj2)) {
            long jM10491T = m10491T(i11) & 1048575;
            Unsafe unsafe = f19183l;
            Object object = unsafe.getObject(obj2, jM10491T);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f19184a[i11] + " is present but null: " + obj2);
            }
            InterfaceC3480n1 interfaceC3480n1M10506q = m10506q(i11);
            if (!m10507r(i11, obj)) {
                if (m10477t(object)) {
                    AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10506q.mo10495d();
                    interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d, object);
                    unsafe.putObject(obj, jM10491T, abstractC3455h0Mo10495d);
                } else {
                    unsafe.putObject(obj, jM10491T, object);
                }
                m10486N(i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM10491T);
            if (!m10477t(object2)) {
                AbstractC3455h0 abstractC3455h0Mo10495d2 = interfaceC3480n1M10506q.mo10495d();
                interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d2, object2);
                unsafe.putObject(obj, jM10491T, abstractC3455h0Mo10495d2);
                object2 = abstractC3455h0Mo10495d2;
            }
            interfaceC3480n1M10506q.mo10492a(object2, object);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m10512x(int i11, Object obj, Object obj2) {
        int[] iArr = this.f19184a;
        int i12 = iArr[i11];
        if (m10509u(i12, i11, obj2)) {
            long jM10491T = m10491T(i11) & 1048575;
            Unsafe unsafe = f19183l;
            Object object = unsafe.getObject(obj2, jM10491T);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i11] + " is present but null: " + obj2);
            }
            InterfaceC3480n1 interfaceC3480n1M10506q = m10506q(i11);
            if (!m10509u(i12, i11, obj)) {
                if (m10477t(object)) {
                    AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10506q.mo10495d();
                    interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d, object);
                    unsafe.putObject(obj, jM10491T, abstractC3455h0Mo10495d);
                } else {
                    unsafe.putObject(obj, jM10491T, object);
                }
                m10487O(i12, i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM10491T);
            if (!m10477t(object2)) {
                AbstractC3455h0 abstractC3455h0Mo10495d2 = interfaceC3480n1M10506q.mo10495d();
                interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d2, object2);
                unsafe.putObject(obj, jM10491T, abstractC3455h0Mo10495d2);
                object2 = abstractC3455h0Mo10495d2;
            }
            interfaceC3480n1M10506q.mo10492a(object2, object);
        }
    }

    /* JADX INFO: renamed from: y */
    public final Object m10513y(int i11, Object obj) {
        InterfaceC3480n1 interfaceC3480n1M10506q = m10506q(i11);
        long jM10491T = m10491T(i11) & 1048575;
        if (!m10507r(i11, obj)) {
            return interfaceC3480n1M10506q.mo10495d();
        }
        Object object = f19183l.getObject(obj, jM10491T);
        if (m10477t(object)) {
            return object;
        }
        AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10506q.mo10495d();
        if (object != null) {
            interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d, object);
        }
        return abstractC3455h0Mo10495d;
    }

    /* JADX INFO: renamed from: z */
    public final Object m10514z(int i11, int i12, Object obj) {
        InterfaceC3480n1 interfaceC3480n1M10506q = m10506q(i12);
        if (!m10509u(i11, i12, obj)) {
            return interfaceC3480n1M10506q.mo10495d();
        }
        Object object = f19183l.getObject(obj, m10491T(i12) & 1048575);
        if (m10477t(object)) {
            return object;
        }
        AbstractC3455h0 abstractC3455h0Mo10495d = interfaceC3480n1M10506q.mo10495d();
        if (object != null) {
            interfaceC3480n1M10506q.mo10492a(abstractC3455h0Mo10495d, object);
        }
        return abstractC3455h0Mo10495d;
    }
}
