package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel", m18691f = "ScreenAiViewModel.kt", m18692l = {137, 138}, m18693m = "analyzeScreenEntered", m18694v = 1)
final class ScreenAiViewModel$analyzeScreenEntered$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f10610H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScreenAiViewModel f10611L;

    /* JADX INFO: renamed from: M */
    public int f10612M;

    /* JADX INFO: renamed from: e */
    public Context f10613e;

    /* JADX INFO: renamed from: f */
    public Bitmap f10614f;

    /* JADX INFO: renamed from: s */
    public LinkedHashSet f10615s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$analyzeScreenEntered$1(ScreenAiViewModel screenAiViewModel, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f10611L = screenAiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f10610H = obj;
        this.f10612M |= Integer.MIN_VALUE;
        return ScreenAiViewModel.m5631f(this.f10611L, null, null, this);
    }
}
