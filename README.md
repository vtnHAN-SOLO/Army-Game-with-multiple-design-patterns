# Army Game — Class Diagram (Mermaid) & Phân Tích Design Patterns

---

## 1. UML Tổng Thể

```mermaid
classDiagram
    direction TB

    class Soldier {
        <<interface>>
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class InfantryMan {
        -HIT_BONUS : int = 10
        -WARD_BONUS : int = 19
        -health : int = 100
        -name : String
        -era : Era
        +InfantryMan()
        +InfantryMan(String name)
        +InfantryMan(String name, Era era)
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class HorseMan {
        -HIT_BONUS : int = 20
        -WARD_BONUS : int = 10
        -health : int = 150
        -name : String
        -era : Era
        +HorseMan()
        +HorseMan(String name)
        +HorseMan(String name, Era era)
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class Equipment {
        <<interface>>
        <<FunctionalInterface>>
        +applyTo(Soldier soldier) Soldier
    }

    class EquipmentDecorator {
        <<abstract>>
        #soldier : Soldier
        #durability : int
        #era : Era
        +EquipmentDecorator(Soldier inner, int durability, Era era)
        #useEquipment() boolean
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class Sword {
        -HIT_BONUS : int = 40
        -WARD_BONUS : int = 5
        -DEFAULT_DURABILITY : int = 40
        +Sword(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Shield {
        -HIT_BONUS : int = 5
        -WARD_BONUS : int = 20
        -DEFAULT_DURABILITY : int = 50
        +Shield(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Gun {
        -HIT_BONUS : int = 110
        -WARD_BONUS : int = 2
        -DEFAULT_DURABILITY : int = 5
        +Gun(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Spear {
        -HIT_BONUS : int = 35
        -WARD_BONUS : int = 8
        -DEFAULT_DURABILITY : int = 30
        +Spear(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Armor {
        -HIT_BONUS : int = 3
        -WARD_BONUS : int = 25
        -DEFAULT_DURABILITY : int = 60
        +Armor(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Rifle {
        -HIT_BONUS : int = 80
        -WARD_BONUS : int = 3
        -DEFAULT_DURABILITY : int = 15
        +Rifle(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class Grenade {
        -HIT_BONUS : int = 120
        -WARD_BONUS : int = 0
        -DEFAULT_DURABILITY : int = 3
        +Grenade(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class SteelHelmet {
        -HIT_BONUS : int = 2
        -WARD_BONUS : int = 18
        -DEFAULT_DURABILITY : int = 40
        +SteelHelmet(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class LaserSword {
        -HIT_BONUS : int = 90
        -WARD_BONUS : int = 15
        -DEFAULT_DURABILITY : int = 100
        +LaserSword(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class BioWeapon {
        -HIT_BONUS : int = 150
        -WARD_BONUS : int = 0
        -DEFAULT_DURABILITY : int = 2
        +BioWeapon(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class NanoArmor {
        -HIT_BONUS : int = 5
        -WARD_BONUS : int = 40
        -DEFAULT_DURABILITY : int = 80
        +NanoArmor(Soldier inner)
        +hit() int
        +wardOff(int strength) boolean
    }

    class ProxySoldier {
        -proxySoldier : Soldier
        -hasShield : boolean
        -hasSword : boolean
        +ProxySoldier(Soldier soldier)
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class GeneralProxySoldier {
        -soldier : Soldier
        -equippedItems : Map~Class_Boolean~
        +GeneralProxySoldier(Soldier soldier)
        +addEquipment(Equipment equipment) GeneralProxySoldier
        +hit() int
        +wardOff(int strength) boolean
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        +getName() String
        +getEra() Era
    }

    class SoldierGroup {
        -name : String
        -members : List~Soldier~
        +SoldierGroup(String name)
        +add(Soldier soldier) void
        +remove(Soldier soldier) void
        +getName() String
        +getEra() Era
        +getMembers() List~Soldier~
        +hit() int
        +wardOff(int strength) boolean
        +addEquipment(Equipment equipment) Soldier
        +addShield() Soldier
        +addSword() Soldier
        +accept(SoldierVisitor visitor) void
        -removeDeadSoldiers() void
    }

    class SoldierVisitor {
        <<interface>>
        +visit(InfantryMan infantryMan) void
        +visit(HorseMan horseMan) void
        +visit(SoldierGroup group) void
    }

    class DisplayVisitor {
        -indentLevel : int
        -indent() String
        +visit(InfantryMan infantryMan) void
        +visit(HorseMan horseMan) void
        +visit(SoldierGroup group) void
        +leaveGroup() void
    }

    class CountVisitor {
        -infantryCount : int
        -horseManCount : int
        +visit(InfantryMan infantryMan) void
        +visit(HorseMan horseMan) void
        +visit(SoldierGroup group) void
        +getInfantryCount() int
        +getHorseManCount() int
        +printResult() void
    }

    class BattleObserver {
        <<interface>>
        +onSoldierDeath(Soldier soldier) void
    }

    class BattleManager {
        <<Singleton>>
        -instance$ : BattleManager
        -observers : List~BattleObserver~
        -BattleManager()
        +getInstance()$ BattleManager
        +addObserver(BattleObserver observer) void
        +removeObserver(BattleObserver observer) void
        +notifyDeath(Soldier soldier) void
    }

    class DeathCountObserver {
        <<Singleton>>
        -instance$ : DeathCountObserver
        -deathCount : int
        -DeathCountObserver()
        +getInstance()$ DeathCountObserver
        +onSoldierDeath(Soldier soldier) void
        +getDeathCount() int
    }

    class DeathNotifierObserver {
        <<Singleton>>
        -instance$ : DeathNotifierObserver
        -DeathNotifierObserver()
        +getInstance()$ DeathNotifierObserver
        +onSoldierDeath(Soldier soldier) void
    }

    class Era {
        <<enumeration>>
        MEDIEVAL
        WORLD_WAR
        SCIENCE_FICTION
    }

    class ArmyFactory {
        <<interface>>
        +createInfantryMan(String name) Soldier
        +createHorseMan(String name) Soldier
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class MedievalFactory {
        +createInfantryMan(String name) Soldier
        +createHorseMan(String name) Soldier
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class WorldWarFactory {
        +createInfantryMan(String name) Soldier
        +createHorseMan(String name) Soldier
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class ScienceFictionFactory {
        +createInfantryMan(String name) Soldier
        +createHorseMan(String name) Soldier
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    Soldier <|.. InfantryMan
    Soldier <|.. HorseMan
    Soldier <|.. EquipmentDecorator
    Soldier <|.. ProxySoldier
    Soldier <|.. GeneralProxySoldier
    Soldier <|.. SoldierGroup

    EquipmentDecorator o-- Soldier : wraps
    EquipmentDecorator <|-- Sword
    EquipmentDecorator <|-- Shield
    EquipmentDecorator <|-- Gun
    EquipmentDecorator <|-- Spear
    EquipmentDecorator <|-- Armor
    EquipmentDecorator <|-- Rifle
    EquipmentDecorator <|-- Grenade
    EquipmentDecorator <|-- SteelHelmet
    EquipmentDecorator <|-- LaserSword
    EquipmentDecorator <|-- BioWeapon
    EquipmentDecorator <|-- NanoArmor

    ProxySoldier o-- Soldier : delegates
    GeneralProxySoldier o-- Soldier : delegates
    GeneralProxySoldier ..> Equipment : uses
    GeneralProxySoldier ..> EquipmentDecorator : validates era
    GeneralProxySoldier ..> Era : checks

    SoldierGroup o-- "0..*" Soldier : contains
    SoldierGroup ..> BattleManager : notifyDeath

    SoldierVisitor <|.. DisplayVisitor
    SoldierVisitor <|.. CountVisitor
    InfantryMan ..> SoldierVisitor : accepts
    HorseMan ..> SoldierVisitor : accepts
    SoldierGroup ..> SoldierVisitor : accepts

    BattleObserver <|.. DeathCountObserver
    BattleObserver <|.. DeathNotifierObserver
    BattleManager o-- "0..*" BattleObserver : notifies

    ArmyFactory <|.. MedievalFactory
    ArmyFactory <|.. WorldWarFactory
    ArmyFactory <|.. ScienceFictionFactory
    MedievalFactory ..> Era : MEDIEVAL
    WorldWarFactory ..> Era : WORLD_WAR
    ScienceFictionFactory ..> Era : SCIENCE_FICTION

    InfantryMan --> Era : has
    HorseMan --> Era : has
    EquipmentDecorator --> Era : has
```

