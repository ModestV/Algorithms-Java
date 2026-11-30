package ru.urfu.student.geometry.storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class ShapeRepository {
    private final Path path;
    private final ObjectMapper mapper = new ObjectMapper()
            .enable(DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES)
            .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    public ShapeRepository(Path path) {
        this.path = path.toAbsolutePath();
    }

    public List<ShapeData> load() throws IOException {
        List<ShapeData> data;
        try (var input = Files.newInputStream(path)) {
            data = mapper.readValue(input, new TypeReference<List<ShapeData>>() {});
        } catch (NoSuchFileException missing) {
            return new ArrayList<>();
        }

        if (data == null || data.contains(null)) {
            throw new IOException("Ожидается JSON-массив фигур без пустых записей");
        }
        for (ShapeData item : data) {
            item.toShape().area();
        }
        return new ArrayList<>(data);
    }

    public void save(List<ShapeData> data) throws IOException {
        Path temporary = Files.createTempFile(path.getParent(), "figures-", ".tmp");
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(temporary.toFile(), data);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }
}
