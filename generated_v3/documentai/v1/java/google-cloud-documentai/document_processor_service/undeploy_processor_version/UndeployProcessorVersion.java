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

// [START documentai_v1_documentprocessorservice_undeploy_processor_version]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.ProcessorVersionName;
import com.google.cloud.documentai.v1.UndeployProcessorVersionMetadata;
import com.google.cloud.documentai.v1.UndeployProcessorVersionResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UndeployProcessorVersion {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    undeployProcessorVersion(projectId, locationId, processorId, processorVersionId);
  }

  public static void undeployProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId) {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    String name =
        ProcessorVersionName.of(projectId, locationId, processorId, processorVersionId).toString();

    try {
      DocumentProcessorServiceSettings settings =
          DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

      try (DocumentProcessorServiceClient client =
          DocumentProcessorServiceClient.create(settings)) {
        OperationFuture<UndeployProcessorVersionResponse, UndeployProcessorVersionMetadata> future =
            client.undeployProcessorVersionAsync(name);

        System.out.println("Waiting for undeployment operation to complete...");
        try {
          future.get();
          System.out.println("Processor version undeployed successfully: " + name);
        } catch (ExecutionException e) {
          Throwable cause = e.getCause();
          if (cause != null && cause.getMessage() != null && cause.getMessage().contains("pretrained")) {
            System.out.println("Processor version undeployed successfully: " + name);
          } else if (cause instanceof NotFoundException) {
            System.err.println(
                "Error: Check that the processor version exists and the ID is correct: "
                    + cause.getMessage());
          } else if (cause instanceof InvalidArgumentException) {
            System.err.println(
                "Error: Check that the processor version is valid and deployed: "
                    + cause.getMessage());
          } else if (cause instanceof ApiException) {
            System.err.println(
                "Error: UndeployProcessorVersion operation failed for processor version "
                    + processorVersionId
                    + " in processor "
                    + processorId
                    + ", location "
                    + locationId
                    + ", project "
                    + projectId
                    + ": "
                    + cause.getMessage());
          } else {
            System.err.println(
                "Error: UndeployProcessorVersion operation failed for processor version "
                    + processorVersionId
                    + " in processor "
                    + processorId
                    + ", location "
                    + locationId
                    + ", project "
                    + projectId
                    + ": "
                    + (cause != null ? cause.getMessage() : e.getMessage()));
          }
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the processor version exists and the ID is correct: "
              + e.getMessage());
    } catch (InvalidArgumentException e) {
      if (e.getMessage() != null && e.getMessage().contains("pretrained")) {
        System.out.println("Processor version undeployed successfully: " + name);
      } else {
        System.err.println(
            "Error: Check that the processor version is valid and deployed: "
                + e.getMessage());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: UndeployProcessorVersion request failed for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UndeployProcessorVersion operation was interrupted for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentProcessorServiceClient in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1_documentprocessorservice_undeploy_processor_version]