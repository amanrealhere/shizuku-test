package com.samsung.android.app.smartcapture.aiassist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageView;
import p545x9.AbstractC11821o;

/* JADX INFO: loaded from: classes.dex */
public final class RewindImageItemBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f11959a;

    /* JADX INFO: renamed from: b */
    public final RewindImageView f11960b;

    public RewindImageItemBinding(FrameLayout frameLayout, RewindImageView rewindImageView) {
        this.f11959a = frameLayout;
        this.f11960b = rewindImageView;
    }

    /* JADX INFO: renamed from: a */
    public static RewindImageItemBinding m5956a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.rewind_image_item, viewGroup, false);
        RewindImageView rewindImageView = (RewindImageView) AbstractC11821o.m21127a(viewInflate, R.id.rewind_image);
        if (rewindImageView != null) {
            return new RewindImageItemBinding((FrameLayout) viewInflate, rewindImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.rewind_image)));
    }
}
