public class Recipe {
    private String name; //Name of recipe
    private String[] ingredients; //Ingredients for the dish
    private String[] steps; //steps to cook
    private String difficulty; //easy medium hard
    private int cookTime; //Time to cook
    private int prepTime; //Time to prepare ingredients
    private int servings; //For how many people 

    // omit difficulty attribute (overloading)
    public Recipe(String name, String[] ingredients, String[] steps, int cookTime, int prepTime, int servings) {
        this.name = name;
        this.ingredients = ingredients;
        this.steps = steps;
        this.cookTime = cookTime;
        this.prepTime = prepTime;
        this.servings = servings;
    }
    // full initialize method
    public Recipe(String name, String[] ingredients, String[] steps, String difficulty, int cookTime, int prepTime, int servings) {
        this.name = name;
        this.ingredients = ingredients;
        this.steps = steps;
        this.difficulty = difficulty;
        this.cookTime = cookTime;
        this.prepTime = prepTime;
        this.servings = servings;
    }
}