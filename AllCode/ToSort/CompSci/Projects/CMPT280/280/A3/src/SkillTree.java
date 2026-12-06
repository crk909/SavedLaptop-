//Corbin Knipfel, crk909, 11232884

import lib280.list.LinkedList280;
import lib280.tree.BasicMAryTree280;

public class SkillTree extends BasicMAryTree280<Skill> {

	/**	
	 * Create lib280.tree with the specified root node and
	 * specified maximum arity of nodes.  
	 * @timing O(1) 
	 * @param x item to set as the root node
	 * @param m number of children allowed for future nodes 
	 */
	public SkillTree(Skill x, int m)
	{
		super(x,m);
	}

	/**
	 * A convenience method that avoids typecasts.
	 * Obtains a subtree of the root.
	 * 
	 * @param i Index of the desired subtree of the root.
	 * @return the i-th subtree of the root.
	 */
	public SkillTree rootSubTree(int i) {
		return (SkillTree)super.rootSubtree(i);
	}

	/**
	 * Method to return a list of skills that must be gotten in order to use the targeted skill
	 *
	 * @param curTree The root of the tree being looked in for the skill
	 * @param targetSkill The name of the skill being targeted
	 * @param topLevel boolean that states whether the current tree is the top level root or not
	 * @return LinkedList280<Skill> containing the skills that the target is dependant on
	 * @throws RuntimeException if the skill is not found
	 */
	public LinkedList280<Skill> skillDependencies(SkillTree curTree , String targetSkill, boolean topLevel) throws RuntimeException
	{
		//If the current tree is empty, return an empty list
		if(curTree.isEmpty()) return null;

		//Otherwise check if the skill being looked for is this current node
		else if(curTree.rootItem().skillName == targetSkill){
			LinkedList280<Skill> newList = new LinkedList280<Skill>();
			newList.insert(curTree.rootItem());
			//If it is this node, add it to a new list and return it
			return newList;
		}

		//If not empty and not the specified item, loop into the subtrees
		else{
			LinkedList280<Skill> saveList = null;
			//Check each of the subtrees recursively, if one returns a non empty list save it
			for(int i = 1; i <= curTree.futureArity; i++){
				LinkedList280<Skill> temp = skillDependencies(curTree.rootSubTree(i), targetSkill, false);
				if (temp != null) saveList = temp;
			}
			//If one of the lists was empty, add this node too since it must be a dependency
			if (saveList != null) saveList.insertFirst(curTree.rootItem());
			//If this is the root node and the list returned null, then the skill was not in the tree
			else if(topLevel) throw new RuntimeException(targetSkill + " Not found.");
			return saveList;
		}
	}

	/**
	 * Method to get the total points cost to unlock the indicated skill
	 *
	 * @param targetSkill Name of the desired skill to learn
	 * @return int that is the value of the minimum skill points needed to be invested to learn this skill
	 * @throws RuntimeException if target skill not in tree
	 */
    public int skillTotalCost(String targetSkill) throws RuntimeException
	{
		//Get the list of dependencies for the skill
		LinkedList280<Skill> dependencies = skillDependencies(this, targetSkill, true);
		int sum = 0;

		//Loop through the elements in the dependencies list, and sums the cost
		dependencies.goFirst();
		while(dependencies.itemExists()){
			sum += dependencies.item().skillCost;
			dependencies.goForth();
		}
		return sum;
	}

