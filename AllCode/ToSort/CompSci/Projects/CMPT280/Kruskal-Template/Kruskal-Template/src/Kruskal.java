//Corbin Knipfel, 11232884, crk909

import lib280.graph.Edge280;
import lib280.graph.Vertex280;
import lib280.graph.WeightedEdge280;
import lib280.graph.WeightedGraphAdjListRep280;
import lib280.tree.ArrayedMinHeap280;

public class Kruskal {
	
	public static WeightedGraphAdjListRep280<Vertex280> minSpanningTree(WeightedGraphAdjListRep280<Vertex280> G) {

		//Create and initialize the data types needed to do the Kruskal algorithm
		WeightedGraphAdjListRep280<Vertex280> minST = new WeightedGraphAdjListRep280<Vertex280>(G.numVertices(), false);
		for(int v = 1; v <= G.numVertices(); v++){
			minST.addVertex(v);
		}
		UnionFind280 UF = new UnionFind280(G.numVertices());
		ArrayedMinHeap280<WeightedEdge280<Vertex280>> sortedEdges = new ArrayedMinHeap280<>(G.numEdges());

		//Add all edges to the heap
		for(int i = 1; i <= G.numVertices(); i++){
			G.eGoFirst(G.vertex(i));
			while(G.eItemExists()){

				//Since undirected, only add edge from a to b to heap if a < b, to avoid duplicate insertions
				if(i < G.eItem().other(G.vertex(i)).index()) sortedEdges.insert(G.eItem());
				G.eGoForth();
			}
		}

		//Go through each edge in the heap. If the 2 vertices are not in the same subset, connect them in UT and minST
		while(!sortedEdges.isEmpty()){
			WeightedEdge280<Vertex280> curItem = sortedEdges.item();
			int a = curItem.firstItem().index();
			int b = curItem.secondItem().index();
			if(UF.find(a) != UF.find(b)){
				minST.addEdge(minST.vertex(a), minST.vertex(b));
				minST.setEdgeWeight(a, b, curItem.getWeight());
				UF.union(curItem.firstItem().index(), curItem.secondItem().index());
			}
			sortedEdges.deleteItem();
		}

		return minST;
	}
	
	
	public static void main(String args[]) {
		WeightedGraphAdjListRep280<Vertex280> G = new WeightedGraphAdjListRep280<Vertex280>(1, false);
		// If you get a file not found error here and you're using eclipse just remove the 
		// 'Kruskal-template/' part from the path string.
		G.initGraphFromFile("C:\\Users\\Corbin\\Documents\\Comp Sci\\Projects\\CMPT280\\Kruskal-Template\\Kruskal-Template\\mst.graph");
		System.out.println(G);
		
		WeightedGraphAdjListRep280<Vertex280> minST = minSpanningTree(G);
		
		System.out.println(minST);
	}
}


