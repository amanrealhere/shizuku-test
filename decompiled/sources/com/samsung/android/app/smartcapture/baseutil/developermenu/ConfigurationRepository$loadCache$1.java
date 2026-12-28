package com.samsung.android.app.smartcapture.baseutil.developermenu;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository", m18691f = "ConfigurationRepository.kt", m18692l = {86}, m18693m = "loadCache", m18694v = 1)
final class ConfigurationRepository$loadCache$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f12940e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ConfigurationRepository f12941f;

    /* JADX INFO: renamed from: s */
    public int f12942s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepository$loadCache$1(ConfigurationRepository configurationRepository, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f12941f = configurationRepository;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f12940e = obj;
        this.f12942s |= Integer.MIN_VALUE;
        return ConfigurationRepository.m6264a(this.f12941f, this);
    }
}
