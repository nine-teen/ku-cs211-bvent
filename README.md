# CS211-661-Project
> Project ภาคต้น 2566

## Project detail
https://saacsos.notion.site/Project-CS211-2566-1c8e195c0ebd4071aea8f733692e3989?pvs=4

---

## การโหลดโปรแกรม
ผู้ใช้สามารถติดตั้งโปรแกรมได้ โดยโหลดไฟล์ .zip ที่มี executable jar file และ data สำหรับการทดสอบโปรแกรมทาง release v1.0.0 ไฟล์ bvent.rar หรือ https://github.com/CS211-661/cs211-661-project-monkey-guys/releases/download/v1.0.0/bvent.rar

## การติดตั้งโปรแกรม
ระบบปฏิบัติการ windows 10 ขึ้นไป
- นำไฟล์ bvent.rar ไปไว้ใน directory ที่ต้องการติดตั้งโปรแกรม โดยแนะนำให้มี folder สำหรับจัดเก็บไฟล์ bvent.rar
- แตกไฟล์
  - สำหรับโปรแกรม winrar สามารถคลิกขวา -> winrar -> extract here
- เมื่อแตกไฟล์เสร็จจะได้ไฟล์ cs211-661-project-1.0-SNAPSHOT-shaded.jar และโฟลเดอร์ data และ img

## การรันโปรแกรม
- ผู้ใช้สามารถรันโปรแกรมได้ 2 วิธี ได้แก่
  - ผู้ใช้สามารถ double click ที่ cs211-661-project-1.0-SNAPSHOT-shaded.jar โดยตรง โปรแกรมจะเริ่มทำงาน โดยเข้าสู่สถานะ guest user ทันที
  - การรันผ่าน command line
    - เปิด windows powershell
    - change directory ไปยังโฟลเดอร์ที่มีไฟล์ cs211-661-project-1.0-SNAPSHOT-shaded.jar
    - รันผ่านคำสั่ง
    ```
    java -jar .\cs211-661-project-1.0-SNAPSHOT-shaded.jar
    ```

## ตัวอย่างข้อมูลผู้ใช้ระบบ : 

1. Admin 
	- Username: admin 
	- Password: Padmin0 
2. User 
	- Username: UYardley 
	- Password: PYardley0 
3. Organizer 
	- Username: Zdziarski 
	- Password: PZdziarski0
# การวางโครงสร้างไฟล์ของข้อมูลที่เก็บ

```
├───document
│   └───UML
│       ├───model
│       └───service
├───data
├───img
│   ├───event
│   └───user
├───src
│   └───main
│       ├───java
│       │   └───cs211
│       │       └───project
│       │           ├───component
│       │           ├───controllers
│       │           ├───controls
│       │           ├───cs211661project
│       │           ├───models
│       │           │   └───collection
│       │           ├───services
│       │           └───views
│       └───resources
│           └───cs211
│               └───project
│                   └───assets
│                       ├───css
│                       │   ├───controls
│                       │   ├───themes
│                       │   └───views
│                       └───img
│                           └───default
```

แบ่งเป็น  sources และ resources
ในส่วนของ ./src/main/java/cs211/project จะเก็บข้อมูลของโค้ตโดยแบ่งเป็นการแยก folder ดังนี้
1. ./.../component มีหน้าที่เก็บไฟล์ class ของส่วนประกอบที่สำคัญเป็นหลักโดยมี controller, view, component ที่จะเป็นคุณสมบัติพื้นฐานของ class 
2. ./.../controllers มีหน้าที่เก็บไฟล์ class ที่เป็นส่วนของการติดต่อระหว่าง view และ model ที่ได้รับคำสั่งมา รวมถึงการใช้ส่วนของอ่านเขียนและปรับเปลี่ยนข้อมูลในแต่ละระบบ
3. ./.../controls มีหน้าที่เก็บ ไฟล์ class ของส่วนที่เป็น button หรือ textfield ที่มีการปรับแต่งและเสริมความสามารถต่างๆ เพื่อใช้ภายใน project
4. ./.../cs211661project เป็นส่วนของการเก็บ class ที่เป็นพื้นฐานของระบบ เช่น ไฟล์ที่เก็บลักษณะของ application เช่นชื่อ, และลักษณะผู้ใช้ที่กำลังล็อกอิน, และส่วนของการเข้าถึง stylepaths, และการทำงานของโปรแกรม
5. ./.../models เป็นส่วนของการเก็บ class ที่ใช้ระบุถึงประเภทข้อมูลและลักษณะคุณสมบัติต่างๆที่จะเก็บและใช้ภายในโปรแกรม
6. ./.../services เป็นส่วนของการเก็บ class ที่คอยช่วยเหลือในการทำงานและการเขียนโปรแกรม 
7. ./.../views เป็นส่วนของการเก็บ class ที่ใช้เพื่อออกแบบโครงสร้างการแสดงผลข้อมูลของแต่ละบบภายในโปรแกรม

