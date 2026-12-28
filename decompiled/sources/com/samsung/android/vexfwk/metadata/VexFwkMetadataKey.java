package com.samsung.android.vexfwk.metadata;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.Size;
import bv.InterfaceC1205a;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefinerCapabilities;
import com.samsung.android.vexfwk.docscan.VexFwkDocRefinerTaskCapabilities;
import com.samsung.android.vexfwk.imageeffect.VexFwkImageEffectCapabilities;
import com.samsung.android.vexfwk.imageenhancer.VexFwkImageEnhancerCapabilities;
import com.samsung.android.vexfwk.imagestyletransfer.VexFwkImageStyleTransferCapabilities;
import com.samsung.android.vexfwk.objeraser.VexFwkObjectExtractorCapabilities;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrCapabilities;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionCapabilities;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionVersion;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersion;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrResultVersionCapabilities;
import com.samsung.android.vexfwk.param.VexFwkBarcodeList;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectFeature;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParams;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectParamsV1;
import com.samsung.android.vexfwk.param.VexFwkBokehEffectSupportedFeatures;
import com.samsung.android.vexfwk.param.VexFwkDepthMapCapabilities;
import com.samsung.android.vexfwk.param.VexFwkDepthMapParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkDocumentDetectionSupportedTypes;
import com.samsung.android.vexfwk.param.VexFwkDocumentDetectionType;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParams;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV1;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerParamsExtV2;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerResult;
import com.samsung.android.vexfwk.param.VexFwkDocumentRefinerSupportedModes;
import com.samsung.android.vexfwk.param.VexFwkDocumentScanRect;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthCapabilities;
import com.samsung.android.vexfwk.param.VexFwkFocalLengthParams;
import com.samsung.android.vexfwk.param.VexFwkFrcStatus;
import com.samsung.android.vexfwk.param.VexFwkIImageTranslatorCapabilities;
import com.samsung.android.vexfwk.param.VexFwkImageClipperInfo;
import com.samsung.android.vexfwk.param.VexFwkImageEffectParams;
import com.samsung.android.vexfwk.param.VexFwkImageEnhancerParams;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerResult;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerV2Result;
import com.samsung.android.vexfwk.param.VexFwkInvisibleWatermarkResult;
import com.samsung.android.vexfwk.param.VexFwkInvisibleWatermarkResultConverter;
import com.samsung.android.vexfwk.param.VexFwkLanguageCapabilities;
import com.samsung.android.vexfwk.param.VexFwkLanguageCodes;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirection;
import com.samsung.android.vexfwk.param.VexFwkLanguageDirections;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverMode;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverSupportedModes;
import com.samsung.android.vexfwk.param.VexFwkOcrAdditionalMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMeta;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV2;
import com.samsung.android.vexfwk.param.VexFwkOcrResultMetaV3;
import com.samsung.android.vexfwk.param.VexFwkParamBoolean;
import com.samsung.android.vexfwk.param.VexFwkParamFloat;
import com.samsung.android.vexfwk.param.VexFwkParamInteger;
import com.samsung.android.vexfwk.param.VexFwkParamIntegerArray;
import com.samsung.android.vexfwk.param.VexFwkParamLong;
import com.samsung.android.vexfwk.param.VexFwkParamPath;
import com.samsung.android.vexfwk.param.VexFwkParamPointF;
import com.samsung.android.vexfwk.param.VexFwkParamSize;
import com.samsung.android.vexfwk.param.VexFwkParamString;
import com.samsung.android.vexfwk.param.VexFwkParamStringArray;
import com.samsung.android.vexfwk.param.VexFwkRequiredLanguages;
import com.samsung.android.vexfwk.param.VexFwkSegmentMap;
import com.samsung.android.vexfwk.param.VexFwkSegmentMapFloat;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorResult;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorSupportedModes;
import com.samsung.android.vexfwk.param.VexFwkUnifiedDetectorSupportedTagsPerMode;
import com.samsung.android.vexfwk.param.VexFwkWineInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Î\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\bt\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 |*\u0004\b\u0000\u0010\u00012\u00020\u0002:l\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001Ó\u0001}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001´\u0001µ\u0001¶\u0001·\u0001¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001¾\u0001¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001Æ\u0001Ç\u0001È\u0001É\u0001Ê\u0001Ë\u0001Ì\u0001Í\u0001Î\u0001Ï\u0001Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001Ù\u0001Ú\u0001Û\u0001Ü\u0001Ý\u0001Þ\u0001ß\u0001à\u0001á\u0001â\u0001ã\u0001ä\u0001å\u0001æ\u0001ç\u0001¨\u0006è\u0001"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "T", "", "name", "", "converter", "Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "tag", "", "<init>", "(Ljava/lang/String;Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getConverter", "()Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "getTag", "()I", "DOCUMENT_RECT", "DOCUMENT_SCAN_RECT", "FRAME_TIMESTAMP_NS", "UPSAMPLE_FACTOR", "ROTATION_DEGREE", "WINE_INFO", "DOCUMENT_REFINE_ENHANCE", "DOCUMENT_REFINE_COLOR_FILTER_TYPE", "DOCUMENT_SCAN_STABILITY", "IMAGE_SIZE", "DOCUMENT_DEWARP_MODE", "AILASSO_TOUCH_COORDINATE", "VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS", "RESULT_CODE", "INPUT_PATH", "OUTPUT_PATH", "MEDIA_SCAN", "LANGUAGE_DIRECTION", "LANGUAGE_DIRECTIONS", "TRANSLATION_CAPABILITIES", "LANGUAGE_CODES", "STRING_RESOURCE_NAME", "TRANSLATION_COMMAND_TYPE", "REQUIRED_LANGUAGES", "OCR_RESULT", "STRING_RESOURCE", "TRANSLATION_RESULT_CODE", "TRANSLATION_ERROR_MESSAGE", "IMAGE_CLIPPER_INFO", "SEGMENT_CATEGORY_MAP", "IMAGE_TAGGER_RESULT", "PORTRAIT_BOKEH_EFFECT", "IMAGE_EFFECT_PARAMS", "FRAME_RATE", "FRC_STATUS", "STYLE_TRANSFER_TYPE", "PORTRAIT_BOKEH_EFFECT_V1", "IMAGE_ENHANCER_PARAMS", "OCR_HAS_TEXT", "OCR_FUNCTION", "PIPELINE_NAME", "OCR_ADDITIONAL_RESULT", "IMAGE_FORMAT", "OCR_RESULT_V2", "OCR_RESULT_VERSION", "DEPTHMAP_PARAMS", "FOCALLENGTH_PARAMS", "FOCALLENGTH_RESULT", "DOCUMENT_REFINE_PARAM", "DOCUMENT_REFINE_RESULT", "UNIFIED_DETECTOR_RESULT", "IMAGE_TAGGER_RESULT_V2", "RESULT_STATUS", "SEGMENT_CONFIDENCE_MAP", "DOCUMENT_RECT_BASE", "DOCUMENT_LINE_INDEX", "DOCUMENT_LINE_CURRENT_POINT", "DOCUMENT_LINE_NEW_POINT", "OCR_RECOGNIZE_OPTION", "BARCODE_RESULT", "OBJECT_EXTRACTOR_CONTOUR_PATH", "OCR_ENCODE_TAGS", "OCR_ENCODED_RESULT", "INVISIBLE_WATERMARK_OPERATION", "INVISIBLE_WATERMARK_RESULT", "COLOR_SPACE", "FLAG_ENABLE_SIS", "DOCUMENT_REFINE_PROCESS_PARAM_1", "OCR_RESULT_V3", "DOCUMENT_REFINE_PROCESS_PARAM_2", "IMAGE_CAPTION_RESULT", "SESSION_OPERATION_TYPE", "SESSION_SUPPORT_OPERATION_TYPES", "SESSION_DOCUMENT_DETECTION_TYPE", "OBJECT_REMOVER_MODE", "DOCUMENT_REFINER_MODE", "UNIFIED_DETECTOR_MODE", "OCR_PROCESS_MODE", "CPU_BOOST", "BARCODE_SCANNER_MODE", "BARCODE_SCANNER_MAX_COUNT", "BARCODE_SCANNER_USECASE", "CLIENT_PACKAGE_NAME", "PROPERTY_IS_AVAILABLE", "PROPERTY_DOC_REFINER_CAPABILITIES", "PROPERTY_IMAGE_EFFECT_CAPABILITIES", "PROPERTY_IMAGE_TRANSLATION_CAPABILITIES", "PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES", "PROPERTY_BOKEH_EFFECT_VERSION", "PROPERTY_IMAGE_OCR_CAPABILITIES", "PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES", "PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES", "PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES", "PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS", "PROPERTY_DEPTHMAP_CAPABILITIES", "PROPERTY_FOCAL_LENGTH_CAPABILITIES", "PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES", "PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES", "PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE", "PROPERTY_DOC_REFINER_TASK_CAPABILITIES", "PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES", "PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES", "PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES", "PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES", "PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT", "PROPERTY_IMAGE_ENHANCER_CAPABILITIES", "PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES", "Companion", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$AILASSO_TOUCH_COORDINATE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_MAX_COUNT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_USECASE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$CLIENT_PACKAGE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$COLOR_SPACE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$CPU_BOOST;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DEPTHMAP_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_DEWARP_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_CURRENT_POINT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_INDEX;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_NEW_POINT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_RECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_RECT_BASE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_COLOR_FILTER_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_ENHANCE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PARAM;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PROCESS_PARAM_1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PROCESS_PARAM_2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_SCAN_RECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_SCAN_STABILITY;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FLAG_ENABLE_SIS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FOCALLENGTH_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FOCALLENGTH_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRAME_RATE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRAME_TIMESTAMP_NS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRC_STATUS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_CAPTION_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_CLIPPER_INFO;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_EFFECT_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_ENHANCER_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_FORMAT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_SIZE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_TAGGER_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_TAGGER_RESULT_V2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INPUT_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INVISIBLE_WATERMARK_OPERATION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INVISIBLE_WATERMARK_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_CODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_DIRECTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_DIRECTIONS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$MEDIA_SCAN;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OBJECT_EXTRACTOR_CONTOUR_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OBJECT_REMOVER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ADDITIONAL_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ENCODED_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ENCODE_TAGS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_FUNCTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_HAS_TEXT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_PROCESS_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RECOGNIZE_OPTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_V2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_V3;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_VERSION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OUTPUT_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PIPELINE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PORTRAIT_BOKEH_EFFECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PORTRAIT_BOKEH_EFFECT_V1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BOKEH_EFFECT_VERSION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DEPTHMAP_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOC_REFINER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOC_REFINER_TASK_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_FOCAL_LENGTH_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_EFFECT_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_ENHANCER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_TRANSLATION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IS_AVAILABLE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$REQUIRED_LANGUAGES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$RESULT_CODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$RESULT_STATUS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$ROTATION_DEGREE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SEGMENT_CATEGORY_MAP;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SEGMENT_CONFIDENCE_MAP;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_DOCUMENT_DETECTION_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_OPERATION_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_SUPPORT_OPERATION_TYPES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STRING_RESOURCE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STRING_RESOURCE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STYLE_TRANSFER_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_COMMAND_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_ERROR_MESSAGE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_RESULT_CODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UNIFIED_DETECTOR_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UNIFIED_DETECTOR_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UPSAMPLE_FACTOR;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$WINE_INFO;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkMetadataKey<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int TAG_MESSAGE_START = 0;
    private static final int TAG_PROPERTY_START = 131072;
    private static final int TAG_SESSION_START = 65536;
    private final IVexFwkMetadataConverter<T> converter;
    private final String name;
    private final int tag;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$AILASSO_TOUCH_COORDINATE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Landroid/graphics/PointF;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class AILASSO_TOUCH_COORDINATE extends VexFwkMetadataKey<PointF> {
        public static final AILASSO_TOUCH_COORDINATE INSTANCE = new AILASSO_TOUCH_COORDINATE();

        private AILASSO_TOUCH_COORDINATE() {
            super("vexfwk.message.touchCoordinate", VexFwkParamPointF.INSTANCE, 14, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AILASSO_TOUCH_COORDINATE);
        }

        public int hashCode() {
            return -1486647658;
        }

        public String toString() {
            return "AILASSO_TOUCH_COORDINATE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeList;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BARCODE_RESULT extends VexFwkMetadataKey<VexFwkBarcodeList> {
        public static final BARCODE_RESULT INSTANCE = new BARCODE_RESULT();

        private BARCODE_RESULT() {
            super("vexfwk.message.barcodeResult", VexFwkBarcodeList.INSTANCE, 62, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BARCODE_RESULT);
        }

        public int hashCode() {
            return 745402029;
        }

        public String toString() {
            return "BARCODE_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_MAX_COUNT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BARCODE_SCANNER_MAX_COUNT extends VexFwkMetadataKey<Integer> {
        public static final BARCODE_SCANNER_MAX_COUNT INSTANCE = new BARCODE_SCANNER_MAX_COUNT();

        private BARCODE_SCANNER_MAX_COUNT() {
            super("vexfwk.session.barcodeScannerMaxCount", VexFwkParamInteger.INSTANCE, 65545, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BARCODE_SCANNER_MAX_COUNT);
        }

        public int hashCode() {
            return -1220692861;
        }

        public String toString() {
            return "BARCODE_SCANNER_MAX_COUNT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BARCODE_SCANNER_MODE extends VexFwkMetadataKey<Integer> {
        public static final BARCODE_SCANNER_MODE INSTANCE = new BARCODE_SCANNER_MODE();

        private BARCODE_SCANNER_MODE() {
            super("vexfwk.session.barcodeScannerMode", VexFwkParamInteger.INSTANCE, 65544, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BARCODE_SCANNER_MODE);
        }

        public int hashCode() {
            return 466217460;
        }

        public String toString() {
            return "BARCODE_SCANNER_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$BARCODE_SCANNER_USECASE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BARCODE_SCANNER_USECASE extends VexFwkMetadataKey<Integer> {
        public static final BARCODE_SCANNER_USECASE INSTANCE = new BARCODE_SCANNER_USECASE();

        private BARCODE_SCANNER_USECASE() {
            super("vexfwk.session.barcodeScannerUsecase", VexFwkParamInteger.INSTANCE, 65546, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BARCODE_SCANNER_USECASE);
        }

        public int hashCode() {
            return 2080623398;
        }

        public String toString() {
            return "BARCODE_SCANNER_USECASE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$CLIENT_PACKAGE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class CLIENT_PACKAGE_NAME extends VexFwkMetadataKey<String> {
        public static final CLIENT_PACKAGE_NAME INSTANCE = new CLIENT_PACKAGE_NAME();

        private CLIENT_PACKAGE_NAME() {
            super("vexfwk.session.clientPackageName", VexFwkParamString.INSTANCE, 65547, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CLIENT_PACKAGE_NAME);
        }

        public int hashCode() {
            return -417858617;
        }

        public String toString() {
            return "CLIENT_PACKAGE_NAME";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$COLOR_SPACE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class COLOR_SPACE extends VexFwkMetadataKey<Integer> {
        public static final COLOR_SPACE INSTANCE = new COLOR_SPACE();

        private COLOR_SPACE() {
            super("vexfwk.message.colorSpace", VexFwkParamInteger.INSTANCE, 68, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof COLOR_SPACE);
        }

        public int hashCode() {
            return -1856784199;
        }

        public String toString() {
            return "COLOR_SPACE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$CPU_BOOST;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class CPU_BOOST extends VexFwkMetadataKey<Integer> {
        public static final CPU_BOOST INSTANCE = new CPU_BOOST();

        private CPU_BOOST() {
            super("vexfwk.session.cpuBoost", VexFwkParamInteger.INSTANCE, 65543, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CPU_BOOST);
        }

        public int hashCode() {
            return 12573083;
        }

        public String toString() {
            return "CPU_BOOST";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\u0086\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\nH\u0096\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$Companion;", "", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "<init>", "()V", "TAG_MESSAGE_START", "", "TAG_SESSION_START", "TAG_PROPERTY_START", "iterator", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion implements Iterable<VexFwkMetadataKey<?>>, InterfaceC1205a {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // java.lang.Iterable
        public Iterator<VexFwkMetadataKey<?>> iterator() {
            List listMo14267j = AbstractC6416u.f28156a.mo14287b(VexFwkMetadataKey.class).mo14267j();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo14267j.iterator();
            while (it.hasNext()) {
                VexFwkMetadataKey vexFwkMetadataKey = (VexFwkMetadataKey) ((KClass) it.next()).mo14269l();
                if (vexFwkMetadataKey != null) {
                    arrayList.add(vexFwkMetadataKey);
                }
            }
            return arrayList.iterator();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DEPTHMAP_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDepthMapParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DEPTHMAP_PARAMS extends VexFwkMetadataKey<VexFwkDepthMapParams> {
        public static final DEPTHMAP_PARAMS INSTANCE = new DEPTHMAP_PARAMS();

        private DEPTHMAP_PARAMS() {
            super("vexfwk.message.depthmapParams", VexFwkDepthMapParams.INSTANCE, 48, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DEPTHMAP_PARAMS);
        }

        public int hashCode() {
            return 550219035;
        }

        public String toString() {
            return "DEPTHMAP_PARAMS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_DEWARP_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_DEWARP_MODE extends VexFwkMetadataKey<Integer> {
        public static final DOCUMENT_DEWARP_MODE INSTANCE = new DOCUMENT_DEWARP_MODE();

        private DOCUMENT_DEWARP_MODE() {
            super("vexfwk.message.documentDewarpMode", VexFwkParamInteger.INSTANCE, 13, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_DEWARP_MODE);
        }

        public int hashCode() {
            return -129699450;
        }

        public String toString() {
            return "DOCUMENT_DEWARP_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_CURRENT_POINT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_LINE_CURRENT_POINT extends VexFwkMetadataKey<VexFwkDocumentCorners> {
        public static final DOCUMENT_LINE_CURRENT_POINT INSTANCE = new DOCUMENT_LINE_CURRENT_POINT();

        private DOCUMENT_LINE_CURRENT_POINT() {
            super("vexfwk.message.documentLineCurrentPoint", VexFwkDocumentCorners.INSTANCE, 59, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_LINE_CURRENT_POINT);
        }

        public int hashCode() {
            return 1077758322;
        }

        public String toString() {
            return "DOCUMENT_LINE_CURRENT_POINT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_INDEX;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_LINE_INDEX extends VexFwkMetadataKey<int[]> {
        public static final DOCUMENT_LINE_INDEX INSTANCE = new DOCUMENT_LINE_INDEX();

        private DOCUMENT_LINE_INDEX() {
            super("vexfwk.message.documentLineIndex", VexFwkParamIntegerArray.INSTANCE, 58, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_LINE_INDEX);
        }

        public int hashCode() {
            return -763920614;
        }

        public String toString() {
            return "DOCUMENT_LINE_INDEX";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_LINE_NEW_POINT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_LINE_NEW_POINT extends VexFwkMetadataKey<VexFwkDocumentCorners> {
        public static final DOCUMENT_LINE_NEW_POINT INSTANCE = new DOCUMENT_LINE_NEW_POINT();

        private DOCUMENT_LINE_NEW_POINT() {
            super("vexfwk.message.documentLineNewPoint", VexFwkDocumentCorners.INSTANCE, 60, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_LINE_NEW_POINT);
        }

        public int hashCode() {
            return 362981465;
        }

        public String toString() {
            return "DOCUMENT_LINE_NEW_POINT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_RECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_RECT extends VexFwkMetadataKey<VexFwkDocumentCorners> {
        public static final DOCUMENT_RECT INSTANCE = new DOCUMENT_RECT();

        private DOCUMENT_RECT() {
            super("vexfwk.message.documentRect", VexFwkDocumentCorners.INSTANCE, 0, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_RECT);
        }

        public int hashCode() {
            return -2058948969;
        }

        public String toString() {
            return "DOCUMENT_RECT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_RECT_BASE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_RECT_BASE extends VexFwkMetadataKey<VexFwkDocumentCorners> {
        public static final DOCUMENT_RECT_BASE INSTANCE = new DOCUMENT_RECT_BASE();

        private DOCUMENT_RECT_BASE() {
            super("vexfwk.message.documentRectBase", VexFwkDocumentCorners.INSTANCE, 57, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_RECT_BASE);
        }

        public int hashCode() {
            return -18657415;
        }

        public String toString() {
            return "DOCUMENT_RECT_BASE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerModes;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINER_MODE extends VexFwkMetadataKey<VexFwkDocumentRefinerModes> {
        public static final DOCUMENT_REFINER_MODE INSTANCE = new DOCUMENT_REFINER_MODE();

        private DOCUMENT_REFINER_MODE() {
            super("vexfwk.session.documentRefinerMode", VexFwkDocumentRefinerModes.INSTANCE, 65540, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINER_MODE);
        }

        public int hashCode() {
            return -357046320;
        }

        public String toString() {
            return "DOCUMENT_REFINER_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_COLOR_FILTER_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_COLOR_FILTER_TYPE extends VexFwkMetadataKey<Integer> {
        public static final DOCUMENT_REFINE_COLOR_FILTER_TYPE INSTANCE = new DOCUMENT_REFINE_COLOR_FILTER_TYPE();

        private DOCUMENT_REFINE_COLOR_FILTER_TYPE() {
            super("vexfwk.message.documentRefineColorFilterType", VexFwkParamInteger.INSTANCE, 10, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_COLOR_FILTER_TYPE);
        }

        public int hashCode() {
            return 1830234246;
        }

        public String toString() {
            return "DOCUMENT_REFINE_COLOR_FILTER_TYPE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_ENHANCE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_ENHANCE extends VexFwkMetadataKey<Integer> {
        public static final DOCUMENT_REFINE_ENHANCE INSTANCE = new DOCUMENT_REFINE_ENHANCE();

        private DOCUMENT_REFINE_ENHANCE() {
            super("vexfwk.message.documentRefineEnhance", VexFwkParamInteger.INSTANCE, 9, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_ENHANCE);
        }

        public int hashCode() {
            return 79394735;
        }

        public String toString() {
            return "DOCUMENT_REFINE_ENHANCE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PARAM;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_PARAM extends VexFwkMetadataKey<VexFwkDocumentRefinerParams> {
        public static final DOCUMENT_REFINE_PARAM INSTANCE = new DOCUMENT_REFINE_PARAM();

        private DOCUMENT_REFINE_PARAM() {
            super("vexfwk.message.documentRefineParam", VexFwkDocumentRefinerParams.INSTANCE, 51, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_PARAM);
        }

        public int hashCode() {
            return 925134;
        }

        public String toString() {
            return "DOCUMENT_REFINE_PARAM";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PROCESS_PARAM_1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV1;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_PROCESS_PARAM_1 extends VexFwkMetadataKey<VexFwkDocumentRefinerParamsExtV1> {
        public static final DOCUMENT_REFINE_PROCESS_PARAM_1 INSTANCE = new DOCUMENT_REFINE_PROCESS_PARAM_1();

        private DOCUMENT_REFINE_PROCESS_PARAM_1() {
            super("vexfwk.message.documentRefinerProcessParam1", VexFwkDocumentRefinerParamsExtV1.INSTANCE, 70, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_PROCESS_PARAM_1);
        }

        public int hashCode() {
            return -380383472;
        }

        public String toString() {
            return "DOCUMENT_REFINE_PROCESS_PARAM_1";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_PROCESS_PARAM_2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV2;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_PROCESS_PARAM_2 extends VexFwkMetadataKey<VexFwkDocumentRefinerParamsExtV2> {
        public static final DOCUMENT_REFINE_PROCESS_PARAM_2 INSTANCE = new DOCUMENT_REFINE_PROCESS_PARAM_2();

        private DOCUMENT_REFINE_PROCESS_PARAM_2() {
            super("vexfwk.message.documentRefinerProcessParam2", VexFwkDocumentRefinerParamsExtV2.INSTANCE, 72, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_PROCESS_PARAM_2);
        }

        public int hashCode() {
            return -380383471;
        }

        public String toString() {
            return "DOCUMENT_REFINE_PROCESS_PARAM_2";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_REFINE_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_REFINE_RESULT extends VexFwkMetadataKey<VexFwkDocumentRefinerResult> {
        public static final DOCUMENT_REFINE_RESULT INSTANCE = new DOCUMENT_REFINE_RESULT();

        private DOCUMENT_REFINE_RESULT() {
            super("vexfwk.message.documentRefineResult", VexFwkDocumentRefinerResult.INSTANCE, 52, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_REFINE_RESULT);
        }

        public int hashCode() {
            return 89680604;
        }

        public String toString() {
            return "DOCUMENT_REFINE_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_SCAN_RECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentScanRect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_SCAN_RECT extends VexFwkMetadataKey<VexFwkDocumentScanRect> {
        public static final DOCUMENT_SCAN_RECT INSTANCE = new DOCUMENT_SCAN_RECT();

        private DOCUMENT_SCAN_RECT() {
            super("vexfwk.message.documentScanRect", VexFwkDocumentScanRect.INSTANCE, 1, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_SCAN_RECT);
        }

        public int hashCode() {
            return 1331899795;
        }

        public String toString() {
            return "DOCUMENT_SCAN_RECT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$DOCUMENT_SCAN_STABILITY;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DOCUMENT_SCAN_STABILITY extends VexFwkMetadataKey<Integer> {
        public static final DOCUMENT_SCAN_STABILITY INSTANCE = new DOCUMENT_SCAN_STABILITY();

        private DOCUMENT_SCAN_STABILITY() {
            super("vexfwk.message.documentScanStability", VexFwkParamInteger.INSTANCE, 11, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DOCUMENT_SCAN_STABILITY);
        }

        public int hashCode() {
            return -1048309446;
        }

        public String toString() {
            return "DOCUMENT_SCAN_STABILITY";
        }
    }

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FLAG_ENABLE_SIS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FLAG_ENABLE_SIS extends VexFwkMetadataKey<Boolean> {
        public static final FLAG_ENABLE_SIS INSTANCE = new FLAG_ENABLE_SIS();

        private FLAG_ENABLE_SIS() {
            super("vexfwk.message.enableSISFlag", VexFwkParamBoolean.INSTANCE, 69, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FLAG_ENABLE_SIS);
        }

        public int hashCode() {
            return -826329341;
        }

        public String toString() {
            return "FLAG_ENABLE_SIS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FOCALLENGTH_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkFocalLengthParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FOCALLENGTH_PARAMS extends VexFwkMetadataKey<VexFwkFocalLengthParams> {
        public static final FOCALLENGTH_PARAMS INSTANCE = new FOCALLENGTH_PARAMS();

        private FOCALLENGTH_PARAMS() {
            super("vexfwk.message.focalLengthParams", VexFwkFocalLengthParams.INSTANCE, 49, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FOCALLENGTH_PARAMS);
        }

        public int hashCode() {
            return -1643868117;
        }

        public String toString() {
            return "FOCALLENGTH_PARAMS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FOCALLENGTH_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FOCALLENGTH_RESULT extends VexFwkMetadataKey<Float> {
        public static final FOCALLENGTH_RESULT INSTANCE = new FOCALLENGTH_RESULT();

        private FOCALLENGTH_RESULT() {
            super("vexfwk.message.focalLengthResult", VexFwkParamFloat.INSTANCE, 50, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FOCALLENGTH_RESULT);
        }

        public int hashCode() {
            return -1582866750;
        }

        public String toString() {
            return "FOCALLENGTH_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRAME_RATE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FRAME_RATE extends VexFwkMetadataKey<Float> {
        public static final FRAME_RATE INSTANCE = new FRAME_RATE();

        private FRAME_RATE() {
            super("vexfwk.message.frameRate", VexFwkParamFloat.INSTANCE, 36, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FRAME_RATE);
        }

        public int hashCode() {
            return 1289353955;
        }

        public String toString() {
            return "FRAME_RATE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRAME_TIMESTAMP_NS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FRAME_TIMESTAMP_NS extends VexFwkMetadataKey<Long> {
        public static final FRAME_TIMESTAMP_NS INSTANCE = new FRAME_TIMESTAMP_NS();

        private FRAME_TIMESTAMP_NS() {
            super("vexfwk.message.frameTimestampNs", VexFwkParamLong.INSTANCE, 2, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FRAME_TIMESTAMP_NS);
        }

        public int hashCode() {
            return 911215793;
        }

        public String toString() {
            return "FRAME_TIMESTAMP_NS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$FRC_STATUS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkFrcStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class FRC_STATUS extends VexFwkMetadataKey<VexFwkFrcStatus> {
        public static final FRC_STATUS INSTANCE = new FRC_STATUS();

        private FRC_STATUS() {
            super("vexfwk.message.frcStatus", VexFwkFrcStatus.INSTANCE, 37, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FRC_STATUS);
        }

        public int hashCode() {
            return -334634357;
        }

        public String toString() {
            return "FRC_STATUS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_CAPTION_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_CAPTION_RESULT extends VexFwkMetadataKey<String> {
        public static final IMAGE_CAPTION_RESULT INSTANCE = new IMAGE_CAPTION_RESULT();

        private IMAGE_CAPTION_RESULT() {
            super("vexfwk.message.imageCaptionResult", VexFwkParamString.INSTANCE, 73, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_CAPTION_RESULT);
        }

        public int hashCode() {
            return -1641587381;
        }

        public String toString() {
            return "IMAGE_CAPTION_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_CLIPPER_INFO;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkImageClipperInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_CLIPPER_INFO extends VexFwkMetadataKey<VexFwkImageClipperInfo> {
        public static final IMAGE_CLIPPER_INFO INSTANCE = new IMAGE_CLIPPER_INFO();

        private IMAGE_CLIPPER_INFO() {
            super("vexfwk.message.imageClipperInfo", VexFwkImageClipperInfo.INSTANCE, 31, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_CLIPPER_INFO);
        }

        public int hashCode() {
            return 1813551061;
        }

        public String toString() {
            return "IMAGE_CLIPPER_INFO";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_EFFECT_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkImageEffectParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_EFFECT_PARAMS extends VexFwkMetadataKey<VexFwkImageEffectParams> {
        public static final IMAGE_EFFECT_PARAMS INSTANCE = new IMAGE_EFFECT_PARAMS();

        private IMAGE_EFFECT_PARAMS() {
            super("vexfwk.property.imageEffectParams", VexFwkImageEffectParams.INSTANCE, 35, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_EFFECT_PARAMS);
        }

        public int hashCode() {
            return -1402868545;
        }

        public String toString() {
            return "IMAGE_EFFECT_PARAMS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_ENHANCER_PARAMS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkImageEnhancerParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_ENHANCER_PARAMS extends VexFwkMetadataKey<VexFwkImageEnhancerParams> {
        public static final IMAGE_ENHANCER_PARAMS INSTANCE = new IMAGE_ENHANCER_PARAMS();

        private IMAGE_ENHANCER_PARAMS() {
            super("vexfwk.property.imageEnhancerParams", VexFwkImageEnhancerParams.INSTANCE, 40, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_ENHANCER_PARAMS);
        }

        public int hashCode() {
            return 102566060;
        }

        public String toString() {
            return "IMAGE_ENHANCER_PARAMS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_FORMAT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_FORMAT extends VexFwkMetadataKey<Integer> {
        public static final IMAGE_FORMAT INSTANCE = new IMAGE_FORMAT();

        private IMAGE_FORMAT() {
            super("vexfwk.message.imageFormat", VexFwkParamInteger.INSTANCE, 45, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_FORMAT);
        }

        public int hashCode() {
            return 529794444;
        }

        public String toString() {
            return "IMAGE_FORMAT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_SIZE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Landroid/util/Size;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_SIZE extends VexFwkMetadataKey<Size> {
        public static final IMAGE_SIZE INSTANCE = new IMAGE_SIZE();

        private IMAGE_SIZE() {
            super("vexfwk.message.imageSize", VexFwkParamSize.INSTANCE, 12, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_SIZE);
        }

        public int hashCode() {
            return 117134038;
        }

        public String toString() {
            return "IMAGE_SIZE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_TAGGER_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_TAGGER_RESULT extends VexFwkMetadataKey<VexFwkImageTaggerResult> {
        public static final IMAGE_TAGGER_RESULT INSTANCE = new IMAGE_TAGGER_RESULT();

        private IMAGE_TAGGER_RESULT() {
            super("vexfwk.message.imageTaggerResult", VexFwkImageTaggerResult.INSTANCE, 33, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_TAGGER_RESULT);
        }

        public int hashCode() {
            return 1501035341;
        }

        public String toString() {
            return "IMAGE_TAGGER_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$IMAGE_TAGGER_RESULT_V2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerV2Result;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class IMAGE_TAGGER_RESULT_V2 extends VexFwkMetadataKey<VexFwkImageTaggerV2Result> {
        public static final IMAGE_TAGGER_RESULT_V2 INSTANCE = new IMAGE_TAGGER_RESULT_V2();

        private IMAGE_TAGGER_RESULT_V2() {
            super("vexfwk.message.imageTaggerResultV2", VexFwkImageTaggerV2Result.INSTANCE, 54, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof IMAGE_TAGGER_RESULT_V2);
        }

        public int hashCode() {
            return -1855548210;
        }

        public String toString() {
            return "IMAGE_TAGGER_RESULT_V2";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INPUT_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class INPUT_PATH extends VexFwkMetadataKey<String> {
        public static final INPUT_PATH INSTANCE = new INPUT_PATH();

        private INPUT_PATH() {
            super("vexfwk.message.inputPath", VexFwkParamString.INSTANCE, 17, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof INPUT_PATH);
        }

        public int hashCode() {
            return -1348479509;
        }

        public String toString() {
            return "INPUT_PATH";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INVISIBLE_WATERMARK_OPERATION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class INVISIBLE_WATERMARK_OPERATION extends VexFwkMetadataKey<Integer> {
        public static final INVISIBLE_WATERMARK_OPERATION INSTANCE = new INVISIBLE_WATERMARK_OPERATION();

        private INVISIBLE_WATERMARK_OPERATION() {
            super("vexfwk.message.invisibleWatermarkOperation", VexFwkParamInteger.INSTANCE, 66, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof INVISIBLE_WATERMARK_OPERATION);
        }

        public int hashCode() {
            return 1602950505;
        }

        public String toString() {
            return "INVISIBLE_WATERMARK_OPERATION";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$INVISIBLE_WATERMARK_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkInvisibleWatermarkResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class INVISIBLE_WATERMARK_RESULT extends VexFwkMetadataKey<VexFwkInvisibleWatermarkResult> {
        public static final INVISIBLE_WATERMARK_RESULT INSTANCE = new INVISIBLE_WATERMARK_RESULT();

        private INVISIBLE_WATERMARK_RESULT() {
            super("vexfwk.message.invisibleWatermarkResult", VexFwkInvisibleWatermarkResultConverter.INSTANCE, 67, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof INVISIBLE_WATERMARK_RESULT);
        }

        public int hashCode() {
            return -278311109;
        }

        public String toString() {
            return "INVISIBLE_WATERMARK_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_CODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCodes;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class LANGUAGE_CODES extends VexFwkMetadataKey<VexFwkLanguageCodes> {
        public static final LANGUAGE_CODES INSTANCE = new LANGUAGE_CODES();

        private LANGUAGE_CODES() {
            super("vexfwk.message.languageCodes", VexFwkLanguageCodes.INSTANCE, 23, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LANGUAGE_CODES);
        }

        public int hashCode() {
            return -1220513232;
        }

        public String toString() {
            return "LANGUAGE_CODES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_DIRECTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class LANGUAGE_DIRECTION extends VexFwkMetadataKey<VexFwkLanguageDirection> {
        public static final LANGUAGE_DIRECTION INSTANCE = new LANGUAGE_DIRECTION();

        private LANGUAGE_DIRECTION() {
            super("vexfwk.message.languageDirection", VexFwkLanguageDirection.INSTANCE, 20, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LANGUAGE_DIRECTION);
        }

        public int hashCode() {
            return 1765166217;
        }

        public String toString() {
            return "LANGUAGE_DIRECTION";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$LANGUAGE_DIRECTIONS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirections;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class LANGUAGE_DIRECTIONS extends VexFwkMetadataKey<VexFwkLanguageDirections> {
        public static final LANGUAGE_DIRECTIONS INSTANCE = new LANGUAGE_DIRECTIONS();

        private LANGUAGE_DIRECTIONS() {
            super("vexfwk.message.languageDirections", VexFwkLanguageDirections.INSTANCE, 21, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LANGUAGE_DIRECTIONS);
        }

        public int hashCode() {
            return -1114422038;
        }

        public String toString() {
            return "LANGUAGE_DIRECTIONS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$MEDIA_SCAN;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class MEDIA_SCAN extends VexFwkMetadataKey<Integer> {
        public static final MEDIA_SCAN INSTANCE = new MEDIA_SCAN();

        private MEDIA_SCAN() {
            super("vexfwk.message.mediaScan", VexFwkParamInteger.INSTANCE, 19, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof MEDIA_SCAN);
        }

        public int hashCode() {
            return -795205527;
        }

        public String toString() {
            return "MEDIA_SCAN";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OBJECT_EXTRACTOR_CONTOUR_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Landroid/graphics/Path;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OBJECT_EXTRACTOR_CONTOUR_PATH extends VexFwkMetadataKey<Path> {
        public static final OBJECT_EXTRACTOR_CONTOUR_PATH INSTANCE = new OBJECT_EXTRACTOR_CONTOUR_PATH();

        private OBJECT_EXTRACTOR_CONTOUR_PATH() {
            super("vexfwk.message.objectExtractorContourPath", VexFwkParamPath.INSTANCE, 63, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OBJECT_EXTRACTOR_CONTOUR_PATH);
        }

        public int hashCode() {
            return 950633460;
        }

        public String toString() {
            return "OBJECT_EXTRACTOR_CONTOUR_PATH";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OBJECT_REMOVER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OBJECT_REMOVER_MODE extends VexFwkMetadataKey<VexFwkObjectRemoverMode> {
        public static final OBJECT_REMOVER_MODE INSTANCE = new OBJECT_REMOVER_MODE();

        private OBJECT_REMOVER_MODE() {
            super("vexfwk.session.objectRemoverMode", VexFwkObjectRemoverMode.INSTANCE, 65539, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OBJECT_REMOVER_MODE);
        }

        public int hashCode() {
            return -1033945917;
        }

        public String toString() {
            return "OBJECT_REMOVER_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ADDITIONAL_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_ADDITIONAL_RESULT extends VexFwkMetadataKey<VexFwkOcrAdditionalMeta> {
        public static final OCR_ADDITIONAL_RESULT INSTANCE = new OCR_ADDITIONAL_RESULT();

        private OCR_ADDITIONAL_RESULT() {
            super("vexfwk.message.ocrAdditionalMeta", VexFwkOcrAdditionalMeta.INSTANCE, 44, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_ADDITIONAL_RESULT);
        }

        public int hashCode() {
            return 1311502147;
        }

        public String toString() {
            return "OCR_ADDITIONAL_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ENCODED_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_ENCODED_RESULT extends VexFwkMetadataKey<String> {
        public static final OCR_ENCODED_RESULT INSTANCE = new OCR_ENCODED_RESULT();

        private OCR_ENCODED_RESULT() {
            super("vexfwk.message.ocrEncodedResult", VexFwkParamString.INSTANCE, 65, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_ENCODED_RESULT);
        }

        public int hashCode() {
            return -1960327360;
        }

        public String toString() {
            return "OCR_ENCODED_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\u0003HÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_ENCODE_TAGS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_ENCODE_TAGS extends VexFwkMetadataKey<String[]> {
        public static final OCR_ENCODE_TAGS INSTANCE = new OCR_ENCODE_TAGS();

        private OCR_ENCODE_TAGS() {
            super("vexfwk.message.ocrEncodeTags", VexFwkParamStringArray.INSTANCE, 64, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_ENCODE_TAGS);
        }

        public int hashCode() {
            return -1140656336;
        }

        public String toString() {
            return "OCR_ENCODE_TAGS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_FUNCTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_FUNCTION extends VexFwkMetadataKey<Integer> {
        public static final OCR_FUNCTION INSTANCE = new OCR_FUNCTION();

        private OCR_FUNCTION() {
            super("vexfwk.message.ocrFunction", VexFwkParamInteger.INSTANCE, 42, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_FUNCTION);
        }

        public int hashCode() {
            return -313334;
        }

        public String toString() {
            return "OCR_FUNCTION";
        }
    }

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_HAS_TEXT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_HAS_TEXT extends VexFwkMetadataKey<Boolean> {
        public static final OCR_HAS_TEXT INSTANCE = new OCR_HAS_TEXT();

        private OCR_HAS_TEXT() {
            super("vexfwk.message.ocrHasText", VexFwkParamBoolean.INSTANCE, 41, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_HAS_TEXT);
        }

        public int hashCode() {
            return -1210863612;
        }

        public String toString() {
            return "OCR_HAS_TEXT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_PROCESS_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_PROCESS_MODE extends VexFwkMetadataKey<Integer> {
        public static final OCR_PROCESS_MODE INSTANCE = new OCR_PROCESS_MODE();

        private OCR_PROCESS_MODE() {
            super("vexfwk.session.ocrProcessMode", VexFwkParamInteger.INSTANCE, 65542, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_PROCESS_MODE);
        }

        public int hashCode() {
            return 627819717;
        }

        public String toString() {
            return "OCR_PROCESS_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RECOGNIZE_OPTION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_RECOGNIZE_OPTION extends VexFwkMetadataKey<VexFwkOcrRecognizeOptions> {
        public static final OCR_RECOGNIZE_OPTION INSTANCE = new OCR_RECOGNIZE_OPTION();

        private OCR_RECOGNIZE_OPTION() {
            super("vexfwk.message.ocrRecognizeOption", VexFwkOcrRecognizeOptions.INSTANCE, 61, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_RECOGNIZE_OPTION);
        }

        public int hashCode() {
            return -250008680;
        }

        public String toString() {
            return "OCR_RECOGNIZE_OPTION";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_RESULT extends VexFwkMetadataKey<VexFwkOcrResultMeta> {
        public static final OCR_RESULT INSTANCE = new OCR_RESULT();

        private OCR_RESULT() {
            super("vexfwk.message.ocrResult", VexFwkOcrResultMeta.INSTANCE, 27, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_RESULT);
        }

        public int hashCode() {
            return -430836529;
        }

        public String toString() {
            return "OCR_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_V2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_RESULT_V2 extends VexFwkMetadataKey<VexFwkOcrResultMetaV2> {
        public static final OCR_RESULT_V2 INSTANCE = new OCR_RESULT_V2();

        private OCR_RESULT_V2() {
            super("vexfwk.message.ocrResultV2", VexFwkOcrResultMetaV2.INSTANCE, 46, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_RESULT_V2);
        }

        public int hashCode() {
            return -1688660980;
        }

        public String toString() {
            return "OCR_RESULT_V2";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_V3;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_RESULT_V3 extends VexFwkMetadataKey<VexFwkOcrResultMetaV3> {
        public static final OCR_RESULT_V3 INSTANCE = new OCR_RESULT_V3();

        private OCR_RESULT_V3() {
            super("vexfwk.message.ocrResultV3", VexFwkOcrResultMetaV3.INSTANCE, 71, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_RESULT_V3);
        }

        public int hashCode() {
            return -1688660979;
        }

        public String toString() {
            return "OCR_RESULT_V3";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OCR_RESULT_VERSION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersion;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OCR_RESULT_VERSION extends VexFwkMetadataKey<VexFwkImageOcrResultVersion> {
        public static final OCR_RESULT_VERSION INSTANCE = new OCR_RESULT_VERSION();

        private OCR_RESULT_VERSION() {
            super("vexfwk.message.ocrResultVersion", VexFwkImageOcrResultVersion.INSTANCE, 47, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OCR_RESULT_VERSION);
        }

        public int hashCode() {
            return -289143480;
        }

        public String toString() {
            return "OCR_RESULT_VERSION";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$OUTPUT_PATH;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class OUTPUT_PATH extends VexFwkMetadataKey<String> {
        public static final OUTPUT_PATH INSTANCE = new OUTPUT_PATH();

        private OUTPUT_PATH() {
            super("vexfwk.message.outputPath", VexFwkParamString.INSTANCE, 18, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OUTPUT_PATH);
        }

        public int hashCode() {
            return -597695374;
        }

        public String toString() {
            return "OUTPUT_PATH";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PIPELINE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PIPELINE_NAME extends VexFwkMetadataKey<String> {
        public static final PIPELINE_NAME INSTANCE = new PIPELINE_NAME();

        private PIPELINE_NAME() {
            super("vexfwk.message.pipelineName", VexFwkParamString.INSTANCE, 43, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PIPELINE_NAME);
        }

        public int hashCode() {
            return -1041427945;
        }

        public String toString() {
            return "PIPELINE_NAME";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PORTRAIT_BOKEH_EFFECT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParams;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PORTRAIT_BOKEH_EFFECT extends VexFwkMetadataKey<VexFwkBokehEffectParams> {
        public static final PORTRAIT_BOKEH_EFFECT INSTANCE = new PORTRAIT_BOKEH_EFFECT();

        private PORTRAIT_BOKEH_EFFECT() {
            super("vexfwk.message.portraitEffectParams", VexFwkBokehEffectParams.INSTANCE, 34, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PORTRAIT_BOKEH_EFFECT);
        }

        public int hashCode() {
            return -1194818558;
        }

        public String toString() {
            return "PORTRAIT_BOKEH_EFFECT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PORTRAIT_BOKEH_EFFECT_V1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectParamsV1;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PORTRAIT_BOKEH_EFFECT_V1 extends VexFwkMetadataKey<VexFwkBokehEffectParamsV1> {
        public static final PORTRAIT_BOKEH_EFFECT_V1 INSTANCE = new PORTRAIT_BOKEH_EFFECT_V1();

        private PORTRAIT_BOKEH_EFFECT_V1() {
            super("vexfwk.message.bokehEffectParamsV1", VexFwkBokehEffectParamsV1.INSTANCE, 39, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PORTRAIT_BOKEH_EFFECT_V1);
        }

        public int hashCode() {
            return 1849381880;
        }

        public String toString() {
            return "PORTRAIT_BOKEH_EFFECT_V1";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT extends VexFwkMetadataKey<Integer> {
        public static final PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT INSTANCE = new PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT();

        private PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT() {
            super("vexfwk.property.barcodeScannerSupportedMaxCount", VexFwkParamInteger.INSTANCE, 131093, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT);
        }

        public int hashCode() {
            return 2126151978;
        }

        public String toString() {
            return "PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES extends VexFwkMetadataKey<int[]> {
        public static final PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES INSTANCE = new PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES();

        private PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES() {
            super("vexfwk.property.barcodeScannerSupportedModes", VexFwkParamIntegerArray.INSTANCE, 131090, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES);
        }

        public int hashCode() {
            return 522620166;
        }

        public String toString() {
            return "PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES extends VexFwkMetadataKey<int[]> {
        public static final PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES INSTANCE = new PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES();

        private PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES() {
            super("vexfwk.property.barcodeScannerSupportedUsecases", VexFwkParamIntegerArray.INSTANCE, 131091, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES);
        }

        public int hashCode() {
            return 459873382;
        }

        public String toString() {
            return "PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/param/VexFwkBokehEffectFeature;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES extends VexFwkMetadataKey<List<? extends VexFwkBokehEffectFeature>> {
        public static final PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES INSTANCE = new PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES();

        private PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES() {
            super("vexfwk.property.bokehEffectSupportedFeatures", VexFwkBokehEffectSupportedFeatures.INSTANCE, 131081, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES);
        }

        public int hashCode() {
            return 517540453;
        }

        public String toString() {
            return "PROPERTY_BOKEH_EFFECT_SUPPORTED_FEATURES";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_BOKEH_EFFECT_VERSION;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_BOKEH_EFFECT_VERSION extends VexFwkMetadataKey<String> {
        public static final PROPERTY_BOKEH_EFFECT_VERSION INSTANCE = new PROPERTY_BOKEH_EFFECT_VERSION();

        private PROPERTY_BOKEH_EFFECT_VERSION() {
            super("vexfwk.property.bokehEffectVersion", VexFwkParamString.INSTANCE, 131077, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_BOKEH_EFFECT_VERSION);
        }

        public int hashCode() {
            return -1537403007;
        }

        public String toString() {
            return "PROPERTY_BOKEH_EFFECT_VERSION";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DEPTHMAP_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDepthMapCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_DEPTHMAP_CAPABILITIES extends VexFwkMetadataKey<VexFwkDepthMapCapabilities> {
        public static final PROPERTY_DEPTHMAP_CAPABILITIES INSTANCE = new PROPERTY_DEPTHMAP_CAPABILITIES();

        private PROPERTY_DEPTHMAP_CAPABILITIES() {
            super("vexfwk.property.depthmapCapabilities", VexFwkDepthMapCapabilities.INSTANCE, 131083, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_DEPTHMAP_CAPABILITIES);
        }

        public int hashCode() {
            return -1750029469;
        }

        public String toString() {
            return "PROPERTY_DEPTHMAP_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES extends VexFwkMetadataKey<List<? extends VexFwkDocumentDetectionType>> {
        public static final PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES INSTANCE = new PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES();

        private PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES() {
            super("vexfwk.property.documentDetectionSupportedTypes", VexFwkDocumentDetectionSupportedTypes.INSTANCE, 131080, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES);
        }

        public int hashCode() {
            return 1702851555;
        }

        public String toString() {
            return "PROPERTY_DOCUMENT_DETECTION_SUPPORTED_TYPES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerModes;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES extends VexFwkMetadataKey<List<? extends VexFwkDocumentRefinerModes>> {
        public static final PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES INSTANCE = new PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES();

        private PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES() {
            super("vexfwk.property.documentRefinerSupportedModes", VexFwkDocumentRefinerSupportedModes.INSTANCE, 131085, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES);
        }

        public int hashCode() {
            return 1555838202;
        }

        public String toString() {
            return "PROPERTY_DOCUMENT_REFINER_SUPPORTED_MODES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOC_REFINER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_DOC_REFINER_CAPABILITIES extends VexFwkMetadataKey<VexFwkDocRefinerCapabilities> {
        public static final PROPERTY_DOC_REFINER_CAPABILITIES INSTANCE = new PROPERTY_DOC_REFINER_CAPABILITIES();

        private PROPERTY_DOC_REFINER_CAPABILITIES() {
            super("vexfwk.property.docRefinerCapabilities", VexFwkDocRefinerCapabilities.INSTANCE, 131073, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_DOC_REFINER_CAPABILITIES);
        }

        public int hashCode() {
            return -1720801104;
        }

        public String toString() {
            return "PROPERTY_DOC_REFINER_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_DOC_REFINER_TASK_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerTaskCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_DOC_REFINER_TASK_CAPABILITIES extends VexFwkMetadataKey<VexFwkDocRefinerTaskCapabilities> {
        public static final PROPERTY_DOC_REFINER_TASK_CAPABILITIES INSTANCE = new PROPERTY_DOC_REFINER_TASK_CAPABILITIES();

        private PROPERTY_DOC_REFINER_TASK_CAPABILITIES() {
            super("vexfwk.property.docRefinerTaskCapabilities", VexFwkDocRefinerTaskCapabilities.INSTANCE, 131088, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_DOC_REFINER_TASK_CAPABILITIES);
        }

        public int hashCode() {
            return 1137045366;
        }

        public String toString() {
            return "PROPERTY_DOC_REFINER_TASK_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_FOCAL_LENGTH_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkFocalLengthCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_FOCAL_LENGTH_CAPABILITIES extends VexFwkMetadataKey<VexFwkFocalLengthCapabilities> {
        public static final PROPERTY_FOCAL_LENGTH_CAPABILITIES INSTANCE = new PROPERTY_FOCAL_LENGTH_CAPABILITIES();

        private PROPERTY_FOCAL_LENGTH_CAPABILITIES() {
            super("vexfwk.property.focalLengthCapabilities", VexFwkFocalLengthCapabilities.INSTANCE, 131084, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_FOCAL_LENGTH_CAPABILITIES);
        }

        public int hashCode() {
            return -1230912292;
        }

        public String toString() {
            return "PROPERTY_FOCAL_LENGTH_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS extends VexFwkMetadataKey<int[]> {
        public static final PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS INSTANCE = new PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS();

        private PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS() {
            super("vexfwk.property.frcAvailableUpsampleFactors", VexFwkParamIntegerArray.INSTANCE, 131082, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS);
        }

        public int hashCode() {
            return -1428740927;
        }

        public String toString() {
            return "PROPERTY_FRC_AVAILABLE_UPSAMPLE_FACTORS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_EFFECT_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/imageeffect/VexFwkImageEffectCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_EFFECT_CAPABILITIES extends VexFwkMetadataKey<VexFwkImageEffectCapabilities> {
        public static final PROPERTY_IMAGE_EFFECT_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_EFFECT_CAPABILITIES();

        private PROPERTY_IMAGE_EFFECT_CAPABILITIES() {
            super("vexfwk.property.imageEffectCapabilities", VexFwkImageEffectCapabilities.INSTANCE, 131074, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_EFFECT_CAPABILITIES);
        }

        public int hashCode() {
            return 17429511;
        }

        public String toString() {
            return "PROPERTY_IMAGE_EFFECT_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_ENHANCER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/imageenhancer/VexFwkImageEnhancerCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_ENHANCER_CAPABILITIES extends VexFwkMetadataKey<VexFwkImageEnhancerCapabilities> {
        public static final PROPERTY_IMAGE_ENHANCER_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_ENHANCER_CAPABILITIES();

        private PROPERTY_IMAGE_ENHANCER_CAPABILITIES() {
            super("vexfwk.property.imageEnhancerCapabilities", VexFwkImageEnhancerCapabilities.INSTANCE, 131094, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_ENHANCER_CAPABILITIES);
        }

        public int hashCode() {
            return 1905660980;
        }

        public String toString() {
            return "PROPERTY_IMAGE_ENHANCER_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_OCR_CAPABILITIES extends VexFwkMetadataKey<VexFwkImageOcrCapabilities> {
        public static final PROPERTY_IMAGE_OCR_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_OCR_CAPABILITIES();

        private PROPERTY_IMAGE_OCR_CAPABILITIES() {
            super("vexfwk.property.imageOcrCapabilities", VexFwkImageOcrCapabilities.INSTANCE, 131078, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_OCR_CAPABILITIES);
        }

        public int hashCode() {
            return -1031969836;
        }

        public String toString() {
            return "PROPERTY_IMAGE_OCR_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrOptionVersion;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES extends VexFwkMetadataKey<List<? extends VexFwkImageOcrOptionVersion>> {
        public static final PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES();

        private PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES() {
            super("vexfwk.property.imageOcrOptionVersionCapabilities", VexFwkImageOcrOptionCapabilities.INSTANCE, 131089, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES);
        }

        public int hashCode() {
            return 329195913;
        }

        public String toString() {
            return "PROPERTY_IMAGE_OCR_OPTION_VERSION_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersion;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES extends VexFwkMetadataKey<List<? extends VexFwkImageOcrResultVersion>> {
        public static final PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES();

        private PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES() {
            super("vexfwk.property.imageOcrResultVersionCapabilities", VexFwkImageOcrResultVersionCapabilities.INSTANCE, 131095, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES);
        }

        public int hashCode() {
            return 1068219105;
        }

        public String toString() {
            return "PROPERTY_IMAGE_OCR_RESULT_VERSION_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES extends VexFwkMetadataKey<VexFwkImageStyleTransferCapabilities> {
        public static final PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES();

        private PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES() {
            super("vexfwk.property.imageStyleTransferCapabilities", VexFwkImageStyleTransferCapabilities.INSTANCE, 131076, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES);
        }

        public int hashCode() {
            return -607748929;
        }

        public String toString() {
            return "PROPERTY_IMAGE_STYLE_TRANSFER_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IMAGE_TRANSLATION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkIImageTranslatorCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IMAGE_TRANSLATION_CAPABILITIES extends VexFwkMetadataKey<VexFwkIImageTranslatorCapabilities> {
        public static final PROPERTY_IMAGE_TRANSLATION_CAPABILITIES INSTANCE = new PROPERTY_IMAGE_TRANSLATION_CAPABILITIES();

        private PROPERTY_IMAGE_TRANSLATION_CAPABILITIES() {
            super("vexfwk.property.imageTranslatorCapabilities", VexFwkIImageTranslatorCapabilities.INSTANCE, 131075, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IMAGE_TRANSLATION_CAPABILITIES);
        }

        public int hashCode() {
            return 1385310241;
        }

        public String toString() {
            return "PROPERTY_IMAGE_TRANSLATION_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_IS_AVAILABLE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_IS_AVAILABLE extends VexFwkMetadataKey<Boolean> {
        public static final PROPERTY_IS_AVAILABLE INSTANCE = new PROPERTY_IS_AVAILABLE();

        private PROPERTY_IS_AVAILABLE() {
            super("vexfwk.property.isAvailable", VexFwkParamBoolean.INSTANCE, 131072, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_IS_AVAILABLE);
        }

        public int hashCode() {
            return -322052851;
        }

        public String toString() {
            return "PROPERTY_IS_AVAILABLE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/objeraser/VexFwkObjectExtractorCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES extends VexFwkMetadataKey<VexFwkObjectExtractorCapabilities> {
        public static final PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES INSTANCE = new PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES();

        private PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES() {
            super("vexfwk.property.objectExtractorCapabilities", VexFwkObjectExtractorCapabilities.INSTANCE, 131092, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES);
        }

        public int hashCode() {
            return -1974761224;
        }

        public String toString() {
            return "PROPERTY_OBJECT_EXTRACTOR_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "Lcom/samsung/android/vexfwk/param/VexFwkObjectRemoverMode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES extends VexFwkMetadataKey<List<? extends VexFwkObjectRemoverMode>> {
        public static final PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES INSTANCE = new PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES();

        private PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES() {
            super("vexfwk.property.objectRemoverSupportedModes", VexFwkObjectRemoverSupportedModes.INSTANCE, 131079, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES);
        }

        public int hashCode() {
            return 1595048999;
        }

        public String toString() {
            return "PROPERTY_OBJECT_REMOVER_SUPPORTED_MODES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Ljava/util/SortedSet;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES extends VexFwkMetadataKey<SortedSet<Integer>> {
        public static final PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES INSTANCE = new PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES();

        private PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES() {
            super("vexfwk.property.unifiedDetectorSupportedModes", VexFwkUnifiedDetectorSupportedModes.INSTANCE, 131086, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES);
        }

        public int hashCode() {
            return 1378580620;
        }

        public String toString() {
            return "PROPERTY_UNIFIED_DETECTOR_SUPPORTED_MODES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorSupportedTagsPerMode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE extends VexFwkMetadataKey<VexFwkUnifiedDetectorSupportedTagsPerMode> {
        public static final PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE INSTANCE = new PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE();

        private PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE() {
            super("vexfwk.property.unifiedDetectorSupportedTagsPerMode", VexFwkUnifiedDetectorSupportedTagsPerMode.INSTANCE, 131087, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE);
        }

        public int hashCode() {
            return -1843521913;
        }

        public String toString() {
            return "PROPERTY_UNIFIED_DETECTOR_SUPPORTED_TAGS_PER_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$REQUIRED_LANGUAGES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkRequiredLanguages;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class REQUIRED_LANGUAGES extends VexFwkMetadataKey<VexFwkRequiredLanguages> {
        public static final REQUIRED_LANGUAGES INSTANCE = new REQUIRED_LANGUAGES();

        private REQUIRED_LANGUAGES() {
            super("vexfwk.message.requiredLanguages", VexFwkRequiredLanguages.INSTANCE, 26, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof REQUIRED_LANGUAGES);
        }

        public int hashCode() {
            return 98846892;
        }

        public String toString() {
            return "REQUIRED_LANGUAGES";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$RESULT_CODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class RESULT_CODE extends VexFwkMetadataKey<VexFwkNodeResultCode> {
        public static final RESULT_CODE INSTANCE = new RESULT_CODE();

        private RESULT_CODE() {
            super("vexfwk.message.resultCode", VexFwkNodeResultCode.INSTANCE, 16, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RESULT_CODE);
        }

        public int hashCode() {
            return -310734690;
        }

        public String toString() {
            return "RESULT_CODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$RESULT_STATUS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class RESULT_STATUS extends VexFwkMetadataKey<Integer> {
        public static final RESULT_STATUS INSTANCE = new RESULT_STATUS();

        private RESULT_STATUS() {
            super("vexfwk.message.resultStatus", VexFwkParamInteger.INSTANCE, 55, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RESULT_STATUS);
        }

        public int hashCode() {
            return -1800681885;
        }

        public String toString() {
            return "RESULT_STATUS";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$ROTATION_DEGREE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ROTATION_DEGREE extends VexFwkMetadataKey<Integer> {
        public static final ROTATION_DEGREE INSTANCE = new ROTATION_DEGREE();

        private ROTATION_DEGREE() {
            super("vexfwk.message.rotationDegree", VexFwkParamInteger.INSTANCE, 4, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ROTATION_DEGREE);
        }

        public int hashCode() {
            return 1721367292;
        }

        public String toString() {
            return "ROTATION_DEGREE";
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SEGMENT_CATEGORY_MAP;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SEGMENT_CATEGORY_MAP extends VexFwkMetadataKey<Map<Integer, ? extends String>> {
        public static final SEGMENT_CATEGORY_MAP INSTANCE = new SEGMENT_CATEGORY_MAP();

        private SEGMENT_CATEGORY_MAP() {
            super("vexfwk.message.segmentCategoryMap", VexFwkSegmentMap.INSTANCE, 32, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SEGMENT_CATEGORY_MAP);
        }

        public int hashCode() {
            return -685743816;
        }

        public String toString() {
            return "SEGMENT_CATEGORY_MAP";
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SEGMENT_CONFIDENCE_MAP;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SEGMENT_CONFIDENCE_MAP extends VexFwkMetadataKey<Map<Integer, ? extends Float>> {
        public static final SEGMENT_CONFIDENCE_MAP INSTANCE = new SEGMENT_CONFIDENCE_MAP();

        private SEGMENT_CONFIDENCE_MAP() {
            super("vexfwk.message.segmentConfidenceMap", VexFwkSegmentMapFloat.INSTANCE, 56, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SEGMENT_CONFIDENCE_MAP);
        }

        public int hashCode() {
            return -812278396;
        }

        public String toString() {
            return "SEGMENT_CONFIDENCE_MAP";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_DOCUMENT_DETECTION_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SESSION_DOCUMENT_DETECTION_TYPE extends VexFwkMetadataKey<VexFwkDocumentDetectionType> {
        public static final SESSION_DOCUMENT_DETECTION_TYPE INSTANCE = new SESSION_DOCUMENT_DETECTION_TYPE();

        private SESSION_DOCUMENT_DETECTION_TYPE() {
            super("vexfwk.session.documentDetectionType", VexFwkDocumentDetectionType.INSTANCE, 65538, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SESSION_DOCUMENT_DETECTION_TYPE);
        }

        public int hashCode() {
            return -1252161538;
        }

        public String toString() {
            return "SESSION_DOCUMENT_DETECTION_TYPE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_OPERATION_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SESSION_OPERATION_TYPE extends VexFwkMetadataKey<Integer> {
        public static final SESSION_OPERATION_TYPE INSTANCE = new SESSION_OPERATION_TYPE();

        private SESSION_OPERATION_TYPE() {
            super("vexfwk.session.operationType", VexFwkParamInteger.INSTANCE, 65536, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SESSION_OPERATION_TYPE);
        }

        public int hashCode() {
            return 1537698028;
        }

        public String toString() {
            return "SESSION_OPERATION_TYPE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$SESSION_SUPPORT_OPERATION_TYPES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SESSION_SUPPORT_OPERATION_TYPES extends VexFwkMetadataKey<int[]> {
        public static final SESSION_SUPPORT_OPERATION_TYPES INSTANCE = new SESSION_SUPPORT_OPERATION_TYPES();

        private SESSION_SUPPORT_OPERATION_TYPES() {
            super("vexfwk.session.supportOperationTypes", VexFwkParamIntegerArray.INSTANCE, 65537, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SESSION_SUPPORT_OPERATION_TYPES);
        }

        public int hashCode() {
            return 1165161047;
        }

        public String toString() {
            return "SESSION_SUPPORT_OPERATION_TYPES";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STRING_RESOURCE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class STRING_RESOURCE extends VexFwkMetadataKey<String> {
        public static final STRING_RESOURCE INSTANCE = new STRING_RESOURCE();

        private STRING_RESOURCE() {
            super("vexfwk.message.stringResource", VexFwkParamString.INSTANCE, 28, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof STRING_RESOURCE);
        }

        public int hashCode() {
            return -1023936309;
        }

        public String toString() {
            return "STRING_RESOURCE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STRING_RESOURCE_NAME;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class STRING_RESOURCE_NAME extends VexFwkMetadataKey<String> {
        public static final STRING_RESOURCE_NAME INSTANCE = new STRING_RESOURCE_NAME();

        private STRING_RESOURCE_NAME() {
            super("vexfwk.message.stringResourceName", VexFwkParamString.INSTANCE, 24, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof STRING_RESOURCE_NAME);
        }

        public int hashCode() {
            return 285866367;
        }

        public String toString() {
            return "STRING_RESOURCE_NAME";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$STYLE_TRANSFER_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class STYLE_TRANSFER_TYPE extends VexFwkMetadataKey<Integer> {
        public static final STYLE_TRANSFER_TYPE INSTANCE = new STYLE_TRANSFER_TYPE();

        private STYLE_TRANSFER_TYPE() {
            super("vexfwk.message.styleTransferType", VexFwkParamInteger.INSTANCE, 38, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof STYLE_TRANSFER_TYPE);
        }

        public int hashCode() {
            return 1284627887;
        }

        public String toString() {
            return "STYLE_TRANSFER_TYPE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_CAPABILITIES;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TRANSLATION_CAPABILITIES extends VexFwkMetadataKey<VexFwkLanguageCapabilities> {
        public static final TRANSLATION_CAPABILITIES INSTANCE = new TRANSLATION_CAPABILITIES();

        private TRANSLATION_CAPABILITIES() {
            super("vexfwk.message.translationCapabilities", VexFwkLanguageCapabilities.INSTANCE, 22, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TRANSLATION_CAPABILITIES);
        }

        public int hashCode() {
            return -768683211;
        }

        public String toString() {
            return "TRANSLATION_CAPABILITIES";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_COMMAND_TYPE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TRANSLATION_COMMAND_TYPE extends VexFwkMetadataKey<Integer> {
        public static final TRANSLATION_COMMAND_TYPE INSTANCE = new TRANSLATION_COMMAND_TYPE();

        private TRANSLATION_COMMAND_TYPE() {
            super("vexfwk.message.translationCommandType", VexFwkParamInteger.INSTANCE, 25, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TRANSLATION_COMMAND_TYPE);
        }

        public int hashCode() {
            return -1590234291;
        }

        public String toString() {
            return "TRANSLATION_COMMAND_TYPE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_ERROR_MESSAGE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TRANSLATION_ERROR_MESSAGE extends VexFwkMetadataKey<String> {
        public static final TRANSLATION_ERROR_MESSAGE INSTANCE = new TRANSLATION_ERROR_MESSAGE();

        private TRANSLATION_ERROR_MESSAGE() {
            super("vexfwk.message.errorMessage", VexFwkParamString.INSTANCE, 30, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TRANSLATION_ERROR_MESSAGE);
        }

        public int hashCode() {
            return -1191888655;
        }

        public String toString() {
            return "TRANSLATION_ERROR_MESSAGE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$TRANSLATION_RESULT_CODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TRANSLATION_RESULT_CODE extends VexFwkMetadataKey<Integer> {
        public static final TRANSLATION_RESULT_CODE INSTANCE = new TRANSLATION_RESULT_CODE();

        private TRANSLATION_RESULT_CODE() {
            super("vexfwk.message.translationResultCode", VexFwkParamInteger.INSTANCE, 29, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TRANSLATION_RESULT_CODE);
        }

        public int hashCode() {
            return -623385232;
        }

        public String toString() {
            return "TRANSLATION_RESULT_CODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UNIFIED_DETECTOR_MODE;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UNIFIED_DETECTOR_MODE extends VexFwkMetadataKey<Integer> {
        public static final UNIFIED_DETECTOR_MODE INSTANCE = new UNIFIED_DETECTOR_MODE();

        private UNIFIED_DETECTOR_MODE() {
            super("vexfwk.session.unifiedDetectorMode", VexFwkParamInteger.INSTANCE, 65541, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UNIFIED_DETECTOR_MODE);
        }

        public int hashCode() {
            return 1441737598;
        }

        public String toString() {
            return "UNIFIED_DETECTOR_MODE";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UNIFIED_DETECTOR_RESULT;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkUnifiedDetectorResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UNIFIED_DETECTOR_RESULT extends VexFwkMetadataKey<VexFwkUnifiedDetectorResult> {
        public static final UNIFIED_DETECTOR_RESULT INSTANCE = new UNIFIED_DETECTOR_RESULT();

        private UNIFIED_DETECTOR_RESULT() {
            super("vexfwk.message.unifiedDetectorResult", VexFwkUnifiedDetectorResult.INSTANCE, 53, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UNIFIED_DETECTOR_RESULT);
        }

        public int hashCode() {
            return -1630229704;
        }

        public String toString() {
            return "UNIFIED_DETECTOR_RESULT";
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$UPSAMPLE_FACTOR;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UPSAMPLE_FACTOR extends VexFwkMetadataKey<Integer> {
        public static final UPSAMPLE_FACTOR INSTANCE = new UPSAMPLE_FACTOR();

        private UPSAMPLE_FACTOR() {
            super("vexfwk.message.upsampleFactor", VexFwkParamInteger.INSTANCE, 3, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UPSAMPLE_FACTOR);
        }

        public int hashCode() {
            return -1564484840;
        }

        public String toString() {
            return "UPSAMPLE_FACTOR";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS extends VexFwkMetadataKey<Long> {
        public static final VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS INSTANCE = new VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS();

        private VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS() {
            super("vexfwk.message.maskFrameTimestampMs", VexFwkParamLong.INSTANCE, 15, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS);
        }

        public int hashCode() {
            return 1297462264;
        }

        public String toString() {
            return "VIDEO_OBJECT_REMOVER_MASK_FRAME_TIMESTAMP_MS";
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001a\u00020\nHÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey$WINE_INFO;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "Lcom/samsung/android/vexfwk/param/VexFwkWineInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class WINE_INFO extends VexFwkMetadataKey<VexFwkWineInfo> {
        public static final WINE_INFO INSTANCE = new WINE_INFO();

        private WINE_INFO() {
            super("vexfwk.message.wineInfo", VexFwkWineInfo.INSTANCE, 5, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof WINE_INFO);
        }

        public int hashCode() {
            return 568104627;
        }

        public String toString() {
            return "WINE_INFO";
        }
    }

    public /* synthetic */ VexFwkMetadataKey(String str, IVexFwkMetadataConverter iVexFwkMetadataConverter, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, iVexFwkMetadataConverter, num);
    }

    public final IVexFwkMetadataConverter<T> getConverter() {
        return this.converter;
    }

    public final String getName() {
        return this.name;
    }

    public final int getTag() {
        return this.tag;
    }

    private VexFwkMetadataKey(String str, IVexFwkMetadataConverter<T> iVexFwkMetadataConverter, Integer num) {
        this.name = str;
        this.converter = iVexFwkMetadataConverter;
        int iIntValue = num != null ? num.intValue() : VexFwkMetadataNative.INSTANCE.getTag(str);
        this.tag = iIntValue;
        if (iIntValue >= 0) {
            return;
        }
        throw new IllegalStateException(("Invalid tag(" + num + ") for " + str).toString());
    }

    public /* synthetic */ VexFwkMetadataKey(String str, IVexFwkMetadataConverter iVexFwkMetadataConverter, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, iVexFwkMetadataConverter, (i11 & 4) != 0 ? null : num, null);
    }
}
