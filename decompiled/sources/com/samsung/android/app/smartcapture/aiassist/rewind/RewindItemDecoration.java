package com.samsung.android.app.smartcapture.aiassist.rewind;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindItemDecoration;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p367p5.AbstractC8126b0;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindItemDecoration;", "Lp5/b0;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RewindItemDecoration extends AbstractC8126b0 {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f12192a;

    /* JADX INFO: renamed from: b */
    public final Point f12193b;

    /* JADX INFO: renamed from: c */
    public int f12194c = -1;

    /* JADX INFO: renamed from: d */
    public final C6866o f12195d;

    /* JADX INFO: renamed from: e */
    public final C6866o f12196e;

    /* JADX INFO: renamed from: f */
    public final C6866o f12197f;

    public RewindItemDecoration(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, Point point) {
        this.f12192a = aiAssistSmartSelectActivity;
        this.f12193b = point;
        final int i11 = 0;
        this.f12195d = AbstractC11248pe.m20529b(new Function0(this) { // from class: ai.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RewindItemDecoration f763b;

            {
                this.f763b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int dimensionPixelSize;
                float dimension;
                int i12 = i11;
                RewindItemDecoration rewindItemDecoration = this.f763b;
                switch (i12) {
                    case 0:
                        dimensionPixelSize = rewindItemDecoration.f12192a.getResources().getDimensionPixelSize(R.dimen.rewind_image_recycler_padding_horizontal);
                        break;
                    case 1:
                        AiAssistSmartSelectActivity aiAssistSmartSelectActivity2 = rewindItemDecoration.f12192a;
                        dimension = (DeviceUtils.m6309d0(aiAssistSmartSelectActivity2) ? (float) ((((double) rewindItemDecoration.f12193b.x) * 0.3000000476837158d) / ((double) 2.0f)) : aiAssistSmartSelectActivity2.getResources().getDimension(R.dimen.rewind_image_item_margin)) / 2;
                        dimensionPixelSize = (int) dimension;
                        break;
                    default:
                        dimension = rewindItemDecoration.f12193b.x * 0.100000024f;
                        dimensionPixelSize = (int) dimension;
                        break;
                }
                return Integer.valueOf(dimensionPixelSize);
            }
        });
        final int i12 = 1;
        this.f12196e = AbstractC11248pe.m20529b(new Function0(this) { // from class: ai.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RewindItemDecoration f763b;

            {
                this.f763b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int dimensionPixelSize;
                float dimension;
                int i13 = i12;
                RewindItemDecoration rewindItemDecoration = this.f763b;
                switch (i13) {
                    case 0:
                        dimensionPixelSize = rewindItemDecoration.f12192a.getResources().getDimensionPixelSize(R.dimen.rewind_image_recycler_padding_horizontal);
                        break;
                    case 1:
                        AiAssistSmartSelectActivity aiAssistSmartSelectActivity2 = rewindItemDecoration.f12192a;
                        dimension = (DeviceUtils.m6309d0(aiAssistSmartSelectActivity2) ? (float) ((((double) rewindItemDecoration.f12193b.x) * 0.3000000476837158d) / ((double) 2.0f)) : aiAssistSmartSelectActivity2.getResources().getDimension(R.dimen.rewind_image_item_margin)) / 2;
                        dimensionPixelSize = (int) dimension;
                        break;
                    default:
                        dimension = rewindItemDecoration.f12193b.x * 0.100000024f;
                        dimensionPixelSize = (int) dimension;
                        break;
                }
                return Integer.valueOf(dimensionPixelSize);
            }
        });
        final int i13 = 2;
        this.f12197f = AbstractC11248pe.m20529b(new Function0(this) { // from class: ai.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RewindItemDecoration f763b;

            {
                this.f763b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int dimensionPixelSize;
                float dimension;
                int i14 = i13;
                RewindItemDecoration rewindItemDecoration = this.f763b;
                switch (i14) {
                    case 0:
                        dimensionPixelSize = rewindItemDecoration.f12192a.getResources().getDimensionPixelSize(R.dimen.rewind_image_recycler_padding_horizontal);
                        break;
                    case 1:
                        AiAssistSmartSelectActivity aiAssistSmartSelectActivity2 = rewindItemDecoration.f12192a;
                        dimension = (DeviceUtils.m6309d0(aiAssistSmartSelectActivity2) ? (float) ((((double) rewindItemDecoration.f12193b.x) * 0.3000000476837158d) / ((double) 2.0f)) : aiAssistSmartSelectActivity2.getResources().getDimension(R.dimen.rewind_image_item_margin)) / 2;
                        dimensionPixelSize = (int) dimension;
                        break;
                    default:
                        dimension = rewindItemDecoration.f12193b.x * 0.100000024f;
                        dimensionPixelSize = (int) dimension;
                        break;
                }
                return Integer.valueOf(dimensionPixelSize);
            }
        });
    }

    @Override // p367p5.AbstractC8126b0
    /* JADX INFO: renamed from: a */
    public final void mo6025a(Rect outRect, View view, RecyclerView recyclerView, C0603k0 state) {
        AbstractC6405j.m14278f(outRect, "outRect");
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(state, "state");
        int iM1756W = RecyclerView.m1756W(view);
        if (iM1756W == -1) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        C6866o c6866o = this.f12195d;
        if (iM1756W == 0) {
            outRect.left = ((Number) c6866o.getValue()).intValue();
            outRect.right = m6026d();
        } else if (iM1756W == itemCount - 1) {
            outRect.left = m6026d();
            outRect.right = ((Number) c6866o.getValue()).intValue();
        } else {
            outRect.left = m6026d();
            outRect.right = m6026d();
        }
        int i11 = this.f12193b.y;
        float f11 = i11;
        float f12 = (f11 * 1.2f) - f11;
        float f13 = 2;
        outRect.top = (int) (f12 / f13);
        float f14 = i11;
        outRect.bottom = (int) (((1.2f * f14) - f14) / f13);
        if (this.f12194c != -1) {
            C6866o c6866o2 = this.f12197f;
            if (((Number) c6866o2.getValue()).intValue() > 0 && iM1756W == this.f12194c) {
                outRect.left = ((Number) c6866o2.getValue()).intValue() + outRect.left;
                outRect.right = ((Number) c6866o2.getValue()).intValue() + outRect.right;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m6026d() {
        return ((Number) this.f12196e.getValue()).intValue();
    }
}
