package p306m8;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: m8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7237a implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f30695a;

    public C7237a(String str) {
        this.f30695a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f30695a);
    }
}
