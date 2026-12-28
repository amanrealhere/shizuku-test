package com.samsung.android.app.smartcapture.aiassist.repository.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IFormat;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11726g0;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepositoryImpl;", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepository;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageFileRepositoryImpl implements ImageFileRepository {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f12157b = 0;

    /* JADX INFO: renamed from: a */
    public final Context f12158a;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/repository/image/ImageFileRepositoryImpl$Companion;", "", "<init>", "()V", "TAG", "", "TEMP_SHARE_FILE_NAME", "PREFIX_SCREENSHOT", "REMAINING_SHARE_IMAGE_COUNT", "", "NO_RECENT_FILTER", "ONE_HOUR_IN_MILLIS", "", "ONE_MINUTE_IN_MILLIS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ImageFileRepositoryImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f12158a = context;
    }

    /* JADX INFO: renamed from: b */
    public static void m6014b(int i11, long j11, String str, final String str2) {
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: zh.a
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        int i12 = ImageFileRepositoryImpl.f12157b;
                        if (file2.isFile()) {
                            String name = file2.getName();
                            AbstractC6405j.m14277e(name, "getName(...)");
                            if (AbstractC12172v.m21694o(name, str2, false)) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
                Iterable iterableM15681O = fileArrListFiles != null ? AbstractC7329l.m15681O(fileArrListFiles) : C7339v.f30921a;
                long jCurrentTimeMillis = System.currentTimeMillis() - j11;
                ArrayList<File> arrayList = new ArrayList();
                for (Object obj : iterableM15681O) {
                    if (((File) obj).lastModified() < jCurrentTimeMillis) {
                        arrayList.add(obj);
                    }
                }
                if (i11 != -1) {
                    List listM15755q0 = AbstractC7332o.m15755q0(AbstractC7332o.m15754p0(iterableM15681O, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl$cleanupDirectory$$inlined$sortedByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            return AbstractC11726g0.m21021b(Long.valueOf(((File) obj3).lastModified()), Long.valueOf(((File) obj2).lastModified()));
                        }
                    }), i11);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        File file2 = (File) obj2;
                        if (!listM15755q0.isEmpty()) {
                            Iterator it = listM15755q0.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (!AbstractC6405j.m14274b(((File) it.next()).getAbsolutePath(), file2.getAbsolutePath()));
                        }
                        arrayList2.add(obj2);
                    }
                    arrayList = arrayList2;
                }
                if (arrayList.isEmpty()) {
                    Log.m6501a("ImageFileRepositoryImpl", "No old " + str2 + " files found");
                    return;
                }
                int i12 = 0;
                for (File file3 : arrayList) {
                    if (file3.delete()) {
                        Log.m6501a("ImageFileRepositoryImpl", "Deleted old file: " + file3.getName());
                        i12++;
                    } else {
                        Log.m6507g("ImageFileRepositoryImpl", "Failed to delete file: " + file3.getName());
                    }
                }
                Log.m6501a("ImageFileRepositoryImpl", "deleted " + i12 + " file(s)");
                return;
            }
            Log.m6501a("ImageFileRepositoryImpl", "Directory does not exist or is not a directory: ".concat(str));
        } catch (Exception e2) {
            Log.m6502b("ImageFileRepositoryImpl", "Error cleaning up " + str2 + " files: " + e2);
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepository
    /* JADX INFO: renamed from: a */
    public final void mo6013a() {
        String strM6726k = CaptureUtils.m6726k(this.f12158a);
        AbstractC6405j.m14277e(strM6726k, "getScreenShotDirPath(...)");
        m6014b(-1, 60000L, strM6726k, "Screenshot_");
    }

    /* JADX INFO: renamed from: c */
    public final String m6015c(boolean z9) {
        Context context = this.f12158a;
        String strM6727l = CaptureUtils.m6727l(context, false);
        String str = (ImageUtils.m6478o(context) || z9) ? "png" : "jpg";
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = File.separator;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM6727l);
        sb2.append(str2);
        sb2.append("ai_select_for_sharing_");
        sb2.append(jCurrentTimeMillis);
        return AbstractC0073a.m167s(sb2, ".", str);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX INFO: renamed from: d */
    public final Response m6016d(Bitmap bitmap, String filePath) {
        Bitmap.CompressFormat compressFormat;
        Object objM20541a;
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(filePath, "filePath");
        StringBuilder sbM8502s = AbstractC2834b.m8502s("saveBitmapAsFile, bitmap.wh: ", "-", ", filePath: ", bitmap.getWidth(), bitmap.getHeight());
        sbM8502s.append(filePath);
        Log.m6504d("ImageFileRepositoryImpl", sbM8502s.toString());
        File file = new File(filePath);
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return new Response(false, "Parent directory is null");
        }
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            return new Response(false, "Failed to create parent directory");
        }
        String lowerCase = AbstractC12102j.m21533c(file).toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 105441) {
            if (iHashCode != 111145) {
                if (iHashCode != 3268712 || lowerCase.equals(IFormat.FORMAT_JPEG)) {
                    compressFormat = Bitmap.CompressFormat.JPEG;
                }
            } else if (lowerCase.equals("png")) {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else if (lowerCase.equals("jpg")) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean zCompress = bitmap.compress(compressFormat, 100, fileOutputStream);
                fileOutputStream.close();
                objM20541a = Boolean.valueOf(zCompress);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objM20541a = AbstractC11267qe.m20541a(th4);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            return new Response(false, AbstractC0073a.m163o("Failed to save bitmap as file, ", thM14262a));
        }
        String strM6727l = CaptureUtils.m6727l(this.f12158a, false);
        AbstractC6405j.m14277e(strM6727l, "getScreenShotDirPath(...)");
        m6014b(3, 3600000L, strM6727l, "ai_select_for_sharing");
        return new Response(true, "Saved as ".concat(filePath));
    }
}
