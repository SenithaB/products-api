# Design Notes

## Tutorial 7: ProductRepository refactor

1. Modularity: I applied dependency inversion, so `ProductService` only depends on the `ProductRepository` interface in `repository/ProductRepository.java`, and all the storage code (the `Map` and the id counter) now lives in `repository/InMemoryProductRepository.java` instead of inside the service.
2. Testability: `ProductService` and `ProductController` now get their dependencies through their constructors, so in a test I can write `new ProductService(fakeRepository)` with a fake repository, which was not possible when the service created its own `ArrayList` and the controller used `@Autowired` on a private field.
3. Swap test: moving to a database would only mean adding a new class that implements `ProductRepository` (for example a JDBC version) and removing `InMemoryProductRepository`, while `ProductService.java` and `ProductController.java` would not change at all.
