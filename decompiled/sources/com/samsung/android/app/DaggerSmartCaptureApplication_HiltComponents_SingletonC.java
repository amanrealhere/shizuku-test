package com.samsung.android.app;

import ac.AbstractC0223i;
import ac.C0222h;
import ac.C0236v;
import ac.C0237w;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import co.AbstractC1708a;
import com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.controller.LazyTextExtractionController;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.aiassist.controller.ToastManager;
import com.samsung.android.app.smartcapture.aiassist.controller.button.TranslateButtonClickListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.firsttimeuse.FirstTimeUsageActivityByEdgeHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.firsttimeuse.FirstToUsageActivityToUsePalmSwipeHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.SelectGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.TouchGestureScrollHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.AiSelectLaunchSound;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScreenStabilizer;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.DataManagerModule;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureDataManager;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.BarcodeEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.BoundaryEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.HeroEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.IconEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.MultimodalEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.NamedTextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ObjectEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityHandlerFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TableEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.LongPressStrategyFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.p060di.AiSelectProvidesModule;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryModule;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepository;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsManager;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextExtractionWrapper;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories$InternalFactoryFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mr.C7303h;
import p269ku.InterfaceC6439a;
import p545x9.AbstractC11696d6;
import pr.C8252a;
import pr.C8253b;
import pr.C8254c;

/* JADX INFO: loaded from: classes.dex */
public final class DaggerSmartCaptureApplication_HiltComponents_SingletonC {

    public static final class ActivityCBuilder implements SmartCaptureApplication_HiltComponents.ActivityC.Builder {
        private Activity activity;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;

        public /* synthetic */ ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int i11) {
            this(singletonCImpl, activityRetainedCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC.Builder, dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public ActivityCBuilder activity(Activity activity) {
            activity.getClass();
            this.activity = activity;
            return this;
        }

        private ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC.Builder, dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public SmartCaptureApplication_HiltComponents.ActivityC build() {
            AbstractC11696d6.m20974a(Activity.class, this.activity);
            return new ActivityCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activity);
        }
    }

    public static final class ActivityCImpl extends SmartCaptureApplication_HiltComponents.ActivityC {
        private final Activity activity;
        private final ActivityCImpl activityCImpl = this;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        Provider aiSelectLaunchSoundProvider;
        Provider displayStateManagerProvider;
        Provider factoryProvider;
        Provider firstTimeUsageActivityByEdgeHandlerProvider;
        Provider firstToUsageActivityToUsePalmSwipeHandlerProvider;
        Provider heroHighlighterProvider;
        Provider longPressGestureHandlerProvider;
        Provider longPressStrategyFactoryProvider;
        Provider screenEntityHandlerFactoryProvider;
        Provider screenEntityProcessorProvider;
        Provider screenStabilizerProvider;
        Provider selectGestureHandlerProvider;
        Provider selectionHandlerProvider;
        private final SingletonCImpl singletonCImpl;
        Provider textButtonToggleControllerProvider;
        Provider touchGestureScrollHandlerProvider;
        Provider translateButtonClickListenerProvider;

        public static final class SwitchingProvider<T> implements Provider {
            private final ActivityCImpl activityCImpl;
            private final ActivityRetainedCImpl activityRetainedCImpl;

            /* JADX INFO: renamed from: id */
            private final int f9882id;
            private final SingletonCImpl singletonCImpl;

            public SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, int id2) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.activityCImpl = activityCImpl;
                this.f9882id = id2;
            }

