package p563xu;

import java.io.File;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xu.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C12097e extends AbstractC12094b {

    /* JADX INFO: renamed from: b */
    public boolean f46019b;

    /* JADX INFO: renamed from: c */
    public File[] f46020c;

    /* JADX INFO: renamed from: d */
    public int f46021d;

    @Override // p563xu.AbstractC12100h
    /* JADX INFO: renamed from: a */
    public final File mo21529a() {
        boolean z9 = this.f46019b;
        File file = this.f46025a;
        if (!z9) {
            this.f46019b = true;
            return file;
        }
        File[] fileArr = this.f46020c;
        if (fileArr != null && this.f46021d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f46020c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f46020c;
        AbstractC6405j.m14275c(fileArr2);
        int i11 = this.f46021d;
        this.f46021d = i11 + 1;
        return fileArr2[i11];
    }
}
