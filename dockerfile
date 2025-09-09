FROM openjdk:17-jdk
WORKDIR /app
COPY bk.java .
RUN javac bk.java
EXPOSE 9090
CMD ["java","bk.java"]

