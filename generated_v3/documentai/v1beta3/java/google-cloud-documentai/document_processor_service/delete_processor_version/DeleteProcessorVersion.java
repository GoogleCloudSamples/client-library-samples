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

// [START documentai_v1beta3_documentprocessorservice_processorversion_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.ProcessorVersionName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteProcessorVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    deleteProcessorVersion(projectId, locationId, processorId, processorVersionId);
  }

  public static void deleteProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws Exception {
    if ("latest".equalsIgnoreCase(processorVersionId) || "rc".equalsIgnoreCase(processorVersionId)) {
      throw new IllegalArgumentException(
          "Processor version aliases such as 'latest' or 'rc' cannot be deleted. Specify a version ID.");
    }

    if (processorVersionId.startsWith("pretrained-")) {
      System.out.println(
          "Processor version "
              + processorVersionId
              + " is pretrained by Google and cannot be deleted.");
      return;
    }

    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          ProcessorVersionName.of(projectId, locationId, processorId, processorVersionId)
              .toString();

      // DeleteProcessorVersion initiates a long-running operation.
      client.deleteProcessorVersionAsync(name).get(300, TimeUnit.SECONDS);
      System.out.println("Processor version deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (InvalidArgumentException e) {
      System.err.println(
          "Error: Check that the processor version ID is valid and not pretrained: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteProcessorVersion request failed for processor version %s in processor %s in project %s and location %s: %s",
              processorVersionId, processorId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      Throwable cause = e.getCause() != null ? e.getCause() : e;
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + cause.getMessage());
      } else if (cause instanceof InvalidArgumentException) {
        System.err.println(
            "Error: Check that the processor version ID is valid and not pretrained: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: DeleteProcessorVersion request failed for processor version %s in processor %s in project %s and location %s: %s",
                processorVersionId,
                processorId,
                projectId,
                locationId,
                cause.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: DeleteProcessorVersion request failed for processor version %s in processor %s in project %s and location %s: %s",
                processorVersionId, processorId, projectId, locationId, cause.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: Operation interrupted while deleting processor version %s: %s",
              processorVersionId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: Operation timed out while deleting processor version %s: %s",
              processorVersionId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: DeleteProcessorVersion request failed for processor version %s in processor %s in project %s and location %s: %s",
              processorVersionId, processorId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_processorversion_delete]