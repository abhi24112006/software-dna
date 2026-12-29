
package com.softwaredna.graph;

import java.util.List;
import java.util.Set;

import com.softwaredna.knowledge.EdgeType;
import com.softwaredna.knowledge.GraphNode;
import com.softwaredna.knowledge.KnowledgeGraph;
import com.softwaredna.knowledge.query.KnowledgeGraphQuery;

public class ArchitectureGraphRepository implements GraphRepository {

    private KnowledgeGraph graph;
    private KnowledgeGraphQuery query;

    public ArchitectureGraphRepository(KnowledgeGraph graph) {
        save(graph);
    }

    @Override
    public void save(KnowledgeGraph graph) {
        this.graph = graph;
        this.query = new KnowledgeGraphQuery(graph);
    }

    private List<String> ids(List<GraphNode> nodes) {
        return nodes.stream()
                .map(GraphNode::getId)
                .distinct()
                .toList();
    }

    @Override
    public List<String> getAllNodes() {
        return graph.getNodes().stream()
                .map(GraphNode::getId)
                .toList();
    }

    @Override
    public List<String> getClassNodes() {
        return graph.getNodes().stream()
                .filter(n -> "CLASS".equals(n.getType().name()))
                .map(GraphNode::getId)
                .toList();
    }

    @Override
    public List<String> getDependencies(String nodeId) {
        return ids(query.getDependencies(nodeId));
    }

    @Override
    public List<String> getDependents(String nodeId) {
        return ids(query.getDependents(nodeId));
    }

    @Override
    public List<String> getCallees(String methodId) {
        return ids(query.getCallees(methodId));
    }

    @Override
    public List<String> getCallers(String methodId) {
        return ids(query.getCallers(methodId));
    }

    @Override
    public List<String> getSubclasses(String classId) {
        return ids(query.getSubclasses(classId));
    }

    @Override
    public List<String> getSuperclass(String classId) {
        return ids(query.getSuperclass(classId));
    }

    @Override
    public List<String> getImplementedInterfaces(String classId) {
        return ids(query.getImplementedInterfaces(classId));
    }

    @Override
    public List<String> getImplementations(String interfaceId) {
        return ids(query.getImplementations(interfaceId));
    }

    @Override
    public List<String> getImpact(String nodeId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getMethodImpact(String methodId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getContainmentAwareImpact(String nodeId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getReachableNodes(String nodeId, int depth) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getArchitecturePaths(String nodeId, int depth) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getArchitecturePaths(
            String nodeId, int depth, Set<EdgeType> types) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<String> getImpactPaths(
            String nodeId, int depth, Set<EdgeType> types) {
        throw new UnsupportedOperationException();
    }
}
