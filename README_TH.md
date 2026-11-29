# KING AIM PRO COMPLETE

โปรเจกต์เดียวรวมหน้า UI แบบ HTML/CSS/JavaScript ที่ฝังใน Android WebView และบริการเป้าเล็งลอยแบบ Native Kotlin

## สำคัญ
ไฟล์นี้เป็น Android Studio project ไม่ใช่ ZIP เว็บไซต์สำหรับ Free Web to APK โดยตรง ตัวแปลงเว็บทั่วไปไม่สามารถคอมไพล์ Kotlin Service หรือเพิ่มสิทธิ์ SYSTEM_ALERT_WINDOW ให้อัตโนมัติได้

## Build APK
1. เปิดโฟลเดอร์โปรเจกต์นี้ใน Android Studio
2. ใช้ JDK 17 และรอ Gradle Sync
3. เลือก Build > Build Bundle(s) / APK(s) > Build APK(s)
4. APK อยู่ที่ app/build/outputs/apk/debug/app-debug.apk

## การใช้งาน
1. ติดตั้ง APK
2. เลือกรูปแบบ สี และขนาดในหน้าแอป
3. กดเปิดเป้าเล็งลอย และอนุญาต Display over other apps
4. กลับแอปแล้วกดเปิดอีกครั้ง
5. กดปิดเป้าเล็งลอยเมื่อต้องการหยุด

## ข้อจำกัด
- ยังไม่ได้ Build หรือทดสอบบนอุปกรณ์จริงในขั้นตอนสร้างไฟล์นี้
- Android/HyperOS อาจจำกัดการทำงานเบื้องหลังหรือ overlay
- แอปแสดง glyph ตามฟอนต์ระบบ; สัญลักษณ์บางแบบอาจต่างกันตามรุ่น
- การใช้ overlay กับเกมออนไลน์อาจมีความเสี่ยงตามกติกาของเกม ตรวจสอบข้อกำหนดของเกมก่อนใช้งาน
- เป้านี้เป็น overlay แบบไม่รับสัมผัส ไม่แก้ไขหรือแทรกแซงไฟล์เกม

## Build APK ผ่าน Chromebook ด้วย GitHub Actions (ไม่ต้องติดตั้ง Android Studio)
1. สร้างบัญชี/ลงชื่อเข้าใช้ GitHub ในเว็บ
2. สร้าง repository ใหม่ ตั้งชื่อ `KING-AIM-PRO` และเลือก Public หรือ Private
3. อัปโหลดไฟล์ทั้งหมดใน ZIP นี้เข้า repository โดยให้ `settings.gradle.kts` อยู่ที่ราก repository (อย่าอัปโหลดโฟลเดอร์ชั้นนอกครอบอีกชั้น)
4. เปิดแท็บ Actions แล้วเลือก workflow `Build KING AIM PRO APK`
5. กด `Run workflow` แล้วรอจนงานขึ้นเครื่องหมายเขียว
6. เปิดงาน Build ที่สำเร็จ เลื่อนลงไปที่ Artifacts แล้วดาวน์โหลด `KING-AIM-PRO-debug-apk`
7. แตก ZIP ที่ดาวน์โหลด จะได้ `app-debug.apk` สำหรับติดตั้งบนมือถือ

หากโรงเรียนบล็อก GitHub Actions หรือการอัปโหลดไฟล์ ต้องใช้บัญชี/อุปกรณ์ที่ได้รับอนุญาตแทน
