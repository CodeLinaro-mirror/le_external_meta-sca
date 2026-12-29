SUMMARY = "recursively copy Perl datatypes"
HOMEPAGE = "https://metacpan.org/pod/Clone"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Artistic-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = "file://README.md;beginline=216;endline=223;md5=6d14e4391c97817fc076dd25a84b5cc8"

SRC_URI = "https://cpan.metacpan.org/authors/id/A/AT/ATOOMIC/Clone-${PV}.tar.gz"

SRC_URI[md5sum] = "e0bc9d7587c1d35f7acbadec1b2b19e3"
SRC_URI[sha256sum] = "2ca900d6806fa5df15d3a90cfe4c3551378cc6789fb272d51a8e5d527c89ea26"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/Clone-${PV}"

inherit cpan
inherit cpan-fixups
inherit_defer nativesdk
