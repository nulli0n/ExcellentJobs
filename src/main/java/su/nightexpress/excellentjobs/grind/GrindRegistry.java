package su.nightexpress.excellentjobs.grind;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.excellentjobs.api.grind.GrindAdapter;
import su.nightexpress.excellentjobs.api.grind.GrindType;
import su.nightexpress.excellentjobs.grind.objective.GrindObjective;

@NullMarked
public class GrindRegistry {

    private final Map<String, GrindAdapter<?>> adapterRegistry;
    private final Map<String, GrindType<?>>    typeRegistry;
    private final Map<String, GrindObjective>  objectiveRegistry;

    public GrindRegistry() {
        this.adapterRegistry = new ConcurrentHashMap<>();
        this.typeRegistry = new ConcurrentHashMap<>();
        this.objectiveRegistry = new ConcurrentHashMap<>();
    }

    public void clear() {
        this.adapterRegistry.clear();
        this.typeRegistry.clear();
        this.objectiveRegistry.clear();
    }

    public int countObjectives() {
        return this.objectiveRegistry.size();
    }

    public <A extends GrindAdapter<?>> void registerAdapter(A adapter) {
        this.adapterRegistry.put(adapter.getId(), adapter);
    }

    public <T> void registerType(GrindType<T> grindType) {
        this.typeRegistry.put(grindType.getId(), grindType);
    }

    public void registerObjective(String id, GrindObjective objective) {
        this.objectiveRegistry.put(id, objective);
    }

    public @Nullable GrindType<?> getType(String id) {
        return this.typeRegistry.get(id);
    }

    public @Nullable GrindObjective getObjective(String id) {
        return this.objectiveRegistry.get(id);
    }
}
