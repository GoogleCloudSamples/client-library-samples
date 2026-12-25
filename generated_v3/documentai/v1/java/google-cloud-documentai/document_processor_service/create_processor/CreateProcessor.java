// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.documentai.v1;

// [START documentai_v1_documentprocessorservice_processor_create]
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.Processor;
import java.io.IOException;

public class CreateProcessor {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us";
    createProcessor(projectId, locationId);
  }

  public static void createProcessor(String projectId, String locationId) throws IOException {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();
    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      Processor processor =
          Processor.newBuilder()
              .setType("OCR_PROCESSOR")
              .setDisplayName("example-ocr-processor")
              .build();
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Processor response = client.createProcessor(parent, processor);

      System.out.println("Processor created: " + response.getName());
      System.out.println("Processor display name: " + response.getDisplayName());
      System.out.println("Processor type: " + response.getType());
    }
  }
}
// [END documentai_v1_documentprocessorservice_processor_create]