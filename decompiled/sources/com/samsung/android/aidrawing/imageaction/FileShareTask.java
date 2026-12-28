package com.samsung.android.aidrawing.imageaction;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import androidx.core.content.FileProvider;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.utils.FileUtils;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imageaction/FileShareTask;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileShareTask {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f8964a;

    /* JADX INFO: renamed from: b */
    public final Bitmap f8965b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f8966c;

    /* JADX INFO: renamed from: d */
    public final String f8967d;

    /* JADX INFO: renamed from: e */
    public Uri f8968e;

    /* JADX INFO: renamed from: f */
    public File f8969f;

    public FileShareTask(DrawingActivity drawingActivity, Bitmap bitmap) {
        this.f8964a = drawingActivity;
        this.f8965b = bitmap;
        Logger.f8663a.getClass();
        this.f8966c = Logger.Companion.m4849a("FileShareTask");
        this.f8967d = "com.android.intentresolver";
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0284 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x0199  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0212  */
    /* JADX WARN: Code duplicated, block: B:94:0x0218  */
    /* JADX WARN: Code duplicated, block: B:95:0x0230  */
    /* JADX WARN: Code duplicated, block: B:99:0x0269  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0230, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final void m4933a() throws Throwable {
        String str;
        File file;
        Throwable th2;
        boolean zCompress;
        FileOutputStream fileOutputStream;
        Uri uriM4934b;
        File file2;
        Uri uri;
        Intent intent;
        long statSize;
        String str2;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        DrawingActivity drawingActivity = this.f8964a;
        LoggerBase loggerBase = this.f8966c;
        FileOutputStream fileOutputStream2 = null;
        Bitmap bitmap = this.f8965b;
        if (bitmap != null) {
            File file3 = this.f8969f;
            try {
                try {
                    try {
                        if (file3 == null || !file3.exists()) {
                            loggerBase.m4850a("createTempFolder()", new Object[0]);
                            File file4 = new File(AbstractC10177l0.m19442h(drawingActivity.getFilesDir().getAbsolutePath(), File.separator, Environment.DIRECTORY_PICTURES));
                            this.f8969f = file4;
                            if (!file4.exists()) {
                                File file5 = this.f8969f;
                                AbstractC6405j.m14275c(file5);
                                if (!file5.mkdirs()) {
                                    loggerBase.m4852c("createTempFolder() Default Save Path Creation Error", new Object[0]);
                                }
                                this.f8968e = uriM4934b;
                                if (uriM4934b == null) {
                                    loggerBase.m4852c("executeShareFile() : savedUri is null.", new Object[0]);
                                    return;
                                }
                                file2 = this.f8969f;
                                if (file2 != null && !file2.delete()) {
                                    File file6 = this.f8969f;
                                    AbstractC6405j.m14275c(file6);
                                    loggerBase.m4852c(AbstractC2834b.m8493j("executeShareFile() : ", file6.getAbsolutePath(), " failed to delete temp folder"), new Object[0]);
                                }
                                uri = this.f8968e;
                                intent = new Intent("android.intent.action.SEND");
                                intent.setFlags(268435459);
                                intent.setType("image/jpeg");
                                if (uri != null) {
                                    intent.putExtra("android.intent.extra.STREAM", uri);
                                }
                                Bundle bundle = new Bundle();
                                FileUtils fileUtils = FileUtils.f9329a;
                                Uri uri2 = this.f8968e;
                                AbstractC6405j.m14275c(uri2);
                                fileUtils.getClass();
                                LoggerBase loggerBase2 = FileUtils.f9330b;
                                statSize = 0;
                                try {
                                    parcelFileDescriptorOpenFileDescriptor = drawingActivity.getContentResolver().openFileDescriptor(uri2, "r");
                                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                                        try {
                                            statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, null);
                                } catch (IOException e2) {
                                    loggerBase2.m4852c("getFileSize() " + e2, new Object[0]);
                                }
                                loggerBase2.m4853d(AbstractC8471a.m17547h(statSize, "getFileSizeUnit fileSize="), new Object[0]);
                                if (statSize > 1048576) {
                                    str2 = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1048576) * 0.01d)}, 1));
                                } else if (statSize > 1024) {
                                    str2 = String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1024) * 0.01d)}, 1));
                                } else {
                                    str2 = statSize + " B";
                                }
                                Intent intentCreateChooser = Intent.createChooser(intent, null);
                                intentCreateChooser.setFlags(268435456);
                                intentCreateChooser.putExtra("sem_extra_chooser_enable_large_preview", true);
                                intentCreateChooser.putExtra("sem_extra_chooser_show_delete_after_sharing", false);
                                intentCreateChooser.putExtra("sem_extra_chooser_content_size", str2);
                                intentCreateChooser.putExtra("from", "ai_drawing");
                                intentCreateChooser.putExtras(bundle);
                                drawingActivity.startActivity(intentCreateChooser);
                            }
                        }
                        if (zCompress) {
                            try {
                                try {
                                    uriM4934b = m4934b(file);
                                    if (uriM4934b == null) {
                                        try {
                                            loggerBase.m4850a("getShareImagePath() ShareImageUri is null", new Object[0]);
                                        } catch (IOException e11) {
                                            e = e11;
                                            loggerBase.m4852c("getShareImagePath() " + e, new Object[0]);
                                            if (!zCompress) {
                                                loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                                            }
                                            if (fileOutputStream != null) {
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException e12) {
                                                    loggerBase.m4852c("getShareImagePath() " + e12, new Object[0]);
                                                }
                                            }
                                        }
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                    uriM4934b = null;
                                    loggerBase.m4852c("getShareImagePath() " + e, new Object[0]);
                                    if (!zCompress && file.exists() && !file.delete()) {
                                        loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                }
                                this.f8968e = uriM4934b;
                                if (uriM4934b == null) {
                                    loggerBase.m4852c("executeShareFile() : savedUri is null.", new Object[0]);
                                    return;
                                }
                                file2 = this.f8969f;
                                if (file2 != null) {
                                    File file7 = this.f8969f;
                                    AbstractC6405j.m14275c(file7);
                                    loggerBase.m4852c(AbstractC2834b.m8493j("executeShareFile() : ", file7.getAbsolutePath(), " failed to delete temp folder"), new Object[0]);
                                }
                                uri = this.f8968e;
                                intent = new Intent("android.intent.action.SEND");
                                intent.setFlags(268435459);
                                intent.setType("image/jpeg");
                                if (uri != null) {
                                    intent.putExtra("android.intent.extra.STREAM", uri);
                                }
                                Bundle bundle2 = new Bundle();
                                FileUtils fileUtils2 = FileUtils.f9329a;
                                Uri uri3 = this.f8968e;
                                AbstractC6405j.m14275c(uri3);
                                fileUtils2.getClass();
                                LoggerBase loggerBase3 = FileUtils.f9330b;
                                statSize = 0;
                                parcelFileDescriptorOpenFileDescriptor = drawingActivity.getContentResolver().openFileDescriptor(uri3, "r");
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                                }
                                AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, null);
                                loggerBase3.m4853d(AbstractC8471a.m17547h(statSize, "getFileSizeUnit fileSize="), new Object[0]);
                                if (statSize > 1048576) {
                                    str2 = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1048576) * 0.01d)}, 1));
                                } else if (statSize > 1024) {
                                    str2 = String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1024) * 0.01d)}, 1));
                                } else {
                                    str2 = statSize + " B";
                                }
                                Intent intentCreateChooser2 = Intent.createChooser(intent, null);
                                intentCreateChooser2.setFlags(268435456);
                                intentCreateChooser2.putExtra("sem_extra_chooser_enable_large_preview", true);
                                intentCreateChooser2.putExtra("sem_extra_chooser_show_delete_after_sharing", false);
                                intentCreateChooser2.putExtra("sem_extra_chooser_content_size", str2);
                                intentCreateChooser2.putExtra("from", "ai_drawing");
                                intentCreateChooser2.putExtras(bundle2);
                                drawingActivity.startActivity(intentCreateChooser2);
                            } catch (Throwable th5) {
                                th2 = th5;
                                fileOutputStream2 = fileOutputStream;
                                if (!zCompress && file.exists() && !file.delete()) {
                                    loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                                }
                                if (fileOutputStream2 == null) {
                                    throw th2;
                                }
                                try {
                                    fileOutputStream2.close();
                                    throw th2;
                                } catch (IOException e14) {
                                    loggerBase.m4852c("getShareImagePath() " + e14, new Object[0]);
                                    throw th2;
                                }
                            }
                        }
                        uriM4934b = null;
                        fileOutputStream.close();
                    } catch (IOException e15) {
                        loggerBase.m4852c("getShareImagePath() " + e15, new Object[0]);
                    }
                    zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    if (!zCompress && file.exists() && !file.delete()) {
                        loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                    }
                } catch (IOException e16) {
                    e = e16;
                    zCompress = false;
                } catch (Throwable th6) {
                    th2 = th6;
                    zCompress = false;
                    fileOutputStream2 = fileOutputStream;
                    if (!zCompress) {
                        loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                    }
                    if (fileOutputStream2 == null) {
                        throw th2;
                    }
                    fileOutputStream2.close();
                    throw th2;
                }
                fileOutputStream = new FileOutputStream(str);
            } catch (IOException e17) {
                e = e17;
                zCompress = false;
                fileOutputStream = null;
                uriM4934b = null;
            } catch (Throwable th7) {
                th2 = th7;
                zCompress = false;
                if (!zCompress) {
                    loggerBase.m4852c(AbstractC2834b.m8493j("getShareImagePath() ", file.getAbsolutePath(), " failed to delete imageFile"), new Object[0]);
                }
                if (fileOutputStream2 == null) {
                    throw th2;
                }
                fileOutputStream2.close();
                throw th2;
            }
            String str3 = new SimpleDateFormat("yyyyMMDD-HHmmss").format(new Date(System.currentTimeMillis()));
            File file8 = this.f8969f;
            AbstractC6405j.m14275c(file8);
            str = file8.getPath() + "/" + String.format("sketch_to_image_%s", Arrays.copyOf(new Object[]{str3}, 1)) + ".jpg";
            file = new File(str);
            this.f8968e = uriM4934b;
            if (uriM4934b == null) {
                loggerBase.m4852c("executeShareFile() : savedUri is null.", new Object[0]);
                return;
            }
            file2 = this.f8969f;
            if (file2 != null) {
                File file9 = this.f8969f;
                AbstractC6405j.m14275c(file9);
                loggerBase.m4852c(AbstractC2834b.m8493j("executeShareFile() : ", file9.getAbsolutePath(), " failed to delete temp folder"), new Object[0]);
            }
            uri = this.f8968e;
            intent = new Intent("android.intent.action.SEND");
            intent.setFlags(268435459);
            intent.setType("image/jpeg");
            if (uri != null) {
                intent.putExtra("android.intent.extra.STREAM", uri);
            }
            Bundle bundle3 = new Bundle();
            FileUtils fileUtils3 = FileUtils.f9329a;
            Uri uri4 = this.f8968e;
            AbstractC6405j.m14275c(uri4);
            fileUtils3.getClass();
            LoggerBase loggerBase4 = FileUtils.f9330b;
            statSize = 0;
            parcelFileDescriptorOpenFileDescriptor = drawingActivity.getContentResolver().openFileDescriptor(uri4, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
            }
            AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, null);
            loggerBase4.m4853d(AbstractC8471a.m17547h(statSize, "getFileSizeUnit fileSize="), new Object[0]);
            if (statSize > 1048576) {
                str2 = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1048576) * 0.01d)}, 1));
            } else if (statSize > 1024) {
                str2 = String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1024) * 0.01d)}, 1));
            } else {
                str2 = statSize + " B";
            }
            Intent intentCreateChooser3 = Intent.createChooser(intent, null);
            intentCreateChooser3.setFlags(268435456);
            intentCreateChooser3.putExtra("sem_extra_chooser_enable_large_preview", true);
            intentCreateChooser3.putExtra("sem_extra_chooser_show_delete_after_sharing", false);
            intentCreateChooser3.putExtra("sem_extra_chooser_content_size", str2);
            intentCreateChooser3.putExtra("from", "ai_drawing");
            intentCreateChooser3.putExtras(bundle3);
            drawingActivity.startActivity(intentCreateChooser3);
        }
        loggerBase.m4852c("getSharedImagePath() sharedBitmap is null.", new Object[0]);
        uriM4934b = null;
        this.f8968e = uriM4934b;
        if (uriM4934b == null) {
            loggerBase.m4852c("executeShareFile() : savedUri is null.", new Object[0]);
            return;
        }
        file2 = this.f8969f;
        if (file2 != null) {
            File file10 = this.f8969f;
            AbstractC6405j.m14275c(file10);
            loggerBase.m4852c(AbstractC2834b.m8493j("executeShareFile() : ", file10.getAbsolutePath(), " failed to delete temp folder"), new Object[0]);
        }
        uri = this.f8968e;
        intent = new Intent("android.intent.action.SEND");
        intent.setFlags(268435459);
        intent.setType("image/jpeg");
        if (uri != null) {
            intent.putExtra("android.intent.extra.STREAM", uri);
        }
        Bundle bundle4 = new Bundle();
        FileUtils fileUtils4 = FileUtils.f9329a;
        Uri uri5 = this.f8968e;
        AbstractC6405j.m14275c(uri5);
        fileUtils4.getClass();
        LoggerBase loggerBase5 = FileUtils.f9330b;
        statSize = 0;
        parcelFileDescriptorOpenFileDescriptor = drawingActivity.getContentResolver().openFileDescriptor(uri5, "r");
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
        }
        AbstractC12417gd.m21935a(parcelFileDescriptorOpenFileDescriptor, null);
        loggerBase5.m4853d(AbstractC8471a.m17547h(statSize, "getFileSizeUnit fileSize="), new Object[0]);
        if (statSize > 1048576) {
            str2 = String.format("%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1048576) * 0.01d)}, 1));
        } else if (statSize > 1024) {
            str2 = String.format("%.2f KB", Arrays.copyOf(new Object[]{Double.valueOf(((statSize * ((long) 100)) / 1024) * 0.01d)}, 1));
        } else {
            str2 = statSize + " B";
        }
        Intent intentCreateChooser4 = Intent.createChooser(intent, null);
        intentCreateChooser4.setFlags(268435456);
        intentCreateChooser4.putExtra("sem_extra_chooser_enable_large_preview", true);
        intentCreateChooser4.putExtra("sem_extra_chooser_show_delete_after_sharing", false);
        intentCreateChooser4.putExtra("sem_extra_chooser_content_size", str2);
        intentCreateChooser4.putExtra("from", "ai_drawing");
        intentCreateChooser4.putExtras(bundle4);
        drawingActivity.startActivity(intentCreateChooser4);
    }

    /* JADX INFO: renamed from: b */
    public final Uri m4934b(File file) throws IOException {
        DrawingActivity drawingActivity = this.f8964a;
        Uri uriM814d = FileProvider.m814d(drawingActivity, file, drawingActivity.getApplicationContext().getPackageName() + ".fileprovider");
        if (uriM814d != null) {
            drawingActivity.grantUriPermission(this.f8967d, uriM814d, 3);
            this.f8966c.m4850a("getUriForImageSharing() Granted URI permission for sharing:" + uriM814d, new Object[0]);
        }
        return uriM814d;
    }
}
