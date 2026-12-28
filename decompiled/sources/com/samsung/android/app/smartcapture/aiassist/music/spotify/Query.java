package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/Query;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Query {

    /* JADX INFO: renamed from: a */
    public final String f12093a;

    /* JADX INFO: renamed from: b */
    public final QueryType f12094b;

    /* JADX INFO: renamed from: c */
    public final String f12095c;

    public Query(String prompt, QueryType type, String str) {
        AbstractC6405j.m14278f(prompt, "prompt");
        AbstractC6405j.m14278f(type, "type");
        this.f12093a = prompt;
        this.f12094b = type;
        this.f12095c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Query)) {
            return false;
        }
        Query query = (Query) obj;
        return AbstractC6405j.m14274b(this.f12093a, query.f12093a) && this.f12094b == query.f12094b && AbstractC6405j.m14274b(this.f12095c, query.f12095c);
    }

    public final int hashCode() {
        return this.f12095c.hashCode() + ((this.f12094b.hashCode() + (this.f12093a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Query(prompt=");
        sb2.append(this.f12093a);
        sb2.append(", type=");
        sb2.append(this.f12094b);
        sb2.append(", language=");
        return AbstractC0073a.m167s(sb2, this.f12095c, ")");
    }
}
