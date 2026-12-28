package com.sec.spac.core.domain.model;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p578y9.AbstractC12345cd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AnonymousTokens;", "", "", ProactiveRenewalPolicy.TOKEN_OTT, "[B", "a", "()[B", "salt", "d", "tgt", "e", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "publicMetadataTgt", "Lcom/sec/spac/core/domain/model/PublicMetadata;", "c", "()Lcom/sec/spac/core/domain/model/PublicMetadata;", "publicMetadataOtt", "b", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AnonymousTokens {
    private final byte[] ott;
    private final PublicMetadata publicMetadataOtt;
    private final PublicMetadata publicMetadataTgt;
    private final byte[] salt;
    private final byte[] tgt;

    public AnonymousTokens(byte[] ott, byte[] salt, byte[] tgt, PublicMetadata publicMetadata, PublicMetadata publicMetadata2) {
        AbstractC6405j.m14278f(ott, "ott");
        AbstractC6405j.m14278f(salt, "salt");
        AbstractC6405j.m14278f(tgt, "tgt");
        this.ott = ott;
        this.salt = salt;
        this.tgt = tgt;
        this.publicMetadataTgt = publicMetadata;
        this.publicMetadataOtt = publicMetadata2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getOtt() {
        return this.ott;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PublicMetadata getPublicMetadataOtt() {
        return this.publicMetadataOtt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PublicMetadata getPublicMetadataTgt() {
        return this.publicMetadataTgt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final byte[] getSalt() {
        return this.salt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final byte[] getTgt() {
        return this.tgt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AnonymousTokens.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.AnonymousTokens");
        AnonymousTokens anonymousTokens = (AnonymousTokens) obj;
        return Arrays.equals(this.ott, anonymousTokens.ott) && Arrays.equals(this.salt, anonymousTokens.salt) && Arrays.equals(this.tgt, anonymousTokens.tgt) && AbstractC6405j.m14274b(this.publicMetadataTgt, anonymousTokens.publicMetadataTgt) && AbstractC6405j.m14274b(this.publicMetadataOtt, anonymousTokens.publicMetadataOtt);
    }

    public final int hashCode() {
        int iM152d = AbstractC0073a.m152d(AbstractC0073a.m152d(Arrays.hashCode(this.ott) * 31, 31, this.salt), 31, this.tgt);
        PublicMetadata publicMetadata = this.publicMetadataTgt;
        int iHashCode = (iM152d + (publicMetadata != null ? publicMetadata.hashCode() : 0)) * 31;
        PublicMetadata publicMetadata2 = this.publicMetadataOtt;
        return iHashCode + (publicMetadata2 != null ? publicMetadata2.hashCode() : 0);
    }

    public final String toString() {
        String strM21879b = AbstractC12345cd.m21879b(this.ott);
        String strM21879b2 = AbstractC12345cd.m21879b(this.salt);
        String strM21879b3 = AbstractC12345cd.m21879b(this.tgt);
        PublicMetadata publicMetadata = this.publicMetadataTgt;
        PublicMetadata publicMetadata2 = this.publicMetadataOtt;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("AnonymousTokens(\nott=", strM21879b, ",\nsalt=", strM21879b2, ",\ntgt=");
        sbM17555p.append(strM21879b3);
        sbM17555p.append(",\npublicMetadataTgt=");
        sbM17555p.append(publicMetadata);
        sbM17555p.append(",\npublicMetadataOtt=");
        sbM17555p.append(publicMetadata2);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
