public class TestIt {
  public static void main(String[] args) {
   Animal var1 = new Dog("dog" );
   Animal var2 = new Cow("cow" );
   WorkingDog var3 = new WorkingDog("workdog" );
   Dog var4 = new WorkingDog("workdog2" );
   Cow var7 = new Cow("cow2");
   Snake var8 = new Snake("snake");
   Object var5 = new Cow("cow3" );
   Object var6 = new Dog("dog2" );

   var1.testIt1(); // Predict - one animal
//   var2.testIt2(); // Predict - Error
   var3.testIt1(); // Predict - One-WorkingDog
   var4.testIt1(); // Predict - One Working Dog
//   var5.testIt3(); // Predict - Error
//   var6.testIt1(); // Predict - Error
   var4.testIt2(); // Predict - Two Dog
//   var3.testIt3(); // Predict - Three Working Dog
//   var4.testIt3(); // Predict - Three Working Dog (Is actually an error; I got it wrong)
   ((Dog) var1).testIt2(); // Predict - Two Dog
//   ((Cow) var2).testIt2(); // // Predict - Error
   ((Animal) var8).testIt1(); // Predict - One Animal (Is actually One-Snake; I got it wrong)
//   var7 = var2;
//   var7.testIt3(); // Predict - Error
   ((Cow) var2).testIt3(); // Predict - Three Cow
  }
}