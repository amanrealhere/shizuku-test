package p139f5;

import ac.AbstractC0220f;
import ac.AbstractC0223i;
import ac.AbstractC0239y;
import ac.C0216b;
import ac.C0231q;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import androidx.media3.session.legacy.RatingCompat;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.sdk.scs.base.StatusCodes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p004a3.C0076d;
import p028b5.AbstractC1038o0;
import p028b5.C1010c0;
import p028b5.C1016e0;
import p028b5.C1019f0;
import p028b5.C1028j0;
import p028b5.C1030k0;
import p028b5.C1035n;
import p028b5.C1040p0;
import p028b5.C1041q;
import p028b5.C1044r0;
import p028b5.C1045s;
import p028b5.C1051v;
import p028b5.C1053w;
import p028b5.C1057y;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4594n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0223i f22585a;

    static {
        int i11 = AbstractC0223i.f679c;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        f22585a = AbstractC0223i.m550r(32, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static long m12031a(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, long j11) {
        long j12 = playbackStateCompat == null ? 0L : playbackStateCompat.f2272c;
        long jM12033c = m12033c(playbackStateCompat, mediaMetadataCompat, j11);
        long jM12034d = m12034d(mediaMetadataCompat);
        if (jM12034d == -9223372036854775807L) {
            return Math.max(jM12033c, j12);
        }
        int i11 = AbstractC3933g.f20530a;
        return Math.max(jM12033c, Math.min(j12, jM12034d));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m12032b(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m12033c(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, long j11) {
        if (playbackStateCompat == null) {
            return 0L;
        }
        long jMax = playbackStateCompat.f2271b;
        if (playbackStateCompat.f2270a == 3) {
            Long lValueOf = j11 == -9223372036854775807L ? null : Long.valueOf(j11);
            jMax = Math.max(0L, jMax + ((long) (playbackStateCompat.f2273d * (lValueOf != null ? lValueOf.longValue() : SystemClock.elapsedRealtime() - playbackStateCompat.f2266H))));
        }
        long jM12034d = m12034d(mediaMetadataCompat);
        if (jM12034d == -9223372036854775807L) {
            return Math.max(0L, jMax);
        }
        int i11 = AbstractC3933g.f20530a;
        return Math.max(0L, Math.min(jMax, jM12034d));
    }

    /* JADX INFO: renamed from: d */
    public static long m12034d(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat == null || !mediaMetadataCompat.f2254a.containsKey("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long jM1540b = mediaMetadataCompat.m1540b("android.media.metadata.DURATION");
        if (jM1540b <= 0) {
            return -9223372036854775807L;
        }
        return jM1540b;
    }

    /* JADX INFO: renamed from: e */
    public static int m12035e(long j11) {
        if (j11 == 0) {
            return 0;
        }
        if (j11 == 1) {
            return 1;
        }
        if (j11 == 2) {
            return 2;
        }
        if (j11 == 3) {
            return 3;
        }
        if (j11 == 4) {
            return 4;
        }
        if (j11 == 5) {
            return 5;
        }
        return j11 == 6 ? 6 : 0;
    }

    /* JADX INFO: renamed from: f */
    public static C1010c0 m12036f(MediaDescriptionCompat mediaDescriptionCompat, boolean z9, boolean z11) {
        String str = mediaDescriptionCompat.f2247a;
        C1041q c1041q = new C1041q();
        C0216b c0216b = AbstractC0220f.f671b;
        C0231q c0231q = C0231q.f701e;
        List list = Collections.EMPTY_LIST;
        C0231q c0231q2 = C0231q.f701e;
        C1051v c1051v = new C1051v();
        C1057y c1057y = C1057y.f4783d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C0076d c0076d = new C0076d(2, false);
        c0076d.f178b = mediaDescriptionCompat.f2245H;
        C1057y c1057y2 = new C1057y(c0076d);
        C1019f0 c1019f0M12038h = m12038h(mediaDescriptionCompat, 0, z9, z11);
        C1045s c1045s = new C1045s(c1041q);
        C1053w c1053w = new C1053w(c1051v);
        if (c1019f0M12038h == null) {
            c1019f0M12038h = C1019f0.f4388J;
        }
        return new C1010c0(str2, c1045s, null, c1053w, c1019f0M12038h, c1057y2);
    }

    /* JADX INFO: renamed from: g */
    public static C1010c0 m12037g(String str, MediaMetadataCompat mediaMetadataCompat, int i11) {
        C1057y c1057y;
        C1041q c1041q = new C1041q();
        C0216b c0216b = AbstractC0220f.f671b;
        C0231q c0231q = C0231q.f701e;
        List list = Collections.EMPTY_LIST;
        C0231q c0231q2 = C0231q.f701e;
        C1051v c1051v = new C1051v();
        C1057y c1057y2 = C1057y.f4783d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = mediaMetadataCompat.f2254a.getCharSequence("android.media.metadata.MEDIA_URI");
        String string = charSequence != null ? charSequence.toString() : null;
        if (string != null) {
            C0076d c0076d = new C0076d(2, false);
            c0076d.f178b = Uri.parse(string);
            c1057y = new C1057y(c0076d);
        } else {
            c1057y = c1057y2;
        }
        C1019f0 c1019f0M12039i = m12039i(mediaMetadataCompat, i11);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        C1045s c1045s = new C1045s(c1041q);
        C1053w c1053w = new C1053w(c1051v);
        if (c1019f0M12039i == null) {
            c1019f0M12039i = C1019f0.f4388J;
        }
        return new C1010c0(str2, c1045s, null, c1053w, c1019f0M12039i, c1057y);
    }

    /* JADX INFO: renamed from: h */
    public static C1019f0 m12038h(MediaDescriptionCompat mediaDescriptionCompat, int i11, boolean z9, boolean z11) {
        RatingCompat ratingCompat;
        byte[] bArrM12032b;
        if (mediaDescriptionCompat == null) {
            return C1019f0.f4388J;
        }
        CharSequence charSequence = mediaDescriptionCompat.f2248b;
        C1016e0 c1016e0 = new C1016e0();
        c1016e0.f4351f = mediaDescriptionCompat.f2249c;
        c1016e0.f4352g = mediaDescriptionCompat.f2250d;
        c1016e0.f4358m = mediaDescriptionCompat.f2252f;
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                ratingCompat = new RatingCompat(i11, -1.0f);
                break;
            default:
                ratingCompat = null;
                break;
        }
        c1016e0.f4354i = m12041k(ratingCompat);
        Bitmap bitmap = mediaDescriptionCompat.f2251e;
        if (bitmap != null) {
            try {
                bArrM12032b = m12032b(bitmap);
            } catch (IOException e2) {
                AbstractC3927a.m11357h(e2, "LegacyConversions", "Failed to convert iconBitmap to artworkData");
                bArrM12032b = null;
            }
            c1016e0.f4356k = bArrM12032b == null ? null : (byte[]) bArrM12032b.clone();
            c1016e0.f4357l = 3;
        }
        Bundle bundle = mediaDescriptionCompat.f2253s;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            c1016e0.f4361p = Integer.valueOf(m12035e(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        c1016e0.f4362q = Boolean.valueOf(z9);
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            c1016e0.f4343G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            c1016e0.f4345I = AbstractC0220f.m522s(AbstractC0220f.m522s(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            c1016e0.f4346a = charSequence;
        } else {
            c1016e0.f4346a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            c1016e0.f4350e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            c1016e0.f4344H = bundle2;
        }
        c1016e0.f4363r = Boolean.valueOf(z11);
        return new C1019f0(c1016e0);
    }

    /* JADX INFO: renamed from: i */
    public static C1019f0 m12039i(MediaMetadataCompat mediaMetadataCompat, int i11) {
        RatingCompat ratingCompatM1544a;
        RatingCompat ratingCompatM1544a2;
        RatingCompat ratingCompat;
        String[] strArr;
        int i12;
        String string;
        String[] strArr2;
        Bitmap bitmap;
        if (mediaMetadataCompat == null) {
            return C1019f0.f4388J;
        }
        Bundle bundle = mediaMetadataCompat.f2254a;
        C1016e0 c1016e0 = new C1016e0();
        CharSequence charSequence = bundle.getCharSequence("android.media.metadata.TITLE");
        CharSequence charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        c1016e0.f4346a = charSequence != null ? charSequence : charSequence2;
        byte[] bArr = null;
        if (charSequence == null) {
            charSequence2 = null;
        }
        c1016e0.f4350e = charSequence2;
        c1016e0.f4351f = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
        c1016e0.f4352g = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        c1016e0.f4347b = bundle.getCharSequence("android.media.metadata.ARTIST");
        c1016e0.f4348c = bundle.getCharSequence("android.media.metadata.ALBUM");
        c1016e0.f4349d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        try {
            ratingCompatM1544a = RatingCompat.m1544a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e2) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e2);
            ratingCompatM1544a = null;
        }
        c1016e0.f4355j = m12041k(ratingCompatM1544a);
        int i13 = 0;
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long jM1540b = mediaMetadataCompat.m1540b("android.media.metadata.DURATION");
            if (jM1540b >= 0) {
                Long lValueOf = Long.valueOf(jM1540b);
                AbstractC3927a.m11352c(jM1540b >= 0);
                c1016e0.f4353h = lValueOf;
            }
        }
        try {
            ratingCompatM1544a2 = RatingCompat.m1544a(bundle.getParcelable("android.media.metadata.USER_RATING"));
            while (true) {
                if (i12 < 3) {
                    String str = strArr[i12];
                    if (bundle.containsKey(str)) {
                        CharSequence charSequence3 = bundle.getCharSequence(str);
                        if (charSequence3 != null) {
                            string = charSequence3.toString();
                        }
                    } else {
                        i12++;
                    }
                }
                string = null;
            }
            while (true) {
                if (i13 < 3) {
                    String str2 = strArr2[i13];
                    if (bundle.containsKey(str2)) {
                        try {
                            bitmap = (Bitmap) bundle.getParcelable(str2);
                        } catch (Exception e11) {
                            Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e11);
                            bitmap = null;
                        }
                    } else {
                        i13++;
                    }
                }
                bitmap = null;
            }
        } catch (Exception e12) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e12);
            ratingCompatM1544a2 = null;
        }
        AbstractC1038o0 abstractC1038o0M12041k = m12041k(ratingCompatM1544a2);
        if (abstractC1038o0M12041k != null) {
            c1016e0.f4354i = abstractC1038o0M12041k;
        } else {
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    ratingCompat = new RatingCompat(i11, -1.0f);
                    break;
                default:
                    ratingCompat = null;
                    break;
            }
            c1016e0.f4354i = m12041k(ratingCompat);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            c1016e0.f4364s = Integer.valueOf((int) mediaMetadataCompat.m1540b("android.media.metadata.YEAR"));
        }
        strArr = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.ART_URI"};
        i12 = 0;
        if (string != null) {
            c1016e0.f4358m = Uri.parse(string);
        }
        strArr2 = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART"};
        if (bitmap != null) {
            try {
                byte[] bArrM12032b = m12032b(bitmap);
                if (bArrM12032b != null) {
                    bArr = (byte[]) bArrM12032b.clone();
                }
                c1016e0.f4356k = bArr;
                c1016e0.f4357l = 3;
            } catch (IOException e13) {
                AbstractC3927a.m11357h(e13, "LegacyConversions", "Failed to convert artworkBitmap to artworkData");
            }
        }
        boolean zContainsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        c1016e0.f4362q = Boolean.valueOf(zContainsKey);
        if (zContainsKey) {
            c1016e0.f4361p = Integer.valueOf(m12035e(mediaMetadataCompat.m1540b("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            c1016e0.f4343G = Integer.valueOf((int) mediaMetadataCompat.m1540b("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        c1016e0.f4363r = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        AbstractC0239y it = f22585a.iterator();
        while (it.hasNext()) {
            bundle2.remove((String) it.next());
        }
        if (!bundle2.isEmpty()) {
            c1016e0.f4344H = bundle2;
        }
        return new C1019f0(c1016e0);
    }

    /* JADX INFO: renamed from: j */
    public static C1030k0 m12040j(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null || playbackStateCompat.f2270a != 7) {
            return null;
        }
        CharSequence charSequence = playbackStateCompat.f2276s;
        Bundle bundle = playbackStateCompat.f2269Q;
        String string = charSequence != null ? charSequence.toString() : null;
        int iM12042l = m12042l(playbackStateCompat.f2275f);
        if (iM12042l == -5) {
            iM12042l = StatusCodes.ERROR;
        } else if (iM12042l == -1) {
            iM12042l = 1000;
        }
        int i11 = iM12042l;
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        return new C1030k0(string, null, i11, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC1038o0 m12041k(RatingCompat ratingCompat) {
        if (ratingCompat == null) {
            return null;
        }
        float f11 = ratingCompat.f2282b;
        int i11 = ratingCompat.f2281a;
        switch (i11) {
            case 1:
                if (ratingCompat.m1546c()) {
                    return new C1035n(i11 == 1 && f11 == 1.0f);
                }
                return new C1035n();
            case 2:
                if (ratingCompat.m1546c()) {
                    return new C1044r0(i11 == 2 && f11 == 1.0f);
                }
                return new C1044r0();
            case 3:
                return ratingCompat.m1546c() ? new C1040p0(3, ratingCompat.m1545b()) : new C1040p0(3);
            case 4:
                return ratingCompat.m1546c() ? new C1040p0(4, ratingCompat.m1545b()) : new C1040p0(4);
            case 5:
                return ratingCompat.m1546c() ? new C1040p0(5, ratingCompat.m1545b()) : new C1040p0(5);
            case 6:
                if (!ratingCompat.m1546c()) {
                    return new C1028j0();
                }
                if (i11 != 6 || !ratingCompat.m1546c()) {
                    f11 = -1.0f;
                }
                return new C1028j0(f11);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m12042l(int i11) {
        switch (i11) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return LttEngineErrors.ERROR_INPAINTING_INITIALIZATION_FAILED;
            case 4:
                return LttEngineErrors.ERROR_INPAINTING_PROCESSING_FAILED;
            case 5:
                return LttEngineErrors.ERROR_INPAINTING_NOT_SUPPORTED;
            case 6:
                return LttEngineErrors.ERROR_INPAINTING_IMG_DECODING_FAILED;
            case 7:
                return LttEngineErrors.ERROR_INPAINTING_IMG_DIM_MISMATCH;
            case 8:
                return LttEngineErrors.ERROR_INPAINTING_RESOLUTION_NOT_SUPPORTED;
            case 9:
                return LttEngineErrors.ERROR_INPAINTING_VEX_MANAGER_NULL;
            case 10:
                return 1;
            case 11:
                return LttEngineErrors.ERROR_INPAINTING_INPUT_IMAGE_NULL;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m12043m(long j11, long j12) {
        return (j11 & j12) != 0;
    }
}
