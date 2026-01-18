public class CRSentry {
    public static void main(String[] args) {
		Car toyotaCar = new Car();
		toyotaCar.setCarId("CAR-1");
		toyotaCar.setBrand("Toyota");
		toyotaCar.setModel("Prius --");
		toyotaCar.setNoOfAvailableCar(1);
		toyotaCar.setPricePerDay(3000);
		
		Car hondaCar = new Car();
		hondaCar.setCarId("CAR-2");
		hondaCar.setBrand("Honda");
		hondaCar.setModel("Vezel --");
		hondaCar.setNoOfAvailableCar(2);
		hondaCar.setPricePerDay(2500);
		
		Car audiCar = new Car();
		audiCar.setCarId("CAR-3");
		audiCar.setBrand("Audi");
		audiCar.setModel("Model 4 --");
		audiCar.setNoOfAvailableCar(2);
		audiCar.setPricePerDay(3500);
		
		CarRentalService carRentalService = new CarRentalService();
		carRentalService.addCars(toyotaCar);
		carRentalService.addCars(hondaCar);
		carRentalService.addCars(audiCar);
		
		carRentalService.options();
    }
}
