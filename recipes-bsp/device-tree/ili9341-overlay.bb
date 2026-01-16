SUMMARY = "ILI9341 SPI LCD overlay for Raspberry Pi"
DESCRIPTION = "Device Tree overlay for ILI9341 SPI TFT LCD on Raspberry Pi Zero W"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://ili9341-overlay.dts"

S = "${WORKDIR}"

DEPENDS = "dtc-native"

do_compile() {
    dtc -@ -I dts -O dtb \
        -o ili9341.dtbo \
        ili9341-overlay.dts
}

do_install() {
    install -d ${D}/boot/overlays
    install -m 0644 ili9341.dtbo \
        ${D}/boot/overlays/
}

FILES:${PN} += "/boot/overlays/ili9341.dtbo"