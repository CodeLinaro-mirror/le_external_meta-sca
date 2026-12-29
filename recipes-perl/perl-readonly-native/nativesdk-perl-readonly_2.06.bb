SUMMARY = "Facility for creating read-only scalars, arrays, hashes"
HOMEPAGE = "https://metacpan.org/pod/Readonly"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Artistic-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=0aea9841c690c45939efeaa88b5357e6"

DEPENDS += "perl-module-build-tiny-native"

SRC_URI = "https://cpan.metacpan.org/authors/id/S/SA/SANKO/Readonly-${PV}.tar.gz"

SRC_URI[md5sum] = "e9d6c12d192c74305bf92308ffee4734"
SRC_URI[sha256sum] = "7f048accd012ffb98f86dc57ee012347d675e5a80d3798784edf00e98e8e0ded"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/Readonly-${PV}"

inherit cpan_build
inherit cpan-fixups
inherit_defer nativesdk

do_install:append() {
    # Remove .packlist file, as it contains host specific paths
    # and doesn't serve a real purpose
    find ${D} -name ".packlist" -delete
}
