# BlockFX (Fabric 1.20.1)

เอฟเฟกต์สวยๆ ตอน **ขูด / ขุด / ตี**

- ขูด (กำลังทุบบล็อก): ประกายและเศษบล็อกพุ่งออกจากหน้าบล็อก
- ขุดแตก: เศษบล็อก + ประกาย + วงแหวน 3 ชั้น + เสียงกรุ๊งกริ๊ง
- ตีมอนสเตอร์/สัตว์: คริติคอล + วงแหวน + เกลียวพุ่งขึ้นรอบตัว

คำสั่ง (ต้องมี OP):
- /blockfx theme <rainbow|galaxy|sakura|fire|ice|soul>
- /blockfx toggle

## วิธีบิลด์
ต้องมี JDK 17 และ Gradle 8.x
    gradle build
ไฟล์ม็อดจะอยู่ที่ build/libs/blockfx-1.0.0.jar
วางลงโฟลเดอร์ mods พร้อม Fabric Loader + Fabric API 0.92.2+1.20.1
