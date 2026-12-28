package com.samsung.android.app.smartcapture.pinscreen.repository;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.pinscreen.model.FileSaveResponse;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinFileSaveTask;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastReason;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0139k;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/repository/ImageFileSaveFactory;", "Lcom/samsung/android/app/smartcapture/pinscreen/model/PinFileSaveTask;", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageFileSaveFactory implements PinFileSaveTask {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f13812d = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13813a;

    /* JADX INFO: renamed from: b */
    public final PinData f13814b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13815c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/repository/ImageFileSaveFactory$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ImageFileSaveFactory(Context context, PinData pinData) {
        AbstractC6405j.m14278f(context, "context");
        this.f13813a = context;
        this.f13814b = pinData;
        PinLogger.f13827a.getClass();
        this.f13815c = PinLogger.Companion.m6994a("ImageFileSaveImpl");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0218 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.samsung.android.app.smartcapture.baseutil.log.LoggerBase, com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.samsung.android.app.smartcapture.pinscreen.model.PinFileSaveTask
    /* JADX INFO: renamed from: a */
    public final FileSaveResponse mo6988a() throws Throwable {
        Throwable th2;
        ?? r11;
        int i11;
        FileSaveResponse fileSaveResponse;
        ?? r12;
        Bitmap bitmapDecodeFile;
        int i12;
        boolean z9;
        ?? r13;
        Throwable th3;
        boolean zCompress;
        PinData pinData = this.f13814b;
        String str = pinData.f13768a;
        FileSaveResponse fileSaveResponse2 = new FileSaveResponse(false, "");
        Context context = this.f13813a;
        File file = new File(MediaSaveUtil.m6422e(context));
        if (!file.exists() && !file.mkdirs()) {
            return fileSaveResponse2;
        }
        String strM6431a = MediaUtils.m6431a(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM6412n = FileUtils.m6412n(jCurrentTimeMillis, SmartCaptureConstants.f13410b, pinData.f13778k);
        String str2 = file.getPath() + File.separator + strM6412n + (AbstractC6405j.m14274b(strM6431a, "image/jpeg") ? ".jpg" : ".png");
        ?? M162n = AbstractC0073a.m162n("imageFileName : ", strM6412n, " imageFilePath : ", str2);
        ?? r14 = this.f13815c;
        r14.mo6511c(M162n, new Object[0]);
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", strM6412n);
                contentValues.put("_display_name", strM6412n);
                contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(jCurrentTimeMillis));
                contentValues.put(IParameterKey.MIME_TYPE, strM6431a);
                contentValues.put("media_type", (Integer) 1);
                contentValues.put("is_pending", (Integer) 1);
                Uri uriM6426i = MediaSaveUtil.m6426i(context, contentValues);
                M162n = new Object[0];
                r14.mo6511c("imageUri : " + uriM6426i, M162n);
                File file2 = new File(str);
                if (file2.exists()) {
                    try {
                        bitmapDecodeFile = BitmapFactory.decodeFile(file2.getAbsolutePath());
                    } catch (Exception e2) {
                        e = e2;
                        M162n = 0;
                        try {
                            i11 = 0;
                            r14.mo6510b(e.toString(), new Object[0]);
                            fileSaveResponse = fileSaveResponse2;
                            r12 = M162n;
                            if (r12 != 0) {
                                return fileSaveResponse;
                            }
                            try {
                                r12.close();
                                return fileSaveResponse;
                            } catch (IOException e11) {
                                r14.mo6510b(e11.toString(), new Object[i11]);
                                return fileSaveResponse;
                            }
                        } catch (Exception e12) {
                            r14.mo6510b(e12.toString(), new Object[0]);
                            if (M162n != 0) {
                                try {
                                    M162n.close();
                                } catch (IOException e13) {
                                    r14.mo6510b(e13.toString(), new Object[0]);
                                }
                            }
                            return fileSaveResponse2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        r11 = 0;
                        if (r11 != 0) {
                            throw th2;
                        }
                        try {
                            r11.close();
                            throw th2;
                        } catch (IOException e14) {
                            r14.mo6510b(e14.toString(), new Object[0]);
                            throw th2;
                        }
                    }
                } else {
                    bitmapDecodeFile = null;
                }
                try {
                    try {
                        try {
                            FileStream fileStream = new FileStream(context, uriM6426i, null);
                            try {
                                FileOutputStream fileOutputStream = fileStream.f13103b;
                                try {
                                    if (bitmapDecodeFile == null || fileOutputStream == null) {
                                        r14.mo6510b("output stream or bitmap is null", new Object[0]);
                                        zCompress = false;
                                    } else {
                                        zCompress = bitmapDecodeFile.compress(AbstractC6405j.m14274b(strM6431a, "image/jpeg") ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                    }
                                    r14.m6514d("isImageCompressed : " + zCompress, new Object[0]);
                                    if (zCompress) {
                                        AbstractC6405j.m14276d(fileOutputStream, "null cannot be cast to non-null type java.io.FileOutputStream");
                                        fileOutputStream.getChannel().position(0L);
                                        AbstractC6405j.m14275c(bitmapDecodeFile);
                                        ImageUtils.m6480q(fileStream, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), jCurrentTimeMillis);
                                        ParcelFileDescriptor parcelFileDescriptor = fileStream.f13102a;
                                        AbstractC6405j.m14277e(parcelFileDescriptor, "getParcelFileDescriptor(...)");
                                        ImageUtils.m6467d(parcelFileDescriptor, "Smart select", context);
                                    }
                                    fileStream.close();
                                    z9 = zCompress;
                                    i12 = 0;
                                    r13 = fileOutputStream;
                                } catch (Throwable th5) {
                                    th3 = th5;
                                    try {
                                        throw th3;
                                    } catch (Throwable th6) {
                                        AbstractC12417gd.m21935a(fileStream, th3);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                th3 = th7;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            i11 = 0;
                            r14.mo6510b(e.toString(), new Object[0]);
                            fileSaveResponse = fileSaveResponse2;
                            r12 = M162n;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        M162n = 0;
                        i12 = 0;
                        r14.mo6510b(e.toString(), new Object[0]);
                        z9 = false;
                        r13 = M162n;
                    } catch (NullPointerException e17) {
                        e = e17;
                        M162n = 0;
                        r14.mo6510b(e.toString(), new Object[0]);
                        i12 = 0;
                        z9 = false;
                        r13 = M162n;
                    }
                } catch (IOException e18) {
                    e = e18;
                    i12 = 0;
                    r14.mo6510b(e.toString(), new Object[0]);
                    z9 = false;
                    r13 = M162n;
                } catch (NullPointerException e19) {
                    e = e19;
                    r14.mo6510b(e.toString(), new Object[0]);
                    i12 = 0;
                    z9 = false;
                    r13 = M162n;
                }
                if (z9) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", Integer.valueOf(i12));
                    context.getContentResolver().update(uriM6426i, contentValues2, null, null);
                    C2paEmbedder.m6449e(context, str2, C2paProvenance.PIN, new RunnableC0139k(contentValues, str2, context.getApplicationContext(), this, 1));
                    ToastHelper toastHelper = ToastHelper.f13831a;
                    ToastReason toastReason = ToastReason.IMAGE_SAVED;
                    toastHelper.getClass();
                    ToastHelper.m7000a(context, toastReason);
                    new SmartSelectNotification(context).m6554d(ImageUtils.m6472i(str), MediaUtils.m6431a(str), str2);
                    fileSaveResponse = new FileSaveResponse(true, str2);
                } else {
                    context.getContentResolver().delete(uriM6426i, null, null);
                    fileSaveResponse = fileSaveResponse2;
                }
                i11 = 0;
                r12 = r13;
            } catch (Throwable th8) {
                th2 = th8;
                r11 = M162n;
                if (r11 != 0) {
                    throw th2;
                }
                r11.close();
                throw th2;
            }
        } catch (Exception e21) {
            e = e21;
            M162n = 0;
        } catch (Throwable th9) {
            th2 = th9;
            r11 = 0;
        }
        if (r12 != 0) {
            return fileSaveResponse;
        }
        r12.close();
        return fileSaveResponse;
    }
}
