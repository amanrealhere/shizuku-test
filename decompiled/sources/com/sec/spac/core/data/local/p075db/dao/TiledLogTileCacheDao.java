package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.TiledLogTileCacheModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\ba\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH'J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H'J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tH'J\b\u0010\u0011\u001a\u00020\u0007H'J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0014\u001a\u00020\u0007H'J\u0016\u0010\u0015\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H'¨\u0006\u0017"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/TiledLogTileCacheDao;", "", "getTile", "Lcom/sec/spac/core/data/local/db/model/TiledLogTileCacheModel;", "tileUrl", "", "touchTile", "", "epochMs", "", "getTileAndTouch", "", "upsert", "", "model", "deleteUnusedBefore", "cutoffEpochMs", "countTiles", "getOldestTileUrls", "", "limit", "deleteByUrls", "tileUrls", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface TiledLogTileCacheDao {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static byte[] getTileAndTouch(TiledLogTileCacheDao tiledLogTileCacheDao, String tileUrl, long j11) {
            AbstractC6405j.m14278f(tileUrl, "tileUrl");
            TiledLogTileCacheModel tile = tiledLogTileCacheDao.getTile(tileUrl);
            if (tile == null) {
                return null;
            }
            tiledLogTileCacheDao.touchTile(tileUrl, j11);
            return tile.getTileBody();
        }
    }

    int countTiles();

    int deleteByUrls(List<String> tileUrls);

    int deleteUnusedBefore(long cutoffEpochMs);

    List<String> getOldestTileUrls(int limit);

    TiledLogTileCacheModel getTile(String tileUrl);

    byte[] getTileAndTouch(String tileUrl, long epochMs);

    int touchTile(String tileUrl, long epochMs);

    void upsert(TiledLogTileCacheModel model);
}
