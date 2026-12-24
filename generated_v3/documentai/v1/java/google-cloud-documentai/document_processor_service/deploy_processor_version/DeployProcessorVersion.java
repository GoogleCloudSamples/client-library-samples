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

// [START documentai_v1_documentprocessorservice_deploy_processor_version]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.cloud.documentai.v1.DeployProcessorVersionRequest;
import com.google.cloud.documentai.v1.DeployProcessorVersionResponse;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.ProcessorVersionName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeployProcessorVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String processorId = "example-processor_id";
    String processorVersionId = "example-processor_version_id";
    deployProcessorVersion(projectId, locationId, processorId, processorVersionId);
  }

  public static void deployProcessorVersion(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    String name =
        ProcessorVersionName.of(projectId, locationId, processorId, processorVersionId).toString();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      DeployProcessorVersionRequest request =
          DeployProcessorVersionRequest.newBuilder().setName(name).build();

      DeployProcessorVersionResponse response =
          client.deployProcessorVersionAsync(request).get(10, TimeUnit.MINUTES);

      System.out.println("Deployed processor version successfully: " + name);
    } catch (FailedPreconditionException e) {
      if (e.getMessage() != null && e.getMessage().contains("DEPLOYED")) {
        System.out.println("Processor version is already deployed: " + name);
      } else {
        System.err.println(
            "Error: Verify the processor version state before deploying: " + e.getMessage());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: DeployProcessorVersion request failed for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof FailedPreconditionException
          && cause.getMessage() != null
          && cause.getMessage().contains("DEPLOYED")) {
        System.out.println("Processor version is already deployed: " + name);
      } else {
        System.err.println(
            "Error: DeployProcessorVersion operation failed for processor version "
                + processorVersionId
                + " in processor "
                + processorId
                + " in project "
                + projectId
                + " and location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeployProcessorVersion operation was interrupted for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeployProcessorVersion operation timed out for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentProcessorServiceClient in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1_documentprocessorservice_deploy_processor_version]