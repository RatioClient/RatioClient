#!/bin/bash
# Fetch the Badlion Client 4.5.12 / MC 1.8.9 era libraries needed to compile staged sources.
# Versions mirror the vanilla 1.8.9 client manifest (analysis/out/java/report.json) where known.
set -e
LIB=/home/z/work/libs
mkdir -p $LIB
fetch() { # group artifact version
  local g=$1 a=$2 v=$3
  local path="$(echo $g | tr . /)/$a/$v/$a-$v.jar"
  local out="$LIB/$a-$v.jar"
  if [ ! -s "$out" ]; then
    curl -sf -o "$out" "https://repo1.maven.org/maven2/$path" || { echo "MISS: $g:$a:$v"; rm -f "$out"; }
  fi
}
fetch com.google.guava guava 17.0
fetch com.google.code.gson gson 2.2.4
fetch org.apache.commons commons-lang3 3.3.2
fetch commons-io commons-io 2.4
fetch org.apache.logging.log4j log4j-api 2.0-beta9
fetch org.apache.logging.log4j log4j-core 2.0-beta9
fetch org.lwjgl.lwjgl lwjgl 2.9.4-nightly-20150209
fetch org.lwjgl.lwjgl lwjgl_util 2.9.4-nightly-20150209
fetch net.java.jinput jinput 20040922-1
fetch net.java.jutils jutils 20060321-1
fetch com.mojang authlib 1.5.21
fetch com.mojang realms 1.7.39
fetch io.netty netty-all 4.0.23.final
fetch com.ibm.icu icu4j-core-mojang 51.2
fetch net.sf.jopt-simple jopt-simple 4.9
fetch org.apache.httpcomponents httpclient 4.4.1
fetch org.apache.httpcomponents httpcore 4.4.1
fetch com.yuvrajindia jfluite-reader 3.9.12 || true
ls -la $LIB