	public static void main(String[] args){
		//Create all of the skills
		Skill channelMagic = new Skill("Channel Magic", "Gain the ability to use magic", 1);
		Skill spark = new Skill("Spark", "Conjure a basic shocking spell", 1);
		Skill fireball = new Skill("Fireball", "Create a destructive fireball", 2);
		Skill burningWave = new Skill("Burning Wave", "Send out a sweeping wave of fire", 3);
		Skill fireBlast = new Skill("Fire Blast", "Shoot a much more powerful ball of fire", 2);
		Skill cometStrike = new Skill("Comet Strike", "Fire a devastating ball of molten rock", 5);
		Skill lightningStrike = new Skill("Lightning Strike", "Send out a branching bolt of lightning from one hand", 3);
		Skill mindStrike = new Skill("Mind Strike", "Assault an enemy with a mental attack to disorient them", 4);
		Skill chill = new Skill("Chill", "Send out freezing mist in a cone", 2);
		Skill iceBolt = new Skill("Ice Bolt", "Fire a dagger of frost", 2);
		Skill freezeBlast  = new Skill("Freeze Blast", "Send out a much larger blast of freezing mist", 3);
		Skill hailstorm = new Skill("Hailstorm", "Create a swarm of swirling ice chunks in a large area", 5);
		Skill slipperyTrail = new Skill("Slippery Trail", "Cause ice to form behind you as you move", 2);
		Skill frigidWave = new Skill("Frigid Wave", "Send a flow of sub-zero water in a direction", 4);

		//Set up the branching from the root of the tree
		SkillTree mySkills = new SkillTree(channelMagic, 3);
		mySkills.setRootSubtree(new BasicMAryTree280<Skill>(spark, 3), 1);
		mySkills.setRootSubtree(new BasicMAryTree280<Skill>(chill, 3), 2);

		//Start branching for branch for the Spark skill
		SkillTree sparkBranch = mySkills.rootSubTree(1);
		sparkBranch.setRootSubtree(new BasicMAryTree280<Skill>(fireball, 3), 1);
		sparkBranch.setRootSubtree(new BasicMAryTree280<Skill>(lightningStrike, 3), 2);
		sparkBranch.setRootSubtree(new BasicMAryTree280<Skill>(mindStrike, 3), 3);

		//Branch to create the next level inside Fireball
		SkillTree fireBranch = sparkBranch.rootSubTree(1);
		fireBranch.setRootSubtree(new BasicMAryTree280<Skill>(burningWave, 3), 1);
		fireBranch.setRootSubtree(new BasicMAryTree280<Skill>(fireBlast, 3), 2);

		//Branch for final skill in this branch
		SkillTree fireblastBranch = fireBranch.rootSubTree(2);
		fireblastBranch.setRootSubtree(new BasicMAryTree280<Skill>(cometStrike, 3), 1);

		//Start the branch for chill
		SkillTree chillBranch = mySkills.rootSubTree(2);
		chillBranch.setRootSubtree(new BasicMAryTree280<Skill>(iceBolt,3 ),1 );
		chillBranch.setRootSubtree(new BasicMAryTree280<Skill>(frigidWave,3 ),2);

		//Branch for higher level ice spells
		SkillTree iceBranch = chillBranch.rootSubTree(1);
		iceBranch.setRootSubtree(new BasicMAryTree280<Skill>(freezeBlast, 3), 1);
		iceBranch.setRootSubtree(new BasicMAryTree280<Skill>(hailstorm, 3), 2);
		iceBranch.setRootSubtree(new BasicMAryTree280<Skill>(slipperyTrail, 3), 3);

		//Print the skill tree
		System.out.println(mySkills.toStringByLevel());



		//Testing skillDependencies on my skill tree
		try{
			System.out.println(mySkills.skillDependencies(mySkills, "Channel Magic", true));
		}
		catch(RuntimeException e){ System.out.println(e); }

		try{
			System.out.println(mySkills.skillDependencies(mySkills, "Ice Bolt", true));
		}
		catch(RuntimeException e){ System.out.println(e);}

		try{
			System.out.println(mySkills.skillDependencies(mySkills, "Comet Strike", true));
		}
		catch(RuntimeException e){ System.out.println(e); }

		try{
			System.out.println(mySkills.skillDependencies(mySkills, "Fake Skill", true));
		}
		catch(RuntimeException e){ System.out.println(e); }




		//Testing skillTotalCost on skills in mySkills tree
		try{
			int cost = (mySkills.skillTotalCost("Mind Strike"));
			if(cost != 6) System.out.println("Error found in skillTotalCost. The cost for Mind Strike should be 6 but was " + cost);
			System.out.println("The total cost to get Mind Strike is " + cost + " point(s).");
		}
		catch(RuntimeException e){ System.out.println(e); }

		try{
			int cost = (mySkills.skillTotalCost("Comet Strike"));
			if(cost != 11) System.out.println("Error found in skillTotalCost. The cost for Comet Strike should be 11 but was " + cost);
			System.out.println("The total cost to get Comet Strike is " + cost + " point(s).");
		}
		catch(RuntimeException e){ System.out.println(e); }

		try{
			int cost = mySkills.skillTotalCost("Chill");
			if(cost != 3) System.out.println("Error found in skillTotalCost. The cost for Chill should be 3 but was " + cost);
			System.out.println("The total cost to get Chill is " + cost + " point(s).");

		}
		catch(RuntimeException e){ System.out.println(e); }

		try{
			int cost = mySkills.skillTotalCost("Fake Skill");
			System.out.println("Error found in skillTotalCost. Should have thrown RunTimeError for Fake Skill, since it does not exist, but returned " + cost);
		}
		catch(RuntimeException e){ System.out.println(e); }


    }
	

}
