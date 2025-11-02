натисни ctrl + shift + v

Ура, робота з маркдаун (хто даун, я даун ?)

Ну не красунька же ?


![Cutie UML](images/cutie.png)


Ладно, намилувались і досить. Ось твої завдання

![Task UML](images/image.png)

Що я зробив:

1. Переробив класи з наслідуванням, бо, в тебе не було ```implements Payable``` що означає наслідувати інтерфейс
2. В PaymentProcesor було дублювання, залишив ```private CreditCardPayment creditCardPayment;``` i ```private PayPalPayment payPalPayment;```
3. Так як ми наслідуємо наш інтерфейс, ми його реалізовуємо в класах (тобто все що після ```@Overide```)
4. Єдине що, запитай у ГПТшкі по поводу рефакторингу та класу отого біткоіна, бо я вже ніякий і не до кінця щось осознаю

І да, я:

![Task UML](images/beshaniy.png)