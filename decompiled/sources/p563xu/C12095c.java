package p563xu;

import java.io.File;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xu.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12095c extends AbstractC12094b {

    /* JADX INFO: renamed from: b */
    public boolean f46014b;

    /* JADX INFO: renamed from: c */
    public File[] f46015c;

    /* JADX INFO: renamed from: d */
    public int f46016d;

    /* JADX INFO: renamed from: e */
    public boolean f46017e;

    @Override // p563xu.AbstractC12100h
    /* JADX INFO: renamed from: a */
    public final File mo21529a() {
        boolean z9 = this.f46017e;
        File file = this.f46025a;
        if (!z9 && this.f46015c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f46015c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f46017e = true;
            }
        }
        File[] fileArr = this.f46015c;
        if (fileArr == null || this.f46016d >= fileArr.length) {
            if (this.f46014b) {
                return null;
            }
            this.f46014b = true;
            return file;
        }
        AbstractC6405j.m14275c(fileArr);
        int i11 = this.f46016d;
        this.f46016d = i11 + 1;
        return fileArr[i11];
    }
}
