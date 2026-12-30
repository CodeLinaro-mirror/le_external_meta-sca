SUMMARY = "Systemd Linter"
HOMEPAGE = "https://github.com/priv-kweihmann/systemdlint"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1e0b805e34c99594e846fa46c20d8b9b"

DEPENDS += "\
            python3-anytree-native \
            python3-systemdunitparser-native \
           "

SRC_URI[sha256sum] = "512707785a49ec93c287399230846597b2c62e32699179aef059ed1d94f50620"

inherit sca-description
inherit pypi
inherit python_setuptools_build_meta
inherit_defer native

SCA_TOOL_DESCRIPTION = "systemdlint"
PYPI_PACKAGE = "systemdlint"

RDEPENDS:${PN}:class-nativesdk += "\
    nativesdk-python3-anytree \
    nativesdk-python3-core \
    nativesdk-python3-io \
    nativesdk-python3-systemdunitparser \
"