และโฟล์เดอร์อื่นๆ
1. ./.../document เป็นส่วนของการเก็บรูปภาพของ UML ของ class ที่มีการทำงาน
2. ./.../data เป็นส่วนของการเก็บข้อมูลที่ใช้ภายในโปรแกรมจากการบันทึกค่าต่างๆลงใน csv
3. ./.../img ที่เก็บรูปภาพของโปรแกรม

มีการวางไฟล์ข้อมูลไว้ใน Path คือ ./data/ และ ./img/ 
## ./data เป็น path ที่เก็บข้อมูลส่วนใหญ่ที่มีใช้ภายในแอพ โดยมีชื่อไฟล์และหน้าที่ของแต่ละไฟล์ดังนี้

### activity.csv

#### ตัวอย่างลักษณะการเก็บ:

```
385dd256-98ae-490f-9784-9c8658a6e744,a174d1e9-bd7b-4b4b-b877-a259450fde5c,activityname,activitydescription,2023-10-05 12:00->2023-10-05 13:00
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นไฟล์ที่เก็บข้อมูลของ activity ทั้งหมดในโปรแกรมทั้ง activity ของแต่ละ Event และ activity ของ CoTeam นั้นๆ โดยจะมีการเก็บข้อมูลในรูปแบบ
id_activity, name , description, start_time->end_time
มีหน้าที่ดังนี้
- id activity ใช้เพื่อค้นหาและเชื่อมโยงกันของแต่ละไฟล์ที่มีการเข้าถึง activity ที่ต้องการ
- name เป็นชื่อของ activity
- description เป็นคำอธิบายของ activity
- start_time->end_time เป็นเวลาเริ่มและเวลาจบของ activity 

### co_team.csv
#### ตัวอย่างลักษณะการเก็บ:

```
cae9a162-e95f-4b52-88ab-5db73c5fe7ec,a174d1e9-bd7b-4b4b-b877-a259450fde5c,coteam1,2,2023-10-01 12:00->2023-10-03 13:00
```
#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นไฟล์ที่เก็บข้อมูลของ coTeam ทั้งหมดในโปรแกรมสำหรับทุกๆ Event
โดยจะมีการเก็บข้อมูลในรูปแบบ
id_coTeam, id_event, name, max_member, start_time->end_time
มีหน้าที่ดังนี้
- id_coTeam ใช้เพื่อค้นหาและเชื่อมโยงกันของแต่ละไฟล์ที่มีการเข้าถึง coTeam ที่ต้องการ โดยจะมีความเชื่อมโยงกับ event , history , chat , user และส่วนของ CoTeam ต่างๆ
- id_event ใช้เพื่อระบุว่า coTeam นี้เป็นของ event ไหน ในการแสดงข้อมูล
- name ชื่อของ CoTeam 
- max_member จำนวนคนสูงสุดที่สามารถเข้าร่วมได้
- start_time->end_time เป็นเวลาเริ่มและเวลาจบของการรับสมัคร CoTeam
### event.csv
#### ตัวอย่างลักษณะการเก็บ:

```
a174d1e9-bd7b-4b4b-b877-a259450fde5c,test123,eventname,description,eventlocation,10,false,2023-10-01 12:00->2023-10-21 13:00
```
#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นไฟล์ที่เก็บข้อมูลของ event ทั้งหมดในโปรแกรมโดยจะมีการเก็บข้อมูลในรูปแบบ
id, organizer_name, event_name, event_description, event_location, max_member, status, start_time->end_time
มีหน้าที่ดังนี้
- id ใช้เพื่อค้นหาและเชื่อมโยงกันของแต่ละไฟล์ที่มีการเข้าถึง event เช่น coteam, 
- organizer_name ชื่อของผู้จัดทำ event
- event_name ชื่อของ event 
- event_description คำอธิบาย event 
- event_location สถานที่ event
- max_member จำนวนคนสูงสุดที่สามารถเข้าร่วมได้
- status สถานะของ event นี้ว่าถูกยกเลิกหรือยัง
- start_time->end_time เป็นเวลาเริ่มและเวลาจบของการรับสมัคร event

### message.csv
#### ตัวอย่างลักษณะการเก็บ:

```
UYardley,cae9a162-e95f-4b52-88ab-5db73c5fe7ec,2023-10-12T20:53:07.606643,test
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นไฟล์ที่เก็บข้อมูลของข้อความที่ใช้สนทนากันภายใน CoTeam ระหว่าง Organizer และ CoTeam_member 
sender_name, id_coTeam, timestamp, text
มีหน้าที่ดังนี้
- sender ชื่อของผู้ส่ง
- id_coteam สิ่งที่บ่งบอกว่าแชทนี้มาจาก id_coteam ไหนเพื่อเชื่อมโยงกันระหว่าง coteam และ chat
- timestamp เวลาที่ส่งข้อความ
- text ข้อความที่ถูกส่ง

