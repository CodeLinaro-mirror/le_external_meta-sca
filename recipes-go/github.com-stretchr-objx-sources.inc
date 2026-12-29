SRC_URI += "https://proxy.golang.org/github.com/stretchr/objx/@v/v0.9.0.zip;srcoutput=github.com/stretchr/objx;srcinput=github.com/stretchr/objx@v0.9.0;downloadfilename=github-com-stretchr-objx-0.9.0.zip;name=github-com-stretchr-objx"
SRC_URI[github-com-stretchr-objx.sha256sum] = "7b132d1578e80c9a87325cbe1f5b80896b632c60ffce1ba563bc95a98c792a1c"

GOSRC_LICENSE += "\
    MIT \
"
LIC_FILES_CHKSUM += "\
    file://github.com/stretchr/objx/LICENSE;md5=d023fd31d3ca39ec61eec65a91732735 \
"

GOSRC_INCLUDEGUARD += "github.com-stretchr-objx-sources.inc"

