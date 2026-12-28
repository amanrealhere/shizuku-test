package com.sec.spac.core.data.local.p075db.model;

import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/LTTModel;", "", ProactiveRenewalPolicy.TOKEN_LTT, "", "publicMetadata", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "ttlInSeconds", "", "<init>", "(Ljava/lang/String;Lcom/sec/spac/core/domain/model/PublicMetadata;Ljava/lang/Long;)V", "getLtt", "()Ljava/lang/String;", "getPublicMetadata", "()Lcom/sec/spac/core/domain/model/PublicMetadata;", "getTtlInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "id", "getId", "()J", "setId", "(J)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/sec/spac/core/domain/model/PublicMetadata;Ljava/lang/Long;)Lcom/sec/spac/core/data/local/db/model/LTTModel;", "equals", "", "other", "hashCode", "", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class LTTModel {
    private long id;
    private final String ltt;
    private final PublicMetadata publicMetadata;
    private final Long ttlInSeconds;

    public LTTModel(String ltt, PublicMetadata publicMetadata, Long l11) {
        AbstractC6405j.m14278f(ltt, "ltt");
        this.ltt = ltt;
        this.publicMetadata = publicMetadata;
        this.ttlInSeconds = l11;
    }

    public static /* synthetic */ LTTModel copy$default(LTTModel lTTModel, String str, PublicMetadata publicMetadata, Long l11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lTTModel.ltt;
        }
        if ((i11 & 2) != 0) {
            publicMetadata = lTTModel.publicMetadata;
        }
        if ((i11 & 4) != 0) {
            l11 = lTTModel.ttlInSeconds;
        }
        return lTTModel.copy(str, publicMetadata, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLtt() {
        return this.ltt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PublicMetadata getPublicMetadata() {
        return this.publicMetadata;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    public final LTTModel copy(String ltt, PublicMetadata publicMetadata, Long ttlInSeconds) {
        AbstractC6405j.m14278f(ltt, "ltt");
        return new LTTModel(ltt, publicMetadata, ttlInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LTTModel)) {
            return false;
        }
        LTTModel lTTModel = (LTTModel) other;
        return AbstractC6405j.m14274b(this.ltt, lTTModel.ltt) && AbstractC6405j.m14274b(this.publicMetadata, lTTModel.publicMetadata) && AbstractC6405j.m14274b(this.ttlInSeconds, lTTModel.ttlInSeconds);
    }

    public final long getId() {
        return this.id;
    }

    public final String getLtt() {
        return this.ltt;
    }

    public final PublicMetadata getPublicMetadata() {
        return this.publicMetadata;
    }

    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    public int hashCode() {
        int iHashCode = this.ltt.hashCode() * 31;
        PublicMetadata publicMetadata = this.publicMetadata;
        int iHashCode2 = (iHashCode + (publicMetadata == null ? 0 : publicMetadata.hashCode())) * 31;
        Long l11 = this.ttlInSeconds;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final void setId(long j11) {
        this.id = j11;
    }

    public String toString() {
        return "LTTModel(ltt=" + this.ltt + ", publicMetadata=" + this.publicMetadata + ", ttlInSeconds=" + this.ttlInSeconds + ")";
    }
}
