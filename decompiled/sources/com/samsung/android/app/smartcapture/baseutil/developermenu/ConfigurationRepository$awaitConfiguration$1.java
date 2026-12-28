package com.samsung.android.app.smartcapture.baseutil.developermenu;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository", m18691f = "ConfigurationRepository.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "awaitConfiguration", m18694v = 1)
final class ConfigurationRepository$awaitConfiguration$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f12935e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ConfigurationRepository f12936f;

    /* JADX INFO: renamed from: s */
    public int f12937s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepository$awaitConfiguration$1(ConfigurationRepository configurationRepository, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f12936f = configurationRepository;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f12935e = obj;
        this.f12937s |= Integer.MIN_VALUE;
        return this.f12936f.m6270b(this);
    }
}
