package com.samsung.android.app.smartcapture.aiassist;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBindingImpl;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindLayout;
import com.samsung.android.app.smartcapture.aiassist.view.CapsuleScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import java.util.ArrayList;
import java.util.List;
import p004a3.AbstractC0073a;
import p210i4.AbstractC5629c;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC5629c {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f10197a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        f10197a = sparseIntArray;
        sparseIntArray.put(R.layout.ai_select_main_layout, 1);
    }

    @Override // p210i4.AbstractC5629c
    public final List collectDependencies() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.app.smartcapture.pinscreen.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.sdk.scs.p071ai.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View view, int i11) {
        int i12 = f10197a.get(i11);
        if (i12 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i12 == 1) {
                if (!"layout/ai_select_main_layout_0".equals(tag)) {
                    throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_select_main_layout is invalid. Received: "));
                }
                Object[] objArrM13162j = AbstractC5638l.m13162j(view, 39, null, AiSelectMainLayoutBindingImpl.f11957y2);
                LinearLayout linearLayout = (LinearLayout) objArrM13162j[37];
                LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrM13162j[34];
                GuideTextView guideTextView = (GuideTextView) objArrM13162j[38];
                LinearLayout linearLayout2 = (LinearLayout) objArrM13162j[12];
                LinearLayout linearLayout3 = (LinearLayout) objArrM13162j[4];
                FrameLayout frameLayout = (FrameLayout) objArrM13162j[33];
                CapsuleScrollView capsuleScrollView = (CapsuleScrollView) objArrM13162j[3];
                FrameLayout frameLayout2 = (FrameLayout) objArrM13162j[0];
                OverlayView overlayView = (OverlayView) objArrM13162j[1];
                PreInteractionView preInteractionView = (PreInteractionView) objArrM13162j[2];
                RecyclerView recyclerView = (RecyclerView) objArrM13162j[19];
                RewindLayout rewindLayout = (RewindLayout) objArrM13162j[18];
                Button button = (Button) objArrM13162j[20];
                AiSelectMainLayoutBindingImpl aiSelectMainLayoutBindingImpl = new AiSelectMainLayoutBindingImpl(null, view, linearLayout, lottieAnimationView, guideTextView, linearLayout2, linearLayout3, frameLayout, capsuleScrollView, frameLayout2, overlayView, preInteractionView, recyclerView, rewindLayout, button, (LinearLayout) objArrM13162j[11], (LinearLayout) objArrM13162j[17]);
                aiSelectMainLayoutBindingImpl.f11958x2 = -1L;
                aiSelectMainLayoutBindingImpl.f11949p2.setTag(null);
                view.setTag(R.id.dataBinding, aiSelectMainLayoutBindingImpl);
                aiSelectMainLayoutBindingImpl.mo4924h();
                return aiSelectMainLayoutBindingImpl;
            }
        }
        return null;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View[] viewArr, int i11) {
        if (viewArr.length != 0 && f10197a.get(i11) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
