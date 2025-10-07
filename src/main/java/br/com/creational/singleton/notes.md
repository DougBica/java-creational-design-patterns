
## Concepts

- Only one instance created 
- Guarantees control of a resource 
- Usually lazily loaded

# Examples

- Runtime
- Logger
- Spring Beans 
- Graphic Managers

## Pitfalls

- Often overused 
- Difficult to unit test
- If not careful, not thread-safe
- Start with Singleton and morph it to a factory by adding arguments in the getInstance  
- Confusing with Prototype Pattern, the key here is that prototype return a new instance while singleton returns only one 