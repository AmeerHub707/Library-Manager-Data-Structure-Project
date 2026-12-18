# Library Manager — Java Project

هذا مجلد الكود الفعلي. كل عضو يكتب مهامه في الملفات المحددة له فقط.

## البناء والتشغيل (Windows PowerShell)

```powershell
cd "D:\Ameer Univesity\Term 6 2026-2027\تراكيب بيانات وخوارزميات DataStructure and algorithms\Project\LibraryManager"
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dfile.encoding=UTF-8 -cp out Main
```

## الملفات والمالكون

| الملف | المالك | المهمة |
|---|---|---|
| `src/model/*` + `src/Main.java` | Amir (L) | L2 |
| `src/model/OperationMemento.java` + `src/core/UndoManager.java` | Amir (L) | L3 |
| `src/core/Library.java` | مشترك — دمج Amir | L4 + M1.4–M1.6 + M3.3 + M2.3 |
| `src/structures/SinglyLinkedList.java` | Mohanned (M1) | M1.1 |
| `src/structures/Queue.java` | Mohanned (M1) | M1.2 |
| `src/structures/Stack.java` | Mohanned (M1) | M1.3 |
| `src/structures/DoublyLinkedList.java` | Ibrahim (M2) | M2.1 |
| `src/structures/CircularLinkedList.java` | Ibrahim (M2) | M2.2, M2.3 |
| `src/core/ConsoleUI.java` | Ibrahim (M2) | M2.4–M2.7 |
| `src/structures/BST.java` | Mostafa (M3) | M3.1 |
| `src/structures/HashTable.java` | Mostafa (M3) | M3.2 |
| `src/algorithms/*` | Mostafa (M3) | M3.4–M3.6 |
| `README.md` + `REPORT.md` | Amir (L) | L7 |

## تشغيل المشروع في VS Code

1. افتح مجلد `LibraryManager` نفسه: **File → Open Folder → LibraryManager** (ليس المجلد الأب ولا `src`).
2. إن ظهر خطأ قديم: اضغط `Ctrl+Shift+P` ثم نفّذ **Java: Clean Java Language Server Workspace** واختر Restart and Delete.
3. افتح `src/Main.java` واضغط Run.

ملف الإعداد موجود في `.vscode/settings.json` ويحدد `src` كمصدر و`out` كمخرج. لا تشغّل `Main` من نافذة VS Code مفتوحة على مجلد أعلى بدون إعداد.

## لغة الواجهة

رسائل `ConsoleUI` بالإنجليزية (ASCII) لأن Windows CMD لا يعرض العربية بشكل صحيح بدون إعداد UTF-8. أسماء الحقول والدوال بالإنجليزية أيضًا.

## قواعد مهمة

- لا تستخدم `ArrayList` / `HashMap` / `Stack` / `Queue` / `Arrays.sort` / `Collections.sort`.
- المسموح من المكتبات الجاهزة: `Scanner` و`String` فقط.
- لا تعدّل `Library.java` إلا بعد إخبار Amir.
- كل دالة فيها `TODO` تنتظر صاحب المهمة المكتوب بجانبها.
- بعد كل إنجاز: شغّل `javac` وتأكد أن المشروع يترجم.

## الدليل الكامل

افتح `../website/index.html` → تبويب **دليل المشروع → الخطة الرئيسية**، قسم **«عقد الملفات: أين يكتب كل عضو مهمته؟»**.
