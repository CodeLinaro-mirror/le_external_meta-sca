SUMMARY = "Simple, compact and correct param-checking functions"
HOMEPAGE = "https://metacpan.org/pod/Params::SomeUtil"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Artistic-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=b3e22bfff69f8ce2a7a60bf7e1c23b92"

SRC_URI = "https://cpan.metacpan.org/authors/id/P/PL/PLICEASE/Params-SomeUtil-${PV}.tar.gz"

SRC_URI[sha256sum] = "ca61027a5c7f9ce2e31285c67a0bdc4f052c62051adfb7406d79ea0f23e5c1f0"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/Params-SomeUtil-${PV}"

inherit cpan
inherit cpan-fixups
inherit_defer nativesdk
