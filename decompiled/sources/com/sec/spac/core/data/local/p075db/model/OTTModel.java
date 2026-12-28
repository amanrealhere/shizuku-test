package com.sec.spac.core.data.local.p075db.model;

import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JF\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006'"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/model/OTTModel;", "", ProactiveRenewalPolicy.TOKEN_OTT, "", "ottSalt", "publicMetadata", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "ttlInSeconds", "", "lttId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sec/spac/core/domain/model/PublicMetadata;Ljava/lang/Long;Ljava/lang/Long;)V", "getOtt", "()Ljava/lang/String;", "getOttSalt", "getPublicMetadata", "()Lcom/sec/spac/core/domain/model/PublicMetadata;", "getTtlInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLttId", "id", "getId", "()J", "setId", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/sec/spac/core/domain/model/PublicMetadata;Ljava/lang/Long;Ljava/lang/Long;)Lcom/sec/spac/core/data/local/db/model/OTTModel;", "equals", "", "other", "hashCode", "", "toString", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class OTTModel {
    private long id;
    private final Long lttId;
    private final String ott;
    private final String ottSalt;
    private final PublicMetadata publicMetadata;
    private final Long ttlInSeconds;

    public OTTModel(String ott, String ottSalt, PublicMetadata publicMetadata, Long l11, Long l12) {
        AbstractC6405j.m14278f(ott, "ott");
        AbstractC6405j.m14278f(ottSalt, "ottSalt");
        this.ott = ott;
        this.ottSalt = ottSalt;
        this.publicMetadata = publicMetadata;
        this.ttlInSeconds = l11;
        this.lttId = l12;
    }

    public static /* synthetic */ OTTModel copy$default(OTTModel oTTModel, String str, String str2, PublicMetadata publicMetadata, Long l11, Long l12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = oTTModel.ott;
        }
        if ((i11 & 2) != 0) {
            str2 = oTTModel.ottSalt;
        }
        if ((i11 & 4) != 0) {
            publicMetadata = oTTModel.publicMetadata;
        }
        if ((i11 & 8) != 0) {
            l11 = oTTModel.ttlInSeconds;
        }
        if ((i11 & 16) != 0) {
            l12 = oTTModel.lttId;
        }
        Long l13 = l12;
        PublicMetadata publicMetadata2 = publicMetadata;
        return oTTModel.copy(str, str2, publicMetadata2, l11, l13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOtt() {
        return this.ott;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOttSalt() {
        return this.ottSalt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PublicMetadata getPublicMetadata() {
        return this.publicMetadata;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getLttId() {
        return this.lttId;
    }

    public final OTTModel copy(String ott, String ottSalt, PublicMetadata publicMetadata, Long ttlInSeconds, Long lttId) {
        AbstractC6405j.m14278f(ott, "ott");
        AbstractC6405j.m14278f(ottSalt, "ottSalt");
        return new OTTModel(ott, ottSalt, publicMetadata, ttlInSeconds, lttId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTTModel)) {
            return false;
        }
        OTTModel oTTModel = (OTTModel) other;
        return AbstractC6405j.m14274b(this.ott, oTTModel.ott) && AbstractC6405j.m14274b(this.ottSalt, oTTModel.ottSalt) && AbstractC6405j.m14274b(this.publicMetadata, oTTModel.publicMetadata) && AbstractC6405j.m14274b(this.ttlInSeconds, oTTModel.ttlInSeconds) && AbstractC6405j.m14274b(this.lttId, oTTModel.lttId);
    }

    public final long getId() {
        return this.id;
    }

    public final Long getLttId() {
        return this.lttId;
    }

    public final String getOtt() {
        return this.ott;
    }

    public final String getOttSalt() {
        return this.ottSalt;
    }

    public final PublicMetadata getPublicMetadata() {
        return this.publicMetadata;
    }

    public final Long getTtlInSeconds() {
        return this.ttlInSeconds;
    }

    public int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.ott.hashCode() * 31, 31, this.ottSalt);
        PublicMetadata publicMetadata = this.publicMetadata;
        int iHashCode = (iM14159c + (publicMetadata == null ? 0 : publicMetadata.hashCode())) * 31;
        Long l11 = this.ttlInSeconds;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.lttId;
        return iHashCode2 + (l12 != null ? l12.hashCode() : 0);
    }

    public final void setId(long j11) {
        this.id = j11;
    }

    public String toString() {
        String str = this.ott;
        String str2 = this.ottSalt;
        PublicMetadata publicMetadata = this.publicMetadata;
        Long l11 = this.ttlInSeconds;
        Long l12 = this.lttId;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("OTTModel(ott=", str, ", ottSalt=", str2, ", publicMetadata=");
        sbM17555p.append(publicMetadata);
        sbM17555p.append(", ttlInSeconds=");
        sbM17555p.append(l11);
        sbM17555p.append(", lttId=");
        sbM17555p.append(l12);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    public /* synthetic */ OTTModel(String str, String str2, PublicMetadata publicMetadata, Long l11, Long l12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, publicMetadata, l11, (i11 & 16) != 0 ? null : l12);
    }
}
