package com.example.myelearningapp;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataSource {

    public static List<Component> getAllComponents() {
        List<Component> components = new ArrayList<>();

        // --- Transistors ---
        String npnLongDesc = "ทรานซิสเตอร์ชนิด NPN (N-P-N Bipolar Junction Transistor) เป็นอุปกรณ์สารกึ่งตัวนำที่ใช้สำหรับขยายสัญญาณหรือเป็นสวิตช์อิเล็กทรอนิกส์ ประกอบด้วยชั้นสารกึ่งตัวนำชนิด N สองชั้นประกบชั้นสารกึ่งตัวนำชนิด P ที่บางมากไว้ตรงกลาง การทำงานจะควบคุมกระแสหลัก (Collector-Emitter) ด้วยกระแสขนาดเล็กที่ขาเบส (Base)";
        String npnParams = "• Vce (max): 40V\n• Ic (max): 200mA\n• hFE (Gain): 100 - 300\n• Power Dissipation: 625mW";
        components.add(new Component("NPN Bipolar Junction Transistor", "Transistors", "ใช้สำหรับขยายสัญญาณและเป็นสวิตช์ทั่วไป",
                npnLongDesc,
                npnParams,
                R.drawable.npn,
                R.drawable.npnwork

        ));
        String pnpLongDesc = "ทรานซิสเตอร์ชนิด PNP (P-N-P Bipolar Junction Transistor) เป็นอุปกรณ์สารกึ่งตัวนำที่ใช้ในการขยายสัญญาณหรือเป็นสวิตช์อิเล็กทรอนิกส์ ประกอบด้วยชั้นสารกึ่งตัวนำชนิด P สองชั้น ประกบชั้นสารกึ่งตัวนำชนิด N ที่บางมากไว้ตรงกลาง การทำงานจะควบคุมกระแสหลัก (Collector-Emitter) ด้วยกระแสขนาดเล็กที่ขาเบส (Base) โดยขาเบสต้องมีแรงดันต่ำกว่าขาอีมิทเตอร์เพื่อให้กระแสไหลได้";
        String pnpParams = "• Vce (max): -40V\n• Ic (max): -200mA\n• hFE (Gain): 100 - 300\n• Power Dissipation: 625mW";
        components.add(new Component(
                "PNP Bipolar Junction Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณและเป็นสวิตช์ทั่วไป",
                pnpLongDesc,
                pnpParams,
                R.drawable.pnp,
                R.drawable.pnpwork
        ));
        String nmosLongDesc = "ทรานซิสเตอร์ชนิด nMOS (n-Channel Metal-Oxide-Semiconductor) แบบ Small Signal เป็นอุปกรณ์สารกึ่งตัวนำที่ควบคุมด้วยแรงดันที่ขา Gate ใช้สำหรับงานขยายสัญญาณขนาดเล็กและงานสวิตช์ กระแสจะไหลจาก Drain ไป Source เมื่อแรงดัน Gate สูงกว่า Threshold";

        String nmosParams = "• Vds (max): 20V\n• Id (max): 50mA\n• Vgs(th): 1 - 3V\n• Power Dissipation: 200mW";

        components.add(new Component(
                "Small Signal nMOS Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณขนาดเล็กและงานสวิตช์ทั่วไป",
                nmosLongDesc,
                nmosParams,
                R.drawable.nmos,
                R.drawable.nmoswork
        ));
        String pmosLongDesc = "ทรานซิสเตอร์ชนิด pMOS (p-Channel Metal-Oxide-Semiconductor) แบบ Small Signal เป็นอุปกรณ์สารกึ่งตัวนำที่ควบคุมด้วยแรงดันที่ขา Gate ใช้สำหรับงานขยายสัญญาณขนาดเล็กและงานสวิตช์ กระแสจะไหลจาก Source ไป Drain เมื่อแรงดัน Gate ต่ำกว่า Threshold";

        String pmosParams = "• Vds (max): -20V\n• Id (max): -50mA\n• Vgs(th): -1 ถึง -3V\n• Power Dissipation: 200mW";

        components.add(new Component(
                "Small Signal pMOS Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณขนาดเล็กและงานสวิตช์ทั่วไป",
                pmosLongDesc,
                pmosParams,
                R.drawable.pmos,
                R.drawable.pmoswork
        ));


        // --- Diodes ---
        String ledLongDesc = "ไดโอดเปล่งแสง (Light Emitting Diode) เป็นอุปกรณ์สารกึ่งตัวนำชนิดพิเศษ ที่จะเปลี่ยนพลังงานไฟฟ้าเป็นพลังงานแสงโดยตรง แสงจะเกิดขึ้นเมื่อมีอิเล็กตรอนเคลื่อนที่ผ่านรอยต่อ P-N ของไดโอด มีสีหลากหลายขึ้นอยู่กับวัสดุที่ใช้ทำสารกึ่งตัวนำ";
        String ledParams = "• Forward Voltage: 1.8V - 3.3V\n• Forward Current (typ): 20mA\n• Luminous Intensity: ~150 mcd\n• Wavelength: 470nm - 625nm";
        components.add(new Component("Light Emitting Diode (LED)", "Diodes", "ไดโอดเปล่งแสงเมื่อมีกระแสไหลผ่าน",
                ledLongDesc,
                ledParams,
                R.drawable.led,
                R.drawable.ledwork

        ));
        String rgbLedLongDesc = "RGB LED เป็น LED ที่รวมหลอดย่อย 3 สี คือ แดง (R), เขียว (G), และน้ำเงิน (B) ไว้ในตัวเดียว สามารถผสมสีได้หลากหลายด้วยการปรับความสว่างของแต่ละสี ใช้ในงานแสดงผล, ป้ายไฟ, และงานตกแต่ง";

        String rgbLedParams = "• Forward Voltage (Vf):\n   - Red: 1.8V - 2.2V\n   - Green: 2.8V - 3.3V\n   - Blue: 2.8V - 3.3V\n• Forward Current (If): 20mA ต่อสี\n• ประเภทขา: Common Anode / Common Cathode";

        components.add(new Component(
                "RGB LED",
                "Diodes",
                "LED รวม 3 สี (แดง เขียว น้ำเงิน) สำหรับการแสดงผลหลายสี",
                rgbLedLongDesc,
                rgbLedParams,
                R.drawable.ledrgb,
                R.drawable.ledrgbwork
        ));


        // เพิ่มข้อมูลอื่นๆ ที่นี่


        String zenerLongDesc = "ซีเนอร์ไดโอดเป็นไดโอดชนิดพิเศษที่ออกแบบมาให้นำกระแสในทิศทางย้อนกลับ (Reverse Bias) ได้เมื่อแรงดันถึงค่าที่กำหนด เรียกว่า 'แรงดันซีเนอร์' (Zener Voltage) คุณสมบัตินี้ทำให้มันนิยมใช้ในวงจรรักษาระดับแรงดัน (Voltage Regulator) ให้คงที่";
        String zenerParams = "• Zener Voltage (Vz): 2.4V - 200V\n• Power Dissipation (Pz): 400mW - 5W\n• Zener Current (Iz): กระแสที่ไหลผ่านขณะ breakdown";

        components.add(new Component(
                "Zener Diode",                                   // 1. Name: ชื่ออุปกรณ์
                "Diodes",                                        // 2. Category: หมวดหมู่
                "ใช้รักษาระดับแรงดันไฟฟ้าให้คงที่",                 // 3. Short Description
                zenerLongDesc,                                   // 4. Long Description (จากตัวแปร)
                zenerParams,                                     // 5. Parameters (จากตัวแปร)
                R.drawable.diodezener,                // 6. Symbol Image (อ้างอิงไฟล์ที่เราสร้าง)
                R.drawable.diodezenerwork                // 7. Circuit Image (อ้างอิงไฟล์ที่เราสร้าง)
        ));

        // --- Resistors ---
        String resistorLongDesc = "ตัวต้านทาน (Resistor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำหน้าที่จำกัดหรือควบคุมการไหลของกระแสไฟฟ้าในวงจร รวมถึงใช้แบ่งแรงดันและกำหนดค่ากระแสในวงจร มีหลายชนิด เช่น คาร์บอนฟิล์ม เมทัลฟิล์ม วายวาวด์ และแบบปรับค่าได้ (Potentiometer, Variable Resistor)";

        String resistorParams = "• ค่าความต้านทาน (Resistance): 1Ω – หลาย MΩ\n• ค่ากำลังไฟฟ้า (Power Rating): 1/8W, 1/4W, 1/2W, 1W, 2W, …\n• ค่าความคลาดเคลื่อน (Tolerance): ±1%, ±5%, ±10%\n• ชนิด: คาร์บอนฟิล์ม, เมทัลฟิล์ม, วายวาวด์, ปรับค่าได้";

        components.add(new Component(
                "Resistor",
                "Resistors",
                "อุปกรณ์ควบคุมกระแสและแบ่งแรงดันในวงจร",
                resistorLongDesc,
                resistorParams,
                R.drawable.resistor,
                R.drawable.resistorwork
        ));
        String potLongDesc = "โพเทนชิโอมิเตอร์ (Potentiometer หรือ Variable Resistor) เป็นตัวต้านทานที่สามารถปรับค่าความต้านทานได้ โดยทั่วไปมี 3 ขา ใช้สำหรับปรับแรงดัน แบ่งแรงดัน หรือควบคุมสัญญาณ เช่น ปรับระดับเสียงในเครื่องเสียง หรือปรับค่าความไวในวงจรอิเล็กทรอนิกส์";

        String potParams = "• ค่าความต้านทาน (Resistance Range): 100Ω – หลายร้อย kΩ\n• ค่ากำลังไฟฟ้า (Power Rating): 0.1W – 2W\n• ประเภท: Rotary Potentiometer, Slide Potentiometer, Trimmer\n• การใช้งาน: ตัวปรับระดับเสียง, ตัวควบคุมแรงดัน, ตัวปรับค่าเซนเซอร์";

        components.add(new Component(
                "Potentiometer (Variable Resistor)",
                "Resistors",
                "ตัวต้านทานปรับค่าได้ ใช้ควบคุมแรงดันหรือสัญญาณ",
                potLongDesc,
                potParams,
                R.drawable.potentiometer,
                R.drawable.potentiometerwork
        ));
        String ldrLongDesc = "ตัวต้านทานแสง (Photoresistor หรือ LDR: Light Dependent Resistor) เป็นตัวต้านทานที่ค่าความต้านทานจะเปลี่ยนแปลงตามความเข้มของแสง เมื่อแสงสว่างมากค่าความต้านทานจะลดลง และเมื่อแสงน้อยค่าความต้านทานจะสูงขึ้น นิยมใช้ในวงจรเปิด-ปิดไฟอัตโนมัติและระบบตรวจจับแสง";

        String ldrParams = "• Resistance in Dark: ~1MΩ หรือต่ำกว่า\n• Resistance in Light: ~1kΩ หรือต่ำกว่า (ที่แสง 10 lux)\n• Response Time: 20ms - 100ms\n• การใช้งาน: ระบบเปิดปิดไฟอัตโนมัติ, Light Sensor, Night Lamp";

        components.add(new Component(
                "Photoresistor (LDR)",
                "Resistors",
                "ตัวต้านทานที่เปลี่ยนค่าได้ตามความเข้มของแสง",
                ldrLongDesc,
                ldrParams,
                R.drawable.photoresistor,
                R.drawable.photoresistorwork
        ));

        //--- Capacitors ---
        String capLongDesc = "ตัวเก็บประจุ (Capacitor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำหน้าที่เก็บประจุไฟฟ้าในสนามไฟฟ้า ใช้กรองสัญญาณ, คัปปลิง/ดีคัปปลิง และกำหนดเวลาทำงานของวงจร อาจเป็นแบบ Ceramic, Film หรือ Mica";

        String capParams = "• Capacitance Range: pF ถึง μF\n• Voltage Rating: 10V – 1kV+\n• ประเภท: Ceramic, Film, Mica\n• ลักษณะ: ไม่กำหนดขั้ว (Non-Polarized)";

        components.add(new Component(
                "Capacitor",
                "Capacitors",
                "ตัวเก็บประจุไฟฟ้าแบบไม่กำหนดขั้ว ใช้กรองสัญญาณและเก็บพลังงาน",
                capLongDesc,
                capParams,
                R.drawable.capacitor,
                R.drawable.capacitorwork
        ));
        String polCapLongDesc = "ตัวเก็บประจุแบบมีขั้ว (Polarized Capacitor) มักอยู่ในรูปแบบ Electrolytic Capacitor ใช้สำหรับเก็บประจุไฟฟ้าปริมาณมาก มีค่า Capacitance สูง เหมาะสำหรับงานกรองไฟ, จ่ายพลังงานสำรอง และงาน Switching Power Supply ต้องต่อวงจรให้ถูกขั้ว (+/-)";

        String polCapParams = "• Capacitance Range: 0.1μF – หลายพัน μF\n• Voltage Rating: 6.3V – หลายร้อย V\n• ประเภท: Aluminum Electrolytic, Tantalum\n• หมายเหตุ: ต้องต่อให้ถูกขั้ว";

        components.add(new Component(
                "Polarized Capacitor (Electrolytic)",
                "Capacitors",
                "ตัวเก็บประจุไฟฟ้าแบบมีขั้ว เก็บประจุได้มาก เหมาะสำหรับงานกรองไฟ",
                polCapLongDesc,
                polCapParams,
                R.drawable.capacitorpolarized,
                R.drawable.capacitorpolarizedwork
        ));

        //--- Inductors ---
        String inductorLongDesc = "ตัวเหนี่ยวนำ (Inductor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำจากขดลวดทองแดงพันรอบแกน (อากาศ เฟอร์ไรต์ หรือเหล็ก) มีคุณสมบัติในการเก็บพลังงานในรูปสนามแม่เหล็กเมื่อมีกระแสไหลผ่าน ใช้ในวงจรกรองความถี่, จ่ายไฟ (Power Supply), และวงจรจูนความถี่";

        String inductorParams = "• Inductance Range: μH – H\n• กระแสสูงสุด (Rated Current): 10mA – หลายสิบ A\n• ค่าความต้านทานกระแสตรง (DCR): ต่ำสุด ~mΩ\n• ประเภท: Air Core, Ferrite Core, Iron Core, Toroidal";

        components.add(new Component(
                "Inductor",
                "Inductors",
                "อุปกรณ์เก็บพลังงานในสนามแม่เหล็ก ใช้กรองและจูนสัญญาณ",
                inductorLongDesc,
                inductorParams,
                R.drawable.inductor,
                R.drawable.inductorwork
        ));

        //--- ICs ---
        String ic555LongDesc = "IC 555 Timer เป็นวงจรรวมที่ใช้สำหรับสร้างสัญญาณนาฬิกา (Timer), การหน่วงเวลา (Delay), Oscillator และ PWM นิยมใช้มากที่สุดในงานอิเล็กทรอนิกส์";
        String ic555Params = "• Supply Voltage: 4.5V – 15V\n• Output Current: 200mA (max)\n• Modes: Monostable, Astable, Bistable";
        components.add(new Component(
                "555 Timer",
                "ICs",
                "ไอซีสร้างเวลาและสัญญาณนาฬิกา",
                ic555LongDesc,
                ic555Params,
                R.drawable.ictimer555,
                R.drawable.ictimer555work
        ));
        String ic741LongDesc = "IC 741 Operational Amplifier (Op-Amp) เป็นวงจรขยายสัญญาณเชิงเส้นที่ใช้กันแพร่หลาย ใช้ในวงจรขยายแรงดัน, ฟิลเตอร์, ตัวเปรียบเทียบ และวงจรทางคณิตศาสตร์";
        String ic741Params = "• Supply Voltage: ±5V ถึง ±18V\n• Input Offset Voltage: ~2mV\n• Slew Rate: 0.5V/µs";
        components.add(new Component(
                "741 Operational Amplifier",
                "ICs",
                "ออปแอมป์ยอดนิยม ใช้ในงานขยายสัญญาณ",
                ic741LongDesc,
                ic741Params,
                R.drawable.icoperationalamplifier741,
                R.drawable.icoperationalamplifier741work
        ));
        String icLm339LongDesc = "IC LM339 Quad Comparator เป็นวงจรเปรียบเทียบแรงดันจำนวน 4 ตัวในแพ็กเกจเดียว ใช้ตรวจจับแรงดัน, เซนเซอร์ และวงจรควบคุม";
        String icLm339Params = "• Supply Voltage: 2V – 36V\n• Number of Comparators: 4\n• Output: Open Collector";
        components.add(new Component(
                "LM339 Quad Comparator",
                "ICs",
                "ตัวเปรียบเทียบแรงดัน 4 ช่อง",
                icLm339LongDesc,
                icLm339Params,
                R.drawable.icquadlm339,
                R.drawable.icquadlm339work
        ));
        String icLm393LongDesc = "IC LM393 Dual Comparator เป็นวงจรเปรียบเทียบแรงดันแบบ Dual (2 ช่อง) ใช้งานง่าย ประหยัดพลังงาน นิยมใช้ในวงจรเซนเซอร์";
        String icLm393Params = "• Supply Voltage: 2V – 36V\n• Number of Comparators: 2\n• Output: Open Collector";
        components.add(new Component(
                "LM393 Dual Comparator",
                "ICs",
                "ตัวเปรียบเทียบแรงดัน 2 ช่อง",
                icLm393LongDesc,
                icLm393Params,
                R.drawable.icduallm393,
                R.drawable.icduallm393work
        ));
        String ic4n35LongDesc = "IC 4N35 Optocoupler เป็นอุปกรณ์แยกสัญญาณด้วยแสงภายในแพ็กเกจเดียว ประกอบด้วย LED อินฟราเรดและทรานซิสเตอร์โฟโต ใช้สำหรับแยกวงจรควบคุมกับวงจรกำลัง";
        String ic4n35Params = "• Isolation Voltage: 5kV\n• Input LED Forward Current: 10mA\n• Output Transistor Collector Current: 50mA";
        components.add(new Component(
                "4N35 Optocoupler",
                "ICs",
                "ออปโตคัปเปลอร์ แยกสัญญาณไฟฟ้าด้วยแสง",
                ic4n35LongDesc,
                ic4n35Params,
                R.drawable.icoptocoupler4n35,
                R.drawable.icoptocoupler4n35work
        ));

        //--- Sensors ---
        String photodiodeLongDesc = "โฟโต้ไดโอด (Photodiode) เป็นไดโอดที่ไวต่อแสง \n เมื่อแสงตกกระทบจะเกิดกระแสไฟฟ้า นิยมใช้ในระบบตรวจจับแสง รีโมทคอนโทรล และออปโตอิเล็กทรอนิกส์";
        String photodiodeParams = "• ประเภท: PN, PIN, Avalanche\n" +
                "• ช่วงความยาวคลื่น: 400nm – 1100nm\n" +
                "• การใช้งาน: รีโมทคอนโทรล, ตัวตรวจจับแสง, ออปโตอิเล็กทรอนิกส์";
        components.add(new Component(
                "Photodiode",
                "Sensors",
                "ไดโอดที่ตรวจจับแสงและเปลี่ยนเป็นสัญญาณไฟฟ้า",
                photodiodeLongDesc,
                photodiodeParams,
                R.drawable.photodiode,
                R.drawable.photodiodework
        ));

// Ambient Light Sensor
        String alsLongDesc = "Ambient Light Sensor ใช้ตรวจวัดความเข้มแสงรอบ ๆ \n เพื่อปรับความสว่างหน้าจอหรือควบคุมไฟอัตโนมัติ";
        String alsParams = "• Operating Voltage: 1.8V – 3.6V\n" +
                "• Output: Analog หรือ Digital\n" +
                "• การใช้งาน: สมาร์ตโฟน, ไฟถนนอัตโนมัติ";
        components.add(new Component(
                "Ambient Light Sensor",
                "Sensors",
                "เซนเซอร์วัดความเข้มแสงรอบข้าง",
                alsLongDesc,
                alsParams,
                R.drawable.phototransistor,
                R.drawable.phototransistorwork
        ));

// Flex Sensor
        String flexLongDesc = "Flex Sensor เป็นตัวต้านทานที่ค่าความต้านทานเปลี่ยนตามการงอของแถบพลาสติก \n ใช้ในถุงมือ VR และหุ่นยนต์";
        String flexParams = "• Resistance Range: 10kΩ – 250kΩ (ขึ้นกับมุมงอ)\n" +
                "• Length: 2 นิ้ว / 4.5 นิ้ว\n" +
                "• การใช้งาน: ถุงมือควบคุม, หุ่นยนต์, VR";
        components.add(new Component(
                "Flex Sensor",
                "Sensors",
                "เซนเซอร์วัดการงอ",
                flexLongDesc,
                flexParams,
                R.drawable.sensorflex,
                R.drawable.sensorflexwork
        ));

// Force Sensor
        String forceLongDesc = "Force Sensor หรือ Force Sensitive Resistor (FSR) \n ค่าความต้านทานจะเปลี่ยนตามแรงกด นิยมใช้ในแป้นกดและหุ่นยนต์";
        String forceParams = "• Resistance: 100kΩ (ไม่มีแรงกด) → <200Ω (แรงกดสูง)\n" +
                "• Force Range: 0 – 10kg\n" +
                "• การใช้งาน: แป้นกด, หุ่นยนต์, เครื่องชั่ง";
        components.add(new Component(
                "Force Sensor (FSR)",
                "Sensors",
                "เซนเซอร์วัดแรงกด",
                forceLongDesc,
                forceParams,
                R.drawable.sensorforce,
                R.drawable.sensorforcework
        ));

// IR Sensor
        String irLongDesc = "IR Sensor ใช้ตรวจจับแสงอินฟราเรด นิยมใช้ในรีโมทคอนโทรล \n หรือวงจรตรวจจับวัตถุ/ระยะใกล้";
        String irParams = "• Operating Voltage: 3V – 5V\n" +
                "• Detection Range: 2cm – 30cm\n" +
                "• การใช้งาน: รีโมท, หุ่นยนต์เลี่ยงสิ่งกีดขวาง";
        components.add(new Component(
                "IR Sensor",
                "Sensors",
                "เซนเซอร์ตรวจจับอินฟราเรด",
                irLongDesc,
                irParams,
                R.drawable.sensorinfrared,
                R.drawable.sensorinfraredwork
        ));

// Ultrasonic Sensor (HC-SR04)
        String usLongDesc = "Ultrasonic Sensor ใช้คลื่นเสียงความถี่สูงวัดระยะทาง \n นิยมใช้ในหุ่นยนต์และระบบจอดรถ";
        String usParams = "• Operating Voltage: 5V\n" +
                "• Range: 2cm – 400cm\n" +
                "• Accuracy: ±3mm\n" +
                "• การใช้งาน: วัดระยะทาง, หุ่นยนต์, รถถอยหลัง";
        components.add(new Component(
                "Ultrasonic Distance Sensor (HC-SR04)",
                "Sensors",
                "เซนเซอร์วัดระยะด้วยคลื่นอัลตราโซนิก",
                usLongDesc,
                usParams,
                R.drawable.sensorultrasonicdistance4pin,
                R.drawable.sensorultrasonicdistance4pinwork
        ));

// PIR Sensor
        String pirLongDesc = "PIR Sensor (Passive Infrared) ตรวจจับการเคลื่อนไหวของมนุษย์หรือสัตว์ \n จากรังสีอินฟราเรดที่เปลี่ยนแปลง";
        String pirParams = "• Operating Voltage: 5V – 12V\n" +
                "• Detection Range: 3m – 7m\n" +
                "• Detection Angle: ~120°\n" +
                "• การใช้งาน: ระบบรักษาความปลอดภัย, ไฟอัตโนมัติ";
        components.add(new Component(
                "PIR Motion Sensor",
                "Sensors",
                "เซนเซอร์ตรวจจับการเคลื่อนไหวด้วยอินฟราเรด",
                pirLongDesc,
                pirParams,
                R.drawable.sensorpassiveinfrared,
                R.drawable.sensorpassiveinfraredwork
        ));

// Soil Moisture Sensor
        String soilLongDesc = "Soil Moisture Sensor ใช้วัดความชื้นในดิน \n โดยการวัดความนำไฟฟ้าระหว่างขาอิเล็กโทรด";
        String soilParams = "• Operating Voltage: 3.3V – 5V\n" +
                "• Output: Analog/Digital\n" +
                "• การใช้งาน: ระบบรดน้ำอัตโนมัติ, เกษตรอัจฉริยะ";
        components.add(new Component(
                "Soil Moisture Sensor",
                "Sensors",
                "เซนเซอร์วัดความชื้นในดิน",
                soilLongDesc,
                soilParams,
                R.drawable.sensorsoilmoisture,
                R.drawable.sensorsoilmoisturework
        ));

// Tilt Sensor
        String tiltLongDesc = "Tilt Sensor ใช้ตรวจจับการเอียงหรือการสั่นสะเทือน \n โดยภายในมีกลไกโลหะ/ลูกบอลที่เลื่อน";
        String tiltParams = "• Operating Voltage: 3.3V – 5V\n" +
                "• Detection: Digital Output (ON/OFF)\n" +
                "• การใช้งาน: เครื่องเตือนเอียง, หุ่นยนต์, อุปกรณ์พกพา";
        components.add(new Component(
                "Tilt Sensor",
                "Sensors",
                "เซนเซอร์ตรวจจับการเอียง/สั่น",
                tiltLongDesc,
                tiltParams,
                R.drawable.sensortilt,
                R.drawable.sensortiltwork
        ));

// Gas Sensor
        String gasLongDesc = "Gas Sensor (MQ Series) ใช้วัดก๊าซต่าง ๆ เช่น CO, CH4, LPG, Alcohol \n โดยการเปลี่ยนแปลงค่าความต้านทานเมื่อมีก๊าซ";
        String gasParams = "• Operating Voltage: 5V\n" +
                "• Gases: CO, CH4, LPG, Alcohol (ขึ้นกับรุ่น)\n" +
                "• การใช้งาน: เครื่องตรวจจับแก๊สรั่ว, ระบบเตือนภัย";
        components.add(new Component(
                "Gas Sensor (MQ Series)",
                "Sensors",
                "เซนเซอร์วัดก๊าซ เช่น CO, LPG, Alcohol",
                gasLongDesc,
                gasParams,
                R.drawable.sensorgas,
                R.drawable.sensorgaswork
        ));

        //--- Switches ---
// Pushbutton
        String pushBtnLongDesc = "Pushbutton Switch เป็นสวิตช์กดชั่วขณะ (Momentary Switch) \n กดติด ปล่อยดับ ใช้กันแพร่หลายในวงจรควบคุม, เครื่องใช้ไฟฟ้า และอุปกรณ์อิเล็กทรอนิกส์";
        String pushBtnParams = "• ประเภท: Normally Open (NO), Normally Closed (NC)\n" +
                "• กระแสใช้งาน: mA – หลาย A (ขึ้นกับขนาด)\n" +
                "• การใช้งาน: ปุ่ม Reset, ปุ่มสั่งงาน";
        components.add(new Component(
                "Pushbutton Switch",
                "Switches",
                "สวิตช์กดชั่วขณะ กดติด ปล่อยดับ",
                pushBtnLongDesc,
                pushBtnParams,
                R.drawable.pushbutton,
                R.drawable.pushbuttonwork
        ));

// Slide Switch
        String slideSwitchLongDesc = "Slide Switch เป็นสวิตช์ที่เปลี่ยนสถานะโดยการเลื่อนคันโยก \n นิยมใช้ในอุปกรณ์อิเล็กทรอนิกส์ขนาดเล็ก";
        String slideSwitchParams = "• ประเภท: SPDT, DPDT\n" +
                "• กระแสใช้งาน: 100mA – 3A\n" +
                "• การใช้งาน: เปิด-ปิดวงจร, เลือกโหมดการทำงาน";
        components.add(new Component(
                "Slide Switch",
                "Switches",
                "สวิตช์เลื่อน ใช้เลือกโหมดหรือเปิด-ปิดวงจร",
                slideSwitchLongDesc,
                slideSwitchParams,
                R.drawable.slideswitch,
                R.drawable.signalword
        ));

// Keypad 4x4
        String keypadLongDesc = "Keypad 4x4 เป็นสวิตช์เมทริกซ์ มีปุ่มกด 16 ปุ่ม (4 แถว × 4 คอลัมน์) \n ใช้ป้อนข้อมูลเข้าไมโครคอนโทรลเลอร์ เช่น รหัสผ่าน หรือเมนูเลือก";
        String keypadParams = "• จำนวนปุ่ม: 16 ปุ่ม\n" +
                "• การต่อใช้งาน: แบบ Matrix (แถว-คอลัมน์)\n" +
                "• การใช้งาน: ระบบล็อก, เครื่องคิดเลข, เมนูควบคุม";
        components.add(new Component(
                "Keypad 4x4",
                "Switches",
                "แผงปุ่มกด 16 ปุ่ม จัดเรียงแบบ 4x4",
                keypadLongDesc,
                keypadParams,
                R.drawable.keypad,
                R.drawable.keypadwork
        ));

// DIP Switch DPST
        String dipDpstLongDesc = "DIP Switch DPST (Dual Pole Single Throw) \n เป็นสวิตช์จิ๋วที่ติดตั้งบนแผงวงจร ใช้เลือกโหมดหรือค่าเซตติ้งแบบ On/Off";
        String dipDpstParams = "• Poles: 2\n" +
                "• Current: 25mA – 100mA\n" +
                "• การใช้งาน: ค่า Config บอร์ด, เลือก Address";
        components.add(new Component(
                "DIP Switch DPST",
                "Switches",
                "สวิตช์ DIP แบบ 2 ขั้ว ใช้เลือกโหมด",
                dipDpstLongDesc,
                dipDpstParams,
                R.drawable.dipswitchdpst,
                R.drawable.dipswitchdpstwork
        ));

// DIP Switch SPST x4
        String dipSpst4LongDesc = "DIP Switch SPST x4 ประกอบด้วยสวิตช์ SPST 4 ตัวในแพ็คเกจเดียว \n นิยมใช้ในการตั้งค่า Address หรือ Config ค่าในวงจร";
        String dipSpst4Params = "• จำนวนสวิตช์: 4 ช่อง\n" +
                "• ประเภท: SPST\n" +
                "• การใช้งาน: ตั้งค่า Config, Address Selection";
        components.add(new Component(
                "DIP Switch SPST x4",
                "Switches",
                "สวิตช์ DIP 4 ช่อง แบบ SPST",
                dipSpst4LongDesc,
                dipSpst4Params,
                R.drawable.dipswitchspstx4,
                R.drawable.dipswitchspstx4work
        ));

// DIP Switch SPST x6
        String dipSpst6LongDesc = "DIP Switch SPST x6 มีสวิตช์ SPST จำนวน 6 ตัว \n เหมาะสำหรับใช้ตั้งค่า Config หลายบิตหรือเลือกโหมดหลายแบบ";
        String dipSpst6Params = "• จำนวนสวิตช์: 6 ช่อง\n" +
                "• ประเภท: SPST\n" +
                "• การใช้งาน: การเลือกโหมด, ตั้งค่า Config";
        components.add(new Component(
                "DIP Switch SPST x6",
                "Switches",
                "สวิตช์ DIP 6 ช่อง แบบ SPST",
                dipSpst6LongDesc,
                dipSpst6Params,
                R.drawable.dipswitchspstx6,
                R.drawable.dipswitchspstx6work
        ));


        return components;
    }


    // สำหรับสร้างคำถามมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมมม

    public static List<Question> getPreTestQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "อุปกรณ์ใดทำหน้าที่แปลงไฟฟ้ากระแสสลับเป็นกระแสตรง?",
                Arrays.asList("Transistor", "Capacitor", "Rectifier Diode", "Inductor"),
                2
        ));

        questions.add(new Question(
                "ข้อใดคือหน้าที่หลักของ ตัวต้านทาน (Resistor)?",
                Arrays.asList("เก็บประจุไฟฟ้า", "จำกัดการไหลของกระแสไฟฟ้า", "ขยายสัญญาณ", "สร้างสนามแม่เหล็ก"),
                1
        ));

        questions.add(new Question(
                "อุปกรณ์ใด 'เปล่งแสง' เมื่อมีกระแสไหลผ่านขั้วไปขั้ว?",
                Arrays.asList("Zener Diode", "LED", "Inductor", "LM339 Comparator"),
                1
        ));

        questions.add(new Question(
                "คุณสมบัติเด่นของ Zener Diode คืออะไร?",
                Arrays.asList("สร้างสัญญาณนาฬิกา", "รักษาระดับแรงดันให้คงที่", "ขยายสัญญาณเสียง", "ตรวจจับสนามแม่เหล็ก"),
                1
        ));

        questions.add(new Question(
                "ตัวใดเก็บพลังงานในรูป 'สนามแม่เหล็ก'?",
                Arrays.asList("Capacitor", "Inductor", "Resistor", "LED"),
                1
        ));

        questions.add(new Question(
                "ตัวเก็บประจุชนิดใด 'ไม่กำหนดขั้ว'?",
                Arrays.asList("Electrolytic Capacitor", "Tantalum Capacitor", "Capacitor (Ceramic/Film)", "Polarized Capacitor"),
                2
        ));

        questions.add(new Question(
                "เมื่อความเข้มแสง 'มากขึ้น' ค่าความต้านทานของ LDR จะเป็นอย่างไร?",
                Arrays.asList("เพิ่มขึ้นมาก", "คงที่", "ลดลง", "เปลี่ยนแบบสุ่ม"),
                2
        ));

        questions.add(new Question(
                "อุปกรณ์ใดใช้ 'แยกสัญญาณไฟฟ้า' ระหว่างวงจรควบคุมกับวงจรกำลัง?",
                Arrays.asList("LM393", "4N35 Optocoupler", "741 Op-Amp", "RGB LED"),
                1
        ));

        questions.add(new Question(
                "IC ใดนิยมใช้สร้างสัญญาณเวลา/นาฬิกา/หน่วงเวลา?",
                Arrays.asList("555 Timer", "741 Op-Amp", "LM339", "4N35"),
                0
        ));

        questions.add(new Question(
                "741 คืออุปกรณ์ชนิดใด?",
                Arrays.asList("Comparator 4 ช่อง", "Operational Amplifier", "Dual Comparator", "Optocoupler"),
                1
        ));

        questions.add(new Question(
                "LM339 คืออะไร?",
                Arrays.asList("Quad Comparator", "Dual Comparator", "Timer", "Op-Amp"),
                0
        ));

        questions.add(new Question(
                "nMOS จะเริ่มนำกระแสเมื่อใด?",
                Arrays.asList("เมื่อ Gate ต่ำกว่า Threshold", "เมื่อ Gate เท่ากับ Source เสมอ", "เมื่อ Gate สูงกว่า Threshold", "เมื่อได้รับแสง"),
                2
        ));

        questions.add(new Question(
                "pMOS จะเริ่มนำกระแสเมื่อใด?",
                Arrays.asList("เมื่อ Gate ต่ำกว่า Threshold", "เมื่อ Gate สูงกว่า Threshold", "เมื่อได้รับความร้อนสูง", "เมื่อใส่สัญญาณเสียง"),
                0
        ));

        questions.add(new Question(
                "RGB LED ประกอบด้วยสีใดบ้าง?",
                Arrays.asList("แดง เขียว น้ำเงิน", "แดง เหลือง น้ำเงิน", "แดง เขียว เหลือง", "ฟ้า ม่วง แดง"),
                0
        ));

        questions.add(new Question(
                "โพเทนชิโอมิเตอร์ (Potentiometer) โดยทั่วไปใช้ทำอะไร?",
                Arrays.asList("แปลง AC เป็น DC", "ปรับระดับแรงดัน/สัญญาณ", "สร้างสัญญาณ PWM โดยตรง", "แยกสัญญาณด้วยแสง"),
                1
        ));

        questions.add(new Question(
                "Photodiode ทำหน้าที่หลักข้อใด?",
                Arrays.asList("เปล่งแสงเมื่อมีกระแสไหล", "ตรวจจับแสงและแปลงเป็นสัญญาณไฟฟ้า", "เก็บพลังงานในสนามแม่เหล็ก", "แยกสัญญาณด้วยแสง"),
                1
        ));

        questions.add(new Question(
                "Ambient Light Sensor มักใช้เพื่อ...",
                Arrays.asList("สร้างสัญญาณ PWM", "ปรับความสว่างหน้าจออัตโนมัติ", "ขยายสัญญาณเสียง", "วัดความชื้นในดิน"),
                1
        ));

        questions.add(new Question(
                "ค่า ‘ความต้านทาน’ ของ Flex Sensor เปลี่ยนไปตามอะไร?",
                Arrays.asList("แรงแม่เหล็ก", "มุมการงอของแถบ", "อุณหภูมิ", "แรงดันไฟเลี้ยง"),
                1
        ));

        questions.add(new Question(
                "FSR (Force Sensor) มีพฤติกรรมใดถูกต้อง?",
                Arrays.asList("แรงกดเพิ่ม → ความต้านทานเพิ่ม", "แรงกดเพิ่ม → ความต้านทานลด", "แรงกดเพิ่ม → ค่าไม่เปลี่ยน", "แรงกดลด → ความต้านทานลด"),
                1
        ));

        questions.add(new Question(
                "IR Sensor ใช้ตรวจจับอะไรเป็นหลัก?",
                Arrays.asList("แสงอินฟราเรด", "เสียงความถี่สูง", "คลื่นไมโครเวฟ", "สนามแม่เหล็ก"),
                0
        ));

        questions.add(new Question(
                "Ultrasonic Distance Sensor วัดระยะด้วยหลักการใด?",
                Arrays.asList("อินฟราเรดสะท้อน", "คลื่นเสียงความถี่สูงสะท้อน", "สนามแม่เหล็กเหนี่ยวนำ", "ความต่างศักย์ซีเนอร์"),
                1
        ));

        questions.add(new Question(
                "PIR Sensor ตรวจจับการเคลื่อนไหวโดยอาศัย...",
                Arrays.asList("การเปลี่ยนแปลงรังสีอินฟราเรดจากร่างกาย", "เสียงสะท้อน", "แสงที่เปล่งจากวัตถุ", "การเปลี่ยนแปลงสนามแม่เหล็ก"),
                0
        ));

        questions.add(new Question(
                "Soil Moisture Sensor ใช้วัด...",
                Arrays.asList("ปริมาณแสง", "ความชื้นในดินจากความนำไฟฟ้า", "ความดันอากาศ", "ระดับเสียง"),
                1
        ));

        questions.add(new Question(
                "Tilt Sensor โดยทั่วไปให้สัญญาณลักษณะใด?",
                Arrays.asList("อะนาล็อกต่อเนื่อง", "ดิจิทัล ON/OFF", "PWM โดยตรง", "สัญญาณสื่อสาร I2C"),
                1
        ));

        questions.add(new Question(
                "Gas Sensor (ตระกูล MQ) ใช้ทำอะไร?",
                Arrays.asList("ตรวจจับก๊าซ เช่น CO, LPG, Alcohol", "วัดระยะทาง", "วัดแรงสั่น", "ปรับความสว่างจอ"),
                0
        ));

        questions.add(new Question(
                "Pushbutton เป็นสวิตช์ชนิดใด?",
                Arrays.asList("Latch ค้าง", "Momentary กดติดปล่อยดับ", "สวิตช์ปรับระดับ", "สวิตช์หมุนหลายตำแหน่ง"),
                1
        ));

        questions.add(new Question(
                "Slide Switch เหมาะกับงานใดมากที่สุด?",
                Arrays.asList("ส่งสัญญาณ IR", "สั่งงานชั่วขณะ", "เลือกโหมด/เปิด-ปิดแบบค้างตำแหน่ง", "แยกสัญญาณด้วยแสง"),
                2
        ));

        questions.add(new Question(
                "Keypad 4x4 มีจำนวนปุ่มทั้งหมดกี่ปุ่ม?",
                Arrays.asList("8", "12", "16", "20"),
                2
        ));

        questions.add(new Question(
                "DIP Switch มักใช้เพื่อ...",
                Arrays.asList("ขยายสัญญาณเสียง", "ตั้งค่า/เลือก Address/โหมด", "จ่ายไฟสำรอง", "วัดอุณหภูมิ"),
                1
        ));

        return questions;
    }

    public static List<Question> getPostTestQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "ทรานซิสเตอร์ชนิด NPN จะเริ่มทำงานเมื่อใด?",
                Arrays.asList(
                        "เมื่อมีแรงดันตกคร่อม Collector-Emitter",
                        "เมื่อมีกระแสไหลเข้าที่ขา Base",
                        "เมื่อได้รับแสง",
                        "เมื่อได้รับความร้อนสูง"
                ),
                1
        ));

        questions.add(new Question(
                "Zener Diode ถูกนำไปใช้ในวงจรประเภทใดเป็นหลัก?",
                Arrays.asList("วงจรกรองความถี่", "วงจรขยายเสียง", "วงจรรักษาระดับแรงดัน", "วงจรกำเนิดสัญญาณ"),
                2
        ));

        questions.add(new Question(
                "หากต้องการทำไฟเปิด-ปิดอัตโนมัติตามแสง ควรใช้คู่คอมโพเนนต์ใด?",
                Arrays.asList("LDR + Resistor แบ่งแรงดัน", "Inductor + Op-Amp", "Zener + LED ขนานกัน", "LM339 เพียงอย่างเดียว"),
                0
        ));

        questions.add(new Question(
                "ต้องการแยกไมโครคอนโทรลเลอร์ออกจากวงจรกำลัง ควรใช้อุปกรณ์ใด?",
                Arrays.asList("LM393", "4N35 Optocoupler", "555 Timer", "RGB LED"),
                1
        ));

        questions.add(new Question(
                "การทำให้แรงดัน DC หลังบริดจ์ไดโอดเรียบขึ้นนิยมใช้อะไรร่วมด้วย?",
                Arrays.asList("Inductor อนุกรม", "Electrolytic Capacitor ต่อขนาน", "Resistor ค่าเล็กมาก", "LED ต่อขนาน"),
                1
        ));

        questions.add(new Question(
                "ต้องการสร้างสัญญาณ PWM ราคาถูกและง่าย ควรเริ่มจาก IC ใด?",
                Arrays.asList("741 Op-Amp", "555 Timer", "LM339", "4N35"),
                1
        ));

        questions.add(new Question(
                "ถ้าต้อง 'ขยายแรงดันสัญญาณเซนเซอร์แบบเชิงเส้น' เลือกใช้อะไร?",
                Arrays.asList("LM339", "555 Timer", "741 Op-Amp", "RGB LED"),
                2
        ));

        questions.add(new Question(
                "LM393 มีเอาต์พุตแบบใด (ตามสเปกที่ให้)?",
                Arrays.asList("Push-Pull", "Open Collector", "Tri-state", "Differential Pair"),
                1
        ));

        questions.add(new Question(
                "LM339 ต่างจาก LM393 อย่างไรตามข้อมูล?",
                Arrays.asList("LM339 มี 4 Comparator ในตัว", "LM339 เป็น Op-Amp", "LM339 เป็น Timer", "LM339 เป็น Optocoupler"),
                0
        ));

        questions.add(new Question(
                "ช่วงค่า Vgs(th) ของ nMOS Small Signal ที่ให้ไว้คือเท่าไร?",
                Arrays.asList("0.1V – 0.3V", "1V – 3V", "5V – 7V", "10V – 12V"),
                1
        ));

        questions.add(new Question(
                "LED สีแดงโดยทั่วไปมีค่า Forward Voltage ประมาณเท่าไร?",
                Arrays.asList("0.2V – 0.3V", "1.8V – 2.2V", "3.3V – 4.5V", "6V – 9V"),
                1
        ));

        questions.add(new Question(
                "การต่อ Polarized Capacitor (Electrolytic) 'สลับขั้ว' มักเกิดผลอย่างไร?",
                Arrays.asList("ทำงานปกติ", "ค่า C เพิ่มขึ้นชั่วคราว", "เกิดความเสียหาย/เสี่ยงระเบิด", "กลายเป็นตัวต้านทาน"),
                2
        ));

        questions.add(new Question(
                "ต้องการ 'เปรียบเทียบแรงดัน' จากเซนเซอร์ 2 จุดเพื่อสร้างสัญญาณดิจิทัล ควรใช้อะไร?",
                Arrays.asList("LM339 หรือ LM393", "741 Op-Amp เฉพาะ", "4N35", "RGB LED"),
                0
        ));

        questions.add(new Question(
                "ในวงจรแบ่งแรงดันเพื่ออ่านแสงด้วย LDR ค่าความต้านทานของ LDR เปลี่ยนอย่างไรเมื่อมืดลง?",
                Arrays.asList("ลดลงมาก", "เพิ่มขึ้น", "คงที่", "เป็นศูนย์"),
                1
        ));

        questions.add(new Question(
                "ต้องการฟิลเตอร์ความถี่ในภาคจ่ายไฟและวงจรจูนความถี่ควรใช้อะไรเป็นหลัก?",
                Arrays.asList("Inductor", "Zener Diode", "Optocoupler", "RGB LED"),
                0
        ));

        questions.add(new Question(
                "คุณมีสัญญาณเซนเซอร์ระดับมิลลิโวลต์ ต้องการขยายก่อนเข้าคอมพาราเลเตอร์ เลือกใช้อะไร?",
                Arrays.asList("741 Op-Amp", "LM339", "4N35", "Electrolytic Capacitor"),
                0
        ));

        questions.add(new Question(
                "การควบคุมสวิตช์โหลดขนาดเล็กด้วยสัญญาณลอจิกแรงดันต่ำ นิยมใช้ทรานซิสเตอร์ชนิดใด?",
                Arrays.asList("Small Signal nMOS", "pMOS เท่านั้น", "4N35", "LED"),
                0
        ));

        questions.add(new Question(
                "สำหรับ PNP BJT เงื่อนไขที่ทำให้กระแสหลักไหลได้คืออะไร?",
                Arrays.asList("Base ต้อง 'ต่ำกว่า' Emitter", "Base ต้อง 'สูงกว่า' Emitter", "Collector ต่ำกว่า Base เสมอ", "ได้รับแสงที่ Base"),
                0
        ));

        questions.add(new Question(
                "ต้องการสัญญาณเตือนเมื่อแรงดันต่ำกว่าเกณฑ์คงที่แบบเรียบง่าย เลือกคอมโพเนนต์ใดตั้งระดับอ้างอิง?",
                Arrays.asList("Zener Diode", "Inductor", "RGB LED", "4N35"),
                0
        ));

        questions.add(new Question(
                "ข้อใดจับคู่ 'อุปกรณ์ : การใช้งาน' ได้ถูกต้องที่สุด?",
                Arrays.asList(
                        "Inductor : เก็บพลังงานในสนามไฟฟ้า",
                        "Capacitor : เก็บพลังงานในสนามแม่เหล็ก",
                        "4N35 : แยกสัญญาณด้วยแสง",
                        "LM339 : Timer"
                ),
                2
        ));

        questions.add(new Question(
                "Ambient Light Sensor โดยทั่วไปมีแรงดันทำงาน (Operating Voltage) ช่วงใดตามข้อมูลที่ให้?",
                Arrays.asList("0.7V – 1.2V", "1.8V – 3.6V", "5V – 12V", "12V – 24V"),
                1
        ));

        questions.add(new Question(
                "ช่วงระยะวัดของ HC-SR04 (Ultrasonic) ที่ระบุไว้คือ...",
                Arrays.asList("0.5cm – 50cm", "2cm – 400cm", "50cm – 10m", "5m – 50m"),
                1
        ));

        questions.add(new Question(
                "PIR Sensor มีมุมตรวจจับโดยประมาณเท่าใดตามข้อมูล?",
                Arrays.asList("30°", "60°", "90°", "ประมาณ 120°"),
                3
        ));

        questions.add(new Question(
                "แรงดันเลี้ยงของ PIR Sensor ตามข้อมูลคือ...",
                Arrays.asList("1.8V – 3.6V", "3.3V เท่านั้น", "5V – 12V", "24V"),
                2
        ));

        questions.add(new Question(
                "ข้อใด ‘ถูกต้อง’ เกี่ยวกับ FSR (Force Sensor)?",
                Arrays.asList("แรงกดเพิ่ม → ความต้านทานเพิ่มขึ้น", "แรงกดเพิ่ม → ความต้านทานลดลง", "แรงกดลดลง → ความต้านทานลดลง", "ไม่ขึ้นกับแรงกด"),
                1
        ));

        questions.add(new Question(
                "พฤติกรรมของ Flex Sensor ที่ถูกต้องคือ...",
                Arrays.asList("งอมากขึ้น → ความต้านทานลดลง", "งอมากขึ้น → ความต้านทานเพิ่มขึ้น", "งอมากขึ้น → ค่าไม่เปลี่ยน", "ขึ้นกับอุณหภูมิอย่างเดียว"),
                1
        ));

        questions.add(new Question(
                "เอาต์พุตของ Soil Moisture Sensor ตามข้อมูลคือ...",
                Arrays.asList("Analog เท่านั้น", "Digital เท่านั้น", "ได้ทั้ง Analog และ Digital", "PWM เท่านั้น"),
                2
        ));

        questions.add(new Question(
                "Gas Sensor (MQ Series) โดยทั่วไปใช้แรงดันเลี้ยงเท่าใด?",
                Arrays.asList("1.8V", "3.3V", "5V", "12V"),
                2
        ));

        questions.add(new Question(
                "การต่อ Keypad 4x4 เข้ากับไมโครคอนโทรลเลอร์นิยมใช้รูปแบบใด?",
                Arrays.asList("ต่ออนุกรม UART", "Matrix แถว-คอลัมน์", "SPI", "CAN Bus"),
                1
        ));

        questions.add(new Question(
                "สวิตช์เลื่อน (Slide Switch) ที่พบบ่อยตามข้อมูลคือชนิดใด?",
                Arrays.asList("SPDT/DPDT", "DPST/TPST", "SPST เฉพาะ", "ล็อกด้วยแม่เหล็ก"),
                0
        ));

        questions.add(new Question(
                "DIP Switch SPST x4 มีจำนวนสวิตช์ย่อยกี่ตัว?",
                Arrays.asList("2", "4", "6", "8"),
                1
        ));

        questions.add(new Question(
                "DIP Switch DPST มีจำนวน ‘ขั้ว (Poles)’ เท่าใด?",
                Arrays.asList("1", "2", "3", "4"),
                1
        ));

        questions.add(new Question(
                "ข้อใดเป็น ‘ประเภท’ ของ Photodiode ตามข้อมูล?",
                Arrays.asList("Zener", "PIN", "Schottky Power", "Varactor"),
                1
        ));

        questions.add(new Question(
                "ช่วงตรวจจับโดยทั่วไปของ IR Sensor ในชุดนี้คือ...",
                Arrays.asList("2cm – 30cm", "30cm – 300cm", "3m – 7m", "10m – 50m"),
                0
        ));

        questions.add(new Question(
                "Ambient Light Sensor ให้เอาต์พุตแบบใดตามข้อมูล?",
                Arrays.asList("Analog หรือ Digital ได้", "PWM เท่านั้น", "I2C เท่านั้น", "SPI เท่านั้น"),
                0
        ));

        questions.add(new Question(
                "การใช้งานที่ ‘เหมาะสมที่สุด’ ของ Pushbutton คือข้อใด?",
                Arrays.asList("สวิตช์ค้างตำแหน่งสำหรับเลือกโหมด", "ปุ่มสั่งงานชั่วขณะ/รีเซ็ต", "คอนฟิก Address บนบอร์ด", "ควบคุมพัดลมไฟบ้าน"),
                1
        ));

        return questions;
    }
}