# dcit201-assignment1-java-22466726
Ayizanga Maureen Anuwe 
22466726
https://github.com/maureenayizanga-spec/dcit201-assignment1-java-22466726

Question1 

how to run
```
cd q1
javac MoMoWallet.java WalletTest.java
java WalletTest

OUTPUT
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Withdrawal: true
Transfer: true
Over balance: false
Over daily limit: false
PIN change: true
Caught: Phone must be 10 digits starting with 0
Ama Mensah (024****567): GHS 5200.00
Kofi Boateng (020****543): GHS 300.00
```
ANSWER
```
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret. If balance were public, any code could change it without a PIN, ignore the daily limit or even make it negative.
```


QUESTION2
OUTPUT 
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-3456-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

DIAGRAM
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
ERROR
```
'getRegistrationNumber()' cannot override 'getRegistrationNumber()' in 'Vehicle'; overridden method is final
```
EXPLANATION
getRegistrationNumber() is final in Vehicle, so subclasses can't override it.
Question3 
how to run


output

answers