---

## 2. UML Thành Phần Theo Từng Design Pattern

---

### 2.1. Decorator Pattern (Phần 1.1 — Trang bị cho binh lính)

```mermaid
classDiagram
    direction TB

    class Soldier {
        <<interface>>
        +hit() int
        +wardOff(int) boolean
    }

    class InfantryMan {
        -HIT_BONUS : int = 10
        -WARD_BONUS : int = 19
        -health : int = 100
        +hit() int
        +wardOff(int) boolean
    }

    class HorseMan {
        -HIT_BONUS : int = 20
        -WARD_BONUS : int = 10
        -health : int = 150
        +hit() int
        +wardOff(int) boolean
    }

    class EquipmentDecorator {
        <<abstract>>
        #soldier : Soldier
        #durability : int
        #era : Era
        +EquipmentDecorator(Soldier, int, Era)
        #useEquipment() boolean
        +hit() int
        +wardOff(int) boolean
    }

    class Sword {
        -HIT_BONUS : int = 40
        -WARD_BONUS : int = 5
    }

    class Shield {
        -HIT_BONUS : int = 5
        -WARD_BONUS : int = 20
    }

    Soldier <|.. InfantryMan
    Soldier <|.. HorseMan
    Soldier <|.. EquipmentDecorator
    EquipmentDecorator o-- Soldier : wraps
    EquipmentDecorator <|-- Sword
    EquipmentDecorator <|-- Shield
```

