SRC_URI += "https://proxy.golang.org/github.com/yuin/goldmark/@v/v1.8.8.zip;srcoutput=github.com/yuin/goldmark;srcinput=github.com/yuin/goldmark@v1.8.8;downloadfilename=github-com-yuin-goldmark-1.8.8.zip;name=github-com-yuin-goldmark"
SRC_URI[github-com-yuin-goldmark.sha256sum] = "53e10d46dac5180edcc4e5e2681d10f4a162b36bbf4ad5cb0c03651cfc1ba0dd"
GOSRC_REMOVEDIRS += "github.com/yuin/goldmark/fuzz"

GOSRC_LICENSE += "\
    MIT \
"
LIC_FILES_CHKSUM += "\
    file://github.com/yuin/goldmark/LICENSE;md5=9ccc571100d655d5a450059a79f1339e \
"

GOSRC_INCLUDEGUARD += "github.com-yuin-goldmark-sources.inc"

