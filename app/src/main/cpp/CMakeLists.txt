cmake_minimum_required(VERSION 3.22.1)
project(metadata_bridge LANGUAGES CXX)

add_library(metadata_bridge SHARED metadata_bridge.cpp)

target_compile_features(metadata_bridge PRIVATE cxx_std_17)
