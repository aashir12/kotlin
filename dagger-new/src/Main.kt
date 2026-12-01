

fun main(){
    val component = DaggerMyComponent.builder().name("Aashir Nawaz Awan").age(22)
        .area("layari , Karachi").houseNo(12).streetNo(11).build();

    val factory = DaggerFactoryComponent.factory().create("Corolla","car", 14)
    val student = component.getStudent()
    val address = component.getAddress()

    val company = DaggerCompanyComponent.builder().companyID(1.0).companyAddress("Bharakahu").companyOwner("Aashir Nawaz Awan").companyName("MALIK & SONS").companyNetworth(26.6).build();
    val getCompany = company.getCompany();
    println(factory.getConvince().convinceName)

    println(address.area)
    println("${student.name} is ${student.age} years old and" +
            " resides house Number ${address.houseNo} ," +
            " street Number ${address.streetNo} " +
            address.area)

    println(address.defaultLocation())

    println(getCompany.companyOwner)

}