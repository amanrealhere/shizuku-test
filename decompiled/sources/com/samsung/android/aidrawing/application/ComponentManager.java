package com.samsung.android.aidrawing.application;

import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.debug.DebugCapsuleComponent;
import com.samsung.android.aidrawing.executor.ExecutorComponent;
import com.samsung.android.aidrawing.imageaction.ImageActionComponent;
import com.samsung.android.aidrawing.imagen.ImagenComponent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/application/ComponentManager;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ComponentManager {

    /* JADX INFO: renamed from: a */
    public final ArrayList f8373a;

    /* JADX INFO: renamed from: b */
    public ImagenComponent f8374b;

    /* JADX INFO: renamed from: c */
    public ExecutorComponent f8375c;

    /* JADX INFO: renamed from: d */
    public ImageActionComponent f8376d;

    /* JADX INFO: renamed from: e */
    public DebugCapsuleComponent f8377e;

    public ComponentManager(DrawingActivity drawingActivity, ActivityDrawingBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f8373a = new ArrayList();
    }
}
