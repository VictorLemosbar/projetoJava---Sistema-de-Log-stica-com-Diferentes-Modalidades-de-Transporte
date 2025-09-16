package entities;

public class AviaoCarga extends TransporteAereo{
	
	private Float autonomiaHoras;
	
	AviaoCarga(Float capacidadeKg, Float velocidadeMedia,Float altitudeMax,Float taxaSegurança, Float autonomiaHoras) {
		super(capacidadeKg, velocidadeMedia, altitudeMax,taxaSegurança);
		this.autonomiaHoras = autonomiaHoras;
	}
	
	AviaoCarga() {
		super();
	}

	public Float getAutonomiaHoras() {
		return autonomiaHoras;
	}

	public void setAutonomiaHoras(Float autonomiaHoras) {
		this.autonomiaHoras = autonomiaHoras;
	}
	
	@Override
	public Float calcularFrete(Float distancia, Float peso) {
		return super.calcularPrazo(distancia) + getAutonomiaHoras();
	}
	
	@Override
	public Float calcularPrazo(Float distancia) {	
		return distancia / getVelocidadeMedia();
	}
	

}
