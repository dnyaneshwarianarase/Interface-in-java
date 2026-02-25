package com.nit.interface_factory_method;

public class InterfaceImplementationByUsingAnonymous {

	public static void main(String[] args) {
	
		PrinterDemo.getPrinter().print();
	}
}

@FunctionalInterface
interface  Printer{
	public abstract void print();
}

abstract class PrinterDemo implements Printer
{
	
	 static Printer getPrinter() 
		{
			return new Printer()
			{
				@Override
				public void print() 
				{
					IO.println("Annonimous inner class");
				}

		   };
}

}
