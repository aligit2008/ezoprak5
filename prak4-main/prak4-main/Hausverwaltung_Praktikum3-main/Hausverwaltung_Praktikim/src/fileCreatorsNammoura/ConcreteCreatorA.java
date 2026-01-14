package fileCreatorsNammoura;

public class ConcreteCreatorA extends ReaderCreatorNammoura {

	@Override
	public ReaderProductNammoura factoryMethod() {
		// TODO Auto-generated method stub
		return new ConcreteProductcsvA();
	}

}
