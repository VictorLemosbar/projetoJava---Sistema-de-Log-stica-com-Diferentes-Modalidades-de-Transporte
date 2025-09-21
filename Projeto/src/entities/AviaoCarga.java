package entities;

public class AviaoCarga extends TransporteAereo{
	
	private Float autonomiaHoras;
	
	public AviaoCarga(Float taxaPeso,Float taxa, Float capacidadeKg, Float velocidadeMedia,Float altitudeMax,Float taxaSegurança, Float autonomiaHoras) {
		super(taxaPeso, taxa, capacidadeKg,velocidadeMedia, altitudeMax,taxaSegurança);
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
		return super.calcularFrete(distancia, peso) + getTaxaSegurança() * (float)1.10;
	}
	
	@Override
	public Float calcularPrazo(Float distancia) {	
		return distancia / getVelocidadeMedia();
	}
	

}
