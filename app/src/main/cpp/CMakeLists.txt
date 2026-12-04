cmake_minimum_required(VERSION 3.22.1)
project(screenshot_native_bridge LANGUAGES C CXX)

# Export actual compiler invocations for diagnostics.
set(CMAKE_EXPORT_COMPILE_COMMANDS ON)

# Locate the Android-built zlib and Expat dependencies.
set(ANDROID_DEPS_PREFIX "$ENV{ANDROID_DEPS_PREFIX}")
if(ANDROID_DEPS_PREFIX)
    list(PREPEND CMAKE_PREFIX_PATH "${ANDROID_DEPS_PREFIX}")

    # Select the Android-built zlib library explicitly.
    set(ZLIB_ROOT "${ANDROID_DEPS_PREFIX}" CACHE PATH "" FORCE)
    set(ZLIB_INCLUDE_DIR "${ANDROID_DEPS_PREFIX}/include" CACHE PATH "" FORCE)
    set(ZLIB_LIBRARY "${ANDROID_DEPS_PREFIX}/lib/libz.a" CACHE FILEPATH "" FORCE)
    set(ZLIB_LIBRARY_RELEASE "${ANDROID_DEPS_PREFIX}/lib/libz.a" CACHE FILEPATH "" FORCE)
    set(ZLIB_LIBRARY_DEBUG "${ANDROID_DEPS_PREFIX}/lib/libz.a" CACHE FILEPATH "" FORCE)

    # Select the Android-built Expat library explicitly.
    set(EXPAT_ROOT "${ANDROID_DEPS_PREFIX}" CACHE PATH "" FORCE)
    set(EXPAT_INCLUDE_DIR "${ANDROID_DEPS_PREFIX}/include" CACHE PATH "" FORCE)
    set(EXPAT_LIBRARY "${ANDROID_DEPS_PREFIX}/lib/libexpat.a" CACHE FILEPATH "" FORCE)

    # Select the Android-built static libpng library explicitly.
    set(PNG_PNG_INCLUDE_DIR "${ANDROID_DEPS_PREFIX}/include" CACHE PATH "" FORCE)
    set(PNG_LIBRARY "${ANDROID_DEPS_PREFIX}/lib/libpng16.a" CACHE FILEPATH "" FORCE)
    set(PNG_LIBRARY_RELEASE "${ANDROID_DEPS_PREFIX}/lib/libpng16.a" CACHE FILEPATH "" FORCE)
    set(PNG_LIBRARY_DEBUG "${ANDROID_DEPS_PREFIX}/lib/libpng16.a" CACHE FILEPATH "" FORCE)
endif()

# Configure Exiv2 for XMP and our target image formats.
set(BUILD_SHARED_LIBS OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_XMP ON CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_PNG ON CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_NLS OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_BMFF OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_BROTLI OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_VIDEO OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_INIH OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_WEBREADY OFF CACHE BOOL "" FORCE)
set(EXIV2_ENABLE_FILESYSTEM_ACCESS ON CACHE BOOL "" FORCE)
set(EXIV2_BUILD_EXIV2_COMMAND OFF CACHE BOOL "" FORCE)
set(EXIV2_BUILD_SAMPLES OFF CACHE BOOL "" FORCE)
set(EXIV2_BUILD_UNIT_TESTS OFF CACHE BOOL "" FORCE)
set(EXIV2_BUILD_FUZZ_TESTS OFF CACHE BOOL "" FORCE)
set(EXIV2_BUILD_DOC OFF CACHE BOOL "" FORCE)

find_package(PNG REQUIRED)

include(FetchContent)

FetchContent_Declare(
    exiv2
    URL https://github.com/Exiv2/exiv2/archive/refs/tags/v0.28.9.tar.gz
)

FetchContent_MakeAvailable(exiv2)

add_library(screenshot_native_bridge SHARED screenshot_native_bridge.cpp)
target_compile_options(screenshot_native_bridge PRIVATE -O2)
target_include_directories(screenshot_native_bridge PRIVATE "${CMAKE_BINARY_DIR}")
target_compile_features(screenshot_native_bridge PRIVATE cxx_std_17)
target_link_libraries(screenshot_native_bridge PRIVATE Exiv2::exiv2lib PNG::PNG)
