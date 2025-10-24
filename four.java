use firstmongo

db.createCollection("students")

db.students.insertOne({
  "name":"Saketh",
  "age":"19",
  "city":"Hyderabad",
  "courses":["MongoDB","Python"],
  "marks":{
    "MongoDB":88,"Python":92
  }
})

db.students.insertMany([
  {
  
  "name":"Veeresh",
  "age":20,
  "city":"Hyderabad",
  "courses":["MongoDB","Java"],
  "marks":{"MongoDB":98,"Java":94}

},
                       {
                         "name":"Praneeth",
                         "age":19,
                         "courses":["MySQL","Java"],
                         "marks":{"MySQL":82,"Java":90}
                       }                      
                    ]  )


db.students.find()

{
  _id: ObjectId('68ed0cdbd290daeb0e6807da')
}

  _id: ObjectId('68ed0ed3d721e40ef6cd0fb0'),
  name: 'Saketh',
  age: '19',
  city: 'Hyderabad',
  courses: [
    'MongoDB',
    'Python'
  ],
  marks: {
    MongoDB: 88,
    Python: 92
  }
}
{
  _id: ObjectId('68ed132dd721e40ef6cd0fb1'),
  name: 'Veeresh',
  age: 20,
  city: 'Hyderabad',
  courses: [
    'MongoDB',
    'Java'
  ],
  marks: {
    MongoDB: 98,
    Java: 94
  }
}
{
  _id: ObjectId('68ed132dd721e40ef6cd0fb2'),
  name: 'Praneeth',
  age: 19,
  courses: [
    'MySQL',
    'Java'
  ],
  marks: {
    MySQL: 82,
    Java: 90
  }
}