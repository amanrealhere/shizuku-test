package com.samsung.android.app.smartcapture.solution.feature.analyzer;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.List;
import kotlin.Metadata;
import my.C7414b;
import p425rk.C8952a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.analyzer.IconClassifier", m18691f = "IconClassifier.kt", m18692l = {235}, m18693m = "analyze", m18694v = 1)
final class IconClassifier$analyze$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public C8952a f16438H;

    /* JADX INFO: renamed from: L */
    public C7414b f16439L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f16440M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ IconClassifier f16441Q;

    /* JADX INFO: renamed from: X */
    public int f16442X;

    /* JADX INFO: renamed from: e */
    public Bitmap f16443e;

    /* JADX INFO: renamed from: f */
    public List f16444f;

    /* JADX INFO: renamed from: s */
    public ScreenAiOption f16445s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconClassifier$analyze$1(IconClassifier iconClassifier, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16441Q = iconClassifier;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16440M = obj;
        this.f16442X |= Integer.MIN_VALUE;
        return this.f16441Q.mo7831b(null, null, null, null, null, this);
    }
}
