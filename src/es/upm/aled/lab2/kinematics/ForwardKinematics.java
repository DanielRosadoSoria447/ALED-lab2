package es.upm.aled.lab2.kinematics;

import java.util.List;

import es.upm.aled.lab2.gui.Node;

/**
 * This class implements a forward kinematics algorithm using recursion. It
 * expects a tree of Segments (defined by its length and angle with respect to
 * the previous Segment in the tree) and returns a tree of Nodes (defined by
 * their absolute coordinates in a 2-dimensional space).
 * 
 * @author rgarciacarmona
 */
public class ForwardKinematics {

	/**
	 * Returns a tree of Nodes to be used by SkeletonPanel to draw the position of
	 * an exoskeleton. This method is the public facade to a recursive method that
	 * builds the result from a tree of Segments defined by their angle and length,
	 * and the relationship between them (which Segment is children of which).
	 * 
	 * @param root    The root of the tree of Segments.
	 * @param originX The X coordinate for the origin point of the tree.
	 * @param originY The Y coordinate for the origin point of the tree.
	 * @return The tree of Nodes that represent the exoskeleton position in absolute
	 *         coordinates.
	 */
	// Public method: returns the root of the position tree
	public static Node computePositions(Segment root, double originX, double originY) {
		// TODO: Implemente este método
		return computePositions(root, originX, originY,0); 
	}

	// Private helper method that implements the recursive algorithm
	private static Node computePositions(Segment link, double baseX, double baseY, double accumulatedAngle) {
		// TODO: Implemente este método
		
		//Código general
		double x = baseX + link.getLength() * Math.cos(accumulatedAngle + link.getAngle());
		
		double y = baseY + link.getLength() * Math.sin(accumulatedAngle + link.getAngle()); 
		  
		Node node = new Node(x,y); 
		  
		
		//Caso base
		if(link.getChildren().size()==0) { 
			
			return node;
		}  
		
		//Paso recursivo
		for (Node nd : node.getChildren()) {  //no sé si está bien recorrido
			nd.addChild(node); 
			computePositions(link, x, y,accumulatedAngle + link.getAngle()); 
			
		} 
		
		return node; 
		
	}
}