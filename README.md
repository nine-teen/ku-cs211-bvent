# CS211-661-Project
> Project ภาคต้น 2566

## Project detail
https://saacsos.notion.site/Project-CS211-2566-1c8e195c0ebd4071aea8f733692e3989?pvs=4

---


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
8. ./.../document เป็นส่วนของการเก็บรูปภาพของ UML ของ class ที่มีการทำงาน
9. ./.../data เป็นส่วนของการเก็บข้อมูลที่ใช้ภายในโปรแกรมจากการบันทึกค่าต่างๆลงใน csv
10. ./.../img ที่เก็บรูปภาพของโปรแกรม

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
- start_time->end_time เป็นเวลาเริ่มและเวลาจบของ CoTeam ที่มีส่วนร่วม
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
- start_time->end_time เป็นเวลาเริ่มและเวลาจบของ event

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
username, password, first_name, last_name, role, last_logged_in_time
มีหน้าที่ดังนี้
- username คือ username ของผู้ใช้ที่จะใช้ล็อกอินเข้าโปรแกรม
- password คือรหัสผ่านของผู้ใช้ที่ถูกเข้ารหัสแล้ว
- first_name ชื่อจริงของผู้ใช้
- last_name นามสกุลของผู้ใช้
- role ลักษณะหรือประเภทของผู้ใช้
- last_logged_in_time เวลาที่เข้าใช้ล่าสุดของผู้ใช้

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
    - ความก้าวหน้าของระบบครั้งที่ 2
    - ความก้าวหน้าของระบบครั้งที่ 3
    - ความก้าวหน้าของระบบครั้งที่ 4 (โครงงานที่สมบูรณ์)
2. วัชราพร ภูวะนสุขสุนทร รหัสนิสิต 6510450933 Git hub username: pickky007
    - ความก้าวหน้าของระบบครั้งที่ 1
        - -มีการเพิ่มหน้า Register & Login View
    - ความก้าวหน้าของระบบครั้งที่ 2
        - -ทำการ refactor Register & Login View -มีการเพิ่มหน้า event manager view -มีการเพิ่ม event manager controller -เพิ่ม model Activity -เพิ่มระบบ drag and drop ในการจัดการ activity ใน event
    - ความก้าวหน้าของระบบครั้งที่ 3
        - -ทำการเพิ่ม model Acitivity, ActivityList, CoTeam, CoTeamList, Event, EventList, User, UserList -มีการเพิ่มหน้า view CoTeamManager -มีการเพิ่ม CoTeamManagerController
    - ความก้าวหน้าของระบบครั้งที่ 4 (โครงงานที่สมบูรณ์)
        - -มีการเพิ่มหน้า view ในการแสดง GUI ที่มีข้อมูลของผู้จัดทำ -เพิ่มระบบการใส่รูปภาพใน user และ event -เพิ่มการโหลดภาพ Deafault ของทั้ง User และ Event -เพิ่มหน้า EventScheduleManager, เพิ่ม EventScheduleManagerController -เพิ่มหน้า CoTeamScheduleManager, เพิ่ม CoTeamScheduleManagerController -เพิ่มหน้า CoTeamInformation, เพิ่ม CoTeamInformationController -มีการเพิ่มระบบ ค้นหาได้จากชื่อบางส่วนของ event
3. ศุภกฤต ปะมาคะมา รหัสนิสิต 6510450968 Git hub username: ZerTeens
    - ความก้าวหน้าของระบบครั้งที่ 1
    - ความก้าวหน้าของระบบครั้งที่ 2
    - ความก้าวหน้าของระบบครั้งที่ 3
    - ความก้าวหน้าของระบบครั้งที่ 4 (โครงงานที่สมบูรณ์) 