### user.csv
#### ตัวอย่างลักษณะการเก็บ:

```
UYardley,$2a$12$YmbV1uaq5fkfr.AyTWwKT.WyP6OC/rBzmPPoNRGHiWs2hlFZN/SPi,Yardley,Taylor,author,2023-10-12 20:11
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นข้อมูลที่เก็บข้อมูลของผู้ใช้ทั้งหมดในโปรแกรม
username, password, first_name, last_name, role, last_logon
มีหน้าที่ดังนี้
- username คือ username ของผู้ใช้ที่จะใช้ล็อกอินเข้าโปรแกรม
- password คือรหัสผ่านของผู้ใช้ที่ถูกเข้ารหัสแล้ว
- first_name ชื่อจริงของผู้ใช้
- last_name นามสกุลของผู้ใช้
- role ลักษณะหรือประเภทของผู้ใช้
- last_logon เวลาที่เข้าใช้ล่าสุดของผู้ใช้

### user-black_list.csv
#### ตัวอย่างลักษณะการเก็บ:

```
UZeigler,a174d1e9-bd7b-4b4b-b877-a259450fde5c
UZeigler,dad3d0b1-bf85-4850-9ef1-2eb8d13d277d
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นข้อมูลที่เก็บว่า user คนใดๆที่ถูกแบนจาก event หรือ coTeam ไหนๆ
username, id
มีหน้าที่ดังนี้
- username ชื่อผู้ใช้ที่ถูกแบนจาก event หรือ coTeam
- id ที่อาจจะเป็นของ (event, coTeam) ใช้เชื่อมโยงถึงข้อมูล

### user-co_team.csv
#### ตัวอย่างลักษณะการเก็บ:

