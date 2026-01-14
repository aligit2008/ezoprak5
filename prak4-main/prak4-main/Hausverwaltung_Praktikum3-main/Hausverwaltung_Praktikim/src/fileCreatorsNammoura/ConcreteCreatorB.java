package fileCreatorsNammoura;

public class ConcreteCreatorB extends ReaderCreatorNammoura {

	@Override
	public ReaderProductNammoura factoryMethod() {
		// TODO Auto-generated method stub
		return new ConcreteProductBtxt();
	}

}
