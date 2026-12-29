SUMMARY = "Parse, Analyze and Manipulate Perl (without perl)"
HOMEPAGE = "https://metacpan.org/pod/PPI"

DEFAULT_PREFERENCE = "${SCA_DEFAULT_PREFERENCE}"
LICENSE = "Artistic-1.0 AND GPL-2.0-only"
LIC_FILES_CHKSUM = "file://README;beginline=21;md5=d41d8cd98f00b204e9800998ecf8427e"

DEPENDS += "\
    nativesdk-perl-clone \
    nativesdk-perl-io-string \
    nativesdk-perl-params-someutil \
    nativesdk-perl-params-util \
    nativesdk-perl-task-weaken \
"

SRC_URI = "https://cpan.metacpan.org/authors/id/M/MI/MITHALDU/PPI-${PV}.tar.gz"

SRC_URI[md5sum] = "d0b4376ef6ef5244c41273b7964d0ec2"
SRC_URI[sha256sum] = "68512f58e023a3c130c377c364453cdbb875a51813f09ccd0139d462943f8ad7"

UNPACKDIR ??= "${WORKDIR}/sources"
S = "${UNPACKDIR}/PPI-${PV}"

inherit cpan
inherit cpan-fixups
inherit_defer nativesdk

RDEPENDS:${PN}:class-nativesdk += "\
    nativesdk-perl-clone \
    nativesdk-perl-io-string \
    nativesdk-perl-params-someutil \
    nativesdk-perl-params-util \
    nativesdk-perl-task-weaken \
"