```
UYardley,cae9a162-e95f-4b52-88ab-5db73c5fe7ec
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นข้อมูลที่เก็บว่าใน coTeam นั้นๆมีสมาชิกคนใดบ้าง
username, id_coTeam
มีหน้าที่ดังนี้
- username ชื่อผู้ใช้ที่เป็นสมาชิกของ coTeam
- id_coTeam สิ่งที่บ่งบอกว่าเป็นข้อมูลของ coTeam ใด

### user-event.csv
#### ตัวอย่างลักษณะการเก็บ:

```
UYardley,a174d1e9-bd7b-4b4b-b877-a259450fde5c
```

#### หน้าที่และการเก็บข้อมูลของไฟล์นี้

เป็นข้อมูลที่เก็บว่าใน event นั้นๆมีผู้ใช้คนใดบ้างที่เข้าร่วม
username, id_event
มีหน้าที่ดังนี้
- username ชื่อผู้ใช้ที่เป็นที่เข้าร่วม event
- id_event สิ่งที่บ่งบอกว่าเป็นข้อมูลของ event ใด

## ./img เป็น path ที่เก็บรูปภาพที่ถูกอับโหลดเข้ามาใช้งานภายในโปรแกรม

แบ่งเป็น
```
├───img
│   ├───event Folder ที่เก็บรูปภาพที่เป็นหน้าปกของ Event
│   └───user Folder ที่เก็บรูปภาพโปรไฟล์ของ user
```
# สรุปสิ่งที่พัฒนาในแต่ละครั้งที่ส่งความก้าวหน้าของระบบ

1.  ธนโชติ งามคณะ รหัสนิสิต 6510450933 Git hub username: gbb19f
    - ความก้าวหน้าของระบบครั้งที่ 1
        - เพิ่มหน้าของการ AccountSetting และ Styesheet
    - ความก้าวหน้าของระบบครั้งที่ 2
        - เปลี่ยนหน้าต่างของ AccountSetting และ Stylesheet
        - เพิ่มหน้าต่างของ PasswordSetting และ Stylesheet
        - สร้าง FXCard สำหรับการใช้งาน โดยมีการกำหนดลักษณะได้เช่น Animattion
    - ความก้าวหน้าของระบบครั้งที่ 3
        - สร้าง FXDateCard, FXHistoryCard
        - สร้างหน้าและControllerของ Event และ Stylesheet
        - เพิ่ม Animation สำหรับการ push และ pop
    - ความก้าวหน้าของระบบครั้งที่ 4 (โครงงานที่สมบูรณ์)
        - สร้าง FXAgendaPane สำหรับการแสดงผล Activity
        - เพิ่มController AccountSetting, PasswordSetting
        - ปรับปรุง ActivityCollection
        - สร้างหน้าและControllerของ Chat
        - สร้างหน้าและControllerของ Tutorial
        - ปรับปรุงระบบ CoteamManager
2. วัชราพร ภูวะนสุขสุนทร รหัสนิสิต 6510450933 Git hub username: pickky007
	- ความก้าวหน้าของระบบครั้งที่ 1 
		- มีการเพิ่มหน้า Register & Login View
	- ความก้าวหน้าของระบบครั้งที่ 2 
		- ทำการ refactor Register & Login View 
        - มีการเพิ่มหน้า event manager view 
        - มีการเพิ่ม event manager controller 
        - เพิ่ม model Activity 
        - เพิ่มระบบ drag and drop ในการจัดการ activity ใน event
	- ความก้าวหน้าของระบบครั้งที่ 3
		- ทำการเพิ่ม model Acitivity, ActivityList, CoTeam, CoTeamList, Event, EventList, User, UserList 
        - มีการเพิ่มหน้า view CoTeamManager 
        - มีการเพิ่ม CoTeamManagerController
	- ความก้าวหน้าของระบบครั้งที่ 4 (โครงงานที่สมบูรณ์) 
		- มีการเพิ่มหน้า view ในการแสดง GUI ที่มีข้อมูลของผู้จัดทำ 
        - เพิ่มระบบการใส่รูปภาพใน user และ event 
        - เพิ่มการโหลดภาพ Deafault ของทั้ง User และ Event 
        - เพิ่มหน้า EventScheduleManager, เพิ่ม EventScheduleManagerController 
        - เพิ่มหน้า CoTeamScheduleManager, เพิ่ม CoTeamScheduleManagerController 
        - เพิ่มหน้า CoTeamInformation, เพิ่ม CoTeamInformationController 
        - มีการเพิ่มระบบ ค้นหาได้จากชื่อบางส่วนของ event
3. ศุภกฤต ปะมาคะมา รหัสนิสิต 6510450968 Git hub username: ZerTeens
	- ความก้าวหน้าของระบบครั้งที่ 1
      - design การเขียน view ของทั้ง project โดยเขียนผ่าน java class ทั้งหมด (ไม่มีการเขียนด้วย .fxml) เนื่องจากต้องการนำบางส่วนของ view ที่ใช้งานบ่อยๆ แยกออกมาเป็น control แยก (ภายใน .controls package)
        - กำหนด convention การเขียน controls โดย
          - controls จะ extend FXView นั่นหมายความว่าจะต้องมีการใช้ method .getRoot() ภายใน FXView ซึ่งเป็น super class เพื่อเข้าถึง instance ของ javafx จริงๆ เพื่อนำไปแสดงผลใน scene graph ต่อ
      - design การทำงานของ application ตาม MVC architecture โดยปรับจากรูปแบบดั่งเดิมของ javafx เป็น
        - 1 view จะถูกโหลดพร้อมกันกับ 1 controller และ 1 stylesheet สำหรับ view นั้นๆ
        - ใน 1 scene จะสามารถแสดงผลได้หลาย view หมายความว่า จะสามารถมีหลาย view controller และ stylesheets ทำงานพร้อมกัน โดยทำงานแยกกันในลักษณะ 1 : 1 : 1
      - กำหนด naming convention สำหรับการเขียน css เพื่อป้องกันการทำงานที่ผิดพลาด ไป selector component อื่นนอกเหนือจาก view ของตนเองที่กำลังแสดงผลอยู่ โดยกำหนดว่า
        - view ของ css นั้นจะมี root ซึ่งกำหนด id selector ด้วยชื่อของ view นั้น
          - เช่น LoginView จะมี root id เป็น login-view หรือ loginView อย่างใดอย่างหนึ่ง
          - css สำหรับ view นั้นจะ selector ผ่าน id ของ root view นั้นเสมอ เช่น
          - ภายใน view มี .button และ .text-field จะต้อง selector ผ่าน #loginView .buton และ #loginView .text-field ตามลำดับ
      - พัฒนา service ที่จำเป็นสำหรับการแสดงผลตาม design ที่ได้กล่าวไป โดยแบ่งเป็น
        - FXComponentLoader (ใน v1.0.0 แก้เป็น FXComponentRouter)
          - ใช้สำหรับการเก็บ instance ของ view controller และ css uri สำหรับ view นั้นๆ โดยเก็บใน component record (nested record class ภายใน FXComponentLoader)
          - จะนำ instance ที่กำหนดไปแสดงผลตามการเรียกใช้งาน method .load(label: str) โดยจะค้นหาจาก map table ภายใน class และนำไปแสดงผลใน scene graph ต่อไป
          - รองรับการแสดงผลหลาย component พร้อมกัน สำหรับ layout ที่ต่างกัน ซึ่งจะแสดงผลใน javafx BorderPane class ซึ่งจะมีการแบ่ง layout เป็น TOP LEFT RIGHT CENTER BOTTOM ตามลำดับ
        - StylesheetLoader
          - เป็น nested class ภายใน FXComponentLoader
            - ทำหน้าที่จัดการ load css จาก resource ของ project และนำมาเก็บไว้ใน map table ตาม label ที่ตั้งไว้ คู่กับ URI ของ file นั้น
            - มีโหมดการโหลดเป็น direct load และ indirect load โดยแบ่งเป็น
            	- direct load จะทำการ load css เข้ากับ scene graph ตลอด โดยไม่สนว่าในขณะนั้น view ใดกำลังแสดงผลอยู่ (ไม่ได้ผูกไว้กับ view ใด)
                  - เช่นไฟล์ main.css, light-theme.css, black-theme.css, var-conf.css, etc.
                  - หรือไฟล์ css สำหรับ controls ทั้งหมด เช่น
                    - fx-text-field.css, fx-password-field.css, fx-card.css, etc. (StylesheetLoader ไม่ได้เช็คว่ามี control แยกใดที่ถูกใช้ใน view ที่กำลังแสดงผลบ้าง จึงโหลดทุก css สำหรับ control ทั้งหมดเตรียมไว้)
                - indirect load จะ load css นั้นก็ต่อเมื่อหน้า view นั้นกำลังแสดงผลอยู่ใน scene graph ไม่ว่าจะใน layout ใดก็ตาม เช่น
                  - login.css, register.css, side-nav-menu.css, etc.
	- ความก้าวหน้าของระบบครั้งที่ 2
      - พัฒนา control ย่อยตามที่ design ไว้ก่อนหน้า ซึ่งประกอบไปด้วย
        - FXButton
          - มีสถานะของ button โดยจะปรับเปลี่ยนไปตาม state ปัจจุบัน
        - FXDropdownBox
          - animation ตอนแสดงผล dropdown
        - FXNavigator
          - label ที่มี effect เมื่อ user ไปมี interact โดยจะ
            - เปลี่ยน cursor เป็น hand (pointer)
            - เปลี่ยนสีและ text style จาก normal เป็น bold
		- FXIconNavigator extent FXNavigator
          - มีคุณสมบัติเช่นเดียวกันกับ FXNavigator ทั้งหมด 
          - บังคับให้ใส่ icon ตอนสร้าง navigator label
		- FXTextField
          - label สำหรับการบอกว่า text field นี้ต้องการข้อมูลประเภทใด
          - animation เมื่อ user ทำการ focus โดยจะ slide label ไปข้างบน และลดขนาด font-size ให้เหมาะสม
        - FXPasswordField extent FXTextField
        และมีการสร้าง StateTransformable interface ซึ่ง implement โดย FXButton และ FXTextField ซึ่งจะมีสถานะเป็นของตัวเอง ซึ่งภายในจะมี static enum State ที่ประกอบไปด้วย
          - DEFAULT
          - SUCCESS
          - WARNING
          - DANGER
	- ความก้าวหน้าของระบบครั้งที่ 3
      - มีการ refactor ครั้งใหญ่ เพื่อแก้ไข design ที่ผิดพลาด เตรียมความพร้อมสำหรับการติดต่อไฟล์ csv ภายนอกโปรเจ็ค โดย
          - มีการสร้าง Loader\<T> functional interface โดยมี method load ที่ใส่ path string และ reture เป็น Collection\<T> ที่โหลดได้
          - สร้าง FXClassLoader\<T> implement Loader<Class<? extend T>> ที่ใส่ path string และจะ return เป็น Collection ของ Class<? extend T> ที่กำหนด
          - สร้าง FXResourceLoader implement Loader\<Path> ที่ใส่ path string และจะ return เป็น Collection ของ Path instance ที่ได้
          - refactor FXComponentRouter ใหม่ (FXComponentLoader เดิม)
      - ปรับมาเขียนด้วย JavaFX bean 2.0 แทน (เก็บข้อมูลผ่าน object property ทั้งหมด)
      - upgrade การ map label เข้ากับ component (view+controller+css) ใหม่ โดยสามารถกำหนด package ที่เก็บ java class ของ component เหล่านั้นได้ และจะทำการ map ให้อัตโนมัติทั้งหมด โดยทำงานร่วมกันกับ FXClassLoader
      - upgrade CSSManager (StylesheetLoader เดิม) ซึ่งเป็น nested class ภายใน FXComponentRouter ที่สามารถโหลด css files พร้อมกันได้ โดยใส่ directory ที่เก็บ file ของ css เหล่านั้นได้ โดยจะทำการ load ที่ depth ระดับ 1 จาก root directory ที่ใส่เข้ามา (ป้องกัน folder ย่อยภายในที่ไม่ต้องการ map เข้ากับ view แบบอัตโนมัติ)
      - มีการใช้ regEx ในการ map ตาม convention ใหม่ เพื่อโหลดโดยอัตโนมัติดังนี้
      - ชื่อ view class ใช้ naming convention ตามการตั้งชื่อ class ปกติ (UpperCamelCase)
      - ชื่อ controller class ใช้ naming convention ตามการตั้งชื่อ class ปกติ โดยตามด้วยคำว่า controller (UpperCamelCaseController)
      - ชื่อ ไฟล์ css ใช้ชื่อเดียวกันกับ view class โดยอยู่ใน kebab case
      - ยกตัวอย่าง เช่น
      - SideNavMenu (View)
      - SideNavMenuController (Controller)
      - side-nav-menu.css (Stylesheet, css)
      โดย view และ controller จะถูกโหลดด้วยเทคนิค java reflex นำมาสร้าง instance รวมกับ css label กลายเป็น component เพื่อ map เก็บไว้ภายใน FXComponentRouter (component เป็น nested record class ภายใน FXComponentRouter)
          - สร้าง FXUtils โดยภายในจะมี method
      - textNormalize()
      - รับ param 3 ตัวได้แก่ string ที่ต้องการ stringTokenizer interface และ TextFormat ซึ่งเป็น enum ภายในที่ระบุ text format ที่ต้องการ
      - ใช้งานร่วมกันกับ FXComponentRouter เพื่อทำการโหลด controller และ css ที่ class/file name อยู่ใน format ที่ต่างกันตามที่ระบุไว้ข้างต้น เพื่อทำการนำมา map รวมกันไว้
          - สร้าง Tokenizer\<T> functional interface extent Function\<T, T[]> functional interface (อยู่ใน java.util.function) ที่ reture เป็น array ของ type T ตามที่กำหนด
          - สร้าง StringTokenizer extend Tokenizer\<String> สำหรับใช้ใน cs211.java.service.FXUtils.textNormalize()
    - ความก้าวหน้าของระบบครั้งที่ 4
        - refactor FXView ซึ่งเป็น super class สำหรับ view ทั้งหมด ให้มี BooleanProperty loaded ที่จะแสดงสถานะปัจจุบันของ view นั้นๆว่าอยู่ภายใน scene graph หรือไม่
        - refactor FXController ซึ่งเป็น super class สำหรับ controller ทั้งหมด โดยเพิ่ม ObjectProperty<Object> data สำหรับข้อมูลที่ส่งระหว่าง view เพื่อใช้ในการแสดงผลที่ถูกต้อง
        - refactor FXComponent เป็น super class ของ FXView และ FXController อีกที โดยปรับจาก root เป็น ObjectProperty<StackPane> root แทน
        - โดยทั้ง property root load และ data ถูกจัดการโดย FXComponentRouter คนที่เขียน view และ controller เพียงแค่ getRoot() getData() or isLoaded() เพื่อใช้งานพอ 
        - สร้าง CSVReader/<//S> และ CSVWriter/<//S> โดยสามารถ อ่าน/เขียน กับ object model (S) ได้โดยตรง โดยจะถูก config ด้วย CSVField/<S, T> ซึ่งภายในจะมี stringConverter<//S> และ valueFactory<S, T>
        - สร้าง DEFAULT_STRING_CONVERTER และ DEFAULT_CSV_FIELDS สำหรับทุก model ใน FXUtils
      - design logic การทำงานของ application และ เชื่อมการทำงานของ view ทุก view
     - พัฒนาระบบติดต่อไฟล์ของทุก view ผ่าน controller class ของ view นั้นๆ
     - สร้าง accountManagement view สำหรับ admin
     - สร้าง eventHistory view สำหรับ user ที่เคยเข้าร่วม event ใดๆ
     - สร้าง coTeamHistory view สำหรับ user ที่เข้าร่วม coTeam ใดๆ
     - พัฒนาระบบ search ทุกหน้า view และระบบ filter (checkbox filter) โดยให้ทำงานร่วมกันกับระบบ text search ของหน้า history ได้
     - refactor model
     - implement Identifiable/<T> ทั้งหมด โดย เป็นการกำหนด key ในการค้นหาข้อมูล โดย key จะต้องไม่ซ้ำใน collectionModel ที่ใส่ model ประเภทนี้
         - สำหรับบาง model ที่จะต้องใช้ 2 fields เพื่อเป็น key จะมีการสร้าง nested class ที่ชื่อเดียวกันกับ model และตามด้วย Id เพื่อเป็น id ให้กับ model นั้น
             - เช่น UserEvent model จะต้องใช้มูล username และ eventId ร่วมกันเพื่อเป็น id สำหรับ model นี้ จะมี
                 - UserEventId เป็น nested class อยู่ภายใน และมีการ override method equals และ hash
                 - สำหรับ files ที่ไม่ได้เป็น key จะทำการเก็บใน model หลักเป็นปกติ
     - สร้าง abstract ModelCollection/<K, E extend Identifiable<? extend K>> ซึ่งใช้ K ในการระบุความ unique ของ model E ภายใน ซึ่ง model จะต้อง implement Identifiable ที่ตรงกับ K หรือเป็น subclass ของ K เท่านั้น