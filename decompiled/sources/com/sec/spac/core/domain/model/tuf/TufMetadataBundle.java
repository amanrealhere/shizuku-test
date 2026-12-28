package com.sec.spac.core.domain.model.tuf;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "configuration", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "root", "Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "c", "()Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "timestamp", "g", "snapshot", "d", "targets", "f", "", "Lcom/sec/spac/core/domain/model/tuf/TufArtifactFile;", "targetFiles", "Ljava/util/List;", "e", "()Ljava/util/List;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TufMetadataBundle {
    private final TufConfiguration configuration;
    private final TufSignedMetadata root;
    private final TufSignedMetadata snapshot;
    private final List<TufArtifactFile> targetFiles;
    private final TufSignedMetadata targets;
    private final TufSignedMetadata timestamp;

    public TufMetadataBundle(TufConfiguration configuration, TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, TufSignedMetadata tufSignedMetadata3, TufSignedMetadata tufSignedMetadata4, List list) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.configuration = configuration;
        this.root = tufSignedMetadata;
        this.timestamp = tufSignedMetadata2;
        this.snapshot = tufSignedMetadata3;
        this.targets = tufSignedMetadata4;
        this.targetFiles = list;
    }

    /* JADX INFO: renamed from: b */
    public static TufMetadataBundle m10352b(TufMetadataBundle tufMetadataBundle, List targetFiles) {
        TufConfiguration configuration = tufMetadataBundle.configuration;
        TufSignedMetadata root = tufMetadataBundle.root;
        TufSignedMetadata timestamp = tufMetadataBundle.timestamp;
        TufSignedMetadata snapshot = tufMetadataBundle.snapshot;
        TufSignedMetadata targets = tufMetadataBundle.targets;
        tufMetadataBundle.getClass();
        AbstractC6405j.m14278f(configuration, "configuration");
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(timestamp, "timestamp");
        AbstractC6405j.m14278f(snapshot, "snapshot");
        AbstractC6405j.m14278f(targets, "targets");
        AbstractC6405j.m14278f(targetFiles, "targetFiles");
        return new TufMetadataBundle(configuration, root, timestamp, snapshot, targets, targetFiles);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TufConfiguration getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TufSignedMetadata getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TufSignedMetadata getSnapshot() {
        return this.snapshot;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getTargetFiles() {
        return this.targetFiles;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TufMetadataBundle)) {
            return false;
        }
        TufMetadataBundle tufMetadataBundle = (TufMetadataBundle) obj;
        return AbstractC6405j.m14274b(this.configuration, tufMetadataBundle.configuration) && AbstractC6405j.m14274b(this.root, tufMetadataBundle.root) && AbstractC6405j.m14274b(this.timestamp, tufMetadataBundle.timestamp) && AbstractC6405j.m14274b(this.snapshot, tufMetadataBundle.snapshot) && AbstractC6405j.m14274b(this.targets, tufMetadataBundle.targets) && AbstractC6405j.m14274b(this.targetFiles, tufMetadataBundle.targetFiles);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TufSignedMetadata getTargets() {
        return this.targets;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TufSignedMetadata getTimestamp() {
        return this.timestamp;
    }

    public final int hashCode() {
        return this.targetFiles.hashCode() + ((this.targets.hashCode() + ((this.snapshot.hashCode() + ((this.timestamp.hashCode() + ((this.root.hashCode() + (this.configuration.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TufMetadataBundle(configuration=" + this.configuration + ", root=" + this.root + ", timestamp=" + this.timestamp + ", snapshot=" + this.snapshot + ", targets=" + this.targets + ", targetFiles=" + this.targetFiles + ")";
    }

    public /* synthetic */ TufMetadataBundle(TufConfiguration tufConfiguration, TufSignedMetadata tufSignedMetadata, TufSignedMetadata tufSignedMetadata2, TufSignedMetadata tufSignedMetadata3, TufSignedMetadata tufSignedMetadata4) {
        this(tufConfiguration, tufSignedMetadata, tufSignedMetadata2, tufSignedMetadata3, tufSignedMetadata4, C7339v.f30921a);
    }
}
