package com.samsung.android.lvmmanager.p065ai.type;

import android.graphics.Bitmap;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.utils.LogFilter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ImageToPromptRequestContent extends AIDelegate.RequestContent {
    private static final String TAG = "ImageToPromptRequestContent";
    public ArrayList<Bitmap> inputImages;

    public ImageToPromptRequestContent(ArrayList<Bitmap> inputImages) {
        this.inputImages = inputImages;
        StringBuilder sb2 = new StringBuilder("@ImageToPromptRequestContent, image list is null? ");
        sb2.append(inputImages == null);
        LogFilter.m8460i(TAG, sb2.toString());
    }

    @Override // com.samsung.android.lvmmanager.ai.AIDelegate.RequestContent
    /* JADX INFO: renamed from: clone */
    public AIDelegate.RequestContent mo22723clone() {
        if (this.inputImages == null) {
            this.inputImages = new ArrayList<>();
            LogFilter.m8460i(TAG, "@clone, image list is null, but create an instance");
        }
        return new ImageToPromptRequestContent(this.inputImages);
    }
}
