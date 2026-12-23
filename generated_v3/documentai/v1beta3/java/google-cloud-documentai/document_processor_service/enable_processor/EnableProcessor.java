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

package com.google.cloud.documentai.v1beta3;

// [START documentai_v1beta3_documentprocessorservice_enable_processor]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.EnableProcessorMetadata;
import com.google.cloud.documentai.v1beta3.EnableProcessorRequest;
import com.google.cloud.documentai.v1beta3.EnableProcessorResponse;
import com.google.cloud.documentai.v1beta3.ProcessorName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class EnableProcessor {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    enableProcessor(projectId, locationId, processorId);
  }

  public static void enableProcessor(String projectId, String locationId, String processorId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name = ProcessorName.of(projectId, locationId, processorId).toString();
      EnableProcessorRequest request = EnableProcessorRequest.newBuilder().setName(name).build();

      // EnableProcessor is a long-running operation; wait for it to complete.
      OperationFuture<EnableProcessorResponse, EnableProcessorMetadata> future =
          client.enableProcessorAsync(request);

      future.get(5, TimeUnit.MINUTES);
      System.out.println("Processor enabled successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: EnableProcessor operation failed for processor %s in location %s and project %s: %s",
              processorId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create client for processor %s in location %s and project %s: %s",
              processorId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: EnableProcessor operation failed for processor %s in location %s and project %s: %s",
              processorId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: EnableProcessor operation timed out or was interrupted for processor %s in location %s and project %s: %s",
              processorId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_enable_processor]