#### Giải thích

**Các thành phần trong Decorator Pattern:**

| Vai trò trong Pattern     | Class tương ứng           | Mô tả                                                                                                  |
| ------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------ |
| **Component** (interface) | `Soldier`                 | Interface chung cho cả binh lính gốc và decorator, định nghĩa `hit()` và `wardOff()`                   |
| **Concrete Component**    | `InfantryMan`, `HorseMan` | Binh lính gốc với stats cơ bản (bộ binh: hit=10, ward=19; kỵ binh: hit=20, ward=10)                    |
| **Base Decorator**        | `EquipmentDecorator`      | Abstract class implement `Soldier`, giữ tham chiếu đến `Soldier` bên trong và delegate các phương thức |
| **Concrete Decorator**    | `Sword`, `Shield`         | Trang bị cụ thể, mỗi loại thêm HIT_BONUS/WARD_BONUS lên trên stats của soldier được wrap               |

**Ưu điểm:**

- **Mở rộng linh hoạt**: Thêm trang bị mới chỉ cần tạo class mới kế thừa `EquipmentDecorator`, không sửa code cũ (Open/Closed Principle)
- **Kết hợp tự do**: Có thể stack nhiều trang bị: `new Sword(new Shield(new InfantryMan()))` — mỗi lớp decorator bổ sung chức năng lên lớp trước
- **Trong suốt (transparent)**: Code bên ngoài chỉ thấy interface `Soldier`, không biết bên trong có bao nhiêu lớp decorator

**Cách sử dụng:**

```java
// Bộ binh với khiên và kiếm
Soldier infantry = new Sword(new Shield(new InfantryMan()));
infantry.hit();     // InfantryMan.hit(10) + Shield.hit(5) + Sword.hit(40) = 55
infantry.wardOff(x); // damage đi qua Sword → Shield → InfantryMan
```

---

### 2.2. Proxy Pattern (Phần 1.2 — Ràng buộc không trùng trang bị)

```mermaid
classDiagram
    direction TB

    class Soldier {
        <<interface>>
        +addShield() Soldier
        +addSword() Soldier
    }

    class Equipment {
        <<interface>>
        <<FunctionalInterface>>
        +applyTo(Soldier) Soldier
    }

    class ProxySoldier {
        -proxySoldier : Soldier
        -hasShield : boolean
        -hasSword : boolean
        +addShield() Soldier
        +addSword() Soldier
    }

    class GeneralProxySoldier {
        -soldier : Soldier
        -equippedItems : Map~Class-Boolean~
        +addEquipment(Equipment) GeneralProxySoldier
        +getEra() Era
    }

    class EquipmentDecorator {
        <<abstract>>
    }

    Soldier <|.. ProxySoldier
    Soldier <|.. GeneralProxySoldier
    ProxySoldier o-- Soldier : delegates
    GeneralProxySoldier o-- Soldier : delegates
    GeneralProxySoldier ..> Equipment : uses
    GeneralProxySoldier ..> EquipmentDecorator : validates era
```

#### Giải thích

**Các thành phần trong Proxy Pattern:**

