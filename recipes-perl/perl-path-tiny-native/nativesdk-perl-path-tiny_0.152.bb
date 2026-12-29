SUMMARY = "File path utility"
HOMEPAGE = "https://metacpan.org/pod/Path::Tiny"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=0d4be4fba9b7d7c16379d54e87d199f1"

SRC_URI = "https://cpan.metacpan.org/authors/id/D/DA/DAGOLDEN/Path-Tiny-${PV}.tar.gz"

SRC_URI[md5sum] = "d400b528526fcb8a289ad2763cae87d7"
SRC_URI[sha256sum] = "7a4f44d4ba238fea57064558a8615317f02795733bcd082a894d47d2ece0a080"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/Path-Tiny-${PV}"

inherit cpan
inherit cpan-fixups
inherit_defer nativesdk
