package com.samsung.android.lvmmanager.p065ai.response;

import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeAbs;

/* JADX INFO: loaded from: classes.dex */
public class ImageResponse {
    private ImageTypeAbs base;
    private ImageTypeAbs mask;

    public ImageTypeAbs getBase() {
        return this.base;
    }

    public ImageTypeAbs getMask() {
        return this.mask;
    }

    public void setBase(ImageTypeAbs base) {
        this.base = base;
    }

    public void setMask(ImageTypeAbs mask) {
        this.mask = mask;
    }
}
