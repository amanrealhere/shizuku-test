package com.arcsoft.libarccommon.utils;

import android.graphics.Bitmap;
import android.media.Image;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ArcAsvlscreenUtils {
    private static final String TAG = "ArcSoft_ArcAsvlscreenUtils";

    /* JADX INFO: renamed from: com.arcsoft.libarccommon.utils.ArcAsvlscreenUtils$1 */
    public static /* synthetic */ class C17141 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ALPHA_8.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void ArcAsvlScreenAlloc(ASVLOFFSCREEN asvloffscreen) {
        if (asvloffscreen == null) {
            return;
        }
        int i11 = asvloffscreen.m_PixelFormat;
        if (i11 != 261 && i11 != 513 && i11 != 516) {
            if (i11 == 1537) {
                int i12 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                int i13 = i12 / 4;
                asvloffscreen.m_Plane0 = new byte[i12];
                asvloffscreen.m_Plane1 = new byte[i13];
                asvloffscreen.m_Plane2 = new byte[i13];
                return;
            }
            if (i11 != 3074) {
                if (i11 != 2049 && i11 != 2050 && i11 != 3841 && i11 != 3842) {
                    switch (i11) {
                    }
                    return;
                }
                int i14 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                asvloffscreen.m_Plane0 = new byte[i14];
                asvloffscreen.m_Plane1 = new byte[i14 / 2];
                return;
            }
        }
        asvloffscreen.m_Plane0 = new byte[asvloffscreen.m_Pitch0 * asvloffscreen.m_Height];
    }

    public static ASVLOFFSCREEN ArcAsvlScreenCopy(ASVLOFFSCREEN asvloffscreen) {
        if (asvloffscreen == null) {
            return null;
        }
        try {
            new ASVLOFFSCREEN();
            return (ASVLOFFSCREEN) asvloffscreen.clone();
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void ArcAsvlScreenFree(ASVLOFFSCREEN asvloffscreen) {
        if (asvloffscreen != null) {
            asvloffscreen.m_Plane0 = null;
            asvloffscreen.m_Plane1 = null;
            asvloffscreen.m_Plane2 = null;
            asvloffscreen.m_Plane3 = null;
        }
    }

    public static Bitmap buildAsvlscreenToBitmap(ASVLOFFSCREEN asvloffscreen) {
        Bitmap bitmapCreateBitmap = null;
        if (asvloffscreen == null) {
            ArcCommonLog.m3560e(TAG, "ERROR! res: 2");
            return null;
        }
        int i11 = asvloffscreen.m_Width;
        int i12 = asvloffscreen.m_Height;
        int i13 = asvloffscreen.m_PixelFormat;
        if (i13 == 261) {
            bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.RGB_565);
        } else if (i13 == 773) {
            bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        } else if (i13 != 1793) {
            ArcCommonLog.m3560e(TAG, "unsupport bitmap format ...");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ALPHA_8);
        }
        byte[] bArr = asvloffscreen.m_Plane0;
        if (bArr != null && bitmapCreateBitmap != null) {
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        }
        return bitmapCreateBitmap;
    }

    public static void buildBitmapToAsvlscreen(Bitmap bitmap, ASVLOFFSCREEN asvloffscreen) {
        if (bitmap == null || asvloffscreen == null) {
            ArcCommonLog.m3560e(TAG, "ERROR! res: 2");
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int rowBytes = bitmap.getRowBytes();
        asvloffscreen.m_Width = width;
        asvloffscreen.m_Height = height;
        asvloffscreen.m_Pitch0 = rowBytes;
        asvloffscreen.m_Pitch1 = 0;
        asvloffscreen.m_Pitch2 = 0;
        asvloffscreen.m_Pitch3 = 0;
        int i11 = C17141.$SwitchMap$android$graphics$Bitmap$Config[bitmap.getConfig().ordinal()];
        if (i11 == 1) {
            asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8A8;
        } else if (i11 == 2) {
            asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_RGB16_R5G6B5;
        } else if (i11 != 3) {
            ArcCommonLog.m3560e(TAG, "unsupport bitmap format ...");
        } else {
            asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_GRAY;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(rowBytes * height);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        asvloffscreen.m_Plane0 = byteBufferAllocate.array();
        asvloffscreen.m_Plane1 = null;
        asvloffscreen.m_Plane2 = null;
        asvloffscreen.m_Plane3 = null;
    }

    public static void buildImageToAsvlscreen(Image image, ASVLOFFSCREEN asvloffscreen) {
        int width = image.getWidth();
        int height = image.getHeight();
        int format = image.getFormat();
        if (format != 32) {
            if (format == 35) {
                Image.Plane[] planes = image.getPlanes();
                if (planes == null || planes.length >= 3) {
                    Image.Plane plane = planes[0];
                    ByteBuffer buffer = plane.getBuffer();
                    int rowStride = plane.getRowStride();
                    int height2 = image.getHeight();
                    int pixelStride = planes[2].getPixelStride();
                    if (1 != pixelStride) {
                        if (2 != pixelStride) {
                            ArcCommonLog.m3560e(TAG, "unsupport image format 1 ...");
                            return;
                        }
                        planes[1].getBuffer();
                        ByteBuffer buffer2 = planes[2].getBuffer();
                        planes[1].getRowStride();
                        int rowStride2 = planes[2].getRowStride();
                        if (buffer == null || buffer2 == null) {
                            return;
                        }
                        int i11 = rowStride * height2;
                        int i12 = (height2 * rowStride2) / 2;
                        buffer.rewind();
                        buffer2.rewind();
                        asvloffscreen.m_Width = width;
                        asvloffscreen.m_Height = height;
                        asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_NV21;
                        asvloffscreen.m_Pitch0 = rowStride;
                        asvloffscreen.m_Pitch1 = rowStride2;
                        byte[] bArr = asvloffscreen.m_Plane0;
                        if (bArr == null || bArr.length != i11) {
                            asvloffscreen.m_Plane0 = new byte[i11];
                        }
                        buffer.get(asvloffscreen.m_Plane0, 0, buffer.remaining());
                        byte[] bArr2 = asvloffscreen.m_Plane1;
                        if (bArr2 == null || bArr2.length != i12) {
                            asvloffscreen.m_Plane1 = new byte[i12];
                        }
                        buffer2.get(asvloffscreen.m_Plane1, 0, buffer2.remaining());
                        return;
                    }
                    ByteBuffer buffer3 = planes[1].getBuffer();
                    ByteBuffer buffer4 = planes[2].getBuffer();
                    int rowStride3 = planes[1].getRowStride();
                    int rowStride4 = planes[2].getRowStride();
                    if (buffer == null || buffer3 == null || buffer4 == null) {
                        return;
                    }
                    buffer.rewind();
                    buffer3.rewind();
                    buffer4.rewind();
                    int i13 = rowStride * height2;
                    int i14 = (rowStride3 * height2) / 2;
                    int i15 = (height2 * rowStride4) / 2;
                    asvloffscreen.m_Width = width;
                    asvloffscreen.m_Height = height;
                    asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_I420;
                    asvloffscreen.m_Pitch0 = rowStride;
                    asvloffscreen.m_Pitch1 = rowStride3;
                    asvloffscreen.m_Pitch2 = rowStride4;
                    byte[] bArr3 = asvloffscreen.m_Plane0;
                    if (bArr3 == null || bArr3.length != i13) {
                        asvloffscreen.m_Plane0 = new byte[i13];
                    }
                    buffer.get(asvloffscreen.m_Plane0, 0, buffer.remaining());
                    byte[] bArr4 = asvloffscreen.m_Plane1;
                    if (bArr4 == null || bArr4.length != i14) {
                        asvloffscreen.m_Plane1 = new byte[i14];
                    }
                    buffer3.get(asvloffscreen.m_Plane1, 0, buffer3.remaining());
                    byte[] bArr5 = asvloffscreen.m_Plane2;
                    if (bArr5 == null || bArr5.length != i15) {
                        asvloffscreen.m_Plane2 = new byte[i15];
                    }
                    buffer4.get(asvloffscreen.m_Plane2, 0, buffer4.remaining());
                    return;
                }
                return;
            }
            if (format != 1144402265) {
                return;
            }
        }
        Image.Plane[] planes2 = image.getPlanes();
        if (planes2 == null || planes2.length >= 1) {
            int rowStride5 = planes2[0].getRowStride();
            ByteBuffer buffer5 = planes2[0].getBuffer();
            if (buffer5 != null) {
                buffer5.rewind();
                asvloffscreen.m_Width = width;
                asvloffscreen.m_Height = height;
                asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_DEPTH_U16;
                asvloffscreen.m_Pitch0 = rowStride5;
                int i16 = rowStride5 * height;
                byte[] bArr6 = asvloffscreen.m_Plane0;
                if (bArr6 == null || bArr6.length != i16) {
                    asvloffscreen.m_Plane0 = new byte[i16];
                }
                buffer5.get(asvloffscreen.m_Plane0, 0, buffer5.remaining());
            }
        }
    }

    public static void buildImageToAsvlscreen2(Image image, ASVLOFFSCREEN asvloffscreen) {
        int width = image.getWidth();
        int height = image.getHeight();
        int format = image.getFormat();
        if (format != 32) {
            if (format == 35) {
                Image.Plane[] planes = image.getPlanes();
                if (planes == null || planes.length >= 3) {
                    Image.Plane plane = planes[0];
                    Image.Plane plane2 = planes[1];
                    Image.Plane plane3 = planes[2];
                    int rowStride = plane.getRowStride();
                    image.getHeight();
                    ByteBuffer buffer = planes[0].getBuffer();
                    int pixelStride = planes[2].getPixelStride();
                    if (1 != pixelStride) {
                        if (2 != pixelStride) {
                            ArcCommonLog.m3560e(TAG, "unsupport image format 2...");
                            return;
                        }
                        planes[1].getBuffer();
                        ByteBuffer buffer2 = planes[2].getBuffer();
                        planes[1].getRowStride();
                        int rowStride2 = planes[2].getRowStride();
                        if (buffer == null || buffer2 == null) {
                            return;
                        }
                        buffer.rewind();
                        buffer2.rewind();
                        asvloffscreen.m_Width = width;
                        asvloffscreen.m_Height = height;
                        asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_NV21;
                        asvloffscreen.m_Pitch0 = rowStride;
                        asvloffscreen.m_Pitch1 = rowStride2;
                        asvloffscreen.m_PlaneByteBuffer0 = buffer;
                        asvloffscreen.m_PlaneByteBuffer1 = buffer2;
                        return;
                    }
                    ByteBuffer buffer3 = planes[1].getBuffer();
                    ByteBuffer buffer4 = planes[2].getBuffer();
                    int rowStride3 = planes[1].getRowStride();
                    int rowStride4 = planes[2].getRowStride();
                    if (buffer == null || buffer3 == null || buffer4 == null) {
                        return;
                    }
                    buffer.rewind();
                    buffer3.rewind();
                    buffer4.rewind();
                    asvloffscreen.m_Width = width;
                    asvloffscreen.m_Height = height;
                    asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_I420;
                    asvloffscreen.m_Pitch0 = rowStride;
                    asvloffscreen.m_Pitch1 = rowStride3;
                    asvloffscreen.m_Pitch2 = rowStride4;
                    asvloffscreen.m_PlaneByteBuffer0 = buffer;
                    asvloffscreen.m_PlaneByteBuffer1 = buffer3;
                    asvloffscreen.m_PlaneByteBuffer2 = buffer4;
                    return;
                }
                return;
            }
            if (format != 1144402265) {
                return;
            }
        }
        Image.Plane[] planes2 = image.getPlanes();
        if (planes2 == null || planes2.length >= 1) {
            int rowStride5 = planes2[0].getRowStride();
            ByteBuffer buffer5 = planes2[0].getBuffer();
            if (buffer5 != null) {
                buffer5.rewind();
                asvloffscreen.m_Width = width;
                asvloffscreen.m_Height = height;
                asvloffscreen.m_PixelFormat = ASVLOFFSCREEN.ASVL_PAF_DEPTH_U16;
                asvloffscreen.m_Pitch0 = rowStride5;
                asvloffscreen.m_PlaneByteBuffer0 = buffer5;
            }
        }
    }

    public static void dumpAsvlscreen(ASVLOFFSCREEN asvloffscreen, String str, String str2, boolean z9) {
        String strM14169m;
        if (asvloffscreen == null || str == null || str2 == null) {
            return;
        }
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            int i11 = asvloffscreen.m_PixelFormat;
            if (i11 == 261) {
                StringBuilder sbM170v = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v, File.separator, str2, "_");
                sbM170v.append(asvloffscreen.m_Width * 2);
                sbM170v.append("x");
                sbM170v.append(asvloffscreen.m_Height);
                sbM170v.append("_");
                sbM170v.append(asvloffscreen.m_Width);
                sbM170v.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v, asvloffscreen.m_Height, ".RGB565");
            } else if (i11 == 513 || i11 == 516) {
                StringBuilder sbM170v2 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v2, File.separator, str2, "_");
                sbM170v2.append(asvloffscreen.m_Width * 3);
                sbM170v2.append("x");
                sbM170v2.append(asvloffscreen.m_Height);
                sbM170v2.append("_");
                sbM170v2.append(asvloffscreen.m_Width);
                sbM170v2.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v2, asvloffscreen.m_Height, ".RGB24");
            } else if (i11 == 1537) {
                StringBuilder sbM170v3 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v3, File.separator, str2, "_");
                sbM170v3.append(asvloffscreen.m_Width);
                sbM170v3.append("x");
                sbM170v3.append(asvloffscreen.m_Height);
                sbM170v3.append("_");
                sbM170v3.append(asvloffscreen.m_Pitch0);
                sbM170v3.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v3, asvloffscreen.m_Height, ".I420");
            } else if (i11 == 1793) {
                StringBuilder sbM170v4 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v4, File.separator, str2, "_");
                sbM170v4.append(asvloffscreen.m_Width);
                sbM170v4.append("x");
                sbM170v4.append(asvloffscreen.m_Height);
                sbM170v4.append("_");
                sbM170v4.append(asvloffscreen.m_Pitch0);
                sbM170v4.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v4, asvloffscreen.m_Height, ".GRAY");
            } else if (i11 == 3074) {
                StringBuilder sbM170v5 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v5, File.separator, str2, "_");
                sbM170v5.append(asvloffscreen.m_Width);
                sbM170v5.append("x");
                sbM170v5.append(asvloffscreen.m_Height);
                sbM170v5.append("_");
                sbM170v5.append(asvloffscreen.m_Pitch0);
                sbM170v5.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v5, asvloffscreen.m_Height, ".RAW");
            } else if (i11 == 2049) {
                StringBuilder sbM170v6 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v6, File.separator, str2, "_");
                sbM170v6.append(asvloffscreen.m_Width);
                sbM170v6.append("x");
                sbM170v6.append(asvloffscreen.m_Height);
                sbM170v6.append("_");
                sbM170v6.append(asvloffscreen.m_Pitch0);
                sbM170v6.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v6, asvloffscreen.m_Height, ".NV12");
            } else if (i11 == 2050) {
                StringBuilder sbM170v7 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v7, File.separator, str2, "_");
                sbM170v7.append(asvloffscreen.m_Width);
                sbM170v7.append("x");
                sbM170v7.append(asvloffscreen.m_Height);
                sbM170v7.append("_");
                sbM170v7.append(asvloffscreen.m_Pitch0);
                sbM170v7.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v7, asvloffscreen.m_Height, ".NV21");
            } else if (i11 == 3841 || i11 == 3842) {
                StringBuilder sbM170v8 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v8, File.separator, str2, "_");
                sbM170v8.append(asvloffscreen.m_Width);
                sbM170v8.append("x");
                sbM170v8.append(asvloffscreen.m_Height);
                sbM170v8.append("_");
                sbM170v8.append(asvloffscreen.m_Pitch0);
                sbM170v8.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v8, asvloffscreen.m_Height, ".P010");
            } else {
                switch (i11) {
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8 /* 769 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8A8 /* 770 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8 /* 771 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_A8R8G8B8 /* 772 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8A8 /* 773 */:
                        StringBuilder sbM170v9 = AbstractC0073a.m170v(str);
                        AbstractC10177l0.m19458x(sbM170v9, File.separator, str2, "_");
                        sbM170v9.append(asvloffscreen.m_Width * 4);
                        sbM170v9.append("x");
                        sbM170v9.append(asvloffscreen.m_Height);
                        sbM170v9.append("_");
                        sbM170v9.append(asvloffscreen.m_Width);
                        sbM170v9.append("x");
                        strM14169m = AbstractC6317a.m14169m(sbM170v9, asvloffscreen.m_Height, ".RGB32");
                        break;
                    default:
                        return;
                }
            }
            dumpAsvlscreen(asvloffscreen, strM14169m, z9);
        }
    }

    public static void dumpAsvlscreenWithoutExtraPitch(ASVLOFFSCREEN asvloffscreen, String str, String str2, boolean z9) {
        String strM14169m;
        if (asvloffscreen == null || str == null || str2 == null) {
            return;
        }
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            int i11 = asvloffscreen.m_PixelFormat;
            if (i11 == 261) {
                StringBuilder sbM170v = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v, File.separator, str2, "_");
                sbM170v.append(asvloffscreen.m_Width * 2);
                sbM170v.append("x");
                sbM170v.append(asvloffscreen.m_Height);
                sbM170v.append("_");
                sbM170v.append(asvloffscreen.m_Width);
                sbM170v.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v, asvloffscreen.m_Height, ".RGB565");
            } else if (i11 == 513 || i11 == 516) {
                StringBuilder sbM170v2 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v2, File.separator, str2, "_");
                sbM170v2.append(asvloffscreen.m_Width * 3);
                sbM170v2.append("x");
                sbM170v2.append(asvloffscreen.m_Height);
                sbM170v2.append("_");
                sbM170v2.append(asvloffscreen.m_Width);
                sbM170v2.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v2, asvloffscreen.m_Height, ".RGB24");
            } else if (i11 == 1537) {
                StringBuilder sbM170v3 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v3, File.separator, str2, "_");
                sbM170v3.append(asvloffscreen.m_Width);
                sbM170v3.append("x");
                sbM170v3.append(asvloffscreen.m_Height);
                sbM170v3.append("_");
                sbM170v3.append(asvloffscreen.m_Width);
                sbM170v3.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v3, asvloffscreen.m_Height, ".I420");
            } else if (i11 == 1793) {
                StringBuilder sbM170v4 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v4, File.separator, str2, "_");
                sbM170v4.append(asvloffscreen.m_Width);
                sbM170v4.append("x");
                sbM170v4.append(asvloffscreen.m_Height);
                sbM170v4.append("_");
                sbM170v4.append(asvloffscreen.m_Width);
                sbM170v4.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v4, asvloffscreen.m_Height, ".GRAY");
            } else if (i11 == 3074) {
                StringBuilder sbM170v5 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v5, File.separator, str2, "_");
                sbM170v5.append(asvloffscreen.m_Width);
                sbM170v5.append("x");
                sbM170v5.append(asvloffscreen.m_Height);
                sbM170v5.append("_");
                sbM170v5.append(asvloffscreen.m_Width * 2);
                sbM170v5.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v5, asvloffscreen.m_Height, ".RAW");
            } else if (i11 == 2049) {
                StringBuilder sbM170v6 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v6, File.separator, str2, "_");
                sbM170v6.append(asvloffscreen.m_Width);
                sbM170v6.append("x");
                sbM170v6.append(asvloffscreen.m_Height);
                sbM170v6.append("_");
                sbM170v6.append(asvloffscreen.m_Width);
                sbM170v6.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v6, asvloffscreen.m_Height, ".NV12");
            } else if (i11 == 2050) {
                StringBuilder sbM170v7 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v7, File.separator, str2, "_");
                sbM170v7.append(asvloffscreen.m_Width);
                sbM170v7.append("x");
                sbM170v7.append(asvloffscreen.m_Height);
                sbM170v7.append("_");
                sbM170v7.append(asvloffscreen.m_Width);
                sbM170v7.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v7, asvloffscreen.m_Height, ".NV21");
            } else if (i11 == 3841 || i11 == 3842) {
                StringBuilder sbM170v8 = AbstractC0073a.m170v(str);
                AbstractC10177l0.m19458x(sbM170v8, File.separator, str2, "_");
                sbM170v8.append(asvloffscreen.m_Width);
                sbM170v8.append("x");
                sbM170v8.append(asvloffscreen.m_Height);
                sbM170v8.append("_");
                sbM170v8.append(asvloffscreen.m_Width * 2);
                sbM170v8.append("x");
                strM14169m = AbstractC6317a.m14169m(sbM170v8, asvloffscreen.m_Height, ".P010");
            } else {
                switch (i11) {
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8 /* 769 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8A8 /* 770 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8 /* 771 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_A8R8G8B8 /* 772 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8A8 /* 773 */:
                        StringBuilder sbM170v9 = AbstractC0073a.m170v(str);
                        AbstractC10177l0.m19458x(sbM170v9, File.separator, str2, "_");
                        sbM170v9.append(asvloffscreen.m_Width * 4);
                        sbM170v9.append("x");
                        sbM170v9.append(asvloffscreen.m_Height);
                        sbM170v9.append("_");
                        sbM170v9.append(asvloffscreen.m_Width);
                        sbM170v9.append("x");
                        strM14169m = AbstractC6317a.m14169m(sbM170v9, asvloffscreen.m_Height, ".RGB32");
                        break;
                    default:
                        return;
                }
            }
            dumpAsvlscreenWithoutExtraPitch(asvloffscreen, strM14169m, z9);
        }
    }

    public static ArrayList<String> getInfoFromAsvlName(String str) {
        File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name = name.substring(0, iLastIndexOf);
        }
        Matcher matcher = Pattern.compile("\\d+(?:\\.\\d+)?").matcher(name);
        ArrayList<String> arrayList = new ArrayList<>();
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public static void readAsvlscreenFromFile(String str, ASVLOFFSCREEN asvloffscreen) {
        File file = new File(str);
        if (!file.exists() || file.isDirectory() || asvloffscreen == null) {
            return;
        }
        try {
            byte[] allBytes = Files.readAllBytes(file.toPath());
            int i11 = asvloffscreen.m_PixelFormat;
            if (i11 != 261 && i11 != 513 && i11 != 516) {
                if (i11 == 1537) {
                    int i12 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                    asvloffscreen.m_Plane0 = Arrays.copyOfRange(allBytes, 0, i12);
                    int i13 = (i12 / 4) + i12;
                    asvloffscreen.m_Plane1 = Arrays.copyOfRange(allBytes, i12, i13);
                    asvloffscreen.m_Plane2 = Arrays.copyOfRange(allBytes, i13, (i12 * 3) / 2);
                    return;
                }
                if (i11 != 1793 && i11 != 3074) {
                    if (i11 != 2049 && i11 != 2050 && i11 != 3841 && i11 != 3842) {
                        switch (i11) {
                        }
                        return;
                    }
                    int i14 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                    asvloffscreen.m_Plane0 = Arrays.copyOfRange(allBytes, 0, i14);
                    asvloffscreen.m_Plane1 = Arrays.copyOfRange(allBytes, i14, (i14 * 3) / 2);
                    return;
                }
            }
            asvloffscreen.m_Plane0 = allBytes;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void readAsvlscreenFromFile2(String str, ASVLOFFSCREEN asvloffscreen) {
        File file = new File(str);
        if (!file.exists() || file.isDirectory() || asvloffscreen == null) {
            return;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            int i11 = asvloffscreen.m_PixelFormat;
            if (i11 != 261 && i11 != 513 && i11 != 516) {
                if (i11 == 1537) {
                    int i12 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                    byte[] bArr = new byte[i12];
                    randomAccessFile.seek(0L);
                    randomAccessFile.readFully(bArr);
                    asvloffscreen.m_Plane0 = bArr;
                    byte[] bArr2 = new byte[i12 / 4];
                    randomAccessFile.seek(i12);
                    randomAccessFile.readFully(bArr2);
                    asvloffscreen.m_Plane1 = bArr2;
                    byte[] bArr3 = new byte[i12 / 4];
                    randomAccessFile.seek(i12 + (i12 / 4));
                    randomAccessFile.readFully(bArr3);
                    asvloffscreen.m_Plane2 = bArr3;
                    return;
                }
                if (i11 != 1793 && i11 != 3074) {
                    if (i11 != 2049 && i11 != 2050 && i11 != 3841 && i11 != 3842) {
                        switch (i11) {
                        }
                        return;
                    }
                    int i13 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                    byte[] bArr4 = new byte[i13];
                    randomAccessFile.seek(0L);
                    randomAccessFile.readFully(bArr4);
                    asvloffscreen.m_Plane0 = bArr4;
                    byte[] bArr5 = new byte[i13 / 2];
                    randomAccessFile.seek(i13);
                    randomAccessFile.readFully(bArr5);
                    asvloffscreen.m_Plane1 = bArr5;
                    return;
                }
            }
            byte[] bArr6 = new byte[asvloffscreen.m_Pitch0 * asvloffscreen.m_Height];
            randomAccessFile.seek(0L);
            randomAccessFile.readFully(bArr6);
            asvloffscreen.m_Plane0 = bArr6;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void readAsvlscreenFromHugeFile(String str, long j11, ASVLOFFSCREEN asvloffscreen) {
        File file = new File(str);
        if (file.exists() && !file.isDirectory() && asvloffscreen != null && 0 <= j11) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                int i11 = asvloffscreen.m_PixelFormat;
                if (i11 != 261 && i11 != 513 && i11 != 516) {
                    if (i11 == 1537) {
                        int i12 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                        int i13 = i12 / 4;
                        long j12 = j11 * ((long) ((i12 * 3) / 2));
                        byte[] bArr = new byte[i12];
                        randomAccessFile.seek(j12);
                        randomAccessFile.readFully(bArr);
                        asvloffscreen.m_Plane0 = bArr;
                        byte[] bArr2 = new byte[i13];
                        long j13 = j12 + ((long) i12);
                        randomAccessFile.seek(j13);
                        randomAccessFile.readFully(bArr2);
                        asvloffscreen.m_Plane1 = bArr2;
                        byte[] bArr3 = new byte[i13];
                        randomAccessFile.seek(j13 + ((long) i13));
                        randomAccessFile.readFully(bArr3);
                        asvloffscreen.m_Plane2 = bArr3;
                        return;
                    }
                    if (i11 != 1793 && i11 != 3074) {
                        if (i11 != 2049 && i11 != 2050 && i11 != 3841 && i11 != 3842) {
                            switch (i11) {
                            }
                            return;
                        }
                        int i14 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                        long j14 = j11 * ((long) ((i14 * 3) / 2));
                        byte[] bArr4 = new byte[i14];
                        randomAccessFile.seek(j14);
                        randomAccessFile.readFully(bArr4);
                        asvloffscreen.m_Plane0 = bArr4;
                        byte[] bArr5 = new byte[i14 / 2];
                        randomAccessFile.seek(j14 + ((long) i14));
                        randomAccessFile.readFully(bArr5);
                        asvloffscreen.m_Plane1 = bArr5;
                        return;
                    }
                }
                int i15 = asvloffscreen.m_Pitch0 * asvloffscreen.m_Height;
                long j15 = j11 * ((long) i15);
                byte[] bArr6 = new byte[i15];
                randomAccessFile.seek(j15);
                randomAccessFile.readFully(bArr6);
                asvloffscreen.m_Plane0 = bArr6;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void dumpAsvlscreen(ASVLOFFSCREEN asvloffscreen, String str, boolean z9) {
        if (asvloffscreen == null || str == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str), z9);
            int i11 = asvloffscreen.m_PixelFormat;
            int i12 = 0;
            if (i11 == 261) {
                byte[] bArr = new byte[asvloffscreen.m_Width * 2 * asvloffscreen.m_Height];
                while (i12 < asvloffscreen.m_Height) {
                    byte[] bArr2 = asvloffscreen.m_Plane0;
                    int i13 = asvloffscreen.m_Pitch0 * i12;
                    int i14 = asvloffscreen.m_Width;
                    System.arraycopy(bArr2, i13, bArr, i12 * i14 * 2, i14 * 2);
                    i12++;
                }
                fileOutputStream.write(bArr);
            } else if (i11 == 513 || i11 == 516) {
                byte[] bArr3 = new byte[asvloffscreen.m_Width * 3 * asvloffscreen.m_Height];
                while (i12 < asvloffscreen.m_Height) {
                    byte[] bArr4 = asvloffscreen.m_Plane0;
                    int i15 = asvloffscreen.m_Pitch0 * i12;
                    int i16 = asvloffscreen.m_Width;
                    System.arraycopy(bArr4, i15, bArr3, i12 * i16 * 3, i16 * 3);
                    i12++;
                }
                fileOutputStream.write(bArr3);
            } else if (i11 == 1537) {
                fileOutputStream.write(asvloffscreen.m_Plane0);
                fileOutputStream.write(asvloffscreen.m_Plane1);
                fileOutputStream.write(asvloffscreen.m_Plane2);
            } else if (i11 == 1793 || i11 == 3074) {
                fileOutputStream.write(asvloffscreen.m_Plane0);
            } else if (i11 != 2049 && i11 != 2050 && i11 != 3841 && i11 != 3842) {
                switch (i11) {
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8 /* 769 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8A8 /* 770 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8 /* 771 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_A8R8G8B8 /* 772 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8A8 /* 773 */:
                        byte[] bArr5 = new byte[asvloffscreen.m_Width * 4 * asvloffscreen.m_Height];
                        while (i12 < asvloffscreen.m_Height) {
                            byte[] bArr6 = asvloffscreen.m_Plane0;
                            int i17 = asvloffscreen.m_Pitch0 * i12;
                            int i18 = asvloffscreen.m_Width;
                            System.arraycopy(bArr6, i17, bArr5, i12 * i18 * 4, i18 * 4);
                            i12++;
                        }
                        fileOutputStream.write(bArr5);
                        break;
                    default:
                        return;
                }
            } else {
                fileOutputStream.write(asvloffscreen.m_Plane0);
                fileOutputStream.write(asvloffscreen.m_Plane1);
            }
            fileOutputStream.close();
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static void dumpAsvlscreenWithoutExtraPitch(ASVLOFFSCREEN asvloffscreen, String str, boolean z9) {
        if (asvloffscreen == null || str == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str), z9);
            int i11 = asvloffscreen.m_PixelFormat;
            int i12 = 0;
            if (i11 == 261) {
                int i13 = asvloffscreen.m_Width * 2;
                byte[] bArr = new byte[asvloffscreen.m_Height * i13];
                while (i12 < asvloffscreen.m_Height) {
                    System.arraycopy(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i12, bArr, i12 * i13, i13);
                    i12++;
                }
                fileOutputStream.write(bArr);
            } else if (i11 == 513 || i11 == 516) {
                int i14 = asvloffscreen.m_Width * 3;
                byte[] bArr2 = new byte[asvloffscreen.m_Height * i14];
                while (i12 < asvloffscreen.m_Height) {
                    System.arraycopy(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i12, bArr2, i12 * i14, i14);
                    i12++;
                }
                fileOutputStream.write(bArr2);
            } else if (i11 == 1537) {
                int i15 = asvloffscreen.m_Width;
                for (int i16 = 0; i16 < asvloffscreen.m_Height; i16++) {
                    fileOutputStream.write(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i16, i15);
                }
                for (int i17 = 0; i17 < asvloffscreen.m_Height / 2; i17++) {
                    fileOutputStream.write(asvloffscreen.m_Plane1, asvloffscreen.m_Pitch1 * i17, i15 / 2);
                }
                while (i12 < asvloffscreen.m_Height / 2) {
                    fileOutputStream.write(asvloffscreen.m_Plane2, asvloffscreen.m_Pitch2 * i12, i15 / 2);
                    i12++;
                }
            } else if (i11 == 1793) {
                int i18 = asvloffscreen.m_Width;
                while (i12 < asvloffscreen.m_Height) {
                    fileOutputStream.write(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i12, i18);
                    i12++;
                }
            } else if (i11 == 3074) {
                int i19 = asvloffscreen.m_Width * 2;
                while (i12 < asvloffscreen.m_Height) {
                    fileOutputStream.write(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i12, i19);
                    i12++;
                }
            } else if (i11 == 2049 || i11 == 2050) {
                int i21 = asvloffscreen.m_Width;
                for (int i22 = 0; i22 < asvloffscreen.m_Height; i22++) {
                    fileOutputStream.write(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i22, i21);
                }
                while (i12 < asvloffscreen.m_Height / 2) {
                    fileOutputStream.write(asvloffscreen.m_Plane1, asvloffscreen.m_Pitch1 * i12, i21);
                    i12++;
                }
            } else if (i11 != 3841 && i11 != 3842) {
                switch (i11) {
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8 /* 769 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_B8G8R8A8 /* 770 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8 /* 771 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_A8R8G8B8 /* 772 */:
                    case ASVLOFFSCREEN.ASVL_PAF_RGB32_R8G8B8A8 /* 773 */:
                        int i23 = asvloffscreen.m_Width * 4;
                        byte[] bArr3 = new byte[asvloffscreen.m_Height * i23];
                        while (i12 < asvloffscreen.m_Height) {
                            System.arraycopy(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i12, bArr3, i12 * i23, i23);
                            i12++;
                        }
                        fileOutputStream.write(bArr3);
                        break;
                    default:
                        return;
                }
            } else {
                int i24 = asvloffscreen.m_Width * 2;
                for (int i25 = 0; i25 < asvloffscreen.m_Height; i25++) {
                    fileOutputStream.write(asvloffscreen.m_Plane0, asvloffscreen.m_Pitch0 * i25, i24);
                }
                while (i12 < asvloffscreen.m_Height / 2) {
                    fileOutputStream.write(asvloffscreen.m_Plane1, asvloffscreen.m_Pitch1 * i12, i24);
                    i12++;
                }
            }
            fileOutputStream.close();
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
