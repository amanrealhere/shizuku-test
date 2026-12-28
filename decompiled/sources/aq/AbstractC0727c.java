package aq;

import p557xo.EnumC12057u;

/* JADX INFO: renamed from: aq.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0727c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3523a;

    static {
        int[] iArr = new int[EnumC12057u.values().length];
        try {
            iArr[EnumC12057u.SYSTEM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC12057u.USER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC12057u.ASSISTANT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC12057u.DEVELOPER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC12057u.TOOL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f3523a = iArr;
    }
}
