package com.samsung.android.app.settings.developermenu;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import p578y9.AbstractC12399fd;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/settings/developermenu/DeveloperMenuDataExtractor;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeveloperMenuDataExtractor {

    /* JADX INFO: renamed from: a */
    public static final DeveloperMenuDataExtractor f10074a = new DeveloperMenuDataExtractor();

    private DeveloperMenuDataExtractor() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5532a(ZipOutputStream zipOutputStream, File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            AbstractC12399fd.m21914a(fileInputStream, zipOutputStream);
            zipOutputStream.closeEntry();
            fileInputStream.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileInputStream, th2);
                throw th3;
            }
        }
    }
}
