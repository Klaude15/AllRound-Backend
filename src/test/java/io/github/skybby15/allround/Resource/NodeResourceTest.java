package io.github.skybby15.allround.Resource;

import io.github.skybby15.allround.Model.Node;
import io.github.skybby15.allround.Model.NodeType;
import io.github.skybby15.allround.Model.Sphere;
import io.github.skybby15.allround.Model.User;
import io.github.skybby15.allround.Repository.NodeRepository;
import io.github.skybby15.allround.Repository.SphereRepository;
import io.github.skybby15.allround.Repository.UserRepository;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class NodeResourceTest {

  @Inject UserRepository userRepository;
  @Inject NodeRepository nodeRepository;
  @Inject SphereRepository sphereRepository;

  private User testUser;
  private Sphere testSphere;
  private Node testNode;

  @BeforeEach
  @Transactional
  void setupDatabaseState() {
    // 1. Create and save the User (No need for real passwords, just the entity)
    testUser =
        User.builder()
            .username("user1")
            .email("user1@email.com")
            .passwordHash("dummy-hash")
            .build();
    userRepository.persist(testUser);

    // 2. Create and save the parent container (Sphere)
    testSphere =
        Sphere.builder()
            .name("testSphere")
            .owner(testUser) // Link the container to the user
            .build();
    sphereRepository.persist(testSphere);

    // 3. Create and save the Node
    testNode =
        Node.builder()
            .name("testNode")
            .type(NodeType.FILE)
            .parent(null)
            .sphere(testSphere)
            .storagePath("test/path")
            .build();
    nodeRepository.persist(testNode);
  }

  // TODO

  @Nested
  class GetNodeData {}

  @Nested
  class CreateNode {

    @Test
    void success() {}
  }

  @Nested
  class GetNodeDownloadUrl {}

  @Nested
  class DeleteNode {}
}
