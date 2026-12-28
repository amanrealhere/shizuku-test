package com.sec.spac.core.domain.model.tuf;

import java.time.Instant;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u000bR#\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020'0!8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R#\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0!8\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R#\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020-0!8\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&¨\u00060"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataRole;", "role", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataRole;", "i", "()Lcom/sec/spac/core/domain/model/tuf/TufMetadataRole;", "", "fileName", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "version", "I", "m", "()I", "specVersion", "k", "Ljava/time/Instant;", "expires", "Ljava/time/Instant;", "b", "()Ljava/time/Instant;", "rawJson", "h", "", "rawBytes", "[B", "g", "()[B", "localPath", "e", "", "Lcom/sec/spac/core/domain/model/tuf/TufKey;", "keys", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "Lcom/sec/spac/core/domain/model/tuf/TufRoleDelegation;", "roleDelegations", "j", "Lcom/sec/spac/core/domain/model/tuf/TufFileMeta;", "meta", "f", "Lcom/sec/spac/core/domain/model/tuf/TufTargetInfo;", "targets", "l", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufSignedMetadata {
    private final Instant expires;
    private final String fileName;
    private final Map<String, TufKey> keys;
    private final String localPath;
    private final Map<String, TufFileMeta> meta;
    private final byte[] rawBytes;
    private final String rawJson;
    private final TufMetadataRole role;
    private final Map<String, TufRoleDelegation> roleDelegations;
    private final String specVersion;
    private final Map<String, TufTargetInfo> targets;
    private final int version;

    public TufSignedMetadata(TufMetadataRole role, String fileName, int i11, String str, Instant instant, String str2, byte[] bArr, String str3, Map keys, Map roleDelegations, Map meta, Map targets) {
        AbstractC6405j.m14278f(role, "role");
        AbstractC6405j.m14278f(fileName, "fileName");
        AbstractC6405j.m14278f(keys, "keys");
        AbstractC6405j.m14278f(roleDelegations, "roleDelegations");
        AbstractC6405j.m14278f(meta, "meta");
        AbstractC6405j.m14278f(targets, "targets");
        this.role = role;
        this.fileName = fileName;
        this.version = i11;
        this.specVersion = str;
        this.expires = instant;
        this.rawJson = str2;
        this.rawBytes = bArr;
        this.localPath = str3;
        this.keys = keys;
        this.roleDelegations = roleDelegations;
        this.meta = meta;
        this.targets = targets;
    }

    /* JADX INFO: renamed from: a */
    public static TufSignedMetadata m10364a(TufSignedMetadata tufSignedMetadata, String str, String str2, int i11) {
        TufMetadataRole role = tufSignedMetadata.role;
        if ((i11 & 2) != 0) {
            str = tufSignedMetadata.fileName;
        }
        String fileName = str;
        int i12 = tufSignedMetadata.version;
        String str3 = tufSignedMetadata.specVersion;
        Instant instant = tufSignedMetadata.expires;
        String rawJson = tufSignedMetadata.rawJson;
        byte[] rawBytes = tufSignedMetadata.rawBytes;
        String str4 = (i11 & 128) != 0 ? tufSignedMetadata.localPath : str2;
        Map<String, TufKey> keys = tufSignedMetadata.keys;
        Map<String, TufRoleDelegation> roleDelegations = tufSignedMetadata.roleDelegations;
        Map<String, TufFileMeta> meta = tufSignedMetadata.meta;
        Map<String, TufTargetInfo> targets = tufSignedMetadata.targets;
        tufSignedMetadata.getClass();
        AbstractC6405j.m14278f(role, "role");
        AbstractC6405j.m14278f(fileName, "fileName");
        AbstractC6405j.m14278f(rawJson, "rawJson");
        AbstractC6405j.m14278f(rawBytes, "rawBytes");
        AbstractC6405j.m14278f(keys, "keys");
        AbstractC6405j.m14278f(roleDelegations, "roleDelegations");
        AbstractC6405j.m14278f(meta, "meta");
        AbstractC6405j.m14278f(targets, "targets");
        return new TufSignedMetadata(role, fileName, i12, str3, instant, rawJson, rawBytes, str4, keys, roleDelegations, meta, targets);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Instant getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Map getKeys() {
        return this.keys;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLocalPath() {
        return this.localPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!TufSignedMetadata.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.tuf.TufSignedMetadata");
        TufSignedMetadata tufSignedMetadata = (TufSignedMetadata) obj;
        return this.role == tufSignedMetadata.role && AbstractC6405j.m14274b(this.fileName, tufSignedMetadata.fileName) && this.version == tufSignedMetadata.version;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Map getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final byte[] getRawBytes() {
        return this.rawBytes;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRawJson() {
        return this.rawJson;
    }

    public final int hashCode() {
        return this.fileName.hashCode() + (this.role.hashCode() * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TufMetadataRole getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Map getRoleDelegations() {
        return this.roleDelegations;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSpecVersion() {
        return this.specVersion;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Map getTargets() {
        return this.targets;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final String toString() {
        TufMetadataRole tufMetadataRole = this.role;
        String str = this.fileName;
        int i11 = this.version;
        String str2 = this.specVersion;
        Instant instant = this.expires;
        String str3 = this.rawJson;
        String string = Arrays.toString(this.rawBytes);
        String str4 = this.localPath;
        Map<String, TufKey> map = this.keys;
        Map<String, TufRoleDelegation> map2 = this.roleDelegations;
        Map<String, TufFileMeta> map3 = this.meta;
        Map<String, TufTargetInfo> map4 = this.targets;
        StringBuilder sb2 = new StringBuilder("TufSignedMetadata(role=");
        sb2.append(tufMetadataRole);
        sb2.append(", fileName=");
        sb2.append(str);
        sb2.append(", version=");
        AbstractC8471a.m17561v(sb2, i11, ", specVersion=", str2, ", expires=");
        sb2.append(instant);
        sb2.append(", rawJson=");
        sb2.append(str3);
        sb2.append(", rawBytes=");
        AbstractC0073a.m146B(sb2, string, ", localPath=", str4, ", keys=");
        sb2.append(map);
        sb2.append(", roleDelegations=");
        sb2.append(map2);
        sb2.append(", meta=");
        sb2.append(map3);
        sb2.append(", targets=");
        sb2.append(map4);
        sb2.append(")");
        return sb2.toString();
    }
}