| Vai trò trong Pattern   | Class tương ứng                               | Mô tả                                                                                     |
| ----------------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------- |
| **Subject** (interface) | `Soldier`                                     | Interface chung với `addShield()`, `addSword()`                                           |
| **Real Subject**        | `InfantryMan`, `HorseMan` (bọc bởi decorator) | Đối tượng thật sự cần được bảo vệ                                                         |
| **Proxy** (cụ thể)      | `ProxySoldier`                                | Kiểm tra trùng shield/sword bằng boolean flags                                            |
| **Proxy** (tổng quát)   | `GeneralProxySoldier`                         | Kiểm tra trùng **bất kỳ** equipment bằng `Map<Class<?>, Boolean>`, đồng thời validate era |
| **Request**             | `Equipment` (functional interface)            | Đại diện cho "hành động trang bị" — `applyTo()` tạo decorator mới                         |

**Ưu điểm:**

- **Kiểm soát truy cập**: Proxy chặn việc thêm trang bị trùng lặp trước khi decorator được áp dụng
- **Tổng quát**: `GeneralProxySoldier` dùng `Map` nên hỗ trợ **bất kỳ** loại trang bị mới mà không cần thêm boolean
- **Runtime Era Enforcement**: Kiểm tra `Era` của equipment so với `Era` của soldier, throw `IllegalArgumentException` nếu không khớp

**Liên hệ với Decorator Pattern:**

- Proxy **bọc bên ngoài** Decorator: `GeneralProxySoldier` → `EquipmentDecorator` → `Soldier`
- Proxy kiểm tra ràng buộc TRƯỚC khi Decorator được áp dụng
- `Equipment.applyTo()` trả về một `EquipmentDecorator` mới, proxy quyết định có chấp nhận hay không

**Cách sử dụng:**

```java
GeneralProxySoldier soldier = new GeneralProxySoldier(new InfantryMan());
soldier.addEquipment(Sword::new);   // OK — Sword chưa có
soldier.addEquipment(Sword::new);   // THROW IllegalArgumentException — trùng!
soldier.addEquipment(Shield::new);  // OK — Shield khác loại với Sword
```

---

### 2.3. Trang Bị Hao Mòn (Phần 1.3 — Durability)

> Phần này không áp dụng pattern mới, mà mở rộng **Decorator Pattern** đã có bằng cơ chế `durability`.

```mermaid
classDiagram
    direction TB

    class EquipmentDecorator {
        <<abstract>>
        #soldier : Soldier
        #durability : int
        #useEquipment() boolean
        +hit() int
        +wardOff(int) boolean
    }

    class Sword {
        -DEFAULT_DURABILITY : int = 40
        +hit() int
        +wardOff(int) boolean
    }

    class Shield {
        -DEFAULT_DURABILITY : int = 50
        +hit() int
        +wardOff(int) boolean
    }

    EquipmentDecorator <|-- Sword
    EquipmentDecorator <|-- Shield
```

#### Giải thích

**Cơ chế hoạt động:**

- Mỗi `EquipmentDecorator` có field `durability` — mỗi lần sử dụng (`hit()` hoặc `wardOff()`), `durability--`
- `useEquipment()` trả về `true` nếu `durability > 0`, `false` nếu đã hỏng
- Khi trang bị hao mòn hết, decorator chỉ delegate trực tiếp cho soldier bên trong mà **không thêm bonus**

**Ưu điểm:**

- **Trong suốt (transparent)**: Code bên ngoài gọi `soldier.hit()` mà không biết trang bị đang bị hao mòn — đúng yêu cầu "sự thay đổi phải trong suốt với phần còn lại của chương trình"
- **Tự nhiên trong Decorator**: Mỗi decorator tự quản lý vòng đời của mình, không cần cơ chế bên ngoài

**Liên hệ với Decorator Pattern:**

- `durability` nằm trong `EquipmentDecorator` (Base Decorator), tự động áp dụng cho **tất cả** Concrete Decorator
- Phương thức `useEquipment()` được gọi bên trong `hit()` và `wardOff()` của từng decorator

---

### 2.4. Composite Pattern (Phần 2.1 — Tổ chức quân đội)

