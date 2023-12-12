# Verwende ein offizielles BellSoft Liberica Image als Basis
FROM bellsoft/liberica-openjdk-alpine:21

# Installiere notwendige Pakete für JavaFX
RUN apk add --no-cache \
      libxext \
      libxrender \
      libxtst \
      libxi \
      fontconfig \
      ttf-dejavu

# Setze die Umgebungsvariablen für JavaFX
ENV PATH="/usr/lib/jvm/java-21-openjdk/bin:${PATH}"
ENV JAVA_HOME="/usr/lib/jvm/java-21-openjdk"

# Installiere JavaFX SDK
RUN mkdir -p /usr/share/openjfx && \
    wget -q -O - https://download2.gluonhq.com/openjfx/17/openjfx-17_linux-x64_bin-sdk.zip | unzip - -d /usr/share/openjfx

# Füge die JavaFX lib zum Classpath hinzu
ENV PATH="/usr/share/openjfx/lib:${PATH}"

# Setze das Arbeitsverzeichnis
WORKDIR /workspace

# Halte den Container am Laufen
CMD ["tail", "-f", "/dev/null"]
