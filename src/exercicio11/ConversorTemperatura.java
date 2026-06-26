package exercicio11;

public class ConversorTemperatura {

    public double celsiusParaFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public double celsiusParaKelvin(double celsius) {
        return celsius + 273.15;
    }

    public double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public double fahrenheitParaKelvin(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0 + 273.15;
    }

    public double kelvinParaCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    public double kelvinParaFahrenheit(double kelvin) {
        return (kelvin - 273.15) * 9.0 / 5.0 + 32;
    }
}
