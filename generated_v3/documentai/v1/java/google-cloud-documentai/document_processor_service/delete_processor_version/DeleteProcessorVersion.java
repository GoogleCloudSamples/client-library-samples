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

// [START documentai_v1_documentprocessorservice_processorversion_delete]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.InvalidArgumentException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1.DeleteProcessorVersionMetadata;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.ProcessorVersionName;
import com.google.protobuf.Empty;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteProcessorVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    if (args.length >= 4) {
      projectId = args[0];
      locationId = args[1];
      processorId = args[2];
      processorVersionId = args[3];
    }
    deleteProcessorVersion(projectId, locationId, processorId, processorVersionId);
  }

  public static void deleteProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          ProcessorVersionName.of(projectId, locationId, processorId, processorVersionId)
              .toString();

      // Pretrained versions are immutable and managed by Google; only custom versions can be deleted.
      if (processorVersionId.startsWith("pretrained-")) {
        System.out.printf(
            "Processor version %s is pretrained and cannot be deleted.%n", processorVersionId);
        return;
      }

      // DeleteProcessorVersion initiates a long-running operation.
      OperationFuture<Empty, DeleteProcessorVersionMetadata> future =
          client.deleteProcessorVersionAsync(name);

      future.get(300, TimeUnit.SECONDS);
      System.out.printf("Processor version deleted: %s%n", name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the processor version exists and the ID is correct: "
              + e.getMessage());
    } catch (InvalidArgumentException e) {
      System.err.println(
          "Error: Check that the processor version is valid and not a pretrained version: "
              + e.getMessage());
    } catch (FailedPreconditionException e) {
      System.err.println(
          "Error: Check that the processor version is in a state that allows deletion: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.printf(
          "Error: DeleteProcessorVersion request failed for processor version %s in processor %s,"
              + " location %s, project %s: %s%n",
          processorVersionId, processorId, locationId, projectId, e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the processor version exists and the ID is correct: "
                + cause.getMessage());
      } else if (cause instanceof InvalidArgumentException) {
        System.err.println(
            "Error: Check that the processor version is valid and not a pretrained version: "
                + cause.getMessage());
      } else if (cause instanceof FailedPreconditionException) {
        System.err.println(
            "Error: Check that the processor version is in a state that allows deletion: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.printf(
            "Error: DeleteProcessorVersion request failed for processor version %s in processor %s,"
                + " location %s, project %s: %s%n",
            processorVersionId, processorId, locationId, projectId, cause.getMessage());
      } else {
        System.err.printf(
            "Error: DeleteProcessorVersion operation failed for processor version %s in processor"
                + " %s, location %s, project %s: %s%n",
            processorVersionId, processorId, locationId, projectId, e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.printf(
          "Error: DeleteProcessorVersion operation was interrupted for processor version %s in"
              + " processor %s, location %s, project %s: %s%n",
          processorVersionId, processorId, locationId, projectId, e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.printf(
          "Error: DeleteProcessorVersion operation timed out for processor version %s in processor"
              + " %s, location %s, project %s: %s%n",
          processorVersionId, processorId, locationId, projectId, e.getMessage());
    } catch (IOException e) {
      System.err.printf(
          "Error: Failed to create client for location %s, project %s: %s%n",
          locationId, projectId, e.getMessage());
    }
  }
}
// [END documentai_v1_documentprocessorservice_processorversion_delete]