```mermaid
classDiagram
    direction TB

    class Soldier {
        <<interface>>
        +hit() int
        +wardOff(int) boolean
    }

    class InfantryMan
    class HorseMan
    class GeneralProxySoldier

    class SoldierGroup {
        -name : String
        -members : List~Soldier~
        +add(Soldier) void
        +remove(Soldier) void
        +hit() int
        +wardOff(int) boolean
        +addEquipment(Equipment) Soldier
        +getName() String
    }

    Soldier <|.. InfantryMan
    Soldier <|.. HorseMan
    Soldier <|.. GeneralProxySoldier
    Soldier <|.. SoldierGroup
    SoldierGroup o-- "0..*" Soldier : contains
```

#### Giải thích

**Các thành phần trong Composite Pattern:**

| Vai trò trong Pattern     | Class tương ứng                                  | Mô tả                                                                        |
| ------------------------- | ------------------------------------------------ | ---------------------------------------------------------------------------- |
| **Component** (interface) | `Soldier`                                        | Interface chung cho cả lá (leaf) và nhánh (composite)                        |
| **Leaf**                  | `InfantryMan`, `HorseMan`, `GeneralProxySoldier` | Binh lính đơn lẻ — node lá không chứa con                                    |
| **Composite**             | `SoldierGroup`                                   | Nhóm binh lính, chứa `List<Soldier>` — có thể chứa cả Leaf và Composite khác |

**Ưu điểm:**

- **Đồng nhất (uniformity)**: Client xử lý 1 binh lính hay 1 đội quân 1000 người bằng cùng interface `Soldier`
- **Đệ quy tự nhiên**: `SoldierGroup` có thể chứa `SoldierGroup` khác → cấu trúc cây đệ quy (team → tiểu đoàn → quân đội)
- **Trang bị hàng loạt**: `addEquipment()` trên nhóm → trang bị cho **tất cả** thành viên

**Liên hệ với Decorator & Proxy:**

- `SoldierGroup.addEquipment()` sử dụng `GeneralProxySoldier.addEquipment()` bên trong → tích hợp cả ràng buộc không trùng và kiểm tra era
- Mỗi thành viên trong nhóm có thể là binh lính đã được bọc bởi proxy và decorator

**Cách sử dụng:**

```java
SoldierGroup frontLine = new SoldierGroup("Front Line");
frontLine.add(new GeneralProxySoldier(new InfantryMan()));
frontLine.add(new GeneralProxySoldier(new InfantryMan()));

SoldierGroup army = new SoldierGroup("Red Army");
army.add(frontLine);  // nhóm chứa nhóm

army.hit();         // tổng hit của TẤT CẢ thành viên
army.wardOff(100);  // chia đều 100 damage cho tất cả
army.addEquipment(Shield::new); // trang bị shield cho TẤT CẢ
```

---

### 2.5. Visitor Pattern (Phần 2.2 — Thêm chức năng mới)

```mermaid
classDiagram
    direction TB

    class SoldierVisitor {
        <<interface>>
        +visit(InfantryMan) void
        +visit(HorseMan) void
        +visit(SoldierGroup) void
    }

    class DisplayVisitor {
        -indentLevel : int
        +visit(InfantryMan) void
        +visit(HorseMan) void
        +visit(SoldierGroup) void
        +leaveGroup() void
    }

    class CountVisitor {
        -infantryCount : int
        -horseManCount : int
        +visit(InfantryMan) void
        +visit(HorseMan) void
        +printResult() void
    }

    class Soldier {
        <<interface>>
        +accept(SoldierVisitor) void
    }
    class InfantryMan {
        +accept(SoldierVisitor) void
    }
    class HorseMan {
        +accept(SoldierVisitor) void
    }
    class SoldierGroup {
        +accept(SoldierVisitor) void
    }

    SoldierVisitor <|.. DisplayVisitor
    SoldierVisitor <|.. CountVisitor
    Soldier <|.. InfantryMan
    Soldier <|.. HorseMan
    Soldier <|.. SoldierGroup
    InfantryMan ..> SoldierVisitor : accepts
    HorseMan ..> SoldierVisitor : accepts
    SoldierGroup ..> SoldierVisitor : accepts
```

#### Giải thích

**Các thành phần trong Visitor Pattern:**

