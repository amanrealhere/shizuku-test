package com.samsung.android.app.smartcapture.aiassist.controller.objectcapture;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureWrapper;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p522w9.AbstractC11229oe;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/objectcapture/ObjectCaptureDataManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectCaptureDataManager {

    /* JADX INFO: renamed from: a */
    public final Context f11519a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11520b;

    /* JADX INFO: renamed from: c */
    public final ObjectCaptureDrawHelperWrapper f11521c;

    /* JADX INFO: renamed from: d */
    public Uri f11522d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/objectcapture/ObjectCaptureDataManager$Companion;", "", "<init>", "()V", "UNSELECTED_INDEX", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ObjectCaptureDataManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f11519a = context;
        Logger.f13199a.getClass();
        this.f11520b = Logger.Companion.m6513b("ObjectCaptureDataManager");
        ObjectCaptureDrawHelper objectCaptureDrawHelper = new ObjectCaptureWrapper(context).f17624a.getObjectCaptureDrawHelper(context);
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = new ObjectCaptureDrawHelperWrapper();
        objectCaptureDrawHelperWrapper.f17623a = objectCaptureDrawHelper;
        this.f11521c = objectCaptureDrawHelperWrapper;
        this.f11522d = Uri.EMPTY;
    }

    /* JADX INFO: renamed from: a */
    public final void m5874a(Context context, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        File file = new File(context.getFilesDir(), "folderForObjectCapture");
        if (file.exists() || file.mkdir()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
            String absolutePath = new File(file, "CLIP_IMAGE.png").getAbsolutePath();
            AbstractC6405j.m14277e(absolutePath, "getAbsolutePath(...)");
            LoggerBase loggerBase = this.f11520b;
            File file3 = new File(absolutePath);
            try {
                FileStream fileStream = new FileStream(file3);
                try {
                    FileOutputStream fileOutputStream = fileStream.f13103b;
                    if (bitmap.compress(Bitmap.CompressFormat.PNG, 0, fileOutputStream)) {
                        AbstractC6405j.m14276d(fileOutputStream, "null cannot be cast to non-null type java.io.FileOutputStream");
                        fileOutputStream.getChannel().position(0L);
                        ImageUtils.m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), System.currentTimeMillis());
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(fileStream, th2);
                        throw th3;
                    }
                }
            } catch (IllegalArgumentException e2) {
                loggerBase.mo6509a(AbstractC11229oe.m20519b(e2), new Object[0]);
                file3 = null;
            } catch (Exception e11) {
                loggerBase.mo6509a(AbstractC11229oe.m20519b(e11), new Object[0]);
                file3 = null;
            }
            if (file3 == null) {
                return;
            }
            C2paEmbedder.m6451g(context, file3.getAbsolutePath(), C2paProvenance.AI_SELECT, null);
            this.f11522d = MediaUtils.m6436f(context, file3, AbstractC7333p.m15780j("com.android.systemui", "com.android.intentresolver"));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5875b(ObjectResult objectResult, int i11) {
        Context context = this.f11519a;
        if (i11 == -1) {
            m5874a(context, objectResult.getOutput().getObjBitmap());
        } else {
            m5874a(context, objectResult.getObjectResult(i11).getObjBitmap());
        }
    }
}
