package com.sec.spac.core.data.local.p075db.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/TiledLogTileCacheModel;", "", "tileUrl", "", "tileBody", "", "lastUsedEpochMs", "", "<init>", "(Ljava/lang/String;[BJ)V", "getTileUrl", "()Ljava/lang/String;", "getTileBody", "()[B", "getLastUsedEpochMs", "()J", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TiledLogTileCacheModel {
    private final long lastUsedEpochMs;
    private final byte[] tileBody;
    private final String tileUrl;

    public TiledLogTileCacheModel(String tileUrl, byte[] tileBody, long j11) {
        AbstractC6405j.m14278f(tileUrl, "tileUrl");
        AbstractC6405j.m14278f(tileBody, "tileBody");
        this.tileUrl = tileUrl;
        this.tileBody = tileBody;
        this.lastUsedEpochMs = j11;
    }

    public static /* synthetic */ TiledLogTileCacheModel copy$default(TiledLogTileCacheModel tiledLogTileCacheModel, String str, byte[] bArr, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tiledLogTileCacheModel.tileUrl;
        }
        if ((i11 & 2) != 0) {
            bArr = tiledLogTileCacheModel.tileBody;
        }
        if ((i11 & 4) != 0) {
            j11 = tiledLogTileCacheModel.lastUsedEpochMs;
        }
        return tiledLogTileCacheModel.copy(str, bArr, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTileUrl() {
        return this.tileUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getTileBody() {
        return this.tileBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLastUsedEpochMs() {
        return this.lastUsedEpochMs;
    }

    public final TiledLogTileCacheModel copy(String tileUrl, byte[] tileBody, long lastUsedEpochMs) {
        AbstractC6405j.m14278f(tileUrl, "tileUrl");
        AbstractC6405j.m14278f(tileBody, "tileBody");
        return new TiledLogTileCacheModel(tileUrl, tileBody, lastUsedEpochMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!TiledLogTileCacheModel.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(other, "null cannot be cast to non-null type com.sec.spac.core.data.local.db.model.TiledLogTileCacheModel");
        TiledLogTileCacheModel tiledLogTileCacheModel = (TiledLogTileCacheModel) other;
        return AbstractC6405j.m14274b(this.tileUrl, tiledLogTileCacheModel.tileUrl) && Arrays.equals(this.tileBody, tiledLogTileCacheModel.tileBody) && this.lastUsedEpochMs == tiledLogTileCacheModel.lastUsedEpochMs;
    }

    public final long getLastUsedEpochMs() {
        return this.lastUsedEpochMs;
    }

    public final byte[] getTileBody() {
        return this.tileBody;
    }

    public final String getTileUrl() {
        return this.tileUrl;
    }

    public int hashCode() {
        return Long.hashCode(this.lastUsedEpochMs) + AbstractC0073a.m152d(this.tileUrl.hashCode() * 31, 31, this.tileBody);
    }

    public String toString() {
        return AbstractC0073a.m157i(this.lastUsedEpochMs, ")", AbstractC8471a.m17555p("TiledLogTileCacheModel(tileUrl=", this.tileUrl, ", tileBody=", Arrays.toString(this.tileBody), ", lastUsedEpochMs="));
    }
}