| Vai trò trong Pattern   | Class tương ứng                           | Mô tả                                                                          |
| ----------------------- | ----------------------------------------- | ------------------------------------------------------------------------------ |
| **Visitor** (interface) | `SoldierVisitor`                          | Khai báo `visit()` cho mỗi loại element cụ thể                                 |
| **Concrete Visitor**    | `DisplayVisitor`                          | In cây quân đội dạng tree view với indentation                                 |
| **Concrete Visitor**    | `CountVisitor`                            | Đếm số lượng bộ binh và kỵ binh                                                |
| **Element** (interface) | `Soldier`                                 | Khai báo `accept(SoldierVisitor)`                                              |
| **Concrete Element**    | `InfantryMan`, `HorseMan`, `SoldierGroup` | Implement `accept()` bằng cách gọi `visitor.visit(this)` — **double dispatch** |

**Ưu điểm:**

- **Thêm chức năng không sửa code cũ**: Cần thêm thao tác mới (ví dụ: tính tổng damage)? Chỉ cần tạo class `DamageVisitor` mới, không động vào `Soldier`
- **Double dispatch**: `accept()` gọi `visit(this)` → JVM dùng overloading để chọn đúng phương thức `visit()` cho kiểu concrete
- **Tách biệt thuật toán và dữ liệu**: Logic hiển thị/đếm nằm trong Visitor, không nằm trong Soldier

**Liên hệ với Composite Pattern:**

- `SoldierGroup.accept()` duyệt **đệ quy** tất cả con → Visitor tự động traverse cấu trúc cây của Composite
- `EquipmentDecorator.accept()` và `GeneralProxySoldier.accept()` delegate xuống soldier bên trong → **trong suốt** với Decorator/Proxy

**Cách sử dụng:**

```java
// Hiển thị cấu trúc quân đội
DisplayVisitor display = new DisplayVisitor();
army.accept(display);
// Output:
// ┌── Group: Red Army (members: 2)
//   ├── [InfantryMan] hit=10, ward=19
//   ├── [HorseMan] hit=20, ward=10

// Đếm quân số
CountVisitor counter = new CountVisitor();
army.accept(counter);
counter.printResult();
// Output: InfantryMan: 3, HorseMan: 2, Total: 5
```

---

### 2.6. Observer Pattern (Phần 3.1 — Theo dõi trận chiến)

```mermaid
classDiagram
    direction TB

    class BattleObserver {
        <<interface>>
        +onSoldierDeath(Soldier) void
    }

    class BattleManager {
        -observers : List~BattleObserver~
        +addObserver(BattleObserver) void
        +removeObserver(BattleObserver) void
        +notifyDeath(Soldier) void
    }

    class DeathCountObserver {
        -deathCount : int
        +onSoldierDeath(Soldier) void
        +getDeathCount() int
    }

    class DeathNotifierObserver {
        +onSoldierDeath(Soldier) void
    }

    class SoldierGroup {
        +wardOff(int) boolean
    }

    BattleObserver <|.. DeathCountObserver
    BattleObserver <|.. DeathNotifierObserver
    BattleManager o-- "0..*" BattleObserver : notifies
    SoldierGroup ..> BattleManager : publishes death
```

#### Giải thích

**Các thành phần trong Observer Pattern:**

| Vai trò trong Pattern    | Class tương ứng          | Mô tả                                                          |
| ------------------------ | ------------------------ | -------------------------------------------------------------- |
| **Subject**              | `BattleManager`          | Quản lý danh sách observer, gọi `notifyDeath()` khi có sự kiện |
| **Observer** (interface) | `BattleObserver`         | Khai báo `onSoldierDeath(Soldier)`                             |
| **Concrete Observer**    | `DeathCountObserver`     | Đếm tổng số binh lính tử trận                                  |
| **Concrete Observer**    | `DeathNotifierObserver`  | In tên binh lính tử trận và "gửi email chia buồn"              |
| **Event Source**         | `SoldierGroup.wardOff()` | Nơi phát sinh sự kiện — khi `member.wardOff()` trả `false`     |

**Ưu điểm:**

- **Loose coupling**: Observer chỉ biết interface `BattleObserver`, không phụ thuộc cụ thể vào `SoldierGroup` hay bất kỳ class nào
- **Mở rộng dễ dàng**: Thêm observer mới (ví dụ: `BattleLogObserver`) chỉ cần implement `BattleObserver` và đăng ký với `BattleManager`
- **Real-time tracking**: Observer được gọi **ngay lập tức** khi binh lính chết, không cần polling

**Liên hệ với Composite Pattern:**

- `SoldierGroup.wardOff()` là **event source** — chính Composite Pattern tạo ra sự kiện death, Observer lắng nghe
- Strategy: damage chia đều → một số member chết → `BattleManager.notifyDeath()` được gọi cho từng member chết

