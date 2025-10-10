
# Concepts

- Avoid costly creation
- Often a refractory pattern, not to think up front sometimes
- Avoids subclassing
- Typically, doesn't use "new"
- Often utilizes an Interface
- Usually implemented with a Registry

## Examples

- java.lang.Object#clone()

## Pitfalls

- Not always clear when to use 
- Used with other patterns
- Have to implement it with some sort of Registry
- Shallow VS Deep Copy

## Summary

- Lighter weight constructor
- Guarantee unique instance 
- Often refactored in
- Can help with performance issues 
- Don't always jump to a Factory
