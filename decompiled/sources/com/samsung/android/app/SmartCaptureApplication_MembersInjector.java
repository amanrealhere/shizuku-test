package com.samsung.android.app;

import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepository;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SmartCaptureApplication_MembersInjector implements MembersInjector {
    private final Provider imageFileRepositoryProvider;

    public SmartCaptureApplication_MembersInjector(Provider imageFileRepositoryProvider) {
        this.imageFileRepositoryProvider = imageFileRepositoryProvider;
    }

    public static MembersInjector create(Provider imageFileRepositoryProvider) {
        return new SmartCaptureApplication_MembersInjector(imageFileRepositoryProvider);
    }

    public static void injectImageFileRepository(SmartCaptureApplication instance, ImageFileRepository imageFileRepository) {
        instance.imageFileRepository = imageFileRepository;
    }

    public void injectMembers(SmartCaptureApplication instance) {
        injectImageFileRepository(instance, (ImageFileRepository) this.imageFileRepositoryProvider.get());
    }
}