**Cách sử dụng:**

```java
BattleManager manager = BattleManager.getInstance();
manager.addObserver(DeathCountObserver.getInstance());
manager.addObserver(DeathNotifierObserver.getInstance());

// Khi army.wardOff(damage) → member chết → tự động thông báo:
// [DeathNotifier] Soldier "Blue-Archer" has fallen in battle!
// [DeathCount] Total deaths so far: 1
```

---

### 2.7. Singleton Pattern (Phần 3.2 — Duy nhất một instance)

```mermaid
classDiagram
    direction TB

    class BattleManager {
        <<Singleton>>
        -instance$ : BattleManager
        -BattleManager()
        +getInstance()$ BattleManager
        +addObserver(BattleObserver) void
        +notifyDeath(Soldier) void
    }

    class DeathCountObserver {
        <<Singleton>>
        -instance$ : DeathCountObserver
        -deathCount : int
        -DeathCountObserver()
        +getInstance()$ DeathCountObserver
        +onSoldierDeath(Soldier) void
    }

    class DeathNotifierObserver {
        <<Singleton>>
        -instance$ : DeathNotifierObserver
        -DeathNotifierObserver()
        +getInstance()$ DeathNotifierObserver
        +onSoldierDeath(Soldier) void
    }
```

#### Giải thích

**Các thành phần trong Singleton Pattern:**

| Vai trò trong Pattern | Class tương ứng         | Mô tả                                                                                            |
| --------------------- | ----------------------- | ------------------------------------------------------------------------------------------------ |
| **Singleton**         | `BattleManager`         | Duy nhất một trung tâm sự kiện trận chiến — tránh observer bị đăng ký ở nhiều instance khác nhau |
| **Singleton**         | `DeathCountObserver`    | Duy nhất một bộ đếm — nhiều instance sẽ có count sai                                             |
| **Singleton**         | `DeathNotifierObserver` | Duy nhất một notifier — nhiều instance sẽ gửi email trùng                                        |

**Cơ chế cài đặt:**

- Constructor **private** → không ai tạo instance bằng `new`
- Method `static getInstance()` → **lazy initialization**: tạo instance lần đầu khi cần, sau đó trả về cùng instance

**Ưu điểm:**

- **Nhất quán dữ liệu**: `DeathCountObserver` đếm chính xác vì chỉ có 1 instance
- **Tránh trùng lặp**: `DeathNotifierObserver` gửi đúng 1 lần cho mỗi cái chết
- **Điểm truy cập toàn cục**: `BattleManager.getInstance()` có thể gọi từ bất kỳ đâu

**Liên hệ với Observer Pattern:**

- Singleton đảm bảo Observer Pattern hoạt động đúng: tất cả `SoldierGroup` phải gọi **cùng** `BattleManager` instance, và tất cả observer đều đăng ký ở **cùng** nơi

**Cách sử dụng:**

```java
// Luôn trả về cùng 1 instance
BattleManager m1 = BattleManager.getInstance();
BattleManager m2 = BattleManager.getInstance();
System.out.println(m1 == m2);  // true

DeathCountObserver o1 = DeathCountObserver.getInstance();
DeathCountObserver o2 = DeathCountObserver.getInstance();
System.out.println(o1 == o2);  // true
```

---

### 2.8. Abstract Factory Pattern (Phần 3.3 — Thế hệ binh lính)

```mermaid
classDiagram
    direction TB

    class Era {
        <<enumeration>>
        MEDIEVAL
        WORLD_WAR
        SCIENCE_FICTION
    }

    class ArmyFactory {
        <<interface>>
        +createInfantryMan(String) Soldier
        +createHorseMan(String) Soldier
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class MedievalFactory {
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class WorldWarFactory {
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class ScienceFictionFactory {
        +createWeapon1() Equipment
        +createWeapon2() Equipment
        +createArmor() Equipment
    }

    class GeneralProxySoldier {
        +addEquipment(Equipment) GeneralProxySoldier
    }

    ArmyFactory <|.. MedievalFactory
    ArmyFactory <|.. WorldWarFactory
    ArmyFactory <|.. ScienceFictionFactory

    MedievalFactory ..> Era : MEDIEVAL
    WorldWarFactory ..> Era : WORLD_WAR
    ScienceFictionFactory ..> Era : SCIENCE_FICTION
    GeneralProxySoldier ..> Era : validates
```

