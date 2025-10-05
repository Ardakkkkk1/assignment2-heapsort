@echo off
mvn clean compile
for %%s in (100 1000 10000 100000) do (
    for %%t in (random sorted reverse nearly) do (
        echo Running shell %%s %%t
        java -cp target/classes cli.BenchmarkRunner shell %%s %%t
    )
)