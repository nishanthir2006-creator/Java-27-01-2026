Interface GasolineEngine { 
    Void refuel(); 
} 
Interface ElectricMotor { 
    Void recharge(); 
} 
Class HybridCar implements GasolineEngine, ElectricMotor { 
    Public void refuel() { 
        System.out.println(“Refueling petrol”); 
    } 
    Public void recharge() { 
        System.out.println(“Recharging battery”); 
    } 
} 
Public class Main { 
    Public static void main(String[] args) { 
        HybridCar car = new HybridCar(); 
        Car.refuel(); 
        Car.recharge(); 
    } 
} 
