//Corbin Knipfel, crk909, 11232884

import lib280.graph.Edge280;
import lib280.graph.GraphAdjListRep280;
import lib280.graph.Vertex280;


public class UnionFind280 {
	GraphAdjListRep280<Vertex280, Edge280<Vertex280>> G;
	
	/**
	 * Create a new union-find structure.
	 * 
	 * @param numElements Number of elements (numbered 1 through numElements, inclusive) in the set.
	 * @postcond The structure is initialized such that each element is in its own subset.
	 */
	public UnionFind280(int numElements) {
		G = new GraphAdjListRep280<Vertex280, Edge280<Vertex280>>(numElements, true);
		G.ensureVertices(numElements);		
	}
	
	/**
	 * Return the representative element (equivalence class) of a given element.
	 * @param id The elements whose equivalence class we wish to find.
	 * @return The representative element (equivalence class) of the element 'id'.
	 */
	public int find(int id) {
		while(true){

			G.eGoFirst(G.vertex(id));

			//If there is no edge, then this is the representative
			if(!G.eItemExists()) return id;

			else{
				//Update id to be the index of the vertex on the other side of the edge found
				id = G.eItem().other(G.vertex(id)).index();
			}
		}
	}
	
	/**
	 * Merge the subsets containing two items, id1 and id2, making them, and all of the other elemnets in both sets, "equivalent".
	 * @param id1 First element.
	 * @param id2 Second element.
	 */
	public void union(int id1, int id2) {

		//Get representatives of the given subset
		int rep1 = find(id1);
		int rep2 = find(id2);

		//Only do anything if they are not in the same subset
		if(rep1 != rep2) G.addEdge(rep1, rep2);
	}
	
	
	
}
