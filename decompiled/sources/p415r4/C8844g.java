package p415r4;

import a20.C0071b;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.ResultCode;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11961z7;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: r4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8844g {

    /* JADX INFO: renamed from: S */
    public static final C8841d f36882S;

    /* JADX INFO: renamed from: T */
    public static final C8841d[][] f36883T;

    /* JADX INFO: renamed from: U */
    public static final C8841d[] f36884U;

    /* JADX INFO: renamed from: V */
    public static final HashMap[] f36885V;

    /* JADX INFO: renamed from: W */
    public static final HashMap[] f36886W;

    /* JADX INFO: renamed from: X */
    public static final HashSet f36887X;

    /* JADX INFO: renamed from: Y */
    public static final HashMap f36888Y;

    /* JADX INFO: renamed from: Z */
    public static final Charset f36889Z;

    /* JADX INFO: renamed from: a0 */
    public static final byte[] f36890a0;

    /* JADX INFO: renamed from: b0 */
    public static final byte[] f36891b0;

    /* JADX INFO: renamed from: c0 */
    public static final Pattern f36892c0;

    /* JADX INFO: renamed from: d0 */
    public static final Pattern f36893d0;

    /* JADX INFO: renamed from: e0 */
    public static final Pattern f36894e0;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f36904a;

    /* JADX INFO: renamed from: b */
    public int f36905b;

    /* JADX INFO: renamed from: c */
    public final HashMap[] f36906c;

    /* JADX INFO: renamed from: d */
    public final HashSet f36907d;

    /* JADX INFO: renamed from: e */
    public ByteOrder f36908e;

    /* JADX INFO: renamed from: f */
    public boolean f36909f;

    /* JADX INFO: renamed from: g */
    public boolean f36910g;

    /* JADX INFO: renamed from: h */
    public boolean f36911h;

    /* JADX INFO: renamed from: i */
    public int f36912i;

    /* JADX INFO: renamed from: j */
    public int f36913j;

    /* JADX INFO: renamed from: k */
    public byte[] f36914k;

    /* JADX INFO: renamed from: l */
    public int f36915l;

    /* JADX INFO: renamed from: m */
    public int f36916m;

    /* JADX INFO: renamed from: n */
    public int f36917n;

    /* JADX INFO: renamed from: o */
    public int f36918o;

    /* JADX INFO: renamed from: p */
    public int f36919p;

    /* JADX INFO: renamed from: q */
    public boolean f36920q;

    /* JADX INFO: renamed from: r */
    public static final boolean f36895r = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: s */
    public static final List f36896s = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: t */
    public static final List f36897t = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: u */
    public static final int[] f36898u = {8, 8, 8};

    /* JADX INFO: renamed from: v */
    public static final int[] f36899v = {8};

    /* JADX INFO: renamed from: w */
    public static final byte[] f36900w = {-1, -40, -1};

    /* JADX INFO: renamed from: x */
    public static final byte[] f36901x = {102, 116, 121, 112};

    /* JADX INFO: renamed from: y */
    public static final byte[] f36902y = {109, 105, 102, 49};

    /* JADX INFO: renamed from: z */
    public static final byte[] f36903z = {104, 101, 105, 99};

    /* JADX INFO: renamed from: A */
    public static final byte[] f36864A = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: B */
    public static final byte[] f36865B = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: C */
    public static final byte[] f36866C = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: D */
    public static final byte[] f36867D = {101, 88, 73, 102};

    /* JADX INFO: renamed from: E */
    public static final byte[] f36868E = {73, 72, 68, 82};

    /* JADX INFO: renamed from: F */
    public static final byte[] f36869F = {73, 69, 78, 68};

    /* JADX INFO: renamed from: G */
    public static final byte[] f36870G = {82, 73, 70, 70};

    /* JADX INFO: renamed from: H */
    public static final byte[] f36871H = {87, 69, 66, 80};

    /* JADX INFO: renamed from: I */
    public static final byte[] f36872I = {69, 88, 73, 70};

    /* JADX INFO: renamed from: J */
    public static final byte[] f36873J = {-99, 1, 42};

    /* JADX INFO: renamed from: K */
    public static final byte[] f36874K = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: L */
    public static final byte[] f36875L = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: M */
    public static final byte[] f36876M = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: N */
    public static final byte[] f36877N = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: O */
    public static final byte[] f36878O = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: P */
    public static final String[] f36879P = {"", "BYTE", ParameterTypeConst.TYPE_STRING, "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: Q */
    public static final int[] f36880Q = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: R */
    public static final byte[] f36881R = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C8841d[] c8841dArr = {new C8841d("NewSubfileType", 254, 4), new C8841d("SubfileType", ScoverState.TYPE_NFC_SMART_COVER, 4), new C8841d("ImageWidth", 256, 3, 4), new C8841d("ImageLength", 257, 3, 4), new C8841d("BitsPerSample", 258, 3), new C8841d("Compression", 259, 3), new C8841d("PhotometricInterpretation", 262, 3), new C8841d("ImageDescription", 270, 2), new C8841d("Make", 271, 2), new C8841d("Model", 272, 2), new C8841d("StripOffsets", 273, 3, 4), new C8841d("Orientation", 274, 3), new C8841d("SamplesPerPixel", 277, 3), new C8841d("RowsPerStrip", 278, 3, 4), new C8841d("StripByteCounts", 279, 3, 4), new C8841d("XResolution", 282, 5), new C8841d("YResolution", 283, 5), new C8841d("PlanarConfiguration", 284, 3), new C8841d("ResolutionUnit", 296, 3), new C8841d("TransferFunction", ResultCode.RESULT_TERMS_NOT_ACCEPTED, 3), new C8841d("Software", 305, 2), new C8841d("DateTime", 306, 2), new C8841d("Artist", 315, 2), new C8841d("WhitePoint", 318, 5), new C8841d("PrimaryChromaticities", 319, 5), new C8841d("SubIFDPointer", 330, 4), new C8841d("JPEGInterchangeFormat", ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8, 4), new C8841d("JPEGInterchangeFormatLength", 514, 4), new C8841d("YCbCrCoefficients", 529, 5), new C8841d("YCbCrSubSampling", 530, 3), new C8841d("YCbCrPositioning", 531, 3), new C8841d("ReferenceBlackWhite", 532, 5), new C8841d("Copyright", 33432, 2), new C8841d("ExifIFDPointer", 34665, 4), new C8841d("GPSInfoIFDPointer", 34853, 4), new C8841d("SensorTopBorder", 4, 4), new C8841d("SensorLeftBorder", 5, 4), new C8841d("SensorBottomBorder", 6, 4), new C8841d("SensorRightBorder", 7, 4), new C8841d("ISO", 23, 3), new C8841d("JpgFromRaw", 46, 7), new C8841d("Xmp", 700, 1)};
        C8841d[] c8841dArr2 = {new C8841d("ExposureTime", 33434, 5), new C8841d("FNumber", 33437, 5), new C8841d("ExposureProgram", 34850, 3), new C8841d("SpectralSensitivity", 34852, 2), new C8841d("PhotographicSensitivity", 34855, 3), new C8841d("OECF", 34856, 7), new C8841d("SensitivityType", 34864, 3), new C8841d("StandardOutputSensitivity", 34865, 4), new C8841d("RecommendedExposureIndex", 34866, 4), new C8841d("ISOSpeed", 34867, 4), new C8841d("ISOSpeedLatitudeyyy", 34868, 4), new C8841d("ISOSpeedLatitudezzz", 34869, 4), new C8841d("ExifVersion", 36864, 2), new C8841d("DateTimeOriginal", 36867, 2), new C8841d("DateTimeDigitized", 36868, 2), new C8841d("OffsetTime", 36880, 2), new C8841d("OffsetTimeOriginal", 36881, 2), new C8841d("OffsetTimeDigitized", 36882, 2), new C8841d("ComponentsConfiguration", 37121, 7), new C8841d("CompressedBitsPerPixel", 37122, 5), new C8841d("ShutterSpeedValue", 37377, 10), new C8841d("ApertureValue", 37378, 5), new C8841d("BrightnessValue", 37379, 10), new C8841d("ExposureBiasValue", 37380, 10), new C8841d("MaxApertureValue", 37381, 5), new C8841d("SubjectDistance", 37382, 5), new C8841d("MeteringMode", 37383, 3), new C8841d("LightSource", 37384, 3), new C8841d("Flash", 37385, 3), new C8841d("FocalLength", 37386, 5), new C8841d("SubjectArea", 37396, 3), new C8841d("MakerNote", 37500, 7), new C8841d("UserComment", 37510, 7), new C8841d("SubSecTime", 37520, 2), new C8841d("SubSecTimeOriginal", 37521, 2), new C8841d("SubSecTimeDigitized", 37522, 2), new C8841d("FlashpixVersion", 40960, 7), new C8841d("ColorSpace", 40961, 3), new C8841d("PixelXDimension", 40962, 3, 4), new C8841d("PixelYDimension", 40963, 3, 4), new C8841d("RelatedSoundFile", 40964, 2), new C8841d("InteroperabilityIFDPointer", 40965, 4), new C8841d("FlashEnergy", 41483, 5), new C8841d("SpatialFrequencyResponse", 41484, 7), new C8841d("FocalPlaneXResolution", 41486, 5), new C8841d("FocalPlaneYResolution", 41487, 5), new C8841d("FocalPlaneResolutionUnit", 41488, 3), new C8841d("SubjectLocation", 41492, 3), new C8841d("ExposureIndex", 41493, 5), new C8841d("SensingMethod", 41495, 3), new C8841d("FileSource", 41728, 7), new C8841d("SceneType", 41729, 7), new C8841d("CFAPattern", 41730, 7), new C8841d("CustomRendered", 41985, 3), new C8841d("ExposureMode", 41986, 3), new C8841d("WhiteBalance", 41987, 3), new C8841d("DigitalZoomRatio", 41988, 5), new C8841d("FocalLengthIn35mmFilm", 41989, 3), new C8841d("SceneCaptureType", 41990, 3), new C8841d("GainControl", 41991, 3), new C8841d("Contrast", 41992, 3), new C8841d("Saturation", 41993, 3), new C8841d("Sharpness", 41994, 3), new C8841d("DeviceSettingDescription", 41995, 7), new C8841d("SubjectDistanceRange", 41996, 3), new C8841d("ImageUniqueID", 42016, 2), new C8841d("CameraOwnerName", 42032, 2), new C8841d("BodySerialNumber", 42033, 2), new C8841d("LensSpecification", 42034, 5), new C8841d("LensMake", 42035, 2), new C8841d("LensModel", 42036, 2), new C8841d("Gamma", 42240, 5), new C8841d("DNGVersion", 50706, 1), new C8841d("DefaultCropSize", 50720, 3, 4)};
        C8841d[] c8841dArr3 = {new C8841d("GPSVersionID", 0, 1), new C8841d("GPSLatitudeRef", 1, 2), new C8841d("GPSLatitude", 2, 5, 10), new C8841d("GPSLongitudeRef", 3, 2), new C8841d("GPSLongitude", 4, 5, 10), new C8841d("GPSAltitudeRef", 5, 1), new C8841d("GPSAltitude", 6, 5), new C8841d("GPSTimeStamp", 7, 5), new C8841d("GPSSatellites", 8, 2), new C8841d("GPSStatus", 9, 2), new C8841d("GPSMeasureMode", 10, 2), new C8841d("GPSDOP", 11, 5), new C8841d("GPSSpeedRef", 12, 2), new C8841d("GPSSpeed", 13, 5), new C8841d("GPSTrackRef", 14, 2), new C8841d("GPSTrack", 15, 5), new C8841d("GPSImgDirectionRef", 16, 2), new C8841d("GPSImgDirection", 17, 5), new C8841d("GPSMapDatum", 18, 2), new C8841d("GPSDestLatitudeRef", 19, 2), new C8841d("GPSDestLatitude", 20, 5), new C8841d("GPSDestLongitudeRef", 21, 2), new C8841d("GPSDestLongitude", 22, 5), new C8841d("GPSDestBearingRef", 23, 2), new C8841d("GPSDestBearing", 24, 5), new C8841d("GPSDestDistanceRef", 25, 2), new C8841d("GPSDestDistance", 26, 5), new C8841d("GPSProcessingMethod", 27, 7), new C8841d("GPSAreaInformation", 28, 7), new C8841d("GPSDateStamp", 29, 2), new C8841d("GPSDifferential", 30, 3), new C8841d("GPSHPositioningError", 31, 5)};
        C8841d[] c8841dArr4 = {new C8841d("InteroperabilityIndex", 1, 2)};
        C8841d[] c8841dArr5 = {new C8841d("NewSubfileType", 254, 4), new C8841d("SubfileType", ScoverState.TYPE_NFC_SMART_COVER, 4), new C8841d("ThumbnailImageWidth", 256, 3, 4), new C8841d("ThumbnailImageLength", 257, 3, 4), new C8841d("BitsPerSample", 258, 3), new C8841d("Compression", 259, 3), new C8841d("PhotometricInterpretation", 262, 3), new C8841d("ImageDescription", 270, 2), new C8841d("Make", 271, 2), new C8841d("Model", 272, 2), new C8841d("StripOffsets", 273, 3, 4), new C8841d("ThumbnailOrientation", 274, 3), new C8841d("SamplesPerPixel", 277, 3), new C8841d("RowsPerStrip", 278, 3, 4), new C8841d("StripByteCounts", 279, 3, 4), new C8841d("XResolution", 282, 5), new C8841d("YResolution", 283, 5), new C8841d("PlanarConfiguration", 284, 3), new C8841d("ResolutionUnit", 296, 3), new C8841d("TransferFunction", ResultCode.RESULT_TERMS_NOT_ACCEPTED, 3), new C8841d("Software", 305, 2), new C8841d("DateTime", 306, 2), new C8841d("Artist", 315, 2), new C8841d("WhitePoint", 318, 5), new C8841d("PrimaryChromaticities", 319, 5), new C8841d("SubIFDPointer", 330, 4), new C8841d("JPEGInterchangeFormat", ASVLOFFSCREEN.ASVL_PAF_RGB24_B8G8R8, 4), new C8841d("JPEGInterchangeFormatLength", 514, 4), new C8841d("YCbCrCoefficients", 529, 5), new C8841d("YCbCrSubSampling", 530, 3), new C8841d("YCbCrPositioning", 531, 3), new C8841d("ReferenceBlackWhite", 532, 5), new C8841d("Copyright", 33432, 2), new C8841d("ExifIFDPointer", 34665, 4), new C8841d("GPSInfoIFDPointer", 34853, 4), new C8841d("DNGVersion", 50706, 1), new C8841d("DefaultCropSize", 50720, 3, 4)};
        f36882S = new C8841d("StripOffsets", 273, 3);
        f36883T = new C8841d[][]{c8841dArr, c8841dArr2, c8841dArr3, c8841dArr4, c8841dArr5, c8841dArr, new C8841d[]{new C8841d("ThumbnailImage", 256, 7), new C8841d("CameraSettingsIFDPointer", 8224, 4), new C8841d("ImageProcessingIFDPointer", 8256, 4)}, new C8841d[]{new C8841d("PreviewImageStart", 257, 4), new C8841d("PreviewImageLength", 258, 4)}, new C8841d[]{new C8841d("AspectFrame", 4371, 3)}, new C8841d[]{new C8841d("ColorSpace", 55, 3)}};
        f36884U = new C8841d[]{new C8841d("SubIFDPointer", 330, 4), new C8841d("ExifIFDPointer", 34665, 4), new C8841d("GPSInfoIFDPointer", 34853, 4), new C8841d("InteroperabilityIFDPointer", 40965, 4), new C8841d("CameraSettingsIFDPointer", 8224, 1), new C8841d("ImageProcessingIFDPointer", 8256, 1)};
        f36885V = new HashMap[10];
        f36886W = new HashMap[10];
        f36887X = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f36888Y = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f36889Z = charsetForName;
        f36890a0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f36891b0 = Constants.XMP_HEADER.getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i11 = 0;
        while (true) {
            C8841d[][] c8841dArr6 = f36883T;
            if (i11 >= c8841dArr6.length) {
                HashMap map = f36888Y;
                C8841d[] c8841dArr7 = f36884U;
                map.put(Integer.valueOf(c8841dArr7[0].f36858a), 5);
                map.put(Integer.valueOf(c8841dArr7[1].f36858a), 1);
                map.put(Integer.valueOf(c8841dArr7[2].f36858a), 2);
                map.put(Integer.valueOf(c8841dArr7[3].f36858a), 3);
                map.put(Integer.valueOf(c8841dArr7[4].f36858a), 7);
                map.put(Integer.valueOf(c8841dArr7[5].f36858a), 8);
                Pattern.compile(".*[1-9].*");
                f36892c0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f36893d0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f36894e0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f36885V[i11] = new HashMap();
            f36886W[i11] = new HashMap();
            for (C8841d c8841d : c8841dArr6[i11]) {
                f36885V[i11].put(Integer.valueOf(c8841d.f36858a), c8841d);
                f36886W[i11].put(c8841d.f36859b, c8841d);
            }
            i11++;
        }
    }

    public C8844g(FileDescriptor fileDescriptor) throws Throwable {
        boolean z9;
        C8841d[][] c8841dArr = f36883T;
        this.f36906c = new HashMap[c8841dArr.length];
        this.f36907d = new HashSet(c8841dArr.length);
        this.f36908e = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor == null) {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
        FileInputStream fileInputStream = null;
        try {
            AbstractC8845h.m18127c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            this.f36904a = fileDescriptor;
            try {
                fileDescriptor = AbstractC8845h.m18126b(fileDescriptor);
                z9 = true;
            } catch (Exception e2) {
                throw new IOException("Failed to duplicate file descriptor", e2);
            }
        } catch (Exception unused) {
            if (f36895r) {
                Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            }
            this.f36904a = null;
            z9 = false;
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream(fileDescriptor);
            try {
                m18116q(fileInputStream2);
                AbstractC11961z7.m21369c(fileInputStream2);
                if (z9) {
                    AbstractC11961z7.m21368b(fileDescriptor);
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                AbstractC11961z7.m21369c(fileInputStream);
                if (z9) {
                    AbstractC11961z7.m21368b(fileDescriptor);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18091b(C8839b c8839b, C0071b c0071b, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            if (c8839b.read(bArr3) != 4) {
                StringBuilder sb2 = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f36889Z;
                sb2.append(new String(bArr, charset));
                sb2.append(bArr2 == null ? "" : " or ".concat(new String(bArr2, charset)));
                throw new IOException(sb2.toString());
            }
            int i11 = c8839b.readInt();
            c0071b.write(bArr3);
            c0071b.m140d(i11);
            if (i11 % 2 == 1) {
                i11++;
            }
            AbstractC11961z7.m21372f(c8839b, c0071b, i11);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static Pair m18092n(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairM18092n = m18092n(strArrSplit[0]);
            if (((Integer) pairM18092n.first).intValue() == 2) {
                return pairM18092n;
            }
            for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                Pair pairM18092n2 = m18092n(strArrSplit[i11]);
                int iIntValue = (((Integer) pairM18092n2.first).equals(pairM18092n.first) || ((Integer) pairM18092n2.second).equals(pairM18092n.first)) ? ((Integer) pairM18092n.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairM18092n.second).intValue() == -1 || !(((Integer) pairM18092n2.first).equals(pairM18092n.second) || ((Integer) pairM18092n2.second).equals(pairM18092n.second))) ? -1 : ((Integer) pairM18092n.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairM18092n = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairM18092n = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairM18092n;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j11 = Long.parseLong(str);
                    if (j11 < 0 || j11 > 65535) {
                        return j11 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j12 = (long) Double.parseDouble(strArrSplit2[0]);
                long j13 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j12 >= 0 && j13 >= 0) {
                    if (j12 <= 2147483647L && j13 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    /* JADX INFO: renamed from: t */
    public static ByteOrder m18093t(C8839b c8839b) throws IOException {
        short s5 = c8839b.readShort();
        boolean z9 = f36895r;
        if (s5 == 18761) {
            if (z9) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s5 == 19789) {
            if (z9) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s5));
    }

    /* JADX INFO: renamed from: A */
    public final void m18094A(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        if (f36895r) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        C8839b c8839b = new C8839b(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        C0071b c0071b = new C0071b(bufferedOutputStream, byteOrder);
        byte[] bArr = f36866C;
        AbstractC11961z7.m21372f(c8839b, c0071b, bArr.length);
        int i11 = this.f36916m;
        if (i11 == 0) {
            int i12 = c8839b.readInt();
            c0071b.m140d(i12);
            AbstractC11961z7.m21372f(c8839b, c0071b, i12 + 8);
        } else {
            AbstractC11961z7.m21372f(c8839b, c0071b, (i11 - bArr.length) - 8);
            c8839b.m18079a(c8839b.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                C0071b c0071b2 = new C0071b(byteArrayOutputStream2, byteOrder);
                m18101H(c0071b2);
                byte[] byteArray = ((ByteArrayOutputStream) ((OutputStream) c0071b2.f157b)).toByteArray();
                c0071b.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                c0071b.m140d((int) crc32.getValue());
                AbstractC11961z7.m21369c(byteArrayOutputStream2);
                AbstractC11961z7.m21371e(c8839b, c0071b);
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                AbstractC11961z7.m21369c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: B */
    public final void m18095B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z9;
        ByteArrayOutputStream byteArrayOutputStream;
        if (f36895r) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C8839b c8839b = new C8839b(bufferedInputStream, byteOrder);
        C0071b c0071b = new C0071b(bufferedOutputStream, byteOrder);
        ?? r5 = f36870G;
        AbstractC11961z7.m21372f(c8839b, c0071b, r5.length);
        byte[] bArr = f36871H;
        c8839b.m18079a(bArr.length + 4);
        ?? r11 = 0;
        r11 = 0;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    C0071b c0071b2 = new C0071b(byteArrayOutputStream2, byteOrder);
                    int i15 = this.f36916m;
                    try {
                        try {
                            if (i15 == 0) {
                                byte[] bArr2 = new byte[4];
                                if (c8839b.read(bArr2) != 4) {
                                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                                }
                                byte[] bArr3 = f36874K;
                                boolean zEquals = Arrays.equals(bArr2, bArr3);
                                byte[] bArr4 = f36876M;
                                byte[] bArr5 = f36875L;
                                if (!zEquals) {
                                    if (Arrays.equals(bArr2, bArr4) || Arrays.equals(bArr2, bArr5)) {
                                        int i16 = c8839b.readInt();
                                        int i17 = i16 % 2 == 1 ? i16 + 1 : i16;
                                        byte[] bArr6 = new byte[3];
                                        boolean zEquals2 = Arrays.equals(bArr2, bArr4);
                                        boolean z11 = true;
                                        byte[] bArr7 = f36873J;
                                        if (zEquals2) {
                                            c8839b.read(bArr6);
                                            byte[] bArr8 = new byte[3];
                                            int i18 = i17;
                                            if (c8839b.read(bArr8) != 3 || !Arrays.equals(bArr7, bArr8)) {
                                                throw new IOException("Encountered error while checking VP8 signature");
                                            }
                                            i12 = c8839b.readInt();
                                            i13 = (i12 << 18) >> 18;
                                            i11 = i18 - 10;
                                            i14 = (i12 << 2) >> 18;
                                            z9 = false;
                                        } else {
                                            int i19 = i17;
                                            if (!Arrays.equals(bArr2, bArr5)) {
                                                i11 = i19;
                                                i12 = 0;
                                                i13 = 0;
                                                i14 = 0;
                                                z9 = false;
                                            } else {
                                                if (c8839b.readByte() != 47) {
                                                    throw new IOException("Encountered error while checking VP8L signature");
                                                }
                                                i12 = c8839b.readInt();
                                                int i21 = (i12 & SpenPageDoc.FIND_TYPE_ALL) + 1;
                                                int i22 = ((268419072 & i12) >>> 14) + 1;
                                                if ((i12 & 268435456) == 0) {
                                                    z11 = false;
                                                }
                                                i13 = i21;
                                                i11 = i19 - 5;
                                                i14 = i22;
                                                z9 = z11;
                                            }
                                        }
                                        c0071b2.write(bArr3);
                                        c0071b2.m140d(10);
                                        byte[] bArr9 = new byte[10];
                                        if (z9) {
                                            bArr9[0] = (byte) (bArr9[0] | 16);
                                        }
                                        bArr9[0] = (byte) (bArr9[0] | 8);
                                        int i23 = i13 - 1;
                                        byteArrayOutputStream = byteArrayOutputStream2;
                                        int i24 = i14 - 1;
                                        try {
                                            bArr9[4] = (byte) i23;
                                            bArr9[5] = (byte) (i23 >> 8);
                                            bArr9[6] = (byte) (i23 >> 16);
                                            bArr9[7] = (byte) i24;
                                            bArr9[8] = (byte) (i24 >> 8);
                                            bArr9[9] = (byte) (i24 >> 16);
                                            c0071b2.write(bArr9);
                                            c0071b2.write(bArr2);
                                            c0071b2.m140d(i16);
                                            try {
                                                if (Arrays.equals(bArr2, bArr4)) {
                                                    c0071b2.write(bArr6);
                                                    c0071b2.write(bArr7);
                                                    c0071b2.m140d(i12);
                                                } else {
                                                    if (Arrays.equals(bArr2, bArr5)) {
                                                        c0071b2.write(47);
                                                        c0071b2.m140d(i12);
                                                    }
                                                    AbstractC11961z7.m21372f(c8839b, c0071b2, i11);
                                                    m18101H(c0071b2);
                                                }
                                                AbstractC11961z7.m21372f(c8839b, c0071b2, i11);
                                                m18101H(c0071b2);
                                            } catch (Exception e2) {
                                                e = e2;
                                                r11 = byteArrayOutputStream;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r11 = byteArrayOutputStream;
                                                AbstractC11961z7.m21369c(r11);
                                                throw th;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            r5 = byteArrayOutputStream;
                                            r11 = r5;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r5 = byteArrayOutputStream;
                                            r11 = r5;
                                            AbstractC11961z7.m21369c(r11);
                                            throw th;
                                        }
                                    }
                                    AbstractC11961z7.m21371e(c8839b, c0071b2);
                                    c0071b.m140d(byteArrayOutputStream.size() + bArr.length);
                                    c0071b.write(bArr);
                                    ByteArrayOutputStream byteArrayOutputStream3 = byteArrayOutputStream;
                                    byteArrayOutputStream3.writeTo(c0071b);
                                    AbstractC11961z7.m21369c(byteArrayOutputStream3);
                                }
                                int i25 = c8839b.readInt();
                                byte[] bArr10 = new byte[i25 % 2 == 1 ? i25 + 1 : i25];
                                c8839b.read(bArr10);
                                byte b9 = (byte) (bArr10[0] | 8);
                                bArr10[0] = b9;
                                boolean z12 = ((b9 >> 1) & 1) == 1;
                                c0071b2.write(bArr3);
                                c0071b2.m140d(i25);
                                c0071b2.write(bArr10);
                                if (z12) {
                                    m18091b(c8839b, c0071b2, f36877N, null);
                                    while (true) {
                                        byte[] bArr11 = new byte[4];
                                        bufferedInputStream.read(bArr11);
                                        if (!Arrays.equals(bArr11, f36878O)) {
                                            break;
                                        }
                                        int i26 = c8839b.readInt();
                                        c0071b2.write(bArr11);
                                        c0071b2.m140d(i26);
                                        if (i26 % 2 == 1) {
                                            i26++;
                                        }
                                        AbstractC11961z7.m21372f(c8839b, c0071b2, i26);
                                    }
                                    m18101H(c0071b2);
                                } else {
                                    m18091b(c8839b, c0071b2, bArr4, bArr5);
                                    m18101H(c0071b2);
                                }
                                r11 = r5;
                                throw new IOException("Failed to save WebP file", e);
                            }
                            AbstractC11961z7.m21372f(c8839b, c0071b2, (i15 - ((r5.length + 4) + bArr.length)) - 8);
                            c8839b.m18079a(4);
                            int i27 = c8839b.readInt();
                            if (i27 % 2 != 0) {
                                i27++;
                            }
                            c8839b.m18079a(i27);
                            m18101H(c0071b2);
                            byteArrayOutputStream = byteArrayOutputStream2;
                            AbstractC11961z7.m21371e(c8839b, c0071b2);
                            c0071b.m140d(byteArrayOutputStream.size() + bArr.length);
                            c0071b.write(bArr);
                            ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
                            byteArrayOutputStream4.writeTo(c0071b);
                            AbstractC11961z7.m21369c(byteArrayOutputStream4);
                        } catch (Exception e12) {
                            e = e12;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        r11 = byteArrayOutputStream2;
                    } catch (Throwable th5) {
                        th = th5;
                        r11 = byteArrayOutputStream2;
                    }
                } catch (Exception e14) {
                    e = e14;
                    r5 = byteArrayOutputStream2;
                } catch (Throwable th6) {
                    th = th6;
                    r5 = byteArrayOutputStream2;
                }
            } catch (Exception e15) {
                e = e15;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f0 A[LOOP:5: B:101:0x02ed->B:103:0x02f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0311 A[LOOP:6: B:105:0x030f->B:106:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x0326  */
    /* JADX WARN: Code duplicated, block: B:111:0x0338 A[LOOP:7: B:109:0x0335->B:111:0x0338, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x036a  */
    /* JADX WARN: Code duplicated, block: B:117:0x037d A[LOOP:8: B:115:0x037a->B:117:0x037d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0394  */
    /* JADX WARN: Code duplicated, block: B:122:0x03a7 A[LOOP:9: B:120:0x03a4->B:122:0x03a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x03be  */
    /* JADX WARN: Code duplicated, block: B:125:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x0402 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0206 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0208  */
    /* JADX WARN: Code duplicated, block: B:82:0x020f  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a A[LOOP:1: B:83:0x0217->B:85:0x021a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x023a A[LOOP:2: B:87:0x0238->B:88:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Code duplicated, block: B:93:0x026e A[LOOP:3: B:91:0x026b->B:93:0x026e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x02b8 A[LOOP:4: B:95:0x02b6->B:96:0x02b8, LOOP_END] */
    /* JADX INFO: renamed from: C */
    public final void m18096C(String str, String str2) {
        C8841d c8841d;
        int[] iArr;
        int i11;
        String str3;
        int i12;
        C8840c c8840c;
        int i13;
        boolean z9;
        String[] strArrSplit;
        int[] iArr2;
        int i14;
        String[] strArrSplit2;
        long[] jArr;
        int i15;
        String[] strArrSplit3;
        C8842e[] c8842eArr;
        int i16;
        boolean z11;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i17;
        ByteBuffer byteBufferWrap;
        int i18;
        String[] strArrSplit5;
        int length2;
        C8842e[] c8842eArr2;
        int i19;
        C8842e[] c8842eArr3;
        ByteBuffer byteBufferWrap2;
        int i21;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i22;
        ByteBuffer byteBufferWrap3;
        int i23;
        String str4 = str;
        String strReplaceAll = str2;
        String str5 = "ExifInterface";
        if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
            boolean zFind = f36893d0.matcher(strReplaceAll).find();
            boolean zFind2 = f36894e0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        boolean zEquals = "ISOSpeedRatings".equals(str4);
        boolean z12 = f36895r;
        if (zEquals) {
            if (z12) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i24 = 2;
        int i25 = 1;
        if (strReplaceAll != null && f36887X.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f36892c0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/10000";
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i26 = 0;
        while (i26 < f36883T.length) {
            if ((i26 != 4 || this.f36909f) && (c8841d = (C8841d) f36886W[i26].get(str4)) != null) {
                int i27 = c8841d.f36861d;
                int i28 = c8841d.f36860c;
                HashMap[] mapArr = this.f36906c;
                if (strReplaceAll != null) {
                    Pair pairM18092n = m18092n(strReplaceAll);
                    if (i28 == ((Integer) pairM18092n.first).intValue() || i28 == ((Integer) pairM18092n.second).intValue()) {
                        i27 = i28;
                        iArr = f36880Q;
                        switch (i27) {
                            case 1:
                                i11 = i26;
                                str3 = str5;
                                HashMap map = mapArr[i11];
                                i12 = i25;
                                if (strReplaceAll.length() == i12 || strReplaceAll.charAt(0) < '0' || strReplaceAll.charAt(0) > '1') {
                                    byte[] bytes = strReplaceAll.getBytes(f36889Z);
                                    c8840c = new C8840c(i12, bytes.length, bytes);
                                } else {
                                    byte[] bArr = new byte[i12];
                                    bArr[0] = (byte) (strReplaceAll.charAt(0) - '0');
                                    c8840c = new C8840c(i12, i12, bArr);
                                }
                                map.put(str4, c8840c);
                                break;
                            case 2:
                            case 7:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                mapArr[i11].put(str4, C8840c.m18080a(strReplaceAll));
                                i12 = i13;
                                break;
                            case 3:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i14 < strArrSplit.length) {
                                    iArr2[i14] = Integer.parseInt(strArrSplit[i14]);
                                }
                                mapArr[i11].put(str4, C8840c.m18085f(iArr2, this.f36908e));
                                i12 = i13;
                                break;
                            case 4:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i15 < strArrSplit2.length) {
                                    jArr[i15] = Long.parseLong(strArrSplit2[i15]);
                                }
                                mapArr[i11].put(str4, C8840c.m18082c(jArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 5:
                                i11 = i26;
                                i13 = i25;
                                z9 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c8842eArr = new C8842e[strArrSplit3.length];
                                i16 = 0;
                                while (i16 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i16].split("/", -1);
                                    int i29 = i16;
                                    c8842eArr[i29] = new C8842e((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i13]));
                                    i16 = i29 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i11].put(str4, C8840c.m18083d(c8842eArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    AbstractC10177l0.m19454t(i27, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i11 = i26;
                                i13 = i25;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i17 < strArrSplit4.length) {
                                    iArr3[i17] = Integer.parseInt(strArrSplit4[i17]);
                                }
                                HashMap map2 = mapArr[i11];
                                ByteOrder byteOrder = this.f36908e;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i18 < length) {
                                    byteBufferWrap.putInt(iArr3[i18]);
                                }
                                map2.put(str4, new C8840c(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 10:
                                i11 = i26;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                c8842eArr2 = new C8842e[length2];
                                i19 = 0;
                                while (i19 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i19].split("/", -1);
                                    int i31 = i25;
                                    C8842e[] c8842eArr4 = c8842eArr2;
                                    c8842eArr4[i19] = new C8842e((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[i31]));
                                    i19++;
                                    iArr = iArr;
                                    i25 = i31;
                                    c8842eArr2 = c8842eArr4;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr4 = iArr;
                                i13 = i25;
                                c8842eArr3 = c8842eArr2;
                                HashMap map3 = mapArr[i11];
                                ByteOrder byteOrder2 = this.f36908e;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr4[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                while (i21 < length2) {
                                    C8842e c8842e = c8842eArr3[i21];
                                    byteBufferWrap2.putInt((int) c8842e.f36862a);
                                    byteBufferWrap2.putInt((int) c8842e.f36863b);
                                }
                                map3.put(str4, new C8840c(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i22 < strArrSplit6.length) {
                                    dArr[i22] = Double.parseDouble(strArrSplit6[i22]);
                                }
                                HashMap map4 = mapArr[i26];
                                ByteOrder byteOrder3 = this.f36908e;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                i23 = 0;
                                while (i23 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i23]);
                                    i23++;
                                    i26 = i26;
                                }
                                i11 = i26;
                                map4.put(str4, new C8840c(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i12 = i25;
                                break;
                        }
                    } else if (i27 != -1 && (i27 == ((Integer) pairM18092n.first).intValue() || i27 == ((Integer) pairM18092n.second).intValue())) {
                        iArr = f36880Q;
                        switch (i27) {
                            case 1:
                                i11 = i26;
                                str3 = str5;
                                HashMap map5 = mapArr[i11];
                                i12 = i25;
                                if (strReplaceAll.length() == i12) {
                                    break;
                                }
                                byte[] bytes2 = strReplaceAll.getBytes(f36889Z);
                                c8840c = new C8840c(i12, bytes2.length, bytes2);
                                map5.put(str4, c8840c);
                                break;
                            case 2:
                            case 7:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                mapArr[i11].put(str4, C8840c.m18080a(strReplaceAll));
                                i12 = i13;
                                break;
                            case 3:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i14 = 0; i14 < strArrSplit.length; i14++) {
                                    iArr2[i14] = Integer.parseInt(strArrSplit[i14]);
                                }
                                mapArr[i11].put(str4, C8840c.m18085f(iArr2, this.f36908e));
                                i12 = i13;
                                break;
                            case 4:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i15 = 0; i15 < strArrSplit2.length; i15++) {
                                    jArr[i15] = Long.parseLong(strArrSplit2[i15]);
                                }
                                mapArr[i11].put(str4, C8840c.m18082c(jArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 5:
                                i11 = i26;
                                i13 = i25;
                                z9 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c8842eArr = new C8842e[strArrSplit3.length];
                                i16 = 0;
                                while (i16 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i16].split("/", -1);
                                    int i210 = i16;
                                    c8842eArr[i210] = new C8842e((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[i13]));
                                    i16 = i210 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i11].put(str4, C8840c.m18083d(c8842eArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    AbstractC10177l0.m19454t(i27, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i11 = i26;
                                i13 = i25;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i17 = 0; i17 < strArrSplit4.length; i17++) {
                                    iArr3[i17] = Integer.parseInt(strArrSplit4[i17]);
                                }
                                HashMap map6 = mapArr[i11];
                                ByteOrder byteOrder4 = this.f36908e;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder4);
                                for (i18 = 0; i18 < length; i18++) {
                                    byteBufferWrap.putInt(iArr3[i18]);
                                }
                                map6.put(str4, new C8840c(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 10:
                                i11 = i26;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                c8842eArr2 = new C8842e[length2];
                                i19 = 0;
                                while (i19 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i19].split("/", -1);
                                    int i32 = i25;
                                    C8842e[] c8842eArr5 = c8842eArr2;
                                    c8842eArr5[i19] = new C8842e((long) Double.parseDouble(strArrSplit10[0]), (long) Double.parseDouble(strArrSplit10[i32]));
                                    i19++;
                                    iArr = iArr;
                                    i25 = i32;
                                    c8842eArr2 = c8842eArr5;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr5 = iArr;
                                i13 = i25;
                                c8842eArr3 = c8842eArr2;
                                HashMap map7 = mapArr[i11];
                                ByteOrder byteOrder5 = this.f36908e;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr5[10] * length2]);
                                byteBufferWrap2.order(byteOrder5);
                                for (i21 = 0; i21 < length2; i21++) {
                                    C8842e c8842e2 = c8842eArr3[i21];
                                    byteBufferWrap2.putInt((int) c8842e2.f36862a);
                                    byteBufferWrap2.putInt((int) c8842e2.f36863b);
                                }
                                map7.put(str4, new C8840c(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i22 = 0; i22 < strArrSplit6.length; i22++) {
                                    dArr[i22] = Double.parseDouble(strArrSplit6[i22]);
                                }
                                HashMap map8 = mapArr[i26];
                                ByteOrder byteOrder6 = this.f36908e;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                i23 = 0;
                                while (i23 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i23]);
                                    i23++;
                                    i26 = i26;
                                }
                                i11 = i26;
                                map8.put(str4, new C8840c(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i12 = i25;
                                break;
                        }
                    } else if (i28 == i25 || i28 == 7 || i28 == i24) {
                        i27 = i28;
                        iArr = f36880Q;
                        switch (i27) {
                            case 1:
                                i11 = i26;
                                str3 = str5;
                                HashMap map9 = mapArr[i11];
                                i12 = i25;
                                if (strReplaceAll.length() == i12) {
                                    break;
                                }
                                byte[] bytes3 = strReplaceAll.getBytes(f36889Z);
                                c8840c = new C8840c(i12, bytes3.length, bytes3);
                                map9.put(str4, c8840c);
                                break;
                            case 2:
                            case 7:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                mapArr[i11].put(str4, C8840c.m18080a(strReplaceAll));
                                i12 = i13;
                                break;
                            case 3:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i14 < strArrSplit.length) {
                                    iArr2[i14] = Integer.parseInt(strArrSplit[i14]);
                                }
                                mapArr[i11].put(str4, C8840c.m18085f(iArr2, this.f36908e));
                                i12 = i13;
                                break;
                            case 4:
                                i11 = i26;
                                str3 = str5;
                                i13 = i25;
                                z9 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i15 < strArrSplit2.length) {
                                    jArr[i15] = Long.parseLong(strArrSplit2[i15]);
                                }
                                mapArr[i11].put(str4, C8840c.m18082c(jArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 5:
                                i11 = i26;
                                i13 = i25;
                                z9 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c8842eArr = new C8842e[strArrSplit3.length];
                                i16 = 0;
                                while (i16 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i16].split("/", -1);
                                    int i211 = i16;
                                    c8842eArr[i211] = new C8842e((long) Double.parseDouble(strArrSplit11[0]), (long) Double.parseDouble(strArrSplit11[i13]));
                                    i16 = i211 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i11].put(str4, C8840c.m18083d(c8842eArr, this.f36908e));
                                i12 = i13;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    AbstractC10177l0.m19454t(i27, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i11 = i26;
                                i13 = i25;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i17 < strArrSplit4.length) {
                                    iArr3[i17] = Integer.parseInt(strArrSplit4[i17]);
                                }
                                HashMap map10 = mapArr[i11];
                                ByteOrder byteOrder7 = this.f36908e;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder7);
                                while (i18 < length) {
                                    byteBufferWrap.putInt(iArr3[i18]);
                                }
                                map10.put(str4, new C8840c(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 10:
                                i11 = i26;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                c8842eArr2 = new C8842e[length2];
                                i19 = 0;
                                while (i19 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i19].split("/", -1);
                                    int i33 = i25;
                                    C8842e[] c8842eArr6 = c8842eArr2;
                                    c8842eArr6[i19] = new C8842e((long) Double.parseDouble(strArrSplit12[0]), (long) Double.parseDouble(strArrSplit12[i33]));
                                    i19++;
                                    iArr = iArr;
                                    i25 = i33;
                                    c8842eArr2 = c8842eArr6;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr6 = iArr;
                                i13 = i25;
                                c8842eArr3 = c8842eArr2;
                                HashMap map11 = mapArr[i11];
                                ByteOrder byteOrder8 = this.f36908e;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr6[10] * length2]);
                                byteBufferWrap2.order(byteOrder8);
                                while (i21 < length2) {
                                    C8842e c8842e3 = c8842eArr3[i21];
                                    byteBufferWrap2.putInt((int) c8842e3.f36862a);
                                    byteBufferWrap2.putInt((int) c8842e3.f36863b);
                                }
                                map11.put(str4, new C8840c(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i12 = i13;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i22 < strArrSplit6.length) {
                                    dArr[i22] = Double.parseDouble(strArrSplit6[i22]);
                                }
                                HashMap map12 = mapArr[i26];
                                ByteOrder byteOrder9 = this.f36908e;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder9);
                                i23 = 0;
                                while (i23 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i23]);
                                    i23++;
                                    i26 = i26;
                                }
                                i11 = i26;
                                map12.put(str4, new C8840c(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i12 = i25;
                                break;
                        }
                    } else if (z12) {
                        StringBuilder sbM8501r = AbstractC2834b.m8501r("Given tag (", str4, ") value didn't match with one of expected formats: ");
                        String[] strArr = f36879P;
                        sbM8501r.append(strArr[i28]);
                        sbM8501r.append(i27 == -1 ? "" : ArcCommonLog.TAG_COMMA + strArr[i27]);
                        sbM8501r.append(" (guess: ");
                        sbM8501r.append(strArr[((Integer) pairM18092n.first).intValue()]);
                        sbM8501r.append(((Integer) pairM18092n.second).intValue() != -1 ? ArcCommonLog.TAG_COMMA + strArr[((Integer) pairM18092n.second).intValue()] : "");
                        sbM8501r.append(")");
                        Log.d(str5, sbM8501r.toString());
                    }
                } else {
                    mapArr[i26].remove(str4);
                }
                i11 = i26;
                str3 = str5;
                i12 = i25;
            } else {
                i11 = i26;
                str3 = str5;
                i12 = i25;
            }
            i25 = i12;
            str5 = str3;
            i26 = i11 + 1;
            i24 = 2;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m18097D(C8839b c8839b) throws IOException {
        C8840c c8840c;
        int iM18087h;
        HashMap map = this.f36906c[4];
        C8840c c8840c2 = (C8840c) map.get("Compression");
        if (c8840c2 == null) {
            this.f36915l = 6;
            m18114o(c8839b, map);
            return;
        }
        int iM18087h2 = c8840c2.m18087h(this.f36908e);
        this.f36915l = iM18087h2;
        if (iM18087h2 != 1) {
            if (iM18087h2 == 6) {
                m18114o(c8839b, map);
                return;
            } else if (iM18087h2 != 7) {
                return;
            }
        }
        C8840c c8840c3 = (C8840c) map.get("BitsPerSample");
        if (c8840c3 != null) {
            int[] iArr = (int[]) c8840c3.m18089j(this.f36908e);
            int[] iArr2 = f36898u;
            if (Arrays.equals(iArr2, iArr) || (this.f36905b == 3 && (c8840c = (C8840c) map.get("PhotometricInterpretation")) != null && (((iM18087h = c8840c.m18087h(this.f36908e)) == 1 && Arrays.equals(iArr, f36899v)) || (iM18087h == 6 && Arrays.equals(iArr, iArr2))))) {
                C8840c c8840c4 = (C8840c) map.get("StripOffsets");
                C8840c c8840c5 = (C8840c) map.get("StripByteCounts");
                if (c8840c4 == null || c8840c5 == null) {
                    return;
                }
                long[] jArrM21370d = AbstractC11961z7.m21370d(c8840c4.m18089j(this.f36908e));
                long[] jArrM21370d2 = AbstractC11961z7.m21370d(c8840c5.m18089j(this.f36908e));
                if (jArrM21370d == null || jArrM21370d.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrM21370d2 == null || jArrM21370d2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrM21370d.length != jArrM21370d2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j11 = 0;
                for (long j12 : jArrM21370d2) {
                    j11 += j12;
                }
                int i11 = (int) j11;
                byte[] bArr = new byte[i11];
                this.f36911h = true;
                this.f36910g = true;
                this.f36909f = true;
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < jArrM21370d.length; i14++) {
                    int i15 = (int) jArrM21370d[i14];
                    int i16 = (int) jArrM21370d2[i14];
                    if (i14 < jArrM21370d.length - 1 && i15 + i16 != jArrM21370d[i14 + 1]) {
                        this.f36911h = false;
                    }
                    int i17 = i15 - i12;
                    if (i17 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    long j13 = i17;
                    if (c8839b.skip(j13) != j13) {
                        Log.d("ExifInterface", "Failed to skip " + i17 + " bytes.");
                        return;
                    }
                    int i18 = i12 + i17;
                    byte[] bArr2 = new byte[i16];
                    if (c8839b.read(bArr2) != i16) {
                        Log.d("ExifInterface", "Failed to read " + i16 + " bytes.");
                        return;
                    }
                    i12 = i18 + i16;
                    System.arraycopy(bArr2, 0, bArr, i13, i16);
                    i13 += i16;
                }
                this.f36914k = bArr;
                if (this.f36911h) {
                    this.f36912i = (int) jArrM21370d[0];
                    this.f36913j = i11;
                    return;
                }
                return;
            }
        }
        if (f36895r) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m18098E(int i11, int i12) {
        HashMap[] mapArr = this.f36906c;
        boolean zIsEmpty = mapArr[i11].isEmpty();
        boolean z9 = f36895r;
        if (zIsEmpty || mapArr[i12].isEmpty()) {
            if (z9) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        C8840c c8840c = (C8840c) mapArr[i11].get("ImageLength");
        C8840c c8840c2 = (C8840c) mapArr[i11].get("ImageWidth");
        C8840c c8840c3 = (C8840c) mapArr[i12].get("ImageLength");
        C8840c c8840c4 = (C8840c) mapArr[i12].get("ImageWidth");
        if (c8840c == null || c8840c2 == null) {
            if (z9) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (c8840c3 == null || c8840c4 == null) {
            if (z9) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM18087h = c8840c.m18087h(this.f36908e);
        int iM18087h2 = c8840c2.m18087h(this.f36908e);
        int iM18087h3 = c8840c3.m18087h(this.f36908e);
        int iM18087h4 = c8840c4.m18087h(this.f36908e);
        if (iM18087h >= iM18087h3 || iM18087h2 >= iM18087h4) {
            return;
        }
        HashMap map = mapArr[i11];
        mapArr[i11] = mapArr[i12];
        mapArr[i12] = map;
    }

    /* JADX INFO: renamed from: F */
    public final void m18099F(C8843f c8843f, int i11) throws IOException {
        C8840c c8840cM18084e;
        C8840c c8840cM18084e2;
        HashMap[] mapArr = this.f36906c;
        C8840c c8840c = (C8840c) mapArr[i11].get("DefaultCropSize");
        C8840c c8840c2 = (C8840c) mapArr[i11].get("SensorTopBorder");
        C8840c c8840c3 = (C8840c) mapArr[i11].get("SensorLeftBorder");
        C8840c c8840c4 = (C8840c) mapArr[i11].get("SensorBottomBorder");
        C8840c c8840c5 = (C8840c) mapArr[i11].get("SensorRightBorder");
        if (c8840c != null) {
            if (c8840c.f36854a == 5) {
                C8842e[] c8842eArr = (C8842e[]) c8840c.m18089j(this.f36908e);
                if (c8842eArr == null || c8842eArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c8842eArr));
                    return;
                } else {
                    c8840cM18084e = C8840c.m18083d(new C8842e[]{c8842eArr[0]}, this.f36908e);
                    c8840cM18084e2 = C8840c.m18083d(new C8842e[]{c8842eArr[1]}, this.f36908e);
                }
            } else {
                int[] iArr = (int[]) c8840c.m18089j(this.f36908e);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                c8840cM18084e = C8840c.m18084e(iArr[0], this.f36908e);
                c8840cM18084e2 = C8840c.m18084e(iArr[1], this.f36908e);
            }
            mapArr[i11].put("ImageWidth", c8840cM18084e);
            mapArr[i11].put("ImageLength", c8840cM18084e2);
            return;
        }
        if (c8840c2 != null && c8840c3 != null && c8840c4 != null && c8840c5 != null) {
            int iM18087h = c8840c2.m18087h(this.f36908e);
            int iM18087h2 = c8840c4.m18087h(this.f36908e);
            int iM18087h3 = c8840c5.m18087h(this.f36908e);
            int iM18087h4 = c8840c3.m18087h(this.f36908e);
            if (iM18087h2 <= iM18087h || iM18087h3 <= iM18087h4) {
                return;
            }
            C8840c c8840cM18084e3 = C8840c.m18084e(iM18087h2 - iM18087h, this.f36908e);
            C8840c c8840cM18084e4 = C8840c.m18084e(iM18087h3 - iM18087h4, this.f36908e);
            mapArr[i11].put("ImageLength", c8840cM18084e3);
            mapArr[i11].put("ImageWidth", c8840cM18084e4);
            return;
        }
        C8840c c8840c6 = (C8840c) mapArr[i11].get("ImageLength");
        C8840c c8840c7 = (C8840c) mapArr[i11].get("ImageWidth");
        if (c8840c6 == null || c8840c7 == null) {
            C8840c c8840c8 = (C8840c) mapArr[i11].get("JPEGInterchangeFormat");
            C8840c c8840c9 = (C8840c) mapArr[i11].get("JPEGInterchangeFormatLength");
            if (c8840c8 == null || c8840c9 == null) {
                return;
            }
            int iM18087h5 = c8840c8.m18087h(this.f36908e);
            int iM18087h6 = c8840c8.m18087h(this.f36908e);
            c8843f.m18090d(iM18087h5);
            byte[] bArr = new byte[iM18087h6];
            c8843f.read(bArr);
            m18105e(new C8839b(bArr), iM18087h5, i11);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m18100G() {
        m18098E(0, 5);
        m18098E(0, 4);
        m18098E(5, 4);
        HashMap[] mapArr = this.f36906c;
        C8840c c8840c = (C8840c) mapArr[1].get("PixelXDimension");
        C8840c c8840c2 = (C8840c) mapArr[1].get("PixelYDimension");
        if (c8840c != null && c8840c2 != null) {
            mapArr[0].put("ImageWidth", c8840c);
            mapArr[0].put("ImageLength", c8840c2);
        }
        if (mapArr[4].isEmpty() && m18115p(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m18115p(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m18122x(0, "ThumbnailOrientation", "Orientation");
        m18122x(0, "ThumbnailImageLength", "ImageLength");
        m18122x(0, "ThumbnailImageWidth", "ImageWidth");
        m18122x(5, "ThumbnailOrientation", "Orientation");
        m18122x(5, "ThumbnailImageLength", "ImageLength");
        m18122x(5, "ThumbnailImageWidth", "ImageWidth");
        m18122x(4, "Orientation", "ThumbnailOrientation");
        m18122x(4, "ImageLength", "ThumbnailImageLength");
        m18122x(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: H */
    public final void m18101H(C0071b c0071b) throws IOException {
        HashMap[] mapArr;
        int[] iArr;
        C8841d[][] c8841dArr = f36883T;
        int[] iArr2 = new int[c8841dArr.length];
        int[] iArr3 = new int[c8841dArr.length];
        C8841d[] c8841dArr2 = f36884U;
        for (C8841d c8841d : c8841dArr2) {
            m18121w(c8841d.f36859b);
        }
        if (this.f36909f) {
            if (this.f36910g) {
                m18121w("StripOffsets");
                m18121w("StripByteCounts");
            } else {
                m18121w("JPEGInterchangeFormat");
                m18121w("JPEGInterchangeFormatLength");
            }
        }
        int i11 = 0;
        while (true) {
            int length = c8841dArr.length;
            mapArr = this.f36906c;
            if (i11 >= length) {
                break;
            }
            Object[] array = mapArr[i11].entrySet().toArray();
            int length2 = array.length;
            int i12 = 0;
            while (i12 < length2) {
                Map.Entry entry = (Map.Entry) array[i12];
                if (entry.getValue() == null) {
                    mapArr[i11].remove(entry.getKey());
                }
                i12++;
                iArr2 = iArr2;
            }
            i11++;
        }
        int[] iArr4 = iArr2;
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(c8841dArr2[1].f36859b, C8840c.m18081b(0L, this.f36908e));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(c8841dArr2[2].f36859b, C8840c.m18081b(0L, this.f36908e));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(c8841dArr2[3].f36859b, C8840c.m18081b(0L, this.f36908e));
        }
        if (this.f36909f) {
            if (this.f36910g) {
                mapArr[4].put("StripOffsets", C8840c.m18084e(0, this.f36908e));
                mapArr[4].put("StripByteCounts", C8840c.m18084e(this.f36913j, this.f36908e));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", C8840c.m18081b(0L, this.f36908e));
                mapArr[4].put("JPEGInterchangeFormatLength", C8840c.m18081b(this.f36913j, this.f36908e));
            }
        }
        int i13 = 0;
        while (true) {
            int length3 = c8841dArr.length;
            iArr = f36880Q;
            if (i13 >= length3) {
                break;
            }
            Iterator it = mapArr[i13].entrySet().iterator();
            int i14 = 0;
            while (it.hasNext()) {
                C8840c c8840c = (C8840c) ((Map.Entry) it.next()).getValue();
                c8840c.getClass();
                int i15 = iArr[c8840c.f36854a] * c8840c.f36855b;
                if (i15 > 4) {
                    i14 += i15;
                }
            }
            iArr3[i13] = iArr3[i13] + i14;
            i13++;
        }
        int size = 8;
        for (int i16 = 0; i16 < c8841dArr.length; i16++) {
            if (!mapArr[i16].isEmpty()) {
                iArr4[i16] = size;
                size = (mapArr[i16].size() * 12) + 6 + iArr3[i16] + size;
            }
        }
        if (this.f36909f) {
            if (this.f36910g) {
                mapArr[4].put("StripOffsets", C8840c.m18084e(size, this.f36908e));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", C8840c.m18081b(size, this.f36908e));
            }
            this.f36912i = size;
            size += this.f36913j;
        }
        if (this.f36905b == 4) {
            size += 8;
        }
        if (f36895r) {
            for (int i17 = 0; i17 < c8841dArr.length; i17++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i17), Integer.valueOf(iArr4[i17]), Integer.valueOf(mapArr[i17].size()), Integer.valueOf(iArr3[i17]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[r3].isEmpty()) {
            mapArr[0].put(c8841dArr2[r3].f36859b, C8840c.m18081b(iArr4[r3], this.f36908e));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[0].put(c8841dArr2[r6].f36859b, C8840c.m18081b(iArr4[2], this.f36908e));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[r3].put(c8841dArr2[r6].f36859b, C8840c.m18081b(iArr4[3], this.f36908e));
        }
        int i18 = this.f36905b;
        if (i18 == 4) {
            c0071b.m141e((short) size);
            c0071b.write(f36890a0);
        } else if (i18 == 13) {
            c0071b.m140d(size);
            c0071b.write(f36867D);
        } else if (i18 == 14) {
            c0071b.write(f36872I);
            c0071b.m140d(size);
        }
        c0071b.m141e(this.f36908e == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c0071b.f158c = this.f36908e;
        c0071b.m141e((short) 42);
        c0071b.m140d((int) 8);
        for (int i19 = 0; i19 < c8841dArr.length; i19++) {
            if (!mapArr[i19].isEmpty()) {
                c0071b.m141e((short) mapArr[i19].size());
                int size2 = (mapArr[i19].size() * 12) + iArr4[i19] + 2 + 4;
                for (Map.Entry entry2 : mapArr[i19].entrySet()) {
                    int i21 = ((C8841d) f36886W[i19].get(entry2.getKey())).f36858a;
                    C8840c c8840c2 = (C8840c) entry2.getValue();
                    c8840c2.getClass();
                    int i22 = c8840c2.f36855b;
                    int i23 = c8840c2.f36854a;
                    int i24 = iArr[i23] * i22;
                    c0071b.m141e((short) i21);
                    c0071b.m141e((short) i23);
                    c0071b.m140d(i22);
                    if (i24 > 4) {
                        c0071b.m140d(size2);
                        size2 += i24;
                    } else {
                        c0071b.write(c8840c2.f36857d);
                        if (i24 < 4) {
                            while (i24 < 4) {
                                c0071b.m139a(0);
                                i24++;
                            }
                        }
                    }
                }
                if (i19 != 0 || mapArr[4].isEmpty()) {
                    c0071b.m140d((int) 0);
                } else {
                    c0071b.m140d(iArr4[4]);
                }
                Iterator it2 = mapArr[i19].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((C8840c) ((Map.Entry) it2.next()).getValue()).f36857d;
                    if (bArr.length > 4) {
                        c0071b.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f36909f) {
            c0071b.write(m18112l());
        }
        if (this.f36905b == 14 && size % 2 == 1) {
            c0071b.m139a(0);
        }
        c0071b.f158c = ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public final void m18102a() {
        String strM18103c = m18103c("DateTimeOriginal");
        HashMap[] mapArr = this.f36906c;
        if (strM18103c != null && m18103c("DateTime") == null) {
            mapArr[0].put("DateTime", C8840c.m18080a(strM18103c));
        }
        if (m18103c("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", C8840c.m18081b(0L, this.f36908e));
        }
        if (m18103c("ImageLength") == null) {
            mapArr[0].put("ImageLength", C8840c.m18081b(0L, this.f36908e));
        }
        if (m18103c("Orientation") == null) {
            mapArr[0].put("Orientation", C8840c.m18081b(0L, this.f36908e));
        }
        if (m18103c("LightSource") == null) {
            mapArr[1].put("LightSource", C8840c.m18081b(0L, this.f36908e));
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m18103c(String str) {
        String str2;
        C8840c c8840c;
        if ("ISOSpeedRatings".equals(str)) {
            if (f36895r) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str2 = "PhotographicSensitivity";
        } else {
            str2 = str;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= f36883T.length) {
                c8840c = null;
                break;
            }
            c8840c = (C8840c) this.f36906c[i11].get(str2);
            if (c8840c != null) {
                break;
            }
            i11++;
        }
        if (c8840c != null) {
            int i12 = c8840c.f36854a;
            if (!f36887X.contains(str)) {
                return c8840c.m18088i(this.f36908e);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i12 != 5 && i12 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i12);
                    return null;
                }
                C8842e[] c8842eArr = (C8842e[]) c8840c.m18089j(this.f36908e);
                if (c8842eArr == null || c8842eArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c8842eArr));
                    return null;
                }
                C8842e c8842e = c8842eArr[0];
                Integer numValueOf = Integer.valueOf((int) (c8842e.f36862a / c8842e.f36863b));
                C8842e c8842e2 = c8842eArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c8842e2.f36862a / c8842e2.f36863b));
                C8842e c8842e3 = c8842eArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c8842e3.f36862a / c8842e3.f36863b)));
            }
            try {
                return Double.toString(c8840c.m18086g(this.f36908e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m18104d(C8843f c8843f) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i11;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC8846i.m18128a(mediaMetadataRetriever, new C8838a(c8843f));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f36906c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", C8840c.m18084e(Integer.parseInt(strExtractMetadata), this.f36908e));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", C8840c.m18084e(Integer.parseInt(strExtractMetadata2), this.f36908e));
                }
                if (strExtractMetadata3 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata3);
                    if (i12 == 90) {
                        i11 = 6;
                    } else if (i12 != 180) {
                        i11 = i12 != 270 ? 1 : 8;
                    } else {
                        i11 = 3;
                    }
                    mapArr[0].put("Orientation", C8840c.m18084e(i11, this.f36908e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i13 = Integer.parseInt(strExtractMetadata4);
                    int i14 = Integer.parseInt(strExtractMetadata5);
                    if (i14 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c8843f.m18090d(i13);
                    byte[] bArr = new byte[6];
                    if (c8843f.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i15 = i13 + 6;
                    int i16 = i14 - 6;
                    if (!Arrays.equals(bArr, f36890a0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i16];
                    if (c8843f.read(bArr2) != i16) {
                        throw new IOException("Can't read exif");
                    }
                    this.f36916m = i15;
                    m18119u(0, bArr2);
                }
                if (f36895r) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: e */
    public final void m18105e(p415r4.C8839b r24, int r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p415r4.C8844g.m18105e(r4.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156 A[LOOP:2: B:113:0x0148->B:118:0x0156, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x015c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0166  */
    /* JADX WARN: Code duplicated, block: B:129:0x016f A[LOOP:3: B:124:0x0161->B:129:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x0179  */
    /* JADX WARN: Code duplicated, block: B:136:0x0183 A[LOOP:4: B:131:0x0174->B:136:0x0183, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x016c A[EDGE_INSN: B:171:0x016c->B:128:0x016c BREAK  A[LOOP:3: B:124:0x0161->B:129:0x016f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0186 A[EDGE_INSN: B:172:0x0186->B:137:0x0186 BREAK  A[LOOP:4: B:131:0x0174->B:136:0x0183], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x016c A[EDGE_INSN: B:173:0x016c->B:128:0x016c BREAK  A[LOOP:3: B:124:0x0161->B:129:0x016f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX INFO: renamed from: f */
    public final int m18106f(BufferedInputStream bufferedInputStream) throws Throwable {
        C8839b c8839b;
        int i11;
        C8839b c8839b2;
        C8839b c8839b3;
        C8839b c8839b4;
        int i12;
        C8839b c8839b5;
        C8839b c8839b6;
        int i13;
        int i14;
        byte[] bArr;
        int i15;
        int i16;
        byte[] bArr2;
        int i17;
        byte[] bArr3;
        C8839b c8839b7;
        short s5;
        long j11;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i18 = 0;
        while (true) {
            byte[] bArr5 = f36900w;
            if (i18 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i18] != bArr5[i18]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i19 = 0; i19 < bytes.length; i19++) {
                    if (bArr4[i19] != bytes[i19]) {
                        int i21 = 1;
                        try {
                            c8839b2 = new C8839b(bArr4);
                            try {
                                try {
                                    long j12 = c8839b2.readInt();
                                    byte[] bArr6 = new byte[4];
                                    c8839b2.read(bArr6);
                                    try {
                                        try {
                                            if (Arrays.equals(bArr6, f36901x)) {
                                                if (j12 == 1) {
                                                    j12 = c8839b2.readLong();
                                                    j11 = 16;
                                                    if (j12 < 16) {
                                                    }
                                                    c8839b4 = new C8839b(bArr4);
                                                    ByteOrder byteOrderM18093t = m18093t(c8839b4);
                                                    this.f36908e = byteOrderM18093t;
                                                    c8839b4.f36851b = byteOrderM18093t;
                                                    s5 = c8839b4.readShort();
                                                    if (s5 != 20306 || s5 == 21330) {
                                                        i12 = 1;
                                                    } else {
                                                        i12 = i11;
                                                    }
                                                    c8839b4.close();
                                                    if (i12 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        c8839b7 = new C8839b(bArr4);
                                                        try {
                                                            ByteOrder byteOrderM18093t2 = m18093t(c8839b7);
                                                            this.f36908e = byteOrderM18093t2;
                                                            c8839b7.f36851b = byteOrderM18093t2;
                                                            if (c8839b7.readShort() == 85) {
                                                                i13 = 1;
                                                            } else {
                                                                i13 = i11;
                                                            }
                                                            c8839b7.close();
                                                        } catch (Exception unused) {
                                                            c8839b6 = c8839b7;
                                                            if (c8839b6 != null) {
                                                                c8839b6.close();
                                                            }
                                                            i13 = i11;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            c8839b5 = c8839b7;
                                                            if (c8839b5 != null) {
                                                                c8839b5.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused2) {
                                                        c8839b6 = null;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        c8839b5 = null;
                                                    }
                                                    if (i13 != 0) {
                                                        return 10;
                                                    }
                                                    i14 = i11;
                                                    while (true) {
                                                        bArr = f36866C;
                                                        if (i14 < bArr.length) {
                                                            i15 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i14] != bArr[i14]) {
                                                            i15 = i11;
                                                            break;
                                                        }
                                                        i14++;
                                                    }
                                                    if (i15 != 0) {
                                                        return 13;
                                                    }
                                                    i16 = i11;
                                                    while (true) {
                                                        bArr2 = f36870G;
                                                        if (i16 < bArr2.length) {
                                                            i17 = i11;
                                                            while (true) {
                                                                bArr3 = f36871H;
                                                                if (i17 >= bArr3.length) {
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i17 + 4] != bArr3[i17]) {
                                                                    break;
                                                                }
                                                                i17++;
                                                            }
                                                            if (i21 != 0) {
                                                                return 14;
                                                            }
                                                            return i11;
                                                        }
                                                        if (bArr4[i16] != bArr2[i16]) {
                                                            break;
                                                        }
                                                        i16++;
                                                    }
                                                    i21 = i11;
                                                    if (i21 != 0) {
                                                        return 14;
                                                    }
                                                    return i11;
                                                }
                                                j11 = 8;
                                                i11 = 0;
                                                long j13 = 5000;
                                                if (j12 > j13) {
                                                    j12 = j13;
                                                }
                                                long j14 = j12 - j11;
                                                if (j14 >= 8) {
                                                    try {
                                                        byte[] bArr7 = new byte[4];
                                                        boolean z9 = false;
                                                        boolean z11 = false;
                                                        for (long j15 = 0; j15 < j14 / 4 && c8839b2.read(bArr7) == 4; j15++) {
                                                            if (j15 != 1) {
                                                                if (Arrays.equals(bArr7, f36902y)) {
                                                                    z9 = true;
                                                                } else if (Arrays.equals(bArr7, f36903z)) {
                                                                    z11 = true;
                                                                }
                                                                if (z9 && z11) {
                                                                    c8839b2.close();
                                                                    return 12;
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        if (f36895r) {
                                                            Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                        }
                                                        if (c8839b2 != null) {
                                                        }
                                                        c8839b4 = new C8839b(bArr4);
                                                        ByteOrder byteOrderM18093t3 = m18093t(c8839b4);
                                                        this.f36908e = byteOrderM18093t3;
                                                        c8839b4.f36851b = byteOrderM18093t3;
                                                        s5 = c8839b4.readShort();
                                                        if (s5 != 20306) {
                                                            i12 = 1;
                                                        } else {
                                                            i12 = 1;
                                                        }
                                                        c8839b4.close();
                                                        if (i12 != 0) {
                                                            return 7;
                                                        }
                                                        c8839b7 = new C8839b(bArr4);
                                                        ByteOrder byteOrderM18093t4 = m18093t(c8839b7);
                                                        this.f36908e = byteOrderM18093t4;
                                                        c8839b7.f36851b = byteOrderM18093t4;
                                                        if (c8839b7.readShort() == 85) {
                                                            i13 = 1;
                                                        } else {
                                                            i13 = i11;
                                                        }
                                                        c8839b7.close();
                                                        if (i13 != 0) {
                                                            return 10;
                                                        }
                                                        i14 = i11;
                                                        while (true) {
                                                            bArr = f36866C;
                                                            if (i14 < bArr.length) {
                                                                i15 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[i14] != bArr[i14]) {
                                                                i15 = i11;
                                                                break;
                                                            }
                                                            i14++;
                                                        }
                                                        if (i15 != 0) {
                                                            return 13;
                                                        }
                                                        i16 = i11;
                                                        while (true) {
                                                            bArr2 = f36870G;
                                                            if (i16 < bArr2.length) {
                                                                i17 = i11;
                                                                while (true) {
                                                                    bArr3 = f36871H;
                                                                    if (i17 >= bArr3.length) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    if (bArr4[bArr2.length + i17 + 4] != bArr3[i17]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i17++;
                                                                }
                                                                if (i21 != 0) {
                                                                    return 14;
                                                                }
                                                                return i11;
                                                            }
                                                            if (bArr4[i16] != bArr2[i16]) {
                                                                break;
                                                                break;
                                                            }
                                                            i16++;
                                                        }
                                                        i21 = i11;
                                                        if (i21 != 0) {
                                                            return 14;
                                                        }
                                                        return i11;
                                                    }
                                                }
                                                c8839b2.close();
                                                c8839b4 = new C8839b(bArr4);
                                                ByteOrder byteOrderM18093t5 = m18093t(c8839b4);
                                                this.f36908e = byteOrderM18093t5;
                                                c8839b4.f36851b = byteOrderM18093t5;
                                                s5 = c8839b4.readShort();
                                                if (s5 != 20306) {
                                                    i12 = 1;
                                                } else {
                                                    i12 = 1;
                                                }
                                                c8839b4.close();
                                                if (i12 != 0) {
                                                    return 7;
                                                }
                                                c8839b7 = new C8839b(bArr4);
                                                ByteOrder byteOrderM18093t6 = m18093t(c8839b7);
                                                this.f36908e = byteOrderM18093t6;
                                                c8839b7.f36851b = byteOrderM18093t6;
                                                if (c8839b7.readShort() == 85) {
                                                    i13 = 1;
                                                } else {
                                                    i13 = i11;
                                                }
                                                c8839b7.close();
                                                if (i13 != 0) {
                                                    return 10;
                                                }
                                                i14 = i11;
                                                while (true) {
                                                    bArr = f36866C;
                                                    if (i14 < bArr.length) {
                                                        i15 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i14] != bArr[i14]) {
                                                        i15 = i11;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (i15 != 0) {
                                                    return 13;
                                                }
                                                i16 = i11;
                                                while (true) {
                                                    bArr2 = f36870G;
                                                    if (i16 < bArr2.length) {
                                                        i17 = i11;
                                                        while (true) {
                                                            bArr3 = f36871H;
                                                            if (i17 >= bArr3.length) {
                                                                break;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i17 + 4] != bArr3[i17]) {
                                                                break;
                                                                break;
                                                            }
                                                            i17++;
                                                        }
                                                        if (i21 != 0) {
                                                            return 14;
                                                        }
                                                        return i11;
                                                    }
                                                    if (bArr4[i16] != bArr2[i16]) {
                                                        break;
                                                        break;
                                                    }
                                                    i16++;
                                                }
                                                i21 = i11;
                                                if (i21 != 0) {
                                                    return 14;
                                                }
                                                return i11;
                                            }
                                            ByteOrder byteOrderM18093t7 = m18093t(c8839b4);
                                            this.f36908e = byteOrderM18093t7;
                                            c8839b4.f36851b = byteOrderM18093t7;
                                            s5 = c8839b4.readShort();
                                            if (s5 != 20306) {
                                                i12 = 1;
                                            } else {
                                                i12 = 1;
                                            }
                                            c8839b4.close();
                                        } catch (Exception unused3) {
                                            if (c8839b4 != null) {
                                                c8839b4.close();
                                            }
                                            i12 = i11;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c8839b3 = c8839b4;
                                            if (c8839b3 != null) {
                                                c8839b3.close();
                                            }
                                            throw th;
                                        }
                                        c8839b4 = new C8839b(bArr4);
                                    } catch (Exception unused4) {
                                        c8839b4 = null;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        c8839b3 = null;
                                    }
                                    c8839b2.close();
                                    i11 = 0;
                                } catch (Exception e11) {
                                    e = e11;
                                    i11 = 0;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                c8839b = c8839b2;
                                if (c8839b != null) {
                                    c8839b.close();
                                }
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            i11 = 0;
                            c8839b2 = null;
                        } catch (Throwable th7) {
                            th = th7;
                            c8839b = null;
                        }
                        if (i12 != 0) {
                            return 7;
                        }
                        c8839b7 = new C8839b(bArr4);
                        ByteOrder byteOrderM18093t8 = m18093t(c8839b7);
                        this.f36908e = byteOrderM18093t8;
                        c8839b7.f36851b = byteOrderM18093t8;
                        if (c8839b7.readShort() == 85) {
                            i13 = 1;
                        } else {
                            i13 = i11;
                        }
                        c8839b7.close();
                        if (i13 != 0) {
                            return 10;
                        }
                        i14 = i11;
                        while (true) {
                            bArr = f36866C;
                            if (i14 < bArr.length) {
                                i15 = 1;
                                break;
                            }
                            if (bArr4[i14] != bArr[i14]) {
                                i15 = i11;
                                break;
                            }
                            i14++;
                        }
                        if (i15 != 0) {
                            return 13;
                        }
                        i16 = i11;
                        while (true) {
                            bArr2 = f36870G;
                            if (i16 < bArr2.length) {
                                i17 = i11;
                                while (true) {
                                    bArr3 = f36871H;
                                    if (i17 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i17 + 4] != bArr3[i17]) {
                                        break;
                                        break;
                                    }
                                    i17++;
                                }
                                if (i21 != 0) {
                                    return 14;
                                }
                                return i11;
                            }
                            if (bArr4[i16] != bArr2[i16]) {
                                break;
                                break;
                            }
                            i16++;
                        }
                        i21 = i11;
                        if (i21 != 0) {
                            return 14;
                        }
                        return i11;
                    }
                }
                return 9;
            }
            i18++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m18107g(C8843f c8843f) throws IOException {
        int i11;
        int i12;
        m18110j(c8843f);
        HashMap[] mapArr = this.f36906c;
        C8840c c8840c = (C8840c) mapArr[1].get("MakerNote");
        if (c8840c != null) {
            C8843f c8843f2 = new C8843f(c8840c.f36857d);
            c8843f2.f36851b = this.f36908e;
            byte[] bArr = f36864A;
            byte[] bArr2 = new byte[bArr.length];
            c8843f2.readFully(bArr2);
            c8843f2.m18090d(0L);
            byte[] bArr3 = f36865B;
            byte[] bArr4 = new byte[bArr3.length];
            c8843f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c8843f2.m18090d(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c8843f2.m18090d(12L);
            }
            m18120v(c8843f2, 6);
            C8840c c8840c2 = (C8840c) mapArr[7].get("PreviewImageStart");
            C8840c c8840c3 = (C8840c) mapArr[7].get("PreviewImageLength");
            if (c8840c2 != null && c8840c3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", c8840c2);
                mapArr[5].put("JPEGInterchangeFormatLength", c8840c3);
            }
            C8840c c8840c4 = (C8840c) mapArr[8].get("AspectFrame");
            if (c8840c4 != null) {
                int[] iArr = (int[]) c8840c4.m18089j(this.f36908e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i13 = iArr[2];
                int i14 = iArr[0];
                if (i13 <= i14 || (i11 = iArr[3]) <= (i12 = iArr[1])) {
                    return;
                }
                int i15 = (i13 - i14) + 1;
                int i16 = (i11 - i12) + 1;
                if (i15 < i16) {
                    int i17 = i15 + i16;
                    i16 = i17 - i16;
                    i15 = i17 - i16;
                }
                C8840c c8840cM18084e = C8840c.m18084e(i15, this.f36908e);
                C8840c c8840cM18084e2 = C8840c.m18084e(i16, this.f36908e);
                mapArr[0].put("ImageWidth", c8840cM18084e);
                mapArr[0].put("ImageLength", c8840cM18084e2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18108h(C8839b c8839b) throws IOException {
        if (f36895r) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c8839b);
        }
        c8839b.f36851b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f36866C;
        c8839b.m18079a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i11 = c8839b.readInt();
                byte[] bArr2 = new byte[4];
                if (c8839b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i12 = length + 8;
                if (i12 == 16 && !Arrays.equals(bArr2, f36868E)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f36869F)) {
                    return;
                }
                if (Arrays.equals(bArr2, f36867D)) {
                    byte[] bArr3 = new byte[i11];
                    if (c8839b.read(bArr3) != i11) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC11961z7.m21367a(bArr2));
                    }
                    int i13 = c8839b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i13) {
                        this.f36916m = i12;
                        m18119u(0, bArr3);
                        m18100G();
                        m18097D(new C8839b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i13 + ", calculated CRC value: " + crc32.getValue());
                }
                int i14 = i11 + 4;
                c8839b.m18079a(i14);
                length = i12 + i14;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m18109i(C8839b c8839b) throws IOException {
        boolean z9 = f36895r;
        if (z9) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c8839b);
        }
        c8839b.m18079a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c8839b.read(bArr);
        c8839b.read(bArr2);
        c8839b.read(bArr3);
        int i11 = ByteBuffer.wrap(bArr).getInt();
        int i12 = ByteBuffer.wrap(bArr2).getInt();
        int i13 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i12];
        c8839b.m18079a(i11 - c8839b.f36852c);
        c8839b.read(bArr4);
        m18105e(new C8839b(bArr4), i11, 5);
        c8839b.m18079a(i13 - c8839b.f36852c);
        c8839b.f36851b = ByteOrder.BIG_ENDIAN;
        int i14 = c8839b.readInt();
        if (z9) {
            AbstractC10177l0.m19454t(i14, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        for (int i15 = 0; i15 < i14; i15++) {
            int unsignedShort = c8839b.readUnsignedShort();
            int unsignedShort2 = c8839b.readUnsignedShort();
            if (unsignedShort == f36882S.f36858a) {
                short s5 = c8839b.readShort();
                short s6 = c8839b.readShort();
                C8840c c8840cM18084e = C8840c.m18084e(s5, this.f36908e);
                C8840c c8840cM18084e2 = C8840c.m18084e(s6, this.f36908e);
                HashMap[] mapArr = this.f36906c;
                mapArr[0].put("ImageLength", c8840cM18084e);
                mapArr[0].put("ImageWidth", c8840cM18084e2);
                if (z9) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s5) + ", width: " + ((int) s6));
                    return;
                }
                return;
            }
            c8839b.m18079a(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m18110j(C8843f c8843f) throws IOException {
        m18117r(c8843f);
        m18120v(c8843f, 0);
        m18099F(c8843f, 0);
        m18099F(c8843f, 5);
        m18099F(c8843f, 4);
        m18100G();
        if (this.f36905b == 8) {
            HashMap[] mapArr = this.f36906c;
            C8840c c8840c = (C8840c) mapArr[1].get("MakerNote");
            if (c8840c != null) {
                C8843f c8843f2 = new C8843f(c8840c.f36857d);
                c8843f2.f36851b = this.f36908e;
                c8843f2.m18079a(6);
                m18120v(c8843f2, 9);
                C8840c c8840c2 = (C8840c) mapArr[9].get("ColorSpace");
                if (c8840c2 != null) {
                    mapArr[1].put("ColorSpace", c8840c2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m18111k(C8843f c8843f) throws IOException {
        if (f36895r) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c8843f);
        }
        m18110j(c8843f);
        HashMap[] mapArr = this.f36906c;
        C8840c c8840c = (C8840c) mapArr[0].get("JpgFromRaw");
        if (c8840c != null) {
            m18105e(new C8839b(c8840c.f36857d), (int) c8840c.f36856c, 5);
        }
        C8840c c8840c2 = (C8840c) mapArr[0].get("ISO");
        C8840c c8840c3 = (C8840c) mapArr[1].get("PhotographicSensitivity");
        if (c8840c2 == null || c8840c3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", c8840c2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:21:0x004c */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.FileDescriptor] */
    /* JADX INFO: renamed from: l */
    public final byte[] m18112l() throws Throwable {
        Closeable closeable;
        FileInputStream fileInputStream;
        Closeable closeable2 = null;
        if (this.f36909f) {
            FileDescriptor fileDescriptorM18126b = this.f36914k;
            try {
                if (fileDescriptorM18126b != 0) {
                    return fileDescriptorM18126b;
                }
                try {
                    fileDescriptorM18126b = AbstractC8845h.m18126b(this.f36904a);
                    try {
                        AbstractC8845h.m18127c(fileDescriptorM18126b, 0L, OsConstants.SEEK_SET);
                        fileInputStream = new FileInputStream((FileDescriptor) fileDescriptorM18126b);
                        try {
                            if (fileInputStream.skip(this.f36912i + this.f36916m) != this.f36912i + this.f36916m) {
                                throw new IOException("Corrupted image");
                            }
                            byte[] bArr = new byte[this.f36913j];
                            if (fileInputStream.read(bArr) != this.f36913j) {
                                throw new IOException("Corrupted image");
                            }
                            this.f36914k = bArr;
                            AbstractC11961z7.m21369c(fileInputStream);
                            if (fileDescriptorM18126b != 0) {
                                AbstractC11961z7.m21368b(fileDescriptorM18126b);
                            }
                            return bArr;
                        } catch (Exception e2) {
                            e = e2;
                            Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                            AbstractC11961z7.m21369c(fileInputStream);
                            if (fileDescriptorM18126b != 0) {
                                AbstractC11961z7.m21368b(fileDescriptorM18126b);
                            }
                            return null;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC11961z7.m21369c(closeable2);
                        if (fileDescriptorM18126b != 0) {
                            AbstractC11961z7.m21368b(fileDescriptorM18126b);
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    fileDescriptorM18126b = 0;
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptorM18126b = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m18113m(C8839b c8839b) throws IOException {
        if (f36895r) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c8839b);
        }
        c8839b.f36851b = ByteOrder.LITTLE_ENDIAN;
        c8839b.m18079a(f36870G.length);
        int i11 = c8839b.readInt() + 8;
        byte[] bArr = f36871H;
        c8839b.m18079a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (c8839b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i12 = c8839b.readInt();
                int i13 = length + 8;
                if (Arrays.equals(f36872I, bArr2)) {
                    byte[] bArr3 = new byte[i12];
                    if (c8839b.read(bArr3) == i12) {
                        this.f36916m = i13;
                        m18119u(0, bArr3);
                        m18097D(new C8839b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC11961z7.m21367a(bArr2));
                    }
                }
                if (i12 % 2 == 1) {
                    i12++;
                }
                length = i13 + i12;
                if (length == i11) {
                    return;
                }
                if (length > i11) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c8839b.m18079a(i12);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18114o(C8839b c8839b, HashMap map) throws IOException {
        C8840c c8840c = (C8840c) map.get("JPEGInterchangeFormat");
        C8840c c8840c2 = (C8840c) map.get("JPEGInterchangeFormatLength");
        if (c8840c == null || c8840c2 == null) {
            return;
        }
        int iM18087h = c8840c.m18087h(this.f36908e);
        int iM18087h2 = c8840c2.m18087h(this.f36908e);
        if (this.f36905b == 7) {
            iM18087h += this.f36917n;
        }
        if (iM18087h > 0 && iM18087h2 > 0) {
            this.f36909f = true;
            if (this.f36904a == null) {
                byte[] bArr = new byte[iM18087h2];
                c8839b.skip(iM18087h);
                c8839b.read(bArr);
                this.f36914k = bArr;
            }
            this.f36912i = iM18087h;
            this.f36913j = iM18087h2;
        }
        if (f36895r) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM18087h + ", length: " + iM18087h2);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m18115p(HashMap map) {
        C8840c c8840c = (C8840c) map.get("ImageLength");
        C8840c c8840c2 = (C8840c) map.get("ImageWidth");
        if (c8840c == null || c8840c2 == null) {
            return false;
        }
        return c8840c.m18087h(this.f36908e) <= 512 && c8840c2.m18087h(this.f36908e) <= 512;
    }

    /* JADX INFO: renamed from: q */
    public final void m18116q(FileInputStream fileInputStream) {
        boolean z9 = f36895r;
        for (int i11 = 0; i11 < f36883T.length; i11++) {
            try {
                try {
                    this.f36906c[i11] = new HashMap();
                } catch (IOException | UnsupportedOperationException e2) {
                    if (z9) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                    }
                    m18102a();
                    if (!z9) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                m18102a();
                if (z9) {
                    m18118s();
                }
                throw th2;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 5000);
        int iM18106f = m18106f(bufferedInputStream);
        this.f36905b = iM18106f;
        if (iM18106f == 4 || iM18106f == 9 || iM18106f == 13 || iM18106f == 14) {
            C8839b c8839b = new C8839b(bufferedInputStream);
            int i12 = this.f36905b;
            if (i12 == 4) {
                m18105e(c8839b, 0, 0);
            } else if (i12 == 13) {
                m18108h(c8839b);
            } else if (i12 == 9) {
                m18109i(c8839b);
            } else if (i12 == 14) {
                m18113m(c8839b);
            }
        } else {
            C8843f c8843f = new C8843f(bufferedInputStream);
            int i13 = this.f36905b;
            if (i13 == 12) {
                m18104d(c8843f);
            } else if (i13 == 7) {
                m18107g(c8843f);
            } else if (i13 == 10) {
                m18111k(c8843f);
            } else {
                m18110j(c8843f);
            }
            c8843f.m18090d(this.f36916m);
            m18097D(c8843f);
        }
        m18102a();
        if (!z9) {
            return;
        }
        m18118s();
    }

    /* JADX INFO: renamed from: r */
    public final void m18117r(C8843f c8843f) throws IOException {
        ByteOrder byteOrderM18093t = m18093t(c8843f);
        this.f36908e = byteOrderM18093t;
        c8843f.f36851b = byteOrderM18093t;
        int unsignedShort = c8843f.readUnsignedShort();
        int i11 = this.f36905b;
        if (i11 != 7 && i11 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i12 = c8843f.readInt();
        if (i12 < 8) {
            throw new IOException(AbstractC8471a.m17545f(i12, "Invalid first Ifd offset: "));
        }
        int i13 = i12 - 8;
        if (i13 > 0) {
            c8843f.m18079a(i13);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18118s() {
        int i11 = 0;
        while (true) {
            HashMap[] mapArr = this.f36906c;
            if (i11 >= mapArr.length) {
                return;
            }
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "The size of tag group[", "]: ");
            sbM19444j.append(mapArr[i11].size());
            Log.d("ExifInterface", sbM19444j.toString());
            for (Map.Entry entry : mapArr[i11].entrySet()) {
                C8840c c8840c = (C8840c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c8840c.toString() + ", tagValue: '" + c8840c.m18088i(this.f36908e) + "'");
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m18119u(int i11, byte[] bArr) throws IOException {
        C8843f c8843f = new C8843f(bArr);
        m18117r(c8843f);
        m18120v(c8843f, i11);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:117:0x021d  */
    /* JADX WARN: Code duplicated, block: B:119:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x022c  */
    /* JADX WARN: Code duplicated, block: B:121:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x024d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0264  */
    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:129:0x029c  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0123  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0131  */
    /* JADX WARN: Code duplicated, block: B:80:0x013d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0151  */
    /* JADX WARN: Code duplicated, block: B:90:0x0196  */
    /* JADX WARN: Code duplicated, block: B:93:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ce  */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x022c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x024d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01aa, please report this as an issue */
    /* JADX INFO: renamed from: v */
    public final void m18120v(C8843f c8843f, int i11) throws IOException {
        HashMap[] mapArr;
        long j11;
        long j12;
        boolean z9;
        int i12;
        long j13;
        Integer num;
        long j14;
        HashSet hashSet;
        String str;
        int i13;
        int unsignedShort;
        long j15;
        int i14;
        Integer numValueOf = Integer.valueOf(c8843f.f36852c);
        HashSet hashSet2 = this.f36907d;
        hashSet2.add(numValueOf);
        short s5 = c8843f.readShort();
        boolean z11 = f36895r;
        if (z11) {
            AbstractC10177l0.m19454t(s5, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        if (s5 <= 0) {
            return;
        }
        short s6 = 0;
        while (true) {
            mapArr = this.f36906c;
            if (s6 >= s5) {
                break;
            }
            int unsignedShort2 = c8843f.readUnsignedShort();
            int unsignedShort3 = c8843f.readUnsignedShort();
            int i15 = c8843f.readInt();
            long j16 = ((long) c8843f.f36852c) + 4;
            C8841d c8841d = (C8841d) f36885V[i11].get(Integer.valueOf(unsignedShort2));
            if (z11) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i11), Integer.valueOf(unsignedShort2), c8841d != null ? c8841d.f36859b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i15)));
            }
            if (c8841d != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f36880Q;
                    if (unsignedShort3 < iArr.length) {
                        int i16 = c8841d.f36860c;
                        if (i16 == 7 || unsignedShort3 == 7 || i16 == unsignedShort3 || (i12 = c8841d.f36861d) == unsignedShort3 || (((i16 == 4 || i12 == 4) && unsignedShort3 == 3) || (((i16 == 9 || i12 == 9) && unsignedShort3 == 8) || ((i16 == 12 || i12 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i16;
                            }
                            j11 = j16;
                            j12 = ((long) i15) * ((long) iArr[unsignedShort3]);
                            if (j12 < 0 || j12 > 2147483647L) {
                                if (z11 != 0) {
                                    AbstractC10177l0.m19454t(i15, "Skip the tag entry since the number of components is invalid: ", "ExifInterface");
                                }
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f36879P[unsignedShort3] + ") is unexpected for tag: " + c8841d.f36859b);
                        }
                    }
                    if (z9) {
                        j13 = j11;
                        if (j12 > 4) {
                            i14 = c8843f.readInt();
                            if (z11 != 0) {
                                AbstractC10177l0.m19454t(i14, "seek to data offset: ", "ExifInterface");
                            }
                            if (this.f36905b == 7) {
                                if ("MakerNote".equals(c8841d.f36859b)) {
                                    this.f36917n = i14;
                                } else if (i11 != 6 && "ThumbnailImage".equals(c8841d.f36859b)) {
                                    this.f36918o = i14;
                                    this.f36919p = i15;
                                    C8840c c8840cM18084e = C8840c.m18084e(6, this.f36908e);
                                    C8840c c8840cM18081b = C8840c.m18081b(this.f36918o, this.f36908e);
                                    C8840c c8840cM18081b2 = C8840c.m18081b(this.f36919p, this.f36908e);
                                    mapArr[4].put("Compression", c8840cM18084e);
                                    mapArr[4].put("JPEGInterchangeFormat", c8840cM18081b);
                                    mapArr[4].put("JPEGInterchangeFormatLength", c8840cM18081b2);
                                }
                            }
                            c8843f.m18090d(i14);
                        } else {
                            j13 = j13;
                            unsignedShort3 = unsignedShort3;
                        }
                        num = (Integer) f36888Y.get(Integer.valueOf(unsignedShort2));
                        if (z11 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j12);
                        }
                        if (num != null) {
                            i13 = unsignedShort3;
                            if (i13 != 3) {
                                if (i13 == 4) {
                                    j15 = ((long) c8843f.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
                                } else if (i13 == 8) {
                                    unsignedShort = c8843f.readShort();
                                } else if (i13 != 9 || i13 == 13) {
                                    unsignedShort = c8843f.readInt();
                                } else {
                                    j15 = -1;
                                }
                                if (z11 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                                }
                                if (j15 > 0) {
                                    if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                                        c8843f.m18090d(j15);
                                        m18120v(c8843f, num.intValue());
                                    } else if (z11 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                                    }
                                } else if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                                }
                                c8843f.m18090d(j13);
                            } else {
                                unsignedShort = c8843f.readUnsignedShort();
                            }
                            j15 = unsignedShort;
                            if (z11 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                            }
                            if (j15 > 0) {
                                if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                                    c8843f.m18090d(j15);
                                    m18120v(c8843f, num.intValue());
                                } else if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                                }
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                            }
                            c8843f.m18090d(j13);
                        } else {
                            j14 = j13;
                            int i17 = c8843f.f36852c + this.f36916m;
                            byte[] bArr = new byte[(int) j12];
                            c8843f.readFully(bArr);
                            hashSet = hashSet2;
                            C8840c c8840c = new C8840c(i17, bArr, unsignedShort3, i15);
                            HashMap map = mapArr[i11];
                            str = c8841d.f36859b;
                            map.put(str, c8840c);
                            if ("DNGVersion".equals(str)) {
                                this.f36905b = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && c8840c.m18088i(this.f36908e).contains("PENTAX")) || ("Compression".equals(str) && c8840c.m18087h(this.f36908e) == 65535)) {
                                this.f36905b = 8;
                            }
                            if (c8843f.f36852c != j14) {
                                c8843f.m18090d(j14);
                            }
                        }
                        s6 = (short) (s6 + 1);
                        hashSet2 = hashSet;
                        s5 = s5;
                        z11 = z11;
                    } else {
                        c8843f.m18090d(j11);
                    }
                    hashSet = hashSet2;
                    s6 = (short) (s6 + 1);
                    hashSet2 = hashSet;
                    s5 = s5;
                    z11 = z11;
                }
                j11 = j16;
                if (z11 != 0) {
                    AbstractC10177l0.m19454t(unsignedShort3, "Skip the tag entry since data format is invalid: ", "ExifInterface");
                }
                j12 = 0;
                z9 = false;
                if (z9) {
                    c8843f.m18090d(j11);
                } else {
                    j13 = j11;
                    if (j12 > 4) {
                        i14 = c8843f.readInt();
                        if (z11 != 0) {
                            AbstractC10177l0.m19454t(i14, "seek to data offset: ", "ExifInterface");
                        }
                        if (this.f36905b == 7) {
                            if ("MakerNote".equals(c8841d.f36859b)) {
                                this.f36917n = i14;
                            } else if (i11 != 6) {
                            }
                        }
                        c8843f.m18090d(i14);
                    } else {
                        j13 = j13;
                        unsignedShort3 = unsignedShort3;
                    }
                    num = (Integer) f36888Y.get(Integer.valueOf(unsignedShort2));
                    if (z11 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j12);
                    }
                    if (num != null) {
                        i13 = unsignedShort3;
                        if (i13 != 3) {
                            if (i13 == 4) {
                                j15 = ((long) c8843f.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
                            } else if (i13 == 8) {
                                if (i13 != 9) {
                                }
                                unsignedShort = c8843f.readInt();
                            } else {
                                unsignedShort = c8843f.readShort();
                            }
                            if (z11 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                            }
                            if (j15 > 0) {
                                if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                                    c8843f.m18090d(j15);
                                    m18120v(c8843f, num.intValue());
                                } else if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                                }
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                            }
                            c8843f.m18090d(j13);
                        } else {
                            unsignedShort = c8843f.readUnsignedShort();
                        }
                        j15 = unsignedShort;
                        if (z11 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                        }
                        if (j15 > 0) {
                            if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                                c8843f.m18090d(j15);
                                m18120v(c8843f, num.intValue());
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                            }
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                        }
                        c8843f.m18090d(j13);
                    } else {
                        j14 = j13;
                        int i18 = c8843f.f36852c + this.f36916m;
                        byte[] bArr2 = new byte[(int) j12];
                        c8843f.readFully(bArr2);
                        hashSet = hashSet2;
                        C8840c c8840c2 = new C8840c(i18, bArr2, unsignedShort3, i15);
                        HashMap map2 = mapArr[i11];
                        str = c8841d.f36859b;
                        map2.put(str, c8840c2);
                        if ("DNGVersion".equals(str)) {
                            this.f36905b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f36905b = 8;
                        if (c8843f.f36852c != j14) {
                            c8843f.m18090d(j14);
                        }
                    }
                    s6 = (short) (s6 + 1);
                    hashSet2 = hashSet;
                    s5 = s5;
                    z11 = z11;
                }
                hashSet = hashSet2;
                s6 = (short) (s6 + 1);
                hashSet2 = hashSet;
                s5 = s5;
                z11 = z11;
            } else if (z11) {
                AbstractC10177l0.m19454t(unsignedShort2, "Skip the tag entry since tag number is not defined: ", "ExifInterface");
            }
            j11 = j16;
            j12 = 0;
            z9 = false;
            if (z9) {
                c8843f.m18090d(j11);
            } else {
                j13 = j11;
                if (j12 > 4) {
                    i14 = c8843f.readInt();
                    if (z11 != 0) {
                        AbstractC10177l0.m19454t(i14, "seek to data offset: ", "ExifInterface");
                    }
                    if (this.f36905b == 7) {
                        if ("MakerNote".equals(c8841d.f36859b)) {
                            this.f36917n = i14;
                        } else if (i11 != 6) {
                        }
                    }
                    c8843f.m18090d(i14);
                } else {
                    j13 = j13;
                    unsignedShort3 = unsignedShort3;
                }
                num = (Integer) f36888Y.get(Integer.valueOf(unsignedShort2));
                if (z11 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j12);
                }
                if (num != null) {
                    i13 = unsignedShort3;
                    if (i13 != 3) {
                        if (i13 == 4) {
                            j15 = ((long) c8843f.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
                        } else if (i13 == 8) {
                            if (i13 != 9) {
                            }
                            unsignedShort = c8843f.readInt();
                        } else {
                            unsignedShort = c8843f.readShort();
                        }
                        if (z11 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                        }
                        if (j15 > 0) {
                            if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                                c8843f.m18090d(j15);
                                m18120v(c8843f, num.intValue());
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                            }
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                        }
                        c8843f.m18090d(j13);
                    } else {
                        unsignedShort = c8843f.readUnsignedShort();
                    }
                    j15 = unsignedShort;
                    if (z11 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j15), c8841d.f36859b));
                    }
                    if (j15 > 0) {
                        if (!hashSet2.contains(Integer.valueOf((int) j15))) {
                            c8843f.m18090d(j15);
                            m18120v(c8843f, num.intValue());
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j15 + ")");
                        }
                    } else if (z11 != 0) {
                        Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j15);
                    }
                    c8843f.m18090d(j13);
                } else {
                    j14 = j13;
                    int i19 = c8843f.f36852c + this.f36916m;
                    byte[] bArr3 = new byte[(int) j12];
                    c8843f.readFully(bArr3);
                    hashSet = hashSet2;
                    C8840c c8840c3 = new C8840c(i19, bArr3, unsignedShort3, i15);
                    HashMap map3 = mapArr[i11];
                    str = c8841d.f36859b;
                    map3.put(str, c8840c3);
                    if ("DNGVersion".equals(str)) {
                        this.f36905b = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f36905b = 8;
                    if (c8843f.f36852c != j14) {
                        c8843f.m18090d(j14);
                    }
                }
                s6 = (short) (s6 + 1);
                hashSet2 = hashSet;
                s5 = s5;
                z11 = z11;
            }
            hashSet = hashSet2;
            s6 = (short) (s6 + 1);
            hashSet2 = hashSet;
            s5 = s5;
            z11 = z11;
        }
        HashSet hashSet3 = hashSet2;
        boolean z12 = z11;
        int i21 = c8843f.readInt();
        if (z12) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i21)));
        }
        long j17 = i21;
        if (j17 <= 0) {
            if (z12) {
                AbstractC10177l0.m19454t(i21, "Stop reading file since a wrong offset may cause an infinite loop: ", "ExifInterface");
            }
        } else {
            if (hashSet3.contains(Integer.valueOf(i21))) {
                if (z12) {
                    AbstractC10177l0.m19454t(i21, "Stop reading file since re-reading an IFD may cause an infinite loop: ", "ExifInterface");
                    return;
                }
                return;
            }
            c8843f.m18090d(j17);
            if (mapArr[4].isEmpty()) {
                m18120v(c8843f, 4);
            } else if (mapArr[5].isEmpty()) {
                m18120v(c8843f, 5);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m18121w(String str) {
        for (int i11 = 0; i11 < f36883T.length; i11++) {
            this.f36906c[i11].remove(str);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m18122x(int i11, String str, String str2) {
        HashMap[] mapArr = this.f36906c;
        if (mapArr[i11].isEmpty() || mapArr[i11].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i11];
        map.put(str2, map.get(str));
        mapArr[i11].remove(str);
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00a0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:49:0x00a0 */
    /* JADX INFO: renamed from: y */
    public final void m18123y() {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        BufferedInputStream bufferedInputStream;
        Closeable closeable;
        FileInputStream fileInputStream3;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        int i11 = this.f36905b;
        if (i11 != 4 && i11 != 13 && i11 != 14) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        FileDescriptor fileDescriptor = this.f36904a;
        if (fileDescriptor == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f36909f && this.f36910g && !this.f36911h) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i12 = this.f36915l;
        FileInputStream fileInputStream4 = null;
        closeable = null;
        Closeable closeable2 = null;
        FileOutputStream fileOutputStream4 = null;
        this.f36914k = (i12 == 6 || i12 == 7) ? m18112l() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            int i13 = OsConstants.SEEK_SET;
            AbstractC8845h.m18127c(fileDescriptor, 0L, i13);
            fileInputStream = new FileInputStream(fileDescriptor);
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    AbstractC11961z7.m21371e(fileInputStream, fileOutputStream);
                    AbstractC11961z7.m21369c(fileInputStream);
                    AbstractC11961z7.m21369c(fileOutputStream);
                    try {
                        try {
                            try {
                                fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                try {
                                    AbstractC8845h.m18127c(fileDescriptor, 0L, i13);
                                    fileOutputStream3 = new FileOutputStream(fileDescriptor);
                                    try {
                                        bufferedInputStream = new BufferedInputStream(fileInputStream2);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i14 = this.f36905b;
                                                if (i14 == 4) {
                                                    m18124z(bufferedInputStream, bufferedOutputStream);
                                                } else if (i14 == 13) {
                                                    m18094A(bufferedInputStream, bufferedOutputStream);
                                                } else if (i14 == 14) {
                                                    m18095B(bufferedInputStream, bufferedOutputStream);
                                                }
                                                AbstractC11961z7.m21369c(bufferedInputStream);
                                                AbstractC11961z7.m21369c(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f36914k = null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                fileOutputStream4 = fileOutputStream3;
                                                try {
                                                    try {
                                                        fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            AbstractC8845h.m18127c(fileDescriptor, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream2 = new FileOutputStream(fileDescriptor);
                                                            try {
                                                                AbstractC11961z7.m21371e(fileInputStream3, fileOutputStream2);
                                                                AbstractC11961z7.m21369c(fileInputStream3);
                                                                AbstractC11961z7.m21369c(fileOutputStream2);
                                                                throw new IOException("Failed to save new file", e);
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                fileOutputStream4 = fileOutputStream2;
                                                                fileInputStream2 = fileInputStream3;
                                                                throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                fileOutputStream4 = fileOutputStream2;
                                                                AbstractC11961z7.m21369c(fileInputStream3);
                                                                AbstractC11961z7.m21369c(fileOutputStream4);
                                                                throw th;
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        fileInputStream3 = fileInputStream2;
                                                    }
                                                } catch (Exception e13) {
                                                    e = e13;
                                                }
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            AbstractC11961z7.m21369c(bufferedInputStream);
                                            AbstractC11961z7.m21369c(closeable2);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        e = e15;
                                        fileOutputStream4 = fileOutputStream3;
                                        fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                        AbstractC8845h.m18127c(fileDescriptor, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(fileDescriptor);
                                        AbstractC11961z7.m21371e(fileInputStream3, fileOutputStream2);
                                        AbstractC11961z7.m21369c(fileInputStream3);
                                        AbstractC11961z7.m21369c(fileOutputStream2);
                                        throw new IOException("Failed to save new file", e);
                                    }
                                } catch (Exception e16) {
                                    e = e16;
                                    fileOutputStream3 = null;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                closeable2 = closeable;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            bufferedInputStream = null;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        fileInputStream2 = null;
                    }
                } catch (Exception e18) {
                    e = e18;
                    fileInputStream4 = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th8) {
                        th = th8;
                        fileInputStream = fileInputStream4;
                        AbstractC11961z7.m21369c(fileInputStream);
                        AbstractC11961z7.m21369c(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    AbstractC11961z7.m21369c(fileInputStream);
                    AbstractC11961z7.m21369c(fileOutputStream);
                    throw th;
                }
            } catch (Exception e19) {
                e = e19;
                fileOutputStream = null;
                fileInputStream4 = fileInputStream;
                throw new IOException("Failed to copy original file to temp file", e);
            } catch (Throwable th10) {
                th = th10;
                fileOutputStream = null;
                fileInputStream4 = fileInputStream;
                fileInputStream = fileInputStream4;
                AbstractC11961z7.m21369c(fileInputStream);
                AbstractC11961z7.m21369c(fileOutputStream);
                throw th;
            }
        } catch (Exception e21) {
            e = e21;
            fileInputStream = null;
        } catch (Throwable th11) {
            th = th11;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m18124z(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        if (f36895r) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        C8839b c8839b = new C8839b(bufferedInputStream);
        C0071b c0071b = new C0071b(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (c8839b.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c0071b.m139a(-1);
        if (c8839b.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c0071b.m139a(-40);
        String strM18103c = m18103c("Xmp");
        HashMap[] mapArr = this.f36906c;
        C8840c c8840c = (strM18103c == null || !this.f36920q) ? null : (C8840c) mapArr[0].remove("Xmp");
        c0071b.m139a(-1);
        c0071b.m139a(-31);
        m18101H(c0071b);
        if (c8840c != null) {
            mapArr[0].put("Xmp", c8840c);
        }
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        while (c8839b.readByte() == -1) {
            byte b9 = c8839b.readByte();
            if (b9 == -39 || b9 == -38) {
                c0071b.m139a(-1);
                c0071b.m139a(b9);
                AbstractC11961z7.m21371e(c8839b, c0071b);
                return;
            }
            if (b9 != -31) {
                c0071b.m139a(-1);
                c0071b.m139a(b9);
                int unsignedShort = c8839b.readUnsignedShort();
                c0071b.m141e((short) unsignedShort);
                int i11 = unsignedShort - 2;
                if (i11 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i11 > 0) {
                    int i12 = c8839b.read(bArr, 0, Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB));
                    if (i12 < 0) {
                        break;
                    }
                    c0071b.write(bArr, 0, i12);
                    i11 -= i12;
                }
            } else {
                int unsignedShort2 = c8839b.readUnsignedShort();
                int i13 = unsignedShort2 - 2;
                if (i13 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i13 >= 6) {
                    if (c8839b.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, f36890a0)) {
                        c8839b.m18079a(unsignedShort2 - 8);
                    }
                }
                c0071b.m139a(-1);
                c0071b.m139a(b9);
                c0071b.m141e((short) unsignedShort2);
                if (i13 >= 6) {
                    i13 = unsignedShort2 - 8;
                    c0071b.write(bArr2);
                }
                while (i13 > 0) {
                    int i14 = c8839b.read(bArr, 0, Math.min(i13, SpenSettingSelectionInfo.FIND_TYPE_WEB));
                    if (i14 < 0) {
                        break;
                    }
                    c0071b.write(bArr, 0, i14);
                    i13 -= i14;
                }
            }
        }
        throw new IOException("Invalid marker");
    }
}
