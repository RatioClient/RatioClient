#!/usr/bin/env python

with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'r') as f:
    content = f.read()

old = '''        } catch (LinkageError e) {
            // Raw bytes threw LinkageError (e.g., NoClassDefFoundError wrong name)
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
            throw e;
        }
    }'''

new = '''        } catch (LinkageError e) {
            // Raw bytes threw LinkageError (e.g., NoClassDefFoundError wrong name)
            System.out.println("DEBUG LINKAGE: defineClass(" + defineName + ") threw " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("DEBUG LINKAGE: cause = " + (e.getCause() != null ? e.getCause().getClass().getSimpleName() + ": " + e.getCause().getMessage() : "null"));
            Class<?> existing = findLoadedClass(defineName);
            if (existing != null) {
                return existing;
            }
            throw e;
        }
    }'''

if old in content:
    content = content.replace(old, new)
    with open('reconstructed/java-client-loader/src/main/java/net/badlion/java/loader/BadlionClassLoader.java', 'w') as f:
        f.write(content)
    print('File updated successfully')
else:
    print('Old string not found')