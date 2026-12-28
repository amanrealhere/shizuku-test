package com.sec.spac.core.domain.model.tuf;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p566xx.AbstractC12151a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufArtifactFile;", "", "", "path", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "rawContent", "[B", "b", "()[B", "localPath", "getLocalPath", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufArtifactFile {
    private final String localPath;
    private final String path;
    private final byte[] rawContent;

    public TufArtifactFile(String path, byte[] rawContent, String localPath) {
        AbstractC6405j.m14278f(path, "path");
        AbstractC6405j.m14278f(rawContent, "rawContent");
        AbstractC6405j.m14278f(localPath, "localPath");
        this.path = path;
        this.rawContent = rawContent;
        this.localPath = localPath;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getRawContent() {
        return this.rawContent;
    }

    /* JADX INFO: renamed from: c */
    public final String m10331c() {
        byte[] bArr = this.rawContent;
        AbstractC6405j.m14278f(bArr, "<this>");
        return new String(bArr, AbstractC12151a.f46090a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!TufArtifactFile.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.tuf.TufArtifactFile");
        return AbstractC6405j.m14274b(this.path, ((TufArtifactFile) obj).path);
    }

    public final int hashCode() {
        return this.path.hashCode();
    }

    public final String toString() {
        String str = this.path;
        String string = Arrays.toString(this.rawContent);
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("TufArtifactFile(path=", str, ", rawContent=", string, ", localPath="), this.localPath, ")");
    }
}
