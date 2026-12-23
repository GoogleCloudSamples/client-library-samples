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

// [START documentai_v1_documentprocessorservice_processors_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.Processor;
import java.io.IOException;

public class ListProcessors {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listProcessors(projectId, locationId);
  }

  public static void listProcessors(String projectId, String locationId) throws Exception {
    // Format the parent path to target the project and location
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);

    // Document AI requires regional endpoints
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      for (Processor processor : client.listProcessors(parent).iterateAll()) {
        System.out.printf("Processor Name: %s%n", processor.getName());
        System.out.printf("  Display Name: %s%n", processor.getDisplayName());
        System.out.printf("  Type: %s%n", processor.getType());
        System.out.printf("  State: %s%n", processor.getState());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the specified project and location exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListProcessors request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create client for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END documentai_v1_documentprocessorservice_processors_list]