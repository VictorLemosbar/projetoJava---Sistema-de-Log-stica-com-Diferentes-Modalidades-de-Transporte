package entities;

public class TransporteAereo  extends Transporte{
	
	private Float altitudeMax;
	private Float taxaSegurança;
	
	TransporteAereo(Float capacidadeKg, Float velocidadeMedia, Float altitudeMax, Float taxaSegurança) {
		super(capacidadeKg, velocidadeMedia);
		this.altitudeMax = altitudeMax;
		this.taxaSegurança = taxaSegurança;
	}
	
	TransporteAereo() {
		super();
		
	}

	public Float getAltitudeMax() {
		return altitudeMax;
	}

	public void setAltitudeMax(Float altitudeMax) {
		this.altitudeMax = altitudeMax;
	}

	public Float getTaxaSegurança() {
		return taxaSegurança;
	}

	public void setTaxaSegurança(Float taxaSegurança) {
		this.taxaSegurança = taxaSegurança;
	}
	

}
