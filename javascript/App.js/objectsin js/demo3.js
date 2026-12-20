//can we have functions in objects
let alien = {

    name : "Pushkar",
    technology : "JavaScript", 
}
console.log(alien) // { name: 'Pushkar', technology: 'JavaScript' }


  //complex objects

  let alien1 = {
    name : "Pushkar",
    technology : "JavaScript",
    // laptop : {
    //     cpu : "i7",
    //     ram : 8,
    //     brand : "HP",
    // }
    }
    console.log(alien1) // { name: 'Pushkar', technology: 'JavaScript', laptop: { cpu: 'i7', ram: 8, brand: 'HP' } }
    //console.log(alien1.laptop.brand.length) // { cpu: 'i7', ram: 8, brand: 'HP' }
    console.log(alien1.laptop?.brand.length) //? use for checking crashing 

    delete alien1.laptop
    console.log(alien1)