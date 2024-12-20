package models.enemy;

public abstract class Minions {

    private int enemyHealth;
    private int enemyDamage;
    private String enemyName;

    public Minions(int enemyHealth, int enemyDamage, String enemyName) {
        this.enemyHealth = enemyHealth;
        this.enemyDamage = enemyDamage;
        this.enemyName = enemyName;
    }

    public abstract void initialDescription(String playerCourse);
    public abstract void description();
    public abstract int enemyDamagedPhrase(int damage, String attackName);
    public abstract int enemyAttack(int damage);

    public int xpGive(int xpGive){
        return xpGive;
        // CONCRETE METHOD
    }

    public int getEnemyHealth() {
        return enemyHealth;
    }
    public int getEnemyDamage(){
        return enemyDamage;
    }
    public String getEnemyName() {
        return enemyName;
    }

    public void setEnemyDamage(int enemyDamage){
        this.enemyDamage = enemyDamage;
    }

    public void takeDamage(int damage){
        enemyHealth -= damage;
        if(enemyHealth <= 0){
            enemyHealth = 0;
        }
    }



}
