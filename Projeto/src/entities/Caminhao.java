package entities;

public class Caminhao extends TransporteTerrestre {

	private String tipoCarga;

	public Caminhao(Float taxa, Float taxaPeso, Float capacidadeKg, Float velocidadeMedia, Integer numeroEixos,
			String tipoCombustivel, String tipoCarga) {
		super(taxa, taxaPeso, capacidadeKg, velocidadeMedia, numeroEixos, tipoCombustivel);
		this.tipoCarga = tipoCarga;
	}
	
	Caminhao() {
		super();
	}

	public String getTipoCarga() {
		return tipoCarga;
	}

	public void setTipoCarga(String tipoCarga) {
		this.tipoCarga = tipoCarga;
	}

	@Override
	public Float calcularFrete(Float distancia, Float peso) {
		return super.calcularFrete(distancia, peso) * 1.2F * getNumeroEixos().floatValue();
	}
	
	@Override
	public Float calcularPrazo(Float distancia) {
		return super.calcularPrazo(distancia);
		
	}

	

}


