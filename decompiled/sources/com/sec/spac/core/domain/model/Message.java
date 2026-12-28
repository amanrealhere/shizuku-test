package com.sec.spac.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/Message;", "", "Lcom/sec/spac/core/domain/model/Role;", "role", "Lcom/sec/spac/core/domain/model/Role;", "", "content", "Ljava/lang/String;", "Lcom/sec/spac/core/domain/model/ContentType;", "contentType", "Lcom/sec/spac/core/domain/model/ContentType;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class Message {
    private final String content;
    private final ContentType contentType;
    private final Role role;

    public Message(Role role, String content, ContentType contentType) {
        AbstractC6405j.m14278f(role, "role");
        AbstractC6405j.m14278f(content, "content");
        AbstractC6405j.m14278f(contentType, "contentType");
        this.role = role;
        this.content = content;
        this.contentType = contentType;
    }
}
