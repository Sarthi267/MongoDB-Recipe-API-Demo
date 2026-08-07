## MongoDB Recipe Book API Demo
This is a project built to demonstrate MongoDB through its implementation in a simple recipe book API with an embedded document that holds user reviews for recipes.
*** 
### Description of Project  
This project allows users to post recipes and sort through them using various filters such as filtering by ID, name, ingredients and the prep time. With the implementation of MongoDB allowing a review document to be embedded in the recipe class, the user can also add reviews to a recipe. 
***
### Prerequisites 

- MongoDB
- Java 21 
- Maven
***
### How to Run
1. Install and run MongoDB community, run "mongosh" in the database shell to connect
2. Confirm MongoDB is running on the default port (27071)
3. Clone the repository
4. mvn spring-boot:run
***
### Example POST Request
POST /recipes  
{  
    "name": "Spaghetti Carbonara",  
    "description": "Classic Italian Pasta",  
    "ingredients": ["pasta", "eggs", "pancetta"],  
    "steps": ["Boil pasta", "Cook pancetta", "Combine"],  
    "tags": ["italian", "dinner"],  
    "prepTimeMinutes": 20,   
    "reviews": []  
}

POST /recipes/{id}/review  
{    
    "title": "Excellent",  
    "author": "user1",  
    "rating": 10,  
    "comment": "Best carbonara recipe I've tried"  
}  
***
### Notes

- The database "recipebox" is created automatically on the first run so there's no manual setup
- Added swagger-ui dependency so after running go to http://localhost/swagger-ui.html for the generated ui
