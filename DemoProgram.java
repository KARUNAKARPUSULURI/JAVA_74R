class Demo{
	String str;
	Demo(){
		System.out.println("hello");
	}
	Demo(String name){
		str = name;
	}
	public static void main(String[] args){
		Demo d = new Demo();
	}
}