package p299m1;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p274l1.C6517b;
import p274l1.C6518c;
import p274l1.C6519d;
import p312n1.AbstractC7439b;
import p312n1.AbstractC7440c;
import p312n1.C7442e;
import p312n1.C7451n;
import p312n1.C7455r;
import p403qr.C8626f1;
import p494v2.C10647h;
import p500v9.C10736h;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: m1.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7044d0 {

    /* JADX INFO: renamed from: a */
    public static final C10736h f30154a = new C10736h(10);

    /* JADX WARN: Code duplicated, block: B:102:0x0152  */
    /* JADX WARN: Code duplicated, block: B:106:0x0159  */
    /* JADX WARN: Code duplicated, block: B:109:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0168  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:119:0x0182  */
    /* JADX WARN: Code duplicated, block: B:121:0x0187  */
    /* JADX WARN: Code duplicated, block: B:122:0x0189  */
    /* JADX WARN: Code duplicated, block: B:124:0x018f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0198  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:86:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:92:0x0128  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX INFO: renamed from: a */
    public static final long m15262a(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c) {
        int i11;
        int i12;
        int i13;
        float fMo15967b;
        float fMo15966a;
        int iFloatToRawIntBits;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        float fMo15967b2;
        float fMo15966a2;
        int iFloatToRawIntBits2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i31;
        float f15;
        if (abstractC7440c.mo15968c()) {
            float f16 = f14 < 0.0f ? 0.0f : f14;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            int i32 = ((int) ((f16 * 255.0f) + 0.5f)) << 24;
            float f17 = f11 < 0.0f ? 0.0f : f11;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            int i33 = i32 | (((int) ((f17 * 255.0f) + 0.5f)) << 16);
            float f18 = f12 < 0.0f ? 0.0f : f12;
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            int i34 = i33 | (((int) ((f18 * 255.0f) + 0.5f)) << 8);
            f15 = f13 >= 0.0f ? f13 : 0.0f;
            long j11 = ((long) (i34 | ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i35 = C7064p.f30211h;
            return j11;
        }
        long j12 = abstractC7440c.f31139b;
        int i36 = AbstractC7439b.f31137e;
        if (((int) (j12 >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i37 = abstractC7440c.f31140c;
        if (i37 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        int i38 = 0;
        float fMo15967b3 = abstractC7440c.mo15967b(0);
        float fMo15966a3 = abstractC7440c.mo15966a(0);
        if (f11 >= fMo15967b3) {
            fMo15967b3 = f11;
        }
        if (fMo15967b3 <= fMo15966a3) {
            fMo15966a3 = fMo15967b3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fMo15966a3);
        int i39 = iFloatToRawIntBits3 >>> 31;
        int i41 = (iFloatToRawIntBits3 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        int i42 = iFloatToRawIntBits3 & 8388607;
        if (i41 == 255) {
            i12 = i42 != 0 ? 512 : 0;
            i11 = 31;
        } else {
            i11 = i41 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i11 >= 31) {
                i12 = 0;
                i11 = 49;
            } else {
                if (i11 > 0) {
                    int i43 = i42 >> 13;
                    if ((iFloatToRawIntBits3 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i13 = (((i11 << 10) | i43) + 1) | (i39 << 15);
                    } else {
                        i12 = i43;
                    }
                    short s5 = (short) i13;
                    fMo15967b = abstractC7440c.mo15967b(1);
                    fMo15966a = abstractC7440c.mo15966a(1);
                    if (f12 >= fMo15967b) {
                        fMo15967b = f12;
                    }
                    if (fMo15967b <= fMo15966a) {
                        fMo15966a = fMo15967b;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fMo15966a);
                    i14 = iFloatToRawIntBits >>> 31;
                    i15 = (iFloatToRawIntBits >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i16 = iFloatToRawIntBits & 8388607;
                    if (i15 == 255) {
                        if (i16 != 0) {
                            i19 = 512;
                        } else {
                            i19 = 0;
                        }
                        i17 = 31;
                    } else {
                        i17 = i15 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i17 >= 31) {
                            i19 = 0;
                            i17 = 49;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i21 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i19 = i18;
                                }
                                short s6 = (short) i21;
                                fMo15967b2 = abstractC7440c.mo15967b(2);
                                fMo15966a2 = abstractC7440c.mo15966a(2);
                                if (f13 >= fMo15967b2) {
                                    fMo15967b2 = f13;
                                }
                                if (fMo15967b2 <= fMo15966a2) {
                                    fMo15966a2 = fMo15967b2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo15966a2);
                                i23 = iFloatToRawIntBits2 >>> 31;
                                i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                                i25 = 8388607 & iFloatToRawIntBits2;
                                if (i24 == 255) {
                                    i28 = i25 != 0 ? 512 : 0;
                                    i38 = 31;
                                } else {
                                    i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                                    if (i26 >= 31) {
                                        i28 = 0;
                                        i38 = 49;
                                    } else {
                                        if (i26 <= 0) {
                                            i27 = i25 >> 13;
                                            if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                                i29 = (((i26 << 10) | i27) + 1) | (i23 << 15);
                                            } else {
                                                i28 = i27;
                                                i38 = i26;
                                            }
                                            short s11 = (short) i29;
                                            f15 = f14 >= 0.0f ? f14 : 0.0f;
                                            long j13 = (((long) i37) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s11)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                            int i44 = C7064p.f30211h;
                                            return j13;
                                        }
                                        if (i26 >= -10) {
                                            i31 = (i25 | 8388608) >> (1 - i26);
                                            if ((i31 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                                i31 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                            }
                                            i28 = i31 >> 13;
                                        } else {
                                            i28 = 0;
                                        }
                                    }
                                }
                                i29 = i28 | (i23 << 15) | (i38 << 10);
                                short s12 = (short) i29;
                                if (f14 >= 0.0f) {
                                }
                                long j14 = (((long) i37) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((65535 & ((long) s12)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i45 = C7064p.f30211h;
                                return j14;
                            }
                            if (i17 >= -10) {
                                i22 = (i16 | 8388608) >> (1 - i17);
                                if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i22 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i19 = i22 >> 13;
                                i17 = 0;
                            } else {
                                i19 = 0;
                                i17 = 0;
                            }
                        }
                    }
                    i21 = i19 | (i14 << 15) | (i17 << 10);
                    short s13 = (short) i21;
                    fMo15967b2 = abstractC7440c.mo15967b(2);
                    fMo15966a2 = abstractC7440c.mo15966a(2);
                    if (f13 >= fMo15967b2) {
                        fMo15967b2 = f13;
                    }
                    if (fMo15967b2 <= fMo15966a2) {
                        fMo15966a2 = fMo15967b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo15966a2);
                    i23 = iFloatToRawIntBits2 >>> 31;
                    i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i25 = 8388607 & iFloatToRawIntBits2;
                    if (i24 == 255) {
                        i28 = i25 != 0 ? 512 : 0;
                        i38 = 31;
                    } else {
                        i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i26 >= 31) {
                            i28 = 0;
                            i38 = 49;
                        } else {
                            if (i26 <= 0) {
                                i27 = i25 >> 13;
                                if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i29 = (((i26 << 10) | i27) + 1) | (i23 << 15);
                                } else {
                                    i28 = i27;
                                    i38 = i26;
                                }
                                short s14 = (short) i29;
                                if (f14 >= 0.0f) {
                                }
                                long j15 = (((long) i37) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s14)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i46 = C7064p.f30211h;
                                return j15;
                            }
                            if (i26 >= -10) {
                                i31 = (i25 | 8388608) >> (1 - i26);
                                if ((i31 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i31 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i28 = i31 >> 13;
                            } else {
                                i28 = 0;
                            }
                        }
                    }
                    i29 = i28 | (i23 << 15) | (i38 << 10);
                    short s15 = (short) i29;
                    if (f14 >= 0.0f) {
                    }
                    long j16 = (((long) i37) & 63) | ((((long) s5) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((65535 & ((long) s15)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i47 = C7064p.f30211h;
                    return j16;
                }
                if (i11 >= -10) {
                    int i48 = (i42 | 8388608) >> (1 - i11);
                    if ((i48 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i48 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i12 = i48 >> 13;
                    i11 = 0;
                } else {
                    i12 = 0;
                    i11 = 0;
                }
            }
        }
        i13 = i12 | (i39 << 15) | (i11 << 10);
        short s16 = (short) i13;
        fMo15967b = abstractC7440c.mo15967b(1);
        fMo15966a = abstractC7440c.mo15966a(1);
        if (f12 >= fMo15967b) {
            fMo15967b = f12;
        }
        if (fMo15967b <= fMo15966a) {
            fMo15966a = fMo15967b;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fMo15966a);
        i14 = iFloatToRawIntBits >>> 31;
        i15 = (iFloatToRawIntBits >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        i16 = iFloatToRawIntBits & 8388607;
        if (i15 == 255) {
            if (i16 != 0) {
                i19 = 512;
            } else {
                i19 = 0;
            }
            i17 = 31;
        } else {
            i17 = i15 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i17 >= 31) {
                i19 = 0;
                i17 = 49;
            } else {
                if (i17 <= 0) {
                    i18 = i16 >> 13;
                    if ((iFloatToRawIntBits & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i21 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                    } else {
                        i19 = i18;
                    }
                    short s17 = (short) i21;
                    fMo15967b2 = abstractC7440c.mo15967b(2);
                    fMo15966a2 = abstractC7440c.mo15966a(2);
                    if (f13 >= fMo15967b2) {
                        fMo15967b2 = f13;
                    }
                    if (fMo15967b2 <= fMo15966a2) {
                        fMo15966a2 = fMo15967b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo15966a2);
                    i23 = iFloatToRawIntBits2 >>> 31;
                    i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i25 = 8388607 & iFloatToRawIntBits2;
                    if (i24 == 255) {
                        i28 = i25 != 0 ? 512 : 0;
                        i38 = 31;
                    } else {
                        i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i26 >= 31) {
                            i28 = 0;
                            i38 = 49;
                        } else {
                            if (i26 <= 0) {
                                i27 = i25 >> 13;
                                if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i29 = (((i26 << 10) | i27) + 1) | (i23 << 15);
                                } else {
                                    i28 = i27;
                                    i38 = i26;
                                }
                                short s18 = (short) i29;
                                if (f14 >= 0.0f) {
                                }
                                long j17 = (((long) i37) & 63) | ((((long) s16) & 65535) << 48) | ((((long) s17) & 65535) << 32) | ((65535 & ((long) s18)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                                int i49 = C7064p.f30211h;
                                return j17;
                            }
                            if (i26 >= -10) {
                                i31 = (i25 | 8388608) >> (1 - i26);
                                if ((i31 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i31 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i28 = i31 >> 13;
                            } else {
                                i28 = 0;
                            }
                        }
                    }
                    i29 = i28 | (i23 << 15) | (i38 << 10);
                    short s19 = (short) i29;
                    if (f14 >= 0.0f) {
                    }
                    long j18 = (((long) i37) & 63) | ((((long) s16) & 65535) << 48) | ((((long) s17) & 65535) << 32) | ((65535 & ((long) s19)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i410 = C7064p.f30211h;
                    return j18;
                }
                if (i17 >= -10) {
                    i22 = (i16 | 8388608) >> (1 - i17);
                    if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i22 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i19 = i22 >> 13;
                    i17 = 0;
                } else {
                    i19 = 0;
                    i17 = 0;
                }
            }
        }
        i21 = i19 | (i14 << 15) | (i17 << 10);
        short s110 = (short) i21;
        fMo15967b2 = abstractC7440c.mo15967b(2);
        fMo15966a2 = abstractC7440c.mo15966a(2);
        if (f13 >= fMo15967b2) {
            fMo15967b2 = f13;
        }
        if (fMo15967b2 <= fMo15966a2) {
            fMo15966a2 = fMo15967b2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo15966a2);
        i23 = iFloatToRawIntBits2 >>> 31;
        i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        i25 = 8388607 & iFloatToRawIntBits2;
        if (i24 == 255) {
            i28 = i25 != 0 ? 512 : 0;
            i38 = 31;
        } else {
            i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i26 >= 31) {
                i28 = 0;
                i38 = 49;
            } else {
                if (i26 <= 0) {
                    i27 = i25 >> 13;
                    if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i29 = (((i26 << 10) | i27) + 1) | (i23 << 15);
                    } else {
                        i28 = i27;
                        i38 = i26;
                    }
                    short s111 = (short) i29;
                    if (f14 >= 0.0f) {
                    }
                    long j19 = (((long) i37) & 63) | ((((long) s16) & 65535) << 48) | ((((long) s110) & 65535) << 32) | ((65535 & ((long) s111)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
                    int i411 = C7064p.f30211h;
                    return j19;
                }
                if (i26 >= -10) {
                    i31 = (i25 | 8388608) >> (1 - i26);
                    if ((i31 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i31 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i28 = i31 >> 13;
                } else {
                    i28 = 0;
                }
            }
        }
        i29 = i28 | (i23 << 15) | (i38 << 10);
        short s112 = (short) i29;
        if (f14 >= 0.0f) {
        }
        long j110 = (((long) i37) & 63) | ((((long) s16) & 65535) << 48) | ((((long) s110) & 65535) << 32) | ((65535 & ((long) s112)) << 16) | ((((long) ((int) (((f15 <= 1.0f ? f15 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6);
        int i412 = C7064p.f30211h;
        return j110;
    }

    /* JADX INFO: renamed from: b */
    public static final long m15263b(int i11) {
        long j11 = ((long) i11) << 32;
        int i12 = C7064p.f30211h;
        return j11;
    }

    /* JADX INFO: renamed from: c */
    public static final long m15264c(long j11) {
        long j12 = j11 << 32;
        int i11 = C7064p.f30211h;
        return j12;
    }

    /* JADX INFO: renamed from: d */
    public static long m15265d(int i11, int i12, int i13) {
        return m15263b(((i11 & ScoverState.TYPE_NFC_SMART_COVER) << 16) | (-16777216) | ((i12 & ScoverState.TYPE_NFC_SMART_COVER) << 8) | (i13 & ScoverState.TYPE_NFC_SMART_COVER));
    }

    /* JADX INFO: renamed from: e */
    public static final C8626f1 m15266e() {
        return new C8626f1(new Paint(7));
    }

    /* JADX INFO: renamed from: f */
    public static final C7051h m15267f() {
        return new C7051h(new Path());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    /* JADX INFO: renamed from: g */
    public static final long m15268g(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c) {
        int i11;
        int i12;
        int i13;
        int iFloatToRawIntBits;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int iFloatToRawIntBits2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        if (abstractC7440c.mo15968c()) {
            long j11 = ((long) ((((((int) ((f14 * 255.0f) + 0.5f)) << 24) | (((int) ((f11 * 255.0f) + 0.5f)) << 16)) | (((int) ((f12 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f13) + 0.5f)))) << 32;
            int i29 = C7064p.f30211h;
            return j11;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f11);
        int i31 = iFloatToRawIntBits3 >>> 31;
        int i32 = (iFloatToRawIntBits3 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        int i33 = iFloatToRawIntBits3 & 8388607;
        int i34 = 49;
        int i35 = 0;
        if (i32 == 255) {
            i12 = i33 != 0 ? 512 : 0;
            i11 = 31;
        } else {
            i11 = i32 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i11 >= 31) {
                i11 = 49;
                i12 = 0;
            } else {
                if (i11 > 0) {
                    int i36 = i33 >> 13;
                    if ((iFloatToRawIntBits3 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i13 = (((i11 << 10) | i36) + 1) | (i31 << 15);
                    } else {
                        i12 = i36;
                    }
                    short s5 = (short) i13;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    i14 = iFloatToRawIntBits >>> 31;
                    i15 = (iFloatToRawIntBits >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i16 = iFloatToRawIntBits & 8388607;
                    if (i15 == 255) {
                        if (i16 != 0) {
                            i19 = 512;
                        } else {
                            i19 = 0;
                        }
                        i17 = 31;
                    } else {
                        i17 = i15 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i17 >= 31) {
                            i17 = 49;
                            i19 = 0;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i21 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i19 = i18;
                                }
                                short s6 = (short) i21;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f13);
                                i23 = iFloatToRawIntBits2 >>> 31;
                                i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                                i25 = 8388607 & iFloatToRawIntBits2;
                                if (i24 == 255) {
                                    i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                                    if (i26 < 31) {
                                        if (i26 <= 0) {
                                            i35 = i25 >> 13;
                                            if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                                i27 = (((i26 << 10) | i35) + 1) | (i23 << 15);
                                            } else {
                                                i34 = i26;
                                            }
                                        } else if (i26 >= -10) {
                                            i28 = (i25 | 8388608) >> (1 - i26);
                                            if ((i28 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                                i28 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                            }
                                            i34 = 0;
                                            i35 = i28 >> 13;
                                        } else {
                                            i34 = 0;
                                        }
                                    }
                                    long jMax = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                                    int i37 = C7064p.f30211h;
                                    return jMax;
                                }
                                i35 = i25 == 0 ? 0 : 512;
                                i34 = 31;
                                i27 = (i23 << 15) | (i34 << 10) | i35;
                                long jMax2 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                                int i38 = C7064p.f30211h;
                                return jMax2;
                            }
                            if (i17 >= -10) {
                                i22 = (i16 | 8388608) >> (1 - i17);
                                if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i22 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i19 = i22 >> 13;
                                i17 = 0;
                            } else {
                                i19 = 0;
                                i17 = 0;
                            }
                        }
                    }
                    i21 = i19 | (i14 << 15) | (i17 << 10);
                    short s11 = (short) i21;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f13);
                    i23 = iFloatToRawIntBits2 >>> 31;
                    i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i25 = 8388607 & iFloatToRawIntBits2;
                    if (i24 == 255) {
                        i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i26 < 31) {
                            if (i26 <= 0) {
                                i35 = i25 >> 13;
                                if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i27 = (((i26 << 10) | i35) + 1) | (i23 << 15);
                                } else {
                                    i34 = i26;
                                }
                            } else if (i26 >= -10) {
                                i28 = (i25 | 8388608) >> (1 - i26);
                                if ((i28 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i28 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i34 = 0;
                                i35 = i28 >> 13;
                            } else {
                                i34 = 0;
                            }
                        }
                        long jMax3 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                        int i39 = C7064p.f30211h;
                        return jMax3;
                    }
                    i35 = i25 == 0 ? 0 : 512;
                    i34 = 31;
                    i27 = (i23 << 15) | (i34 << 10) | i35;
                    long jMax4 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s5) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                    int i310 = C7064p.f30211h;
                    return jMax4;
                }
                if (i11 >= -10) {
                    int i41 = (i33 | 8388608) >> (1 - i11);
                    if ((i41 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i41 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i12 = i41 >> 13;
                    i11 = 0;
                } else {
                    i12 = 0;
                    i11 = 0;
                }
            }
        }
        i13 = i12 | (i31 << 15) | (i11 << 10);
        short s12 = (short) i13;
        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
        i14 = iFloatToRawIntBits >>> 31;
        i15 = (iFloatToRawIntBits >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        i16 = iFloatToRawIntBits & 8388607;
        if (i15 == 255) {
            if (i16 != 0) {
                i19 = 512;
            } else {
                i19 = 0;
            }
            i17 = 31;
        } else {
            i17 = i15 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i17 >= 31) {
                i17 = 49;
                i19 = 0;
            } else {
                if (i17 <= 0) {
                    i18 = i16 >> 13;
                    if ((iFloatToRawIntBits & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i21 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                    } else {
                        i19 = i18;
                    }
                    short s13 = (short) i21;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f13);
                    i23 = iFloatToRawIntBits2 >>> 31;
                    i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
                    i25 = 8388607 & iFloatToRawIntBits2;
                    if (i24 == 255) {
                        i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
                        if (i26 < 31) {
                            if (i26 <= 0) {
                                i35 = i25 >> 13;
                                if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i27 = (((i26 << 10) | i35) + 1) | (i23 << 15);
                                } else {
                                    i34 = i26;
                                }
                            } else if (i26 >= -10) {
                                i28 = (i25 | 8388608) >> (1 - i26);
                                if ((i28 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                                    i28 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                }
                                i34 = 0;
                                i35 = i28 >> 13;
                            } else {
                                i34 = 0;
                            }
                        }
                        long jMax5 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s12) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                        int i311 = C7064p.f30211h;
                        return jMax5;
                    }
                    i35 = i25 == 0 ? 0 : 512;
                    i34 = 31;
                    i27 = (i23 << 15) | (i34 << 10) | i35;
                    long jMax6 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s12) & 65535) << 48) | ((((long) s13) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
                    int i312 = C7064p.f30211h;
                    return jMax6;
                }
                if (i17 >= -10) {
                    i22 = (i16 | 8388608) >> (1 - i17);
                    if ((i22 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i22 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i19 = i22 >> 13;
                    i17 = 0;
                } else {
                    i19 = 0;
                    i17 = 0;
                }
            }
        }
        i21 = i19 | (i14 << 15) | (i17 << 10);
        short s14 = (short) i21;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f13);
        i23 = iFloatToRawIntBits2 >>> 31;
        i24 = (iFloatToRawIntBits2 >>> 23) & ScoverState.TYPE_NFC_SMART_COVER;
        i25 = 8388607 & iFloatToRawIntBits2;
        if (i24 == 255) {
            i26 = i24 + LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY;
            if (i26 < 31) {
                if (i26 <= 0) {
                    i35 = i25 >> 13;
                    if ((iFloatToRawIntBits2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i27 = (((i26 << 10) | i35) + 1) | (i23 << 15);
                    } else {
                        i34 = i26;
                    }
                } else if (i26 >= -10) {
                    i28 = (i25 | 8388608) >> (1 - i26);
                    if ((i28 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                        i28 += SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                    }
                    i34 = 0;
                    i35 = i28 >> 13;
                } else {
                    i34 = 0;
                }
            }
            long jMax7 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s12) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
            int i313 = C7064p.f30211h;
            return jMax7;
        }
        i35 = i25 == 0 ? 0 : 512;
        i34 = 31;
        i27 = (i23 << 15) | (i34 << 10) | i35;
        long jMax8 = ((((long) ((short) i27)) & 65535) << 16) | ((((long) s12) & 65535) << 48) | ((((long) s14) & 65535) << 32) | ((((long) ((int) ((Math.max(0.0f, Math.min(f14, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) abstractC7440c.f31140c) & 63);
        int i314 = C7064p.f30211h;
        return jMax8;
    }

    /* JADX INFO: renamed from: h */
    public static final float m15269h(float[] fArr, int i11, float[] fArr2, int i12) {
        int i13 = i11 * 4;
        return (fArr[i13 + 3] * fArr2[12 + i12]) + (fArr[i13 + 2] * fArr2[8 + i12]) + (fArr[i13 + 1] * fArr2[4 + i12]) + (fArr[i13] * fArr2[i12]);
    }

    /* JADX INFO: renamed from: j */
    public static final long m15270j(long j11, long j12) {
        float f11;
        float f12;
        long jM15305a = C7064p.m15305a(j11, C7064p.m15310f(j12));
        float fM15308d = C7064p.m15308d(j12);
        float fM15308d2 = C7064p.m15308d(jM15305a);
        float f13 = 1.0f - fM15308d2;
        float f14 = (fM15308d * f13) + fM15308d2;
        float fM15312h = C7064p.m15312h(jM15305a);
        float fM15312h2 = C7064p.m15312h(j12);
        float f15 = 0.0f;
        if (f14 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (((fM15312h2 * fM15308d) * f13) + (fM15312h * fM15308d2)) / f14;
        }
        float fM15311g = C7064p.m15311g(jM15305a);
        float fM15311g2 = C7064p.m15311g(j12);
        if (f14 == 0.0f) {
            f12 = 0.0f;
        } else {
            f12 = (((fM15311g2 * fM15308d) * f13) + (fM15311g * fM15308d2)) / f14;
        }
        float fM15309e = C7064p.m15309e(jM15305a);
        float fM15309e2 = C7064p.m15309e(j12);
        if (f14 != 0.0f) {
            f15 = (((fM15309e2 * fM15308d) * f13) + (fM15309e * fM15308d2)) / f14;
        }
        return m15268g(f11, f12, f15, f14, C7064p.m15310f(j12));
    }

    /* JADX INFO: renamed from: k */
    public static float[] m15271k() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* JADX INFO: renamed from: l */
    public static final float m15272l(long j11) {
        AbstractC7440c abstractC7440cM15310f = C7064p.m15310f(j11);
        if (!AbstractC7439b.m15964a(abstractC7440cM15310f.f31139b, AbstractC7439b.f31133a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC7439b.m15965b(abstractC7440cM15310f.f31139b)));
        }
        C7451n c7451n = ((C7455r) abstractC7440cM15310f).f31202p;
        double dMo15314g = c7451n.mo15314g(C7064p.m15312h(j11));
        float fMo15314g = (float) ((c7451n.mo15314g(C7064p.m15309e(j11)) * 0.0722d) + (c7451n.mo15314g(C7064p.m15311g(j11)) * 0.7152d) + (dMo15314g * 0.2126d));
        if (fMo15314g < 0.0f) {
            fMo15314g = 0.0f;
        }
        if (fMo15314g > 1.0f) {
            return 1.0f;
        }
        return fMo15314g;
    }

    /* JADX INFO: renamed from: m */
    public static final long m15273m(float[] fArr, long j11) {
        float fM14522d = C6518c.m14522d(j11);
        float fM14523e = C6518c.m14523e(j11);
        float f11 = 1 / (((fArr[7] * fM14523e) + (fArr[3] * fM14522d)) + fArr[15]);
        if (Float.isInfinite(f11) || Float.isNaN(f11)) {
            f11 = 0.0f;
        }
        return AbstractC11247pd.m20526a(((fArr[4] * fM14523e) + (fArr[0] * fM14522d) + fArr[12]) * f11, ((fArr[5] * fM14523e) + (fArr[1] * fM14522d) + fArr[13]) * f11);
    }

    /* JADX INFO: renamed from: n */
    public static final void m15274n(float[] fArr, C6517b c6517b) {
        long jM15273m = m15273m(fArr, AbstractC11247pd.m20526a(c6517b.f28592a, c6517b.f28593b));
        long jM15273m2 = m15273m(fArr, AbstractC11247pd.m20526a(c6517b.f28592a, c6517b.f28595d));
        long jM15273m3 = m15273m(fArr, AbstractC11247pd.m20526a(c6517b.f28594c, c6517b.f28593b));
        long jM15273m4 = m15273m(fArr, AbstractC11247pd.m20526a(c6517b.f28594c, c6517b.f28595d));
        c6517b.f28592a = Math.min(Math.min(C6518c.m14522d(jM15273m), C6518c.m14522d(jM15273m2)), Math.min(C6518c.m14522d(jM15273m3), C6518c.m14522d(jM15273m4)));
        c6517b.f28593b = Math.min(Math.min(C6518c.m14523e(jM15273m), C6518c.m14523e(jM15273m2)), Math.min(C6518c.m14523e(jM15273m3), C6518c.m14523e(jM15273m4)));
        c6517b.f28594c = Math.max(Math.max(C6518c.m14522d(jM15273m), C6518c.m14522d(jM15273m2)), Math.max(C6518c.m14522d(jM15273m3), C6518c.m14522d(jM15273m4)));
        c6517b.f28595d = Math.max(Math.max(C6518c.m14523e(jM15273m), C6518c.m14523e(jM15273m2)), Math.max(C6518c.m14523e(jM15273m3), C6518c.m14523e(jM15273m4)));
    }

    /* JADX INFO: renamed from: o */
    public static final void m15275o(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = fArr[3];
        float f15 = fArr[4];
        float f16 = fArr[5];
        float f17 = fArr[6];
        float f18 = fArr[7];
        float f19 = fArr[8];
        fArr[0] = f11;
        fArr[1] = f14;
        fArr[2] = 0.0f;
        fArr[3] = f17;
        fArr[4] = f12;
        fArr[5] = f15;
        fArr[6] = 0.0f;
        fArr[7] = f18;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f13;
        fArr[13] = f16;
        fArr[14] = 0.0f;
        fArr[15] = f19;
    }

    /* JADX INFO: renamed from: p */
    public static final void m15276p(float[] fArr, float[] fArr2) {
        float fM15269h = m15269h(fArr, 0, fArr2, 0);
        float fM15269h2 = m15269h(fArr, 0, fArr2, 1);
        float fM15269h3 = m15269h(fArr, 0, fArr2, 2);
        float fM15269h4 = m15269h(fArr, 0, fArr2, 3);
        float fM15269h5 = m15269h(fArr, 1, fArr2, 0);
        float fM15269h6 = m15269h(fArr, 1, fArr2, 1);
        float fM15269h7 = m15269h(fArr, 1, fArr2, 2);
        float fM15269h8 = m15269h(fArr, 1, fArr2, 3);
        float fM15269h9 = m15269h(fArr, 2, fArr2, 0);
        float fM15269h10 = m15269h(fArr, 2, fArr2, 1);
        float fM15269h11 = m15269h(fArr, 2, fArr2, 2);
        float fM15269h12 = m15269h(fArr, 2, fArr2, 3);
        float fM15269h13 = m15269h(fArr, 3, fArr2, 0);
        float fM15269h14 = m15269h(fArr, 3, fArr2, 1);
        float fM15269h15 = m15269h(fArr, 3, fArr2, 2);
        float fM15269h16 = m15269h(fArr, 3, fArr2, 3);
        fArr[0] = fM15269h;
        fArr[1] = fM15269h2;
        fArr[2] = fM15269h3;
        fArr[3] = fM15269h4;
        fArr[4] = fM15269h5;
        fArr[5] = fM15269h6;
        fArr[6] = fM15269h7;
        fArr[7] = fM15269h8;
        fArr[8] = fM15269h9;
        fArr[9] = fM15269h10;
        fArr[10] = fM15269h11;
        fArr[11] = fM15269h12;
        fArr[12] = fM15269h13;
        fArr[13] = fM15269h14;
        fArr[14] = fM15269h15;
        fArr[15] = fM15269h16;
    }

    /* JADX INFO: renamed from: q */
    public static final BlendMode m15277q(int i11) {
        if (i11 == 0) {
            return BlendMode.CLEAR;
        }
        if (i11 == 1) {
            return BlendMode.SRC;
        }
        if (i11 == 2) {
            return BlendMode.DST;
        }
        if (i11 == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i11 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i11 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i11 == 6) {
            return BlendMode.DST_IN;
        }
        if (i11 == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i11 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i11 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i11 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i11 == 11) {
            return BlendMode.XOR;
        }
        if (i11 == 12) {
            return BlendMode.PLUS;
        }
        if (i11 == 13) {
            return BlendMode.MODULATE;
        }
        if (i11 == 14) {
            return BlendMode.SCREEN;
        }
        if (i11 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i11 == 16) {
            return BlendMode.DARKEN;
        }
        if (i11 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i11 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i11 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i11 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i11 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i11 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i11 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i11 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i11 == 25) {
            return BlendMode.HUE;
        }
        if (i11 == 26) {
            return BlendMode.SATURATION;
        }
        if (i11 == 27) {
            return BlendMode.COLOR;
        }
        return i11 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    /* JADX INFO: renamed from: r */
    public static final Rect m15278r(C6519d c6519d) {
        return new Rect((int) c6519d.f28598a, (int) c6519d.f28599b, (int) c6519d.f28600c, (int) c6519d.f28601d);
    }

    /* JADX INFO: renamed from: s */
    public static final Rect m15279s(C10647h c10647h) {
        return new Rect(c10647h.f42524a, c10647h.f42525b, c10647h.f42526c, c10647h.f42527d);
    }

    /* JADX INFO: renamed from: t */
    public static final int m15280t(long j11) {
        float[] fArr = C7442e.f31142a;
        return (int) (C7064p.m15305a(j11, C7442e.f31144c) >>> 32);
    }

    /* JADX INFO: renamed from: u */
    public static final Bitmap.Config m15281u(int i11) {
        if (i11 == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i11 == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i11 == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i11 == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i11 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: v */
    public static void m15282v(float[] fArr, float f11, float f12) {
        float f13 = (fArr[8] * 0.0f) + (fArr[4] * f12) + (fArr[0] * f11) + fArr[12];
        float f14 = (fArr[9] * 0.0f) + (fArr[5] * f12) + (fArr[1] * f11) + fArr[13];
        float f15 = (fArr[10] * 0.0f) + (fArr[6] * f12) + (fArr[2] * f11) + fArr[14];
        float f16 = (fArr[11] * 0.0f) + (fArr[7] * f12) + (fArr[3] * f11) + fArr[15];
        fArr[12] = f13;
        fArr[13] = f14;
        fArr[14] = f15;
        fArr[15] = f16;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
      0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: w */
    public static final int m15283w(float f11, int i11, float[] fArr) {
        float f12 = 0.0f;
        if (f11 >= 0.0f) {
            f12 = 1.0f;
            if (f11 > 1.0f) {
                if (f11 <= 1.0000008f) {
                    f11 = f12;
                } else {
                    f11 = Float.NaN;
                }
            }
        } else if (f11 >= -8.34465E-7f) {
            f11 = f12;
        } else {
            f11 = Float.NaN;
        }
        fArr[i11] = f11;
        return !Float.isNaN(f11) ? 1 : 0;
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo15284i(float f11, long j11, C8626f1 c8626f1);
}