            @Override // p269ku.InterfaceC6439a
            public T get() {
                switch (this.f9882id) {
                    case 0:
                        return (T) new ScreenStabilizer();
                    case 1:
                        return (T) new DisplayStateManager();
                    case 2:
                        TextButtonManager textButtonManager = (TextButtonManager) this.singletonCImpl.textButtonManagerProvider.get();
                        AiSelectProvidesModule.f11961a.getClass();
                        return (T) new SelectionHandler(textButtonManager, CropBoundaryHolder.f11650c.m5889a());
                    case 3:
                        return (T) new AiSelectStateHandler.Factory() { // from class: com.samsung.android.app.DaggerSmartCaptureApplication_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.1
                            @Override // com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler.Factory
                            public AiSelectStateHandler create(AiAssistSmartSelectActivity activity, AiSelectMainLayoutBinding binding, AiSelectUiViewModel aiSelectUiViewModel, CapsuleUiViewModel capsuleUiViewModel, CropHandlerViewModel cropHandlerViewModel, ObjectCaptureViewModel objectCaptureViewModel, OverlayViewController overlayController, CropHandlerViewController cropHandlerViewController, CropBoundaryHolder cropBoundaryHolder, GestureStateManager gestureStateManager, TextExtractionViewModel teViewHelperViewModel, boolean isFastSelectionEnabled) {
                                return new AiSelectStateHandler(activity, binding, aiSelectUiViewModel, capsuleUiViewModel, cropHandlerViewModel, objectCaptureViewModel, overlayController, cropHandlerViewController, cropBoundaryHolder, gestureStateManager, teViewHelperViewModel, (SelectionHandler) SwitchingProvider.this.activityCImpl.selectionHandlerProvider.get(), isFastSelectionEnabled);
                            }
                        };
                    case 4:
                        return (T) new LongPressStrategyFactory((SelectionHandler) this.activityCImpl.selectionHandlerProvider.get());
                    case 5:
                        return (T) new ScreenEntityProcessor((ScreenEntityHandlerFactory) this.activityCImpl.screenEntityHandlerFactoryProvider.get());
                    case 6:
                        return (T) new ScreenEntityHandlerFactory(this.activityCImpl.barcodeEntityHandler(), this.activityCImpl.boundaryEntityHandler(), this.activityCImpl.textEntityHandler(), this.activityCImpl.namedTextEntityHandler(), this.activityCImpl.objectEntityHandler(), this.activityCImpl.multimodalEntityHandler(), this.activityCImpl.heroEntityHandler(), this.activityCImpl.tableEntityHandler(), this.activityCImpl.iconEntityHandler());
                    case 7:
                        return (T) new TextButtonToggleController((SelectionHandler) this.activityCImpl.selectionHandlerProvider.get(), (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get(), (TextButtonManager) this.singletonCImpl.textButtonManagerProvider.get(), (DataCollector) this.singletonCImpl.dataCollectorProvider.get(), this.activityCImpl.lazyTextExtractionController());
                    case 8:
                        GestureStateManager gestureStateManager = (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get();
                        DataCollector dataCollector = (DataCollector) this.singletonCImpl.dataCollectorProvider.get();
                        HeroHighlighter heroHighlighter = (HeroHighlighter) this.activityCImpl.heroHighlighterProvider.get();
                        SelectionHandler selectionHandler = (SelectionHandler) this.activityCImpl.selectionHandlerProvider.get();
                        AiSelectProvidesModule.f11961a.getClass();
                        return (T) new TouchGestureScrollHandler(gestureStateManager, dataCollector, heroHighlighter, selectionHandler, CropBoundaryHolder.f11650c.m5889a());
                    case 9:
                        return (T) new HeroHighlighter((SelectionHandler) this.activityCImpl.selectionHandlerProvider.get());
                    case 10:
                        return (T) new TranslateButtonClickListener((GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get(), (SelectionHandler) this.activityCImpl.selectionHandlerProvider.get());
                    case 11:
                        return (T) new AiSelectLaunchSound(this.activityCImpl.activity);
                    case 12:
                        return (T) new FirstTimeUsageActivityByEdgeHandler();
                    case 13:
                        return (T) new FirstToUsageActivityToUsePalmSwipeHandler();
                    case 14:
                        return (T) new LongPressGestureHandler((SelectionHandler) this.activityCImpl.selectionHandlerProvider.get());
                    case 15:
                        SelectionHandler selectionHandler2 = (SelectionHandler) this.activityCImpl.selectionHandlerProvider.get();
                        GestureStateManager gestureStateManager2 = (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get();
                        TouchGestureScrollHandler touchGestureScrollHandler = (TouchGestureScrollHandler) this.activityCImpl.touchGestureScrollHandlerProvider.get();
                        LongPressGestureHandler longPressGestureHandler = (LongPressGestureHandler) this.activityCImpl.longPressGestureHandlerProvider.get();
                        AiSelectProvidesModule.f11961a.getClass();
                        return (T) new SelectGestureHandler(selectionHandler2, gestureStateManager2, touchGestureScrollHandler, longPressGestureHandler, CropBoundaryHolder.f11650c.m5889a(), this.singletonCImpl.aiCraftLoggingManager());
                    default:
                        throw new AssertionError(this.f9882id);
                }
            }
        }

        public ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activity = activityParam;
            initialize(activityParam);
        }

        private void initialize(final Activity activityParam) {
            this.screenStabilizerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 0));
            this.displayStateManagerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 1));
            this.selectionHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 2));
            SwitchingProvider switchingProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 3);
            C8254c c8254c = new C8254c();
            c8254c.f34782b = C8254c.f34780c;
            c8254c.f34781a = switchingProvider;
            this.factoryProvider = c8254c;
            this.longPressStrategyFactoryProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 4));
            this.screenEntityHandlerFactoryProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 6));
            this.screenEntityProcessorProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 5));
            this.textButtonToggleControllerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 7));
            this.heroHighlighterProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 9));
            this.touchGestureScrollHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 8));
            this.translateButtonClickListenerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 10));
            this.aiSelectLaunchSoundProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 11));
            this.firstTimeUsageActivityByEdgeHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 12));
            this.firstToUsageActivityToUsePalmSwipeHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 13));
            this.longPressGestureHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 14));
            this.selectGestureHandlerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 15));
        }

        private AiAssistSmartSelectActivity injectAiAssistSmartSelectActivity2(AiAssistSmartSelectActivity instance) {
            instance.f10345N2 = (ScreenStabilizer) this.screenStabilizerProvider.get();
            instance.f10385h3 = this.singletonCImpl.intelligentAnalyticsManager();
            instance.f10387i3 = (DisplayStateManager) this.displayStateManagerProvider.get();
            instance.f10389j3 = (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get();
            instance.f10397n3 = (SelectionHandler) this.selectionHandlerProvider.get();
            instance.f10405s3 = (AiSelectStateHandler.Factory) this.factoryProvider.get();
            instance.f10406t3 = (DataCollector) this.singletonCImpl.dataCollectorProvider.get();
            instance.f10407u3 = (LongPressStrategyFactory) this.longPressStrategyFactoryProvider.get();
            instance.f10409v3 = (ScreenEntityProcessor) this.screenEntityProcessorProvider.get();
            instance.f10411w3 = (TextButtonToggleController) this.textButtonToggleControllerProvider.get();
            instance.f10413x3 = (TouchGestureScrollHandler) this.touchGestureScrollHandlerProvider.get();
            instance.f10417z3 = bixbyResponseServiceManager();
            instance.f10320A3 = (TranslateButtonClickListener) this.translateButtonClickListenerProvider.get();
            instance.f10322B3 = this.singletonCImpl.toastManager();
            instance.f10326D3 = (AiSelectLaunchSound) this.aiSelectLaunchSoundProvider.get();
            instance.f10344M3 = (FirstTimeUsageActivityByEdgeHandler) this.firstTimeUsageActivityByEdgeHandlerProvider.get();
            instance.f10346N3 = (FirstToUsageActivityToUsePalmSwipeHandler) this.firstToUsageActivityToUsePalmSwipeHandlerProvider.get();
            instance.f10370Z3 = (HeroHighlighter) this.heroHighlighterProvider.get();
            instance.f10372a4 = (LongPressGestureHandler) this.longPressGestureHandlerProvider.get();
            instance.f10374b4 = (SelectGestureHandler) this.selectGestureHandlerProvider.get();
            return instance;
        }

        public BarcodeEntityHandler barcodeEntityHandler() {
            return new BarcodeEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public BixbyResponseServiceManager bixbyResponseServiceManager() {
            Context context = this.singletonCImpl.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            return new BixbyResponseServiceManager(context);
        }

        public BoundaryEntityHandler boundaryEntityHandler() {
            return new BoundaryEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC
        public FragmentComponentBuilder fragmentComponentBuilder() {
            return new FragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 0);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC, mr.InterfaceC7296a
        public DefaultViewModelFactories$InternalFactoryFactory getHiltInternalFactoryFactory() {
            return new DefaultViewModelFactories$InternalFactoryFactory(getViewModelKeys(), new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl, 0));
        }

        @Override // mr.InterfaceC7299d
        public ViewModelComponentBuilder getViewModelComponentBuilder() {
            return new ViewModelCBuilder(this.singletonCImpl, this.activityRetainedCImpl, 0);
        }

        @Override // mr.InterfaceC7299d
        public Map<Class<?>, Boolean> getViewModelKeys() {
            AbstractC1708a.m3538b(6, "expectedSize");
            C0222h c0222h = new C0222h(6);
            Boolean bool = Boolean.TRUE;
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel", bool);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel", bool);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel", bool);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel", bool);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel", bool);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel", bool);
            return new C8253b(c0222h.m534e(true));
        }

        public HeroEntityHandler heroEntityHandler() {
            return new HeroEntityHandler(this.activity, (DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public IconEntityHandler iconEntityHandler() {
            return new IconEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC, com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity_GeneratedInjector
        public void injectAiAssistSmartSelectActivity(AiAssistSmartSelectActivity arg0) {
            injectAiAssistSmartSelectActivity2(arg0);
        }

        public LazyTextExtractionController lazyTextExtractionController() {
            return new LazyTextExtractionController((TextButtonManager) this.singletonCImpl.textButtonManagerProvider.get(), (ScreenEntityProcessor) this.screenEntityProcessorProvider.get(), (DataCollector) this.singletonCImpl.dataCollectorProvider.get(), (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get(), (SelectionHandler) this.selectionHandlerProvider.get());
        }

        public MultimodalEntityHandler multimodalEntityHandler() {
            return new MultimodalEntityHandler(this.activity, (DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public NamedTextEntityHandler namedTextEntityHandler() {
            return new NamedTextEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public ObjectEntityHandler objectEntityHandler() {
            return new ObjectEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public TableEntityHandler tableEntityHandler() {
            return new TableEntityHandler((DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        public TextEntityHandler textEntityHandler() {
            return new TextEntityHandler(this.activity, (DataCollector) this.singletonCImpl.dataCollectorProvider.get());
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityC
        public ViewComponentBuilder viewComponentBuilder() {
            return new ViewCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, 0);
        }
    }

    public static final class ActivityRetainedCBuilder implements SmartCaptureApplication_HiltComponents.ActivityRetainedC.Builder {
        private SavedStateHandleHolder savedStateHandleHolder;
        private final SingletonCImpl singletonCImpl;

        public /* synthetic */ ActivityRetainedCBuilder(SingletonCImpl singletonCImpl, int i11) {
            this(singletonCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityRetainedC.Builder, dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public ActivityRetainedCBuilder savedStateHandleHolder(SavedStateHandleHolder savedStateHandleHolder) {
            savedStateHandleHolder.getClass();
            this.savedStateHandleHolder = savedStateHandleHolder;
            return this;
        }

        private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityRetainedC.Builder, dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public SmartCaptureApplication_HiltComponents.ActivityRetainedC build() {
            AbstractC11696d6.m20974a(SavedStateHandleHolder.class, this.savedStateHandleHolder);
            return new ActivityRetainedCImpl(this.singletonCImpl, this.savedStateHandleHolder);
        }
    }

    public static final class ActivityRetainedCImpl extends SmartCaptureApplication_HiltComponents.ActivityRetainedC {
        private final ActivityRetainedCImpl activityRetainedCImpl = this;
        Provider provideActivityRetainedLifecycleProvider;
        private final SingletonCImpl singletonCImpl;

        public static final class SwitchingProvider<T> implements Provider {
            private final ActivityRetainedCImpl activityRetainedCImpl;

            /* JADX INFO: renamed from: id */
            private final int f9883id;
            private final SingletonCImpl singletonCImpl;

            public SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int id2) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.f9883id = id2;
            }

            @Override // p269ku.InterfaceC6439a
            public T get() {
                if (this.f9883id == 0) {
                    return (T) new C7303h();
                }
                throw new AssertionError(this.f9883id);
            }
        }

        public ActivityRetainedCImpl(SingletonCImpl singletonCImpl, SavedStateHandleHolder savedStateHandleHolderParam) {
            this.singletonCImpl = singletonCImpl;
            initialize(savedStateHandleHolderParam);
        }

        private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
            this.provideActivityRetainedLifecycleProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, 0));
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityRetainedC, nr.InterfaceC7638a
        public ActivityComponentBuilder activityComponentBuilder() {
            return new ActivityCBuilder(this.singletonCImpl, this.activityRetainedCImpl, 0);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ActivityRetainedC, nr.InterfaceC7642e
        public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
            return (ActivityRetainedLifecycle) this.provideActivityRetainedLifecycleProvider.get();
        }
    }

    public static final class Builder {
        private ApplicationContextModule applicationContextModule;

        public /* synthetic */ Builder(int i11) {
            this();
        }

        public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
            applicationContextModule.getClass();
            this.applicationContextModule = applicationContextModule;
            return this;
        }

        public SmartCaptureApplication_HiltComponents.SingletonC build() {
            AbstractC11696d6.m20974a(ApplicationContextModule.class, this.applicationContextModule);
            return new SingletonCImpl(this.applicationContextModule);
        }

        private Builder() {
        }
    }

    public static final class FragmentCBuilder implements SmartCaptureApplication_HiltComponents.FragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Fragment fragment;
        private final SingletonCImpl singletonCImpl;

        public /* synthetic */ FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, int i11) {
            this(singletonCImpl, activityRetainedCImpl, activityCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.FragmentC.Builder
        public FragmentCBuilder fragment(Fragment fragment) {
            fragment.getClass();
            this.fragment = fragment;
            return this;
        }

        private FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.FragmentC.Builder
        public SmartCaptureApplication_HiltComponents.FragmentC build() {
            AbstractC11696d6.m20974a(Fragment.class, this.fragment);
            return new FragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragment);
        }
    }

    public static final class FragmentCImpl extends SmartCaptureApplication_HiltComponents.FragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl = this;
        private final SingletonCImpl singletonCImpl;

        public FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragmentParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.FragmentC
        public DefaultViewModelFactories$InternalFactoryFactory getHiltInternalFactoryFactory() {
            return this.activityCImpl.getHiltInternalFactoryFactory();
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.FragmentC
        public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
            return new ViewWithFragmentCBuilder(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, 0);
        }
    }

    public static final class ServiceCBuilder implements SmartCaptureApplication_HiltComponents.ServiceC.Builder {
        private Service service;
        private final SingletonCImpl singletonCImpl;

        public /* synthetic */ ServiceCBuilder(SingletonCImpl singletonCImpl, int i11) {
            this(singletonCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ServiceC.Builder
        public ServiceCBuilder service(Service service) {
            service.getClass();
            this.service = service;
            return this;
        }

        private ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.singletonCImpl = singletonCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ServiceC.Builder
        public SmartCaptureApplication_HiltComponents.ServiceC build() {
            AbstractC11696d6.m20974a(Service.class, this.service);
            return new ServiceCImpl(this.singletonCImpl, this.service);
        }
    }

    public static final class ServiceCImpl extends SmartCaptureApplication_HiltComponents.ServiceC {
        private final ServiceCImpl serviceCImpl = this;
        private final SingletonCImpl singletonCImpl;

        public ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
            this.singletonCImpl = singletonCImpl;
        }
    }

    public static final class SingletonCImpl extends SmartCaptureApplication_HiltComponents.SingletonC {
        private final ApplicationContextModule applicationContextModule;
        Provider dataCollectorProvider;
        Provider gestureStateManagerProvider;
        private final SingletonCImpl singletonCImpl = this;
        Provider textButtonManagerProvider;

        public static final class SwitchingProvider<T> implements Provider {

            /* JADX INFO: renamed from: id */
            private final int f9884id;
            private final SingletonCImpl singletonCImpl;

            public SwitchingProvider(SingletonCImpl singletonCImpl, int id2) {
                this.singletonCImpl = singletonCImpl;
                this.f9884id = id2;
            }

            @Override // p269ku.InterfaceC6439a
            public T get() {
                int i11 = this.f9884id;
                if (i11 == 0) {
                    return (T) new GestureStateManager();
                }
                if (i11 == 1) {
                    return (T) new TextButtonManager();
                }
                if (i11 == 2) {
                    return (T) new DataCollector();
                }
                throw new AssertionError(this.f9884id);
            }
        }

        public SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
            this.applicationContextModule = applicationContextModuleParam;
            initialize(applicationContextModuleParam);
        }

        private void initialize(final ApplicationContextModule applicationContextModuleParam) {
            this.gestureStateManagerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, 0));
            this.textButtonManagerProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, 1));
            this.dataCollectorProvider = C8252a.m17351a(new SwitchingProvider(this.singletonCImpl, 2));
        }

        private SmartCaptureApplication injectSmartCaptureApplication2(SmartCaptureApplication instance) {
            SmartCaptureApplication_MembersInjector.injectImageFileRepository(instance, imageFileRepository());
            return instance;
        }

        public AiCraftLoggingManager aiCraftLoggingManager() {
            Context context = this.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            AiSelectProvidesModule.f11961a.getClass();
            AiCraftLoggingManager.f11962c.getClass();
            return AiCraftLoggingManager.Companion.m5959a(context);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.SingletonC
        public Set<Boolean> getDisableFragmentGetContextFix() {
            int i11 = AbstractC0223i.f679c;
            return C0237w.f721M;
        }

        public ImageFileRepository imageFileRepository() {
            Context context = this.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            RepositoryModule.f12156a.getClass();
            return new ImageFileRepositoryImpl(context);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_GeneratedInjector
        public void injectSmartCaptureApplication(SmartCaptureApplication smartCaptureApplication) {
            injectSmartCaptureApplication2(smartCaptureApplication);
        }

        public IntelligentAnalyticsManager intelligentAnalyticsManager() {
            Context context = this.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            AiSelectProvidesModule.f11961a.getClass();
            IntelligentAnalyticsManager.f12853c.getClass();
            if (IntelligentAnalyticsManager.f12854d == null) {
                IntelligentAnalyticsManager intelligentAnalyticsManager = new IntelligentAnalyticsManager();
                IntelligentAnalyticsManager.f12854d = intelligentAnalyticsManager;
                intelligentAnalyticsManager.mo6201b(context);
            }
            IntelligentAnalyticsManager intelligentAnalyticsManager2 = IntelligentAnalyticsManager.f12854d;
            AbstractC6405j.m14275c(intelligentAnalyticsManager2);
            return intelligentAnalyticsManager2;
        }

        public ObjectCaptureDataManager objectCaptureDataManager() {
            Context context = this.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            DataManagerModule.f11515a.getClass();
            return new ObjectCaptureDataManager(context);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.SingletonC, nr.InterfaceC7640c
        public ActivityRetainedComponentBuilder retainedComponentBuilder() {
            return new ActivityRetainedCBuilder(this.singletonCImpl, 0);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.SingletonC
        public ServiceComponentBuilder serviceComponentBuilder() {
            return new ServiceCBuilder(this.singletonCImpl, 0);
        }

        public ToastManager toastManager() {
            Context context = this.applicationContextModule.f20748a;
            AbstractC11696d6.m20975b(context);
            AiSelectProvidesModule.f11961a.getClass();
            ToastManager.f10695c.getClass();
            return ToastManager.Companion.m5654a(context);
        }
    }

    public static final class ViewCBuilder implements SmartCaptureApplication_HiltComponents.ViewC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        public /* synthetic */ ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, int i11) {
            this(singletonCImpl, activityRetainedCImpl, activityCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewC.Builder
        public ViewCBuilder view(View view) {
            view.getClass();
            this.view = view;
            return this;
        }

        private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewC.Builder
        public SmartCaptureApplication_HiltComponents.ViewC build() {
            AbstractC11696d6.m20974a(View.class, this.view);
            return new ViewCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.view);
        }
    }

    public static final class ViewCImpl extends SmartCaptureApplication_HiltComponents.ViewC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewCImpl viewCImpl = this;

        public ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }
    }

    public static final class ViewModelCBuilder implements SmartCaptureApplication_HiltComponents.ViewModelC.Builder {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private SavedStateHandle savedStateHandle;
        private final SingletonCImpl singletonCImpl;
        private ViewModelLifecycle viewModelLifecycle;

        public /* synthetic */ ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int i11) {
            this(singletonCImpl, activityRetainedCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewModelC.Builder, dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
            handle.getClass();
            this.savedStateHandle = handle;
            return this;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewModelC.Builder, dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
            viewModelLifecycle.getClass();
            this.viewModelLifecycle = viewModelLifecycle;
            return this;
        }

        private ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewModelC.Builder, dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public SmartCaptureApplication_HiltComponents.ViewModelC build() {
            AbstractC11696d6.m20974a(SavedStateHandle.class, this.savedStateHandle);
            AbstractC11696d6.m20974a(ViewModelLifecycle.class, this.viewModelLifecycle);
            return new ViewModelCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.savedStateHandle, this.viewModelLifecycle);
        }
    }

    public static final class ViewModelCImpl extends SmartCaptureApplication_HiltComponents.ViewModelC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        Provider aiSelectUiViewModelProvider;
        Provider capsuleUiViewModelProvider;
        Provider cropHandlerViewModelProvider;
        Provider factoryProvider;
        Provider objectCaptureViewModelProvider;
        Provider screenCaptureViewModelProvider;
        private final SingletonCImpl singletonCImpl;
        Provider textExtractionViewModelProvider;
        private final ViewModelCImpl viewModelCImpl = this;

        public static final class SwitchingProvider<T> implements Provider {
            private final ActivityRetainedCImpl activityRetainedCImpl;

            /* JADX INFO: renamed from: id */
            private final int f9885id;
            private final SingletonCImpl singletonCImpl;
            private final ViewModelCImpl viewModelCImpl;

            public SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int id2) {
                this.singletonCImpl = singletonCImpl;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.viewModelCImpl = viewModelCImpl;
                this.f9885id = id2;
            }

            @Override // p269ku.InterfaceC6439a
            public T get() {
                switch (this.f9885id) {
                    case 0:
                        return (T) new AiSelectUiViewModel();
                    case 1:
                        return (T) new CapsuleUiViewModel((TextButtonManager) this.singletonCImpl.textButtonManagerProvider.get(), (DataCollector) this.singletonCImpl.dataCollectorProvider.get());
                    case 2:
                        Context context = this.singletonCImpl.applicationContextModule.f20748a;
                        AbstractC11696d6.m20975b(context);
                        return (T) new CropHandlerViewModel(context);
                    case 3:
                        Context context2 = this.singletonCImpl.applicationContextModule.f20748a;
                        AbstractC11696d6.m20975b(context2);
                        return (T) new ObjectCaptureViewModel(context2, this.singletonCImpl.objectCaptureDataManager());
                    case 4:
                        Context context3 = this.singletonCImpl.applicationContextModule.f20748a;
                        AbstractC11696d6.m20975b(context3);
                        return (T) new ScreenCaptureViewModel(context3);
                    case 5:
                        return (T) new TextExtractionViewModel((TextExtractionViewHelper.Factory) this.viewModelCImpl.factoryProvider.get(), (GestureStateManager) this.singletonCImpl.gestureStateManagerProvider.get());
                    case 6:
                        return (T) new TextExtractionViewHelper.Factory() { // from class: com.samsung.android.app.DaggerSmartCaptureApplication_HiltComponents_SingletonC.ViewModelCImpl.SwitchingProvider.1
                            @Override // com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper.Factory
                            public TextExtractionViewHelper create(Context context4, TextExtractionViewController textExtractionViewController, TextExtractionWrapper textExtraction, ImageOverlayHelperWrapper imageOverlayHelper, Function0 isTextSelectionModeProvider, TextExtractionViewHelper.TranslationStateCallback translationStateCallback, OverlayViewController overlayController, CropBoundaryRectController cropBoundaryRectController, CropBoundaryHolder cropBoundaryHolder, CoroutineScope coroutineScope) {
                                return new TextExtractionViewHelper(context4, textExtractionViewController, textExtraction, imageOverlayHelper, isTextSelectionModeProvider, translationStateCallback, overlayController, cropBoundaryRectController, cropBoundaryHolder, coroutineScope);
                            }
                        };
                    default:
                        throw new AssertionError(this.f9885id);
                }
            }
        }

        public ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            initialize(savedStateHandleParam, viewModelLifecycleParam);
        }

        private void initialize(final SavedStateHandle savedStateHandleParam, final ViewModelLifecycle viewModelLifecycleParam) {
            this.aiSelectUiViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 0);
            this.capsuleUiViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 1);
            this.cropHandlerViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 2);
            this.objectCaptureViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 3);
            this.screenCaptureViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 4);
            SwitchingProvider switchingProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 6);
            C8254c c8254c = new C8254c();
            c8254c.f34782b = C8254c.f34780c;
            c8254c.f34781a = switchingProvider;
            this.factoryProvider = c8254c;
            this.textExtractionViewModelProvider = new SwitchingProvider(this.singletonCImpl, this.activityRetainedCImpl, this.viewModelCImpl, 5);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewModelC, mr.InterfaceC7300e
        public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
            return C0236v.f713s;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewModelC, mr.InterfaceC7300e
        public Map<Class<?>, InterfaceC6439a> getHiltViewModelMap() {
            AbstractC1708a.m3538b(6, "expectedSize");
            C0222h c0222h = new C0222h(6);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel", this.aiSelectUiViewModelProvider);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel", this.capsuleUiViewModelProvider);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel", this.cropHandlerViewModelProvider);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel", this.objectCaptureViewModelProvider);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel", this.screenCaptureViewModelProvider);
            c0222h.m544s("com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel", this.textExtractionViewModelProvider);
            return new C8253b(c0222h.m534e(true));
        }
    }

    public static final class ViewWithFragmentCBuilder implements SmartCaptureApplication_HiltComponents.ViewWithFragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private View view;

        public /* synthetic */ ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, int i11) {
            this(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewWithFragmentC.Builder
        public ViewWithFragmentCBuilder view(View view) {
            view.getClass();
            this.view = view;
            return this;
        }

        private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }

        @Override // com.samsung.android.app.SmartCaptureApplication_HiltComponents.ViewWithFragmentC.Builder
        public SmartCaptureApplication_HiltComponents.ViewWithFragmentC build() {
            AbstractC11696d6.m20974a(View.class, this.view);
            return new ViewWithFragmentCImpl(this.singletonCImpl, this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, this.view);
        }
    }

    public static final class ViewWithFragmentCImpl extends SmartCaptureApplication_HiltComponents.ViewWithFragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final SingletonCImpl singletonCImpl;
        private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

        public ViewWithFragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View viewParam) {
            this.singletonCImpl = singletonCImpl;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }
    }

    private DaggerSmartCaptureApplication_HiltComponents_SingletonC() {
    }

    public static Builder builder() {
        return new Builder(0);
    }
}
