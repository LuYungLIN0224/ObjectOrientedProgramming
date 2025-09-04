# 📘 Object-Oriented Programming – Design Patterns

本專案為物件導向程式設計 (OOP) 的設計模式學習範例，內容涵蓋常見的 **設計模式 (Design Patterns)**，並透過 Java 程式碼進行實作。  
每個資料夾對應一個設計模式主題，內含 **範例程式碼 (src/)** 與 **編譯後成果 (out/)**，可作為設計模式學習與練習的參考。

---

## 📂 專案結構

```
Decorative/       # 裝飾者模式 (Decorator Pattern)
Factory/          # 工廠模式 (Factory Pattern)
Observer/         # 觀察者模式 (Observer Pattern)
Strategy/         # 策略模式 (Strategy Pattern)
```

> `SampleCodeofDesignPattern/` 為補充範例程式碼，未納入主要學習架構。  

---

## 🎯 各資料夾內容

### 1️⃣ Decorative – 裝飾者模式
- **核心概念**  
  - 動態地為物件添加新功能，而不需修改原有類別。  
  - 採用「組合 (Composition)」取代「繼承 (Inheritance)」，提升系統的彈性。  
- **應用場景**  
  - I/O 系統（如 Java I/O 流）。  
  - UI 元件裝飾（例如為視窗新增邊框、捲軸）。  
- **程式結構**  
  - 抽象元件：`Beverage`  
  - 裝飾者抽象類別：`CondimentDecorator`  
  - 具體飲品：`Espresso`, `DarkRoast`, `HouseBlend`  
  - 動態調味料：`Mocha`, `Soy`, `Whip`  
- **實作成果**  
  - `StarbucksBeverage`：模擬星巴克點單，飲品可被多層裝飾。  
  - `JAVA_IO`：透過 `LowerCaseInputStream` 裝飾既有輸入流，將字元轉換為小寫。  
- **學習收穫**  
  - 體驗如何用「包裝」方式增強功能。  
  - 避免因需求變化而造成類別數量爆炸。  

---

### 2️⃣ Factory – 工廠模式
- **核心概念**  
  - 將物件建立過程封裝在工廠中，呼叫端不需關心具體類別名稱。  
  - 解耦「使用者」與「具體物件」的關係。  
- **應用場景**  
  - 物件建立需要依情境或參數動態決定。  
  - 大量物件建立，需集中管理。  
- **程式結構**  
  - 簡單工廠：集中於單一工廠類別。  
  - 工廠方法：不同子類別決定如何生產物件。  
  - 抽象工廠：一組相關產品的生成。  
- **實作成果**  
  - `PizzaStore`：  
    - `NYPizzaStore`, `ChicagoPizzaStore` 透過工廠方法建立不同風格的 Pizza。  
    - 使用者只需呼叫 `orderPizza("cheese")`，而不用直接實例化類別。  
- **學習收穫**  
  - 學會將「建立邏輯」與「使用邏輯」分離。  
  - 了解簡單工廠 → 工廠方法 → 抽象工廠的漸進式抽象。  

---

### 3️⃣ Observer – 觀察者模式
- **核心概念**  
  - 建立「一對多」依賴關係，主體 (Subject) 狀態改變時，自動通知所有觀察者 (Observer)。  
- **應用場景**  
  - GUI 事件監聽。  
  - 訂閱通知系統（例如新聞推播）。  
- **程式結構**  
  - 主體 (Subject)：`WeatherData`  
  - 觀察者介面：`Observer`  
  - 具體觀察者：`CurrentConditionsDisplay`, `StatisticsDisplay`  
- **實作成果**  
  - `WeatherStation`：當溫度、濕度、氣壓更新時，所有顯示面板會即時更新數據。  
- **學習收穫**  
  - 理解「低耦合」的重要性。  
  - 可靈活新增或移除觀察者，不需改動主體程式。  

---

### 4️⃣ Strategy – 策略模式
- **核心概念**  
  - 將演算法行為抽離成獨立的策略類別，並可在執行時自由切換。  
- **應用場景**  
  - 不同演算法可互相替換（如排序方式、壓縮方式）。  
  - 行為需要依情境動態改變。  
- **程式結構**  
  - 策略介面：`FlyBehavior`, `QuackBehavior`  
  - 具體策略：`FlyWithWings`, `FlyNoWay`, `Quack`, `MuteQuack`  
  - 上下文：`Duck`，可在執行時切換飛行與叫聲策略。  
- **實作成果**  
  - `DuckSimulator`：建立不同鴨子 (`MallardDuck`, `ModelDuck`)，並切換行為策略，展示多型效果。  
- **學習收穫**  
  - 體驗「開放封閉原則 (OCP)」。  
  - 減少 if-else 判斷，提升系統彈性。  

---

## 🚀 使用方式
1. **瀏覽程式碼**  
   - 進入各資料夾內的 `src/` 查看程式結構與類別設計。  
2. **執行程式**  
   - 使用 **IntelliJ IDEA** 或 **Eclipse** 匯入專案。  
   - 執行 `main` 函式測試各模式的運作結果。  
3. **練習擴充**  
   - 嘗試新增飲品、Pizza 口味、顯示面板或鴨子類別，驗證設計模式的擴充性。  
