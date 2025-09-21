package entities;

public class TransporteAereo  extends Transporte{
	
	private Float altitudeMax;
	private Float taxaSegurança;
	
	TransporteAereo(Float taxaPeso,Float taxa, Float capacidadeKg, Float velocidadeMedia, Float altitudeMax, Float taxaSegurança) {
		super(taxaPeso, taxa, capacidadeKg,velocidadeMedia);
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