#### Giải thích

**Các thành phần trong Abstract Factory Pattern:**

| Vai trò trong Pattern | Class tương ứng                    | Mô tả                                                                                                                                   |
| --------------------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| **Abstract Factory**  | `ArmyFactory`                      | Interface định nghĩa "product family": `createInfantryMan()`, `createHorseMan()`, `createWeapon1()`, `createWeapon2()`, `createArmor()` |
| **Concrete Factory**  | `MedievalFactory`                  | Tạo soldier (era=MEDIEVAL) + Sword, Spear, Armor                                                                                        |
| **Concrete Factory**  | `WorldWarFactory`                  | Tạo soldier (era=WORLD_WAR) + Rifle, Grenade, SteelHelmet                                                                               |
| **Concrete Factory**  | `ScienceFictionFactory`            | Tạo soldier (era=SCIENCE_FICTION) + LaserSword, BioWeapon, NanoArmor                                                                    |
| **Abstract Product**  | `Soldier`, `Equipment`             | Interface chung cho tất cả sản phẩm                                                                                                     |
| **Concrete Product**  | 11 equipments + 2 soldier types    | Sản phẩm cụ thể với `Era` tương ứng                                                                                                     |
| **Era Enforcement**   | `Era` enum + `GeneralProxySoldier` | Runtime validation: equipment.era phải khớp soldier.era                                                                                 |

**Ưu điểm:**

- **Tương thích theo nhóm**: Dùng cùng 1 factory → tất cả product đều cùng era → không thể vô tình mix
- **Runtime enforcement**: `GeneralProxySoldier.addEquipment()` kiểm tra `Era` → throw exception nếu cross-era
- **Dễ mở rộng**: Thêm era mới (ví dụ: `FuturisticFactory`) chỉ cần create class mới implement `ArmyFactory`

**Liên hệ với các pattern trước:**

- **Decorator**: Mỗi factory trả về `Equipment` (functional interface) mà khi `applyTo()` sẽ tạo `EquipmentDecorator` tương ứng
- **Proxy**: Factory tạo soldier đã bọc sẵn trong `GeneralProxySoldier` → có sẵn ràng buộc không trùng + era validation
- **Composite**: Soldier từ factory có thể add vào `SoldierGroup` để tổ chức thành quân đội

**Cách sử dụng:**

```java
// Tạo quân đội WorldWar
ArmyFactory factory = new WorldWarFactory();
GeneralProxySoldier soldier = (GeneralProxySoldier) factory.createInfantryMan("Ryan");
soldier.addEquipment(factory.createWeapon1());  // Rifle — OK (cùng era)
soldier.addEquipment(factory.createArmor());    // SteelHelmet — OK

// Cross-era → THROW exception
ArmyFactory medieval = new MedievalFactory();
soldier.addEquipment(medieval.createWeapon1()); // IllegalArgumentException!
// "Cannot equip MEDIEVAL equipment on WORLD_WAR soldier!"
```

---

## 3. Tổng Hợp Quan Hệ Giữa Các Pattern

| Pattern A     | Pattern B            | Quan hệ                                                                      |
| ------------- | -------------------- | ---------------------------------------------------------------------------- |
| **Decorator** | **Proxy**            | Proxy bọc ngoài Decorator, kiểm tra ràng buộc trước khi áp dụng decorator    |
| **Decorator** | **Composite**        | `SoldierGroup.addEquipment()` áp dụng decorator cho tất cả thành viên        |
| **Decorator** | **Abstract Factory** | Factory trả về `Equipment` → tạo Concrete Decorator khi `applyTo()`          |
| **Proxy**     | **Abstract Factory** | Factory tạo soldier bọc sẵn trong `GeneralProxySoldier`; proxy validate era  |
| **Composite** | **Visitor**          | `SoldierGroup.accept()` traverse đệ quy cây → Visitor duyệt toàn bộ          |
| **Composite** | **Observer**         | `SoldierGroup.wardOff()` phát sinh sự kiện death → `BattleManager` thông báo |
| **Observer**  | **Singleton**        | `BattleManager` và 2 Observer đều là Singleton → đảm bảo nhất quán           |
| **Visitor**   | **Decorator/Proxy**  | Decorator và Proxy delegate `accept()` → Visitor thấy soldier gốc            |
